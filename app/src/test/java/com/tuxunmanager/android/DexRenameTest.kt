package com.tuxunmanager.android

import java.io.File
import java.io.FileInputStream
import java.security.MessageDigest
import java.util.zip.Adler32
import java.util.zip.ZipFile
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Assume.assumeTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder

class DexRenameTest {

    @get:Rule
    val temp = TemporaryFolder()

    private fun writeDex(bytes: ByteArray, name: String = "test.dex"): File {
        val file = File(temp.root, name)
        file.writeBytes(bytes)
        return file
    }

    private fun sha256(file: File): String {
        val digest = MessageDigest.getInstance("SHA-256")
        FileInputStream(file).use { input ->
            val buffer = ByteArray(8192)
            while (true) {
                val read = input.read(buffer)
                if (read < 0) break
                digest.update(buffer, 0, read)
            }
        }
        return digest.digest().joinToString("") { "%02x".format(it) }
    }

    /** The pool index of an exact string value, or -1. */
    private fun findString(dex: DexFile, value: String): Int {
        for (i in 0 until dex.stringCount) {
            if (dex.stringAt(i) == value) return i
        }
        return -1
    }

    private fun assertChecksumsValid(bytes: ByteArray) {
        val storedSig = bytes.copyOfRange(12, 32)
        val sha1 = MessageDigest.getInstance("SHA-1")
        sha1.update(bytes, 32, bytes.size - 32)
        assertTrue(sha1.digest().contentEquals(storedSig))
        val stored = (bytes[8].toInt() and 0xFF) or
            ((bytes[9].toInt() and 0xFF) shl 8) or
            ((bytes[10].toInt() and 0xFF) shl 16) or
            ((bytes[11].toInt() and 0xFF) shl 24)
        val adler = Adler32()
        adler.update(bytes, 12, bytes.size - 12)
        assertEquals(adler.value.toInt(), stored)
    }

    // ---- format validation ----

    @Test
    fun `member name accepts identifiers and unicode`() {
        assertTrue(isValidDexMemberName("foo"))
        assertTrue(isValidDexMemberName("_a"))
        assertTrue(isValidDexMemberName("\$x"))
        assertTrue(isValidDexMemberName("a1"))
        assertTrue(isValidDexMemberName("lambda\$main\$0"))
        assertTrue(isValidDexMemberName("中文名"))
        assertTrue(isValidDexMemberName("onCreate"))
    }

    @Test
    fun `member name rejects empty dot slash semicolon bracket space leading digit`() {
        assertFalse(isValidDexMemberName(""))
        assertFalse(isValidDexMemberName("1a"))
        assertFalse(isValidDexMemberName("a.b"))
        assertFalse(isValidDexMemberName("a/b"))
        assertFalse(isValidDexMemberName("a;b"))
        assertFalse(isValidDexMemberName("a b"))
        assertFalse(isValidDexMemberName("a-b"))
        assertFalse(isValidDexMemberName("a[b"))
        assertFalse(isValidDexMemberName("<init>"))
        assertFalse(isValidDexMemberName("a(b"))
    }

    @Test
    fun `class descriptor accepts plain and inner class`() {
        assertTrue(isValidDexClassDescriptor("Lcom/foo/Bar;"))
        assertTrue(isValidDexClassDescriptor("Lcom/foo/Bar\$Inner;"))
        assertTrue(isValidDexClassDescriptor("LBar;"))
        assertTrue(isValidDexClassDescriptor("Lcom/foo/Bar\$Inner\$Deep;"))
    }

    @Test
    fun `class descriptor rejects primitives arrays missing parts dot empty segment`() {
        assertFalse(isValidDexClassDescriptor(""))
        assertFalse(isValidDexClassDescriptor("Lcom/foo/Bar"))
        assertFalse(isValidDexClassDescriptor("com/foo/Bar;"))
        assertFalse(isValidDexClassDescriptor("L;"))
        assertFalse(isValidDexClassDescriptor("[Lcom/foo/Bar;"))
        assertFalse(isValidDexClassDescriptor("I"))
        assertFalse(isValidDexClassDescriptor("Lcom.foo.Bar;"))
        assertFalse(isValidDexClassDescriptor("Lcom//Bar;"))
        assertFalse(isValidDexClassDescriptor("Lcom/foo/;"))
        assertFalse(isValidDexClassDescriptor("L1com/foo/Bar;"))
    }

    // ---- validateDexRename ----

    @Test
    fun `validate refuses empty`() {
        val pool = setOf("foo", "bar")
        assertEquals(
            DexRenameProblem.EMPTY,
            validateDexRename(DexRenameKind.METHOD, "foo", "", pool)
        )
        assertEquals(
            DexRenameProblem.EMPTY,
            validateDexRename(DexRenameKind.CLASS, "Lcom/a/Foo;", "", pool)
        )
    }

    @Test
    fun `validate refuses constructor rename`() {
        val pool = setOf("<init>", "foo")
        assertEquals(
            DexRenameProblem.CONSTRUCTOR,
            validateDexRename(DexRenameKind.METHOD, "<init>", "foo", pool)
        )
        assertEquals(
            DexRenameProblem.CONSTRUCTOR,
            validateDexRename(DexRenameKind.METHOD, "<clinit>", "foo", pool)
        )
        // A field named like a constructor is not a constructor.
        assertEquals(
            null,
            validateDexRename(DexRenameKind.FIELD, "init", "start", pool)
        )
    }

    @Test
    fun `validate refuses bad format`() {
        val pool = setOf("foo")
        assertEquals(
            DexRenameProblem.INVALID_FORMAT,
            validateDexRename(DexRenameKind.METHOD, "foo", "a.b", pool)
        )
        assertEquals(
            DexRenameProblem.INVALID_FORMAT,
            validateDexRename(DexRenameKind.FIELD, "foo", "a/b", pool)
        )
        assertEquals(
            DexRenameProblem.INVALID_FORMAT,
            validateDexRename(DexRenameKind.CLASS, "Lcom/a/Foo;", "com/a/Foo;", pool)
        )
        assertEquals(
            DexRenameProblem.INVALID_FORMAT,
            validateDexRename(DexRenameKind.CLASS, "Lcom/a/Foo;", "Lcom/a/Foo", pool)
        )
    }

    @Test
    fun `validate refuses a name already in the pool`() {
        // The new value exists as a plain string constant, not as a
        // method name: still refused, because the pool would end up
        // holding the value twice and dexdump rejects that
        // ("Out-of-order string_ids", probe on the v0.1.41 package).
        val pool = setOf("hello", "short", "Lcom/test/Foo;", "Lcom/test/Bar;")
        assertEquals(
            DexRenameProblem.DUPLICATE,
            validateDexRename(DexRenameKind.METHOD, "hello", "short", pool)
        )
        assertEquals(
            DexRenameProblem.DUPLICATE,
            validateDexRename(DexRenameKind.CLASS, "Lcom/test/Foo;", "Lcom/test/Bar;", pool)
        )
    }

    @Test
    fun `validate allows a fresh name and an unchanged name`() {
        val pool = setOf("hello", "short")
        assertEquals(
            null,
            validateDexRename(DexRenameKind.METHOD, "hello", "greet", pool)
        )
        assertEquals(
            null,
            validateDexRename(DexRenameKind.CLASS, "Lcom/a/Foo;", "Lcom/a/Bar;", pool)
        )
        // Unchanged: the save button is disabled by the UI, and the
        // duplicate check must not fire on the old value itself.
        assertEquals(
            null,
            validateDexRename(DexRenameKind.METHOD, "hello", "hello", pool)
        )
    }

    // ---- synthetic dex: two classes sharing a method and a field name ----

    private fun sharedDex(): ByteArray {
        return buildDex(
            listOf(
                TestClass(
                    "Lcom/test/Foo;",
                    methods = listOf(
                        TestMethod(
                            "hello", "V", listOf("I"),
                            codeInsns = intArrayOf(0x0e00),
                            annotations = listOf(
                                TestAnnotation(
                                    "Lcom/test/Foo;",
                                    members = listOf("value" to TestStr("note"))
                                )
                            )
                        ),
                        TestMethod("<init>", "V", emptyList(), codeInsns = intArrayOf(0x0e00))
                    ),
                    fields = listOf(
                        TestField("count", "I", isStatic = true),
                        TestField("flag", "Z", isStatic = true)
                    ),
                    classAnnotations = listOf(
                        TestAnnotation("Lcom/test/Foo;")
                    )
                ),
                TestClass(
                    "Lcom/test/Bar;",
                    methods = listOf(
                        TestMethod("hello", "V", emptyList(), codeInsns = intArrayOf(0x0e00))
                    ),
                    fields = listOf(
                        TestField("count", "I", isStatic = true)
                    )
                )
            )
        )
    }

    @Test
    fun `string index lookup finds class method field`() {
        val file = writeDex(sharedDex())
        DexFile.open(file).use { dex ->
            val classIdx = dex.stringIndexOfClass("Lcom/test/Foo;")
            assertEquals("Lcom/test/Foo;", dex.stringAt(classIdx))
            val fooMethods = dex.methodsWithCode("Lcom/test/Foo;")
            val hello = fooMethods.first { it.sig.name == "hello" }
            val methodIdx = dex.stringIndexOfMethod(hello.methodIndex)
            assertEquals("hello", dex.stringAt(methodIdx))
            val fooFields = dex.fieldsOfClass("Lcom/test/Foo;")
            val count = fooFields.first { it.name == "count" }
            val fieldIdx = dex.stringIndexOfField(count.fieldIndex)
            assertEquals("count", dex.stringAt(fieldIdx))
        }
    }

    @Test
    fun `string index lookup throws for unknown class`() {
        val file = writeDex(sharedDex())
        DexFile.open(file).use { dex ->
            assertThrows(DexParseException::class.java) {
                dex.stringIndexOfClass("Lcom/test/Nope;")
            }
            assertThrows(DexParseException::class.java) {
                dex.stringIndexOfMethod(9999)
            }
            assertThrows(DexParseException::class.java) {
                dex.stringIndexOfField(9999)
            }
        }
    }

    @Test
    fun `share counts count methods and fields separately`() {
        val file = writeDex(sharedDex())
        DexFile.open(file).use { dex ->
            val helloIdx = findString(dex, "hello")
            assertTrue(helloIdx >= 0)
            assertEquals(2, dex.methodNameShareCount(helloIdx))
            assertEquals(0, dex.fieldNameShareCount(helloIdx))
            val countIdx = findString(dex, "count")
            assertTrue(countIdx >= 0)
            assertEquals(0, dex.methodNameShareCount(countIdx))
            assertEquals(2, dex.fieldNameShareCount(countIdx))
            val flagIdx = findString(dex, "flag")
            assertEquals(1, dex.fieldNameShareCount(flagIdx))
        }
    }

    // ---- synthetic rename flows ----

    @Test
    fun `rename class changes descriptor and references follow`() {
        val file = writeDex(sharedDex())
        val beforeSha = sha256(file)
        DexFile.open(file).use { dex ->
            val idx = dex.stringIndexOfClass("Lcom/test/Foo;")
            renameDexName(file, idx, DexRenameKind.CLASS, "Lcom/test/Foo;", "Lcom/test/Baz;")
        }
        assertFalse("rename must change the file", sha256(file) == beforeSha)
        DexFile.open(file).use { dex ->
            assertTrue(dex.classDescriptors().contains("Lcom/test/Baz;"))
            assertFalse(dex.classDescriptors().contains("Lcom/test/Foo;"))
            // The class's own methods are still found under the new
            // descriptor, and their references render with it.
            val methods = dex.methodsWithCode("Lcom/test/Baz;")
            assertEquals(2, methods.size)
            val hello = methods.first { it.sig.name == "hello" }
            assertTrue(dex.methodAt(hello.methodIndex).startsWith("Lcom/test/Baz;->"))
            // The annotation whose type IS the class followed the rename.
            val anns = dex.annotationsOfClass("Lcom/test/Baz;")
            assertTrue(anns.classAnnotations.any { it.text.startsWith("@Lcom/test/Baz;") })
            assertChecksumsValid(file.readBytes())
        }
    }

    @Test
    fun `rename shared method name renames all of them`() {
        val file = writeDex(sharedDex())
        DexFile.open(file).use { dex ->
            val fooHello = dex.methodsWithCode("Lcom/test/Foo;").first { it.sig.name == "hello" }
            val idx = dex.stringIndexOfMethod(fooHello.methodIndex)
            renameDexName(file, idx, DexRenameKind.METHOD, "hello", "greet")
        }
        DexFile.open(file).use { dex ->
            assertTrue(dex.methodsWithCode("Lcom/test/Foo;").any { it.sig.name == "greet" })
            assertTrue(dex.methodsWithCode("Lcom/test/Bar;").any { it.sig.name == "greet" })
            assertFalse(dex.methodsWithCode("Lcom/test/Foo;").any { it.sig.name == "hello" })
            assertFalse(dex.methodsWithCode("Lcom/test/Bar;").any { it.sig.name == "hello" })
            // The constructor in the same class was not touched.
            assertTrue(dex.methodsWithCode("Lcom/test/Foo;").any { it.sig.name == "<init>" })
            assertChecksumsValid(file.readBytes())
        }
    }

    @Test
    fun `rename shared field name renames all of them`() {
        val file = writeDex(sharedDex())
        DexFile.open(file).use { dex ->
            val count = dex.fieldsOfClass("Lcom/test/Foo;").first { it.name == "count" }
            val idx = dex.stringIndexOfField(count.fieldIndex)
            renameDexName(file, idx, DexRenameKind.FIELD, "count", "total")
        }
        DexFile.open(file).use { dex ->
            assertTrue(dex.fieldsOfClass("Lcom/test/Foo;").any { it.name == "total" })
            assertTrue(dex.fieldsOfClass("Lcom/test/Bar;").any { it.name == "total" })
            assertFalse(dex.fieldsOfClass("Lcom/test/Foo;").any { it.name == "count" })
            assertFalse(dex.fieldsOfClass("Lcom/test/Bar;").any { it.name == "count" })
            // The other field in the same class was not touched.
            assertTrue(dex.fieldsOfClass("Lcom/test/Foo;").any { it.name == "flag" })
            assertChecksumsValid(file.readBytes())
        }
    }

    @Test
    fun `rename to a name already in the pool leaves the file untouched`() {
        val file = writeDex(sharedDex())
        val beforeSha = sha256(file)
        DexFile.open(file).use { dex ->
            val hello = dex.methodsWithCode("Lcom/test/Foo;").first { it.sig.name == "hello" }
            val idx = dex.stringIndexOfMethod(hello.methodIndex)
            // "note" is only an annotation value in the pool, not a
            // method name: still refused, or the pool would hold
            // the value twice.
            assertThrows(DexEditException::class.java) {
                renameDexName(file, idx, DexRenameKind.METHOD, "hello", "note")
            }
        }
        assertEquals("refused rename must not touch the file", beforeSha, sha256(file))
    }

    @Test
    fun `rename with an illegal name leaves the file untouched`() {
        val file = writeDex(sharedDex())
        val beforeSha = sha256(file)
        DexFile.open(file).use { dex ->
            val hello = dex.methodsWithCode("Lcom/test/Foo;").first { it.sig.name == "hello" }
            val idx = dex.stringIndexOfMethod(hello.methodIndex)
            assertThrows(DexEditException::class.java) {
                renameDexName(file, idx, DexRenameKind.METHOD, "hello", "a.b")
            }
        }
        assertEquals("refused rename must not touch the file", beforeSha, sha256(file))
    }

    @Test
    fun `rename a constructor leaves the file untouched`() {
        val file = writeDex(sharedDex())
        val beforeSha = sha256(file)
        DexFile.open(file).use { dex ->
            val init = dex.methodsWithCode("Lcom/test/Foo;").first { it.sig.name == "<init>" }
            val idx = dex.stringIndexOfMethod(init.methodIndex)
            assertThrows(DexEditException::class.java) {
                renameDexName(file, idx, DexRenameKind.METHOD, "<init>", "setup")
            }
        }
        assertEquals("refused rename must not touch the file", beforeSha, sha256(file))
    }

    // ---- real-APK regression (same pattern as DexEditorTest) ----

    private fun findSelfApk(): File? {
        val prop = System.getProperty("txmanager.selfApk", "")
        if (prop.isNotEmpty()) {
            val f = File(prop)
            if (f.isFile) return f
        }
        val dirs = listOf(
            File("../../release-staging"),
            File("../../../release-staging"),
            File(
                (System.getenv("HOME") ?: System.getProperty("user.home")) +
                    "/workspace/manager-project/release-staging"
            )
        )
        val apks = dirs.filter { it.isDirectory }
            .flatMap { dir -> dir.listFiles()?.toList().orEmpty() }
            .filter { it.isFile && it.name.startsWith("TXManager-v") && it.name.endsWith(".apk") }
        if (apks.isEmpty()) return null
        fun versionKey(name: String): String {
            val v = name.removePrefix("TXManager-v").removeSuffix(".apk")
            return v.split(".", "-")
                .joinToString(".") { (it.toIntOrNull() ?: 0).toString().padStart(6, '0') }
        }
        return apks.maxByOrNull { versionKey(it.name) }
    }

    private fun findTestKeystore(): File? {
        val prop = System.getProperty("txmanager.keystore", "")
        if (prop.isNotEmpty()) {
            val f = File(prop)
            if (f.isFile) return f
        }
        val candidates = listOf(
            File("../../tools/test-signing.keystore"),
            File("../../../tools/test-signing.keystore"),
            File(
                (System.getenv("HOME") ?: System.getProperty("user.home")) +
                    "/workspace/manager-project/repo/tools/test-signing.keystore"
            )
        )
        return candidates.firstOrNull { it.isFile }
    }

    private fun loadTestKey(): RepackSigningKey? {
        val keystore = findTestKeystore() ?: return null
        return FileInputStream(keystore).use { input ->
            loadRepackSigningKey(input, "tuxunqr".toCharArray())
        }
    }

    /** Copy the APK, extract its classes.dex, rename one name, and
     *  repack the copy with the edited dex. The original APK must
     *  come out byte-identical. [locate] finds the pool index of
     *  the name to rename; [check] verifies the new name landed in
     *  the right place. */
    private fun realApkRename(
        kind: DexRenameKind,
        oldValue: String,
        newValue: String,
        workName: String,
        locate: (DexFile) -> Int,
        check: (DexFile) -> Unit
    ) {
        val apk = findSelfApk()
        assumeTrue("self APK not present (local-only regression test)", apk != null)
        val key = loadTestKey()
        assumeTrue("test keystore not present", key != null)
        val work = temp.newFolder(workName)
        val copy = File(work, "copy.apk")
        apk!!.copyTo(copy)
        val beforeSha = sha256(copy)
        val dexFile = File(work, "classes.dex")
        ZipFile(copy).use { zip ->
            val entry = zip.getEntry("classes.dex")
                ?: throw AssertionError("no classes.dex in APK")
            zip.getInputStream(entry).use { input ->
                dexFile.outputStream().use { output -> input.copyTo(output) }
            }
        }
        val idx = DexFile.open(dexFile).use { locate(it) }
        assertTrue("target name not found in pool: $oldValue", idx >= 0)
        renameDexName(dexFile, idx, kind, oldValue, newValue)
        DexFile.open(dexFile).use { dex ->
            check(dex)
            assertChecksumsValid(dexFile.readBytes())
        }
        val out = File(work, "copy-repacked.apk")
        // Repacking runs the three self-checks (v2 signature,
        // 4-byte and 16KB alignment) inside.
        repackApkWithBackup(copy, null, null, out, key!!, mapOf("classes.dex" to dexFile))
        assertTrue(out.exists())
        assertTrue(out.length() > 0)
        assertEquals("original APK untouched", beforeSha, sha256(copy))
        assertEquals("original APK untouched", beforeSha, sha256(apk))
    }

    @Test
    fun `real apk rename class`() {
        realApkRename(
            DexRenameKind.CLASS,
            "Lcom/tuxunmanager/android/DexStringInfo;",
            "Lcom/tuxunmanager/android/DexStringInfoX;",
            "rename-class",
            locate = { dex -> dex.stringIndexOfClass("Lcom/tuxunmanager/android/DexStringInfo;") },
            check = { dex ->
                assertTrue(
                    dex.classDescriptors()
                        .contains("Lcom/tuxunmanager/android/DexStringInfoX;")
                )
                assertFalse(
                    dex.classDescriptors()
                        .contains("Lcom/tuxunmanager/android/DexStringInfo;")
                )
                // The data class's methods are still found under
                // the new descriptor.
                assertTrue(
                    dex.methodsWithCode("Lcom/tuxunmanager/android/DexStringInfoX;").isNotEmpty()
                )
                assertEquals(dex.classCount, dex.classDescriptors().size)
            }
        )
    }

    @Test
    fun `real apk rename method`() {
        realApkRename(
            DexRenameKind.METHOD,
            "dexNewStringTotalBytes",
            "dexNewStringTotalBytesX",
            "rename-method",
            locate = { dex ->
                // R8 merged the top-level DexEditorKt functions
                // into CrashLog (horizontal class merging), so
                // do not hard-code the owner class: scan every
                // class for the method name (share count is 1,
                // so it is unique).
                val owner = dex.classDescriptors().firstOrNull { desc ->
                    dex.methodsWithCode(desc)
                        .any { it.sig.name == "dexNewStringTotalBytes" }
                } ?: throw AssertionError("method not found in any class")
                val entry = dex.methodsWithCode(owner)
                    .first { it.sig.name == "dexNewStringTotalBytes" }
                dex.stringIndexOfMethod(entry.methodIndex)
            },
            check = { dex ->
                val names = dex.classDescriptors().flatMap { desc ->
                    dex.methodsWithCode(desc).map { it.sig.name }
                }
                assertTrue(names.contains("dexNewStringTotalBytesX"))
                assertFalse(names.contains("dexNewStringTotalBytes"))
            }
        )
    }

    @Test
    fun `real apk rename field`() {
        realApkRename(
            DexRenameKind.FIELD,
            "oldSpan",
            "oldSpanX",
            "rename-field",
            locate = { dex ->
                val entry = dex.fieldsOfClass("Lcom/tuxunmanager/android/DexStringInfo;")
                    .first { it.name == "oldSpan" }
                dex.stringIndexOfField(entry.fieldIndex)
            },
            check = { dex ->
                val names = dex.fieldsOfClass("Lcom/tuxunmanager/android/DexStringInfo;")
                    .map { it.name }
                assertTrue(names.contains("oldSpanX"))
                assertFalse(names.contains("oldSpan"))
            }
        )
    }
}

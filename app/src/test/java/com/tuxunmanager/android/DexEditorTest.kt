package com.tuxunmanager.android

import java.io.File
import java.io.FileInputStream
import java.security.MessageDigest
import java.util.zip.Adler32
import java.util.zip.ZipFile
import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Assume.assumeTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder

class DexEditorTest {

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

    /**
     * A dex with everything the rebuild has to shift: methods with
     * code and debug info (debug_info_off is a fixed u32, code_off
     * is a uleb128), class / field / method / parameter annotations,
     * a call site and a method handle (map list entries). The
     * string pool holds the edit targets: a method named "hello",
     * an annotation value "short", and unicode values.
     */
    private fun richDex(alignStrings: Boolean = true): ByteArray {
        val builder = DexBuilder()
        builder.alignStrings = alignStrings
        builder.addClass(
            TestClass(
                "Lcom/test/Foo;",
                methods = listOf(
                    TestMethod(
                        "hello", "V",
                        codeInsns = intArrayOf(0x0e00, 0x0e01),
                        debugInfo = byteArrayOf(0x0A, 0x00, 0x0A, 0x00),
                        annotations = listOf(
                            TestAnnotation(
                                "Lcom/test/Ann;",
                                members = listOf("value" to TestStr("short"))
                            )
                        )
                    ),
                    TestMethod(
                        "run", "V", listOf("I"),
                        codeInsns = intArrayOf(0x0e00),
                        paramAnnotations = listOf(
                            listOf(TestAnnotation("Lcom/test/Ann;"))
                        )
                    )
                ),
                fields = listOf(
                    TestField(
                        "count", "I",
                        annotations = listOf(TestAnnotation("Lcom/test/Ann;"))
                    )
                ),
                classAnnotations = listOf(
                    TestAnnotation(
                        "Lcom/test/Ann;",
                        members = listOf("note" to TestStr("你好世界"))
                    )
                )
            )
        )
        builder.addClass(
            TestClass(
                "Lcom/test/Bar;",
                methods = listOf(
                    TestMethod(
                        "emoji", "Ljava/lang/String;",
                        codeInsns = intArrayOf(0x0e00),
                        annotations = listOf(
                            TestAnnotation(
                                "Lcom/test/Ann;",
                                members = listOf(
                                    "e" to TestStr("😀笑"),
                                    "nul" to TestStr("a\u0000b")
                                )
                            )
                        )
                    )
                )
            )
        )
        builder.addMethodHandle(0, 0)
        builder.addCallSite(
            listOf(CallSiteString("call-string"), CallSiteInt(7), CallSiteHandle(0))
        )
        return builder.build()
    }

    /** The full pre-edit picture, for comparing after an edit. */
    private class DexSnapshot(val dex: DexFile, val fileSize: Long) {
        val strings = (0 until dex.stringCount).map { dex.stringAt(it) }
        val classCount = dex.classCount
        val methodCount = dex.methodCount
        val annotationTexts = dex.classDescriptors().associateWith { descriptor ->
            val ann = dex.annotationsOfClass(descriptor)
            ann.classAnnotations.map { it.text } +
                ann.fieldAnnotations.values.flatten().map { it.text } +
                ann.methodAnnotations.values.flatten().map { it.text } +
                ann.paramAnnotations.values
                    .flatMap { perParam -> perParam.values.flatten() }
                    .map { it.text }
        }
        val codeOffs = dex.classDescriptors().associateWith { descriptor ->
            dex.methodsWithCode(descriptor)
                .filter { it.codeOff != 0L }
                .associate { it.methodIndex to it.codeOff }
        }
        val codeInsns = dex.classDescriptors().associateWith { descriptor ->
            dex.methodsWithCode(descriptor)
                .filter { it.codeOff != 0L }
                .associate { it.methodIndex to dex.readCode(it.codeOff).insns.toList() }
        }
        val codeLines = dex.classDescriptors().associateWith { descriptor ->
            dex.methodsWithCode(descriptor)
                .filter { it.codeOff != 0L }
                .associate { it.methodIndex to dex.readCode(it.codeOff).lineByPc }
        }
        val callSite = dex.callSiteAt(0)
        val methodHandle = dex.methodHandleAt(0)
    }

    private fun assertSnapshotUnchanged(
        before: DexSnapshot,
        file: File,
        changedIndex: Int,
        newValue: String
    ) {
        DexFile.open(file).use { dex ->
            assertEquals(before.strings.size, dex.stringCount)
            for (i in before.strings.indices) {
                val want = if (i == changedIndex) newValue else before.strings[i]
                assertEquals("string $i", want, dex.stringAt(i))
            }
            assertEquals(before.classCount, dex.classCount)
            assertEquals(before.methodCount, dex.methodCount)
            for (descriptor in before.annotationTexts.keys) {
                val ann = dex.annotationsOfClass(descriptor)
                val texts = ann.classAnnotations.map { it.text } +
                    ann.fieldAnnotations.values.flatten().map { it.text } +
                    ann.methodAnnotations.values.flatten().map { it.text } +
                    ann.paramAnnotations.values
                        .flatMap { perParam -> perParam.values.flatten() }
                        .map { it.text }
                // Annotation text changes only when the edited string
                // itself is an annotation value.
                val expect = before.annotationTexts[descriptor]!!.map { text ->
                    if (changedIndex >= 0 && before.strings[changedIndex] in text) {
                        text.replace(before.strings[changedIndex], newValue)
                    } else {
                        text
                    }
                }
                assertEquals("annotations of $descriptor", expect, texts)
            }
            val delta = file.length().toInt() - before.fileSize
            for ((descriptor, offs) in before.codeOffs) {
                val after = dex.methodsWithCode(descriptor)
                    .filter { it.codeOff != 0L }
                    .associate { it.methodIndex to it.codeOff }
                for ((methodIndex, oldOff) in offs) {
                    assertEquals(
                        "code_off of $descriptor#$methodIndex",
                        oldOff + delta, after[methodIndex]
                    )
                }
            }
            for ((descriptor, insns) in before.codeInsns) {
                for ((methodIndex, oldInsns) in insns) {
                    val entry = dex.methodsWithCode(descriptor)
                        .first { it.methodIndex == methodIndex }
                    assertEquals(
                        "code of $descriptor#$methodIndex",
                        oldInsns, dex.readCode(entry.codeOff).insns.toList()
                    )
                }
            }
            for ((descriptor, lines) in before.codeLines) {
                for ((methodIndex, oldLines) in lines) {
                    val entry = dex.methodsWithCode(descriptor)
                        .first { it.methodIndex == methodIndex }
                    assertEquals(
                        "debug lines of $descriptor#$methodIndex",
                        oldLines, dex.readCode(entry.codeOff).lineByPc
                    )
                }
            }
            assertEquals(before.callSite, dex.callSiteAt(0))
            assertEquals(before.methodHandle, dex.methodHandleAt(0))
        }
    }

    @Test
    fun `mutf8 decoder round-trips tricky strings`() {
        val values = listOf(
            "",
            "hello",
            "你好世界",
            "😀笑",
            "a\u0000b",
            "x".repeat(200),
            "y".repeat(20000)
        )
        for (value in values) {
            val bytes = arscEncodeMutf8(value)
            val (decoded, consumed) = dexDecodeMutf8(bytes, 0, value.length)
            assertEquals(value, decoded)
            assertEquals(bytes.size, consumed)
        }
        // The uleb128 length is the UTF-16 code unit count, so the
        // total item size is header + payload + NUL: "hello" takes
        // 1 + 5 + 1, a 200-char string takes 2 + 200 + 1, a
        // 20000-char string takes 3 + 20000 + 1.
        assertEquals(7, dexNewStringTotalBytes("hello"))
        assertEquals(203, dexNewStringTotalBytes("x".repeat(200)))
        assertEquals(20004, dexNewStringTotalBytes("y".repeat(20000)))
    }

    @Test
    fun `pool string info reports chars bytes and span`() {
        val file = writeDex(richDex())
        DexFile.open(file).use { dex ->
            val idx = findString(dex, "hello")
            assertTrue(idx >= 0)
            val info = dexPoolStringInfo(file, idx)
            // "hello": 5 chars, 5 MUTF-8 bytes, 1-byte length + 5 + NUL.
            assertEquals(5, info.oldCharLength)
            assertEquals(5, info.oldByteLength)
            assertEquals(7, info.oldSpan)
            assertEquals(7, dexNewStringTotalBytes("hello"))
            assertEquals(4, dexNewStringTotalBytes("hi"))
        }
    }

    @Test
    fun `in-place edit rewrites a same-size value and leaves everything else alone`() {
        // In place only happens on an exact byte-size fit: a shorter
        // value would leave leftover bytes between this item and the
        // next, and the dex verifier reads string data as one
        // gapless run (dexdump fails the file either way).
        val file = writeDex(richDex())
        val before = DexFile.open(file).use { DexSnapshot(it, file.length()) }
        val beforeBytes = file.readBytes()
        val beforeSize = file.length()
        val idx = DexFile.open(file).use { findString(it, "hello") }
        assertTrue(idx >= 0)
        editDexString(file, idx, "hellx")
        assertSnapshotUnchanged(before, file, idx, "hellx")
        // In place: the file size does not change.
        assertEquals(beforeSize, file.length())
        assertChecksumsValid(file.readBytes())
        assertTrue(!beforeBytes.contentEquals(file.readBytes()))
    }

    @Test
    fun `shorter value rebuilds the pool and shrinks the file`() {
        val file = writeDex(richDex())
        val beforeSize = file.length()
        val before = DexFile.open(file).use { dex -> DexSnapshot(dex, file.length()) }
        val idx = DexFile.open(file).use { findString(it, "hello") }
        assertTrue(idx >= 0)
        editDexString(file, idx, "hi")
        assertSnapshotUnchanged(before, file, idx, "hi")
        // The rebuild shrinks the file by a multiple of 4.
        val delta = file.length() - beforeSize
        assertTrue(delta < 0)
        assertEquals(0, delta % 4)
        assertChecksumsValid(file.readBytes())
    }

    @Test
    fun `rebuild lengthens a string and shifts code and annotations with it`() {
        val file = writeDex(richDex())
        val beforeSize = file.length()
        val before = DexFile.open(file).use { dex -> DexSnapshot(dex, file.length()) }
        val idx = DexFile.open(file).use { findString(it, "short") }
        assertTrue(idx >= 0)
        editDexString(file, idx, "a much longer annotation value here")
        assertSnapshotUnchanged(before, file, idx, "a much longer annotation value here")
        // The rebuild grows the file by a multiple of 4.
        val delta = file.length() - beforeSize
        assertTrue(delta > 0)
        assertEquals(0, delta % 4)
        assertChecksumsValid(file.readBytes())
    }

    @Test
    fun `rebuild works on packed string data`() {
        val file = writeDex(richDex(alignStrings = false))
        val before = DexFile.open(file).use { dex -> DexSnapshot(dex, file.length()) }
        val idx = DexFile.open(file).use { findString(it, "short") }
        assertTrue(idx >= 0)
        editDexString(file, idx, "a much longer annotation value here")
        assertSnapshotUnchanged(before, file, idx, "a much longer annotation value here")
        assertChecksumsValid(file.readBytes())
    }

    @Test
    fun `edit to a longer unicode value rebuilds and keeps the value`() {
        val file = writeDex(richDex())
        val idx = DexFile.open(file).use { findString(it, "你好世界") }
        assertTrue(idx >= 0)
        editDexString(file, idx, "你好世界😀再长一点点")
        DexFile.open(file).use { dex ->
            assertEquals("你好世界😀再长一点点", dex.stringAt(idx))
        }
        DexFile.open(file).use { dex ->
            val idx = findString(dex, "你好世界😀再长一点点")
            assertTrue(idx >= 0)
            assertEquals("😀笑", dex.stringAt(findString(dex, "😀笑")))
            assertEquals("a\u0000b", dex.stringAt(findString(dex, "a\u0000b")))
        }
        assertChecksumsValid(file.readBytes())
    }

    @Test
    fun `edit rejects an out-of-range string index`() {
        val file = writeDex(richDex())
        assertThrows(DexEditException::class.java) {
            editDexString(file, -1, "x")
        }
        DexFile.open(file).use { dex ->
            assertThrows(DexEditException::class.java) {
                editDexString(file, dex.stringCount, "x")
            }
        }
    }

    @Test
    fun `rebuild refuses a string region with non-alignment gaps`() {
        val file = writeDex(gappedDex())
        val before = file.readBytes()
        val idx = DexFile.open(file).use { findString(it, "bbb") }
        assertTrue(idx >= 0)
        assertThrows(DexEditException::class.java) {
            editDexString(file, idx, "bbbbbbbb")
        }
        assertTrue(file.readBytes().contentEquals(before))
    }

    /**
     * A minimal dex whose string data has a 1-byte gap between two
     * items: not packed, and the item after the gap does not sit on
     * a 4-byte boundary relative to the region start, so it is not
     * alignment padding either. The file still parses (every string
     * decodes), but a longer edit must refuse rather than rebuild
     * around an unknown gap.
     */
    private fun gappedDex(): ByteArray {
        val strings = listOf(
            "Lcom/test/Gap;", "Ljava/lang/Object;", "V", "aaa", "bbb", "ccc"
        )
        val out = LEWriter()
        out.bytes("dex\n035\u0000".toByteArray(Charsets.US_ASCII))
        out.u32(0)
        repeat(20) { out.u8(0) }
        val headerSize = 112
        val stringIdsOff = headerSize
        val typeIdsOff = stringIdsOff + strings.size * 4
        val protoIdsOff = typeIdsOff + 3 * 4
        val classDefsOff = protoIdsOff + 12
        val dataOff = classDefsOff + 32
        // String items in file order, with a 1-byte gap before "bbb".
        var pos = dataOff
        val offsets = IntArray(strings.size)
        for (i in strings.indices) {
            if (strings[i] == "bbb") pos += 1 // the gap
            offsets[i] = pos
            pos += 1 + arscEncodeMutf8(strings[i]).size + 1
        }
        val fileSize = pos
        out.u32(fileSize)
        out.u32(112)
        out.u32(0x12345678)
        out.u32(0)
        out.u32(0)
        out.u32(0) // map_off: no map list
        out.u32(strings.size)
        out.u32(stringIdsOff)
        out.u32(3)
        out.u32(typeIdsOff)
        out.u32(1)
        out.u32(protoIdsOff)
        out.u32(0)
        out.u32(classDefsOff)
        out.u32(0)
        out.u32(classDefsOff)
        out.u32(1)
        out.u32(classDefsOff)
        out.u32(fileSize - dataOff)
        out.u32(dataOff)
        for (off in offsets) out.u32(off)
        // type_ids: Gap, Object, V
        out.u32(0)
        out.u32(1)
        out.u32(2)
        // proto_ids: shorty "V", return type "V", no params
        out.u32(2)
        out.u32(2)
        out.u32(0)
        // class_defs: Gap extends Object, nothing else
        out.u32(0)
        out.u32(1)
        out.u32(1)
        out.u32(0)
        out.u32(0)
        out.u32(0)
        out.u32(0)
        out.u32(0)
        // string data
        for (i in strings.indices) {
            if (strings[i] == "bbb") out.u8(0) // the gap byte
            out.uleb128(strings[i].length)
            out.bytes(arscEncodeMutf8(strings[i]))
            out.u8(0)
        }
        return out.toByteArray()
    }

    @Test
    fun `rebuild refuses when a code offset would change uleb128 width`() {
        // One long string puts the code just below the 2-byte
        // uleb128 ceiling (16384); lengthening it pushes the code
        // over, so the code_off would need 3 bytes instead of 2.
        val pad = "P".repeat(15000)
        val builder = DexBuilder()
        builder.alignStrings = false
        builder.addClass(
            TestClass(
                "Lcom/test/Big;",
                methods = listOf(TestMethod("go", "V", codeInsns = intArrayOf(0x0e00)))
            )
        )
        builder.addClass(
            TestClass(
                "Lcom/test/Holder;",
                classAnnotations = listOf(
                    TestAnnotation(
                        "Lcom/test/Ann;",
                        members = listOf("pad" to TestStr(pad))
                    )
                )
            )
        )
        val file = writeDex(builder.build())
        DexFile.open(file).use { dex ->
            val codeOff = dex.methodsWithCode("Lcom/test/Big;")
                .first().codeOff
            assertTrue("setup: code below the uleb128 boundary", codeOff in 1 until 16384)
            val idx = findString(dex, pad)
            assertTrue(idx >= 0)
            val grow = (16384 - codeOff.toInt()) + 10
            val before = file.readBytes()
            assertThrows(DexEditException::class.java) {
                editDexString(file, idx, pad + "Q".repeat(grow))
            }
            assertTrue(file.readBytes().contentEquals(before))
        }
    }

    // ---- real-APK regression (same pattern as RepackTest) ----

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

    /** Copy the APK, extract its classes.dex, edit one string, and
     *  repack the copy with the edited dex. The original APK must
     *  come out byte-identical. */
    private fun realApkEdit(
        oldValue: String,
        newValue: String,
        workName: String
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
        val beforeSize = dexFile.length()
        val idx = DexFile.open(dexFile).use { findString(it, oldValue) }
        assertTrue("target string not in pool: $oldValue", idx >= 0)
        editDexString(dexFile, idx, newValue)
        DexFile.open(dexFile).use { dex ->
            assertEquals(newValue, dex.stringAt(idx))
            assertTrue(findString(dex, newValue) >= 0)
        }
        if (newValue.length > oldValue.length) {
            assertTrue("rebuild grows the dex", dexFile.length() > beforeSize)
        } else {
            assertEquals("in-place keeps the size", beforeSize, dexFile.length())
        }
        assertChecksumsValid(dexFile.readBytes())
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
    fun `real apk short edit rewrites a dex string in place and repacks`() {
        // "classes.dex" (11 chars) -> "classes.dey" (11 chars):
        // exact byte-size fit, so this is the in-place path. The
        // new value must sort into the same pool slot: between
        // "classes" and "classes\\d*\\.dex".
        realApkEdit("classes.dex", "classes.dey", "short")
    }

    @Test
    fun `real apk long edit rebuilds the string pool and repacks`() {
        // "resources.arsc" (14 chars) -> a 42-char value: longer
        // than the old item, so this is the rebuild path. The new
        // value must sort into the same pool slot: between
        // "resources-" and "resources.arsc not found in archive"
        // (it differs at index 12, 'b' < 's').
        realApkEdit(
            "resources.arsc",
            "resources.arb.test-longer-value-0123456789",
            "long"
        )
    }

    @Test
    fun `real apk edit that would break the pool order is refused`() {
        // "classes.dex" -> "cls.dex" sorts after the next pool
        // entry ("classes\\d*\\.dex"), so the dex verifier would
        // reject the file: refuse and leave the file untouched.
        val apk = findSelfApk()
        assumeTrue("self APK not present (local-only regression test)", apk != null)
        val work = temp.newFolder("refuse")
        val copy = File(work, "copy.apk")
        apk!!.copyTo(copy)
        val dexFile = File(work, "classes.dex")
        ZipFile(copy).use { zip ->
            zip.getInputStream(zip.getEntry("classes.dex")).use { input ->
                dexFile.outputStream().use { output -> input.copyTo(output) }
            }
        }
        val beforeBytes = dexFile.readBytes()
        val idx = DexFile.open(dexFile).use { findString(it, "classes.dex") }
        assertTrue(idx >= 0)
        assertThrows(DexEditException::class.java) {
            editDexString(dexFile, idx, "cls.dex")
        }
        assertTrue(beforeBytes.contentEquals(dexFile.readBytes()))
    }
}

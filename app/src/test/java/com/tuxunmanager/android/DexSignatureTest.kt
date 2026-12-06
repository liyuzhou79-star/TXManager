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

class DexSignatureTest {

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

    // ---- javaToDescriptor / isValidDexDescriptor / dexShortyOf ----

    @Test
    fun `java type converts primitives classes and arrays`() {
        assertEquals("I", javaToDescriptor("int"))
        assertEquals("J", javaToDescriptor("long"))
        assertEquals("Z", javaToDescriptor("boolean"))
        assertEquals("V", javaToDescriptor("void"))
        assertEquals("D", javaToDescriptor("double"))
        assertEquals("Ljava/lang/String;", javaToDescriptor("String"))
        assertEquals("Ljava/lang/String;", javaToDescriptor("java.lang.String"))
        assertEquals("Lcom/foo/Bar;", javaToDescriptor("com.foo.Bar"))
        assertEquals("[Ljava/lang/String;", javaToDescriptor("String[]"))
        assertEquals("[[I", javaToDescriptor("int[][]"))
        assertEquals("[[Ljava/lang/Object;", javaToDescriptor("java.lang.Object[][]"))
    }

    @Test
    fun `java type rejects blank and non java text`() {
        assertEquals(null, javaToDescriptor(""))
        assertEquals(null, javaToDescriptor("   "))
        assertEquals(null, javaToDescriptor("1abc"))
        assertEquals(null, javaToDescriptor("a b"))
        assertEquals(null, javaToDescriptor("[]"))
        assertEquals(null, javaToDescriptor("int[ ]"))
        assertEquals(null, javaToDescriptor("com..Foo"))
        assertEquals(null, javaToDescriptor(".Foo"))
        assertEquals(null, javaToDescriptor("Foo."))
    }

    @Test
    fun `descriptor validation accepts and rejects`() {
        assertTrue(isValidDexDescriptor("I"))
        assertTrue(isValidDexDescriptor("V"))
        assertTrue(isValidDexDescriptor("Ljava/lang/String;"))
        assertTrue(isValidDexDescriptor("[Ljava/lang/String;"))
        assertTrue(isValidDexDescriptor("[[I"))
        assertFalse(isValidDexDescriptor(""))
        assertFalse(isValidDexDescriptor("X"))
        assertFalse(isValidDexDescriptor("[V"))
        assertFalse(isValidDexDescriptor("Lcom/foo/Bar"))
        assertFalse(isValidDexDescriptor("L;"))
        assertFalse(isValidDexDescriptor("I;"))
        assertFalse(isValidDexDescriptor("["))
    }

    @Test
    fun `shorty letters follow the primitive or L rule`() {
        assertEquals("IL", dexShortyOf("I", listOf("Ljava/lang/String;")))
        assertEquals("V", dexShortyOf("V", emptyList()))
        assertEquals("LIJ", dexShortyOf("Ljava/lang/String;", listOf("I", "J")))
        // Arrays are L, never '[' (the v0.1.43 probe-B lesson).
        assertEquals("L", dexShortyOf("[I", emptyList()))
        assertEquals("LL", dexShortyOf("[Ljava/lang/String;", listOf("[[I")))
    }

    // ---- validateDexSignature, one case per problem ----

    private fun check(
        methodName: String = "a",
        newReturnType: String = "V",
        newParamTypes: List<String> = listOf("Ljava/lang/String;"),
        oldParamCount: Int = 1,
        newReturnIdx: Int = 4,
        newParamIdx: List<Int> = listOf(3),
        siblingSignatures: List<Pair<String, String>> = emptyList(),
        hasDebugInfo: Boolean = false,
        hasParamAnnotations: Boolean = false,
        protoSorted: Boolean = true,
        poolSorted: Boolean = true,
        hasMap: Boolean = true,
        targetProtoExists: Boolean = true,
        targetTypeListExists: Boolean = true,
        shortyExists: Boolean = true
    ): DexSignatureProblem? = validateDexSignature(
        methodName, newReturnType, newParamTypes, oldParamCount,
        newReturnIdx, newParamIdx, siblingSignatures,
        hasDebugInfo, hasParamAnnotations, protoSorted, poolSorted,
        hasMap, targetProtoExists, targetTypeListExists, shortyExists
    )

    @Test
    fun `validate refuses empty types`() {
        assertEquals(DexSignatureProblem.EMPTY_TYPE, check(newReturnType = ""))
        assertEquals(
            DexSignatureProblem.EMPTY_TYPE,
            check(newParamTypes = listOf("Ljava/lang/String;", ""))
        )
    }

    @Test
    fun `validate refuses clinit and bad init return`() {
        assertEquals(DexSignatureProblem.CLINIT, check(methodName = "<clinit>"))
        assertEquals(
            DexSignatureProblem.INIT_RETURN,
            check(methodName = "<init>", newReturnType = "I")
        )
        assertEquals(
            null,
            check(methodName = "<init>", newReturnType = "V")
        )
    }

    @Test
    fun `validate refuses bad descriptors and void parameters`() {
        assertEquals(
            DexSignatureProblem.INVALID_DESCRIPTOR,
            check(newReturnType = "X")
        )
        assertEquals(
            DexSignatureProblem.INVALID_DESCRIPTOR,
            check(newParamTypes = listOf("[V"))
        )
        assertEquals(
            DexSignatureProblem.VOID_PARAMETER,
            check(newParamTypes = listOf("V"))
        )
        assertEquals(
            DexSignatureProblem.TOO_MANY_PARAMS,
            check(newParamTypes = List(33) { "I" })
        )
    }

    @Test
    fun `validate refuses a type that is not in the dex`() {
        assertEquals(DexSignatureProblem.TYPE_NOT_IN_DEX, check(newReturnIdx = -1))
        assertEquals(
            DexSignatureProblem.TYPE_NOT_IN_DEX,
            check(newParamIdx = listOf(3, -1))
        )
    }

    @Test
    fun `validate refuses a collision with a same class sibling`() {
        assertEquals(
            DexSignatureProblem.COLLISION,
            check(
                newReturnType = "V",
                newParamTypes = emptyList(),
                siblingSignatures = listOf("a" to "()V")
            )
        )
        // Same signature under another name is not a collision.
        assertEquals(
            null,
            check(
                newReturnType = "V",
                newParamTypes = emptyList(),
                siblingSignatures = listOf("b" to "()V")
            )
        )
    }

    @Test
    fun `validate refuses a parameter count change with debug info or param annotations`() {
        assertEquals(
            DexSignatureProblem.DEBUG_INFO,
            check(
                newParamTypes = listOf("Ljava/lang/String;", "I"),
                oldParamCount = 1,
                hasDebugInfo = true
            )
        )
        assertEquals(
            DexSignatureProblem.PARAM_ANNOTATIONS,
            check(
                newParamTypes = listOf("Ljava/lang/String;", "I"),
                oldParamCount = 1,
                hasParamAnnotations = true
            )
        )
        // Same count with debug info is fine.
        assertEquals(
            null,
            check(hasDebugInfo = true, hasParamAnnotations = true)
        )
    }

    @Test
    fun `validate refuses unsorted tables and a missing map`() {
        assertEquals(DexSignatureProblem.PROTO_UNSORTED, check(protoSorted = false))
        assertEquals(
            DexSignatureProblem.POOL_UNSORTED,
            check(shortyExists = false, poolSorted = false)
        )
        // A missing shorty is fine when the pool is sorted.
        assertEquals(null, check(shortyExists = false, poolSorted = true))
        assertEquals(
            DexSignatureProblem.NO_MAP,
            check(targetProtoExists = false, hasMap = false)
        )
        assertEquals(
            DexSignatureProblem.NO_MAP,
            check(targetTypeListExists = false, hasMap = false)
        )
        // Reusing a proto needs no map at all.
        assertEquals(null, check(hasMap = false))
    }

    // ---- synthetic dex: protos in sorted order, one call site ----

    /** One class whose methods are created in proto-sorted order
     *  (the fixture writes protos in first-use order, so the
     *  method order is the proto order). Protos: (I,[Object]),
     *  (I,[String]), (I,[String,String]), (V,[]), (V,[String]),
     *  (J,[String]), (D,[]). The call site holds a
     *  VALUE_METHOD_TYPE (0x15) proto and is also why this dex
     *  has a map at all. */
    private fun sortedDex(): ByteArray {
        val builder = DexBuilder()
        builder.addClass(
            TestClass(
                "Lcom/test/Foo;",
                methods = listOf(
                    TestMethod(
                        "g", "I", listOf("Ljava/lang/Object;"),
                        codeInsns = intArrayOf(0x0e00)
                    ),
                    TestMethod(
                        "a", "I", listOf("Ljava/lang/String;"),
                        codeInsns = intArrayOf(0x0e00)
                    ),
                    TestMethod(
                        "b", "I",
                        listOf("Ljava/lang/String;", "Ljava/lang/String;"),
                        codeInsns = intArrayOf(0x0e00)
                    ),
                    // Overload of "a" for the collision test.
                    TestMethod(
                        "a", "V", emptyList(),
                        codeInsns = intArrayOf(0x0e00)
                    ),
                    TestMethod(
                        "c", "V", emptyList(),
                        codeInsns = intArrayOf(0x0e00)
                    ),
                    TestMethod(
                        "d", "V", listOf("Ljava/lang/String;"),
                        codeInsns = intArrayOf(0x0e00)
                    ),
                    TestMethod(
                        "e", "J", listOf("Ljava/lang/String;"),
                        codeInsns = intArrayOf(0x0e00)
                    ),
                    TestMethod(
                        "f", "D", emptyList(),
                        codeInsns = intArrayOf(0x0e00)
                    ),
                    TestMethod(
                        "<init>", "V", emptyList(),
                        codeInsns = intArrayOf(0x0e00)
                    ),
                    TestMethod(
                        "<clinit>", "V", emptyList(),
                        codeInsns = intArrayOf(0x0e00)
                    ),
                    TestMethod(
                        "dbg", "I", listOf("Ljava/lang/String;"),
                        codeInsns = intArrayOf(0x0e00),
                        debugParamNames = listOf("s")
                    ),
                    TestMethod(
                        "pann", "I", listOf("Ljava/lang/String;"),
                        codeInsns = intArrayOf(0x0e00),
                        paramAnnotations = listOf(
                            listOf(TestAnnotation("Lcom/test/Ann;"))
                        )
                    )
                )
            )
        )
        builder.addCallSite(listOf(CallSiteProto("J", listOf("Ljava/lang/String;"))))
        return builder.build()
    }

    private fun findMethod(dex: DexFile, name: String, protoSig: String): Int {
        return dex.methodsWithCode("Lcom/test/Foo;")
            .first { it.sig.name == name && dex.methodProtoSig(it.methodIndex) == protoSig }
            .methodIndex
    }

    @Test
    fun `parser accessors agree on the synthetic dex`() {
        val file = writeDex(sortedDex())
        DexFile.open(file).use { dex ->
            assertTrue(dex.protosSorted())
            assertTrue(dex.hasMap)
            // (I,[String]) is used by a, dbg and pann.
            val protoA = dex.methodProtoIndex(
                findMethod(dex, "a", "(Ljava/lang/String;)I")
            )
            assertEquals(3, dex.protoRefCount(protoA))
            assertEquals("I", dex.protoReturnType(protoA))
            assertEquals(
                listOf("Ljava/lang/String;"),
                dex.protoParamDescriptors(protoA)
            )
            assertTrue(dex.methodHasDebugInfo(findMethod(dex, "dbg", "(Ljava/lang/String;)I")))
            assertFalse(dex.methodHasDebugInfo(findMethod(dex, "a", "(Ljava/lang/String;)I")))
            assertTrue(
                dex.methodHasParamAnnotations(
                    findMethod(dex, "pann", "(Ljava/lang/String;)I")
                )
            )
            assertFalse(
                dex.methodHasParamAnnotations(
                    findMethod(dex, "a", "(Ljava/lang/String;)I")
                )
            )
            assertEquals(3, dex.typeIndexOf("Ljava/lang/String;"))
            assertEquals(-1, dex.typeIndexOf("Ljava/lang/Nope;"))
            assertTrue(dex.stringIndexOf("IL") >= 0)
            assertEquals(-1, dex.stringIndexOf("IJL"))
            assertEquals(
                "Lcom/test/Foo;",
                dex.methodClassDescriptor(
                    findMethod(dex, "a", "(Ljava/lang/String;)I")
                )
            )
        }
    }

    @Test
    fun `reuse path only repoints the method`() {
        val file = writeDex(sortedDex())
        val beforeSha = sha256(file)
        val protoCountBefore = DexFile.open(file).use { it.protoCount }
        val stringCountBefore = DexFile.open(file).use { it.stringCount }
        val idx = DexFile.open(file).use { dex ->
            findMethod(dex, "a", "(Ljava/lang/String;)I")
        }
        editDexMethodSignature(file, idx, "V", listOf("Ljava/lang/String;"))
        assertFalse("edit must change the file", sha256(file) == beforeSha)
        DexFile.open(file).use { dex ->
            assertEquals(protoCountBefore, dex.protoCount)
            assertEquals(stringCountBefore, dex.stringCount)
            assertEquals(
                "Lcom/test/Foo;->a(Ljava/lang/String;)V",
                dex.methodAt(idx)
            )
            // The siblings kept their own signatures.
            assertEquals(
                "Lcom/test/Foo;->b(Ljava/lang/String;Ljava/lang/String;)I",
                dex.methodAt(findMethod(dex, "b", "(Ljava/lang/String;Ljava/lang/String;)I"))
            )
            assertEquals(
                "Lcom/test/Foo;->e(Ljava/lang/String;)J",
                dex.methodAt(findMethod(dex, "e", "(Ljava/lang/String;)J"))
            )
            assertChecksumsValid(file.readBytes())
        }
    }

    @Test
    fun `insert proto path shifts later protos and the method type site`() {
        val file = writeDex(sortedDex())
        val callSiteBefore = DexFile.open(file).use { it.callSiteAt(0) }
        val idx = DexFile.open(file).use { dex ->
            findMethod(dex, "a", "(Ljava/lang/String;)I")
        }
        // (J,[Object]): shorty "JL" is in the pool (method e),
        // type_list [Object] exists (method g), the proto itself
        // does not — proto insert only.
        editDexMethodSignature(file, idx, "J", listOf("Ljava/lang/Object;"))
        DexFile.open(file).use { dex ->
            assertEquals(8, dex.protoCount)
            assertEquals(
                "Lcom/test/Foo;->a(Ljava/lang/Object;)J",
                dex.methodAt(idx)
            )
            // Method e still returns (String)->J: its proto index
            // moved by one when the new proto was inserted before it.
            assertEquals(
                "Lcom/test/Foo;->e(Ljava/lang/String;)J",
                dex.methodAt(findMethod(dex, "e", "(Ljava/lang/String;)J"))
            )
            // The call site's VALUE_METHOD_TYPE (0x15) site was
            // remapped too, so it still names the same proto.
            assertEquals(callSiteBefore, dex.callSiteAt(0))
            assertChecksumsValid(file.readBytes())
        }
    }

    @Test
    fun `collision refusal leaves the file untouched`() {
        val file = writeDex(sortedDex())
        val beforeSha = sha256(file)
        val idx = DexFile.open(file).use { dex ->
            findMethod(dex, "a", "(Ljava/lang/String;)I")
        }
        // The overload "a" already has (V,[]).
        assertThrows(DexEditException::class.java) {
            editDexMethodSignature(file, idx, "V", emptyList())
        }
        assertEquals("refused edit must not touch the file", beforeSha, sha256(file))
    }

    @Test
    fun `illegal descriptor refusal leaves the file untouched`() {
        val file = writeDex(sortedDex())
        val beforeSha = sha256(file)
        val idx = DexFile.open(file).use { dex ->
            findMethod(dex, "a", "(Ljava/lang/String;)I")
        }
        assertThrows(DexEditException::class.java) {
            editDexMethodSignature(file, idx, "X", listOf("Ljava/lang/String;"))
        }
        assertEquals("refused edit must not touch the file", beforeSha, sha256(file))
    }

    @Test
    fun `void parameter refusal leaves the file untouched`() {
        val file = writeDex(sortedDex())
        val beforeSha = sha256(file)
        val idx = DexFile.open(file).use { dex ->
            findMethod(dex, "a", "(Ljava/lang/String;)I")
        }
        assertThrows(DexEditException::class.java) {
            editDexMethodSignature(file, idx, "I", listOf("V"))
        }
        assertEquals("refused edit must not touch the file", beforeSha, sha256(file))
    }

    @Test
    fun `unknown type refusal leaves the file untouched`() {
        val file = writeDex(sortedDex())
        val beforeSha = sha256(file)
        val idx = DexFile.open(file).use { dex ->
            findMethod(dex, "a", "(Ljava/lang/String;)I")
        }
        assertThrows(DexEditException::class.java) {
            editDexMethodSignature(file, idx, "Ljava/lang/Nope;", listOf("Ljava/lang/String;"))
        }
        assertEquals("refused edit must not touch the file", beforeSha, sha256(file))
    }

    @Test
    fun `constructor return refusal leaves the file untouched`() {
        val file = writeDex(sortedDex())
        val beforeSha = sha256(file)
        val idx = DexFile.open(file).use { dex ->
            findMethod(dex, "<init>", "()V")
        }
        assertThrows(DexEditException::class.java) {
            editDexMethodSignature(file, idx, "I", emptyList())
        }
        assertEquals("refused edit must not touch the file", beforeSha, sha256(file))
    }

    @Test
    fun `clinit refusal leaves the file untouched`() {
        val file = writeDex(sortedDex())
        val beforeSha = sha256(file)
        val idx = DexFile.open(file).use { dex ->
            findMethod(dex, "<clinit>", "()V")
        }
        assertThrows(DexEditException::class.java) {
            editDexMethodSignature(file, idx, "I", emptyList())
        }
        assertEquals("refused edit must not touch the file", beforeSha, sha256(file))
    }

    @Test
    fun `debug info blocks a parameter count change`() {
        val file = writeDex(sortedDex())
        val beforeSha = sha256(file)
        val idx = DexFile.open(file).use { dex ->
            findMethod(dex, "dbg", "(Ljava/lang/String;)I")
        }
        assertThrows(DexEditException::class.java) {
            editDexMethodSignature(
                file, idx, "I",
                listOf("Ljava/lang/String;", "I")
            )
        }
        assertEquals("refused edit must not touch the file", beforeSha, sha256(file))
    }

    @Test
    fun `debug info allows a return type change`() {
        val file = writeDex(sortedDex())
        val idx = DexFile.open(file).use { dex ->
            findMethod(dex, "dbg", "(Ljava/lang/String;)I")
        }
        editDexMethodSignature(file, idx, "V", listOf("Ljava/lang/String;"))
        DexFile.open(file).use { dex ->
            assertEquals(
                "Lcom/test/Foo;->dbg(Ljava/lang/String;)V",
                dex.methodAt(idx)
            )
            assertChecksumsValid(file.readBytes())
        }
    }

    @Test
    fun `parameter annotations block a parameter count change`() {
        val file = writeDex(sortedDex())
        val beforeSha = sha256(file)
        val idx = DexFile.open(file).use { dex ->
            findMethod(dex, "pann", "(Ljava/lang/String;)I")
        }
        assertThrows(DexEditException::class.java) {
            editDexMethodSignature(
                file, idx, "I",
                listOf("Ljava/lang/String;", "I")
            )
        }
        assertEquals("refused edit must not touch the file", beforeSha, sha256(file))
    }

    @Test
    fun `unchanged signature is a no-op`() {
        val file = writeDex(sortedDex())
        val beforeSha = sha256(file)
        val idx = DexFile.open(file).use { dex ->
            findMethod(dex, "a", "(Ljava/lang/String;)I")
        }
        editDexMethodSignature(file, idx, "I", listOf("Ljava/lang/String;"))
        assertEquals("unchanged signature must not touch the file", beforeSha, sha256(file))
    }

    // ---- full path: a pool that is already sorted ----

    /** A dex whose string pool comes out sorted, so a missing
     *  shorty can be inserted: class "LA;", super "LAA;", one
     *  method "m" (String)->String. Pool order is
     *  LA; < LAA; < LL < Ljava/lang/String; < m. Every other
     *  string a test dex would usually hold (a primitive type
     *  string, a shorty starting below 'L') sorts before the
     *  class descriptor and would break the order, which is why
     *  this dex only uses class types. */
    private fun sortedPoolDex(): ByteArray {
        val builder = DexBuilder()
        builder.addClass(
            TestClass(
                "LA;",
                superDescriptor = "LAA;",
                methods = listOf(
                    TestMethod(
                        "m", "Ljava/lang/String;",
                        listOf("Ljava/lang/String;"),
                        codeInsns = intArrayOf(0x0e00)
                    )
                )
            )
        )
        builder.addCallSite(listOf(CallSiteInt(0)))
        return builder.build()
    }

    @Test
    fun `full path inserts shorty type list and proto`() {
        val file = writeDex(sortedPoolDex())
        DexFile.open(file).use { dex ->
            assertTrue(dex.poolSorted())
            assertTrue(dex.protosSorted())
        }
        val idx = DexFile.open(file).use { dex ->
            dex.methodsWithCode("LA;").first { it.sig.name == "m" }.methodIndex
        }
        // (String,String)->String: shorty "LLL" is not in the
        // pool, type_list [String,String] does not exist, the
        // proto does not exist — all three insertions.
        editDexMethodSignature(
            file, idx, "Ljava/lang/String;",
            listOf("Ljava/lang/String;", "Ljava/lang/String;")
        )
        DexFile.open(file).use { dex ->
            assertEquals(2, dex.protoCount)
            assertEquals(6, dex.stringCount)
            assertTrue(dex.poolSorted())
            assertTrue(dex.protosSorted())
            assertTrue(dex.stringIndexOf("LLL") >= 0)
            assertEquals(
                "LA;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;",
                dex.methodAt(idx)
            )
            assertEquals(
                listOf("Ljava/lang/String;", "Ljava/lang/String;"),
                dex.protoParamDescriptors(dex.methodProtoIndex(idx))
            )
            assertChecksumsValid(file.readBytes())
        }
    }

    // ---- real-APK regression (same pattern as DexRenameTest) ----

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

    /** Locate dexNewStringTotalBytes by scanning every class (R8
     *  merged the DexEditorKt top-level functions into CrashLog,
     *  so the owner class must not be hard-coded). */
    private fun findTargetMethod(dex: DexFile): Int {
        val owner = dex.classDescriptors().firstOrNull { desc ->
            dex.methodsWithCode(desc)
                .any { it.sig.name == "dexNewStringTotalBytes" }
        } ?: throw AssertionError("method not found in any class")
        return dex.methodsWithCode(owner)
            .first { it.sig.name == "dexNewStringTotalBytes" }.methodIndex
    }

    /** Copy the APK, extract its classes.dex, change one method's
     *  signature, and repack the copy with the edited dex. The
     *  original APK must come out byte-identical. */
    private fun realApkSignature(
        newReturn: String,
        newParams: List<String>,
        workName: String,
        check: (DexFile, Int, Int, Int) -> Unit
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
        val protoCountBefore = DexFile.open(dexFile).use { it.protoCount }
        val stringCountBefore = DexFile.open(dexFile).use { it.stringCount }
        val idx = DexFile.open(dexFile).use { findTargetMethod(it) }
        editDexMethodSignature(dexFile, idx, newReturn, newParams)
        DexFile.open(dexFile).use { dex ->
            check(dex, idx, protoCountBefore, stringCountBefore)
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
    fun `real apk reuse signature`() {
        realApkSignature(
            "V", listOf("Ljava/lang/String;"), "sig-reuse"
        ) { dex, idx, protoCountBefore, stringCountBefore ->
            assertEquals(protoCountBefore, dex.protoCount)
            assertEquals(stringCountBefore, dex.stringCount)
            assertTrue(
                dex.methodAt(idx).endsWith("dexNewStringTotalBytes(Ljava/lang/String;)V")
            )
        }
    }

    @Test
    fun `real apk insert proto signature`() {
        realApkSignature(
            "J", listOf("Ljava/lang/String;"), "sig-insert-proto"
        ) { dex, idx, protoCountBefore, stringCountBefore ->
            assertEquals(protoCountBefore + 1, dex.protoCount)
            // Shorty "JL" was already in the pool: no new string.
            assertEquals(stringCountBefore, dex.stringCount)
            assertTrue(
                dex.methodAt(idx).endsWith("dexNewStringTotalBytes(Ljava/lang/String;)J")
            )
        }
    }

    @Test
    fun `real apk full path signature crosses the wide code offset`() {
        realApkSignature(
            "I", listOf("J", "Ljava/lang/String;"), "sig-full-path"
        ) { dex, idx, protoCountBefore, stringCountBefore ->
            assertEquals(protoCountBefore + 1, dex.protoCount)
            // Shorty "IJL" was not in the pool: one new string.
            assertEquals(stringCountBefore + 1, dex.stringCount)
            assertTrue(
                dex.methodAt(idx)
                    .endsWith("dexNewStringTotalBytes(JLjava/lang/String;)I")
            )
            assertEquals(
                listOf("J", "Ljava/lang/String;"),
                dex.protoParamDescriptors(dex.methodProtoIndex(idx))
            )
            // The one code_off that changes uleb128 width on a
            // +12 shift (value 2,097,148, method 14508, probe43f):
            // its code must still read, with the same 18 insns.
            val owner = dex.classDescriptors().firstOrNull { desc ->
                dex.methodsWithCode(desc).any { it.methodIndex == 14508 }
            } ?: throw AssertionError("method 14508 not found in any class")
            val entry = dex.methodsWithCode(owner)
                .first { it.methodIndex == 14508 }
            val code = dex.readCode(entry.codeOff)
            assertEquals(18, code.insns.size)
        }
    }
}

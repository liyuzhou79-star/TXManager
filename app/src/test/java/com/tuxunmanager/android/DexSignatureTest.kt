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
        typesSorted: Boolean = true,
        poolSorted: Boolean = true,
        hasMap: Boolean = true,
        targetProtoExists: Boolean = true,
        targetTypeListExists: Boolean = true,
        shortyExists: Boolean = true,
        needsPoolInsert: Boolean = false
    ): DexSignatureProblem? = validateDexSignature(
        methodName, newReturnType, newParamTypes, oldParamCount,
        newReturnIdx, newParamIdx, siblingSignatures,
        hasDebugInfo, hasParamAnnotations, protoSorted, typesSorted,
        poolSorted, hasMap, targetProtoExists, targetTypeListExists,
        shortyExists, needsPoolInsert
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
    fun `validate allows a type that is not in the dex`() {
        // v0.1.44: a missing type is inserted, not refused.
        assertEquals(null, check(newReturnIdx = -1))
        assertEquals(null, check(newParamIdx = listOf(3, -1)))
        // But only into a sorted type table, a sorted pool when
        // its string must be inserted, and with a map.
        assertEquals(
            DexSignatureProblem.TYPE_UNSORTED,
            check(newReturnIdx = -1, typesSorted = false)
        )
        assertEquals(
            DexSignatureProblem.POOL_UNSORTED,
            check(newReturnIdx = -1, needsPoolInsert = true, poolSorted = false)
        )
        assertEquals(
            DexSignatureProblem.NO_MAP,
            check(newReturnIdx = -1, hasMap = false)
        )
        // An existing type needs none of that.
        assertEquals(null, check(typesSorted = false))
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
    fun `new type refusal on unsorted type table leaves the file untouched`() {
        // v0.1.44: a missing type is inserted, not refused — but
        // only into a sorted type table, and this dex's is not.
        val file = writeDex(sortedDex())
        DexFile.open(file).use { dex -> assertFalse(dex.typesSorted()) }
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
            // v0.1.44: the old proto (String,[String]) was m-only,
            // so it goes dead on the repoint and is auto-deleted —
            // insert one, delete one, count stays flat.
            assertEquals(1, dex.protoCount)
            assertEquals(
                "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;",
                dex.protoAt(0)
            )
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

    // ---- v0.1.44: new types ----

    /** A dex with a SORTED type table (only class types, first-use
     *  order is sorted), so a new type can be inserted. Types:
     *  LA;(0), LAA;(1), LB;(2), Lcom/test/Ann;(3),
     *  Ljava/lang/Object;(4), Ljava/lang/String;(5), Lz;(6).
     *  Protos in sorted order: (LB;,[]), (Object,[]),
     *  (String,[Object]), (String,[String]),
     *  (String,[String,String]),
     *  (String,[String,String,String]). Method "c" carries every
     *  kind of code type reference; method "e" an
     *  invoke-polymorphic instruction on (String,[String]); class
     *  LA; has a static_values VALUE_TYPE (String) and a method
     *  annotation of type String; the pool also holds the strings
     *  of three types that are NOT types yet (NewThing, B,
     *  Lzzz/Thing;) as const-strings, so those inserts need no
     *  pool insert. One call site, so the dex has a map. */
    private fun typeDex(): ByteArray {
        val builder = DexBuilder()
        builder.addClass(
            TestClass(
                "LA;",
                superDescriptor = "LAA;",
                fields = listOf(TestField("g", "LB;")),
                methods = listOf(
                    TestMethod(
                        "a", "LB;", emptyList(),
                        codeTemplate = listOf(
                            ConstStrUnit("Lcom/test/NewThing;"),
                            ConstStrUnit("B"),
                            ConstStrUnit("Lzzz/Thing;"),
                            RawUnit(0x0e00)
                        ),
                        annotations = listOf(TestAnnotation("Lcom/test/Ann;"))
                    ),
                    TestMethod(
                        "b", "Ljava/lang/Object;", emptyList(),
                        codeInsns = intArrayOf(0x0e00)
                    ),
                    TestMethod(
                        "d", "Ljava/lang/String;",
                        listOf("Ljava/lang/Object;"),
                        codeInsns = intArrayOf(0x0e00)
                    ),
                    TestMethod(
                        "c", "Ljava/lang/String;",
                        listOf("Ljava/lang/String;"),
                        codeTemplate = listOf(
                            ConstClassUnit("Ljava/lang/String;"),
                            CheckCastUnit("Ljava/lang/Object;"),
                            NewInstanceUnit("Ljava/lang/String;"),
                            FilledNewArrayUnit("Ljava/lang/String;", 2),
                            RawUnit(0x0e00)
                        ),
                        annotations = listOf(TestAnnotation("Ljava/lang/String;"))
                    ),
                    TestMethod(
                        "e", "Ljava/lang/String;",
                        listOf("Ljava/lang/String;", "Ljava/lang/String;"),
                        codeTemplate = listOf(
                            InvokePolymorphicUnit(
                                "Ljava/lang/String;",
                                listOf("Ljava/lang/String;")
                            ),
                            RawUnit(0x0e00)
                        )
                    )
                ),
                staticValues = listOf(TestType("Ljava/lang/String;"))
            )
        )
        builder.addClass(
            TestClass(
                "Lz;",
                superDescriptor = "Ljava/lang/Object;",
                fields = listOf(TestField("f", "Ljava/lang/String;")),
                methods = listOf(
                    TestMethod(
                        "z", "Ljava/lang/String;",
                        listOf(
                            "Ljava/lang/String;", "Ljava/lang/String;",
                            "Ljava/lang/String;"
                        ),
                        codeInsns = intArrayOf(0x0e00)
                    )
                )
            )
        )
        builder.addCallSite(listOf(CallSiteInt(0)))
        return builder.build()
    }

    private fun findMethodInClass(
        dex: DexFile,
        classDesc: String,
        name: String,
        protoSig: String
    ): Int {
        return dex.methodsWithCode(classDesc)
            .first { it.sig.name == name && dex.methodProtoSig(it.methodIndex) == protoSig }
            .methodIndex
    }

    /** Little-endian u32 straight off the bytes (the parser's
     *  readers are private, so the raw-byte checks below read
     *  the header themselves). */
    private fun u32le(bytes: ByteArray, off: Int): Int =
        (bytes[off].toInt() and 0xFF) or
            ((bytes[off + 1].toInt() and 0xFF) shl 8) or
            ((bytes[off + 2].toInt() and 0xFF) shl 16) or
            ((bytes[off + 3].toInt() and 0xFF) shl 24)

    private fun readUleb(bytes: ByteArray, pos: Int): Pair<Int, Int> {
        var result = 0
        var shift = 0
        var p = pos
        while (true) {
            val b = bytes[p++].toInt() and 0xFF
            result = result or ((b and 0x7F) shl shift)
            if (b and 0x80 == 0) break
            shift += 7
        }
        return result to p
    }

    /** The superclass descriptor and the static_values VALUE_TYPE
     *  payloads of one class, read straight off the bytes (the
     *  parser discards both, so the test reads them itself). */
    private fun rawClassSuperAndStaticTypes(
        bytes: ByteArray,
        classDefIndex: Int
    ): Pair<String, List<Int>> {
        val classDefsOff = u32le(bytes, 100)
        val base = classDefsOff + classDefIndex * 32
        val superTypeIdx = u32le(bytes, base + 8)
        val staticOff = u32le(bytes, base + 28)
        fun typeDescriptor(idx: Int): String {
            val typeIdsOff = u32le(bytes, 68)
            val stringIdx = u32le(bytes, typeIdsOff + idx * 4)
            val stringIdsOff = u32le(bytes, 60)
            val dataOff = u32le(bytes, stringIdsOff + stringIdx * 4)
            val (len, p) = readUleb(bytes, dataOff)
            return String(bytes, p, len, Charsets.UTF_8)
        }
        val staticTypes = ArrayList<Int>()
        if (staticOff != 0) {
            val (count, p0) = readUleb(bytes, staticOff)
            var p = p0
            repeat(count) {
                val header = bytes[p++].toInt() and 0xFF
                val valueType = header and 0x1F
                val valueArg = header ushr 5
                if (valueType == 0x18) {
                    var v = 0
                    for (b in 0 until valueArg + 1) {
                        v = v or ((bytes[p++].toInt() and 0xFF) shl (b * 8))
                    }
                    staticTypes.add(v)
                } else {
                    p += valueArg + 1
                }
            }
        }
        return typeDescriptor(superTypeIdx) to staticTypes
    }

    /** (value, width) of every code_off in the first class's
     *  class_data, read straight off the bytes. */
    private fun rawCodeOffs(bytes: ByteArray): List<Pair<Int, Int>> {
        val classDefsOff = u32le(bytes, 100)
        var p = u32le(bytes, classDefsOff + 24)
        fun nextUleb(): Pair<Int, Int> {
            val (v, n) = readUleb(bytes, p)
            val w = n - p
            p = n
            return v to w
        }
        val staticFields = nextUleb().first
        val instanceFields = nextUleb().first
        val directMethods = nextUleb().first
        nextUleb() // virtual methods
        repeat(staticFields + instanceFields) { nextUleb(); nextUleb() }
        val out = ArrayList<Pair<Int, Int>>()
        repeat(directMethods) {
            nextUleb() // method_idx delta
            nextUleb() // access_flags
            out.add(nextUleb()) // code_off (value, width)
        }
        return out
    }

    @Test
    fun `new type insert keeps every reference pointing right`() {
        val file = writeDex(typeDex())
        DexFile.open(file).use { dex ->
            assertTrue(dex.typesSorted())
            assertTrue(dex.protosSorted())
            assertTrue(dex.hasMap)
            assertEquals(7, dex.typeCount)
            assertEquals(6, dex.protoCount)
        }
        val idx = DexFile.open(file).use { dex ->
            findMethodInClass(
                dex, "LA;", "c", "(Ljava/lang/String;)Ljava/lang/String;"
            )
        }
        // (String)->NewThing: the descriptor string is already
        // in the pool (const-string), so only the type itself is
        // new; shorty "LL" and type_list [String] exist.
        editDexMethodSignature(
            file, idx, "Lcom/test/NewThing;",
            listOf("Ljava/lang/String;")
        )
        DexFile.open(file).use { dex ->
            assertEquals(8, dex.typeCount)
            assertEquals("Lcom/test/NewThing;", dex.typeAt(4))
            assertEquals("Ljava/lang/Object;", dex.typeAt(5))
            assertEquals("Ljava/lang/String;", dex.typeAt(6))
            assertEquals("Lz;", dex.typeAt(7))
            assertTrue(dex.typesSorted())
            assertTrue(dex.protosSorted())
            assertEquals(
                "LA;->c(Ljava/lang/String;)Lcom/test/NewThing;",
                dex.methodAt(idx)
            )
            // Field types: Lz;'s field moved (5 -> 6), LA;'s did not.
            assertEquals("Lz;->f:Ljava/lang/String;", dex.fieldAt(1))
            assertEquals("LA;->g:LB;", dex.fieldAt(0))
            // Proto return / params moved with the types.
            val bIdx = findMethodInClass(dex, "LA;", "b", "()Ljava/lang/Object;")
            assertEquals(
                "Ljava/lang/Object;",
                dex.protoReturnType(dex.methodProtoIndex(bIdx))
            )
            val dIdx = findMethodInClass(
                dex, "LA;", "d", "(Ljava/lang/Object;)Ljava/lang/String;"
            )
            assertEquals(
                listOf("Ljava/lang/Object;"),
                dex.protoParamDescriptors(dex.methodProtoIndex(dIdx))
            )
            // Method annotations still resolve to the same types.
            val cIdx = findMethodInClass(
                dex, "LA;", "c", "(Ljava/lang/String;)Lcom/test/NewThing;"
            )
            val anns = dex.annotationsOfClass("LA;")
            val cAnns = anns.methodAnnotations[cIdx] ?: emptyList()
            assertTrue(cAnns.any { it.text.startsWith("@Ljava/lang/String;") })
            val aIdx = findMethodInClass(dex, "LA;", "a", "()LB;")
            val aAnns = anns.methodAnnotations[aIdx] ?: emptyList()
            assertTrue(aAnns.any { it.text.startsWith("@Lcom/test/Ann;") })
            // Code type operands moved: String 5 -> 6, Object 4 -> 5.
            val cCode = dex.readCode(
                dex.methodsWithCode("LA;").first { it.methodIndex == cIdx }.codeOff
            )
            assertTrue(
                intArrayOf(
                    0x1f, 6, 0x1c, 5, 0x22, 6, 0x24 or (2 shl 8), 6, 0, 0x0e00
                ).contentEquals(cCode.insns)
            )
            // The invoke-polymorphic proto site moved with the
            // proto insert (proto (String,[String]) was index 3,
            // the new proto went in at 1, so it is 4 now).
            val eIdx = findMethodInClass(
                dex, "LA;", "e",
                "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;"
            )
            val eCode = dex.readCode(
                dex.methodsWithCode("LA;").first { it.methodIndex == eIdx }.codeOff
            )
            assertEquals(0x02fa, eCode.insns[0])
            assertEquals(4, eCode.insns[3])
            // The old proto is still referenced by that
            // instruction, so it was NOT auto-deleted.
            assertEquals(7, dex.protoCount)
            assertChecksumsValid(file.readBytes())
        }
        // Superclass and static_values VALUE_TYPE, off the bytes.
        val bytes = file.readBytes()
        val (superLA, staticLA) = rawClassSuperAndStaticTypes(bytes, 0)
        assertEquals("LAA;", superLA)
        assertEquals(
            listOf(DexFile.open(file).use { it.typeIndexOf("Ljava/lang/String;") }),
            staticLA
        )
        val (superLz, _) = rawClassSuperAndStaticTypes(bytes, 1)
        assertEquals("Ljava/lang/Object;", superLz)
    }

    @Test
    fun `new type as parameter deletes the dead old proto`() {
        val file = writeDex(typeDex())
        val idx = DexFile.open(file).use { dex ->
            findMethodInClass(dex, "LA;", "a", "()LB;")
        }
        // (LB;,[]) -> (String,[NewThing]): new type as a
        // parameter, a new type_list, a new proto — and the old
        // proto (LB;,[]) had no other user, so it goes away.
        // Proto count stays flat: +1 -1.
        editDexMethodSignature(
            file, idx, "Ljava/lang/String;",
            listOf("Lcom/test/NewThing;")
        )
        DexFile.open(file).use { dex ->
            assertEquals(8, dex.typeCount)
            assertEquals(6, dex.protoCount)
            assertEquals(
                "LA;->a(Lcom/test/NewThing;)Ljava/lang/String;",
                dex.methodAt(idx)
            )
            val protos = (0 until dex.protoCount).map {
                dex.protoReturnType(it) to dex.protoParamDescriptors(it)
            }
            assertFalse(protos.any { it.first == "LB;" && it.second.isEmpty() })
            assertTrue(dex.typesSorted())
            assertTrue(dex.protosSorted())
            assertChecksumsValid(file.readBytes())
        }
    }

    @Test
    fun `new type at the start shifts every type index`() {
        val file = writeDex(typeDex())
        val idx = DexFile.open(file).use { dex ->
            findMethodInClass(dex, "LA;", "a", "()LB;")
        }
        // "B" sorts before every L type: insert at 0, and the new
        // proto (B,[]) sorts first too. The old proto (LB;,[])
        // goes dead and is deleted at 1.
        editDexMethodSignature(file, idx, "B", emptyList())
        DexFile.open(file).use { dex ->
            assertEquals(8, dex.typeCount)
            assertEquals("B", dex.typeAt(0))
            assertEquals("LA;", dex.typeAt(1))
            assertEquals("Lz;", dex.typeAt(7))
            assertEquals(6, dex.protoCount)
            assertEquals("LA;->a()B", dex.methodAt(idx))
            assertEquals(
                "LA;->c(Ljava/lang/String;)Ljava/lang/String;",
                dex.methodAt(
                    findMethodInClass(
                        dex, "LA;", "c",
                        "(Ljava/lang/String;)Ljava/lang/String;"
                    )
                )
            )
            assertEquals("Lz;->f:Ljava/lang/String;", dex.fieldAt(1))
            assertTrue(dex.typesSorted())
            assertTrue(dex.protosSorted())
            assertChecksumsValid(file.readBytes())
        }
    }

    @Test
    fun `new type at the end shifts nothing`() {
        val file = writeDex(typeDex())
        val idx = DexFile.open(file).use { dex ->
            findMethodInClass(dex, "LA;", "a", "()LB;")
        }
        // "Lzzz/Thing;" sorts after everything: insert at the
        // end, no remap. The old proto (LB;,[]) still goes dead.
        editDexMethodSignature(file, idx, "Lzzz/Thing;", emptyList())
        DexFile.open(file).use { dex ->
            assertEquals(8, dex.typeCount)
            assertEquals("Lzzz/Thing;", dex.typeAt(7))
            assertEquals("LA;", dex.typeAt(0))
            assertEquals(6, dex.protoCount)
            assertEquals("LA;->a()Lzzz/Thing;", dex.methodAt(idx))
            assertTrue(dex.typesSorted())
            assertTrue(dex.protosSorted())
            assertChecksumsValid(file.readBytes())
        }
    }

    @Test
    fun `full new type path inserts the descriptor string too`() {
        // sortedPoolDex has a sorted pool, so a descriptor string
        // that is not in it can be inserted (phase 0a).
        val file = writeDex(sortedPoolDex())
        DexFile.open(file).use { dex ->
            assertTrue(dex.poolSorted())
            assertTrue(dex.typesSorted())
        }
        val idx = DexFile.open(file).use { dex ->
            dex.methodsWithCode("LA;").first { it.sig.name == "m" }.methodIndex
        }
        // (String)->LB;: "LB;" is in neither the pool nor the
        // types; shorty "LL" and type_list [String] exist; the
        // old proto (String,[String]) had no other user.
        editDexMethodSignature(
            file, idx, "LB;", listOf("Ljava/lang/String;")
        )
        DexFile.open(file).use { dex ->
            assertEquals(4, dex.typeCount)
            assertEquals("LB;", dex.typeAt(2))
            assertEquals(1, dex.protoCount)
            assertEquals(6, dex.stringCount)
            assertTrue(dex.poolSorted())
            assertTrue(dex.typesSorted())
            assertTrue(dex.protosSorted())
            assertEquals(
                "LA;->m(Ljava/lang/String;)LB;",
                dex.methodAt(idx)
            )
            assertChecksumsValid(file.readBytes())
        }
    }

    @Test
    fun `old proto referenced by a call site is not deleted`() {
        val file = writeDex(sortedDex())
        val callSiteBefore = DexFile.open(file).use { it.callSiteAt(0) }
        val idx = DexFile.open(file).use { dex ->
            findMethod(dex, "e", "(Ljava/lang/String;)J")
        }
        // (J,[String]) -> (J,[Object]): the old proto is still
        // referenced by the call site's VALUE_METHOD_TYPE, so it
        // stays — proto count grows by one.
        editDexMethodSignature(
            file, idx, "J", listOf("Ljava/lang/Object;")
        )
        DexFile.open(file).use { dex ->
            assertEquals(8, dex.protoCount)
            assertEquals(callSiteBefore, dex.callSiteAt(0))
            assertEquals(
                "Lcom/test/Foo;->e(Ljava/lang/Object;)J",
                dex.methodAt(idx)
            )
            assertChecksumsValid(file.readBytes())
        }
    }

    @Test
    fun `manual cleanup deletes planted dead protos`() {
        val file = writeDex(typeDex())
        val beforeSha = sha256(file)
        // Nothing dead yet: 0, file untouched.
        assertEquals(0, dexDeleteDeadProtos(file))
        assertEquals(beforeSha, sha256(file))
        // Plant two dead protos, one sorting first.
        dexPlantDeadProto(file, "LB;", listOf("Ljava/lang/String;"))
        dexPlantDeadProto(file, "B", emptyList())
        DexFile.open(file).use { dex -> assertEquals(8, dex.protoCount) }
        assertEquals(2, dexDeleteDeadProtos(file))
        DexFile.open(file).use { dex ->
            assertEquals(6, dex.protoCount)
            assertTrue(dex.protosSorted())
            assertTrue(dex.typesSorted())
            assertChecksumsValid(file.readBytes())
        }
        // Second run finds nothing.
        assertEquals(0, dexDeleteDeadProtos(file))
    }

    /** A tiny dex whose only code is one const-method-type (0xff)
     *  instruction referencing a proto no method uses: the proto
     *  (Z)->Z is alive only because of that instruction. Types
     *  and protos land in sorted order by construction (types:
     *  LA; < Object < V < Z; protos: ()V < (Z)Z), so planting a
     *  dead proto in the tests below inserts cleanly. */
    private fun methodTypeDex(): ByteArray {
        val builder = DexBuilder()
        builder.addClass(
            TestClass(
                "LA;",
                superDescriptor = "Ljava/lang/Object;",
                methods = listOf(
                    TestMethod(
                        "m", "V", emptyList(),
                        codeTemplate = listOf(
                            ConstMethodTypeUnit("Z", listOf("Z")),
                            RawUnit(0x0e00)
                        )
                    )
                )
            )
        )
        // A call site so the fixture has a map list (the
        // plant/insert paths refuse a dex without one).
        builder.addCallSite(listOf(CallSiteInt(0)))
        return builder.build()
    }

    /** The index of the proto rendering [sig], or -1. */
    private fun protoIndexBySig(dex: DexFile, sig: String): Int {
        for (i in 0 until dex.protoCount) {
            if (dex.protoAt(i) == sig) return i
        }
        return -1
    }

    /** The proto index held by the 0xff instruction of method m. */
    private fun methodTypeSite(dex: DexFile): Int {
        val entry = dex.methodsWithCode("LA;").first()
        val code = dex.readCode(entry.codeOff)
        assertEquals(0x00ff, code.insns[0])
        return code.insns[1]
    }

    @Test
    fun `const-method-type keeps its proto alive during cleanup`() {
        val file = writeDex(methodTypeDex())
        val beforeSha = sha256(file)
        DexFile.open(file).use { dex ->
            assertEquals(2, dex.protoCount)
            assertTrue(dex.protosSorted())
            assertTrue(dex.typesSorted())
            assertEquals(1, protoIndexBySig(dex, "(Z)Z"))
            assertEquals(1, methodTypeSite(dex))
        }
        // Nothing dead yet: 0, file untouched.
        assertEquals(0, dexDeleteDeadProtos(file))
        assertEquals(beforeSha, sha256(file))
        // Plant a truly dead proto; cleanup must take only that
        // one and leave the 0xff-referenced proto alone.
        dexPlantDeadProto(file, "LB;", listOf("Ljava/lang/String;"))
        DexFile.open(file).use { dex -> assertEquals(3, dex.protoCount) }
        assertEquals(1, dexDeleteDeadProtos(file))
        DexFile.open(file).use { dex ->
            assertEquals(2, dex.protoCount)
            assertTrue(dex.protosSorted())
            assertTrue(dex.typesSorted())
            val idx = protoIndexBySig(dex, "(Z)Z")
            assertTrue(idx >= 0)
            assertEquals(idx, methodTypeSite(dex))
            assertChecksumsValid(file.readBytes())
        }
        // Second run finds nothing.
        assertEquals(0, dexDeleteDeadProtos(file))
    }

    @Test
    fun `const-method-type proto index follows proto insert and delete`() {
        val file = writeDex(methodTypeDex())
        val p0 = DexFile.open(file).use { dex ->
            assertEquals(1, protoIndexBySig(dex, "(Z)Z"))
            assertEquals(1, methodTypeSite(dex))
            1
        }
        // Plant a dead proto that sorts before the 0xff proto
        // (its return type LB; sorts before Z): the 0xff site
        // must move up one with the insert.
        dexPlantDeadProto(file, "LB;", listOf("Ljava/lang/String;"))
        DexFile.open(file).use { dex ->
            val planted = protoIndexBySig(dex, "(Ljava/lang/String;)LB;")
            assertTrue(planted >= 0)
            assertTrue(planted < p0)
            val p1 = protoIndexBySig(dex, "(Z)Z")
            assertEquals(p0 + 1, p1)
            assertEquals(p1, methodTypeSite(dex))
        }
        // Deleting the planted proto moves the site back.
        assertEquals(1, dexDeleteDeadProtos(file))
        DexFile.open(file).use { dex ->
            assertEquals(2, dex.protoCount)
            assertEquals(p0, protoIndexBySig(dex, "(Z)Z"))
            assertEquals(p0, methodTypeSite(dex))
            assertChecksumsValid(file.readBytes())
        }
    }

    /** A tiny dex whose second method's code_off sits in a
     *  narrowing window ([16384, 16395]): deleting 12 bytes
     *  moves it to [16372, 16383], so its uleb128 must shrink
     *  from 3 bytes to 2. */
    private fun narrowingDex(fillerLen: Int): ByteArray {
        val builder = DexBuilder()
        builder.alignStrings = false
        builder.addClass(
            TestClass(
                "LA;",
                superDescriptor = "LAA;",
                methods = listOf(
                    TestMethod(
                        "m0", "Ljava/lang/String;",
                        listOf("Ljava/lang/String;"),
                        codeTemplate = listOf(
                            ConstStrUnit("x".repeat(fillerLen)),
                            RawUnit(0x0e00)
                        )
                    ),
                    TestMethod(
                        "m1", "Ljava/lang/String;",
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
    fun `proto delete narrows a code offset on the boundary`() {
        var fillerLen = 16000
        var valueBefore = -1
        var file: File? = null
        // Tune the filler until m1's code_off lands in the
        // window (measured after planting, which is when the
        // delete runs). Each round moves it by about the error.
        for (round in 0 until 10) {
            val candidate = writeDex(narrowingDex(fillerLen), "narrow$round.dex")
            dexPlantDeadProto(candidate, "B", emptyList())
            val offs = rawCodeOffs(candidate.readBytes())
            valueBefore = offs[1].first
            if (valueBefore in 16384..16395) {
                file = candidate
                break
            }
            fillerLen += 16389 - valueBefore
            if (fillerLen < 0) throw AssertionError("filler went negative")
        }
        val target = file ?: throw AssertionError("code_off never landed in the window")
        val widthBefore = rawCodeOffs(target.readBytes())[1].second
        assertEquals(3, widthBefore)
        assertEquals(1, dexDeleteDeadProtos(target))
        val offsAfter = rawCodeOffs(target.readBytes())
        assertEquals(2, offsAfter[1].second)
        assertEquals(valueBefore - 12, offsAfter[1].first)
        DexFile.open(target).use { dex ->
            val entry = dex.methodsWithCode("LA;")
                .first { it.sig.name == "m1" }
            val code = dex.readCode(entry.codeOff)
            assertTrue(intArrayOf(0x0e00).contentEquals(code.insns))
            assertChecksumsValid(target.readBytes())
        }
    }

    /** A method whose proto is used by no other method, with no
     *  debug info and no parameter annotations, so changing its
     *  parameter count is allowed and its old proto goes dead. */
    private fun findUniqueProtoMethod(dex: DexFile): Int {
        for (desc in dex.classDescriptors()) {
            for (entry in dex.methodsWithCode(desc)) {
                if (entry.sig.name == "<init>" || entry.sig.name == "<clinit>") continue
                val proto = dex.methodProtoIndex(entry.methodIndex)
                if (dex.protoRefCount(proto) != 1) continue
                if (dex.methodHasDebugInfo(entry.methodIndex)) continue
                if (dex.methodHasParamAnnotations(entry.methodIndex)) continue
                return entry.methodIndex
            }
        }
        throw AssertionError("no unique-proto method found")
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
     *  original APK must come out byte-identical. [findMethodFn]
     *  picks the target (default: dexNewStringTotalBytes); it
     *  sits before [check] on purpose, so the trailing lambda
     *  still binds to [check]. */
    private fun realApkSignature(
        newReturn: String,
        newParams: List<String>,
        workName: String,
        findMethodFn: (DexFile) -> Int = { findTargetMethod(it) },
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
        val idx = DexFile.open(dexFile).use { findMethodFn(it) }
        // The widening-danger code_off, located dynamically on
        // the ORIGINAL dex (E2E43 does the same): a code_off
        // whose uleb128 width changes on a shift of up to +32
        // (the biggest shift a signature edit here can cause:
        // type +4, shorty +4, type_list +8, proto +12, plus
        // widening +1 and pad). The v0.1.42 dex has exactly one
        // (method 14508, 18 insns); the v0.1.43 dex has none,
        // so the check below is skipped when there is nothing
        // to widen — never hardcode the method number again.
        val danger = DexFile.open(dexFile).use { findWideningDanger(it) }
        editDexMethodSignature(dexFile, idx, newReturn, newParams)
        DexFile.open(dexFile).use { dex ->
            check(dex, idx, protoCountBefore, stringCountBefore)
            if (danger != null) {
                val (dangerMethod, dangerInsns) = danger
                val owner = dex.classDescriptors().firstOrNull { desc ->
                    dex.methodsWithCode(desc).any { it.methodIndex == dangerMethod }
                } ?: throw AssertionError("widening-danger method $dangerMethod not found")
                val entry = dex.methodsWithCode(owner)
                    .first { it.methodIndex == dangerMethod }
                assertEquals(
                    "widened code_off reads wrong insns",
                    dangerInsns, dex.readCode(entry.codeOff).insns.size
                )
            }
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
        }
    }

    /** A code_off whose uleb128 width changes on a shift of up
     *  to +32, located dynamically on the given dex. Returns
     *  (methodIndex, insns) or null when there is nothing to
     *  widen. */
    private fun findWideningDanger(dex: DexFile): Pair<Int, Int>? {
        fun ulebSize(v: Long): Int {
            var n = 1
            var x = v
            while (x ushr 7 != 0L) {
                x = x ushr 7
                n++
            }
            return n
        }
        var found: Pair<Int, Int>? = null
        for (desc in dex.classDescriptors()) {
            for (entry in dex.methodsWithCode(desc)) {
                if (entry.codeOff == 0L) continue
                val v = entry.codeOff
                if (ulebSize(v) != ulebSize(v + 32)) {
                    found = entry.methodIndex to dex.readCode(v).insns.size
                }
            }
        }
        return found
    }

    @Test
    fun `real apk new type full path`() {
        // v0.1.44: (String)->I becomes (NewThing)->I — a new
        // type, a new shorty ("LI"), a new type_list, a new
        // proto. The old proto has 8 users, so it stays.
        realApkSignature(
            "I", listOf("Lcom/tuxunmanager/android/NewThing;"), "sig-newtype-full"
        ) { dex, idx, protoCountBefore, _ ->
            assertEquals(protoCountBefore + 1, dex.protoCount)
            val newType = dex.typeIndexOf("Lcom/tuxunmanager/android/NewThing;")
            assertTrue(newType >= 0)
            assertEquals("Lcom/tuxunmanager/android/NewThing;", dex.typeAt(newType))
            assertTrue(
                dex.methodAt(idx)
                    .endsWith("dexNewStringTotalBytes(Lcom/tuxunmanager/android/NewThing;)I")
            )
            assertEquals(
                listOf("Lcom/tuxunmanager/android/NewThing;"),
                dex.protoParamDescriptors(dex.methodProtoIndex(idx))
            )
        }
    }

    @Test
    fun `real apk new type as parameter deletes the dead proto`() {
        // v0.1.44: a method whose proto has exactly one user
        // takes (NewThing,String)->I; its old proto goes dead
        // and is auto-deleted, so the proto count stays flat.
        realApkSignature(
            "I",
            listOf("Lcom/tuxunmanager/android/NewThing;", "Ljava/lang/String;"),
            "sig-newtype-autodel",
            findMethodFn = ::findUniqueProtoMethod
        ) { dex, idx, protoCountBefore, _ ->
            assertEquals(protoCountBefore, dex.protoCount)
            assertTrue(
                dex.typeIndexOf("Lcom/tuxunmanager/android/NewThing;") >= 0
            )
            assertTrue(
                dex.methodAt(idx).endsWith(
                    "(Lcom/tuxunmanager/android/NewThing;Ljava/lang/String;)I"
                )
            )
        }
    }

    @Test
    fun `real apk manual cleanup removes a planted dead proto`() {
        val apk = findSelfApk()
        assumeTrue("self APK not present (local-only regression test)", apk != null)
        val key = loadTestKey()
        assumeTrue("test keystore not present", key != null)
        val work = temp.newFolder("sig-cleanup")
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
        val typeCountBefore = DexFile.open(dexFile).use { it.typeCount }
        dexPlantDeadProto(dexFile, "Lcom/tuxunmanager/android/NewThing;", emptyList())
        DexFile.open(dexFile).use { dex ->
            assertEquals(protoCountBefore + 1, dex.protoCount)
            assertEquals(typeCountBefore + 1, dex.typeCount)
        }
        assertEquals(1, dexDeleteDeadProtos(dexFile))
        DexFile.open(dexFile).use { dex ->
            assertEquals(protoCountBefore, dex.protoCount)
            // Types are never deleted, only protos.
            assertEquals(typeCountBefore + 1, dex.typeCount)
            assertChecksumsValid(dexFile.readBytes())
        }
        val out = File(work, "copy-repacked.apk")
        repackApkWithBackup(copy, null, null, out, key!!, mapOf("classes.dex" to dexFile))
        assertTrue(out.exists())
        assertTrue(out.length() > 0)
        assertEquals("original APK untouched", beforeSha, sha256(copy))
        assertEquals("original APK untouched", beforeSha, sha256(apk))
    }
}

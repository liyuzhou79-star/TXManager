package com.tuxunmanager.android

import java.io.File
import java.io.FileInputStream
import java.security.MessageDigest
import java.util.zip.Adler32
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder

class DexDeleteTest {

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

    /** Little-endian u32 straight off the bytes. */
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

    /** Every rendered method / field / proto in the dex. A method
     *  or field delete leaves its ids record behind (orphan), so
     *  this whole rendering must be identical before and after —
     *  only the class view changes. */
    private fun renders(dex: DexFile): Triple<List<String>, List<String>, List<String>> {
        val methods = (0 until dex.methodCount).map { dex.methodAt(it) }
        val fields = (0 until dex.fieldCount).map { dex.fieldAt(it) }
        val protos = (0 until dex.protoCount).map { dex.protoAt(it) }
        return Triple(methods, fields, protos)
    }

    private fun findMethod(dex: DexFile, sig: String): Int =
        (0 until dex.methodCount).firstOrNull { dex.methodAt(it) == sig }
            ?: throw AssertionError("method not found: $sig")

    private fun findField(dex: DexFile, sig: String): Int =
        (0 until dex.fieldCount).firstOrNull { dex.fieldAt(it) == sig }
            ?: throw AssertionError("field not found: $sig")

    private fun methodNames(dex: DexFile, descriptor: String): List<String> =
        dex.methodsOfClass(descriptor).map { it.name }

    private fun fieldNames(dex: DexFile, descriptor: String): List<String> =
        dex.fieldsOfClass(descriptor).map { it.name }

    /** The code units of one method, read through the parser. */
    private fun codeOf(dex: DexFile, descriptor: String, name: String): IntArray {
        val entry = dex.methodsWithCode(descriptor).firstOrNull { it.sig.name == name }
            ?: throw AssertionError("method with code not found: $descriptor->$name")
        return dex.readCode(entry.codeOff).insns
    }

    /** Raw string-pool lookup, straight off the bytes. */
    private fun rawStringIndex(bytes: ByteArray, value: String): Int {
        val stringIdsOff = u32le(bytes, 60)
        val stringIdsSize = u32le(bytes, 56)
        for (i in 0 until stringIdsSize) {
            val dataOff = u32le(bytes, stringIdsOff + i * 4)
            val (len, p) = readUleb(bytes, dataOff)
            if (String(bytes, p, len, Charsets.UTF_8) == value) return i
        }
        return -1
    }

    private fun rawTypeIndex(bytes: ByteArray, descriptor: String): Int {
        val strIdx = rawStringIndex(bytes, descriptor)
        if (strIdx < 0) return -1
        val typeIdsOff = u32le(bytes, 68)
        val typeIdsSize = u32le(bytes, 64)
        for (i in 0 until typeIdsSize) {
            if (u32le(bytes, typeIdsOff + i * 4) == strIdx) return i
        }
        return -1
    }

    private fun rawClassDefBase(bytes: ByteArray, descriptor: String): Int {
        val typeIdx = rawTypeIndex(bytes, descriptor)
        if (typeIdx < 0) return -1
        val classDefsOff = u32le(bytes, 100)
        val classDefsSize = u32le(bytes, 96)
        for (i in 0 until classDefsSize) {
            if (u32le(bytes, classDefsOff + i * 32) == typeIdx) return classDefsOff + i * 32
        }
        return -1
    }

    /** The static_values array of one class as ints, read straight
     *  off the bytes (the fixture only writes TestInt values). */
    private fun rawStaticIntValues(bytes: ByteArray, descriptor: String): List<Int> {
        val base = rawClassDefBase(bytes, descriptor)
        if (base < 0) return emptyList()
        val staticOff = u32le(bytes, base + 28)
        if (staticOff == 0) return emptyList()
        val (count, p0) = readUleb(bytes, staticOff)
        var p = p0
        val out = ArrayList<Int>()
        repeat(count) {
            val hdr = bytes[p++].toInt() and 0xFF
            val vt = hdr and 0x1F
            val arg = hdr ushr 5
            if (vt != 0x04) throw AssertionError("expected int encoded value, got type $vt")
            var v = 0
            for (b in 0..arg) v = v or ((bytes[p + b].toInt() and 0xFF) shl (b * 8))
            val bits = (arg + 1) * 8
            if (bits < 32 && v and (1 shl (bits - 1)) != 0) v = v or (-1 shl bits)
            p += arg + 1
            out.add(v)
        }
        return out
    }

    // ---- fixture: two classes, each with methods and fields ----

    private fun twoClassDex(): ByteArray = buildDex(
        listOf(
            TestClass(
                "LA;",
                methods = listOf(
                    TestMethod(
                        "m", "V", emptyList(),
                        codeTemplate = listOf(RawUnit(0x0e00))
                    ),
                    TestMethod(
                        "n", "V", emptyList(),
                        codeTemplate = listOf(
                            ConstStrUnit("keep"),
                            RawUnit(0x0e00)
                        )
                    )
                ),
                fields = listOf(
                    TestField("f", "I"),
                    TestField("g", "Ljava/lang/String;")
                )
            ),
            TestClass(
                "LB;",
                methods = listOf(
                    TestMethod(
                        "o", "V", emptyList(),
                        codeInsns = intArrayOf(0x0e00)
                    )
                ),
                fields = listOf(TestField("h", "I"))
            )
        )
    )

    @Test
    fun `delete unreferenced method removes it and leaves the rest`() {
        val file = writeDex(twoClassDex())
        val before = DexFile.open(file).use { renders(it) }
        val nCodeBefore = DexFile.open(file).use { codeOf(it, "LA;", "n") }
        val oCodeBefore = DexFile.open(file).use { codeOf(it, "LB;", "o") }
        val mIdx = DexFile.open(file).use { findMethod(it, "LA;->m()V") }
        assertEquals(0, dexCountMethodRefs(file, mIdx).total)
        assertTrue(dexDeleteMethod(file, "LA;", mIdx))
        DexFile.open(file).use { dex ->
            assertEquals(listOf("n"), methodNames(dex, "LA;"))
            assertEquals(listOf("o"), methodNames(dex, "LB;"))
            assertEquals(listOf("f", "g"), fieldNames(dex, "LA;"))
            assertEquals(before, renders(dex))
            assertTrue(codeOf(dex, "LA;", "n").contentEquals(nCodeBefore))
            assertTrue(codeOf(dex, "LB;", "o").contentEquals(oCodeBefore))
            assertChecksumsValid(file.readBytes())
        }
    }

    @Test
    fun `delete first and last method in turn empties the class`() {
        val file = writeDex(twoClassDex())
        val mIdx = DexFile.open(file).use { findMethod(it, "LA;->m()V") }
        val nIdx = DexFile.open(file).use { findMethod(it, "LA;->n()V") }
        assertTrue(dexDeleteMethod(file, "LA;", mIdx))
        DexFile.open(file).use { dex ->
            assertEquals(listOf("n"), methodNames(dex, "LA;"))
            assertChecksumsValid(file.readBytes())
        }
        // The second delete runs on the already-edited file: the
        // class_data diffs must re-resolve from the new bytes.
        assertTrue(dexDeleteMethod(file, "LA;", nIdx))
        DexFile.open(file).use { dex ->
            assertEquals(emptyList<String>(), methodNames(dex, "LA;"))
            assertEquals(listOf("o"), methodNames(dex, "LB;"))
            assertChecksumsValid(file.readBytes())
        }
    }

    @Test
    fun `delete method with code leaves other code readable`() {
        // Three methods with code; deleting the middle one must
        // not disturb the neighbours' code_offs. The code_off
        // fixed-point loop is defensive for dex layouts where code
        // follows class_data (d8/R8 and this fixture put code
        // first, so the values do not move here) — this test
        // proves the loop converges and the code stays readable.
        val file = writeDex(
            buildDex(
                listOf(
                    TestClass(
                        "LA;",
                        methods = listOf(
                            TestMethod(
                                "m0", "V", emptyList(),
                                codeTemplate = listOf(
                                    ConstStrUnit("zero"),
                                    RawUnit(0x0e00)
                                )
                            ),
                            TestMethod(
                                "m1", "V", emptyList(),
                                codeTemplate = listOf(
                                    ConstStrUnit("one"),
                                    RawUnit(0x0e00)
                                )
                            ),
                            TestMethod(
                                "m2", "V", emptyList(),
                                codeTemplate = listOf(
                                    ConstStrUnit("two"),
                                    RawUnit(0x0e00)
                                )
                            )
                        )
                    )
                )
            )
        )
        val m0Before = DexFile.open(file).use { codeOf(it, "LA;", "m0") }
        val m2Before = DexFile.open(file).use { codeOf(it, "LA;", "m2") }
        val m1Idx = DexFile.open(file).use { findMethod(it, "LA;->m1()V") }
        assertTrue(dexDeleteMethod(file, "LA;", m1Idx))
        DexFile.open(file).use { dex ->
            assertEquals(listOf("m0", "m2"), methodNames(dex, "LA;"))
            assertTrue(codeOf(dex, "LA;", "m0").contentEquals(m0Before))
            assertTrue(codeOf(dex, "LA;", "m2").contentEquals(m2Before))
            assertChecksumsValid(file.readBytes())
        }
    }

    @Test
    fun `delete referenced method is refused and file is unchanged`() {
        val file = writeDex(
            buildDex(
                listOf(
                    TestClass(
                        "LA;",
                        methods = listOf(
                            TestMethod(
                                "m", "V", emptyList(),
                                codeTemplate = listOf(RawUnit(0x0e00))
                            )
                        )
                    ),
                    TestClass(
                        "LC;",
                        methods = listOf(
                            TestMethod(
                                "call", "V", emptyList(),
                                codeTemplate = listOf(
                                    InvokeUnit("LA;", "m", "V"),
                                    RawUnit(0x0e00)
                                )
                            )
                        )
                    )
                )
            )
        )
        val mIdx = DexFile.open(file).use { findMethod(it, "LA;->m()V") }
        val refs = dexCountMethodRefs(file, mIdx)
        assertEquals(1, refs.code)
        assertEquals(0, refs.handles)
        assertEquals(0, refs.annotations)
        assertEquals(1, refs.total)
        val beforeSha = sha256(file)
        assertThrows(DexEditException::class.java) {
            dexDeleteMethod(file, "LA;", mIdx)
        }
        assertEquals(beforeSha, sha256(file))
    }

    @Test
    fun `delete init is refused even when unreferenced`() {
        val file = writeDex(
            buildDex(
                listOf(
                    TestClass(
                        "LA;",
                        methods = listOf(
                            TestMethod(
                                "<init>", "V", emptyList(),
                                codeInsns = intArrayOf(0x0e00)
                            ),
                            TestMethod(
                                "m", "V", emptyList(),
                                codeInsns = intArrayOf(0x0e00)
                            )
                        )
                    )
                )
            )
        )
        val initIdx = DexFile.open(file).use { findMethod(it, "LA;-><init>()V") }
        assertEquals(0, dexCountMethodRefs(file, initIdx).total)
        val beforeSha = sha256(file)
        assertThrows(DexEditException::class.java) {
            dexDeleteMethod(file, "LA;", initIdx)
        }
        assertEquals(beforeSha, sha256(file))
    }

    @Test
    fun `delete method named only by a handle is refused`() {
        val builder = DexBuilder()
        builder.addClass(
            TestClass(
                "LA;",
                methods = listOf(
                    TestMethod(
                        "m", "V", emptyList(),
                        codeInsns = intArrayOf(0x0e00)
                    )
                )
            )
        )
        // LA;->m is the first method built: global index 0.
        builder.addMethodHandle(4, 0)
        val file = writeDex(builder.build())
        val refs = dexCountMethodRefs(file, 0)
        assertEquals(0, refs.code)
        assertEquals(1, refs.handles)
        assertEquals(0, refs.annotations)
        val beforeSha = sha256(file)
        assertThrows(DexEditException::class.java) {
            dexDeleteMethod(file, "LA;", 0)
        }
        assertEquals(beforeSha, sha256(file))
    }

    @Test
    fun `delete method named only in an annotation is refused`() {
        val file = writeDex(
            buildDex(
                listOf(
                    TestClass(
                        "LA;",
                        methods = listOf(
                            TestMethod(
                                "m", "V", emptyList(),
                                codeInsns = intArrayOf(0x0e00)
                            )
                        )
                    ),
                    TestClass(
                        "LB;",
                        classAnnotations = listOf(
                            TestAnnotation(
                                "Lcom/test/Ann;",
                                members = listOf(
                                    "v" to TestMethodRef("LA;", "m", "V")
                                )
                            )
                        )
                    )
                )
            )
        )
        val mIdx = DexFile.open(file).use { findMethod(it, "LA;->m()V") }
        val refs = dexCountMethodRefs(file, mIdx)
        assertEquals(0, refs.code)
        assertEquals(0, refs.handles)
        assertEquals(1, refs.annotations)
        val beforeSha = sha256(file)
        assertThrows(DexEditException::class.java) {
            dexDeleteMethod(file, "LA;", mIdx)
        }
        assertEquals(beforeSha, sha256(file))
    }

    @Test
    fun `delete unreferenced field removes it and leaves the rest`() {
        val file = writeDex(twoClassDex())
        val before = DexFile.open(file).use { renders(it) }
        val fIdx = DexFile.open(file).use { findField(it, "LA;->f:I") }
        assertEquals(0, dexCountFieldRefs(file, fIdx).total)
        assertTrue(dexDeleteField(file, "LA;", fIdx))
        DexFile.open(file).use { dex ->
            assertEquals(listOf("g"), fieldNames(dex, "LA;"))
            assertEquals(listOf("h"), fieldNames(dex, "LB;"))
            assertEquals(listOf("m", "n"), methodNames(dex, "LA;"))
            assertEquals(before, renders(dex))
            assertChecksumsValid(file.readBytes())
        }
    }

    @Test
    fun `delete only field empties the field group`() {
        val file = writeDex(
            buildDex(
                listOf(
                    TestClass(
                        "LA;",
                        methods = listOf(
                            TestMethod(
                                "m", "V", emptyList(),
                                codeInsns = intArrayOf(0x0e00)
                            )
                        ),
                        fields = listOf(TestField("only", "I"))
                    )
                )
            )
        )
        val fIdx = DexFile.open(file).use { findField(it, "LA;->only:I") }
        assertTrue(dexDeleteField(file, "LA;", fIdx))
        DexFile.open(file).use { dex ->
            assertEquals(emptyList<String>(), fieldNames(dex, "LA;"))
            assertEquals(listOf("m"), methodNames(dex, "LA;"))
            assertChecksumsValid(file.readBytes())
        }
    }

    @Test
    fun `delete field read in code is refused and file is unchanged`() {
        val file = writeDex(
            buildDex(
                listOf(
                    TestClass(
                        "LA;",
                        fields = listOf(TestField("f", "I"))
                    ),
                    TestClass(
                        "LC;",
                        methods = listOf(
                            TestMethod(
                                "get", "V", emptyList(),
                                codeTemplate = listOf(
                                    FieldAccessUnit("LA;", "f"),
                                    RawUnit(0x0e00)
                                )
                            )
                        )
                    )
                )
            )
        )
        val fIdx = DexFile.open(file).use { findField(it, "LA;->f:I") }
        val refs = dexCountFieldRefs(file, fIdx)
        assertEquals(1, refs.code)
        assertEquals(0, refs.handles)
        assertEquals(0, refs.annotations)
        val beforeSha = sha256(file)
        assertThrows(DexEditException::class.java) {
            dexDeleteField(file, "LA;", fIdx)
        }
        assertEquals(beforeSha, sha256(file))
    }

    @Test
    fun `delete field named only by a handle or enum is refused`() {
        // Method handle kind 0 (static-put) names a field.
        val builder = DexBuilder()
        builder.addClass(
            TestClass(
                "LA;",
                fields = listOf(TestField("f", "I", isStatic = true))
            )
        )
        builder.addMethodHandle(0, 0)
        val file = writeDex(builder.build())
        val refs = dexCountFieldRefs(file, 0)
        assertEquals(0, refs.code)
        assertEquals(1, refs.handles)
        assertEquals(0, refs.annotations)
        val beforeSha = sha256(file)
        assertThrows(DexEditException::class.java) {
            dexDeleteField(file, "LA;", 0)
        }
        assertEquals(beforeSha, sha256(file))
    }

    @Test
    fun `delete field named only by an enum value is refused`() {
        val file = writeDex(
            buildDex(
                listOf(
                    TestClass(
                        "LA;",
                        fields = listOf(TestField("f", "I")),
                        classAnnotations = listOf(
                            TestAnnotation(
                                "Lcom/test/Ann;",
                                members = listOf("v" to TestEnumField(0))
                            )
                        )
                    )
                )
            )
        )
        val refs = dexCountFieldRefs(file, 0)
        assertEquals(0, refs.code)
        assertEquals(0, refs.handles)
        assertEquals(1, refs.annotations)
        val beforeSha = sha256(file)
        assertThrows(DexEditException::class.java) {
            dexDeleteField(file, "LA;", 0)
        }
        assertEquals(beforeSha, sha256(file))
    }

    @Test
    fun `delete static field drops its static value`() {
        val file = writeDex(
            buildDex(
                listOf(
                    TestClass(
                        "LA;",
                        fields = listOf(
                            TestField("a", "I", isStatic = true),
                            TestField("b", "I", isStatic = true)
                        ),
                        staticValues = listOf(TestInt(10), TestInt(20))
                    )
                )
            )
        )
        assertEquals(listOf(10, 20), rawStaticIntValues(file.readBytes(), "LA;"))
        val bIdx = DexFile.open(file).use { findField(it, "LA;->b:I") }
        assertTrue(dexDeleteField(file, "LA;", bIdx))
        DexFile.open(file).use { dex ->
            assertEquals(listOf("a"), fieldNames(dex, "LA;"))
            assertChecksumsValid(file.readBytes())
        }
        // The second static value went with the field; the first
        // stayed (the p-th static field owns the p-th value).
        assertEquals(listOf(10), rawStaticIntValues(file.readBytes(), "LA;"))
    }

    @Test
    fun `delete first static field drops the first static value`() {
        val file = writeDex(
            buildDex(
                listOf(
                    TestClass(
                        "LA;",
                        fields = listOf(
                            TestField("a", "I", isStatic = true),
                            TestField("b", "I", isStatic = true)
                        ),
                        staticValues = listOf(TestInt(10), TestInt(20))
                    )
                )
            )
        )
        val aIdx = DexFile.open(file).use { findField(it, "LA;->a:I") }
        assertTrue(dexDeleteField(file, "LA;", aIdx))
        assertEquals(listOf(20), rawStaticIntValues(file.readBytes(), "LA;"))
        DexFile.open(file).use { dex ->
            assertEquals(listOf("b"), fieldNames(dex, "LA;"))
            assertChecksumsValid(file.readBytes())
        }
    }

    @Test
    fun `delete method drops its annotations directory entry`() {
        val file = writeDex(
            buildDex(
                listOf(
                    TestClass(
                        "LA;",
                        methods = listOf(
                            TestMethod(
                                "m", "V", emptyList(),
                                codeInsns = intArrayOf(0x0e00),
                                annotations = listOf(
                                    TestAnnotation("Lcom/test/Ann;")
                                )
                            ),
                            TestMethod(
                                "n", "V", emptyList(),
                                codeInsns = intArrayOf(0x0e00),
                                annotations = listOf(
                                    TestAnnotation("Lcom/test/Ann;")
                                )
                            )
                        )
                    )
                )
            )
        )
        val mIdx = DexFile.open(file).use { findMethod(it, "LA;->m()V") }
        val nIdx = DexFile.open(file).use { findMethod(it, "LA;->n()V") }
        DexFile.open(file).use { dex ->
            val anns = dex.annotationsOfClass("LA;")
            assertTrue(anns.methodAnnotations.containsKey(mIdx))
            assertTrue(anns.methodAnnotations.containsKey(nIdx))
        }
        assertTrue(dexDeleteMethod(file, "LA;", mIdx))
        DexFile.open(file).use { dex ->
            val anns = dex.annotationsOfClass("LA;")
            assertFalse(anns.methodAnnotations.containsKey(mIdx))
            assertTrue(anns.methodAnnotations.containsKey(nIdx))
            assertEquals(listOf("n"), methodNames(dex, "LA;"))
            assertChecksumsValid(file.readBytes())
        }
    }

    @Test
    fun `delete field drops its annotations directory entry`() {
        val file = writeDex(
            buildDex(
                listOf(
                    TestClass(
                        "LA;",
                        fields = listOf(
                            TestField(
                                "f", "I",
                                annotations = listOf(
                                    TestAnnotation("Lcom/test/Ann;")
                                )
                            ),
                            TestField(
                                "g", "I",
                                annotations = listOf(
                                    TestAnnotation("Lcom/test/Ann;")
                                )
                            )
                        )
                    )
                )
            )
        )
        val fIdx = DexFile.open(file).use { findField(it, "LA;->f:I") }
        val gIdx = DexFile.open(file).use { findField(it, "LA;->g:I") }
        DexFile.open(file).use { dex ->
            val anns = dex.annotationsOfClass("LA;")
            assertTrue(anns.fieldAnnotations.containsKey(fIdx))
            assertTrue(anns.fieldAnnotations.containsKey(gIdx))
        }
        assertTrue(dexDeleteField(file, "LA;", fIdx))
        DexFile.open(file).use { dex ->
            val anns = dex.annotationsOfClass("LA;")
            assertFalse(anns.fieldAnnotations.containsKey(fIdx))
            assertTrue(anns.fieldAnnotations.containsKey(gIdx))
            assertEquals(listOf("g"), fieldNames(dex, "LA;"))
            assertChecksumsValid(file.readBytes())
        }
    }

    @Test
    fun `delete class removes it with its methods and fields`() {
        val file = writeDex(
            buildDex(
                listOf(
                    TestClass(
                        "LA;",
                        methods = listOf(
                            TestMethod(
                                "m", "V", emptyList(),
                                codeTemplate = listOf(
                                    ConstStrUnit("gone"),
                                    RawUnit(0x0e00)
                                )
                            )
                        ),
                        fields = listOf(TestField("f", "I"))
                    ),
                    TestClass(
                        "LB;",
                        methods = listOf(
                            TestMethod(
                                "o", "V", emptyList(),
                                codeTemplate = listOf(
                                    ConstStrUnit("stay"),
                                    RawUnit(0x0e00)
                                )
                            )
                        ),
                        fields = listOf(
                            // An external reference to LA;: the
                            // editor does not block on refs (the UI
                            // confirms first), so this still deletes.
                            TestField("ref", "LA;")
                        )
                    )
                )
            )
        )
        val before = DexFile.open(file).use { renders(it) }
        val oCodeBefore = DexFile.open(file).use { codeOf(it, "LB;", "o") }
        // Own methods (1) + own field (1) + LB;'s field type (1):
        // the class_def's own class_idx site is not counted.
        assertEquals(3, dexCountClassRefs(file, "LA;"))
        val sizeBefore = file.length()
        assertTrue(dexDeleteClass(file, "LA;"))
        DexFile.open(file).use { dex ->
            assertEquals(1, dex.classCount)
            assertEquals(listOf("LB;"), dex.classDescriptors())
            assertEquals(emptyList<String>(), methodNames(dex, "LA;"))
            assertEquals(emptyList<String>(), fieldNames(dex, "LA;"))
            assertEquals(listOf("o"), methodNames(dex, "LB;"))
            assertEquals(listOf("ref"), fieldNames(dex, "LB;"))
            assertEquals(before, renders(dex))
            assertTrue(codeOf(dex, "LB;", "o").contentEquals(oCodeBefore))
            assertChecksumsValid(file.readBytes())
        }
        assertTrue(file.length() < sizeBefore)
    }

    @Test
    fun `delete protected class is refused and file is unchanged`() {
        val file = writeDex(twoClassDex())
        val beforeSha = sha256(file)
        assertThrows(DexEditException::class.java) {
            dexDeleteClass(file, "LA;", setOf("LA;"))
        }
        assertEquals(beforeSha, sha256(file))
    }

    @Test
    fun `delete class at index zero keeps the class defs offset`() {
        val file = writeDex(twoClassDex())
        val defsOffBefore = u32le(file.readBytes(), 100)
        assertTrue(dexDeleteClass(file, "LA;"))
        DexFile.open(file).use { dex ->
            assertEquals(1, dex.classCount)
            assertEquals(listOf("LB;"), dex.classDescriptors())
            assertEquals(defsOffBefore, u32le(file.readBytes(), 100))
            assertChecksumsValid(file.readBytes())
        }
    }

    @Test
    fun `delete class at the end leaves the first class alone`() {
        val file = writeDex(twoClassDex())
        assertTrue(dexDeleteClass(file, "LB;"))
        DexFile.open(file).use { dex ->
            assertEquals(1, dex.classCount)
            assertEquals(listOf("LA;"), dex.classDescriptors())
            assertEquals(listOf("m", "n"), methodNames(dex, "LA;"))
            assertEquals(listOf("f", "g"), fieldNames(dex, "LA;"))
            assertChecksumsValid(file.readBytes())
        }
    }

    @Test
    fun `lifecycle names and manifest descriptors`() {
        assertTrue(dexIsLifecycleMethod("onCreate"))
        assertTrue(dexIsLifecycleMethod("onResume"))
        assertTrue(dexIsLifecycleMethod("onDestroy"))
        assertFalse(dexIsLifecycleMethod("doThing"))
        assertFalse(dexIsLifecycleMethod("oncreate"))
        assertEquals("Lcom/foo/Bar;", dexManifestDescriptor("com.foo", ".Bar"))
        assertEquals("Lcom/foo/Bar;", dexManifestDescriptor("com.foo", "Bar"))
        assertEquals(
            "Lcom/other/Baz;",
            dexManifestDescriptor("com.foo", "com.other.Baz")
        )
    }
}

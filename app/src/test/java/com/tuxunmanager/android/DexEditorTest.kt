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
     * a call site and a method handle (map list entries), a class
     * source file, static values, and const-string / const-string
     * jumbo in code. The string pool holds the edit targets: a
     * method named "hello", an annotation value "short", and
     * unicode values. v0.1.40: the "hello" method loads "short"
     * with both const-string opcodes, takes one parameter named
     * "count" in its debug info, and its class has source file
     * "Foo.java" and static values ["short", 42].
     */
    private fun richDex(alignStrings: Boolean = true): ByteArray {
        val builder = DexBuilder()
        builder.alignStrings = alignStrings
        builder.addClass(
            TestClass(
                "Lcom/test/Foo;",
                methods = listOf(
                    TestMethod(
                        "hello", "V", listOf("I"),
                        codeTemplate = listOf(
                            ConstStrUnit("short"),
                            ConstStrJumboUnit("short"),
                            RawUnit(0x0e)
                        ),
                        debugParamNames = listOf("count"),
                        debugLineStart = 10,
                        debugSetFile = "Foo.java",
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
                        "count", "I", isStatic = true,
                        annotations = listOf(TestAnnotation("Lcom/test/Ann;"))
                    ),
                    TestField("flag", "Z", isStatic = true)
                ),
                classAnnotations = listOf(
                    TestAnnotation(
                        "Lcom/test/Ann;",
                        members = listOf("note" to TestStr("你好世界"))
                    )
                ),
                sourceFile = "Foo.java",
                staticValues = listOf(TestStr("short"), TestInt(42))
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
        // v0.1.40: every resolved value a reorder must leave
        // identical (types, protos, field/method names, source
        // files, call sites, method handles).
        val typeDescriptors = (0 until dex.typeCount).map { dex.typeAt(it) }
        val protoShorties = (0 until dex.protoCount).map { dex.protoShorty(it) }
        val protoSigs = (0 until dex.protoCount).map { dex.protoAt(it) }
        val fieldNames = (0 until dex.fieldCount).map { dex.fieldAt(it) }
        val methodNames = (0 until dex.methodCount).map { dex.methodAt(it) }
        val sourceFiles = dex.classDescriptors().map { dex.sourceFileOfClass(it) }
        val callSiteTexts =
            if (dex.callSiteCount > 0) (0 until dex.callSiteCount).map { dex.callSiteAt(it) }
            else emptyList()
        val methodHandleTexts =
            if (dex.methodHandleCount > 0) (0 until dex.methodHandleCount).map { dex.methodHandleAt(it) }
            else emptyList()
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
    }

    /** "(params)ret" with a parameter type or the return type
     *  replaced when it equals the old value. */
    private fun substProtoSig(sig: String, oldValue: String, newValue: String): String {
        val close = sig.indexOf(')')
        if (close < 0) return sig
        val params = sig.substring(1, close)
        var out = ""
        var i = 0
        while (i < params.length) {
            val start = i
            while (i < params.length && params[i] == '[') i++
            if (i < params.length && params[i] == 'L') {
                i = params.indexOf(';', i) + 1
            } else {
                i++
            }
            val desc = params.substring(start, i)
            out += if (desc == oldValue) newValue else desc
        }
        val ret = sig.substring(close + 1)
        return "(" + out + ")" + (if (ret == oldValue) newValue else ret)
    }

    private fun assertSnapshotUnchanged(
        before: DexSnapshot,
        file: File,
        changedIndex: Int,
        newValue: String
    ) {
        val (newOrder, oldToNew) = dexNewOrder(before.strings, changedIndex, newValue)
        DexFile.open(file).use { dex ->
            assertEquals(before.strings.size, dex.stringCount)
            // The pool is re-sorted: newOrder[newIdx] is the old
            // index of the string now at newIdx.
            for (newIdx in newOrder.indices) {
                val oldIdx = newOrder[newIdx]
                val want = if (oldIdx == changedIndex) newValue else before.strings[oldIdx]
                assertEquals("string $newIdx", want, dex.stringAt(newIdx))
            }
            // The pool must read sorted after the edit.
            for (i in 0 until dex.stringCount - 1) {
                assertTrue(
                    "pool not sorted at $i",
                    dex.stringAt(i) <= dex.stringAt(i + 1)
                )
            }
            assertEquals(before.classCount, dex.classCount)
            assertEquals(before.methodCount, dex.methodCount)
            // v0.1.73: the id tables may have been re-sorted,
            // so ordered lists are compared as sorted sets,
            // sources and annotations per descriptor, and code
            // per method reference with its operands remapped.
            // Resolved values change only where the edited
            // string itself is the value (a renamed method, a
            // renamed type, a source file, a string inside a
            // call site).
            val oldValue = before.strings[changedIndex]
            fun subst(v: String): String = if (v == oldValue) newValue else v
            val newTypes = (0 until dex.typeCount).map { dex.typeAt(it) }
            val newProtos = (0 until dex.protoCount).map { dex.protoAt(it) }
            val newFields = (0 until dex.fieldCount).map { dex.fieldAt(it) }
            val newMethods = (0 until dex.methodCount).map { dex.methodAt(it) }
            // old index -> new index, by looking the
            // substituted reference up in the new table.
            fun deriveMap(
                beforeList: List<String>,
                afterList: List<String>,
                sub: (String) -> String
            ): IntArray {
                val map = IntArray(beforeList.size)
                for (old in beforeList.indices) {
                    val want = sub(beforeList[old])
                    val new = afterList.indexOf(want)
                    assertTrue("lost ref after reorder: $want", new >= 0)
                    map[old] = new
                }
                return map
            }
            val typeMap = deriveMap(before.typeDescriptors, newTypes, ::subst)
            val protoMap = deriveMap(before.protoSigs, newProtos) {
                substProtoSig(it, oldValue, newValue)
            }
            val fieldMap = deriveMap(before.fieldNames, newFields) {
                dexSubstituteFieldRef(it, oldValue, newValue)
            }
            val methodMap = deriveMap(before.methodNames, newMethods) {
                dexSubstituteMethodRef(it, oldValue, newValue)
            }
            assertEquals(
                "type descriptors",
                before.typeDescriptors.map(::subst).sorted(),
                newTypes.sorted()
            )
            assertEquals(
                "proto shorties",
                before.protoShorties.map(::subst).sorted(),
                (0 until dex.protoCount).map { dex.protoShorty(it) }.sorted()
            )
            assertEquals(
                "proto signatures",
                before.protoSigs.map { substProtoSig(it, oldValue, newValue) }.sorted(),
                newProtos.sorted()
            )
            assertEquals(
                "field names",
                before.fieldNames.map {
                    dexSubstituteFieldRef(it, oldValue, newValue)
                }.sorted(),
                newFields.sorted()
            )
            assertEquals(
                "method names",
                before.methodNames.map {
                    dexSubstituteMethodRef(it, oldValue, newValue)
                }.sorted(),
                newMethods.sorted()
            )
            val wantSources = before.annotationTexts.keys.zip(before.sourceFiles)
                .associate { (d, s) -> subst(d) to s?.let(::subst) }
            val gotSources = dex.classDescriptors()
                .associateWith { dex.sourceFileOfClass(it) }
            assertEquals("source files", wantSources, gotSources)
            assertEquals(
                "call sites",
                before.callSiteTexts.map {
                    dexSubstituteAnnotationText(it, oldValue, newValue)
                },
                (0 until dex.callSiteCount).map { dex.callSiteAt(it) }
            )
            assertEquals(
                "method handles",
                before.methodHandleTexts.map {
                    dexSubstituteAnnotationText(it, oldValue, newValue)
                },
                (0 until dex.methodHandleCount).map { dex.methodHandleAt(it) }
            )
            for (descriptor in before.annotationTexts.keys) {
                val ann = dex.annotationsOfClass(subst(descriptor))
                val texts = ann.classAnnotations.map { it.text } +
                    ann.fieldAnnotations.values.flatten().map { it.text } +
                    ann.methodAnnotations.values.flatten().map { it.text } +
                    ann.paramAnnotations.values
                        .flatMap { perParam -> perParam.values.flatten() }
                        .map { it.text }
                // Annotation text changes only where the edited
                // string itself appears (as a value or a member
                // name); the fixture values are distinct, so a
                // plain replace is exact here.
                val expect = before.annotationTexts[descriptor]!!.map { text ->
                    if (changedIndex >= 0 && before.strings[changedIndex] in text) {
                        text.replace(before.strings[changedIndex], newValue)
                    } else {
                        text
                    }
                }
                assertEquals(
                    "annotations of $descriptor",
                    expect.sorted(),
                    texts.sorted()
                )
            }
            for ((descriptor, insns) in before.codeInsns) {
                val newDescriptor = subst(descriptor)
                for ((methodIndex, oldInsns) in insns) {
                    val entry = dex.methodsWithCode(newDescriptor)
                        .first { it.methodIndex == methodMap[methodIndex] }
                    assertTrue("method lost its code: $descriptor#$methodIndex", entry.codeOff != 0L)
                    val wantInsns = dexRemapInsns(
                        oldInsns.toIntArray(), oldToNew,
                        typeMap, protoMap, methodMap, fieldMap
                    )
                    assertEquals(
                        "code of $descriptor#$methodIndex",
                        wantInsns.toList(),
                        dex.readCode(entry.codeOff).insns.toList()
                    )
                }
            }
            for ((descriptor, lines) in before.codeLines) {
                val newDescriptor = subst(descriptor)
                for ((methodIndex, oldLines) in lines) {
                    val entry = dex.methodsWithCode(newDescriptor)
                        .first { it.methodIndex == methodMap[methodIndex] }
                    assertEquals(
                        "debug lines of $descriptor#$methodIndex",
                        oldLines, dex.readCode(entry.codeOff).lineByPc
                    )
                }
            }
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
            // v0.1.40: pool neighbours by index ("hello" is
            // inserted after the "V" shorty and before the
            // "value" annotation member name).
            assertEquals("V", info.prevValue)
            assertEquals("value", info.nextValue)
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
        // The rebuild shrinks the file (a reorder may also splice
        // a few bytes, so only the sign is asserted, not the
        // multiple-of-4 rounding).
        val delta = file.length() - beforeSize
        assertTrue(delta < 0)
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
        // The rebuild grows the file (a reorder may also splice a
        // few bytes, so only the sign is asserted).
        val delta = file.length() - beforeSize
        assertTrue(delta > 0)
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
            // The value moves to a new pool index after a reorder:
            // never read it back at the old index.
            val newIdx = findString(dex, "你好世界😀再长一点点")
            assertTrue(newIdx >= 0)
            assertEquals("你好世界😀再长一点点", dex.stringAt(newIdx))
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

    // ---- v0.1.40: reorder tests ----

    @Test
    fun `reorder across neighbours remaps every reference`() {
        // "hello" -> "nzzz" crosses "note" and "nul" (both
        // annotation member names, uleb128 sites) and lands
        // between "nul" and "run".
        val file = writeDex(richDex())
        val before = DexFile.open(file).use { dex -> DexSnapshot(dex, file.length()) }
        val idx = DexFile.open(file).use { findString(it, "hello") }
        assertTrue(idx >= 0)
        editDexString(file, idx, "nzzz")
        assertSnapshotUnchanged(before, file, idx, "nzzz")
        assertChecksumsValid(file.readBytes())
    }

    @Test
    fun `shorter value can jump to a far slot`() {
        // "hello" -> "a-hello": shorter, and it jumps to the front
        // of the pool (between "a\u0000b" and "call-string").
        val file = writeDex(richDex())
        val before = DexFile.open(file).use { dex -> DexSnapshot(dex, file.length()) }
        val idx = DexFile.open(file).use { findString(it, "hello") }
        assertTrue(idx >= 0)
        editDexString(file, idx, "a-hello")
        assertSnapshotUnchanged(before, file, idx, "a-hello")
        assertChecksumsValid(file.readBytes())
    }

    @Test
    fun `debug parameter names are remapped`() {
        // "count" is the debug parameter name of Foo.hello (and a
        // field name). "fount" crosses "e" and "emoji".
        val file = writeDex(richDex())
        val before = DexFile.open(file).use { dex -> DexSnapshot(dex, file.length()) }
        val idx = DexFile.open(file).use { findString(it, "count") }
        assertTrue(idx >= 0)
        val helloIndex = DexFile.open(file).use { dex ->
            (0 until dex.methodCount).first { dex.methodAt(it).contains("->hello(") }
        }
        DexFile.open(file).use { dex ->
            val (names, setFile) =
                debugInfoOf(file.readBytes(), dex, "Lcom/test/Foo;", helloIndex)
            assertEquals(listOf("count"), names)
            assertEquals("Foo.java", setFile)
        }
        editDexString(file, idx, "fount")
        assertSnapshotUnchanged(before, file, idx, "fount")
        DexFile.open(file).use { dex ->
            // v0.1.73: hello's method index moved with the
            // re-sort — resolve it fresh, the old index names
            // another method now.
            val newHelloIndex = (0 until dex.methodCount)
                .first { dex.methodAt(it).contains("->hello(") }
            val (names, setFile) =
                debugInfoOf(file.readBytes(), dex, "Lcom/test/Foo;", newHelloIndex)
            assertEquals(listOf("fount"), names)
            assertEquals("Foo.java", setFile)
        }
        assertChecksumsValid(file.readBytes())
    }

    @Test
    fun `debug set file and class source file are remapped`() {
        // "Foo.java" is both the class source file and the
        // DBG_SET_FILE of Foo.hello. "Zoo.java" lands between "VI"
        // and "a\u0000b".
        val file = writeDex(richDex())
        val before = DexFile.open(file).use { dex -> DexSnapshot(dex, file.length()) }
        val idx = DexFile.open(file).use { findString(it, "Foo.java") }
        assertTrue(idx >= 0)
        val helloIndex = DexFile.open(file).use { dex ->
            (0 until dex.methodCount).first { dex.methodAt(it).contains("->hello(") }
        }
        editDexString(file, idx, "Zoo.java")
        assertSnapshotUnchanged(before, file, idx, "Zoo.java")
        DexFile.open(file).use { dex ->
            assertEquals("Zoo.java", dex.sourceFileOfClass("Lcom/test/Foo;"))
            // v0.1.73: hello's method index moved with the
            // re-sort — resolve it fresh.
            val newHelloIndex = (0 until dex.methodCount)
                .first { dex.methodAt(it).contains("->hello(") }
            val (names, setFile) =
                debugInfoOf(file.readBytes(), dex, "Lcom/test/Foo;", newHelloIndex)
            assertEquals(listOf("count"), names)
            assertEquals("Zoo.java", setFile)
        }
        assertChecksumsValid(file.readBytes())
    }

    @Test
    fun `static values are remapped`() {
        val file = writeDex(richDex())
        val before = DexFile.open(file).use { dex -> DexSnapshot(dex, file.length()) }
        DexFile.open(file).use { dex ->
            assertEquals(
                listOf("short", 42),
                staticValuesOf(file.readBytes(), dex, "Lcom/test/Foo;")
            )
        }
        val idx = DexFile.open(file).use { findString(it, "short") }
        assertTrue(idx >= 0)
        editDexString(file, idx, "a much longer annotation value here")
        assertSnapshotUnchanged(before, file, idx, "a much longer annotation value here")
        DexFile.open(file).use { dex ->
            assertEquals(
                listOf("a much longer annotation value here", 42),
                staticValuesOf(file.readBytes(), dex, "Lcom/test/Foo;")
            )
        }
        assertChecksumsValid(file.readBytes())
    }

    /** A dex with [fillerCount] filler methods ("a000", "a001",
     *  ...) and one annotated method, so the annotation's member
     *  name and value sit at large pool indices. */
    private fun manyStringsDex(
        fillerCount: Int,
        memberName: String,
        annotatedValue: String
    ): ByteArray {
        val builder = DexBuilder()
        val fillers = (0 until fillerCount).map { i ->
            TestMethod("a%03d".format(i), "V")
        }
        builder.addClass(
            TestClass(
                "Lcom/test/Many;",
                methods = fillers + TestMethod(
                    "hello", "V",
                    annotations = listOf(
                        TestAnnotation(
                            "Lcom/test/Ann;",
                            members = listOf(memberName to TestStr(annotatedValue))
                        )
                    )
                )
            )
        )
        return builder.build()
    }

    @Test
    fun `annotation member name uleb128 shrinks across 127-128`() {
        // 130 fillers put the member name "member" at pool index
        // 135 (2-byte uleb128). Editing it to "0member" moves it
        // to index 0 (1-byte uleb128), so the annotation item
        // shrinks by one byte and everything after it shifts.
        val file = writeDex(manyStringsDex(130, "member", "short"))
        val before = DexFile.open(file).use { dex -> DexSnapshot(dex, file.length()) }
        val idx = DexFile.open(file).use { findString(it, "member") }
        assertTrue(idx >= 0)
        assertEquals(135, idx)
        editDexString(file, idx, "0member")
        assertSnapshotUnchanged(before, file, idx, "0member")
        DexFile.open(file).use { dex ->
            assertEquals(0, findString(dex, "0member"))
        }
        assertChecksumsValid(file.readBytes())
    }

    @Test
    fun `annotation string value fixed width shrinks across 255-256`() {
        // 260 fillers put the annotation value "mid-value" at pool
        // index 266 (2-byte fixed payload). Editing it to
        // "0mid-value" moves it to index 0 (1-byte payload), so
        // the header byte's value_arg changes too.
        val file = writeDex(manyStringsDex(260, "value", "mid-value"))
        val before = DexFile.open(file).use { dex -> DexSnapshot(dex, file.length()) }
        val idx = DexFile.open(file).use { findString(it, "mid-value") }
        assertTrue(idx >= 0)
        assertEquals(266, idx)
        editDexString(file, idx, "0mid-value")
        assertSnapshotUnchanged(before, file, idx, "0mid-value")
        DexFile.open(file).use { dex ->
            assertEquals(0, findString(dex, "0mid-value"))
        }
        assertChecksumsValid(file.readBytes())
    }

    // ---- v0.1.40: raw readers for things DexFile does not expose
    // (debug parameter names / DBG_SET_FILE, static_values) ----

    private fun testReadU32(bytes: ByteArray, off: Int): Int =
        (bytes[off].toInt() and 0xFF) or
            ((bytes[off + 1].toInt() and 0xFF) shl 8) or
            ((bytes[off + 2].toInt() and 0xFF) shl 16) or
            ((bytes[off + 3].toInt() and 0xFF) shl 24)

    private fun testReadUleb128(bytes: ByteArray, pos: Int): Pair<Int, Int> {
        var result = 0L
        var shift = 0
        var p = pos
        while (true) {
            val b = bytes[p].toInt() and 0xFF
            p++
            result = result or ((b and 0x7F).toLong() shl shift)
            if (b and 0x80 == 0) break
            shift += 7
        }
        return result.toInt() to p
    }

    /** (parameter names, DBG_SET_FILE value) of one method's
     *  debug_info, parsed straight from the file bytes. */
    private fun debugInfoOf(
        bytes: ByteArray,
        dex: DexFile,
        descriptor: String,
        methodIndex: Int
    ): Pair<List<String?>, String?> {
        val entry = dex.methodsWithCode(descriptor)
            .first { it.methodIndex == methodIndex }
        val debugOff = testReadU32(bytes, entry.codeOff.toInt() + 8)
        assertTrue("method has debug info", debugOff != 0)
        var p = debugOff
        val (_, afterLine) = testReadUleb128(bytes, p)
        p = afterLine
        val (paramCount, afterCount) = testReadUleb128(bytes, p)
        p = afterCount
        val names = ArrayList<String?>()
        repeat(paramCount) {
            val (stored, afterName) = testReadUleb128(bytes, p)
            names.add(if (stored == 0) null else dex.stringAt(stored - 1))
            p = afterName
        }
        var setFile: String? = null
        while (true) {
            val op = bytes[p].toInt() and 0xFF
            p++
            when (op) {
                0x00 -> break
                0x01 -> {
                    val (_, q) = testReadUleb128(bytes, p)
                    p = q
                }
                0x02 -> {
                    // sleb128: same byte length as uleb128.
                    var q = p
                    while (bytes[q].toInt() and 0x80 != 0) q++
                    p = q + 1
                }
                0x03 -> repeat(3) {
                    val (_, q) = testReadUleb128(bytes, p)
                    p = q
                }
                0x04 -> repeat(4) {
                    val (_, q) = testReadUleb128(bytes, p)
                    p = q
                }
                0x05, 0x06 -> {
                    val (_, q) = testReadUleb128(bytes, p)
                    p = q
                }
                0x07, 0x08 -> Unit
                0x09 -> {
                    val (idx, q) = testReadUleb128(bytes, p)
                    setFile = dex.stringAt(idx)
                    p = q
                }
                else -> Unit // 0x0A-0xFF: special opcodes
            }
        }
        return names to setFile
    }

    /** One encoded_value from a static_values array, resolved to a
     *  plain value (String / Int / Boolean / null). */
    private fun testDecodeStaticValue(
        bytes: ByteArray,
        dex: DexFile,
        pos: Int
    ): Pair<Any?, Int> {
        val first = bytes[pos].toInt() and 0xFF
        val valueArg = (first ushr 5) and 0x7
        val valueType = first and 0x1F
        val payloadPos = pos + 1
        val payloadBytes = valueArg + 1
        fun unsigned(): Long {
            var v = 0L
            for (b in 0 until payloadBytes) {
                v = v or ((bytes[payloadPos + b].toInt() and 0xFF).toLong() shl (b * 8))
            }
            return v
        }
        return when (valueType) {
            0x17 -> dex.stringAt(unsigned().toInt()) to payloadPos + payloadBytes
            0x04 -> {
                var v = unsigned()
                if (payloadBytes < 8 &&
                    v and (1L shl (payloadBytes * 8 - 1)) != 0L
                ) {
                    v -= (1L shl (payloadBytes * 8))
                }
                v.toInt() to payloadPos + payloadBytes
            }
            0x1f -> (valueArg != 0) to payloadPos
            0x1e -> null to payloadPos
            else -> throw AssertionError("unsupported static value type: $valueType")
        }
    }

    /** The static_values array of one class, as resolved values. */
    private fun staticValuesOf(
        bytes: ByteArray,
        dex: DexFile,
        descriptor: String
    ): List<Any?> {
        val classDefsSize = testReadU32(bytes, 96)
        val classDefsOff = testReadU32(bytes, 100)
        for (i in 0 until classDefsSize) {
            val base = classDefsOff + i * 32
            val typeIdx = testReadU32(bytes, base)
            if (dex.typeAt(typeIdx) != descriptor) continue
            val staticOff = testReadU32(bytes, base + 28)
            assertTrue("class has static values", staticOff != 0)
            val (count, afterCount) = testReadUleb128(bytes, staticOff)
            var p = afterCount
            val values = ArrayList<Any?>()
            repeat(count) {
                val (value, next) = testDecodeStaticValue(bytes, dex, p)
                values.add(value)
                p = next
            }
            return values
        }
        throw AssertionError("class not found: $descriptor")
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
     *  come out byte-identical. v0.1.40: the new value is looked
     *  up at its NEW index (a reorder moves it), and the pool
     *  must read sorted afterwards. */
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
            val newIdx = findString(dex, newValue)
            assertTrue("new value not in pool: $newValue", newIdx >= 0)
            assertEquals(newValue, dex.stringAt(newIdx))
            for (i in 0 until dex.stringCount - 1) {
                assertTrue(
                    "pool not sorted at $i",
                    dex.stringAt(i) <= dex.stringAt(i + 1)
                )
            }
        }
        if (newValue.length > oldValue.length) {
            assertTrue("rebuild grows the dex", dexFile.length() > beforeSize)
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
    fun `real apk short edit can cross pool neighbours and repacks`() {
        // v0.1.40: "classes.dex" -> "cls.dex" used to be refused
        // (it sorts after the next pool entry
        // "classes\\d*\\.dex"). Now the pool is re-sorted and the
        // value lands about 62 slots later, between
        // "closestValue\$delegate" and "cls:".
        realApkEdit("classes.dex", "cls.dex", "cross-short")
    }

    @Test
    fun `real apk long edit can cross pool neighbours and repacks`() {
        // v0.1.40: "resources.arsc" -> a longer value that sorts
        // far away (near the end of the pool, past
        // "resources.arsc not found in archive" and thousands of
        // other entries).
        realApkEdit(
            "resources.arsc",
            "zzzz-resources-test-longer-value-0123456789",
            "cross-long"
        )
    }

    // ---- v0.1.97 sweep: dex "改" chain regressions. ----

    private fun u16(bytes: ByteArray, off: Int): Int =
        (bytes[off].toInt() and 0xFF) or ((bytes[off + 1].toInt() and 0xFF) shl 8)

    private fun u32(bytes: ByteArray, off: Int): Int =
        (bytes[off].toInt() and 0xFF) or ((bytes[off + 1].toInt() and 0xFF) shl 8) or
            ((bytes[off + 2].toInt() and 0xFF) shl 16) or
            ((bytes[off + 3].toInt() and 0xFF) shl 24)

    private fun putU16(bytes: ByteArray, off: Int, v: Int) {
        bytes[off] = (v and 0xFF).toByte()
        bytes[off + 1] = ((v ushr 8) and 0xFF).toByte()
    }

    private fun putU32(bytes: ByteArray, off: Int, v: Int) {
        bytes[off] = (v and 0xFF).toByte()
        bytes[off + 1] = ((v ushr 8) and 0xFF).toByte()
        bytes[off + 2] = ((v ushr 16) and 0xFF).toByte()
        bytes[off + 3] = ((v ushr 24) and 0xFF).toByte()
    }

    private fun classDefsOff(bytes: ByteArray): Int = u32(bytes, 100)

    private fun classDefField(bytes: ByteArray, defIdx: Int, fieldOff: Int): Int =
        u32(bytes, classDefsOff(bytes) + defIdx * 32 + fieldOff)

    private fun codeOffOfMethod(bytes: ByteArray, descriptor: String): Int {
        val f = writeDex(bytes, "tmp-codeoff.dex")
        DexFile.open(f).use { dex ->
            val entry = dex.methodsWithCode(descriptor).firstOrNull()
                ?: throw AssertionError("no code for $descriptor")
            return entry.codeOff.toInt()
        }
    }

    /** One class LA; with one method m ()V whose code is [codeInsns]
     *  (raw units), plus a dummy string-only call site so the dex
     *  has a map (the proto delete path needs one). */
    private fun oneMethodDex97(codeInsns: IntArray): ByteArray {
        val b = DexBuilder()
        b.addClass(
            TestClass(
                "LA;",
                methods = listOf(TestMethod("m", "V", codeInsns = codeInsns))
            )
        )
        b.addCallSite(listOf(CallSiteString("dummy")))
        return b.build()
    }

    /** One class LA; with one method m ()V whose code is built from
     *  a code template, plus the same dummy call site. */
    private fun oneTemplateDex97(template: List<TestCodeUnit>): ByteArray {
        val b = DexBuilder()
        b.addClass(
            TestClass(
                "LA;",
                methods = listOf(TestMethod("m", "V", codeTemplate = template))
            )
        )
        b.addCallSite(listOf(CallSiteString("dummy")))
        return b.build()
    }

    @Test
    fun `dexRemapInsns remaps the 0xfa proto at pc+3 and leaves the registers`() {
        // 45cc layout: [count|op, method 0, regs 0x0010, proto 0],
        // then return-void. protoMap swaps proto 0 and 1.
        val insns = intArrayOf(0x02fa, 0, 0x0010, 0, 0x000e)
        // No const-string in the code, so the string map is never
        // indexed; the proto map swaps proto 0 and 1.
        val out = dexRemapInsns(insns, intArrayOf(0), protoOldToNew = intArrayOf(1, 0))
        assertEquals(1, out[3])
        assertEquals(0x0010, out[2])
        assertEquals(0x000e, out[4])
    }

    @Test
    fun `dexDeleteDeadProtos keeps a proto referenced only by invoke-polymorphic`() {
        val bytes = oneTemplateDex97(
            listOf(InvokePolymorphicUnit("Ljava/lang/String;", listOf("I")))
        )
        val f = writeDex(bytes, "poly-live.dex")
        assertEquals(0, dexDeleteDeadProtos(f))
    }

    @Test
    fun `negative static values offset is refused`() {
        val b = DexBuilder()
        b.addClass(
            TestClass(
                "LA;",
                methods = listOf(TestMethod("m", "V", codeInsns = intArrayOf(0x000e))),
                staticValues = listOf(TestInt(1))
            )
        )
        b.addCallSite(listOf(CallSiteString("dummy")))
        val patched = b.build().copyOf()
        putU32(patched, classDefsOff(patched) + 28, -1)
        val f = writeDex(patched, "neg-static-values.dex")
        assertThrows(DexEditException::class.java) { dexDeleteDeadProtos(f) }
    }

    @Test
    fun `negative debug info offset is refused`() {
        val b = DexBuilder()
        b.addClass(
            TestClass(
                "LA;",
                methods = listOf(
                    TestMethod(
                        "m", "V",
                        codeInsns = intArrayOf(0x000e),
                        debugParamNames = listOf("p0")
                    )
                )
            )
        )
        b.addCallSite(listOf(CallSiteString("dummy")))
        val bytes = b.build()
        val patched = bytes.copyOf()
        putU32(patched, codeOffOfMethod(bytes, "LA;") + 8, -1)
        val f = writeDex(patched, "neg-debug.dex")
        assertThrows(DexEditException::class.java) { dexDeleteDeadProtos(f) }
    }

    @Test
    fun `negative class data offset is refused`() {
        val patched = oneMethodDex97(intArrayOf(0x000e)).copyOf()
        putU32(patched, classDefsOff(patched) + 24, -1)
        val f = writeDex(patched, "neg-class-data.dex")
        assertThrows(DexEditException::class.java) { dexDeleteDeadProtos(f) }
    }

    @Test
    fun `negative annotation item offset is refused`() {
        val b = DexBuilder()
        b.addClass(
            TestClass(
                "LA;",
                fields = listOf(
                    TestField(
                        "x", "I", isStatic = true,
                        annotations = listOf(
                            TestAnnotation("Lann;", members = listOf("v" to TestInt(1)))
                        )
                    )
                )
            )
        )
        b.addCallSite(listOf(CallSiteString("dummy")))
        val bytes = b.build()
        val patched = bytes.copyOf()
        val dirOff = classDefField(bytes, 0, 20)
        // field entry 0: [field_idx u32][set_off u32] at dir+16;
        // the set is [size u32][item_off u32] — patch the ITEM
        // offset (setOff+4) to -1.
        val setOff = u32(bytes, dirOff + 20)
        putU32(patched, setOff + 4, -1)
        val f = writeDex(patched, "neg-ann-item.dex")
        val ex = assertThrows(DexEditException::class.java) {
            dexDeleteDeadProtos(f)
        }
        assertTrue((ex.message ?: "").contains("annotation offset"))
    }

    @Test
    fun `five-byte method-type payload with an out-of-range index is refused`() {
        val b = DexBuilder()
        b.addClass(
            TestClass(
                "LA;",
                methods = listOf(TestMethod("m", "V", codeInsns = intArrayOf(0x000e)))
            )
        )
        b.addCallSite(listOf(CallSiteString("dummy")))
        b.addCallSite(listOf(CallSiteProto("I", emptyList())))
        val bytes = b.build()
        // Find the call-site array: first [0x01, 0x15, 0x01] at or
        // after dataOff (count=1, header 0x15, proto index 1).
        val start = u32(bytes, 108)
        var hdr = -1
        for (i in start until bytes.size - 2) {
            if (bytes[i] == 0x01.toByte() && bytes[i + 1] == 0x15.toByte() &&
                bytes[i + 2] == 0x01.toByte() && i + 6 < bytes.size &&
                bytes[i + 3] == 0.toByte() && bytes[i + 4] == 0.toByte() &&
                bytes[i + 5] == 0.toByte() && bytes[i + 6] == 0x01.toByte()
            ) {
                hdr = i + 1
                break
            }
        }
        assertTrue(hdr >= 0)
        val patched = bytes.copyOf()
        patched[hdr] = 0x95.toByte() // value_arg 4 -> 5 payload bytes
        val f = writeDex(patched, "five-byte-type.dex")
        assertThrows(DexEditException::class.java) { dexDeleteDeadProtos(f) }
    }

    @Test
    fun `pool string info measures the real header size`() {
        val bytes = oneMethodDex97(intArrayOf(0x000e))
        // String "m" (the method name): 1-char item [0x01]['m'][0],
        // followed by 1 pad byte (alignStrings). Expand the length
        // header to the non-minimal 2-byte form in place.
        val f0 = writeDex(bytes, "pool-hdr-src.dex")
        val idx = DexFile.open(f0).use { it.stringIndexOf("m") }
        val off = u32(bytes, u32(bytes, 60) + idx * 4)
        val patched = bytes.copyOf()
        patched[off] = 0x81.toByte()
        patched[off + 1] = 0x00.toByte()
        patched[off + 2] = 'm'.code.toByte()
        patched[off + 3] = 0x00.toByte()
        val f = writeDex(patched, "pool-hdr.dex")
        assertEquals(1, dexPoolStringInfo(f, idx).oldByteLength)
    }

    @Test
    fun `out-of-range proto operand in code is refused on a reorder edit`() {
        val raw = oneTemplateDex97(listOf(ConstMethodTypeUnit("I", emptyList())))
        val codeOff = codeOffOfMethod(raw, "LA;")
        val patched = raw.copyOf()
        putU16(patched, codeOff + 16 + 2, 99)
        val src = writeDex(patched, "bad-proto-src.dex")
        val strIdx = DexFile.open(src).use { it.stringIndexOf("LA;") }
        val f = writeDex(patched, "bad-proto.dex")
        assertThrows(DexEditException::class.java) {
            editDexString(f, strIdx, "Lz;")
        }
    }

    @Test
    fun `out-of-range annotation directory method index is refused on a reorder edit`() {
        val b = DexBuilder()
        b.addClass(
            TestClass(
                "LA;",
                methods = listOf(
                    TestMethod(
                        "m", "V",
                        codeInsns = intArrayOf(0x000e),
                        annotations = listOf(
                            TestAnnotation("Lann;", members = listOf("v" to TestInt(1)))
                        )
                    )
                )
            )
        )
        b.addCallSite(listOf(CallSiteString("dummy")))
        val bytes = b.build()
        val patched = bytes.copyOf()
        val dirOff = classDefField(bytes, 0, 20)
        // method entry 0 (fieldSize is 0): index at dir+16.
        putU32(patched, dirOff + 16, 99)
        val src = writeDex(patched, "bad-ann-dir-src.dex")
        val strIdx = DexFile.open(src).use { it.stringIndexOf("LA;") }
        val f = writeDex(patched, "bad-ann-dir.dex")
        assertThrows(DexEditException::class.java) {
            editDexString(f, strIdx, "Lz;")
        }
    }

    @Test
    fun `fill-array-data payload with a negative size is refused`() {
        val bytes = oneMethodDex97(
            intArrayOf(0x0026, 3, 0, 0x0300, 1, 0xFFFF, 0xFFFF, 0x000e)
        )
        val f = writeDex(bytes, "neg-fill-array.dex")
        assertThrows(DexEditException::class.java) { dexDeleteDeadProtos(f) }
    }

    @Test
    fun `javaToDescriptor prefers the known inner-class form`() {
        val b = DexBuilder()
        b.addClass(TestClass("Ljava/util/Map\$Entry;"))
        val known = DexFile.open(writeDex(b.build(), "inner-known.dex")).use { d ->
            (0 until d.typeCount).map { d.typeAt(it) }.toSet()
        }
        assertEquals(
            "Ljava/util/Map\$Entry;",
            javaToDescriptor("java.util.Map.Entry", known)
        )
    }
}

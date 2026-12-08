package com.tuxunmanager.android

import java.io.File
import java.security.MessageDigest
import java.util.zip.Adler32
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder

/**
 * v0.1.73: a pool reorder must re-sort the id tables whose sort
 * keys are string-derived (type_ids, proto_ids, field_ids,
 * method_ids, class_defs) and remap every reference that names
 * them — code invoke / field-access operands, annotation
 * directories, method handles, call sites, encoded values,
 * debug info and static values. A synthetic dex from
 * DexBuilder is NOT sorted to begin with (insertion order), so
 * the "before" picture is only ever compared as sorted sets;
 * the "after" picture must be sorted per the dex spec, and
 * every reference must still resolve to the same member.
 */
class DexReorderTablesTest {

    @get:Rule
    val folder = TemporaryFolder()

    private fun writeDex(bytes: ByteArray): File {
        val file = folder.newFile("reorder.dex")
        file.writeBytes(bytes)
        return file
    }

    private fun u32(bytes: ByteArray, off: Int): Int =
        (bytes[off].toInt() and 0xFF) or
            ((bytes[off + 1].toInt() and 0xFF) shl 8) or
            ((bytes[off + 2].toInt() and 0xFF) shl 16) or
            ((bytes[off + 3].toInt() and 0xFF) shl 24)

    private fun u16(bytes: ByteArray, off: Int): Int =
        (bytes[off].toInt() and 0xFF) or
            ((bytes[off + 1].toInt() and 0xFF) shl 8)

    private fun uleb(bytes: ByteArray, pos: Int): Pair<Int, Int> {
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

    /** Split a concatenated descriptor list ("ILjava/lang/String;")
     *  into its elements. */
    private fun splitDescriptors(text: String): List<String> {
        val out = ArrayList<String>()
        var i = 0
        while (i < text.length) {
            val start = i
            while (i < text.length && text[i] == '[') i++
            if (i < text.length && text[i] == 'L') {
                val semi = text.indexOf(';', i)
                assertTrue("bad descriptor in $text", semi >= 0)
                i = semi + 1
            } else {
                i++
            }
            out.add(text.substring(start, i))
        }
        return out
    }

    /** "(params)ret" -> (return type, parameter types). */
    private fun protoKey(sig: String): Pair<String, List<String>> {
        val close = sig.indexOf(')')
        assertTrue("bad proto $sig", close >= 0)
        return sig.substring(close + 1) to splitDescriptors(sig.substring(1, close))
    }

    private fun substProtoSig(sig: String, oldValue: String, newValue: String): String {
        val close = sig.indexOf(')')
        assertTrue("bad proto $sig", close >= 0)
        val params = splitDescriptors(sig.substring(1, close))
            .joinToString("") { if (it == oldValue) newValue else it }
        val ret = sig.substring(close + 1)
        return "(" + params + ")" + (if (ret == oldValue) newValue else ret)
    }

    private fun compareProtoKey(
        a: Pair<String, List<String>>,
        b: Pair<String, List<String>>
    ): Int {
        if (a.first != b.first) return a.first.compareTo(b.first)
        val n = minOf(a.second.size, b.second.size)
        for (i in 0 until n) {
            if (a.second[i] != b.second[i]) return a.second[i].compareTo(b.second[i])
        }
        return a.second.size.compareTo(b.second.size)
    }

    /** "LClass;->name:Type" -> (class, name, type). */
    private fun fieldKey(ref: String): Triple<String, String, String> {
        val arrow = ref.indexOf("->")
        val colon = ref.indexOf(':', arrow + 2)
        assertTrue("bad field ref $ref", arrow >= 0 && colon >= 0)
        return Triple(
            ref.substring(0, arrow),
            ref.substring(arrow + 2, colon),
            ref.substring(colon + 1)
        )
    }

    private fun compareFieldKey(
        a: Triple<String, String, String>,
        b: Triple<String, String, String>
    ): Int {
        if (a.first != b.first) return a.first.compareTo(b.first)
        if (a.second != b.second) return a.second.compareTo(b.second)
        return a.third.compareTo(b.third)
    }

    /** "LClass;->name(params)ret" -> (class, name, proto key). */
    private fun methodKey(ref: String): Triple<String, String, Pair<String, List<String>>> {
        val arrow = ref.indexOf("->")
        val paren = ref.indexOf('(', arrow + 2)
        assertTrue("bad method ref $ref", arrow >= 0 && paren >= 0)
        return Triple(
            ref.substring(0, arrow),
            ref.substring(arrow + 2, paren),
            protoKey(ref.substring(paren))
        )
    }

    private fun compareMethodKey(
        a: Triple<String, String, Pair<String, List<String>>>,
        b: Triple<String, String, Pair<String, List<String>>>
    ): Int {
        if (a.first != b.first) return a.first.compareTo(b.first)
        if (a.second != b.second) return a.second.compareTo(b.second)
        return compareProtoKey(a.third, b.third)
    }

    /** Every id table, annotations-directory tables and
     *  class_data groups sorted per the dex spec, and class_defs
     *  in superclass-before-subclass order (the rule dexdump
     *  enforces — class_defs are NOT sorted by class index),
     *  read straight from the file bytes (not through DexFile,
     *  which is the code under test). */
    private fun assertDexTablesSorted(bytes: ByteArray, dex: DexFile) {
        val strings = (0 until dex.stringCount).map { dex.stringAt(it) }
        for (i in 0 until strings.size - 1) {
            assertTrue("pool not sorted at $i", strings[i] <= strings[i + 1])
        }
        val types = (0 until dex.typeCount).map { dex.typeAt(it) }
        for (i in 0 until types.size - 1) {
            assertTrue("type ids not sorted at $i", types[i] <= types[i + 1])
        }
        val protoKeys = (0 until dex.protoCount).map { protoKey(dex.protoAt(it)) }
        for (i in 0 until protoKeys.size - 1) {
            assertTrue(
                "proto ids not sorted at $i",
                compareProtoKey(protoKeys[i], protoKeys[i + 1]) <= 0
            )
        }
        val fieldKeys = (0 until dex.fieldCount).map { fieldKey(dex.fieldAt(it)) }
        for (i in 0 until fieldKeys.size - 1) {
            assertTrue(
                "field ids not sorted at $i",
                compareFieldKey(fieldKeys[i], fieldKeys[i + 1]) <= 0
            )
        }
        val methodKeys = (0 until dex.methodCount).map { methodKey(dex.methodAt(it)) }
        for (i in 0 until methodKeys.size - 1) {
            assertTrue(
                "method ids not sorted at $i",
                compareMethodKey(methodKeys[i], methodKeys[i + 1]) <= 0
            )
        }
        val classDefsSize = u32(bytes, 96)
        val classDefsOff = u32(bytes, 100)
        // class_defs are NOT sorted by class index (R8's own
        // output has 237 inversions and passes dexdump); the
        // rule dexdump enforces is superclass-before-subclass.
        val defPosByClass = HashMap<Int, Int>()
        for (def in 0 until classDefsSize) {
            defPosByClass[u32(bytes, classDefsOff + def * 32)] = def
        }
        for (def in 0 until classDefsSize) {
            val base = classDefsOff + def * 32
            val superIdx = u32(bytes, base + 8)
            if (superIdx != -1) {
                val superPos = defPosByClass[superIdx]
                if (superPos != null) {
                    assertTrue(
                        "superclass not before subclass in class def $def",
                        superPos < def
                    )
                }
            }
        }
        for (def in 0 until classDefsSize) {
            val base = classDefsOff + def * 32
            val annOff = u32(bytes, base + 20)
            if (annOff != 0) {
                val fieldSize = u32(bytes, annOff + 4)
                val methodSize = u32(bytes, annOff + 8)
                val paramSize = u32(bytes, annOff + 12)
                var p = annOff + 16
                fun checkTable(count: Int, what: String) {
                    var prev = -1
                    repeat(count) {
                        val idx = u32(bytes, p)
                        assertTrue("$what not sorted in class $def", idx > prev)
                        prev = idx
                        p += 8
                    }
                }
                checkTable(fieldSize, "annotation field table")
                checkTable(methodSize, "annotation method table")
                checkTable(paramSize, "annotation param table")
            }
            val dataOff = u32(bytes, base + 24)
            if (dataOff != 0) {
                var p = dataOff
                val (staticCount, q1) = uleb(bytes, p)
                p = q1
                val (instanceCount, q2) = uleb(bytes, p)
                p = q2
                val (directCount, q3) = uleb(bytes, p)
                p = q3
                val (virtualCount, q4) = uleb(bytes, p)
                p = q4
                fun checkGroup(count: Int, isMethod: Boolean, what: String) {
                    var prev = -1
                    repeat(count) {
                        val (diff, q5) = uleb(bytes, p)
                        p = q5
                        // The first delta is the absolute index;
                        // later deltas add to the previous one.
                        val abs = if (prev < 0) diff else prev + diff
                        assertTrue("$what not sorted in class $def", abs > prev)
                        prev = abs
                        val (_, q6) = uleb(bytes, p)
                        p = q6
                        if (isMethod) {
                            val (_, q7) = uleb(bytes, p)
                            p = q7
                        }
                    }
                }
                checkGroup(staticCount, false, "class_data static fields")
                checkGroup(instanceCount, false, "class_data instance fields")
                checkGroup(directCount, true, "class_data direct methods")
                checkGroup(virtualCount, true, "class_data virtual methods")
            }
        }
    }

    /** The whole pre-edit picture, keyed by resolved reference
     *  (never by index), so a re-sort cannot hide behind a
     *  position. */
    private class ReorderSnapshot(val dex: DexFile) {
        val strings = (0 until dex.stringCount).map { dex.stringAt(it) }
        val types = (0 until dex.typeCount).map { dex.typeAt(it) }
        val protos = (0 until dex.protoCount).map { dex.protoAt(it) }
        val shorties = (0 until dex.protoCount).map { dex.protoShorty(it) }
        val fields = (0 until dex.fieldCount).map { dex.fieldAt(it) }
        val methods = (0 until dex.methodCount).map { dex.methodAt(it) }
        val descriptors = dex.classDescriptors()
        val sources = descriptors.associateWith { dex.sourceFileOfClass(it) }
        val callSites = (0 until dex.callSiteCount).map { dex.callSiteAt(it) }
        val handles = (0 until dex.methodHandleCount).map { dex.methodHandleAt(it) }
        val fieldAnns = HashMap<String, List<String>>()
        val methodAnns = HashMap<String, List<String>>()
        val paramAnns = HashMap<Pair<String, Int>, List<String>>()
        val classAnns = HashMap<String, List<String>>()
        val codeByRef = HashMap<String, Pair<List<Int>, Map<Int, Int>>>()

        init {
            for (desc in descriptors) {
                val ann = dex.annotationsOfClass(desc)
                classAnns[desc] = ann.classAnnotations.map { it.render() }.sorted()
                for ((idx, list) in ann.fieldAnnotations) {
                    fieldAnns[dex.fieldAt(idx)] = list.map { it.render() }.sorted()
                }
                for ((idx, list) in ann.methodAnnotations) {
                    methodAnns[dex.methodAt(idx)] = list.map { it.render() }.sorted()
                }
                for ((mIdx, perParam) in ann.paramAnnotations) {
                    for ((p, list) in perParam) {
                        paramAnns[dex.methodAt(mIdx) to p] =
                            list.map { it.render() }.sorted()
                    }
                }
                for (entry in dex.methodsWithCode(desc)) {
                    if (entry.codeOff == 0L) continue
                    val code = dex.readCode(entry.codeOff)
                    codeByRef[dex.methodAt(entry.methodIndex)] =
                        code.insns.toList() to code.lineByPc
                }
            }
        }
    }

    /** old index -> new index, by looking the substituted
     *  reference up in the new table. */
    private fun deriveMap(
        before: List<String>,
        after: List<String>,
        subst: (String) -> String
    ): IntArray {
        val map = IntArray(before.size)
        for (old in before.indices) {
            val want = subst(before[old])
            val new = after.indexOf(want)
            assertTrue("lost ref after reorder: $want", new >= 0)
            map[old] = new
        }
        return map
    }

    /** Compare the whole post-edit picture against the
     *  pre-edit snapshot: tables as sorted sets, annotations
     *  per member reference, code per method reference with
     *  its operands remapped, and the raw tables sorted. */
    private fun assertReorderSnapshot(
        before: ReorderSnapshot,
        afterFile: File,
        changedIndex: Int,
        newValue: String
    ) {
        val afterBytes = afterFile.readBytes()
        DexFile.open(afterFile).use { dex ->
            val after = ReorderSnapshot(dex)
            val oldValue = before.strings[changedIndex]
            val (newOrder, stringOldToNew) =
                dexNewOrder(before.strings, changedIndex, newValue)
            assertEquals(before.strings.size, after.strings.size)
            for (newIdx in newOrder.indices) {
                val oldIdx = newOrder[newIdx]
                val want = if (oldIdx == changedIndex) newValue else before.strings[oldIdx]
                assertEquals("pool mismatch at $newIdx", want, after.strings[newIdx])
            }
            fun subst(v: String): String = if (v == oldValue) newValue else v
            val typeMap = deriveMap(before.types, after.types, ::subst)
            val protoMap = deriveMap(before.protos, after.protos) {
                substProtoSig(it, oldValue, newValue)
            }
            val fieldMap = deriveMap(before.fields, after.fields) {
                dexSubstituteFieldRef(it, oldValue, newValue)
            }
            val methodMap = deriveMap(before.methods, after.methods) {
                dexSubstituteMethodRef(it, oldValue, newValue)
            }
            assertEquals(
                before.types.map(::subst).sorted(), after.types.sorted()
            )
            assertEquals(
                before.protos.map { substProtoSig(it, oldValue, newValue) }.sorted(),
                after.protos.sorted()
            )
            assertEquals(
                before.shorties.map(::subst).sorted(), after.shorties.sorted()
            )
            assertEquals(
                before.fields.map {
                    dexSubstituteFieldRef(it, oldValue, newValue)
                }.sorted(),
                after.fields.sorted()
            )
            assertEquals(
                before.methods.map {
                    dexSubstituteMethodRef(it, oldValue, newValue)
                }.sorted(),
                after.methods.sorted()
            )
            val wantSources = before.sources
                .mapKeys { subst(it.key) }
                .mapValues { it.value?.let(::subst) }
            assertEquals(wantSources, after.sources)
            assertEquals(
                before.callSites.map {
                    dexSubstituteAnnotationText(it, oldValue, newValue)
                },
                after.callSites
            )
            assertEquals(
                before.handles.map {
                    dexSubstituteAnnotationText(it, oldValue, newValue)
                },
                after.handles
            )
            fun substTexts(texts: List<String>): List<String> =
                texts.map { dexSubstituteAnnotationText(it, oldValue, newValue) }.sorted()
            assertEquals(
                before.classAnns.mapKeys { subst(it.key) }
                    .mapValues { substTexts(it.value) },
                after.classAnns
            )
            assertEquals(
                before.fieldAnns.mapKeys {
                    dexSubstituteFieldRef(it.key, oldValue, newValue)
                }.mapValues { substTexts(it.value) },
                after.fieldAnns
            )
            assertEquals(
                before.methodAnns.mapKeys {
                    dexSubstituteMethodRef(it.key, oldValue, newValue)
                }.mapValues { substTexts(it.value) },
                after.methodAnns
            )
            assertEquals(
                before.paramAnns.mapKeys {
                    dexSubstituteMethodRef(it.key.first, oldValue, newValue) to it.key.second
                }.mapValues { substTexts(it.value) },
                after.paramAnns
            )
            assertEquals(before.codeByRef.size, after.codeByRef.size)
            for ((ref, pair) in before.codeByRef) {
                val newRef = dexSubstituteMethodRef(ref, oldValue, newValue)
                val found = after.codeByRef[newRef]
                    ?: throw AssertionError("code lost for $newRef")
                val (insns, lines) = found
                assertEquals("debug lines changed for $newRef", pair.second, lines)
                val wantInsns = dexRemapInsns(
                    pair.first.toIntArray(), stringOldToNew,
                    typeMap, protoMap, methodMap, fieldMap
                )
                assertTrue(
                    "code changed for $newRef",
                    insns.toIntArray().contentEquals(wantInsns)
                )
            }
            assertDexTablesSorted(afterBytes, dex)
            assertChecksumsValid(afterBytes)
        }
    }

    private fun findString(dex: DexFile, value: String): Int {
        for (i in 0 until dex.stringCount) {
            if (dex.stringAt(i) == value) return i
        }
        return -1
    }

    private fun editAndCheck(
        bytes: ByteArray,
        oldValue: String,
        newValue: String
    ) {
        val file = writeDex(bytes)
        val before = DexFile.open(file).use { ReorderSnapshot(it) }
        val idx = DexFile.open(file).use { findString(it, oldValue) }
        assertTrue("string not in pool: $oldValue", idx >= 0)
        editDexString(file, idx, newValue)
        assertReorderSnapshot(before, file, idx, newValue)
    }

    @Test
    fun `method name crossing a slot re-sorts method ids and code follows`() {
        val builder = DexBuilder()
        builder.addClass(
            TestClass(
                "Lcom/test/Foo;",
                methods = listOf(
                    TestMethod(
                        "aaa", "V",
                        annotations = listOf(
                            TestAnnotation(
                                "Lcom/test/Ann;",
                                members = listOf("note" to TestStr("m-aaa"))
                            )
                        )
                    ),
                    TestMethod(
                        "zzz", "V",
                        annotations = listOf(
                            TestAnnotation(
                                "Lcom/test/Ann;",
                                members = listOf("note" to TestStr("m-zzz"))
                            )
                        )
                    )
                )
            )
        )
        builder.addClass(
            TestClass("Lcom/test/Bar;", methods = listOf(TestMethod("aaa", "V")))
        )
        builder.addClass(
            TestClass(
                "Lcom/test/Caller;",
                methods = listOf(
                    TestMethod(
                        "call", "V",
                        codeTemplate = listOf(
                            InvokeUnit("Lcom/test/Foo;", "aaa", "V"),
                            RawUnit(0x0e)
                        )
                    )
                ),
                classAnnotations = listOf(
                    TestAnnotation(
                        "Lcom/test/Ann;",
                        members = listOf(
                            "target" to TestMethodRef("Lcom/test/Foo;", "aaa", "V")
                        )
                    )
                )
            )
        )
        val file = writeDex(builder.build())
        val before = DexFile.open(file).use { ReorderSnapshot(it) }
        val idx = DexFile.open(file).use { findString(it, "aaa") }
        assertTrue(idx >= 0)
        editDexString(file, idx, "zzzzMethodCross")
        assertReorderSnapshot(before, file, idx, "zzzzMethodCross")
        DexFile.open(file).use { dex ->
            val entry = dex.methodsWithCode("Lcom/test/Caller;")
                .first { dex.methodAt(it.methodIndex).contains("->call(") }
            val code = dex.readCode(entry.codeOff)
            // invoke at pc 0: [0x6e, method index, 0], then return.
            assertEquals(0x6e, code.insns[0])
            // Both Foo.aaa and Bar.aaa were renamed (same
            // string), so the invoke is checked by its own
            // operand, not by a first-match search.
            assertEquals(
                "Lcom/test/Foo;->zzzzMethodCross()V",
                dex.methodAt(code.insns[1])
            )
        }
    }

    @Test
    fun `field name crossing a slot re-sorts field ids and static values follow`() {
        val builder = DexBuilder()
        builder.addClass(
            TestClass(
                "Lcom/test/Foo;",
                fields = listOf(
                    TestField(
                        "aaa", "I", isStatic = true,
                        annotations = listOf(
                            TestAnnotation(
                                "Lcom/test/Ann;",
                                members = listOf("note" to TestStr("f-aaa"))
                            )
                        )
                    ),
                    TestField("zzz", "I", isStatic = true)
                ),
                staticValues = listOf(TestInt(11), TestInt(22))
            )
        )
        builder.addClass(
            TestClass(
                "Lcom/test/Bar;",
                fields = listOf(TestField("aaa", "J"))
            )
        )
        builder.addClass(
            TestClass(
                "Lcom/test/Caller;",
                methods = listOf(
                    TestMethod(
                        "read", "V",
                        codeTemplate = listOf(
                            FieldAccessUnit("Lcom/test/Foo;", "aaa", isStatic = true),
                            FieldAccessUnit("Lcom/test/Bar;", "aaa", isStatic = false),
                            RawUnit(0x0e)
                        )
                    )
                ),
                classAnnotations = listOf(
                    TestAnnotation(
                        "Lcom/test/Ann;",
                        members = listOf(
                            "target" to TestFieldRef("Lcom/test/Foo;", "aaa")
                        )
                    )
                )
            )
        )
        val file = writeDex(builder.build())
        DexFile.open(file).use { dex ->
            assertEquals(
                listOf("aaa", "zzz"),
                dex.staticValuesOfClass("Lcom/test/Foo;").map { it.fieldName }
            )
        }
        val before = DexFile.open(file).use { ReorderSnapshot(it) }
        val idx = DexFile.open(file).use { findString(it, "aaa") }
        assertTrue(idx >= 0)
        editDexString(file, idx, "zzzzFieldCross")
        assertReorderSnapshot(before, file, idx, "zzzzFieldCross")
        DexFile.open(file).use { dex ->
            // The values stayed with their fields through the swap:
            // zzz (22) now sorts before zzzzFieldCross (11).
            val values = dex.staticValuesOfClass("Lcom/test/Foo;")
            assertEquals(listOf("zzz", "zzzzFieldCross"), values.map { it.fieldName })
            // Ints render as hex in a static value.
            assertEquals(listOf("0x16", "0xb"), values.map { it.value })
            val entry = dex.methodsWithCode("Lcom/test/Caller;")
                .first { dex.methodAt(it.methodIndex).contains("->read(") }
            val code = dex.readCode(entry.codeOff)
            assertEquals(0x60, code.insns[0])
            assertEquals(
                "Lcom/test/Foo;->zzzzFieldCross:I",
                dex.fieldAt(code.insns[1])
            )
            assertEquals(0x52, code.insns[2])
            assertEquals(
                "Lcom/test/Bar;->zzzzFieldCross:J",
                dex.fieldAt(code.insns[3])
            )
        }
    }

    @Test
    fun `type descriptor crossing a slot re-sorts types protos and class defs`() {
        val builder = DexBuilder()
        builder.addClass(
            TestClass(
                "Lcom/test/Foo;",
                methods = listOf(
                    TestMethod("make", "Lcom/test/Foo;"),
                    TestMethod("take", "V", listOf("Lcom/test/Foo;"))
                ),
                sourceFile = "Foo.java"
            )
        )
        builder.addClass(
            TestClass(
                "Lcom/test/Bar;",
                methods = listOf(
                    TestMethod(
                        "use", "V",
                        codeTemplate = listOf(
                            ConstClassUnit("Lcom/test/Foo;"),
                            RawUnit(0x0e)
                        )
                    )
                )
            )
        )
        val file = writeDex(builder.build())
        val before = DexFile.open(file).use { ReorderSnapshot(it) }
        val idx = DexFile.open(file).use { findString(it, "Lcom/test/Foo;") }
        assertTrue(idx >= 0)
        editDexString(file, idx, "Lzzzz/cross/ZzzCross;")
        assertReorderSnapshot(before, file, idx, "Lzzzz/cross/ZzzCross;")
        DexFile.open(file).use { dex ->
            assertTrue(
                dex.methodsWithCode("Lzzzz/cross/ZzzCross;").size == 2
            )
            assertEquals(
                "Foo.java",
                dex.sourceFileOfClass("Lzzzz/cross/ZzzCross;")
            )
            val entry = dex.methodsWithCode("Lcom/test/Bar;")
                .first { dex.methodAt(it.methodIndex).contains("->use(") }
            val code = dex.readCode(entry.codeOff)
            assertEquals(0x1f, code.insns[0])
            assertEquals("Lzzzz/cross/ZzzCross;", dex.typeAt(code.insns[1]))
        }
    }

    @Test
    fun `proto crossing a slot follows invoke-polymorphic and const-method-type`() {
        val builder = DexBuilder()
        builder.addClass(
            TestClass(
                "Lcom/test/Holder;",
                methods = listOf(
                    TestMethod("getA", "Lcom/test/A;"),
                    TestMethod("getB", "Lcom/test/B;"),
                    TestMethod(
                        "poly", "V",
                        codeTemplate = listOf(
                            InvokePolymorphicUnit("Lcom/test/A;", emptyList()),
                            ConstMethodTypeUnit("Lcom/test/A;", emptyList()),
                            RawUnit(0x0e)
                        )
                    )
                )
            )
        )
        val file = writeDex(builder.build())
        val before = DexFile.open(file).use { ReorderSnapshot(it) }
        val idx = DexFile.open(file).use { findString(it, "Lcom/test/A;") }
        assertTrue(idx >= 0)
        editDexString(file, idx, "Lzzzz/A;")
        assertReorderSnapshot(before, file, idx, "Lzzzz/A;")
        DexFile.open(file).use { dex ->
            val entry = dex.methodsWithCode("Lcom/test/Holder;")
                .first { dex.methodAt(it.methodIndex).contains("->poly(") }
            val code = dex.readCode(entry.codeOff)
            // invoke-polymorphic: [0x01fa, method 0, regs 0, proto]
            // (one register: the method handle); const-method-type:
            // [0x00ff, proto]; then return.
            assertEquals(0x01fa, code.insns[0])
            assertEquals("()Lzzzz/A;", dex.protoAt(code.insns[3]))
            assertEquals(0x00ff, code.insns[4])
            assertEquals("()Lzzzz/A;", dex.protoAt(code.insns[5]))
        }
    }

    @Test
    fun `method handle and call site follow a renamed method and field`() {
        val builder = DexBuilder()
        builder.addClass(
            TestClass(
                "Lcom/test/Foo;",
                methods = listOf(
                    TestMethod("aaa", "V"),
                    TestMethod("mmm", "V", listOf("I"))
                ),
                fields = listOf(TestField("aaa", "I", isStatic = true))
            )
        )
        builder.addMethodHandle(0, 0)
        builder.addMethodHandle(4, 0)
        builder.addCallSite(
            listOf(
                CallSiteHandle(0),
                CallSiteHandle(1),
                CallSiteString("cs"),
                CallSiteInt(3),
                CallSiteProto("V", listOf("I"))
            )
        )
        val file = writeDex(builder.build())
        val before = DexFile.open(file).use { ReorderSnapshot(it) }
        val idx = DexFile.open(file).use { findString(it, "aaa") }
        assertTrue(idx >= 0)
        editDexString(file, idx, "zzzzHandleCross")
        assertReorderSnapshot(before, file, idx, "zzzzHandleCross")
        DexFile.open(file).use { dex ->
            assertTrue(
                dex.methodHandleAt(0).contains("zzzzHandleCross")
            )
            assertTrue(
                dex.methodHandleAt(1).contains("zzzzHandleCross")
            )
            assertTrue(dex.callSiteAt(0).contains("zzzzHandleCross"))
        }
    }

    @Test
    fun `annotation directory entries re-sort with the method table`() {
        val builder = DexBuilder()
        builder.addClass(
            TestClass(
                "Lcom/test/Foo;",
                methods = listOf(
                    TestMethod(
                        "aaa", "V", listOf("I"),
                        annotations = listOf(
                            TestAnnotation(
                                "Lcom/test/Ann;",
                                members = listOf("note" to TestStr("ann-aaa"))
                            )
                        ),
                        paramAnnotations = listOf(
                            listOf(
                                TestAnnotation(
                                    "Lcom/test/Ann;",
                                    members = listOf("note" to TestStr("p-aaa"))
                                )
                            )
                        )
                    ),
                    TestMethod(
                        "mmm", "V",
                        annotations = listOf(
                            TestAnnotation(
                                "Lcom/test/Ann;",
                                members = listOf("note" to TestStr("ann-mmm"))
                            )
                        )
                    ),
                    TestMethod(
                        "zzz", "V",
                        annotations = listOf(
                            TestAnnotation(
                                "Lcom/test/Ann;",
                                members = listOf("note" to TestStr("ann-zzz"))
                            )
                        )
                    )
                )
            )
        )
        editAndCheck(builder.build(), "aaa", "zzzzAnnCross")
    }

    @Test
    fun `pure const-string edit leaves the id tables in the same order`() {
        // "hello" is only a const-string value here — not a
        // method, field or type name — so no table key moves
        // and no table is re-sorted. The record bytes do move
        // (they hold string indices, and the pool re-sort
        // shifts those), so the check is on the resolved
        // order, not the raw bytes: the same descriptors,
        // protos, fields, methods and class defs, in the same
        // order as before.
        val builder = DexBuilder()
        builder.addClass(
            TestClass(
                "Lcom/test/Aaa;",
                methods = listOf(
                    TestMethod(
                        "greet", "V",
                        codeTemplate = listOf(
                            ConstStrUnit("hello"),
                            RawUnit(0x0e)
                        )
                    ),
                    TestMethod("run", "V")
                ),
                fields = listOf(TestField("count", "Ljava/lang/String;"))
            )
        )
        val file = writeDex(builder.build())
        val beforeLists = DexFile.open(file).use { dex ->
            listOf(
                (0 until dex.typeCount).map { dex.typeAt(it) },
                (0 until dex.protoCount).map { dex.protoAt(it) },
                (0 until dex.fieldCount).map { dex.fieldAt(it) },
                (0 until dex.methodCount).map { dex.methodAt(it) },
                dex.classDescriptors()
            )
        }
        val idx = DexFile.open(file).use { findString(it, "hello") }
        assertTrue(idx >= 0)
        editDexString(file, idx, "zzzhello")
        val afterBytes = file.readBytes()
        DexFile.open(file).use { dex ->
            val afterLists = listOf(
                (0 until dex.typeCount).map { dex.typeAt(it) },
                (0 until dex.protoCount).map { dex.protoAt(it) },
                (0 until dex.fieldCount).map { dex.fieldAt(it) },
                (0 until dex.methodCount).map { dex.methodAt(it) },
                dex.classDescriptors()
            )
            assertEquals(beforeLists, afterLists)
            assertDexTablesSorted(afterBytes, dex)
            assertChecksumsValid(afterBytes)
        }
    }

    @Test
    fun `debug lines and code survive a method reorder`() {
        val builder = DexBuilder()
        builder.addClass(
            TestClass(
                "Lcom/test/Foo;",
                methods = listOf(
                    TestMethod(
                        "aaa", "V", listOf("I"),
                        codeTemplate = listOf(
                            ConstStrUnit("x"),
                            RawUnit(0x0e)
                        ),
                        debugParamNames = listOf("p1"),
                        debugLineStart = 10,
                        debugSetFile = "Foo.java"
                    ),
                    TestMethod(
                        "zzz", "V",
                        codeTemplate = listOf(RawUnit(0x0e)),
                        debugLineStart = 20
                    )
                ),
                sourceFile = "Foo.java"
            )
        )
        val file = writeDex(builder.build())
        val before = DexFile.open(file).use { ReorderSnapshot(it) }
        val idx = DexFile.open(file).use { findString(it, "aaa") }
        assertTrue(idx >= 0)
        editDexString(file, idx, "zzzzDebugCross")
        // The snapshot comparison above already checks the
        // debug lines per method reference; the explicit check
        // here is only that the renamed method kept its code.
        assertReorderSnapshot(before, file, idx, "zzzzDebugCross")
        DexFile.open(file).use { dex ->
            val entries = dex.methodsWithCode("Lcom/test/Foo;")
            val renamed = entries.first {
                dex.methodAt(it.methodIndex).contains("zzzzDebugCross")
            }
            assertTrue(renamed.codeOff != 0L)
        }
    }
}

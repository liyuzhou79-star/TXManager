package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Assume.assumeTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.ByteArrayOutputStream
import java.io.File
import java.util.zip.ZipFile

private data class TestField(
    val name: String,
    val type: String,
    val accessFlags: Int = 1, // public
    val isStatic: Boolean = false,
    val annotations: List<TestAnnotation> = emptyList()
)

private data class TestMethod(
    val name: String,
    val returnType: String,
    val params: List<String> = emptyList(),
    val codeInsns: IntArray? = null,
    val debugInfo: ByteArray? = null,
    val registers: Int = 1,
    val annotations: List<TestAnnotation> = emptyList(),
    /** One list per parameter (index = parameter number); an empty
     *  inner list means that parameter has no annotations. */
    val paramAnnotations: List<List<TestAnnotation>> = emptyList()
)

private data class TestClass(
    val descriptor: String,
    val methods: List<TestMethod> = emptyList(),
    val fields: List<TestField> = emptyList(),
    val superDescriptor: String = "Ljava/lang/Object;",
    val classAnnotations: List<TestAnnotation> = emptyList()
)

/** One annotation on a test class, field or method. */
private data class TestAnnotation(
    val type: String,
    val visibility: Int = 1, // runtime
    val members: List<Pair<String, TestEncodedValue>> = emptyList()
)

/** Values inside a synthetic encoded annotation. */
private sealed interface TestEncodedValue
private data class TestStr(val value: String) : TestEncodedValue
private data class TestInt(val value: Int) : TestEncodedValue
private data class TestBool(val value: Boolean) : TestEncodedValue
private data class TestType(val desc: String) : TestEncodedValue
private object TestNull : TestEncodedValue
private data class TestArray(val items: List<TestEncodedValue>) : TestEncodedValue
private data class TestNested(val annotation: TestAnnotation) : TestEncodedValue
private data class TestEnumField(val fieldIndex: Int) : TestEncodedValue

/** Values inside a synthetic call_site encoded array. */
private sealed interface CallSiteValue
private data class CallSiteHandle(val index: Int) : CallSiteValue
private data class CallSiteString(val value: String) : CallSiteValue
private data class CallSiteProto(val returnType: String, val params: List<String>) : CallSiteValue
private data class CallSiteInt(val value: Int) : CallSiteValue

private sealed interface ResolvedCallSiteValue
private data class ResolvedHandle(val index: Int) : ResolvedCallSiteValue
private data class ResolvedString(val index: Int) : ResolvedCallSiteValue
private data class ResolvedProto(val index: Int) : ResolvedCallSiteValue
private data class ResolvedInt(val value: Int) : ResolvedCallSiteValue

/** An annotation with its strings/types already resolved to table indices. */
private data class ResolvedAnnotation(
    val typeIdx: Int,
    val visibility: Int,
    val members: List<Pair<Int, ResolvedValue>>
)

private sealed interface ResolvedValue
private data class ResolvedStr(val index: Int) : ResolvedValue
private data class ResolvedIntVal(val value: Int) : ResolvedValue
private data class ResolvedBool(val value: Boolean) : ResolvedValue
private data class ResolvedType(val index: Int) : ResolvedValue
private object ResolvedNull : ResolvedValue
private data class ResolvedArray(val items: List<ResolvedValue>) : ResolvedValue
private data class ResolvedNested(val annotation: ResolvedAnnotation) : ResolvedValue
private data class ResolvedEnum(val fieldIndex: Int) : ResolvedValue

/** Little-endian writer for building a synthetic dex file. */
private class LEWriter {
    private val out = ByteArrayOutputStream()
    fun u8(v: Int) {
        out.write(v)
    }
    fun u16(v: Int) {
        out.write(v and 0xFF)
        out.write((v ushr 8) and 0xFF)
    }
    fun u32(v: Int) {
        out.write(v and 0xFF)
        out.write((v ushr 8) and 0xFF)
        out.write((v ushr 16) and 0xFF)
        out.write((v ushr 24) and 0xFF)
    }
    fun bytes(b: ByteArray) {
        out.write(b)
    }
    fun uleb128(v: Int) {
        var x = v
        do {
            var b = x and 0x7F
            x = x ushr 7
            if (x != 0) b = b or 0x80
            out.write(b)
        } while (x != 0)
    }
    fun size(): Int = out.size()
    fun toByteArray(): ByteArray = out.toByteArray()
    fun padTo4() {
        while (size() % 4 != 0) out.write(0)
    }
}

private data class ProtoKey(val returnType: String, val params: List<String>)
private data class MethodKey(val classTypeIdx: Int, val protoIdx: Int, val nameStrIdx: Int)
private data class FieldKey(
    val classTypeIdx: Int,
    val typeIdx: Int,
    val nameStrIdx: Int,
    val accessFlags: Int
)
private data class TestCode(
    val registers: Int,
    val insns: IntArray,
    val debugInfo: ByteArray?
)
private data class ClassDefData(
    val classTypeIdx: Int,
    val superTypeIdx: Int,
    val methodIndices: List<Int>,
    val staticFieldIndices: List<Int>,
    val instanceFieldIndices: List<Int>
)

private fun shortyChar(desc: String): Char = when (desc) {
    "V" -> 'V'
    "Z" -> 'Z'
    "B" -> 'B'
    "S" -> 'S'
    "C" -> 'C'
    "I" -> 'I'
    "J" -> 'J'
    "F" -> 'F'
    "D" -> 'D'
    else -> 'L'
}

private fun shortyOf(returnType: String, params: List<String>): String =
    shortyChar(returnType).toString() +
        params.joinToString("") { shortyChar(it).toString() }

/** Builds a minimal but structurally valid dex file from test classes. */
private class DexBuilder {
    private val strings = ArrayList<String>()
    private val stringIndex = HashMap<String, Int>()
    private val types = ArrayList<String>()
    private val typeIndex = HashMap<String, Int>()
    private val protos = ArrayList<ProtoKey>()
    private val protoIndex = HashMap<ProtoKey, Int>()
    private val methods = ArrayList<MethodKey>()
    private val methodCode = ArrayList<TestCode?>()
    private val fields = ArrayList<FieldKey>()
    private val classDefs = ArrayList<ClassDefData>()
    private val callSites = ArrayList<List<ResolvedCallSiteValue>>()
    private val methodHandles = ArrayList<Pair<Int, Int>>() // (kind, field_or_method_idx)
    private val classAnnotations = ArrayList<List<ResolvedAnnotation>>() // per class def
    private val fieldAnnotations = HashMap<Int, List<ResolvedAnnotation>>() // by global field idx
    private val methodAnnotations = HashMap<Int, List<ResolvedAnnotation>>() // by global method idx
    /** Per-parameter annotations, by global method idx: one list per
     *  parameter (index = parameter number). */
    private val paramAnnotations =
        HashMap<Int, List<List<ResolvedAnnotation>>>()
    /** When set, the first class def's annotations_off is garbage, to test the fallback. */
    var corruptFirstAnnotationsOff = false

    private fun resolveAnnotation(ann: TestAnnotation): ResolvedAnnotation {
        val typeIdx = type(ann.type)
        val members = ann.members.map { (name, value) ->
            Pair(str(name), resolveValue(value))
        }
        return ResolvedAnnotation(typeIdx, ann.visibility, members)
    }

    private fun resolveValue(v: TestEncodedValue): ResolvedValue = when (v) {
        is TestStr -> ResolvedStr(str(v.value))
        is TestInt -> ResolvedIntVal(v.value)
        is TestBool -> ResolvedBool(v.value)
        is TestType -> ResolvedType(type(v.desc))
        TestNull -> ResolvedNull
        is TestArray -> ResolvedArray(v.items.map { resolveValue(it) })
        is TestNested -> ResolvedNested(resolveAnnotation(v.annotation))
        is TestEnumField -> ResolvedEnum(v.fieldIndex)
    }

    /** An encoded-value reference index: fixed-width little-endian,
     *  value_arg = bytes-1 (NOT uleb128 — the real dex format). */
    private fun writeRefIndex(data: LEWriter, type: Int, index: Int) {
        val n = when {
            index < 256 -> 1
            index < 65536 -> 2
            index < 16777216 -> 3
            else -> 4
        }
        data.u8(((n - 1) shl 5) or type)
        for (b in 0 until n) data.u8((index ushr (b * 8)) and 0xFF)
    }

    private fun writeEncodedAnnotation(data: LEWriter, ann: ResolvedAnnotation) {
        data.uleb128(ann.typeIdx)
        data.uleb128(ann.members.size)
        for ((nameIdx, value) in ann.members) {
            data.uleb128(nameIdx)
            writeEncodedValue(data, value)
        }
    }

    private fun writeEncodedValue(data: LEWriter, v: ResolvedValue) {
        when (v) {
            is ResolvedStr -> writeRefIndex(data, 0x17, v.index)
            is ResolvedIntVal -> {
                val n = when {
                    v.value in -128..127 -> 1
                    v.value in -32768..32767 -> 2
                    v.value in -8388608..8388607 -> 3
                    else -> 4
                }
                data.u8(((n - 1) shl 5) or 0x04)
                for (b in 0 until n) data.u8((v.value ushr (b * 8)) and 0xFF)
            }
            is ResolvedBool -> data.u8((if (v.value) 1 else 0) shl 5 or 0x1f)
            is ResolvedType -> writeRefIndex(data, 0x18, v.index)
            ResolvedNull -> data.u8(0x1e)
            is ResolvedArray -> {
                data.u8(0x1c)
                data.uleb128(v.items.size)
                for (item in v.items) writeEncodedValue(data, item)
            }
            is ResolvedNested -> {
                data.u8(0x1d)
                writeEncodedAnnotation(data, v.annotation)
            }
            is ResolvedEnum -> writeRefIndex(data, 0x1b, v.fieldIndex)
        }
    }

    /** Writes one annotation_set_item; returns its relative offset in the data section. */
    private fun writeAnnotationSet(
        data: LEWriter,
        dataOff: Int,
        anns: List<ResolvedAnnotation>
    ): Int {
        val itemRels = anns.map { ann ->
            val rel = data.size()
            data.u8(ann.visibility)
            writeEncodedAnnotation(data, ann)
            rel
        }
        val setRel = data.size()
        data.u32(anns.size)
        for (rel in itemRels) data.u32(dataOff + rel)
        return setRel
    }

    private fun str(s: String): Int =
        stringIndex.getOrPut(s) { strings.add(s); strings.size - 1 }

    private fun type(desc: String): Int =
        typeIndex.getOrPut(desc) { str(desc); types.add(desc); types.size - 1 }

    private fun proto(returnType: String, params: List<String>): Int {
        val key = ProtoKey(returnType, params)
        return protoIndex.getOrPut(key) {
            str(shortyOf(returnType, params))
            type(returnType)
            params.forEach { type(it) }
            protos.add(key)
            protos.size - 1
        }
    }

    fun addClass(cls: TestClass) {
        val classTypeIdx = type(cls.descriptor)
        val superTypeIdx = type(cls.superDescriptor)
        val staticFieldIndices = ArrayList<Int>()
        val instanceFieldIndices = ArrayList<Int>()
        for (f in cls.fields) {
            val typeIdx = type(f.type)
            val nameIdx = str(f.name)
            fields.add(FieldKey(classTypeIdx, typeIdx, nameIdx, f.accessFlags))
            if (f.annotations.isNotEmpty()) {
                fieldAnnotations[fields.size - 1] =
                    f.annotations.map { resolveAnnotation(it) }
            }
            if (f.isStatic) staticFieldIndices.add(fields.size - 1)
            else instanceFieldIndices.add(fields.size - 1)
        }
        val methodIndices = ArrayList<Int>()
        for (m in cls.methods) {
            val protoIdx = proto(m.returnType, m.params)
            val nameIdx = str(m.name)
            methods.add(MethodKey(classTypeIdx, protoIdx, nameIdx))
            methodIndices.add(methods.size - 1)
            if (m.annotations.isNotEmpty()) {
                methodAnnotations[methods.size - 1] =
                    m.annotations.map { resolveAnnotation(it) }
            }
            if (m.paramAnnotations.any { it.isNotEmpty() }) {
                paramAnnotations[methods.size - 1] =
                    m.paramAnnotations.map { list ->
                        list.map { resolveAnnotation(it) }
                    }
            }
            methodCode.add(
                if (m.codeInsns != null) TestCode(m.registers, m.codeInsns, m.debugInfo)
                else null
            )
        }
        classAnnotations.add(cls.classAnnotations.map { resolveAnnotation(it) })
        classDefs.add(
            ClassDefData(
                classTypeIdx, superTypeIdx, methodIndices,
                staticFieldIndices, instanceFieldIndices
            )
        )
    }

    /** (kind, field_or_method_idx): kind 0-3 takes a field index, 4-8 a method index. */
    fun addMethodHandle(kind: Int, targetIndex: Int) {
        methodHandles.add(Pair(kind, targetIndex))
    }

    fun addCallSite(values: List<CallSiteValue>) {
        // Resolve strings/protos now: build() computes table offsets
        // from the counts, so no new table entries may appear later.
        val resolved = values.map { v ->
            when (v) {
                is CallSiteHandle -> ResolvedHandle(v.index)
                is CallSiteString -> ResolvedString(str(v.value))
                is CallSiteProto -> ResolvedProto(proto(v.returnType, v.params))
                is CallSiteInt -> ResolvedInt(v.value)
            }
        }
        callSites.add(resolved)
    }

    fun build(): ByteArray {
        // All table sizes are known from the counts, so absolute
        // offsets can be fixed before the data section is written
        // (code items and the map list need dataOff inside).
        val headerSize = 112
        val stringIdsOff = headerSize
        val typeIdsOff = stringIdsOff + strings.size * 4
        val protoIdsOff = typeIdsOff + types.size * 4
        val fieldIdsOff = protoIdsOff + protos.size * 12
        val methodIdsOff = fieldIdsOff + fields.size * 8
        val classDefsOff = methodIdsOff + methods.size * 8
        val dataOff = classDefsOff + classDefs.size * 32

        // Data section first: string data, type lists, code items,
        // debug info, call-site arrays, class data, id tables, map.
        val data = LEWriter()
        val stringDataRel = IntArray(strings.size)
        for (i in strings.indices) {
            data.padTo4()
            stringDataRel[i] = data.size()
            val s = strings[i]
            data.uleb128(s.length)
            data.bytes(s.toByteArray(Charsets.UTF_8))
            data.u8(0)
        }
        val protoParamsRel = IntArray(protos.size) { -1 }
        for (i in protos.indices) {
            val params = protos[i].params
            if (params.isEmpty()) continue
            data.padTo4()
            protoParamsRel[i] = data.size()
            data.u32(params.size)
            for (p in params) data.u16(typeIndex[p]!!)
        }
        val codeRel = IntArray(methods.size) { -1 }
        val debugRel = IntArray(methods.size) { -1 }
        for (mi in methods.indices) {
            val code = methodCode[mi] ?: continue
            if (code.debugInfo != null) {
                debugRel[mi] = data.size()
                data.bytes(code.debugInfo)
            }
            data.padTo4()
            codeRel[mi] = data.size()
            data.u16(code.registers)
            data.u16(0) // ins_size
            data.u16(0) // outs_size
            data.u16(0) // tries_size
            data.u32(if (debugRel[mi] < 0) 0 else dataOff + debugRel[mi])
            data.u32(code.insns.size)
            for (u in code.insns) data.u16(u)
        }
        val callSiteArrayRel = IntArray(callSites.size) { -1 }
        for (i in callSites.indices) {
            val values = callSites[i]
            data.padTo4()
            callSiteArrayRel[i] = data.size()
            data.uleb128(values.size)
            for (v in values) {
                when (v) {
                    is ResolvedHandle -> writeRefIndex(data, 0x16, v.index)
                    is ResolvedString -> writeRefIndex(data, 0x17, v.index)
                    is ResolvedProto -> writeRefIndex(data, 0x15, v.index)
                    is ResolvedInt -> {
                        // Minimal signed width, 1-4 bytes.
                        val n = when {
                            v.value in -128..127 -> 1
                            v.value in -32768..32767 -> 2
                            v.value in -8388608..8388607 -> 3
                            else -> 4
                        }
                        data.u8(((n - 1) shl 5) or 0x04)
                        for (b in 0 until n) data.u8((v.value ushr (b * 8)) and 0xFF)
                    }
                }
            }
        }
        val classDataRel = IntArray(classDefs.size) { -1 }
        for (i in classDefs.indices) {
            val def = classDefs[i]
            if (def.methodIndices.isEmpty() &&
                def.staticFieldIndices.isEmpty() &&
                def.instanceFieldIndices.isEmpty()
            ) continue
            data.padTo4()
            classDataRel[i] = data.size()
            data.uleb128(def.staticFieldIndices.size)
            data.uleb128(def.instanceFieldIndices.size)
            data.uleb128(def.methodIndices.size) // direct methods
            data.uleb128(0) // virtual methods
            var prev = 0
            for (fieldIdx in def.staticFieldIndices) {
                data.uleb128(fieldIdx - prev)
                prev = fieldIdx
                data.uleb128(fields[fieldIdx].accessFlags)
            }
            prev = 0
            for (fieldIdx in def.instanceFieldIndices) {
                data.uleb128(fieldIdx - prev)
                prev = fieldIdx
                data.uleb128(fields[fieldIdx].accessFlags)
            }
            prev = 0
            for (methodIdx in def.methodIndices) {
                data.uleb128(methodIdx - prev)
                prev = methodIdx
                data.uleb128(1) // public
                val rel = codeRel[methodIdx]
                data.uleb128(if (rel < 0) 0 else dataOff + rel)
            }
        }
        // Annotations: one annotations_directory_item per class that
        // has any, with its annotation sets written just before it.
        // Field/method entries must be in ascending index order
        // (the spec requires the lists sorted by field_idx /
        // method_idx).
        val annotationsDirRel = IntArray(classDefs.size) { -1 }
        if (classAnnotations.any { it.isNotEmpty() } ||
            fieldAnnotations.isNotEmpty() || methodAnnotations.isNotEmpty() ||
            paramAnnotations.isNotEmpty()
        ) {
            for (i in classDefs.indices) {
                val def = classDefs[i]
                val classAnns = classAnnotations[i]
                val fieldAnns = (def.staticFieldIndices + def.instanceFieldIndices)
                    .mapNotNull { idx ->
                        fieldAnnotations[idx]?.let { anns -> Pair(idx, anns) }
                    }
                    .sortedBy { it.first }
                val methodAnns = def.methodIndices
                    .mapNotNull { idx ->
                        methodAnnotations[idx]?.let { anns -> Pair(idx, anns) }
                    }
                    .sortedBy { it.first }
                val paramAnns = def.methodIndices
                    .mapNotNull { idx ->
                        paramAnnotations[idx]?.let { perParam -> Pair(idx, perParam) }
                    }
                    .sortedBy { it.first }
                if (classAnns.isEmpty() && fieldAnns.isEmpty() &&
                    methodAnns.isEmpty() && paramAnns.isEmpty()
                ) {
                    continue
                }
                val classSetRel = if (classAnns.isEmpty()) {
                    -1
                } else {
                    writeAnnotationSet(data, dataOff, classAnns)
                }
                val fieldSets = fieldAnns.map { (idx, anns) ->
                    Pair(idx, writeAnnotationSet(data, dataOff, anns))
                }
                val methodSets = methodAnns.map { (idx, anns) ->
                    Pair(idx, writeAnnotationSet(data, dataOff, anns))
                }
                // One annotation_set_ref_list per method: the sets
                // first, then the list (u32 param count, then one
                // u32 set offset per parameter, 0 = none).
                val paramRefLists = paramAnns.map { (idx, perParam) ->
                    val paramCount = protos[methods[idx].protoIdx].params.size
                    val padded = perParam + List(
                        (paramCount - perParam.size).coerceAtLeast(0)
                    ) { emptyList<ResolvedAnnotation>() }
                    val setRels = padded.map { anns ->
                        if (anns.isEmpty()) -1
                        else writeAnnotationSet(data, dataOff, anns)
                    }
                    val refRel = data.size()
                    data.u32(padded.size)
                    for (rel in setRels) {
                        data.u32(if (rel < 0) 0 else dataOff + rel)
                    }
                    Pair(idx, refRel)
                }
                annotationsDirRel[i] = data.size()
                data.u32(if (classSetRel < 0) 0 else dataOff + classSetRel)
                data.u32(fieldSets.size)
                data.u32(methodSets.size)
                data.u32(paramRefLists.size)
                for ((idx, setRel) in fieldSets) {
                    // NOTE: the index here is a fixed 4-byte uint
                    // ABSOLUTE index, not a delta and not uleb128
                    // (class_data uses uleb128 deltas; this table
                    // does not). The official dex spec names it
                    // field_idx / method_idx, a plain uint.
                    data.u32(idx)
                    data.u32(dataOff + setRel)
                }
                for ((idx, setRel) in methodSets) {
                    data.u32(idx)
                    data.u32(dataOff + setRel)
                }
                for ((idx, refRel) in paramRefLists) {
                    // Same fixed 4-byte uint absolute method index
                    // as the field and method tables.
                    data.u32(idx)
                    data.u32(dataOff + refRel)
                }
            }
        }
        var callSiteIdsRel = -1
        var methodHandleIdsRel = -1
        var mapRel = -1
        if (callSites.isNotEmpty() || methodHandles.isNotEmpty()) {
            if (callSites.isNotEmpty()) {
                data.padTo4()
                callSiteIdsRel = data.size()
                for (i in callSites.indices) data.u32(dataOff + callSiteArrayRel[i])
            }
            if (methodHandles.isNotEmpty()) {
                data.padTo4()
                methodHandleIdsRel = data.size()
                for ((kind, target) in methodHandles) {
                    data.u16(kind)
                    data.u16(0)
                    data.u16(target)
                    data.u16(0)
                }
            }
            data.padTo4()
            mapRel = data.size()
            var mapSize = 0
            if (callSites.isNotEmpty()) mapSize++
            if (methodHandles.isNotEmpty()) mapSize++
            data.u32(mapSize)
            if (callSites.isNotEmpty()) {
                data.u16(0x0007)
                data.u16(0)
                data.u32(callSites.size)
                data.u32(dataOff + callSiteIdsRel)
            }
            if (methodHandles.isNotEmpty()) {
                data.u16(0x0008)
                data.u16(0)
                data.u32(methodHandles.size)
                data.u32(dataOff + methodHandleIdsRel)
            }
        }
        val dataBytes = data.toByteArray()
        val fileSize = dataOff + dataBytes.size

        val out = LEWriter()
        out.bytes("dex\n035\u0000".toByteArray(Charsets.US_ASCII))
        out.u32(0) // checksum (not verified by the parser)
        repeat(20) { out.u8(0) } // signature
        out.u32(fileSize)
        out.u32(112)
        out.u32(0x12345678)
        out.u32(0) // link_size
        out.u32(0) // link_off
        out.u32(if (mapRel < 0) 0 else dataOff + mapRel)
        out.u32(strings.size)
        out.u32(stringIdsOff)
        out.u32(types.size)
        out.u32(typeIdsOff)
        out.u32(protos.size)
        out.u32(protoIdsOff)
        out.u32(fields.size)
        out.u32(fieldIdsOff)
        out.u32(methods.size)
        out.u32(methodIdsOff)
        out.u32(classDefs.size)
        out.u32(classDefsOff)
        out.u32(dataBytes.size)
        out.u32(dataOff)
        for (i in strings.indices) out.u32(dataOff + stringDataRel[i])
        for (t in types) out.u32(stringIndex[t]!!)
        for (i in protos.indices) {
            out.u32(stringIndex[shortyOf(protos[i].returnType, protos[i].params)]!!)
            out.u32(typeIndex[protos[i].returnType]!!)
            val rel = protoParamsRel[i]
            out.u32(if (rel < 0) 0 else dataOff + rel)
        }
        for (f in fields) {
            out.u16(f.classTypeIdx)
            out.u16(f.typeIdx)
            out.u32(f.nameStrIdx)
        }
        for (m in methods) {
            out.u16(m.classTypeIdx)
            out.u16(m.protoIdx)
            out.u32(m.nameStrIdx)
        }
        for (i in classDefs.indices) {
            val def = classDefs[i]
            out.u32(def.classTypeIdx)
            out.u32(1) // access flags: public
            out.u32(def.superTypeIdx)
            out.u32(0) // interfaces_off
            out.u32(0) // source_file_idx
            val annRel = annotationsDirRel[i]
            out.u32(
                if (corruptFirstAnnotationsOff && i == 0) 0x7FFFFFFF
                else if (annRel < 0) 0 else dataOff + annRel
            )
            val rel = classDataRel[i]
            out.u32(if (rel < 0) 0 else dataOff + rel)
            out.u32(0) // static_values_off
        }
        out.bytes(dataBytes)
        return out.toByteArray()
    }
}

private fun buildDex(classes: List<TestClass>): ByteArray {
    val builder = DexBuilder()
    for (cls in classes) builder.addClass(cls)
    return builder.build()
}

class DexParserTest {

    @get:Rule
    val temp = TemporaryFolder()

    private fun writeDex(bytes: ByteArray): File {
        val file = File(temp.root, "test.dex")
        file.writeBytes(bytes)
        return file
    }

    private fun sampleDex(): ByteArray = buildDex(
        listOf(
            TestClass(
                "Lcom/example/Foo;",
                listOf(
                    TestMethod("onCreate", "V", listOf("Landroid/os/Bundle;")),
                    TestMethod("getName", "Ljava/lang/String;")
                )
            ),
            TestClass("Lcom/example/Bar;"),
            TestClass(
                "LOther;",
                listOf(
                    TestMethod("run", "V", listOf("I", "[Ljava/lang/String;"))
                )
            )
        )
    )

    @Test
    fun `parses classes grouped by package`() {
        DexFile.open(writeDex(sampleDex())).use { dex ->
            assertEquals(3, dex.classCount)
            assertEquals(3, dex.methodCount)
            val packages = dex.packages()
            assertEquals(listOf("", "com.example"), packages.map { it.name })
            assertEquals(listOf("LOther;"), packages[0].classes)
            assertEquals(
                listOf("Lcom/example/Bar;", "Lcom/example/Foo;"),
                packages[1].classes
            )
        }
    }

    @Test
    fun `method signatures render in Java style`() {
        DexFile.open(writeDex(sampleDex())).use { dex ->
            val methods = dex.methodsOfClass("Lcom/example/Foo;")
            assertEquals(
                listOf(
                    "void onCreate(android.os.Bundle)",
                    "java.lang.String getName()"
                ),
                methods.map { it.render() }
            )
            val other = dex.methodsOfClass("LOther;")
            assertEquals(
                listOf("void run(int, java.lang.String[])"),
                other.map { it.render() }
            )
        }
    }

    @Test
    fun `class without methods returns an empty list`() {
        DexFile.open(writeDex(sampleDex())).use { dex ->
            assertTrue(dex.methodsOfClass("Lcom/example/Bar;").isEmpty())
            assertTrue(dex.methodsOfClass("Lcom/example/Nope;").isEmpty())
        }
    }

    @Test
    fun `search finds classes by substring case-insensitively`() {
        DexFile.open(writeDex(sampleDex())).use { dex ->
            // Search returns classes in class-def order, not sorted.
            assertEquals(
                listOf("Lcom/example/Foo;", "Lcom/example/Bar;"),
                dex.searchClasses("example", 10)
            )
            assertEquals(
                listOf("Lcom/example/Foo;"),
                dex.searchClasses("FOO", 10)
            )
            assertTrue(dex.searchClasses("zzz", 10).isEmpty())
        }
    }

    @Test
    fun `paging returns slices of a big package`() {
        val many = (0 until 250).map { TestClass("Lcom/many/C$it;") }
        DexFile.open(writeDex(buildDex(many))).use { dex ->
            assertEquals(250, dex.classCount)
            val pkg = dex.packages().single()
            assertEquals("com.many", pkg.name)
            assertEquals(100, dex.classesInPackage(pkg, 0, 100).size)
            assertEquals(100, dex.classesInPackage(pkg, 100, 100).size)
            assertEquals(50, dex.classesInPackage(pkg, 200, 100).size)
            assertTrue(dex.classesInPackage(pkg, 250, 100).isEmpty())
            assertEquals("Lcom/many/C0;", dex.classesInPackage(pkg, 0, 1).single())
        }
    }

    @Test
    fun `bad magic throws DexParseException`() {
        val file = File(temp.root, "bad.dex")
        file.writeBytes("NOPE-NOPE-NOPE".toByteArray(Charsets.US_ASCII))
        assertThrows(DexParseException::class.java) { DexFile.open(file) }
    }

    @Test
    fun `empty dex opens with zero classes`() {
        DexFile.open(writeDex(buildDex(emptyList()))).use { dex ->
            assertEquals(0, dex.classCount)
            assertEquals(0, dex.methodCount)
            assertTrue(dex.packages().isEmpty())
        }
    }

    @Test
    fun `descriptorToJava renders primitives and arrays`() {
        assertEquals("int[]", descriptorToJava("[I"))
        assertEquals("java.lang.String[]", descriptorToJava("[Ljava/lang/String;"))
        assertEquals("void", descriptorToJava("V"))
        assertEquals("boolean", descriptorToJava("Z"))
        assertEquals("java.lang.String", descriptorToJava("Ljava/lang/String;"))
    }

    @Test
    fun `fields list static and instance fields with modifiers`() {
        val dex = buildDex(
            listOf(
                TestClass(
                    "Lcom/example/Foo;",
                    fields = listOf(
                        TestField("MAX", "I", 0x19, true), // public static final
                        TestField("name", "Ljava/lang/String;", 0x02),
                        TestField("count", "J", 0x04)
                    )
                )
            )
        )
        DexFile.open(writeDex(dex)).use { file ->
            val fields = file.fieldsOfClass("Lcom/example/Foo;")
            assertEquals(3, fields.size)
            assertEquals("public static final int MAX", fields[0].render())
            assertEquals("I", fields[0].descriptor)
            assertTrue(fields[0].isStatic)
            assertEquals("private java.lang.String name", fields[1].render())
            assertEquals("Ljava/lang/String;", fields[1].descriptor)
            assertTrue(!fields[1].isStatic)
            assertEquals("protected long count", fields[2].render())
        }
    }

    @Test
    fun `class without fields returns an empty list`() {
        DexFile.open(writeDex(sampleDex())).use { dex ->
            assertTrue(dex.fieldsOfClass("Lcom/example/Bar;").isEmpty())
            assertTrue(dex.fieldsOfClass("Lcom/example/Nope;").isEmpty())
        }
    }

    @Test
    fun `accessFlagsText renders flag words in order`() {
        assertEquals("public static final", accessFlagsText(0x19))
        assertEquals("private volatile", accessFlagsText(0x42))
        assertEquals("public synthetic", accessFlagsText(0x1001))
        assertEquals("", accessFlagsText(0))
    }

    /** debug_info: line_start 10, no params, then two special opcodes. */
    private fun debugBytes(vararg ops: Int): ByteArray {
        val out = ByteArrayOutputStream()
        out.write(10) // line_start
        out.write(0) // parameters_size
        for (op in ops) out.write(op)
        out.write(0) // DBG_END_SEQUENCE
        return out.toByteArray()
    }

    @Test
    fun `debug info maps instructions to source lines`() {
        // 0x0C: addr +0, line +2 -> (0, 12); 0x1C: addr +1, line +3 -> (1, 15).
        val dex = buildDex(
            listOf(
                TestClass(
                    "Lcom/example/Foo;",
                    listOf(
                        TestMethod(
                            "run", "V",
                            codeInsns = intArrayOf(0x000e, 0x000e, 0x000e),
                            debugInfo = debugBytes(0x0C, 0x1C)
                        )
                    )
                )
            )
        )
        DexFile.open(writeDex(dex)).use { file ->
            val entry = file.methodsWithCode("Lcom/example/Foo;").single()
            assertTrue(entry.codeOff != 0L)
            val code = file.readCode(entry.codeOff)
            assertEquals(mapOf(0 to 12, 1 to 15, 2 to 15), code.lineByPc)
        }
    }

    @Test
    fun `debug info advance opcodes move address and line`() {
        // 0x01 0x02: advance pc +2; 0x02 0x03: advance line +3;
        // 0x0A: special +0/+0 -> (2, 13).
        val dex = buildDex(
            listOf(
                TestClass(
                    "Lcom/example/Foo;",
                    listOf(
                        TestMethod(
                            "run", "V",
                            codeInsns = intArrayOf(0x000e, 0x000e, 0x000e, 0x000e),
                            debugInfo = debugBytes(0x01, 0x02, 0x02, 0x03, 0x0A)
                        )
                    )
                )
            )
        )
        DexFile.open(writeDex(dex)).use { file ->
            val entry = file.methodsWithCode("Lcom/example/Foo;").single()
            val code = file.readCode(entry.codeOff)
            assertEquals(mapOf(2 to 13, 3 to 13), code.lineByPc)
        }
    }

    @Test
    fun `method without debug info has an empty line map`() {
        val dex = buildDex(
            listOf(
                TestClass(
                    "Lcom/example/Foo;",
                    listOf(
                        TestMethod("run", "V", codeInsns = intArrayOf(0x000e))
                    )
                )
            )
        )
        DexFile.open(writeDex(dex)).use { file ->
            val entry = file.methodsWithCode("Lcom/example/Foo;").single()
            val code = file.readCode(entry.codeOff)
            assertTrue(code.lineByPc.isEmpty())
        }
    }

    /** One class with a method and a field, plus a handle and a call site for them. */
    private fun callSiteDex(): ByteArray {
        val builder = DexBuilder()
        builder.addClass(
            TestClass(
                "Lcom/example/Foo;",
                methods = listOf(TestMethod("foo", "V")),
                fields = listOf(TestField("MAX", "I", 0x19, true))
            )
        )
        // Handle 0: invoke-static -> method 0 (foo). Handle 1: static-get -> field 0 (MAX).
        builder.addMethodHandle(0x04, 0)
        builder.addMethodHandle(0x01, 0)
        builder.addCallSite(
            listOf(
                CallSiteHandle(0),
                CallSiteString("accept"),
                CallSiteProto("V", listOf("I"))
            )
        )
        return builder.build()
    }

    @Test
    fun `method handle renders kind and reference`() {
        DexFile.open(writeDex(callSiteDex())).use { dex ->
            assertEquals(
                "invoke-static Lcom/example/Foo;->foo()V",
                dex.methodHandleAt(0)
            )
            assertEquals(
                "static-get Lcom/example/Foo;->MAX:I",
                dex.methodHandleAt(1)
            )
        }
    }

    @Test
    fun `call site decodes bootstrap handle name and proto`() {
        DexFile.open(writeDex(callSiteDex())).use { dex ->
            assertEquals(
                "{invoke-static Lcom/example/Foo;->foo()V, \"accept\", (I)V}",
                dex.callSiteAt(0)
            )
        }
    }

    @Test
    fun `call site and method handle indices out of range throw`() {
        DexFile.open(writeDex(sampleDex())).use { dex ->
            assertThrows(DexParseException::class.java) { dex.callSiteAt(0) }
            assertThrows(DexParseException::class.java) { dex.methodHandleAt(0) }
        }
    }

    // ---- annotations ----

    @Test
    fun `class field and method annotations render with visibility and values`() {
        val dex = buildDex(
            listOf(
                TestClass(
                    "Lcom/example/Foo;",
                    methods = listOf(
                        TestMethod(
                            "run", "V",
                            annotations = listOf(
                                TestAnnotation(
                                    "Ljava/lang/Deprecated;", 0,
                                    listOf(
                                        "since" to TestStr("1.0"),
                                        "forRemoval" to TestBool(true)
                                    )
                                )
                            )
                        )
                    ),
                    fields = listOf(
                        TestField(
                            "MAX", "I", 0x19, true,
                            annotations = listOf(
                                TestAnnotation(
                                    "Lcom/example/Tag;", 1,
                                    listOf(
                                        "label" to TestStr("fast"),
                                        "count" to TestInt(3),
                                        "kind" to TestType("Ljava/lang/String;"),
                                        "tags" to TestArray(
                                            listOf(TestInt(1), TestInt(2))
                                        ),
                                        "nested" to TestNested(
                                            TestAnnotation(
                                                "Lcom/example/Inner;", 1,
                                                listOf("x" to TestStr("y"))
                                            )
                                        )
                                    )
                                )
                            )
                        ),
                        TestField("plain", "I", 0x02)
                    ),
                    classAnnotations = listOf(
                        TestAnnotation("Landroid/annotation/Keep;", 1)
                    )
                )
            )
        )
        DexFile.open(writeDex(dex)).use { file ->
            val annotations = file.annotationsOfClass("Lcom/example/Foo;")
            assertEquals(
                listOf("[运行时] @Landroid/annotation/Keep;{}"),
                annotations.classAnnotations.map { it.render() }
            )
            val fields = file.fieldsOfClass("Lcom/example/Foo;")
            assertEquals(
                listOf(
                    "[运行时] @Lcom/example/Tag;{label=\"fast\", count=0x3, " +
                        "kind=Ljava/lang/String;, tags={0x1, 0x2}, " +
                        "nested=@Lcom/example/Inner;{x=\"y\"}}"
                ),
                annotations.fieldAnnotations[fields[0].fieldIndex]
                    ?.map { it.render() }
            )
            assertTrue(
                annotations.fieldAnnotations[fields[1].fieldIndex].isNullOrEmpty()
            )
            val methods = file.methodsWithCode("Lcom/example/Foo;")
            assertEquals(
                listOf(
                    "[构建时] @Ljava/lang/Deprecated;{since=\"1.0\", forRemoval=true}"
                ),
                annotations.methodAnnotations[methods[0].methodIndex]
                    ?.map { it.render() }
            )
        }
    }

    @Test
    fun `parameter annotations group by parameter number`() {
        val dex = buildDex(
            listOf(
                TestClass(
                    "Lcom/example/Foo;",
                    methods = listOf(
                        TestMethod(
                            "run", "V",
                            params = listOf("Ljava/lang/String;", "I", "Z"),
                            paramAnnotations = listOf(
                                listOf(
                                    TestAnnotation(
                                        "Lcom/example/Tag;", 1,
                                        listOf("value" to TestStr("first"))
                                    )
                                ),
                                emptyList(),
                                listOf(
                                    TestAnnotation(
                                        "Lcom/example/Tag;", 1,
                                        listOf("value" to TestStr("third"))
                                    ),
                                    TestAnnotation("Ljava/lang/Deprecated;", 0)
                                )
                            )
                        ),
                        TestMethod("plain", "V", params = listOf("I"))
                    )
                )
            )
        )
        DexFile.open(writeDex(dex)).use { file ->
            val methods = file.methodsWithCode("Lcom/example/Foo;")
            val annotations = file.annotationsOfClass("Lcom/example/Foo;")
            val run = methods.first { it.sig.name == "run" }
            val runParams = annotations.paramAnnotations[run.methodIndex]
            assertEquals(
                listOf("[运行时] @Lcom/example/Tag;{value=\"first\"}"),
                runParams?.get(0)?.map { it.render() }
            )
            // The middle parameter has no annotations: no entry for it.
            assertTrue(runParams?.get(1).isNullOrEmpty())
            assertEquals(
                listOf(
                    "[运行时] @Lcom/example/Tag;{value=\"third\"}",
                    "[构建时] @Ljava/lang/Deprecated;{}"
                ),
                runParams?.get(2)?.map { it.render() }
            )
            val plain = methods.first { it.sig.name == "plain" }
            assertTrue(
                annotations.paramAnnotations[plain.methodIndex].isNullOrEmpty()
            )
        }
    }

    /** The d8 fixture (param-demo.dex, built from real javac output):
     *  greet(@Tag("hello") String, @Tag(value="n", level=2) int, String)
     *  and add(int, @Tag("y") int) — 3 parameter annotations in all.
     *  The CLASS-retention @ClassTag on add's first parameter is
     *  dropped by d8, so it is not here. */
    @Test
    fun `parameter annotations read from a real d8 dex`() {
        val bytes = javaClass.classLoader
            ?.getResourceAsStream("param-demo.dex")?.readBytes()
        assumeTrue("param-demo.dex fixture not present", bytes != null)
        DexFile.open(writeDex(bytes!!)).use { dex ->
            val annotations = dex.annotationsOfClass("Lcom/example/ParamDemo;")
            var total = 0
            for ((_, byParam) in annotations.paramAnnotations) {
                for ((_, anns) in byParam) total += anns.size
            }
            assertEquals(3, total)
            val methods = dex.methodsWithCode("Lcom/example/ParamDemo;")
            val greet = methods.first { it.sig.name == "greet" }
            val greetParams = annotations.paramAnnotations[greet.methodIndex]
            assertEquals(
                listOf("[运行时] @Lcom/example/Tag;{value=\"hello\"}"),
                greetParams?.get(0)?.map { it.render() }
            )
            assertEquals(
                listOf("[运行时] @Lcom/example/Tag;{level=0x2, value=\"n\"}"),
                greetParams?.get(1)?.map { it.render() }
            )
            assertTrue(greetParams?.get(2).isNullOrEmpty())
            val add = methods.first { it.sig.name == "add" }
            val addParams = annotations.paramAnnotations[add.methodIndex]
            assertTrue(addParams?.get(0).isNullOrEmpty())
            assertEquals(
                listOf("[运行时] @Lcom/example/Tag;{value=\"y\"}"),
                addParams?.get(1)?.map { it.render() }
            )
        }
    }

    @Test
    fun `class without annotations returns empty lists`() {
        DexFile.open(writeDex(sampleDex())).use { dex ->
            val annotations = dex.annotationsOfClass("Lcom/example/Foo;")
            assertTrue(annotations.classAnnotations.isEmpty())
            assertTrue(annotations.fieldAnnotations.isEmpty())
            assertTrue(annotations.methodAnnotations.isEmpty())
            assertTrue(annotations.paramAnnotations.isEmpty())
            assertTrue(
                dex.annotationsOfClass("Lcom/example/Nope;").classAnnotations.isEmpty()
            )
        }
    }

    @Test
    fun `broken annotations directory returns empty instead of throwing`() {
        val builder = DexBuilder()
        builder.corruptFirstAnnotationsOff = true
        builder.addClass(
            TestClass(
                "Lcom/example/Foo;",
                classAnnotations = listOf(
                    TestAnnotation("Landroid/annotation/Keep;", 1)
                )
            )
        )
        DexFile.open(writeDex(builder.build())).use { dex ->
            val annotations = dex.annotationsOfClass("Lcom/example/Foo;")
            assertTrue(annotations.classAnnotations.isEmpty())
            assertTrue(annotations.fieldAnnotations.isEmpty())
            assertTrue(annotations.methodAnnotations.isEmpty())
            assertTrue(annotations.paramAnnotations.isEmpty())
        }
    }

    @Test
    fun `long annotation array shows first values and total count`() {
        val dex = buildDex(
            listOf(
                TestClass(
                    "Lcom/example/Foo;",
                    fields = listOf(
                        TestField(
                            "data", "[I", 0x02,
                            annotations = listOf(
                                TestAnnotation(
                                    "Lcom/example/Big;", 1,
                                    listOf(
                                        "values" to TestArray(
                                            (1..10).map { TestInt(it) }
                                        )
                                    )
                                )
                            )
                        )
                    )
                )
            )
        )
        DexFile.open(writeDex(dex)).use { file ->
            val fields = file.fieldsOfClass("Lcom/example/Foo;")
            val rendered = file.annotationsOfClass("Lcom/example/Foo;")
                .fieldAnnotations[fields[0].fieldIndex]!!.single().render()
            assertEquals(
                "[运行时] @Lcom/example/Big;{values={0x1, 0x2, 0x3, 0x4, " +
                    "0x5, 0x6, 0x7, 0x8, …（共 10 个）}}",
                rendered
            )
        }
    }

    @Test
    fun `system visibility and enum member render`() {
        val dex = buildDex(
            listOf(
                TestClass(
                    "Lcom/example/Foo;",
                    methods = listOf(
                        TestMethod(
                            "run", "V",
                            annotations = listOf(
                                TestAnnotation(
                                    "Ldalvik/annotation/TestTarget;", 2,
                                    listOf("value" to TestEnumField(0))
                                )
                            )
                        )
                    ),
                    fields = listOf(TestField("MAX", "I", 0x19, true))
                )
            )
        )
        DexFile.open(writeDex(dex)).use { file ->
            val methods = file.methodsWithCode("Lcom/example/Foo;")
            assertEquals(
                listOf(
                    "[系统] @Ldalvik/annotation/TestTarget;" +
                        "{value=Lcom/example/Foo;->MAX:I}"
                ),
                file.annotationsOfClass("Lcom/example/Foo;")
                    .methodAnnotations[methods[0].methodIndex]?.map { it.render() }
            )
        }
    }

    // ---- real dex regression (local only, skipped in CI) ----

    /** Same self-APK lookup as the other real-table regression tests. */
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

    @Test
    fun `whole self dex annotations read without errors`() {
        val apk = findSelfApk()
        assumeTrue("self APK not present (local-only regression test)", apk != null)
        val dexFile = temp.newFile("classes.dex")
        ZipFile(apk).use { zip ->
            val entry = zip.getEntry("classes.dex")
            assertTrue("APK has no classes.dex", entry != null)
            zip.getInputStream(entry).use { input ->
                dexFile.outputStream().use { out -> input.copyTo(out) }
            }
        }
        DexFile.open(dexFile).use { dex ->
            var classesWithAnnotations = 0
            var fieldAnnotations = 0
            var methodAnnotations = 0
            var paramAnnotations = 0
            for (descriptor in dex.classDescriptors()) {
                val annotations = dex.annotationsOfClass(descriptor)
                if (annotations.classAnnotations.isNotEmpty() ||
                    annotations.fieldAnnotations.isNotEmpty() ||
                    annotations.methodAnnotations.isNotEmpty() ||
                    annotations.paramAnnotations.isNotEmpty()
                ) classesWithAnnotations++
                fieldAnnotations += annotations.fieldAnnotations.values.sumOf { it.size }
                methodAnnotations += annotations.methodAnnotations.values.sumOf { it.size }
                paramAnnotations += annotations.paramAnnotations.values
                    .sumOf { byParam -> byParam.values.sumOf { it.size } }
                // Attribution: every annotation key must belong to
                // this class's own fields/methods. This is the check
                // that catches reading the directory index as a
                // cumulative delta: the counts above still match
                // when misread, but the keys land on other classes'
                // members (or out of range entirely).
                val ownFields = dex.fieldsOfClass(descriptor)
                    .map { it.fieldIndex }.toSet()
                for (key in annotations.fieldAnnotations.keys) {
                    assertTrue(
                        "field annotation key $key not in $descriptor",
                        key in ownFields
                    )
                }
                val ownMethods = dex.methodsWithCode(descriptor)
                    .map { it.methodIndex }.toSet()
                for (key in annotations.methodAnnotations.keys) {
                    assertTrue(
                        "method annotation key $key not in $descriptor",
                        key in ownMethods
                    )
                }
                for (key in annotations.paramAnnotations.keys) {
                    assertTrue(
                        "param annotation key $key not in $descriptor",
                        key in ownMethods
                    )
                }
            }
            // Every Kotlin class carries a @Metadata class annotation,
            // so a real app dex is never annotation-free.
            assertTrue(classesWithAnnotations > 0)
            assertTrue(fieldAnnotations > 0)
            assertTrue(methodAnnotations > 0)
            // Release builds have their parameter annotations stripped
            // by R8, so the self dex has none — the Python ground
            // truth (hidden/param-annotations-truth.py) says 0 too.
            // The positive control is the d8 fixture test above.
            assertEquals(0, paramAnnotations)
        }
    }
}

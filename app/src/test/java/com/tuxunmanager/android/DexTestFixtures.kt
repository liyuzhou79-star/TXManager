package com.tuxunmanager.android

import java.io.ByteArrayOutputStream

// Shared synthetic dex builder, moved out of DexParserTest.kt in
// v0.1.39 so DexEditorTest can build dex files with the same proven
// layout (string data first, then type lists, code, class data,
// annotations, call-site / method-handle tables, map). The builder
// writes real MUTF-8 string bytes; its string data is 4-byte
// aligned by default (alignStrings = true) or packed (false, the
// real-dex layout).

data class TestField(
    val name: String,
    val type: String,
    val accessFlags: Int = 1, // public
    val isStatic: Boolean = false,
    val annotations: List<TestAnnotation> = emptyList()
)

data class TestMethod(
    val name: String,
    val returnType: String,
    val params: List<String> = emptyList(),
    val codeInsns: IntArray? = null,
    val debugInfo: ByteArray? = null,
    val registers: Int = 1,
    val annotations: List<TestAnnotation> = emptyList(),
    /** One list per parameter (index = parameter number); an empty
     *  inner list means that parameter has no annotations. */
    val paramAnnotations: List<List<TestAnnotation>> = emptyList(),
    /** v0.1.40: synthesized debug_info — parameter names (one per
     *  parameter, written as uleb128p1) and an optional
     *  DBG_SET_FILE source file name. When set (or debugInfo is
     *  set), the method gets a debug_info item. */
    val debugParamNames: List<String> = emptyList(),
    val debugLineStart: Int = 1,
    val debugSetFile: String? = null,
    /** v0.1.40: code as a template; const-string units resolve
     *  their string through the pool at addClass time (pool
     *  indices are only known then). */
    val codeTemplate: List<TestCodeUnit>? = null
)

/** One unit of a TestMethod.codeTemplate. */
sealed interface TestCodeUnit
/** A raw 16-bit unit (opcode or operand). */
data class RawUnit(val value: Int) : TestCodeUnit
/** const-string (0x1a, 21c): the string value to load. */
data class ConstStrUnit(val value: String) : TestCodeUnit
/** const-string/jumbo (0x1b, 31c): the string value to load. */
data class ConstStrJumboUnit(val value: String) : TestCodeUnit
/** const-class (0x1f, 21c): the type to load. v0.1.44. */
data class ConstClassUnit(val desc: String) : TestCodeUnit
/** check-cast (0x1c, 21c): the type to check. v0.1.44. */
data class CheckCastUnit(val desc: String) : TestCodeUnit
/** new-instance (0x22, 21c): the type to instantiate. v0.1.44. */
data class NewInstanceUnit(val desc: String) : TestCodeUnit
/** filled-new-array (0x24, 22c): the array type, element count in
 *  the high byte of the first unit. v0.1.44. */
data class FilledNewArrayUnit(val desc: String, val count: Int = 1) : TestCodeUnit
/** instance-of (0x20, 22c): the type to test. v0.1.49. */
data class InstanceOfUnit(val desc: String) : TestCodeUnit
/** new-array (0x23, 22c): the array type to allocate. v0.1.49. */
data class NewArrayUnit(val desc: String) : TestCodeUnit
/** filled-new-array/range (0x25, 3rc): the array type, element
 *  count in the high byte of the first unit, first register in
 *  the third unit. v0.1.48 (0x25, not 0x26: 0x26 is
 *  fill-array-data, whose pc+1 is a branch offset, not a type). */
data class FilledNewArrayRangeUnit(
    val desc: String,
    val count: Int = 1,
    val firstReg: Int = 0
) : TestCodeUnit
/** invoke-polymorphic (0xfa, 45cc): the proto, calling method 0.
 *  v0.1.44; v0.1.97: the spec layout — unit0 holds the register
 *  count, unit1 the method, unit2 the register nibbles, unit3
 *  the proto. The first register is the method handle, then one
 *  per parameter. */
data class InvokePolymorphicUnit(val returnType: String, val params: List<String>) : TestCodeUnit
/** const-method-type (0xff, 21c): the proto. Two units —
 *  opcode, then the proto index at pc+1 (not pc+3 like the
 *  45cc/4rcc pair above). v0.1.46; v0.1.97: 0xf5 -> 0xff. */
data class ConstMethodTypeUnit(val returnType: String, val params: List<String>) : TestCodeUnit
/** invoke-virtual (0x6e, 35c) or invoke-virtual/range (0x74,
 *  3rc): the method index, resolved by class + name +
 *  signature. The target class must be added BEFORE the class
 *  that calls it (the index is looked up in the methods built
 *  so far). v0.1.47. */
data class InvokeUnit(
    val classDescriptor: String,
    val methodName: String,
    val returnType: String,
    val params: List<String> = emptyList(),
    val isRange: Boolean = false
) : TestCodeUnit
/** iget (0x52, 22c) or sget (0x60, 22c): the field index,
 *  resolved by class + name. The target class must be added
 *  BEFORE the class that reads it. v0.1.47. v0.1.48: [isWrite]
 *  writes iput (0x59) / sput (0x67) instead of iget / sget, so
 *  the refs finder can tell reads from writes. */
data class FieldAccessUnit(
    val classDescriptor: String,
    val fieldName: String,
    val isStatic: Boolean = false,
    val isWrite: Boolean = false
) : TestCodeUnit

data class TestClass(
    val descriptor: String,
    val methods: List<TestMethod> = emptyList(),
    val fields: List<TestField> = emptyList(),
    val superDescriptor: String = "Ljava/lang/Object;",
    val classAnnotations: List<TestAnnotation> = emptyList(),
    /** v0.1.40: source file name (null = NO_INDEX, no source
     *  file). Was hardcoded to string 0 before. */
    val sourceFile: String? = null,
    /** v0.1.40: static_values encoded array (written to the data
     *  section, referenced by static_values_off). */
    val staticValues: List<TestEncodedValue> = emptyList()
)

/** One annotation on a test class, field or method. */
data class TestAnnotation(
    val type: String,
    val visibility: Int = 1, // runtime
    val members: List<Pair<String, TestEncodedValue>> = emptyList()
)

/** Values inside a synthetic encoded annotation. */
sealed interface TestEncodedValue
data class TestStr(val value: String) : TestEncodedValue
data class TestInt(val value: Int) : TestEncodedValue
/** A VALUE_LONG (0x06) annotation value. v0.1.97 (probe): the
 *  fixture had no long value, so Long.MIN_VALUE rendering could
 *  not be probed. */
data class TestLong(val value: Long) : TestEncodedValue
data class TestBool(val value: Boolean) : TestEncodedValue
data class TestType(val desc: String) : TestEncodedValue
object TestNull : TestEncodedValue
data class TestArray(val items: List<TestEncodedValue>) : TestEncodedValue
data class TestNested(val annotation: TestAnnotation) : TestEncodedValue
data class TestEnumField(val fieldIndex: Int) : TestEncodedValue
/** A VALUE_FIELD (0x19) reference: the field index, resolved
 *  by class + name (the target field's class must already be
 *  added, like TestMethodRef). v0.1.48. */
data class TestFieldRef(
    val classDescriptor: String,
    val fieldName: String
) : TestEncodedValue

/** A VALUE_METHOD (0x1a) reference: the method index, resolved
 *  by class + name + signature (the target method's class must
 *  already be added, like InvokeUnit). v0.1.47. */
data class TestMethodRef(
    val classDescriptor: String,
    val methodName: String,
    val returnType: String,
    val params: List<String> = emptyList()
) : TestEncodedValue

/** Values inside a synthetic call_site encoded array. */
sealed interface CallSiteValue
data class CallSiteHandle(val index: Int) : CallSiteValue
data class CallSiteString(val value: String) : CallSiteValue
data class CallSiteProto(val returnType: String, val params: List<String>) : CallSiteValue
data class CallSiteInt(val value: Int) : CallSiteValue

sealed interface ResolvedCallSiteValue
data class ResolvedHandle(val index: Int) : ResolvedCallSiteValue
data class ResolvedString(val index: Int) : ResolvedCallSiteValue
data class ResolvedProto(val index: Int) : ResolvedCallSiteValue
data class ResolvedInt(val value: Int) : ResolvedCallSiteValue

/** An annotation with its strings/types already resolved to table indices. */
data class ResolvedAnnotation(
    val typeIdx: Int,
    val visibility: Int,
    val members: List<Pair<Int, ResolvedValue>>
)

sealed interface ResolvedValue
data class ResolvedStr(val index: Int) : ResolvedValue
data class ResolvedIntVal(val value: Int) : ResolvedValue
data class ResolvedLongVal(val value: Long) : ResolvedValue
data class ResolvedBool(val value: Boolean) : ResolvedValue
data class ResolvedType(val index: Int) : ResolvedValue
object ResolvedNull : ResolvedValue
data class ResolvedArray(val items: List<ResolvedValue>) : ResolvedValue
data class ResolvedNested(val annotation: ResolvedAnnotation) : ResolvedValue
data class ResolvedEnum(val fieldIndex: Int) : ResolvedValue
data class ResolvedMethodRef(val index: Int) : ResolvedValue
data class ResolvedFieldRef(val index: Int) : ResolvedValue

/** Little-endian writer for building a synthetic dex file. */
class LEWriter {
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

data class ProtoKey(val returnType: String, val params: List<String>)
data class MethodKey(val classTypeIdx: Int, val protoIdx: Int, val nameStrIdx: Int)
data class FieldKey(
    val classTypeIdx: Int,
    val typeIdx: Int,
    val nameStrIdx: Int,
    val accessFlags: Int
)
data class TestCode(
    val registers: Int,
    val insns: IntArray,
    val debugInfo: ByteArray?
)
data class ClassDefData(
    val classTypeIdx: Int,
    val superTypeIdx: Int,
    val methodIndices: List<Int>,
    val staticFieldIndices: List<Int>,
    val instanceFieldIndices: List<Int>
)

fun shortyChar(desc: String): Char = when (desc) {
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

fun shortyOf(returnType: String, params: List<String>): String =
    shortyChar(returnType).toString() +
        params.joinToString("") { shortyChar(it).toString() }

/** Builds a minimal but structurally valid dex file from test classes. */
class DexBuilder {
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
    /** v0.1.40: source file string index per class def (-1 = NO_INDEX). */
    private val classSourceFiles = ArrayList<Int>()
    /** v0.1.40: resolved static_values per class def. */
    private val classStaticValues = ArrayList<List<ResolvedValue>>()
    private val fieldAnnotations = HashMap<Int, List<ResolvedAnnotation>>() // by global field idx
    private val methodAnnotations = HashMap<Int, List<ResolvedAnnotation>>() // by global method idx
    /** Per-parameter annotations, by global method idx: one list per
     *  parameter (index = parameter number). */
    private val paramAnnotations =
        HashMap<Int, List<List<ResolvedAnnotation>>>()
    /** When set, the first class def's annotations_off is garbage, to test the fallback. */
    var corruptFirstAnnotationsOff = false
    /** When false, string data is written packed with no
     *  4-byte alignment padding (the real-dex layout); the
     *  default true pads each item like R8 does. */
    var alignStrings = true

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
        is TestLong -> ResolvedLongVal(v.value)
        is TestBool -> ResolvedBool(v.value)
        is TestType -> ResolvedType(type(v.desc))
        TestNull -> ResolvedNull
        is TestArray -> ResolvedArray(v.items.map { resolveValue(it) })
        is TestNested -> ResolvedNested(resolveAnnotation(v.annotation))
        is TestEnumField -> ResolvedEnum(v.fieldIndex)
        is TestMethodRef -> {
            // v0.1.47: like InvokeUnit, the target method must
            // already be built (its class added first).
            val targetClassIdx = type(v.classDescriptor)
            val targetProtoIdx = proto(v.returnType, v.params)
            val targetNameIdx = str(v.methodName)
            val methodIdx = methods.indexOfFirst {
                it.classTypeIdx == targetClassIdx &&
                    it.protoIdx == targetProtoIdx &&
                    it.nameStrIdx == targetNameIdx
            }
            if (methodIdx < 0) {
                throw IllegalStateException(
                    "method reference target not yet added: " +
                        "${v.classDescriptor}->${v.methodName}"
                )
            }
            ResolvedMethodRef(methodIdx)
        }
        is TestFieldRef -> {
            // v0.1.48: like TestMethodRef, the target field must
            // already be built (its class added first).
            val targetClassIdx = type(v.classDescriptor)
            val targetNameIdx = str(v.fieldName)
            val fieldIdx = fields.indexOfFirst {
                it.classTypeIdx == targetClassIdx &&
                    it.nameStrIdx == targetNameIdx
            }
            if (fieldIdx < 0) {
                throw IllegalStateException(
                    "field reference target not yet added: " +
                        "${v.classDescriptor}->${v.fieldName}"
                )
            }
            ResolvedFieldRef(fieldIdx)
        }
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
            is ResolvedLongVal -> {
                val n = when {
                    v.value in -128L..127L -> 1
                    v.value in -32768L..32767L -> 2
                    v.value in -8388608L..8388607L -> 3
                    v.value in Int.MIN_VALUE..Int.MAX_VALUE -> 4
                    v.value in -549755813888L..549755813887L -> 5
                    v.value in -140737488355328L..140737488355327L -> 6
                    v.value in -36028797018963968L..36028797018963967L -> 7
                    else -> 8
                }
                data.u8(((n - 1) shl 5) or 0x06)
                for (b in 0 until n) data.u8(((v.value ushr (b * 8)) and 0xFF).toInt())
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
            is ResolvedMethodRef -> writeRefIndex(data, 0x1a, v.index)
            is ResolvedFieldRef -> writeRefIndex(data, 0x19, v.index)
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
            // v0.1.40: synthesize debug_info from parameter names
            // and DBG_SET_FILE when the test asks for it (raw
            // debugInfo still wins when given).
            val debugBytes = when {
                m.debugInfo != null -> m.debugInfo
                m.debugParamNames.isNotEmpty() || m.debugSetFile != null -> {
                    val w = LEWriter()
                    w.uleb128(m.debugLineStart)
                    w.uleb128(m.debugParamNames.size)
                    for (name in m.debugParamNames) w.uleb128(str(name) + 1)
                    if (m.debugSetFile != null) {
                        w.u8(0x09)
                        w.uleb128(str(m.debugSetFile))
                    }
                    w.u8(0x00)
                    w.toByteArray()
                }
                else -> null
            }
            val resolvedInsns = when {
                m.codeTemplate != null -> {
                    val units = ArrayList<Int>()
                    for (unit in m.codeTemplate) {
                        when (unit) {
                            is RawUnit -> units.add(unit.value)
                            is ConstStrUnit -> {
                                units.add(0x1a)
                                units.add(str(unit.value))
                            }
                            is ConstStrJumboUnit -> {
                                val idx = str(unit.value)
                                units.add(0x1b)
                                units.add(idx and 0xFFFF)
                                units.add((idx ushr 16) and 0xFFFF)
                            }
                            is ConstClassUnit -> {
                                units.add(0x1f)
                                units.add(type(unit.desc))
                            }
                            is CheckCastUnit -> {
                                units.add(0x1c)
                                units.add(type(unit.desc))
                            }
                            is InstanceOfUnit -> {
                                units.add(0x20)
                                units.add(type(unit.desc))
                            }
                            is NewInstanceUnit -> {
                                units.add(0x22)
                                units.add(type(unit.desc))
                            }
                            is NewArrayUnit -> {
                                units.add(0x23)
                                units.add(type(unit.desc))
                            }
                            is FilledNewArrayUnit -> {
                                units.add(0x24 or (unit.count shl 8))
                                units.add(type(unit.desc))
                                units.add(0)
                            }
                            is FilledNewArrayRangeUnit -> {
                                units.add(0x25 or (unit.count shl 8))
                                units.add(type(unit.desc))
                                units.add(unit.firstReg)
                            }
                            is InvokePolymorphicUnit -> {
                                val protoIdx = proto(unit.returnType, unit.params)
                                // v0.1.97: spec layout (AOSP 45cc).
                                val count = unit.params.size + 1
                                require(count in 1..5) {
                                    "invoke-polymorphic takes 1-5 registers"
                                }
                                var unit0 = 0xfa or (count shl 8)
                                var unit2 = 0
                                for (i in 0 until count) {
                                    if (i < 4) unit2 = unit2 or (i shl (i * 4))
                                    else unit0 = unit0 or (i shl 12)
                                }
                                units.add(unit0)
                                units.add(0) // method ref: method 0
                                units.add(unit2)
                                units.add(protoIdx)
                            }
                            is ConstMethodTypeUnit -> {
                                val protoIdx = proto(unit.returnType, unit.params)
                                units.add(0xff)
                                units.add(protoIdx)
                            }
                            is InvokeUnit -> {
                                // v0.1.47: the target method must
                                // already be built (its class added
                                // first) — the index is resolved
                                // here, not at build() time.
                                val targetClassIdx = type(unit.classDescriptor)
                                val targetProtoIdx = proto(unit.returnType, unit.params)
                                val targetNameIdx = str(unit.methodName)
                                val methodIdx = methods.indexOfFirst {
                                    it.classTypeIdx == targetClassIdx &&
                                        it.protoIdx == targetProtoIdx &&
                                        it.nameStrIdx == targetNameIdx
                                }
                                if (methodIdx < 0) {
                                    throw IllegalStateException(
                                        "invoke target not yet added: " +
                                            "${unit.classDescriptor}->${unit.methodName}"
                                    )
                                }
                                units.add(if (unit.isRange) 0x74 else 0x6e)
                                units.add(methodIdx)
                                units.add(0)
                            }
                            is FieldAccessUnit -> {
                                // v0.1.47: the target field must
                                // already be built (its class added
                                // first).
                                val targetClassIdx = type(unit.classDescriptor)
                                val targetNameIdx = str(unit.fieldName)
                                val fieldIdx = fields.indexOfFirst {
                                    it.classTypeIdx == targetClassIdx &&
                                        it.nameStrIdx == targetNameIdx
                                }
                                if (fieldIdx < 0) {
                                    throw IllegalStateException(
                                        "field access target not yet added: " +
                                            "${unit.classDescriptor}->${unit.fieldName}"
                                    )
                                }
                                units.add(
                                    when {
                                        unit.isStatic && unit.isWrite -> 0x67
                                        unit.isStatic -> 0x60
                                        unit.isWrite -> 0x59
                                        else -> 0x52
                                    }
                                )
                                units.add(fieldIdx)
                            }
                        }
                    }
                    units.toIntArray()
                }
                else -> m.codeInsns
            }
            methodCode.add(
                if (resolvedInsns != null) TestCode(m.registers, resolvedInsns, debugBytes)
                else null
            )
        }
        classAnnotations.add(cls.classAnnotations.map { resolveAnnotation(it) })
        classSourceFiles.add(if (cls.sourceFile != null) str(cls.sourceFile) else -1)
        classStaticValues.add(cls.staticValues.map { resolveValue(it) })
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
            if (alignStrings) data.padTo4()
            stringDataRel[i] = data.size()
            val s = strings[i]
            data.uleb128(s.length)
            data.bytes(arscEncodeMutf8(s))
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
        // v0.1.40: static_values encoded arrays (uleb128 count,
        // then values), one per class that has any.
        val staticValuesRel = IntArray(classDefs.size) { -1 }
        for (i in classDefs.indices) {
            val values = classStaticValues[i]
            if (values.isEmpty()) continue
            data.padTo4()
            staticValuesRel[i] = data.size()
            data.uleb128(values.size)
            for (v in values) writeEncodedValue(data, v)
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
            // v0.1.43: the signature editor bumps the PROTO and
            // TYPE_LIST map sizes when it inserts a proto or
            // appends a type_list, and the STRING_IDS and
            // STRING_DATA sizes when it inserts a shorty, so the
            // fixture map carries those entries (real dexes always
            // do). v0.1.44: the TYPE_ID entry too — the type-insert
            // path bumps it.
            var mapSize = 5
            if (callSites.isNotEmpty()) mapSize++
            if (methodHandles.isNotEmpty()) mapSize++
            data.u32(mapSize)
            data.u16(0x0001)
            data.u16(0)
            data.u32(strings.size)
            data.u32(stringIdsOff)
            data.u16(0x0002)
            data.u16(0)
            data.u32(types.size)
            data.u32(typeIdsOff)
            data.u16(0x0003)
            data.u16(0)
            data.u32(protos.size)
            data.u32(protoIdsOff)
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
            val typeListCount = protos.count { it.params.isNotEmpty() }
            val firstTypeListRel = protoParamsRel.filter { it >= 0 }.minOrNull()
            data.u16(0x1001)
            data.u16(0)
            data.u32(typeListCount)
            data.u32(if (firstTypeListRel == null) 0 else dataOff + firstTypeListRel)
            data.u16(0x2002)
            data.u16(0)
            data.u32(strings.size)
            data.u32(if (strings.isEmpty()) 0 else dataOff + stringDataRel[0])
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
            val sourceIdx = classSourceFiles[i]
            out.u32(if (sourceIdx < 0) -1 else sourceIdx)
            val annRel = annotationsDirRel[i]
            out.u32(
                if (corruptFirstAnnotationsOff && i == 0) 0x7FFFFFFF
                else if (annRel < 0) 0 else dataOff + annRel
            )
            val rel = classDataRel[i]
            out.u32(if (rel < 0) 0 else dataOff + rel)
            val staticRel = staticValuesRel[i]
            out.u32(if (staticRel < 0) 0 else dataOff + staticRel)
        }
        out.bytes(dataBytes)
        return out.toByteArray()
    }
}

fun buildDex(classes: List<TestClass>): ByteArray {
    val builder = DexBuilder()
    for (cls in classes) builder.addClass(cls)
    return builder.build()
}

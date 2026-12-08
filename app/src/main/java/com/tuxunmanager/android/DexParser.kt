package com.tuxunmanager.android

import java.io.ByteArrayOutputStream
import java.io.File
import java.io.RandomAccessFile

class DexParseException(message: String) : Exception(message)

data class DexMethodSig(
    val returnType: String,
    val name: String,
    val paramTypes: List<String>
) {
    fun render(): String = "$returnType $name(${paramTypes.joinToString(", ")})"
}

/** One method with its code offset (0 when the method has no code:
 *  abstract or native) and its index in the method_ids table, used
 *  to look up its annotations. */
data class DexMethodEntry(val sig: DexMethodSig, val codeOff: Long, val methodIndex: Int)

/** One method-name search hit (v0.1.54): the class that owns the
 *  method, and the method's index in the method_ids table. The
 *  class is always one this dex defines — a hit on a merely
 *  referenced class has no class page to jump to. */
data class DexMethodSearchResult(val classDescriptor: String, val methodIndex: Int)

/** One field-name search hit (v0.1.55): the class that owns the
 *  field, and the field's index in the field_ids table. The
 *  class is always one this dex defines — a hit on a merely
 *  referenced class has no class page to jump to. */
data class DexFieldSearchResult(val classDescriptor: String, val fieldIndex: Int)

/** Where an annotation sits (v0.1.58): on the class itself, on
 *  one of its fields, on one of its methods, or on one parameter
 *  of a method. */
enum class DexAnnotationOwnerKind { CLASS, FIELD, METHOD, PARAM }

/** One annotation search hit (v0.1.58): the class that owns the
 *  annotated member, the annotation's type descriptor (such as
 *  "Ljava/lang/Deprecated;"), and where it sits. The class is
 *  always one this dex defines — a hit on a merely referenced
 *  class has no class page to jump to (and no annotations
 *  directory to read). [fieldIndex] / [methodIndex] are
 *  field_ids / method_ids indices; [paramIndex] is only set for
 *  PARAM hits. */
data class DexAnnotationSearchResult(
    val classDescriptor: String,
    val annotationType: String,
    val ownerKind: DexAnnotationOwnerKind,
    val fieldIndex: Int = -1,
    val methodIndex: Int = -1,
    val paramIndex: Int = -1
)

/** One method body: registers, the instruction stream, try ranges,
 *  and the source line for each instruction address (from
 *  debug_info; empty when the method has no debug info). */
data class DexCodeItem(
    val registers: Int,
    val insns: IntArray,
    val tries: List<SmaliTry>,
    val lineByPc: Map<Int, Int> = emptyMap()
)

/** One field of a class: Java-style type, raw descriptor, modifiers,
 *  and its index in the field_ids table, used to look up its
 *  annotations. */
data class DexFieldEntry(
    val name: String,
    val type: String,
    val descriptor: String,
    val accessFlags: Int,
    val isStatic: Boolean,
    val fieldIndex: Int
) {
    fun render(): String {
        val mods = accessFlagsText(accessFlags)
        return if (mods.isEmpty()) "$type $name" else "$mods $type $name"
    }
}

/** One annotation on a class, field or method: its visibility
 *  ("构建时" / "运行时" / "系统"), its rendered text
 *  ("@Ltype;{name=value, ...}"), and its member VALUES, each
 *  rendered the way [decodeEncodedValue] renders it but with
 *  member names stripped (v0.1.76: nested annotations render as
 *  "@Ltype;{v1, v2}", arrays keep the first-8 truncation) — the
 *  search matches a query against these values, never against a
 *  member name. */
data class DexAnnotation(
    val visibility: String,
    val text: String,
    val values: List<String> = emptyList()
) {
    /** One display line: "[运行时] @Ltype;{...}". */
    fun render(): String = "[$visibility] $text"
}

/** One static field's initial value, from the class's
 *  static_values array (v0.1.52): the field name plus the value
 *  rendered the same way annotation values are. */
data class DexStaticValue(val fieldName: String, val value: String)

/** All annotations of one class: its own annotations, plus one list
 *  per field and per method, keyed by the dex field/method index,
 *  plus one map per method of its parameter annotations, keyed by
 *  method index then parameter number. */
data class DexClassAnnotations(
    val classAnnotations: List<DexAnnotation>,
    val fieldAnnotations: Map<Int, List<DexAnnotation>>,
    val methodAnnotations: Map<Int, List<DexAnnotation>>,
    val paramAnnotations: Map<Int, Map<Int, List<DexAnnotation>>>
)

/** Dex access flags (field / method) as words, in spec order. */
fun accessFlagsText(flags: Int): String {
    val parts = ArrayList<String>()
    if (flags and 0x0001 != 0) parts.add("public")
    if (flags and 0x0002 != 0) parts.add("private")
    if (flags and 0x0004 != 0) parts.add("protected")
    if (flags and 0x0008 != 0) parts.add("static")
    if (flags and 0x0010 != 0) parts.add("final")
    if (flags and 0x0020 != 0) parts.add("synchronized")
    if (flags and 0x0040 != 0) parts.add("volatile")
    if (flags and 0x0080 != 0) parts.add("transient")
    if (flags and 0x0100 != 0) parts.add("native")
    if (flags and 0x0200 != 0) parts.add("interface")
    if (flags and 0x0400 != 0) parts.add("abstract")
    if (flags and 0x0800 != 0) parts.add("strict")
    if (flags and 0x1000 != 0) parts.add("synthetic")
    if (flags and 0x2000 != 0) parts.add("annotation")
    if (flags and 0x4000 != 0) parts.add("enum")
    if (flags and 0x10000 != 0) parts.add("constructor")
    if (flags and 0x20000 != 0) parts.add("declared_synchronized")
    return parts.joinToString(" ")
}

/** Byte cursor over an in-memory slice, for encoded values and debug_info. */
private class ByteCursor(private val bytes: ByteArray) {
    var pos: Int = 0

    fun u8(): Int {
        if (pos >= bytes.size) throw DexParseException("unexpected end of data")
        return bytes[pos++].toInt() and 0xFF
    }

    fun uleb128(): Int {
        var result = 0
        var shift = 0
        while (true) {
            val b = u8()
            result = result or ((b and 0x7F) shl shift)
            if (b and 0x80 == 0) return result
            shift += 7
            if (shift > 28) throw DexParseException("uleb128 too long")
        }
    }

    fun sleb128(): Int {
        var result = 0
        var shift = 0
        while (true) {
            val b = u8()
            result = result or ((b and 0x7F) shl shift)
            shift += 7
            if (b and 0x80 == 0) {
                if (shift < 32 && b and 0x40 != 0) result = result or (-1 shl shift)
                return result
            }
            if (shift > 28) throw DexParseException("sleb128 too long")
        }
    }

    /** Read [count] little-endian bytes as an unsigned long. */
    fun unsigned(count: Int): Long {
        var v = 0L
        for (i in 0 until count) v = v or (u8().toLong() shl (i * 8))
        return v
    }

    /** Read [count] little-endian bytes, sign-extended to a long. */
    fun signed(count: Int): Long {
        val v = unsigned(count)
        val bits = count * 8
        return if (bits < 64 && v and (1L shl (bits - 1)) != 0L) v - (1L shl bits) else v
    }
}

data class DexPackage(val name: String, val classes: List<String>)

/** Read one unsigned LEB128 value from the current file position. */
private fun readUleb128(raf: RandomAccessFile): Int {
    var result = 0
    var shift = 0
    while (true) {
        val b = raf.read()
        if (b < 0) throw DexParseException("unexpected end of file")
        result = result or ((b and 0x7F) shl shift)
        if (b and 0x80 == 0) return result
        shift += 7
        if (shift > 28) throw DexParseException("uleb128 too long")
    }
}

/** Read one signed LEB128 value from the current file position. */
private fun readSleb128(raf: RandomAccessFile): Int {
    var result = 0
    var shift = 0
    while (true) {
        val b = raf.read()
        if (b < 0) throw DexParseException("unexpected end of file")
        result = result or ((b and 0x7F) shl shift)
        shift += 7
        if (b and 0x80 == 0) {
            if (shift < 32 && b and 0x40 != 0) result = result or (-1 shl shift)
            return result
        }
        if (shift > 28) throw DexParseException("sleb128 too long")
    }
}
private fun readU32(raf: RandomAccessFile): Int {
    val b0 = raf.read()
    val b1 = raf.read()
    val b2 = raf.read()
    val b3 = raf.read()
    if (b0 < 0 || b1 < 0 || b2 < 0 || b3 < 0) {
        throw DexParseException("unexpected end of file")
    }
    return b0 or (b1 shl 8) or (b2 shl 16) or (b3 shl 24)
}

/** Read a little-endian u16 from the current file position. */
private fun readU16(raf: RandomAccessFile): Int {
    val b0 = raf.read()
    val b1 = raf.read()
    if (b0 < 0 || b1 < 0) throw DexParseException("unexpected end of file")
    return b0 or (b1 shl 8)
}

/** Read a whole table of little-endian u32 values. */
private fun readU32Table(raf: RandomAccessFile, offset: Long, count: Int): IntArray {
    val bytes = ByteArray(count * 4)
    raf.seek(offset)
    raf.readFully(bytes)
    val out = IntArray(count)
    for (i in 0 until count) {
        val o = i * 4
        out[i] = (bytes[o].toInt() and 0xFF) or
            ((bytes[o + 1].toInt() and 0xFF) shl 8) or
            ((bytes[o + 2].toInt() and 0xFF) shl 16) or
            ((bytes[o + 3].toInt() and 0xFF) shl 24)
    }
    return out
}

/**
 * Decode MUTF-8 bytes (the dex string encoding). It is UTF-8 except
 * that U+0000 is written as the two bytes 0xC0 0x80, which a plain
 * UTF-8 decoder would reject as overlong.
 */
private fun decodeMutf8(bytes: ByteArray, length: Int): String {
    val sb = StringBuilder()
    var i = 0
    while (i < length) {
        val b0 = bytes[i].toInt() and 0xFF
        when {
            b0 < 0x80 -> {
                sb.append(b0.toChar())
                i += 1
            }
            b0 and 0xE0 == 0xC0 -> {
                if (i + 1 >= length) throw DexParseException("truncated MUTF-8")
                val b1 = bytes[i + 1].toInt() and 0xFF
                sb.append(((b0 and 0x1F) shl 6 or (b1 and 0x3F)).toChar())
                i += 2
            }
            b0 and 0xF0 == 0xE0 -> {
                if (i + 2 >= length) throw DexParseException("truncated MUTF-8")
                val b1 = bytes[i + 1].toInt() and 0xFF
                val b2 = bytes[i + 2].toInt() and 0xFF
                sb.append(
                    ((b0 and 0x0F) shl 12 or ((b1 and 0x3F) shl 6) or (b2 and 0x3F)).toChar()
                )
                i += 3
            }
            else -> throw DexParseException("bad MUTF-8 byte")
        }
    }
    return sb.toString()
}

/** Render a dex type descriptor the Java way: "Ljava/lang/String;" -> "java.lang.String". */
fun descriptorToJava(desc: String): String {
    var d = desc
    var suffix = ""
    while (d.startsWith("[")) {
        suffix += "[]"
        d = d.substring(1)
    }
    return when {
        d == "Z" -> "boolean$suffix"
        d == "B" -> "byte$suffix"
        d == "S" -> "short$suffix"
        d == "C" -> "char$suffix"
        d == "I" -> "int$suffix"
        d == "J" -> "long$suffix"
        d == "F" -> "float$suffix"
        d == "D" -> "double$suffix"
        d == "V" -> "void$suffix"
        d.startsWith("L") && d.endsWith(";") ->
            d.substring(1, d.length - 1).replace('/', '.') + suffix
        else -> desc
    }
}

/**
 * A parsed dex file. Open with [open] and close it when done.
 *
 * Lazy by design: opening only reads the header and the small index
 * tables (string offsets, type / proto / method / class-def records).
 * Strings are decoded on demand and cached, and a class's methods are
 * only parsed when [methodsOfClass] is called, so opening a big dex
 * stays cheap and the UI can page through classes without decoding
 * everything up front. The file itself is never read fully into memory:
 * every read seeks to the exact offset it needs.
 */
class DexFile private constructor(private val raf: RandomAccessFile) :
    AutoCloseable, SmaliResolver {

    val stringCount: Int
    val typeCount: Int
    val protoCount: Int
    val fieldCount: Int
    val methodCount: Int
    val classCount: Int
    /** call_site_ids / method_handle_ids counts from the map list
     *  (0 when absent). Public since v0.1.40: the dex editor's
     *  post-edit verification compares every call site and method
     *  handle text, and it needs the counts to iterate them. */
    val callSiteCount: Int
    val methodHandleCount: Int
    /** Whether the dex has a map list (v0.1.43: a signature edit
     *  that must insert a proto or append a type_list refuses a
     *  map-less dex). */
    val hasMap: Boolean

    private val fileLength: Long
    private val stringOffsets: IntArray
    private val typeStringIndices: IntArray
    private val protoReturnTypeIndices: IntArray
    /** proto shorty indices, parallel to proto_ids (v0.1.40). */
    private val protoShortyIndices: IntArray
    private val protoParamsOffsets: IntArray
    private val fieldClassIndices: IntArray
    private val fieldTypeIndices: IntArray
    private val fieldNameIndices: IntArray
    private val methodClassIndices: IntArray
    private val methodProtoIndices: IntArray
    private val methodNameIndices: IntArray
    private val classDefTypeIndices: IntArray
    /** class_defs source_file_idx, parallel to class defs (v0.1.40).
     *  NO_INDEX (0xFFFFFFFF) means "no source file". */
    private val classDefSourceFileIndices: IntArray
    private val classDefDataOffsets: IntArray
    private val classDefAnnotationsOffsets: IntArray
    /** class_defs static_values_off, parallel to class defs
     *  (v0.1.52: 0 means the class has no static values). */
    private val classDefStaticValuesOffsets: IntArray

    /** call_site_ids / method_handle_ids from the map list (0 when absent). */
    private val callSiteOff: Long
    private val methodHandleOff: Long

    private val stringCache = HashMap<Int, String>()
    private var classDescriptorsCache: List<String>? = null
    private var definedClassDescriptorsCache: Set<String>? = null
    private var packagesCache: List<DexPackage>? = null

    init {
        fileLength = raf.length()
        if (fileLength < 112) throw DexParseException("file too small to be a dex file")
        raf.seek(0)
        val magic = ByteArray(8)
        raf.readFully(magic)
        if (magic[0] != 'd'.code.toByte() || magic[1] != 'e'.code.toByte() ||
            magic[2] != 'x'.code.toByte() || magic[3] != '\n'.code.toByte() ||
            magic[7] != 0.toByte()
        ) {
            throw DexParseException("not a dex file")
        }
        val version = String(magic, 4, 3, Charsets.US_ASCII)
        if (version !in setOf("035", "036", "037", "038", "039")) {
            throw DexParseException("unsupported dex version: $version")
        }
        raf.seek(36)
        val headerSize = readU32(raf)
        if (headerSize < 112) throw DexParseException("bad dex header size")
        val endianTag = readU32(raf)
        if (endianTag != 0x12345678) throw DexParseException("bad dex endian tag")
        raf.seek(52)
        val mapOff = readU32(raf).toLong() and 0xFFFFFFFFL
        raf.seek(56)
        val stringIdsSize = readU32(raf)
        val stringIdsOff = readU32(raf).toLong() and 0xFFFFFFFFL
        val typeIdsSize = readU32(raf)
        val typeIdsOff = readU32(raf).toLong() and 0xFFFFFFFFL
        val protoIdsSize = readU32(raf)
        val protoIdsOff = readU32(raf).toLong() and 0xFFFFFFFFL
        val fieldIdsSize = readU32(raf)
        val fieldIdsOff = readU32(raf).toLong() and 0xFFFFFFFFL
        raf.seek(88)
        val methodIdsSize = readU32(raf)
        val methodIdsOff = readU32(raf).toLong() and 0xFFFFFFFFL
        val classDefsSize = readU32(raf)
        val classDefsOff = readU32(raf).toLong() and 0xFFFFFFFFL

        stringCount = stringIdsSize
        typeCount = typeIdsSize
        protoCount = protoIdsSize
        fieldCount = fieldIdsSize
        methodCount = methodIdsSize
        classCount = classDefsSize
        hasMap = mapOff != 0L

        checkTable(stringIdsOff, stringIdsSize, 4)
        checkTable(typeIdsOff, typeIdsSize, 4)
        checkTable(protoIdsOff, protoIdsSize, 12)
        checkTable(fieldIdsOff, fieldIdsSize, 8)
        checkTable(methodIdsOff, methodIdsSize, 8)
        checkTable(classDefsOff, classDefsSize, 32)

        stringOffsets = readU32Table(raf, stringIdsOff, stringIdsSize)
        typeStringIndices = readU32Table(raf, typeIdsOff, typeIdsSize)

        protoReturnTypeIndices = IntArray(protoIdsSize)
        protoShortyIndices = IntArray(protoIdsSize)
        protoParamsOffsets = IntArray(protoIdsSize)
        if (protoIdsSize > 0) {
            raf.seek(protoIdsOff)
            for (i in 0 until protoIdsSize) {
                protoShortyIndices[i] = readU32(raf)
                protoReturnTypeIndices[i] = readU32(raf)
                protoParamsOffsets[i] = readU32(raf)
            }
        }

        methodClassIndices = IntArray(methodIdsSize)
        methodProtoIndices = IntArray(methodIdsSize)
        methodNameIndices = IntArray(methodIdsSize)
        if (methodIdsSize > 0) {
            raf.seek(methodIdsOff)
            for (i in 0 until methodIdsSize) {
                methodClassIndices[i] = readU16(raf)
                methodProtoIndices[i] = readU16(raf)
                methodNameIndices[i] = readU32(raf)
            }
        }

        fieldClassIndices = IntArray(fieldIdsSize)
        fieldTypeIndices = IntArray(fieldIdsSize)
        fieldNameIndices = IntArray(fieldIdsSize)
        if (fieldIdsSize > 0) {
            raf.seek(fieldIdsOff)
            for (i in 0 until fieldIdsSize) {
                fieldClassIndices[i] = readU16(raf)
                fieldTypeIndices[i] = readU16(raf)
                fieldNameIndices[i] = readU32(raf)
            }
        }

        classDefTypeIndices = IntArray(classDefsSize)
        classDefSourceFileIndices = IntArray(classDefsSize)
        classDefDataOffsets = IntArray(classDefsSize)
        classDefAnnotationsOffsets = IntArray(classDefsSize)
        classDefStaticValuesOffsets = IntArray(classDefsSize)
        if (classDefsSize > 0) {
            raf.seek(classDefsOff)
            for (i in 0 until classDefsSize) {
                classDefTypeIndices[i] = readU32(raf)
                readU32(raf) // access_flags
                readU32(raf) // superclass_idx
                readU32(raf) // interfaces_off
                classDefSourceFileIndices[i] = readU32(raf)
                classDefAnnotationsOffsets[i] = readU32(raf)
                classDefDataOffsets[i] = readU32(raf)
                classDefStaticValuesOffsets[i] = readU32(raf)
            }
        }

        // The map list (header offset 52) is the only place that
        // points at call_site_ids (type 0x0007) and
        // method_handle_ids (type 0x0008): neither table is in the
        // 112-byte header. Old dex files have no map at all.
        var callSiteOffValue = 0L
        var callSiteCountValue = 0
        var methodHandleOffValue = 0L
        var methodHandleCountValue = 0
        if (mapOff != 0L && mapOff + 4 <= fileLength) {
            raf.seek(mapOff)
            val mapSize = readU32(raf)
            if (mapSize in 0..10_000 && mapOff + 4 + mapSize.toLong() * 12 <= fileLength) {
                repeat(mapSize) {
                    val type = readU16(raf)
                    readU16(raf) // unused
                    val size = readU32(raf)
                    val off = readU32(raf).toLong() and 0xFFFFFFFFL
                    when (type) {
                        0x0007 -> {
                            callSiteOffValue = off
                            callSiteCountValue = size
                        }
                        0x0008 -> {
                            methodHandleOffValue = off
                            methodHandleCountValue = size
                        }
                    }
                }
            }
        }
        callSiteOff = callSiteOffValue
        callSiteCount = callSiteCountValue
        methodHandleOff = methodHandleOffValue
        methodHandleCount = methodHandleCountValue
    }

    private fun checkTable(offset: Long, count: Int, recordSize: Int) {
        if (count < 0 || offset < 0 || offset + count.toLong() * recordSize > fileLength) {
            throw DexParseException("dex table out of bounds")
        }
    }

    /** Decode one string from the string table (cached). */
    override fun stringAt(index: Int): String {
        if (index < 0 || index >= stringCount) {
            throw DexParseException("string index out of range: $index")
        }
        stringCache[index]?.let { return it }
        val off = stringOffsets[index].toLong() and 0xFFFFFFFFL
        if (off < 0 || off >= fileLength) {
            throw DexParseException("string offset out of bounds")
        }
        raf.seek(off)
        readUleb128(raf) // utf16 length, not needed for decoding
        val bytes = ByteArrayOutputStream()
        while (true) {
            val b = raf.read()
            if (b < 0) throw DexParseException("string runs past end of file")
            if (b == 0) break
            bytes.write(b)
        }
        val decoded = decodeMutf8(bytes.toByteArray(), bytes.size())
        stringCache[index] = decoded
        return decoded
    }

    /** The raw descriptor of a type, e.g. "Ljava/lang/String;". */
    fun typeDescriptor(typeIndex: Int): String {
        if (typeIndex < 0 || typeIndex >= typeCount) {
            throw DexParseException("type index out of range: $typeIndex")
        }
        return stringAt(typeStringIndices[typeIndex])
    }

    override fun typeAt(index: Int): String = typeDescriptor(index)

    /** The type index of a descriptor, or -1 when the dex has no
     *  such type (v0.1.44: a signature edit inserts a missing
     *  type instead of refusing it). */
    fun typeIndexOf(descriptor: String): Int {
        for (i in 0 until typeCount) {
            if (typeDescriptor(i) == descriptor) return i
        }
        return -1
    }

    /** The pool index of a string value, or -1 when it is not in
     *  the pool (v0.1.43: a missing shorty is inserted). */
    fun stringIndexOf(value: String): Int {
        for (i in 0 until stringCount) {
            if (stringAt(i) == value) return i
        }
        return -1
    }

    /** All pool strings in pool order (v0.1.42): the rename page
     *  reads them once to refuse a new name that already exists
     *  anywhere in the pool (two identical values make dexdump
     *  reject the file: "Out-of-order string_ids"). */
    fun allStrings(): List<String> {
        val out = ArrayList<String>(stringCount)
        for (i in 0 until stringCount) out.add(stringAt(i))
        return out
    }

    /** The pool index of a class's descriptor string (v0.1.42). */
    fun stringIndexOfClass(descriptor: String): Int {
        for (i in 0 until classCount) {
            val typeIdx = classDefTypeIndices[i]
            if (typeDescriptor(typeIdx) == descriptor) return typeStringIndices[typeIdx]
        }
        throw DexParseException("class not found: $descriptor")
    }

    /** The pool index of a method's name string (v0.1.42). */
    fun stringIndexOfMethod(methodIndex: Int): Int {
        if (methodIndex < 0 || methodIndex >= methodCount) {
            throw DexParseException("method index out of range: $methodIndex")
        }
        return methodNameIndices[methodIndex]
    }

    /** The pool index of a field's name string (v0.1.42). */
    fun stringIndexOfField(fieldIndex: Int): Int {
        if (fieldIndex < 0 || fieldIndex >= fieldCount) {
            throw DexParseException("field index out of range: $fieldIndex")
        }
        return fieldNameIndices[fieldIndex]
    }

    /** A method's name string (v0.1.43). */
    fun methodName(methodIndex: Int): String {
        if (methodIndex < 0 || methodIndex >= methodCount) {
            throw DexParseException("method index out of range: $methodIndex")
        }
        return stringAt(methodNameIndices[methodIndex])
    }

    /** A method's class descriptor (v0.1.43). */
    fun methodClassDescriptor(methodIndex: Int): String {
        if (methodIndex < 0 || methodIndex >= methodCount) {
            throw DexParseException("method index out of range: $methodIndex")
        }
        return typeDescriptor(methodClassIndices[methodIndex])
    }

    /** A method's proto index (v0.1.43). */
    fun methodProtoIndex(methodIndex: Int): Int {
        if (methodIndex < 0 || methodIndex >= methodCount) {
            throw DexParseException("method index out of range: $methodIndex")
        }
        return methodProtoIndices[methodIndex]
    }

    /** A method's proto as "(params)ret" (v0.1.43). */
    fun methodProtoSig(methodIndex: Int): String {
        return protoAt(methodProtoIndex(methodIndex))
    }

    /** How many methods share one name string (v0.1.42): renaming
     *  the name renames all of them, and the rename page says so
     *  before saving. */
    fun methodNameShareCount(stringIndex: Int): Int {
        var n = 0
        for (i in methodNameIndices.indices) {
            if (methodNameIndices[i] == stringIndex) n++
        }
        return n
    }

    /** How many fields share one name string (v0.1.42). A name
     *  string can be both a method name and a field name, so the
     *  rename page shows both counts. */
    fun fieldNameShareCount(stringIndex: Int): Int {
        var n = 0
        for (i in fieldNameIndices.indices) {
            if (fieldNameIndices[i] == stringIndex) n++
        }
        return n
    }

    /** One field as a smali reference: "LClass;->name:Type". */
    override fun fieldAt(index: Int): String {
        if (index < 0 || index >= fieldClassIndices.size) {
            throw DexParseException("field index out of range: $index")
        }
        return typeDescriptor(fieldClassIndices[index]) + "->" +
            stringAt(fieldNameIndices[index]) + ":" +
            typeDescriptor(fieldTypeIndices[index])
    }

    /** One method as a smali reference: "LClass;->name(params)ret". */
    override fun methodAt(index: Int): String {
        if (index < 0 || index >= methodCount) {
            throw DexParseException("method index out of range: $index")
        }
        return typeDescriptor(methodClassIndices[index]) + "->" +
            stringAt(methodNameIndices[index]) + protoAt(methodProtoIndices[index])
    }

    /** One proto's shorty string (v0.1.40): the raw shorty value,
     *  e.g. "VI" for a method taking an int and returning void.
     *  The editor's post-edit verification compares every proto
     *  shorty before and after a reorder. */
    fun protoShorty(index: Int): String {
        if (index < 0 || index >= protoShortyIndices.size) {
            throw DexParseException("proto index out of range: $index")
        }
        return stringAt(protoShortyIndices[index])
    }

    /** One proto as a smali signature: "(params)ret", raw descriptors. */
    override fun protoAt(index: Int): String {
        if (index < 0 || index >= protoReturnTypeIndices.size) {
            throw DexParseException("proto index out of range: $index")
        }
        val params = protoParamsRaw(index).joinToString("")
        return "($params)" + typeDescriptor(protoReturnTypeIndices[index])
    }

    /** One proto's return type as a raw descriptor (v0.1.43). */
    fun protoReturnType(index: Int): String {
        if (index < 0 || index >= protoReturnTypeIndices.size) {
            throw DexParseException("proto index out of range: $index")
        }
        return typeDescriptor(protoReturnTypeIndices[index])
    }

    /** One proto's parameter type indices, in order (v0.1.43). */
    fun protoParamTypeIndices(index: Int): List<Int> {
        if (index < 0 || index >= protoParamsOffsets.size) {
            throw DexParseException("proto index out of range: $index")
        }
        val off = protoParamsOffsets[index].toLong() and 0xFFFFFFFFL
        if (off == 0L) return emptyList()
        if (off < 0 || off + 4 > fileLength) {
            throw DexParseException("type list offset out of bounds")
        }
        raf.seek(off)
        val size = readU32(raf)
        if (size < 0 || size > 10_000 || off + 4 + size.toLong() * 2 > fileLength) {
            throw DexParseException("bad type list size")
        }
        val indices = IntArray(size)
        for (i in 0 until size) indices[i] = readU16(raf)
        return indices.toList()
    }

    /** One proto's parameter types as raw descriptors (v0.1.43). */
    fun protoParamDescriptors(index: Int): List<String> {
        return protoParamTypeIndices(index).map { typeDescriptor(it) }
    }

    /** How many methods use one proto (v0.1.43: the signature
     *  page says a shared proto stays shared). */
    fun protoRefCount(index: Int): Int {
        var n = 0
        for (i in methodProtoIndices.indices) {
            if (methodProtoIndices[i] == index) n++
        }
        return n
    }

    /** Whether a method has debug_info (v0.1.43: changing the
     *  parameter count is refused then — the debug parameter
     *  names would no longer line up). */
    fun methodHasDebugInfo(methodIndex: Int): Boolean {
        if (methodIndex < 0 || methodIndex >= methodCount) {
            throw DexParseException("method index out of range: $methodIndex")
        }
        val classDescriptor = methodClassDescriptor(methodIndex)
        val entry = methodsWithCode(classDescriptor)
            .firstOrNull { it.methodIndex == methodIndex } ?: return false
        if (entry.codeOff == 0L) return false
        raf.seek(entry.codeOff + 8)
        return readU32(raf) != 0
    }

    /** Whether a method has parameter annotations (v0.1.43:
     *  changing the parameter count is refused then too). */
    fun methodHasParamAnnotations(methodIndex: Int): Boolean {
        if (methodIndex < 0 || methodIndex >= methodCount) {
            throw DexParseException("method index out of range: $methodIndex")
        }
        return annotationsOfClass(methodClassDescriptor(methodIndex))
            .paramAnnotations.containsKey(methodIndex)
    }

    /** Whether the proto table is sorted by (return type,
     *  params) (v0.1.43: a signature edit refuses an unsorted
     *  table — it cannot find the insert position). */
    fun protosSorted(): Boolean {
        for (i in 1 until protoCount) {
            val prevRet = protoReturnTypeIndices[i - 1]
            val ret = protoReturnTypeIndices[i]
            if (ret < prevRet) return false
            if (ret == prevRet) {
                val prevParams = protoParamTypeIndices(i - 1)
                val params = protoParamTypeIndices(i)
                val n = minOf(prevParams.size, params.size)
                var cmp = 0
                for (j in 0 until n) {
                    if (prevParams[j] != params[j]) {
                        cmp = prevParams[j].compareTo(params[j])
                        break
                    }
                }
                if (cmp == 0) cmp = prevParams.size.compareTo(params.size)
                if (cmp > 0) return false
            }
        }
        return true
    }

    /** Whether the type table is sorted (v0.1.44: inserting a
     *  new type needs the table sorted to find its position).
     *  Sorted by descriptor VALUE — that is the order the
     *  insertion maintains (dexInsertType picks the first
     *  existing type whose descriptor is greater). The
     *  descriptor string-index order is NOT checked here: it
     *  only agrees with value order while the pool is sorted,
     *  and the fixture pool is first-use order (unsorted), so
     *  demanding both would fail a good table (caught
     *  2026-12-06 by the v0.1.44 harness: Lzzz/Thing; sorts
     *  last by value but its pool index 9 sits before Lz; 18).
     *  On a real dex the pool is sorted, so value order
     *  implies index order and dexdump's check still holds —
     *  the real-package E2E is the gate for that. */
    fun typesSorted(): Boolean {
        for (i in 1 until typeCount) {
            if (typeDescriptor(i) < typeDescriptor(i - 1)) return false
        }
        return true
    }

    /** Whether the string pool is sorted by value (v0.1.43: a
     *  shorty insert refuses an unsorted pool). */
    fun poolSorted(): Boolean {
        for (i in 1 until stringCount) {
            if (stringAt(i) < stringAt(i - 1)) return false
        }
        return true
    }

    /** One method handle: "<kind> <field or method reference>". */
    override fun methodHandleAt(index: Int): String {
        if (index < 0 || index >= methodHandleCount) {
            throw DexParseException("method handle index out of range: $index")
        }
        val off = methodHandleOff + index.toLong() * 8
        if (off < 0 || off + 8 > fileLength) {
            throw DexParseException("method handle offset out of bounds")
        }
        raf.seek(off)
        val kind = readU16(raf)
        readU16(raf) // unused
        val id = readU16(raf)
        readU16(raf) // unused
        return when (kind) {
            0x00 -> "static-put " + fieldAt(id)
            0x01 -> "static-get " + fieldAt(id)
            0x02 -> "instance-put " + fieldAt(id)
            0x03 -> "instance-get " + fieldAt(id)
            0x04 -> "invoke-static " + methodAt(id)
            0x05 -> "invoke-instance " + methodAt(id)
            0x06 -> "invoke-constructor " + methodAt(id)
            0x07 -> "invoke-direct " + methodAt(id)
            0x08 -> "invoke-interface " + methodAt(id)
            else -> throw DexParseException("bad method handle type: $kind")
        }
    }

    /** One call site as "{bootstrap handle, name, proto}". */
    override fun callSiteAt(index: Int): String {
        if (index < 0 || index >= callSiteCount) {
            throw DexParseException("call site index out of range: $index")
        }
        val off = callSiteOff + index.toLong() * 4
        if (off < 0 || off + 4 > fileLength) {
            throw DexParseException("call site offset out of bounds")
        }
        raf.seek(off)
        val arrayOff = readU32(raf).toLong() and 0xFFFFFFFFL
        if (arrayOff == 0L || arrayOff >= fileLength) {
            throw DexParseException("call site array offset out of bounds")
        }
        // The encoded array is small (a bootstrap handle, a name, a
        // proto); cap the read so a corrupt offset cannot eat memory.
        val cap = minOf(fileLength - arrayOff, 65536L).toInt()
        val bytes = ByteArray(cap)
        raf.seek(arrayOff)
        raf.readFully(bytes)
        val cursor = ByteCursor(bytes)
        val size = cursor.uleb128()
        if (size < 0 || size > 10_000) {
            throw DexParseException("bad call site size")
        }
        val values = (0 until size).map { decodeEncodedValue(cursor) }
        return "{" + values.joinToString(", ") + "}"
    }

    /** One encoded_value from a call-site array (or a nested array).
     *
     *  Reference payloads (string / type / field / method / enum /
     *  method type / method handle) are a FIXED-WIDTH little-endian
     *  index of value_arg+1 bytes, NOT uleb128 — the uleb128 reading
     *  is only for encoded_annotation bodies (type_idx / size /
     *  name_idx) and array counts. Reading a string index as uleb128
     *  lands on a plausible-looking wrong string ("Filled.Menu"
     *  instead of the real "Landroidx/compose/ui/node/
     *  ModifierNodeElement;"), and the stream then desyncs into
     *  bogus value types, so a whole annotation set is lost.
     */
    private fun decodeEncodedValue(
        cursor: ByteCursor,
        stripNames: Boolean = false
    ): String {
        val first = cursor.u8()
        val valueArg = (first ushr 5) and 0x7
        val valueType = first and 0x1F
        return when (valueType) {
            0x00 -> formatDexLit(cursor.signed(valueArg + 1)) // byte
            0x02 -> formatDexLit(cursor.signed(valueArg + 1)) // short
            0x03 -> { // char
                val c = cursor.unsigned(valueArg + 1).toInt().toChar()
                "'$c'"
            }
            0x04 -> formatDexLit(cursor.signed(valueArg + 1)) // int
            0x06 -> formatDexLit(cursor.signed(valueArg + 1)) // long
            0x10 -> Float.fromBits(cursor.unsigned(valueArg + 1).toInt()).toString() + "f"
            0x11 -> Double.fromBits(cursor.signed(valueArg + 1)).toString()
            0x15 -> protoAt(cursor.unsigned(valueArg + 1).toInt()) // method type
            0x16 -> methodHandleAt(cursor.unsigned(valueArg + 1).toInt()) // method handle
            0x17 -> "\"" + escapeDexString(
                stringAt(cursor.unsigned(valueArg + 1).toInt())
            ) + "\""
            0x18 -> typeAt(cursor.unsigned(valueArg + 1).toInt())
            0x19 -> fieldAt(cursor.unsigned(valueArg + 1).toInt())
            0x1a -> methodAt(cursor.unsigned(valueArg + 1).toInt())
            0x1b -> fieldAt(cursor.unsigned(valueArg + 1).toInt()) // enum: a field reference
            0x1c -> { // array: count, then that many values
                val count = cursor.uleb128()
                if (count < 0 || count > 10_000) {
                    throw DexParseException("bad encoded array size")
                }
                // A long array (like @Metadata's d1/d2) would blow
                // one display line up: show the first few, then the
                // total. The rest still has to be decoded, or the
                // cursor would land in the middle of the array.
                val shown = minOf(count, 8)
                val values = (0 until shown).map {
                    decodeEncodedValue(cursor, stripNames)
                }
                repeat(count - shown) { decodeEncodedValue(cursor, stripNames) }
                val tail = if (count > shown) ", …（共 $count 个）" else ""
                "{" + values.joinToString(", ") + tail + "}"
            }
            0x1d -> decodeEncodedAnnotation(cursor, stripNames) // annotation: type, count, (name, value) pairs
            0x1e -> "null"
            0x1f -> if (valueArg != 0) "true" else "false"
            else -> throw DexParseException("bad encoded value type: $valueType")
        }
    }

    /** One encoded_annotation body: type, count, (name, value) pairs.
     *  With [stripNames] (v0.1.76, for the search's value list) a
     *  nested annotation renders as "@Ltype;{v1, v2}" — member
     *  names are not values, so they are left out. */
    private fun decodeEncodedAnnotation(
        cursor: ByteCursor,
        stripNames: Boolean = false
    ): String {
        val typeIdx = cursor.uleb128()
        val count = cursor.uleb128()
        if (count < 0 || count > 10_000) {
            throw DexParseException("bad encoded annotation size")
        }
        val parts = (0 until count).map {
            val nameIdx = cursor.uleb128()
            if (stripNames) {
                decodeEncodedValue(cursor, stripNames = true)
            } else {
                stringAt(nameIdx) + "=" + decodeEncodedValue(cursor)
            }
        }
        return "@" + typeAt(typeIdx) + "{" + parts.joinToString(", ") + "}"
    }

    /** One encoded_annotation body's member VALUES (v0.1.76), in
     *  member order, names stripped: each value rendered the way
     *  [decodeEncodedValue] renders it, nested annotations
     *  values-only, so a search query can match a value without
     *  ever matching a member name. The name index of each member
     *  is read and dropped — it is a uleb128 name index, not a
     *  value, the same rule the reference finder uses. */
    private fun decodeAnnotationMemberValues(cursor: ByteCursor): List<String> {
        cursor.uleb128() // type index
        val count = cursor.uleb128()
        if (count < 0 || count > 10_000) {
            throw DexParseException("bad encoded annotation size")
        }
        return (0 until count).map {
            cursor.uleb128() // member name index: not a value
            decodeEncodedValue(cursor, stripNames = true)
        }
    }

    /** One annotation_set_item: every annotation in it, rendered. */
    private fun readAnnotationSet(off: Long): List<DexAnnotation> {
        if (off <= 0 || off + 4 > fileLength) {
            throw DexParseException("annotation set offset out of bounds")
        }
        raf.seek(off)
        val size = readU32(raf)
        if (size < 0 || size > 10_000 || off + 4 + size.toLong() * 4 > fileLength) {
            throw DexParseException("bad annotation set size")
        }
        val annotationOffs = IntArray(size)
        for (i in 0 until size) annotationOffs[i] = readU32(raf)
        return annotationOffs.map { annotationOff ->
            val aOff = annotationOff.toLong() and 0xFFFFFFFFL
            if (aOff <= 0 || aOff >= fileLength) {
                throw DexParseException("annotation offset out of bounds")
            }
            // An annotation_item is small (a visibility byte plus an
            // encoded annotation); cap the read so a corrupt offset
            // cannot eat memory.
            val cap = minOf(fileLength - aOff, 65536L).toInt()
            val bytes = ByteArray(cap)
            raf.seek(aOff)
            raf.readFully(bytes)
            val cursor = ByteCursor(bytes)
            val visibility = when (cursor.u8()) {
                0 -> "构建时"
                1 -> "运行时"
                2 -> "系统"
                else -> throw DexParseException("bad annotation visibility")
            }
            var text = decodeEncodedAnnotation(cursor)
            if (text.length > 1000) text = text.take(1000) + "…"
            // The member VALUES (v0.1.76, for the annotation
            // search): a second pass over the same bytes, names
            // stripped. Annotations are garnish — if this pass
            // fails the display text above still stands and the
            // search just cannot match this annotation's values.
            val values = runCatching {
                val valueCursor = ByteCursor(bytes)
                valueCursor.u8() // visibility byte
                decodeAnnotationMemberValues(valueCursor)
            }.getOrDefault(emptyList())
            DexAnnotation(visibility, text, values)
        }
    }

    private fun escapeDexString(s: String): String {
        val sb = StringBuilder()
        for (ch in s) {
            when (ch) {
                '"' -> sb.append("\\\"")
                '\\' -> sb.append("\\\\")
                '\n' -> sb.append("\\n")
                '\r' -> sb.append("\\r")
                '\t' -> sb.append("\\t")
                else -> if (ch.code < 0x20 || ch.code == 0x7F) {
                    sb.append("\\u")
                    sb.append(ch.code.toString(16).padStart(4, '0'))
                } else {
                    sb.append(ch)
                }
            }
        }
        return sb.toString()
    }

    /** Hex like baksmali: non-negative as 0x.., negative as -0x... */
    // v0.1.97: -Long.MIN_VALUE overflows back to Long.MIN_VALUE, so
    // it gets its own branch instead of rendering "-0x-8000...".
    private fun formatDexLit(value: Long): String =
        when {
            value == Long.MIN_VALUE -> "-0x8000000000000000"
            value < 0 -> "-0x${(-value).toString(16)}"
            else -> "0x${value.toString(16)}"
        }

    /** All class descriptors in the dex, in class-def order. */
    fun classDescriptors(): List<String> {
        classDescriptorsCache?.let { return it }
        val list = ArrayList<String>(classCount)
        for (i in 0 until classCount) {
            list.add(typeDescriptor(classDefTypeIndices[i]))
        }
        classDescriptorsCache = list
        return list
    }

    /** The source file name of one class (v0.1.40), or null when the
     *  class_def has NO_INDEX for source_file_idx. The editor's
     *  post-edit verification compares every class source file
     *  before and after a reorder. */
    fun sourceFileOfClass(descriptor: String): String? {
        for (i in 0 until classCount) {
            if (typeDescriptor(classDefTypeIndices[i]) == descriptor) {
                val idx = classDefSourceFileIndices[i]
                if (idx == -1) return null
                return stringAt(idx)
            }
        }
        throw DexParseException("class not found: $descriptor")
    }

    /** Classes grouped by package ("com.example" or "" for the default package). */
    fun packages(): List<DexPackage> {
        packagesCache?.let { return it }
        val byPackage = LinkedHashMap<String, MutableList<String>>()
        for (descriptor in classDescriptors()) {
            val body = descriptor.removePrefix("L").removeSuffix(";")
            val slash = body.lastIndexOf('/')
            val pkg = if (slash < 0) "" else body.substring(0, slash).replace('/', '.')
            byPackage.getOrPut(pkg) { ArrayList() }.add(descriptor)
        }
        val result = byPackage.entries
            .sortedBy { it.key }
            .map { (name, classes) ->
                DexPackage(name, classes.sorted())
            }
        packagesCache = result
        return result
    }

    /** One page of classes from a package, for lazy loading in the UI. */
    fun classesInPackage(pkg: DexPackage, offset: Int, limit: Int): List<String> {
        if (offset < 0 || limit <= 0) return emptyList()
        if (offset >= pkg.classes.size) return emptyList()
        val end = minOf(offset + limit, pkg.classes.size)
        return pkg.classes.subList(offset, end)
    }

    /** Class descriptors whose name contains [query] (case-insensitive), at most [limit]. */
    fun searchClasses(query: String, limit: Int): List<String> {
        val q = query.lowercase()
        val out = ArrayList<String>()
        for (descriptor in classDescriptors()) {
            if (descriptor.lowercase().contains(q)) {
                out.add(descriptor)
                if (out.size >= limit) break
            }
        }
        return out
    }

    /** Pool indices of the strings containing [query]
     *  (case-insensitive), in pool order. Indices, not values: the
     *  value alone cannot identify a row for editing. */
    fun searchStrings(query: String, limit: Int): List<Int> {
        val q = query.lowercase()
        val out = ArrayList<Int>()
        for (i in 0 until stringCount) {
            if (stringAt(i).lowercase().contains(q)) {
                out.add(i)
                if (out.size >= limit) break
            }
        }
        return out
    }

    /** Split a "ClassName.member" query (v0.1.59): the last dot
     *  separates the class part from the member part, and both
     *  sides must be non-empty after trimming. Anything else —
     *  no dot, a leading dot, a trailing dot, a bare dot —
     *  is not a qualified query and returns null, so the
     *  caller falls back to the plain global search. */
    fun parseQualifiedQuery(query: String): Pair<String, String>? {
        val trimmed = query.trim()
        val dot = trimmed.lastIndexOf('.')
        if (dot <= 0 || dot == trimmed.length - 1) return null
        val classPart = trimmed.substring(0, dot).trim()
        val memberPart = trimmed.substring(dot + 1).trim()
        if (classPart.isEmpty() || memberPart.isEmpty()) return null
        return classPart to memberPart
    }

    /** Whether [classDescriptor] is the class a qualified
     *  query's class part names (v0.1.59): the full Java name
     *  equals the part, ends with "." plus the part, or the
     *  short name (after the last "/") or the inner name
     *  (after the last "$") equals the part — all
     *  case-insensitive, whole names only, never a substring,
     *  so "Activity" does not match "MainActivity" and
     *  "MainActivity" does not match "MainActivityKt". */
    fun classMatchesQualified(classDescriptor: String, classPart: String): Boolean {
        val part = classPart.lowercase()
        val full = descriptorToJava(classDescriptor).lowercase()
        if (full == part) return true
        if (full.endsWith(".$part")) return true
        val short = classDescriptor.substringAfterLast('/').removeSuffix(";")
        if (short.lowercase() == part) return true
        if (short.substringAfterLast('$').lowercase() == part) return true
        return false
    }

    /** Methods whose NAME contains [query] (case-insensitive), at
     *  most [limit], in method_ids order (v0.1.54), or whose
     *  rendered signature text contains [query] (v0.1.56):
     *  [methodSigAt] renders "returnType name(p1, p2)", so a
     *  query like "Bundle" or "int" hits methods whose return
     *  type or parameters name it, even when the method name
     *  itself does not. The name is checked first and the
     *  signature only rendered when the name misses — the
     *  render already contains the name, so a name hit is also
     *  a signature hit and must be counted once. Only methods
     *  whose class is defined in this dex AND that are actually
     *  declared in that class's class_data are returned: a
     *  method_ids entry can name a class the dex merely
     *  references (no class page to jump to), and a few entries
     *  even name a class the dex defines without being declared
     *  in its class_data — a synthetic stub's constructor, or a
     *  method R8 dropped while the reference survived (three
     *  of them in the v0.1.55 dex) — and such a row has no
     *  method row to highlight. Reads only the in-memory
     *  method_ids / proto tables and the string pool, plus one
     *  class_data parse per class that actually yields a
     *  candidate hit (cached per class), no class_data walk
     *  for queries with no hits, so it stays cheap enough to
     *  run per keystroke like the class search above. */
    fun searchMethods(query: String, limit: Int): List<DexMethodSearchResult> =
        searchMethodsWhere(query, limit, null)

    /** Methods of the class(es) a qualified query names
     *  (v0.1.59): [classPart] is matched by
     *  [classMatchesQualified] — a short name, a full name, a
     *  dotted suffix, or an inner name — and [memberQuery] is
     *  matched exactly the way [searchMethods] matches it
     *  (name substring, or rendered signature substring). When
     *  the class part names several classes, every one of them
     *  contributes its hits, in class-definition order; when
     *  it names none, the result is empty. */
    fun searchMethodsQualified(
        classPart: String,
        memberQuery: String,
        limit: Int
    ): List<DexMethodSearchResult> {
        val matched = classDescriptors()
            .filter { classMatchesQualified(it, classPart) }
            .toSet()
        if (matched.isEmpty()) return emptyList()
        return searchMethodsWhere(memberQuery, limit, matched)
    }

    /** The shared method-search walk (v0.1.59): [searchMethods]
     *  and [searchMethodsQualified] differ only in the class
     *  filter — null means "any defined class", a set means
     *  "only these classes". */
    private fun searchMethodsWhere(
        query: String,
        limit: Int,
        onlyClasses: Set<String>?
    ): List<DexMethodSearchResult> {
        val q = query.lowercase()
        val defined = definedClassDescriptorsCache ?: run {
            val set = classDescriptors().toSet()
            definedClassDescriptorsCache = set
            set
        }
        val out = ArrayList<DexMethodSearchResult>()
        for (i in 0 until methodCount) {
            val nameHit = stringAt(methodNameIndices[i]).lowercase().contains(q)
            val sigHit = !nameHit &&
                methodSigAt(i).render().lowercase().contains(q)
            if (!nameHit && !sigHit) continue
            val cls = typeDescriptor(methodClassIndices[i])
            if (cls !in defined) continue
            if (onlyClasses != null && cls !in onlyClasses) continue
            if (i !in declaredMethodsOfClass(cls)) continue
            out.add(DexMethodSearchResult(cls, i))
            if (out.size >= limit) break
        }
        return out
    }

    /** Method_ids indices actually declared in one class's
     *  class_data, parsed lazily and cached per class
     *  (v0.1.56): a search hit must land on a real method row
     *  of its class page, and the class_data list is the only
     *  place that row comes from. A class whose class_data
     *  cannot be read contributes no declared methods rather
     *  than taking the whole search down with it. */
    private val declaredMethodsOfClassCache = HashMap<String, Set<Int>>()

    private fun declaredMethodsOfClass(descriptor: String): Set<Int> {
        declaredMethodsOfClassCache[descriptor]?.let { return it }
        val set = runCatching { methodEntriesOfClass(descriptor) }
            .getOrDefault(emptyList())
            .map { it.first }
            .toSet()
        declaredMethodsOfClassCache[descriptor] = set
        return set
    }

    /** A method's signature by its method_ids index (v0.1.54):
     *  the search page shows one row per hit and cannot afford a
     *  class_data walk per row. */
    fun methodSigAt(methodIndex: Int): DexMethodSig = methodSig(methodIndex)

    /** Fields whose NAME contains [query] (case-insensitive), at
     *  most [limit], in field_ids order (v0.1.55), or whose
     *  rendered TYPE contains [query] (v0.1.57): the row shows
     *  the type next to the name, so a query for a type word
     *  such as String or int should find the fields of that
     *  type. The name is checked first and the type only
     *  rendered when the name misses — a field whose name and
     *  type both match is counted once. Only fields whose
     *  class is defined in this dex are returned — a field_ids
     *  entry can name a class the dex merely references, and
     *  such a row has no class page to jump to. No declared
     *  check is needed: the v0.1.56 dex has zero phantom fields
     *  (every defined-class field is declared in its class's
     *  class_data). Reads only the in-memory field_ids table
     *  and the string pool, no class_data walk, so it stays
     *  cheap enough to run per keystroke like the method
     *  search above. */
    fun searchFields(query: String, limit: Int): List<DexFieldSearchResult> =
        searchFieldsWhere(query, limit, null)

    /** Fields of the class(es) a qualified query names
     *  (v0.1.59): [classPart] is matched by
     *  [classMatchesQualified], and [memberQuery] is matched
     *  exactly the way [searchFields] matches it (name
     *  substring, or rendered type substring). When the class
     *  part names several classes, every one of them
     *  contributes its hits, in class-definition order; when
     *  it names none, the result is empty. */
    fun searchFieldsQualified(
        classPart: String,
        memberQuery: String,
        limit: Int
    ): List<DexFieldSearchResult> {
        val matched = classDescriptors()
            .filter { classMatchesQualified(it, classPart) }
            .toSet()
        if (matched.isEmpty()) return emptyList()
        return searchFieldsWhere(memberQuery, limit, matched)
    }

    /** The shared field-search walk (v0.1.59): [searchFields]
     *  and [searchFieldsQualified] differ only in the class
     *  filter — null means "any defined class", a set means
     *  "only these classes". */
    private fun searchFieldsWhere(
        query: String,
        limit: Int,
        onlyClasses: Set<String>?
    ): List<DexFieldSearchResult> {
        val q = query.lowercase()
        val defined = definedClassDescriptorsCache ?: run {
            val set = classDescriptors().toSet()
            definedClassDescriptorsCache = set
            set
        }
        val out = ArrayList<DexFieldSearchResult>()
        for (i in 0 until fieldCount) {
            val nameHit = stringAt(fieldNameIndices[i]).lowercase().contains(q)
            val typeHit = !nameHit &&
                fieldTypeAt(i).lowercase().contains(q)
            if (!nameHit && !typeHit) continue
            val cls = typeDescriptor(fieldClassIndices[i])
            if (cls !in defined) continue
            if (onlyClasses != null && cls !in onlyClasses) continue
            out.add(DexFieldSearchResult(cls, i))
            if (out.size >= limit) break
        }
        return out
    }

    /** One annotation search hit, or null when this annotation
     *  does not match [q]: the type descriptor out of the
     *  annotation text, rendered the Java way, must contain the
     *  query (case-insensitive) — or one of the annotation's
     *  member VALUES must (v0.1.76: strings, numbers, booleans,
     *  types, arrays, nested annotations). A member NAME never
     *  counts: it is a uleb128 name index, not a value, the same
     *  rule the reference finder uses. */
    private fun annotationHit(
        descriptor: String,
        annotation: DexAnnotation,
        q: String,
        kind: DexAnnotationOwnerKind,
        fieldIndex: Int = -1,
        methodIndex: Int = -1,
        paramIndex: Int = -1
    ): DexAnnotationSearchResult? {
        val type = dexAnnotationTypeOf(annotation.text)
        if (type.isEmpty()) return null
        val typeHit = descriptorToJava(type).lowercase().contains(q)
        val valueHit = annotation.values.any { it.lowercase().contains(q) }
        if (!typeHit && !valueHit) return null
        return DexAnnotationSearchResult(
            descriptor, type, kind, fieldIndex, methodIndex, paramIndex
        )
    }

    /** Annotations whose TYPE's Java-style name contains [query]
     *  (case-insensitive), or whose member VALUES do (v0.1.76),
     *  at most [limit] (v0.1.58): the row shows the annotation
     *  type, so a query like "Deprecated" or "Signature" finds
     *  every member carrying an annotation of that type — and a
     *  query like "Function1" finds every annotation whose
     *  member values mention it. A member NAME never counts
     *  (it is a uleb128 name index, not a VALUE_STRING, the same
     *  rule the reference finder uses). One row per distinct
     *  annotation type per member: the same type twice on one
     *  member counts once. Only classes this dex defines can
     *  have an annotations directory, and a method or field hit
     *  always lands on a member the class's class_data declares
     *  (the directory tables only name class_data members), so
     *  no declared check is needed — the v0.1.56 phantom methods
     *  cannot enter an annotations directory. Results come out
     *  in class-definition order, class annotations first, then
     *  fields, methods and parameters, each group by member
     *  index — the annotation maps are unordered, so each group
     *  is sorted by its key before it is walked. A class with
     *  no annotations directory costs one array read, so the
     *  walk stays cheap enough to run per keystroke like the
     *  method and field searches above. */
    fun searchAnnotations(query: String, limit: Int): List<DexAnnotationSearchResult> =
        searchAnnotationsWhere(query, limit, null)

    /** Annotations of the class(es) a qualified query names
     *  (v0.1.60): [classPart] is matched by
     *  [classMatchesQualified] — a short name, a full name, a
     *  dotted suffix, or an inner name — and [annotationQuery]
     *  is matched exactly the way [searchAnnotations] matches
     *  it (the annotation type's Java-style name or a member
     *  value, substring, case-insensitive; v0.1.76). When the
     *  class part names several classes, every one of them
     *  contributes its hits, in class-definition order; when it
     *  names none, the result is empty. */
    fun searchAnnotationsQualified(
        classPart: String,
        annotationQuery: String,
        limit: Int
    ): List<DexAnnotationSearchResult> {
        val matched = classDescriptors()
            .filter { classMatchesQualified(it, classPart) }
            .toSet()
        if (matched.isEmpty()) return emptyList()
        return searchAnnotationsWhere(annotationQuery, limit, matched)
    }

    /** The shared annotation-search walk (v0.1.60):
     *  [searchAnnotations] and [searchAnnotationsQualified]
     *  differ only in the class filter — null means "any
     *  defined class", a set means "only these classes". */
    private fun searchAnnotationsWhere(
        query: String,
        limit: Int,
        onlyClasses: Set<String>?
    ): List<DexAnnotationSearchResult> {
        val q = query.lowercase()
        val out = ArrayList<DexAnnotationSearchResult>()
        val seen = HashSet<DexAnnotationSearchResult>()
        // Declared first: a local function must be declared
        // before anything that calls it (a forward reference
        // fails inside a lambda body too).
        fun add(hit: DexAnnotationSearchResult?): Boolean {
            if (hit == null) return false
            if (!seen.add(hit)) return false
            out.add(hit)
            return out.size >= limit
        }
        for (descriptor in classDescriptors()) {
            if (onlyClasses != null && descriptor !in onlyClasses) continue
            val annotations = annotationsOfClass(descriptor)
            for (annotation in annotations.classAnnotations) {
                if (add(
                        annotationHit(
                            descriptor, annotation, q,
                            DexAnnotationOwnerKind.CLASS
                        )
                    )
                ) return out
            }
            val fields = annotations.fieldAnnotations.entries.sortedBy { it.key }
            for ((fieldIndex, list) in fields) {
                for (annotation in list) {
                    if (add(
                            annotationHit(
                                descriptor, annotation, q,
                                DexAnnotationOwnerKind.FIELD,
                                fieldIndex = fieldIndex
                            )
                        )
                    ) return out
                }
            }
            val methods = annotations.methodAnnotations.entries.sortedBy { it.key }
            for ((methodIndex, list) in methods) {
                for (annotation in list) {
                    if (add(
                            annotationHit(
                                descriptor, annotation, q,
                                DexAnnotationOwnerKind.METHOD,
                                methodIndex = methodIndex
                            )
                        )
                    ) return out
                }
            }
            val params = annotations.paramAnnotations.entries.sortedBy { it.key }
            for ((methodIndex, byParam) in params) {
                for ((paramIndex, list) in byParam.entries.sortedBy { it.key }) {
                    for (annotation in list) {
                        if (add(
                                annotationHit(
                                    descriptor, annotation, q,
                                    DexAnnotationOwnerKind.PARAM,
                                    methodIndex = methodIndex,
                                    paramIndex = paramIndex
                                )
                            )
                        ) return out
                    }
                }
            }
        }
        return out
    }

    /** A field's name string (v0.1.55). */
    fun fieldNameAt(fieldIndex: Int): String {
        if (fieldIndex < 0 || fieldIndex >= fieldCount) {
            throw DexParseException("field index out of range: $fieldIndex")
        }
        return stringAt(fieldNameIndices[fieldIndex])
    }

    /** A field's type in Java style (v0.1.55): the search page
     *  shows one row per hit and cannot afford a class_data
     *  walk per row. */
    fun fieldTypeAt(fieldIndex: Int): String {
        if (fieldIndex < 0 || fieldIndex >= fieldCount) {
            throw DexParseException("field index out of range: $fieldIndex")
        }
        return descriptorToJava(typeDescriptor(fieldTypeIndices[fieldIndex]))
    }

    /**
     * The methods of one class, in dex order (direct methods first,
     * then virtual methods). Only this class's class_data is read.
     */
    fun methodsOfClass(descriptor: String): List<DexMethodSig> {
        return methodEntriesOfClass(descriptor).map { (methodIdx, _, _) ->
            methodSig(methodIdx)
        }
    }

    /** All method indices of one class, with or without code
     *  (v0.1.43: the signature collision check must see
     *  code-less siblings too). */
    fun methodIndicesOfClass(descriptor: String): List<Int> {
        return methodEntriesOfClass(descriptor).map { (methodIdx, _, _) -> methodIdx }
    }

    /**
     * The methods of one class with their code offsets, in dex order.
     * code_off is 0 for methods without code (abstract / native).
     */
    fun methodsWithCode(descriptor: String): List<DexMethodEntry> {
        return methodEntriesOfClass(descriptor).map { (methodIdx, _, codeOff) ->
            DexMethodEntry(methodSig(methodIdx), codeOff, methodIdx)
        }
    }

    /** (field_idx, access_flags, isStatic) and (method_idx, access_flags, code_off)
     *  for one class, in dex order. Field indices restart at 0 for the
     *  static section and again for the instance section; method indices
     *  do the same for direct and virtual methods. */
    private data class ClassDataParts(
        val fields: List<Triple<Int, Int, Boolean>>,
        val methods: List<Triple<Int, Int, Long>>
    )

    private fun classDataParts(descriptor: String): ClassDataParts? {
        val defIndex = classDescriptors().indexOf(descriptor)
        if (defIndex < 0) return null
        val dataOff = classDefDataOffsets[defIndex].toLong() and 0xFFFFFFFFL
        if (dataOff == 0L) return ClassDataParts(emptyList(), emptyList())
        if (dataOff < 0 || dataOff >= fileLength) {
            throw DexParseException("class data offset out of bounds")
        }
        raf.seek(dataOff)
        val staticFields = readUleb128(raf)
        val instanceFields = readUleb128(raf)
        val directMethods = readUleb128(raf)
        val virtualMethods = readUleb128(raf)
        // v0.1.97: the four counts come from the file unchecked.
        // Kotlin repeat(-1) is a no-op (0 until -1 is empty), so a
        // huge/negative count was not caught here at all — the
        // parser wandered off reading garbage entries and only died
        // incidentally on EOF (or silently returned garbage when
        // the file was big enough). Check up front, same cap as
        // the class_data walk in dexWalkOffsets.
        for ((name, count) in listOf(
            "static fields" to staticFields,
            "instance fields" to instanceFields,
            "direct methods" to directMethods,
            "virtual methods" to virtualMethods
        )) {
            if (count < 0 || count > 100_000) {
                throw DexParseException("class data count out of range: $name = $count")
            }
        }
        val fields = ArrayList<Triple<Int, Int, Boolean>>(staticFields + instanceFields)
        var fieldIdx = 0
        repeat(staticFields) {
            fieldIdx += readUleb128(raf)
            val accessFlags = readUleb128(raf)
            fields.add(Triple(fieldIdx, accessFlags, true))
        }
        fieldIdx = 0
        repeat(instanceFields) {
            fieldIdx += readUleb128(raf)
            val accessFlags = readUleb128(raf)
            fields.add(Triple(fieldIdx, accessFlags, false))
        }
        val methods = ArrayList<Triple<Int, Int, Long>>(directMethods + virtualMethods)
        var methodIdx = 0
        repeat(directMethods) {
            methodIdx += readUleb128(raf)
            val accessFlags = readUleb128(raf)
            val codeOff = readUleb128(raf).toLong() and 0xFFFFFFFFL
            methods.add(Triple(methodIdx, accessFlags, codeOff))
        }
        methodIdx = 0
        repeat(virtualMethods) {
            methodIdx += readUleb128(raf)
            val accessFlags = readUleb128(raf)
            val codeOff = readUleb128(raf).toLong() and 0xFFFFFFFFL
            methods.add(Triple(methodIdx, accessFlags, codeOff))
        }
        return ClassDataParts(fields, methods)
    }

    /** The fields of one class, static first then instance, in dex order. */
    fun fieldsOfClass(descriptor: String): List<DexFieldEntry> {
        val parts = classDataParts(descriptor) ?: return emptyList()
        return parts.fields.map { (fieldIdx, flags, isStatic) ->
            if (fieldIdx < 0 || fieldIdx >= fieldClassIndices.size) {
                throw DexParseException("field index out of range: $fieldIdx")
            }
            val typeDesc = typeDescriptor(fieldTypeIndices[fieldIdx])
            DexFieldEntry(
                name = stringAt(fieldNameIndices[fieldIdx]),
                type = descriptorToJava(typeDesc),
                descriptor = typeDesc,
                accessFlags = flags,
                isStatic = isStatic,
                fieldIndex = fieldIdx
            )
        }
    }

    /**
     * The annotations of one class: its own annotations, plus one
     * list per field and per method, keyed by the dex field/method
     * index, plus one map per method of its parameter annotations
     * (method index -> parameter number -> annotations).
     * Annotations are garnish like debug_info: a missing or broken
     * annotations directory yields empty lists, never an exception,
     * so one bad class cannot take the class view down.
     */
    fun annotationsOfClass(descriptor: String): DexClassAnnotations {
        return runCatching { readAnnotationsOfClass(descriptor) }
            .getOrDefault(
                DexClassAnnotations(emptyList(), emptyMap(), emptyMap(), emptyMap())
            )
    }

    /**
     * The initial values of one class's static fields, in static
     * field order (v0.1.52): each value paired with its field
     * name, rendered the same way annotation values are
     * (strings quoted, numbers in hex, null / boolean as-is).
     * Empty when the class has no static values, and never throws:
     * static values are garnish like annotations — a bad array
     * yields an empty list, never a crash, so one bad class
     * cannot take the class view down.
     */
    fun staticValuesOfClass(descriptor: String): List<DexStaticValue> {
        return runCatching { readStaticValuesOfClass(descriptor) }
            .getOrDefault(emptyList())
    }

    private fun readStaticValuesOfClass(descriptor: String): List<DexStaticValue> {
        val defIndex = classDescriptors().indexOf(descriptor)
        if (defIndex < 0) return emptyList()
        val svOff = classDefStaticValuesOffsets[defIndex].toLong() and 0xFFFFFFFFL
        if (svOff == 0L) return emptyList()
        if (svOff < 0 || svOff >= fileLength) {
            throw DexParseException("static values offset out of bounds")
        }
        val staticFields =
            classDataParts(descriptor)?.fields?.filter { it.third } ?: emptyList()
        // The array is small (one value per static field); cap
        // the read so a corrupt offset cannot eat memory.
        val cap = minOf(fileLength - svOff, 65536L).toInt()
        val bytes = ByteArray(cap)
        raf.seek(svOff)
        raf.readFully(bytes)
        val cursor = ByteCursor(bytes)
        val size = cursor.uleb128()
        if (size < 0 || size > 10_000) {
            throw DexParseException("bad static values size")
        }
        val out = ArrayList<DexStaticValue>()
        val paired = minOf(size, staticFields.size)
        repeat(paired) { i ->
            val value = decodeEncodedValue(cursor)
            val fieldIdx = staticFields[i].first
            if (fieldIdx < 0 || fieldIdx >= fieldNameIndices.size) {
                throw DexParseException("field index out of range: $fieldIdx")
            }
            out.add(DexStaticValue(stringAt(fieldNameIndices[fieldIdx]), value))
        }
        // Values past the static field count have no field to pair
        // with; decode them so the cursor stays honest, then drop
        // them (a valid dex never has extras).
        repeat(size - paired) { decodeEncodedValue(cursor) }
        return out
    }

    private fun readAnnotationsOfClass(descriptor: String): DexClassAnnotations {
        val defIndex = classDescriptors().indexOf(descriptor)
        if (defIndex < 0) {
            return DexClassAnnotations(emptyList(), emptyMap(), emptyMap(), emptyMap())
        }
        val dirOff = classDefAnnotationsOffsets[defIndex].toLong() and 0xFFFFFFFFL
        if (dirOff == 0L) {
            return DexClassAnnotations(emptyList(), emptyMap(), emptyMap(), emptyMap())
        }
        if (dirOff < 0 || dirOff + 16 > fileLength) {
            throw DexParseException("annotations directory offset out of bounds")
        }
        raf.seek(dirOff)
        val classAnnotationsOff = readU32(raf).toLong() and 0xFFFFFFFFL
        val fieldsSize = readU32(raf)
        val methodsSize = readU32(raf)
        val parametersSize = readU32(raf)
        if (fieldsSize < 0 || fieldsSize > 10_000 ||
            methodsSize < 0 || methodsSize > 10_000 ||
            parametersSize < 0 || parametersSize > 10_000
        ) {
            throw DexParseException("bad annotations directory size")
        }
        // Read the whole directory first: readAnnotationSet seeks the
        // file around, so the sets are resolved only afterwards.
        // NOTE: the index here is a fixed 4-byte uint ABSOLUTE
        // index into field_ids/method_ids, NOT a delta and NOT
        // uleb128 (class_data uses uleb128 deltas; this table does
        // not). Reading it as a cumulative delta misattributes
        // every annotation past the first entry in a table.
        val fieldEntries = ArrayList<Pair<Int, Long>>()
        repeat(fieldsSize) {
            val fieldIdx = readU32(raf)
            val setOff = readU32(raf).toLong() and 0xFFFFFFFFL
            fieldEntries.add(Pair(fieldIdx, setOff))
        }
        val methodEntries = ArrayList<Pair<Int, Long>>()
        repeat(methodsSize) {
            val methodIdx = readU32(raf)
            val setOff = readU32(raf).toLong() and 0xFFFFFFFFL
            methodEntries.add(Pair(methodIdx, setOff))
        }
        // The parameter table follows the same shape as the field
        // and method tables: a fixed 4-byte uint absolute method
        // index plus an annotation_set_ref_list_off (NOT a delta,
        // NOT uleb128).
        val paramEntries = ArrayList<Pair<Int, Long>>()
        repeat(parametersSize) {
            val paramMethodIdx = readU32(raf)
            val refListOff = readU32(raf).toLong() and 0xFFFFFFFFL
            paramEntries.add(Pair(paramMethodIdx, refListOff))
        }
        val classAnnotations = if (classAnnotationsOff == 0L) {
            emptyList()
        } else {
            readAnnotationSet(classAnnotationsOff)
        }
        val fieldAnnotations = HashMap<Int, List<DexAnnotation>>()
        for ((idx, setOff) in fieldEntries) {
            if (setOff != 0L) fieldAnnotations[idx] = readAnnotationSet(setOff)
        }
        val methodAnnotations = HashMap<Int, List<DexAnnotation>>()
        for ((idx, setOff) in methodEntries) {
            if (setOff != 0L) methodAnnotations[idx] = readAnnotationSet(setOff)
        }
        val paramAnnotations = HashMap<Int, Map<Int, List<DexAnnotation>>>()
        for ((idx, refListOff) in paramEntries) {
            if (refListOff == 0L) continue
            val byParam = readAnnotationSetRefList(refListOff)
            if (byParam.isNotEmpty()) paramAnnotations[idx] = byParam
        }
        return DexClassAnnotations(
            classAnnotations, fieldAnnotations, methodAnnotations, paramAnnotations
        )
    }

    /**
     * One annotation_set_ref_list: a u32 parameter count, then one
     * u32 annotation_set_off per parameter (0 = no annotations on
     * that parameter). The parameter number is the position in the
     * list. Returns only the parameters that have annotations.
     */
    private fun readAnnotationSetRefList(off: Long): Map<Int, List<DexAnnotation>> {
        if (off <= 0 || off + 4 > fileLength) {
            throw DexParseException("annotation set ref list offset out of bounds")
        }
        raf.seek(off)
        val size = readU32(raf)
        if (size < 0 || size > 10_000 || off + 4 + size.toLong() * 4 > fileLength) {
            throw DexParseException("bad annotation set ref list size")
        }
        val setOffs = IntArray(size)
        for (i in 0 until size) setOffs[i] = readU32(raf)
        val result = HashMap<Int, List<DexAnnotation>>()
        for (i in setOffs.indices) {
            val setOff = setOffs[i].toLong() and 0xFFFFFFFFL
            if (setOff != 0L) result[i] = readAnnotationSet(setOff)
        }
        return result
    }

    /** (method_idx, access_flags, code_off) for one class, in dex order. */
    private fun methodEntriesOfClass(descriptor: String): List<Triple<Int, Int, Long>> {
        return classDataParts(descriptor)?.methods ?: emptyList()
    }

    /**
     * Read one method body (a code_item): registers, the instruction
     * stream, and the try ranges with their catch handlers.
     */
    fun readCode(codeOff: Long): DexCodeItem {
        if (codeOff <= 0 || codeOff + 16 > fileLength) {
            throw DexParseException("code offset out of bounds")
        }
        raf.seek(codeOff)
        val registers = readU16(raf)
        readU16(raf) // ins_size
        readU16(raf) // outs_size
        val triesSize = readU16(raf)
        val debugInfoOff = readU32(raf).toLong() and 0xFFFFFFFFL
        val insnsSize = readU32(raf)
        if (insnsSize < 0 || insnsSize > 1_000_000 ||
            codeOff + 16 + insnsSize.toLong() * 2 > fileLength
        ) {
            throw DexParseException("bad code size")
        }
        val insns = IntArray(insnsSize)
        for (i in 0 until insnsSize) insns[i] = readU16(raf)
        val tries = ArrayList<SmaliTry>()
        if (triesSize > 0) {
            var triesOff = codeOff + 16 + insnsSize.toLong() * 2
            if (triesOff % 4 != 0L) triesOff += 4 - (triesOff % 4)
            if (triesOff + triesSize.toLong() * 8 > fileLength) {
                throw DexParseException("try items run past end of file")
            }
            raf.seek(triesOff)
            val rawTries = ArrayList<Triple<Int, Int, Int>>()
            repeat(triesSize) {
                val start = readU32(raf)
                val count = readU16(raf)
                val handlerOff = readU16(raf)
                rawTries.add(Triple(start, count, handlerOff))
            }
            val handlersBase = triesOff + triesSize.toLong() * 8
            for ((start, count, handlerOff) in rawTries) {
                val handlers = readCatchHandlers(handlersBase + handlerOff)
                tries.add(SmaliTry(start, start + count, handlers))
            }
        }
        // Debug info is garnish: a broken debug_info_off must not take
        // the whole method down with it, so parse failures yield no
        // line numbers instead of an exception.
        val lineByPc = if (debugInfoOff == 0L) {
            emptyMap()
        } else {
            runCatching { debugLineMap(debugInfoOff, insnsSize) }
                .getOrDefault(emptyMap())
        }
        return DexCodeItem(registers, insns, tries, lineByPc)
    }

    /**
     * Source line per instruction address, from a method's debug_info.
     * Layout: line_start (uleb128), parameter count (uleb128), one
     * name index per parameter (uleb128), then debug opcodes until
     * 0x00: 0x01 advance address, 0x02 advance line, 0x03/0x04 start
     * local (skip 3/4 uleb128), 0x05/0x06 end/restart local (skip 1),
     * 0x07/0x08 prologue/epilogue (no payload), 0x09 set file (skip
     * 1), 0x0A-0xFF special opcode: address += (op-0x0A)/15 and line
     * += (op-0x0A)%15, and that (address, line) is a position. Each
     * instruction takes the last position at or before its address.
     */
    private fun debugLineMap(off: Long, insnsSize: Int): Map<Int, Int> {
        if (off <= 0 || off >= fileLength) return emptyMap()
        val cap = minOf(fileLength - off, 1_000_000L).toInt()
        val bytes = ByteArray(cap)
        raf.seek(off)
        raf.readFully(bytes)
        val cursor = ByteCursor(bytes)
        var line = cursor.uleb128()
        val paramCount = cursor.uleb128()
        if (paramCount < 0 || paramCount > 10_000) return emptyMap()
        repeat(paramCount) { cursor.uleb128() }
        val positions = ArrayList<Pair<Int, Int>>()
        var address = 0
        var steps = 0
        while (steps++ < 1_000_000) {
            val op = cursor.u8()
            when (op) {
                0x00 -> break
                0x01 -> address += cursor.uleb128()
                0x02 -> line += cursor.sleb128()
                0x03 -> {
                    cursor.uleb128()
                    cursor.uleb128()
                    cursor.uleb128()
                }
                0x04 -> {
                    cursor.uleb128()
                    cursor.uleb128()
                    cursor.uleb128()
                    cursor.uleb128()
                }
                0x05 -> cursor.uleb128()
                0x06 -> cursor.uleb128()
                0x07, 0x08 -> Unit
                0x09 -> cursor.uleb128()
                else -> {
                    val adj = op - 0x0A
                    address += adj / 15
                    line += adj % 15
                    positions.add(Pair(address, line))
                }
            }
        }
        val out = HashMap<Int, Int>()
        var posIdx = 0
        var current: Int? = null
        for (pc in 0 until insnsSize) {
            while (posIdx < positions.size && positions[posIdx].first <= pc) {
                current = positions[posIdx].second
                posIdx++
            }
            if (current != null) out[pc] = current
        }
        return out
    }

    /** One encoded catch handler: (type, address) pairs, then maybe a catch-all. */
    private fun readCatchHandlers(off: Long): List<SmaliCatch> {
        if (off < 0 || off >= fileLength) {
            throw DexParseException("catch handler offset out of bounds")
        }
        raf.seek(off)
        val size = readSleb128(raf)
        val pairs = if (size < 0) -size else size
        if (pairs < 0 || pairs > 10_000) {
            throw DexParseException("bad catch handler size")
        }
        val out = ArrayList<SmaliCatch>()
        repeat(pairs) {
            val typeIdx = readUleb128(raf)
            val addr = readUleb128(raf)
            out.add(SmaliCatch(typeDescriptor(typeIdx), addr))
        }
        if (size < 0) {
            val addr = readUleb128(raf)
            out.add(SmaliCatch(null, addr))
        }
        return out
    }

    private fun methodSig(methodIndex: Int): DexMethodSig {
        if (methodIndex < 0 || methodIndex >= methodCount) {
            throw DexParseException("method index out of range: $methodIndex")
        }
        val protoIdx = methodProtoIndices[methodIndex]
        // v0.1.97: proto_idx comes from the file unchecked — a
        // corrupt method record indexed the proto tables out of
        // range and threw ArrayIndexOutOfBoundsException.
        if (protoIdx < 0 || protoIdx >= protoCount) {
            throw DexParseException("method proto index out of range: $protoIdx")
        }
        val name = stringAt(methodNameIndices[methodIndex])
        val returnType = descriptorToJava(typeDescriptor(protoReturnTypeIndices[protoIdx]))
        val params = protoParams(protoIdx)
        return DexMethodSig(returnType, name, params)
    }

    private fun protoParams(protoIndex: Int): List<String> {
        val off = protoParamsOffsets[protoIndex].toLong() and 0xFFFFFFFFL
        if (off == 0L) return emptyList()
        if (off < 0 || off + 4 > fileLength) {
            throw DexParseException("type list offset out of bounds")
        }
        raf.seek(off)
        val size = readU32(raf)
        if (size < 0 || size > 10_000 || off + 4 + size.toLong() * 2 > fileLength) {
            throw DexParseException("bad type list size")
        }
        // Read every index first, then resolve them: resolving a type
        // seeks the file to the string table, which would move the
        // read position out from under this loop.
        val indices = IntArray(size)
        for (i in 0 until size) indices[i] = readU16(raf)
        return indices.map { descriptorToJava(typeDescriptor(it)) }
    }

    /** Proto params as raw descriptors, for smali signatures. */
    private fun protoParamsRaw(protoIndex: Int): List<String> {
        val off = protoParamsOffsets[protoIndex].toLong() and 0xFFFFFFFFL
        if (off == 0L) return emptyList()
        if (off < 0 || off + 4 > fileLength) {
            throw DexParseException("type list offset out of bounds")
        }
        raf.seek(off)
        val size = readU32(raf)
        if (size < 0 || size > 10_000 || off + 4 + size.toLong() * 2 > fileLength) {
            throw DexParseException("bad type list size")
        }
        val indices = IntArray(size)
        for (i in 0 until size) indices[i] = readU16(raf)
        return indices.map { typeDescriptor(it) }
    }

    override fun close() {
        try {
            raf.close()
        } catch (_: Exception) {
            // Closing a file that is already gone is not an error here.
        }
    }

    companion object {
        fun open(file: File): DexFile {
            val raf = RandomAccessFile(file, "r")
            try {
                return DexFile(raf)
            } catch (e: Exception) {
                try {
                    raf.close()
                } catch (_: Exception) {
                    // Ignore: the open already failed.
                }
                if (e is DexParseException) throw e
                throw DexParseException(e.message ?: "cannot read dex file")
            }
        }
    }
}

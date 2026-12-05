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

/** Read a little-endian u32 from the current file position. */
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
class DexFile private constructor(private val raf: RandomAccessFile) : AutoCloseable {

    val stringCount: Int
    val typeCount: Int
    val methodCount: Int
    val classCount: Int

    private val fileLength: Long
    private val stringOffsets: IntArray
    private val typeStringIndices: IntArray
    private val protoReturnTypeIndices: IntArray
    private val protoParamsOffsets: IntArray
    private val methodClassIndices: IntArray
    private val methodProtoIndices: IntArray
    private val methodNameIndices: IntArray
    private val classDefTypeIndices: IntArray
    private val classDefDataOffsets: IntArray

    private val stringCache = HashMap<Int, String>()
    private var classDescriptorsCache: List<String>? = null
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
        raf.seek(56)
        val stringIdsSize = readU32(raf)
        val stringIdsOff = readU32(raf).toLong() and 0xFFFFFFFFL
        val typeIdsSize = readU32(raf)
        val typeIdsOff = readU32(raf).toLong() and 0xFFFFFFFFL
        val protoIdsSize = readU32(raf)
        val protoIdsOff = readU32(raf).toLong() and 0xFFFFFFFFL
        raf.seek(88)
        val methodIdsSize = readU32(raf)
        val methodIdsOff = readU32(raf).toLong() and 0xFFFFFFFFL
        val classDefsSize = readU32(raf)
        val classDefsOff = readU32(raf).toLong() and 0xFFFFFFFFL

        stringCount = stringIdsSize
        typeCount = typeIdsSize
        methodCount = methodIdsSize
        classCount = classDefsSize

        checkTable(stringIdsOff, stringIdsSize, 4)
        checkTable(typeIdsOff, typeIdsSize, 4)
        checkTable(protoIdsOff, protoIdsSize, 12)
        checkTable(methodIdsOff, methodIdsSize, 8)
        checkTable(classDefsOff, classDefsSize, 32)

        stringOffsets = readU32Table(raf, stringIdsOff, stringIdsSize)
        typeStringIndices = readU32Table(raf, typeIdsOff, typeIdsSize)

        protoReturnTypeIndices = IntArray(protoIdsSize)
        protoParamsOffsets = IntArray(protoIdsSize)
        if (protoIdsSize > 0) {
            raf.seek(protoIdsOff)
            for (i in 0 until protoIdsSize) {
                readU32(raf) // shorty_idx, not needed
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

        classDefTypeIndices = IntArray(classDefsSize)
        classDefDataOffsets = IntArray(classDefsSize)
        if (classDefsSize > 0) {
            raf.seek(classDefsOff)
            for (i in 0 until classDefsSize) {
                classDefTypeIndices[i] = readU32(raf)
                readU32(raf) // access_flags
                readU32(raf) // superclass_idx
                readU32(raf) // interfaces_off
                readU32(raf) // source_file_idx
                readU32(raf) // annotations_off
                classDefDataOffsets[i] = readU32(raf)
                readU32(raf) // static_values_off
            }
        }
    }

    private fun checkTable(offset: Long, count: Int, recordSize: Int) {
        if (count < 0 || offset < 0 || offset + count.toLong() * recordSize > fileLength) {
            throw DexParseException("dex table out of bounds")
        }
    }

    /** Decode one string from the string table (cached). */
    fun stringAt(index: Int): String {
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

    /**
     * The methods of one class, in dex order (direct methods first,
     * then virtual methods). Only this class's class_data is read.
     */
    fun methodsOfClass(descriptor: String): List<DexMethodSig> {
        val defIndex = classDescriptors().indexOf(descriptor)
        if (defIndex < 0) return emptyList()
        val dataOff = classDefDataOffsets[defIndex].toLong() and 0xFFFFFFFFL
        if (dataOff == 0L) return emptyList()
        if (dataOff < 0 || dataOff >= fileLength) {
            throw DexParseException("class data offset out of bounds")
        }
        raf.seek(dataOff)
        val staticFields = readUleb128(raf)
        val instanceFields = readUleb128(raf)
        val directMethods = readUleb128(raf)
        val virtualMethods = readUleb128(raf)
        // Skip fields: field_idx_diff + access_flags each.
        repeat(staticFields + instanceFields) {
            readUleb128(raf)
            readUleb128(raf)
        }
        val methodIndices = ArrayList<Int>(directMethods + virtualMethods)
        var methodIdx = 0
        repeat(directMethods) {
            methodIdx += readUleb128(raf)
            readUleb128(raf) // access_flags
            readUleb128(raf) // code_off
            methodIndices.add(methodIdx)
        }
        methodIdx = 0
        repeat(virtualMethods) {
            methodIdx += readUleb128(raf)
            readUleb128(raf) // access_flags
            readUleb128(raf) // code_off
            methodIndices.add(methodIdx)
        }
        return methodIndices.map { idx -> methodSig(idx) }
    }

    private fun methodSig(methodIndex: Int): DexMethodSig {
        if (methodIndex < 0 || methodIndex >= methodCount) {
            throw DexParseException("method index out of range: $methodIndex")
        }
        val protoIdx = methodProtoIndices[methodIndex]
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

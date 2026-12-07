package com.tuxunmanager.android

import java.io.ByteArrayOutputStream
import java.io.File
import java.io.RandomAccessFile

class ArscParseException(message: String) : Exception(message)

data class ArscPackageInfo(val id: Int, val name: String)

/** One string value found in a type chunk. [keyName] is null for pool
 *  strings no entry points at; [valueIndex] is an index into the
 *  global string pool and is only decoded when the UI asks for it. */
data class ArscEntryRef(val keyName: String?, val valueIndex: Int)

/** A group of string values sharing one resource type ("string",
 *  "drawable", ...). The last group may be the unreferenced pool
 *  strings, marked by [isOther]: those rows have no key name. */
data class ArscGroup(
    val name: String,
    val isOther: Boolean,
    val entries: List<ArscEntryRef>
)

data class ArscStringRow(val key: String?, val value: String, val valueIndex: Int)

/** Where one pool string lives in the file, for in-place editing
 *  (v0.1.7). [dataPos] is the absolute offset of the length prefix;
 *  [firstLengthWidth]/[secondLengthWidth] are the widths, in bytes,
 *  of the length fields as written in the file (UTF-8 has two: the
 *  UTF-16 length, then the byte length; UTF-16 has one, 2 or 4
 *  bytes). A rewrite must keep both widths. */
data class ArscPoolStringInfo(
    val index: Int,
    val isUtf8: Boolean,
    val oldCharLength: Int,
    val oldByteLength: Int,
    val dataPos: Long,
    val firstLengthWidth: Int,
    val secondLengthWidth: Int,
    val value: String
)

/** Little-endian readers. Names are prefixed on purpose: DexParser.kt
 *  defines same-shaped private helpers, and a slip of the `private`
 *  keyword would collide across files in one package. */
private fun arscReadU8(raf: RandomAccessFile): Int {
    val b = raf.read()
    if (b < 0) throw ArscParseException("unexpected end of file")
    return b
}

private fun arscReadU16(raf: RandomAccessFile): Int {
    val b0 = raf.read()
    val b1 = raf.read()
    if (b0 < 0 || b1 < 0) throw ArscParseException("unexpected end of file")
    return b0 or (b1 shl 8)
}

private fun arscReadU32(raf: RandomAccessFile): Int {
    val b0 = raf.read()
    val b1 = raf.read()
    val b2 = raf.read()
    val b3 = raf.read()
    if (b0 < 0 || b1 < 0 || b2 < 0 || b3 < 0) {
        throw ArscParseException("unexpected end of file")
    }
    return b0 or (b1 shl 8) or (b2 shl 16) or (b3 shl 24)
}

private fun arscReadU32Table(raf: RandomAccessFile, offset: Long, count: Int): IntArray {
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
 * Decode MUTF-8 bytes (the string-pool encoding). It is UTF-8 except
 * that U+0000 is written as the two bytes 0xC0 0x80, which a plain
 * UTF-8 decoder would reject as overlong.
 */
private fun arscDecodeMutf8(bytes: ByteArray, length: Int): String {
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
                if (i + 1 >= length) throw ArscParseException("truncated MUTF-8")
                val b1 = bytes[i + 1].toInt() and 0xFF
                sb.append(((b0 and 0x1F) shl 6 or (b1 and 0x3F)).toChar())
                i += 2
            }
            b0 and 0xF0 == 0xE0 -> {
                if (i + 2 >= length) throw ArscParseException("truncated MUTF-8")
                val b1 = bytes[i + 1].toInt() and 0xFF
                val b2 = bytes[i + 2].toInt() and 0xFF
                sb.append(
                    ((b0 and 0x0F) shl 12 or ((b1 and 0x3F) shl 6) or (b2 and 0x3F)).toChar()
                )
                i += 3
            }
            else -> throw ArscParseException("bad MUTF-8 byte")
        }
    }
    return sb.toString()
}

/**
 * One ResStringPool chunk. Opening only reads the header and the
 * offsets table; strings are decoded on demand and cached, so a
 * pool with tens of thousands of strings stays cheap to open.
 */
private class ArscStringPool(
    private val raf: RandomAccessFile,
    private val chunkStart: Long,
    private val fileLength: Long
) {
    val count: Int
    val isUtf8: Boolean

    private val offsets: IntArray
    private val stringsStart: Long
    private val cache = HashMap<Int, String>()

    init {
        raf.seek(chunkStart)
        val type = arscReadU16(raf)
        if (type != 0x0001) throw ArscParseException("expected string pool chunk")
        arscReadU16(raf) // headerSize
        val size = arscReadU32(raf).toLong() and 0xFFFFFFFFL
        if (size < 28 || chunkStart + size > fileLength) {
            throw ArscParseException("string pool chunk out of bounds")
        }
        count = arscReadU32(raf)
        arscReadU32(raf) // styleCount, not needed
        val flags = arscReadU32(raf)
        isUtf8 = flags and 0x100 != 0
        stringsStart = arscReadU32(raf).toLong() and 0xFFFFFFFFL
        arscReadU32(raf) // stylesStart, not needed
        if (count < 0 || count > 1_000_000) {
            throw ArscParseException("bad string pool count: $count")
        }
        val offsetsOff = chunkStart + 28
        if (offsetsOff + count.toLong() * 4 > fileLength) {
            throw ArscParseException("string pool offsets out of bounds")
        }
        offsets = arscReadU32Table(raf, offsetsOff, count)
        // The offsets table lives inside the chunk; the string data
        // starts at stringsStart, also inside the chunk.
        if (stringsStart < 28 || chunkStart + stringsStart > chunkStart + size) {
            throw ArscParseException("bad stringsStart in string pool")
        }
    }

    /** Decode one string from the pool (cached). */
    fun stringAt(index: Int): String {
        if (index < 0 || index >= count) {
            throw ArscParseException("string index out of range: $index")
        }
        cache[index]?.let { return it }
        val off = offsets[index].toLong() and 0xFFFFFFFFL
        // Pool offsets are relative to the string data area
        // (stringsStart), not to the chunk start — v0.1.6 fix: the old
        // code read chunkStart + off and decoded garbage on real tables.
        val pos = chunkStart + stringsStart + off
        if (pos < chunkStart || pos >= fileLength) {
            throw ArscParseException("string offset out of bounds")
        }
        raf.seek(pos)
        val decoded = if (isUtf8) {
            // Two lengths: utf16 length, then utf8 byte length.
            // Each is one byte, or two bytes when the high bit is set.
            arscReadUtf8Length(raf)
            val byteLen = arscReadUtf8Length(raf)
            // The length check counts from the data start (where the
            // file pointer is now), not from the length prefix: a
            // length that exactly reaches the end of file would
            // otherwise pass the check and die in readFully with a
            // raw EOFException (v0.1.96 probe).
            if (byteLen < 0 || byteLen > 1_000_000 ||
                raf.filePointer + byteLen > fileLength
            ) {
                throw ArscParseException("utf8 string length out of bounds")
            }
            val bytes = ByteArray(byteLen)
            raf.readFully(bytes)
            arscDecodeMutf8(bytes, byteLen)
        } else {
            val len = arscReadUtf16Length(raf)
            // Same rule as the UTF-8 branch above: count from the
            // data start, not from the length prefix (v0.1.96 probe).
            if (len < 0 || len > 1_000_000 ||
                raf.filePointer + len.toLong() * 2 > fileLength
            ) {
                throw ArscParseException("utf16 string length out of bounds")
            }
            val bytes = ByteArray(len * 2)
            raf.readFully(bytes)
            String(bytes, Charsets.UTF_16LE)
        }
        cache[index] = decoded
        return decoded
    }

    private fun arscReadUtf8Length(raf: RandomAccessFile): Int {
        val b0 = arscReadU8(raf)
        return if (b0 and 0x80 != 0) {
            val b1 = arscReadU8(raf)
            ((b0 and 0x7F) shl 8) or b1
        } else {
            b0
        }
    }

    private fun arscReadUtf16Length(raf: RandomAccessFile): Int {
        val first = arscReadU16(raf)
        return if (first and 0x8000 != 0) {
            val second = arscReadU16(raf)
            ((first and 0x7FFF) shl 16) or second
        } else {
            first
        }
    }

    /** Locate one pool string for in-place editing (v0.1.7): where its
     *  length prefix sits, how long the old value is, and how wide
     *  the length fields are written. Does not change the file. */
    fun infoAt(index: Int): ArscPoolStringInfo {
        if (index < 0 || index >= count) {
            throw ArscParseException("string index out of range: $index")
        }
        val off = offsets[index].toLong() and 0xFFFFFFFFL
        // Pool offsets are relative to the string data area
        // (stringsStart), not to the chunk start (v0.1.6 fix).
        val pos = chunkStart + stringsStart + off
        if (pos < chunkStart || pos >= fileLength) {
            throw ArscParseException("string offset out of bounds")
        }
        raf.seek(pos)
        return if (isUtf8) {
            val firstStart = raf.filePointer
            val charLen = arscReadUtf8Length(raf)
            val firstWidth = (raf.filePointer - firstStart).toInt()
            val secondStart = raf.filePointer
            val byteLen = arscReadUtf8Length(raf)
            val secondWidth = (raf.filePointer - secondStart).toInt()
            ArscPoolStringInfo(
                index, true, charLen, byteLen, pos,
                firstWidth, secondWidth, stringAt(index)
            )
        } else {
            val start = raf.filePointer
            val charLen = arscReadUtf16Length(raf)
            val width = (raf.filePointer - start).toInt()
            ArscPoolStringInfo(
                index, false, charLen, charLen * 2, pos,
                width, 0, stringAt(index)
            )
        }
    }
}

private const val CHUNK_TABLE = 0x0002
private const val CHUNK_PACKAGE = 0x0200
private const val CHUNK_TYPE_SPEC = 0x0202
private const val CHUNK_TYPE = 0x0201

private const val ENTRY_FLAG_COMPLEX = 0x0001
private const val VALUE_TYPE_STRING = 0x03

/**
 * A parsed resources.arsc file. Open with [open] and close it when done.
 *
 * Lazy by design: opening reads the chunk headers, the string-pool
 * offsets and walks the type chunks to collect (type, key, value-index)
 * references. String values are only decoded when the UI asks for a
 * page or a search result, so opening a big table stays cheap. The
 * file itself is never read fully into memory.
 *
 * Scope of this version: only string values are listed. Complex
 * entries (styles) are skipped, and non-string values are not shown.
 */
class ArscFile private constructor(private val raf: RandomAccessFile) : AutoCloseable {

    val packages: List<ArscPackageInfo>
    val stringPoolCount: Int
    val stringEntryCount: Int
    /** Absolute file offset of the global string pool chunk, for
     *  pool rebuilds (v0.1.14): the pool follows the table header. */
    val poolChunkStart: Int

    private val fileLength: Long
    private val globalPool: ArscStringPool
    private val groupsCache: List<ArscGroup>
    /** String values by resource id (v0.1.35): the id is
     *  (package id << 24) | (type id << 16) | entry index, all read
     *  out of the table, never assumed. Only string-typed values
     *  are recorded, first config wins — the same rule as the
     *  (type, key) dedup below. */
    private val resIdToValueIndex = HashMap<Int, Int>()

    init {
        fileLength = raf.length()
        if (fileLength < 12) throw ArscParseException("file too small to be a resources table")
        raf.seek(0)
        val topType = arscReadU16(raf)
        if (topType != CHUNK_TABLE) throw ArscParseException("not a resources table")
        val topHeaderSize = arscReadU16(raf)
        poolChunkStart = topHeaderSize
        val topSize = arscReadU32(raf).toLong() and 0xFFFFFFFFL
        if (topHeaderSize < 12 || topSize < 12 || topSize > fileLength) {
            throw ArscParseException("bad resources table header")
        }
        arscReadU32(raf) // packageCount, not relied on
        val tableEnd = topSize

        // The global string pool follows the table header.
        var pos = topHeaderSize.toLong()
        if (pos + 8 > tableEnd) throw ArscParseException("table ends before string pool")
        globalPool = ArscStringPool(raf, pos, fileLength)
        stringPoolCount = globalPool.count
        pos += arscChunkSizeAt(pos)

        val foundPackages = ArrayList<ArscPackageInfo>()
        val byType = LinkedHashMap<String, ArrayList<ArscEntryRef>>()
        val seenKeys = HashSet<Pair<String, String>>()
        val referencedValues = HashSet<Int>()
        var typedCount = 0

        while (pos + 8 <= tableEnd) {
            val chunkType = arscChunkTypeAt(pos)
            val chunkSize = arscChunkSizeAt(pos)
            if (chunkSize < 8 || pos + chunkSize > tableEnd) {
                throw ArscParseException("chunk out of bounds")
            }
            if (chunkType == CHUNK_PACKAGE) {
                parsePackage(
                    pos, pos + chunkSize,
                    foundPackages, byType, seenKeys, referencedValues
                ) { typedCount += 1 }
            }
            pos += chunkSize
        }

        packages = foundPackages
        stringEntryCount = typedCount

        // Groups: one per type, in first-seen order, then the pool
        // strings no entry pointed at, as their own group.
        val groups = ArrayList<ArscGroup>()
        for ((typeName, refs) in byType) {
            groups.add(ArscGroup(typeName, false, refs))
        }
        val unreferenced = ArrayList<ArscEntryRef>()
        for (i in 0 until globalPool.count) {
            if (i !in referencedValues) unreferenced.add(ArscEntryRef(null, i))
        }
        if (unreferenced.isNotEmpty()) {
            groups.add(ArscGroup("", true, unreferenced))
        }
        groupsCache = groups
    }

    private fun arscChunkTypeAt(pos: Long): Int {
        raf.seek(pos)
        return arscReadU16(raf)
    }

    private fun arscChunkSizeAt(pos: Long): Long {
        raf.seek(pos + 4)
        return arscReadU32(raf).toLong() and 0xFFFFFFFFL
    }

    private fun parsePackage(
        pkgStart: Long,
        pkgEnd: Long,
        foundPackages: MutableList<ArscPackageInfo>,
        byType: LinkedHashMap<String, ArrayList<ArscEntryRef>>,
        seenKeys: HashSet<Pair<String, String>>,
        referencedValues: HashSet<Int>,
        onTypedEntry: () -> Unit
    ) {
        if (pkgEnd - pkgStart < 288) throw ArscParseException("package chunk too small")
        raf.seek(pkgStart + 8)
        val pkgId = arscReadU32(raf)
        // Package name: 128 UTF-16 code units, NUL-terminated.
        val nameBytes = ByteArray(256)
        raf.readFully(nameBytes)
        var nameLen = 0
        while (nameLen < 128) {
            val unit = (nameBytes[nameLen * 2].toInt() and 0xFF) or
                ((nameBytes[nameLen * 2 + 1].toInt() and 0xFF) shl 8)
            if (unit == 0) break
            nameLen++
        }
        val pkgName = String(nameBytes, 0, nameLen * 2, Charsets.UTF_16LE)
        val typeStringsOff = arscReadU32(raf).toLong() and 0xFFFFFFFFL
        arscReadU32(raf) // lastPublicType
        val keyStringsOff = arscReadU32(raf).toLong() and 0xFFFFFFFFL
        arscReadU32(raf) // lastPublicKey
        arscReadU32(raf) // typeIdOffset
        foundPackages.add(ArscPackageInfo(pkgId, pkgName))

        val typePoolStart = pkgStart + typeStringsOff
        val keyPoolStart = pkgStart + keyStringsOff
        if (typePoolStart + 8 > pkgEnd || keyPoolStart + 8 > pkgEnd) {
            throw ArscParseException("package string pools out of bounds")
        }
        val typePool = ArscStringPool(raf, typePoolStart, fileLength)
        val keyPool = ArscStringPool(raf, keyPoolStart, fileLength)

        // Sub-chunks start after the 288-byte package header.
        var pos = pkgStart + 288
        while (pos + 8 <= pkgEnd) {
            val chunkType = arscChunkTypeAt(pos)
            val chunkSize = arscChunkSizeAt(pos)
            if (chunkSize < 8 || pos + chunkSize > pkgEnd) {
                throw ArscParseException("package sub-chunk out of bounds")
            }
            if (chunkType == CHUNK_TYPE) {
                parseTypeChunk(
                    pos, pos + chunkSize, pkgId,
                    typePool, keyPool, byType, seenKeys, referencedValues, onTypedEntry
                )
            }
            // typeSpec (0x0202) and anything else: skip.
            pos += chunkSize
        }
    }

    private fun parseTypeChunk(
        chunkStart: Long,
        chunkEnd: Long,
        pkgId: Int,
        typePool: ArscStringPool,
        keyPool: ArscStringPool,
        byType: LinkedHashMap<String, ArrayList<ArscEntryRef>>,
        seenKeys: HashSet<Pair<String, String>>,
        referencedValues: HashSet<Int>,
        onTypedEntry: () -> Unit
    ) {
        if (chunkEnd - chunkStart < 20) throw ArscParseException("type chunk too small")
        raf.seek(chunkStart + 2)
        val typeHeaderSize = arscReadU16(raf)
        raf.seek(chunkStart + 8)
        val typeId = arscReadU8(raf)
        arscReadU8(raf) // flags
        arscReadU16(raf) // reserved
        val entryCount = arscReadU32(raf)
        val entriesStart = arscReadU32(raf).toLong() and 0xFFFFFFFFL
        if (entryCount < 0 || entryCount > 1_000_000) {
            throw ArscParseException("bad type entry count: $entryCount")
        }
        // Real (aapt/aapt2) tables, v0.1.6 fix: the entry-offsets array
        // follows the config, at chunkStart + headerSize, and
        // entriesStart points past it to the entry data. Entry offsets
        // are relative to entriesStart. The old code read the offsets
        // at entriesStart, which only matches synthetic tables written
        // the same wrong way — on real tables it threw "type entries
        // table out of bounds" (verified on this app's own v0.1.5 APK).
        if (typeHeaderSize < 20) throw ArscParseException("bad type header size")
        val tableStart = chunkStart + typeHeaderSize
        val entriesBase = chunkStart + entriesStart
        if (tableStart + entryCount.toLong() * 4 > entriesBase || entriesBase > chunkEnd) {
            throw ArscParseException("type entries table out of bounds")
        }
        if (typeId < 1 || typeId > typePool.count) return
        val typeName = try {
            typePool.stringAt(typeId - 1)
        } catch (_: Exception) {
            return
        }
        val offsets = arscReadU32Table(raf, tableStart, entryCount)
        for (i in 0 until entryCount) {
            val entryOff = offsets[i].toLong() and 0xFFFFFFFFL
            if (entryOff == 0xFFFFFFFFL) continue
            val entryPos = entriesBase + entryOff
            if (entryPos + 16 > chunkEnd) continue
            raf.seek(entryPos)
            val entrySize = arscReadU16(raf)
            val entryFlags = arscReadU16(raf)
            val keyIndex = arscReadU32(raf)
            if (entrySize < 8) continue
            if (entryFlags and ENTRY_FLAG_COMPLEX != 0) continue
            // Simple entry: Res_value follows the 8-byte entry header.
            if (entryPos + 16 > chunkEnd) continue
            raf.seek(entryPos + 8)
            val valueSize = arscReadU16(raf)
            arscReadU8(raf) // res0
            val dataType = arscReadU8(raf)
            val data = arscReadU32(raf)
            if (valueSize < 8 || dataType != VALUE_TYPE_STRING) continue
            if (data < 0 || data >= globalPool.count) continue
            // The resource id of this entry: package id, type id
            // and the entry's own index in this chunk's offset
            // table — not the key index, not the pool index.
            // Recorded before the (type, key) dedup below, so the
            // first config's value wins even when the key is
            // already known from another config.
            val resId = (pkgId shl 24) or (typeId shl 16) or i
            resIdToValueIndex.putIfAbsent(resId, data)
            val keyName = try {
                keyPool.stringAt(keyIndex)
            } catch (_: Exception) {
                continue
            }
            // Same (type, key) in another config: keep the first value.
            if (!seenKeys.add(typeName to keyName)) continue
            byType.getOrPut(typeName) { ArrayList() }
                .add(ArscEntryRef(keyName, data))
            referencedValues.add(data)
            onTypedEntry()
        }
    }

    /** The string value behind one resource id (0xPPTTEEEE), or
     *  null when the id has no string entry — a non-string value
     *  (integer, color, xml, ...) or an id the table never
     *  defines. Never throws: a bad pool index reads as "no
     *  value", the same as a missing one. */
    fun resolveReference(resId: Int): String? {
        val index = resIdToValueIndex[resId] ?: return null
        return try {
            globalPool.stringAt(index)
        } catch (_: Exception) {
            null
        }
    }

    /** Groups in first-seen order, with the unreferenced group last. */
    fun groups(): List<ArscGroup> = groupsCache

    /** Where one pool string lives in the file, for in-place editing. */
    fun poolStringInfo(index: Int): ArscPoolStringInfo = globalPool.infoAt(index)

    /** Decode one pool string by index (v0.1.70: batch edit
     *  snapshots the selected rows without decoding the whole
     *  pool). Throws when the index is out of range. */
    fun poolString(index: Int): String = globalPool.stringAt(index)

    /** One page of rows from a group, values decoded on demand. */
    fun entriesInGroup(group: ArscGroup, offset: Int, limit: Int): List<ArscStringRow> {
        if (offset < 0 || limit <= 0) return emptyList()
        if (offset >= group.entries.size) return emptyList()
        val end = minOf(offset + limit, group.entries.size)
        return group.entries.subList(offset, end).map { ref ->
            ArscStringRow(ref.keyName, globalPool.stringAt(ref.valueIndex), ref.valueIndex)
        }
    }

    /** Rows whose key or value contains [query] (case-insensitive), at most [limit]. */
    fun searchEntries(query: String, limit: Int): List<ArscStringRow> {
        val q = query.lowercase()
        val out = ArrayList<ArscStringRow>()
        for (group in groupsCache) {
            for (ref in group.entries) {
                val value = globalPool.stringAt(ref.valueIndex)
                val key = ref.keyName
                if ((key != null && key.lowercase().contains(q)) ||
                    value.lowercase().contains(q)
                ) {
                    out.add(ArscStringRow(key, value, ref.valueIndex))
                    if (out.size >= limit) return out
                }
            }
        }
        return out
    }

    override fun close() {
        try {
            raf.close()
        } catch (_: Exception) {
            // Closing a file that is already gone is not an error here.
        }
    }

    companion object {
        fun open(file: File): ArscFile {
            val raf = RandomAccessFile(file, "r")
            try {
                return ArscFile(raf)
            } catch (e: Exception) {
                try {
                    raf.close()
                } catch (_: Exception) {
                    // Ignore: the open already failed.
                }
                if (e is ArscParseException) throw e
                throw ArscParseException(e.message ?: "cannot read resources table")
            }
        }
    }
}

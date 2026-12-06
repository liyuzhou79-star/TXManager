package com.tuxunmanager.android

import java.io.ByteArrayOutputStream
import java.io.File
import java.security.MessageDigest
import java.util.zip.Adler32

// Edit one string constant inside a dex file (v0.1.39: the first
// dex edit; the arsc and Manifest edit chains were already done).
// A string_data item is a uleb128 UTF-16 length, MUTF-8 bytes and a
// NUL terminator. A shorter new value is rewritten in place; a
// longer one rebuilds the whole string_ids region (same idea as the
// v0.1.14 arsc pool rebuild) and shifts every stored offset that
// points past the region. Method bodies are never touched. Pure
// Kotlin, no third-party libraries.

/** Any edit that cannot be done safely. The file is left untouched. */
open class DexEditException(message: String) : Exception(message)

/** What the edit page shows about one pool string: the old value in
 *  characters and in MUTF-8 bytes, and the old item's total byte span
 *  (length header + payload + NUL). The new value fits in place
 *  exactly when dexNewStringTotalBytes(new) <= oldSpan. */
data class DexStringInfo(
    val oldCharLength: Int,
    val oldByteLength: Int,
    val oldSpan: Int
)

/** One string_data item: its file offset, its total byte span, and
 *  its decoded value. */
private data class DexStringItem(
    val offset: Int,
    val span: Int,
    val value: String
)

private class DexHeader(
    val fileSize: Int,
    val stringIdsSize: Int,
    val stringIdsOff: Int,
    val typeIdsSize: Int,
    val typeIdsOff: Int,
    val protoIdsSize: Int,
    val protoIdsOff: Int,
    val fieldIdsSize: Int,
    val fieldIdsOff: Int,
    val methodIdsSize: Int,
    val methodIdsOff: Int,
    val classDefsSize: Int,
    val classDefsOff: Int,
    val dataSize: Int,
    val dataOff: Int,
    val mapOff: Int,
    val linkOff: Int
)

// ------------------------------------------------------------------
// Little-endian reads and writes on a byte array. Every read bounds
// checks: a corrupt file throws DexEditException, never an
// ArrayIndexOutOfBoundsException.
// ------------------------------------------------------------------

private fun dexReadU32(bytes: ByteArray, off: Int): Int {
    if (off < 0 || off + 4 > bytes.size) {
        throw DexEditException("dex offset out of bounds: $off")
    }
    return (bytes[off].toInt() and 0xFF) or
        ((bytes[off + 1].toInt() and 0xFF) shl 8) or
        ((bytes[off + 2].toInt() and 0xFF) shl 16) or
        ((bytes[off + 3].toInt() and 0xFF) shl 24)
}

private fun dexWriteU32(bytes: ByteArray, off: Int, value: Int) {
    if (off < 0 || off + 4 > bytes.size) {
        throw DexEditException("dex offset out of bounds: $off")
    }
    bytes[off] = (value and 0xFF).toByte()
    bytes[off + 1] = ((value ushr 8) and 0xFF).toByte()
    bytes[off + 2] = ((value ushr 16) and 0xFF).toByte()
    bytes[off + 3] = ((value ushr 24) and 0xFF).toByte()
}

private fun dexUleb128Size(value: Int): Int {
    var v = value
    var n = 1
    while (v ushr 7 != 0) {
        v = v ushr 7
        n++
    }
    return n
}

/** Read one uleb128 at [pos]; returns the value and the position
 *  just past it. Values above Int.MAX_VALUE are corrupt for a dex
 *  file and throw. */
private fun dexReadUleb128(bytes: ByteArray, pos: Int): Pair<Int, Int> {
    var result = 0L
    var shift = 0
    var p = pos
    while (true) {
        if (p >= bytes.size) {
            throw DexEditException("uleb128 runs past end of file")
        }
        val b = bytes[p].toInt() and 0xFF
        p++
        result = result or ((b and 0x7F).toLong() shl shift)
        if (b and 0x80 == 0) break
        shift += 7
        if (shift >= 35) throw DexEditException("uleb128 too long")
    }
    if (result > Int.MAX_VALUE) {
        throw DexEditException("uleb128 value too large")
    }
    return result.toInt() to p
}

/** Write a minimal uleb128 at [pos]; returns the position just past
 *  it. The caller must have checked the width fits. */
private fun dexWriteUleb128(bytes: ByteArray, pos: Int, value: Int): Int {
    var v = value
    var p = pos
    while (true) {
        if (p >= bytes.size) {
            throw DexEditException("uleb128 write past end of file")
        }
        if (v and 0x7F.inv() == 0) {
            bytes[p] = v.toByte()
            return p + 1
        }
        bytes[p] = ((v and 0x7F) or 0x80).toByte()
        v = v ushr 7
        p++
    }
}

// ------------------------------------------------------------------
// MUTF-8. The encoder is shared with the arsc pool (same encoding);
// the decoder here counts UTF-16 code units, one per decoded char:
// a character outside the BMP arrives as two 3-byte surrogates,
// never as one 4-byte sequence, and U+0000 arrives as 0xC0 0x80.
// Returns the string and the payload bytes consumed (not counting
// the NUL terminator).
// ------------------------------------------------------------------

fun dexDecodeMutf8(bytes: ByteArray, offset: Int, utf16Length: Int): Pair<String, Int> {
    val sb = StringBuilder(utf16Length)
    var p = offset
    var units = 0
    while (units < utf16Length) {
        if (p >= bytes.size) {
            throw DexEditException("string runs past end of file")
        }
        val b = bytes[p].toInt() and 0xFF
        when {
            b == 0 -> throw DexEditException("string ends early")
            b < 0x80 -> {
                sb.append(b.toChar())
                p += 1
            }
            b and 0xE0 == 0xC0 -> {
                if (p + 1 >= bytes.size) {
                    throw DexEditException("string runs past end of file")
                }
                val b2 = bytes[p + 1].toInt() and 0xFF
                if (b2 and 0xC0 != 0x80) {
                    throw DexEditException("bad MUTF-8 continuation byte")
                }
                sb.append(((b and 0x1F) shl 6 or (b2 and 0x3F)).toChar())
                p += 2
            }
            b and 0xF0 == 0xE0 -> {
                if (p + 2 >= bytes.size) {
                    throw DexEditException("string runs past end of file")
                }
                val b2 = bytes[p + 1].toInt() and 0xFF
                val b3 = bytes[p + 2].toInt() and 0xFF
                if (b2 and 0xC0 != 0x80 || b3 and 0xC0 != 0x80) {
                    throw DexEditException("bad MUTF-8 continuation byte")
                }
                sb.append(
                    ((b and 0x0F) shl 12 or ((b2 and 0x3F) shl 6) or (b3 and 0x3F)).toChar()
                )
                p += 3
            }
            else -> throw DexEditException("bad MUTF-8 start byte")
        }
        units++
    }
    return sb.toString() to (p - offset)
}

/** Total bytes a new string_data item for [newValue] would take:
 *  length header + MUTF-8 payload + NUL. */
fun dexNewStringTotalBytes(newValue: String): Int =
    dexUleb128Size(newValue.length) + arscEncodeMutf8(newValue).size + 1

// ------------------------------------------------------------------
// Header and string table
// ------------------------------------------------------------------

private fun dexReadHeader(bytes: ByteArray): DexHeader {
    if (bytes.size < 112) {
        throw DexEditException("file too small for a dex header")
    }
    if (bytes[0] != 'd'.code.toByte() || bytes[1] != 'e'.code.toByte() ||
        bytes[2] != 'x'.code.toByte() || bytes[3] != '\n'.code.toByte()
    ) {
        throw DexEditException("not a dex file")
    }
    fun u32(off: Int): Long = dexReadU32(bytes, off).toLong() and 0xFFFFFFFFL
    val fileSize = u32(32)
    if (fileSize != bytes.size.toLong()) {
        throw DexEditException("dex file size mismatch")
    }
    fun count(off: Int): Int {
        val v = u32(off)
        if (v > 10_000_000L) throw DexEditException("dex table count too large")
        return v.toInt()
    }
    fun tableOff(off: Int, countValue: Int, recordSize: Int): Int {
        val v = u32(off)
        if (v > bytes.size.toLong() ||
            v + countValue.toLong() * recordSize > bytes.size.toLong()
        ) {
            throw DexEditException("dex table out of bounds")
        }
        return v.toInt()
    }
    val stringIdsSize = count(56)
    val stringIdsOff = tableOff(60, stringIdsSize, 4)
    val typeIdsSize = count(64)
    val typeIdsOff = tableOff(68, typeIdsSize, 4)
    val protoIdsSize = count(72)
    val protoIdsOff = tableOff(76, protoIdsSize, 12)
    val fieldIdsSize = count(80)
    val fieldIdsOff = tableOff(84, fieldIdsSize, 8)
    val methodIdsSize = count(88)
    val methodIdsOff = tableOff(92, methodIdsSize, 8)
    val classDefsSize = count(96)
    val classDefsOff = tableOff(100, classDefsSize, 32)
    val dataSize = u32(104)
    val dataOff = u32(108)
    if (dataOff > bytes.size.toLong() ||
        dataOff + dataSize > bytes.size.toLong()
    ) {
        throw DexEditException("dex data section out of bounds")
    }
    val mapOff = u32(52)
    if (mapOff != 0L && mapOff >= bytes.size.toLong()) {
        throw DexEditException("dex map offset out of bounds")
    }
    val linkOff = u32(48)
    if (linkOff != 0L && linkOff >= bytes.size.toLong()) {
        throw DexEditException("dex link offset out of bounds")
    }
    return DexHeader(
        fileSize = bytes.size,
        stringIdsSize = stringIdsSize,
        stringIdsOff = stringIdsOff,
        typeIdsSize = typeIdsSize,
        typeIdsOff = typeIdsOff,
        protoIdsSize = protoIdsSize,
        protoIdsOff = protoIdsOff,
        fieldIdsSize = fieldIdsSize,
        fieldIdsOff = fieldIdsOff,
        methodIdsSize = methodIdsSize,
        methodIdsOff = methodIdsOff,
        classDefsSize = classDefsSize,
        classDefsOff = classDefsOff,
        dataSize = dataSize.toInt(),
        dataOff = dataOff.toInt(),
        mapOff = mapOff.toInt(),
        linkOff = linkOff.toInt()
    )
}

private fun dexReadStringItem(bytes: ByteArray, offset: Int): DexStringItem {
    if (offset < 0 || offset >= bytes.size) {
        throw DexEditException("string offset out of bounds: $offset")
    }
    val (utf16Length, p) = dexReadUleb128(bytes, offset)
    val (value, consumed) = dexDecodeMutf8(bytes, p, utf16Length)
    val end = p + consumed
    if (end >= bytes.size || bytes[end] != 0.toByte()) {
        throw DexEditException("string missing NUL terminator")
    }
    return DexStringItem(offset, end + 1 - offset, value)
}

private fun dexReadStringItems(bytes: ByteArray, header: DexHeader): List<DexStringItem> {
    val items = ArrayList<DexStringItem>(header.stringIdsSize)
    for (i in 0 until header.stringIdsSize) {
        val off = dexReadU32(bytes, header.stringIdsOff + i * 4).toLong() and 0xFFFFFFFFL
        items.add(dexReadStringItem(bytes, off.toInt()))
    }
    return items
}

/** What the edit page shows about one pool string. */
fun dexPoolStringInfo(file: File, stringIndex: Int): DexStringInfo {
    val bytes = file.readBytes()
    val header = dexReadHeader(bytes)
    if (stringIndex < 0 || stringIndex >= header.stringIdsSize) {
        throw DexEditException("string index out of range: $stringIndex")
    }
    val off = dexReadU32(bytes, header.stringIdsOff + stringIndex * 4)
        .toLong() and 0xFFFFFFFFL
    val item = dexReadStringItem(bytes, off.toInt())
    val headerSize = dexUleb128Size(item.value.length)
    val byteLength = item.span - headerSize - 1
    if (byteLength < 0) throw DexEditException("string item too short")
    return DexStringInfo(item.value.length, byteLength, item.span)
}

// ------------------------------------------------------------------
// Offset walk: every stored offset in the file, so the rebuild can
// shift the ones that point past the string region. This mirrors
// the parsing in DexParser.kt field by field: class_data is uleb128
// deltas with a uleb128 code_off; the annotations_directory tables
// hold fixed 4-byte uint ABSOLUTE field/method indices plus a
// 4-byte offset (never a delta, never uleb128); code items hold
// debug_info_off as a fixed u32 at +8; annotation sets and
// ref lists hold fixed u32 offsets. The map list is read for the
// call_site / method_handle id tables (standard type codes 0x0007
// and 0x0008, same as DexParser) and for its own entries.
// ------------------------------------------------------------------

private class DexOffsetWalk {
    // (file position, original value) of every fixed 4-byte offset
    // field outside the header that must move with its section.
    val fixedU32 = ArrayList<Pair<Int, Int>>()
    // (file position, original value, byte length) of every uleb128
    // code_off inside a class_data item.
    val codeOffs = ArrayList<Triple<Int, Int, Int>>()
    // Starts of every section we know about, for finding where the
    // string region ends.
    val sectionStarts = ArrayList<Int>()
}

private fun dexWalkOffsets(
    bytes: ByteArray,
    header: DexHeader,
    items: List<DexStringItem>
): DexOffsetWalk {
    val walk = DexOffsetWalk()
    walk.sectionStarts.add(bytes.size)
    walk.sectionStarts.add(header.stringIdsOff)
    walk.sectionStarts.add(header.typeIdsOff)
    walk.sectionStarts.add(header.protoIdsOff)
    walk.sectionStarts.add(header.fieldIdsOff)
    walk.sectionStarts.add(header.methodIdsOff)
    walk.sectionStarts.add(header.classDefsOff)
    walk.sectionStarts.add(header.dataOff)
    if (header.mapOff != 0) walk.sectionStarts.add(header.mapOff)
    if (header.linkOff != 0) walk.sectionStarts.add(header.linkOff)
    for (item in items) walk.sectionStarts.add(item.offset)

    fun addFixedU32(pos: Int, value: Int) {
        if (value != 0) {
            walk.fixedU32.add(pos to value)
            walk.sectionStarts.add(value)
        }
    }

    // proto_ids: parameters_off is the only offset in the record.
    for (i in 0 until header.protoIdsSize) {
        val pos = header.protoIdsOff + i * 12 + 8
        addFixedU32(pos, dexReadU32(bytes, pos))
    }

    // class_defs: interfaces_off, annotations_off, class_data_off,
    // static_values_off (at +12, +20, +24, +28).
    val classDataOffs = ArrayList<Int>(header.classDefsSize)
    val annotationsOffs = ArrayList<Int>(header.classDefsSize)
    for (i in 0 until header.classDefsSize) {
        val base = header.classDefsOff + i * 32
        addFixedU32(base + 12, dexReadU32(bytes, base + 12))
        val annOff = dexReadU32(bytes, base + 20)
        addFixedU32(base + 20, annOff)
        val dataOff = dexReadU32(bytes, base + 24)
        addFixedU32(base + 24, dataOff)
        addFixedU32(base + 28, dexReadU32(bytes, base + 28))
        if (dataOff != 0) classDataOffs.add(dataOff)
        if (annOff != 0) annotationsOffs.add(annOff)
    }

    // class_data items: walk the entries, collect every code_off
    // (uleb128) and every code item's debug_info_off (fixed u32).
    val seenClassData = HashSet<Int>()
    val seenCode = HashSet<Int>()
    for (dataOff in classDataOffs) {
        if (!seenClassData.add(dataOff)) continue
        var p = dataOff
        fun nextUleb(): Int {
            val (value, next) = dexReadUleb128(bytes, p)
            p = next
            return value
        }
        val staticFields = nextUleb()
        val instanceFields = nextUleb()
        val directMethods = nextUleb()
        val virtualMethods = nextUleb()
        if (staticFields > 100_000 || instanceFields > 100_000 ||
            directMethods > 100_000 || virtualMethods > 100_000
        ) {
            throw DexEditException("class_data count too large")
        }
        repeat(staticFields + instanceFields) {
            nextUleb() // field_idx delta
            nextUleb() // access_flags
        }
        repeat(directMethods + virtualMethods) {
            nextUleb() // method_idx delta
            nextUleb() // access_flags
            val codePos = p
            val codeOff = nextUleb()
            if (codeOff != 0) {
                walk.codeOffs.add(Triple(codePos, codeOff, p - codePos))
                walk.sectionStarts.add(codeOff)
                if (seenCode.add(codeOff)) {
                    // code_item: debug_info_off is a fixed u32 at +8.
                    if (codeOff + 16 > bytes.size) {
                        throw DexEditException("code offset out of bounds")
                    }
                    addFixedU32(codeOff + 8, dexReadU32(bytes, codeOff + 8))
                }
            }
        }
    }

    // annotations: one directory per class that has any.
    val seenSets = HashSet<Int>()
    val seenRefLists = HashSet<Int>()
    fun walkAnnotationSet(setOff: Int) {
        if (setOff == 0 || !seenSets.add(setOff)) return
        if (setOff + 4 > bytes.size) {
            throw DexEditException("annotation set offset out of bounds")
        }
        val size = dexReadU32(bytes, setOff)
        if (size < 0 || size > 10_000 || setOff + 4 + size.toLong() * 4 > bytes.size) {
            throw DexEditException("bad annotation set size")
        }
        for (i in 0 until size) {
            val pos = setOff + 4 + i * 4
            addFixedU32(pos, dexReadU32(bytes, pos))
        }
    }
    fun walkRefList(refOff: Int) {
        if (refOff == 0 || !seenRefLists.add(refOff)) return
        if (refOff + 4 > bytes.size) {
            throw DexEditException("annotation ref list offset out of bounds")
        }
        val size = dexReadU32(bytes, refOff)
        if (size < 0 || size > 10_000 || refOff + 4 + size.toLong() * 4 > bytes.size) {
            throw DexEditException("bad annotation ref list size")
        }
        for (i in 0 until size) {
            val pos = refOff + 4 + i * 4
            val setOff = dexReadU32(bytes, pos)
            addFixedU32(pos, setOff)
            walkAnnotationSet(setOff)
        }
    }
    for (dirOff in annotationsOffs) {
        if (dirOff + 16 > bytes.size) {
            throw DexEditException("annotations directory offset out of bounds")
        }
        addFixedU32(dirOff, dexReadU32(bytes, dirOff))
        val fieldSize = dexReadU32(bytes, dirOff + 4)
        val methodSize = dexReadU32(bytes, dirOff + 8)
        val paramSize = dexReadU32(bytes, dirOff + 12)
        if (fieldSize < 0 || fieldSize > 10_000 ||
            methodSize < 0 || methodSize > 10_000 ||
            paramSize < 0 || paramSize > 10_000
        ) {
            throw DexEditException("bad annotations directory size")
        }
        var p = dirOff + 16
        repeat(fieldSize) {
            p += 4 // field_idx: an absolute index, not an offset
            val pos = p
            val setOff = dexReadU32(bytes, pos)
            addFixedU32(pos, setOff)
            walkAnnotationSet(setOff)
            p += 4
        }
        repeat(methodSize) {
            p += 4 // method_idx: an absolute index, not an offset
            val pos = p
            val setOff = dexReadU32(bytes, pos)
            addFixedU32(pos, setOff)
            walkAnnotationSet(setOff)
            p += 4
        }
        repeat(paramSize) {
            p += 4 // method_idx: an absolute index, not an offset
            val pos = p
            val refOff = dexReadU32(bytes, pos)
            addFixedU32(pos, refOff)
            walkRefList(refOff)
            p += 4
        }
        walkAnnotationSet(dexReadU32(bytes, dirOff))
    }

    // map list: every entry's offset moves with its section; the
    // call_site / method_handle id tables (if any) hold offsets too.
    if (header.mapOff != 0) {
        val mapOff = header.mapOff
        if (mapOff + 4 > bytes.size) {
            throw DexEditException("map list offset out of bounds")
        }
        val mapSize = dexReadU32(bytes, mapOff)
        if (mapSize < 0 || mapSize > 1_000 ||
            mapOff + 4 + mapSize.toLong() * 12 > bytes.size
        ) {
            throw DexEditException("bad map list size")
        }
        var callSiteOff = 0
        var callSiteCount = 0
        for (i in 0 until mapSize) {
            val base = mapOff + 4 + i * 12
            val type = dexReadU32(bytes, base) and 0xFFFF
            val size = dexReadU32(bytes, base + 4)
            val offPos = base + 8
            val off = dexReadU32(bytes, offPos)
            addFixedU32(offPos, off)
            if (type == 0x0007) {
                callSiteOff = off
                callSiteCount = size
            }
        }
        if (callSiteOff != 0) {
            if (callSiteOff + callSiteCount.toLong() * 4 > bytes.size) {
                throw DexEditException("call site table out of bounds")
            }
            for (i in 0 until callSiteCount) {
                val pos = callSiteOff + i * 4
                addFixedU32(pos, dexReadU32(bytes, pos))
            }
        }
    }
    return walk
}

// ------------------------------------------------------------------
// Checksums: signature first (SHA-1 over bytes [32..end], stored
// at 12), then checksum (Adler32 over bytes [12..end], stored at
// 8). The order matters: the checksum covers the signature bytes.
// ------------------------------------------------------------------

private fun dexFixChecksums(bytes: ByteArray) {
    val sha1 = MessageDigest.getInstance("SHA-1")
    sha1.update(bytes, 32, bytes.size - 32)
    sha1.digest().copyInto(bytes, 12)
    val adler = Adler32()
    adler.update(bytes, 12, bytes.size - 12)
    dexWriteU32(bytes, 8, adler.value.toInt())
}

private fun dexVerifyChecksums(bytes: ByteArray) {
    val storedSig = bytes.copyOfRange(12, 32)
    val sha1 = MessageDigest.getInstance("SHA-1")
    sha1.update(bytes, 32, bytes.size - 32)
    if (!sha1.digest().contentEquals(storedSig)) {
        throw DexEditException("signature mismatch after edit")
    }
    val storedChecksum = dexReadU32(bytes, 8)
    val adler = Adler32()
    adler.update(bytes, 12, bytes.size - 12)
    if (adler.value.toInt() != storedChecksum) {
        throw DexEditException("checksum mismatch after edit")
    }
}

// ------------------------------------------------------------------
// In-place edit: the new item fits inside the old item's span.
// ------------------------------------------------------------------

private fun dexEditInPlace(
    bytes: ByteArray,
    item: DexStringItem,
    newValue: String
): ByteArray {
    val payload = arscEncodeMutf8(newValue)
    val total = dexUleb128Size(newValue.length) + payload.size + 1
    if (total > item.span) {
        throw DexEditException("new value does not fit in place")
    }
    // Exact fit only: a shorter value would leave leftover bytes
    // between this item and the next, and the dex verifier reads
    // string data as one gapless run (dexdump fails the file either
    // way, stale bytes or zero-filled "empty" items). Shorter
    // values go through the rebuild path instead.
    if (total != item.span) {
        throw DexEditException("in-place edit needs an exact-size value")
    }
    val out = bytes.copyOf()
    var p = dexWriteUleb128(out, item.offset, newValue.length)
    payload.copyInto(out, p)
    out[p + payload.size] = 0
    dexFixChecksums(out)
    return out
}

// ------------------------------------------------------------------
// Rebuild: rewrite the whole string_ids region and shift everything
// after it. The new region keeps the old layout rule: either packed
// (zero gaps) or 4-byte aligned (each item starts at an offset that
// is a multiple of 4 relative to the region start). Any other gap
// pattern is refused. The trailing gap before the next section is
// kept byte for byte, and the shift is rounded up to a multiple of
// 4 so every section after the region keeps its alignment.
// ------------------------------------------------------------------

private fun dexShiftValue(value: Int, regionStart: Int, regionEnd: Int, delta: Int): Int {
    if (value == 0) return 0
    val v = value.toLong() and 0xFFFFFFFFL
    // Strictly inside (regionStart, regionEnd): both ends are section
    // starts of their own, not "inside". An offset at regionStart is
    // the string region itself (the map's string_data entry), which
    // does not move; an offset at regionEnd is the next section,
    // which moves by delta.
    if (v > regionStart && v < regionEnd) {
        throw DexEditException("offset points inside the string region: $value")
    }
    if (v >= regionEnd) return (v + delta).toInt()
    return value
}

private fun dexShiftPosition(pos: Int, regionEnd: Int, delta: Int): Int =
    if (pos >= regionEnd) pos + delta else pos

private fun dexRebuildString(
    bytes: ByteArray,
    header: DexHeader,
    items: List<DexStringItem>,
    index: Int,
    newValue: String
): ByteArray {
    if (items.isEmpty()) throw DexEditException("dex has no strings")
    val order = items.indices.sortedBy { items[it].offset }
    val sorted = order.map { items[it] }
    val regionStart = sorted.first().offset
    val lastItemEnd = sorted.maxOf { it.offset + it.span }
    var packed = true
    var aligned = true
    for (i in 0 until sorted.size - 1) {
        val gap = sorted[i + 1].offset - (sorted[i].offset + sorted[i].span)
        if (gap < 0) throw DexEditException("string data overlaps")
        if (gap != 0) packed = false
        if ((sorted[i + 1].offset - regionStart) % 4 != 0) aligned = false
    }
    if (!packed && !aligned) {
        throw DexEditException("string data has gaps that are not 4-byte alignment padding")
    }
    val walk = dexWalkOffsets(bytes, header, items)
    // The next section may start exactly at lastItemEnd (no trailing
    // gap): the bound is >=, not >. With > a stored offset pointing
    // at that section start was misread as "inside the string
    // region" (real dex: an annotation ref list starting right where
    // the last string ends).
    val regionEnd = walk.sectionStarts.filter { it >= lastItemEnd }.minOrNull()
        ?: bytes.size
    val trailingGap = regionEnd - lastItemEnd

    // Lay out the new region in file order, keeping the old rule.
    val newRegion = ByteArrayOutputStream()
    val newOffsets = IntArray(items.size)
    var rel = 0
    for (stringIndex in order) {
        if (!packed) {
            val pad = (4 - (rel % 4)) % 4
            repeat(pad) { newRegion.write(0) }
            rel += pad
        }
        val value = if (stringIndex == index) newValue else items[stringIndex].value
        newOffsets[stringIndex] = regionStart + rel
        val payload = arscEncodeMutf8(value)
        val headerSize = dexUleb128Size(value.length)
        val buf = ByteArray(headerSize + payload.size + 1)
        dexWriteUleb128(buf, 0, value.length)
        payload.copyInto(buf, headerSize)
        buf[headerSize + payload.size] = 0
        newRegion.write(buf)
        rel += buf.size
    }
    // Keep the trailing gap byte for byte, then round the shift up
    // to a multiple of 4.
    newRegion.write(bytes, lastItemEnd, trailingGap)
    var delta = (rel + trailingGap) - (regionEnd - regionStart)
    val extra = (4 - (((delta % 4) + 4) % 4)) % 4
    repeat(extra) { newRegion.write(0) }
    delta += extra
    val newRegionBytes = newRegion.toByteArray()

    val out = ByteArray(bytes.size + delta)
    bytes.copyInto(out, 0, 0, regionStart)
    newRegionBytes.copyInto(out, regionStart)
    bytes.copyInto(out, regionStart + newRegionBytes.size, regionEnd, bytes.size)

    // string_ids: new offsets (the table sits before the region, so
    // its positions never move).
    for (i in items.indices) {
        dexWriteU32(out, header.stringIdsOff + i * 4, newOffsets[i])
    }
    // Header: file and data grow by delta; map and link move with
    // their sections when they sit past the region.
    dexWriteU32(out, 32, header.fileSize + delta)
    dexWriteU32(out, 104, header.dataSize + delta)
    if (header.mapOff != 0) {
        dexWriteU32(
            out, 52,
            dexShiftValue(header.mapOff, regionStart, regionEnd, delta)
        )
    }
    if (header.linkOff != 0) {
        dexWriteU32(
            out, 48,
            dexShiftValue(header.linkOff, regionStart, regionEnd, delta)
        )
    }
    // Every other stored offset.
    for ((pos, value) in walk.fixedU32) {
        val newPos = dexShiftPosition(pos, regionEnd, delta)
        val newValue = dexShiftValue(value, regionStart, regionEnd, delta)
        dexWriteU32(out, newPos, newValue)
    }
    // uleb128 code_offs: same shift, but the byte width must not
    // change (rewriting a wider uleb128 would push the bytes after
    // it and corrupt the class_data item). A width change refuses
    // the edit instead of writing a broken file.
    for ((pos, value, byteLen) in walk.codeOffs) {
        val newPos = dexShiftPosition(pos, regionEnd, delta)
        val newValue = dexShiftValue(value, regionStart, regionEnd, delta)
        if (dexUleb128Size(newValue) != dexUleb128Size(value) ||
            byteLen != dexUleb128Size(value)
        ) {
            throw DexEditException("code offset would change uleb128 width")
        }
        dexWriteUleb128(out, newPos, newValue)
    }
    dexFixChecksums(out)
    return out
}

// ------------------------------------------------------------------
// Verification: re-open the edited bytes with the real parser and
// compare everything that must not have changed. Runs on a temp
// file, so the target file is only written once the new bytes
// already passed.
// ------------------------------------------------------------------

private data class DexCodeSample(
    val descriptor: String,
    val methodIndex: Int,
    val insns: IntArray
)

private class DexExpected(
    val strings: List<String>,
    val classCount: Int,
    val methodCount: Int,
    val annotationTotals: Map<String, Int>,
    val codeSample: List<DexCodeSample>
)

private fun dexAnnotationTotal(ann: DexClassAnnotations): Int {
    var total = ann.classAnnotations.size
    total += ann.fieldAnnotations.values.sumOf { it.size }
    total += ann.methodAnnotations.values.sumOf { it.size }
    total += ann.paramAnnotations.values.sumOf { perParam ->
        perParam.values.sumOf { it.size }
    }
    return total
}

private fun dexCollectExpected(file: File): DexExpected {
    DexFile.open(file).use { dex ->
        val strings = (0 until dex.stringCount).map { dex.stringAt(it) }
        val annotationTotals = LinkedHashMap<String, Int>()
        val codeSample = ArrayList<DexCodeSample>()
        for (descriptor in dex.classDescriptors()) {
            annotationTotals[descriptor] =
                dexAnnotationTotal(dex.annotationsOfClass(descriptor))
            if (codeSample.size < 50) {
                for (entry in dex.methodsWithCode(descriptor)) {
                    if (entry.codeOff == 0L) continue
                    if (codeSample.size >= 50) break
                    val code = dex.readCode(entry.codeOff)
                    codeSample.add(
                        DexCodeSample(descriptor, entry.methodIndex, code.insns)
                    )
                }
            }
        }
        return DexExpected(
            strings, dex.classCount, dex.methodCount, annotationTotals, codeSample
        )
    }
}

private fun dexVerifyEditedBytes(
    newBytes: ByteArray,
    expected: DexExpected,
    index: Int,
    newValue: String,
    originalFile: File
) {
    val tmp = File.createTempFile("dex-edit-verify", ".dex", originalFile.parentFile)
    try {
        tmp.writeBytes(newBytes)
        DexFile.open(tmp).use { dex ->
            if (dex.stringCount != expected.strings.size) {
                throw DexEditException("string count changed after edit")
            }
            for (i in expected.strings.indices) {
                val want = if (i == index) newValue else expected.strings[i]
                if (dex.stringAt(i) != want) {
                    throw DexEditException("string $i mismatch after edit")
                }
            }
            if (dex.classCount != expected.classCount) {
                throw DexEditException("class count changed after edit")
            }
            if (dex.methodCount != expected.methodCount) {
                throw DexEditException("method count changed after edit")
            }
            for (descriptor in dex.classDescriptors()) {
                val total = dexAnnotationTotal(dex.annotationsOfClass(descriptor))
                if (total != expected.annotationTotals[descriptor]) {
                    throw DexEditException("annotations changed after edit")
                }
            }
            for (sample in expected.codeSample) {
                val entry = dex.methodsWithCode(sample.descriptor)
                    .firstOrNull { it.methodIndex == sample.methodIndex }
                    ?: throw DexEditException("method vanished after edit")
                if (entry.codeOff == 0L) {
                    throw DexEditException("method lost its code after edit")
                }
                val code = dex.readCode(entry.codeOff)
                if (!code.insns.contentEquals(sample.insns)) {
                    throw DexEditException("method code changed after edit")
                }
            }
        }
    } finally {
        tmp.delete()
    }
}

// ------------------------------------------------------------------
// Entry point
// ------------------------------------------------------------------

/**
 * The dex format requires string_ids sorted by value (the verifier
 * rejects an out-of-order pool, so a bad edit would ship a dex
 * that cannot run). When the pool is already sorted, the new value
 * must sort into the same slot: strictly between its pool
 * neighbours. A pool that is already unsorted is left alone — it
 * is unverifiable before the edit, and the editor does not make
 * it worse (the rest of the verification still runs).
 */
private fun dexCheckPoolOrder(items: List<DexStringItem>, index: Int, newValue: String) {
    for (i in 0 until items.size - 1) {
        if (items[i].value >= items[i + 1].value) return
    }
    val prev = if (index > 0) items[index - 1].value else null
    val next = if (index < items.size - 1) items[index + 1].value else null
    if ((prev != null && newValue <= prev) || (next != null && newValue >= next)) {
        throw DexEditException("new value would break the string pool order")
    }
}

/**
 * Change one string constant in [file] to [newValue]. Only a value
 * whose total byte size exactly matches the old item is rewritten
 * in place; anything else (longer or shorter) rebuilds the
 * string_ids region. The dex format requires string_ids sorted by
 * value, so when the pool is already sorted the new value must
 * sort into the same slot (strictly between its pool neighbours),
 * or the edit is refused. The file is re-opened and fully verified
 * before it is written: on any mismatch the original bytes stay
 * put and a DexEditException is thrown.
 */
fun editDexString(file: File, stringIndex: Int, newValue: String) {
    val original = file.readBytes()
    val header = dexReadHeader(original)
    if (stringIndex < 0 || stringIndex >= header.stringIdsSize) {
        throw DexEditException("string index out of range: $stringIndex")
    }
    val items = dexReadStringItems(original, header)
    val target = items[stringIndex]
    val expected = dexCollectExpected(file)
    // My reader must agree with the parser on the whole table:
    // if it does not, the file is not what I think it is.
    if (expected.strings.size != items.size) {
        throw DexEditException("string table disagrees with parser")
    }
    for (i in items.indices) {
        if (expected.strings[i] != items[i].value) {
            throw DexEditException("string table disagrees with parser")
        }
    }
    dexCheckPoolOrder(items, stringIndex, newValue)
    val newBytes = if (dexNewStringTotalBytes(newValue) == target.span) {
        dexEditInPlace(original, target, newValue)
    } else {
        dexRebuildString(original, header, items, stringIndex, newValue)
    }
    dexVerifyChecksums(newBytes)
    dexVerifyEditedBytes(newBytes, expected, stringIndex, newValue, file)
    file.writeBytes(newBytes)
}

// ------------------------------------------------------------------
// Backup: same rule as the arsc and Manifest backups, a .bak next
// to the working copy that only ever holds the first (pre-edit)
// copy, so restoring undoes every edit made since.
// ------------------------------------------------------------------

fun dexBackupFile(file: File): File = File(file.absolutePath + ".bak")

fun backupDexFile(file: File): File {
    val backup = dexBackupFile(file)
    if (!backup.exists()) {
        file.copyTo(backup, overwrite = false)
    }
    return backup
}

/** Copy the .bak back over [file]. False when there is no backup. */
fun restoreDexBackup(file: File): Boolean {
    val backup = dexBackupFile(file)
    if (!backup.exists()) return false
    backup.copyTo(file, overwrite = true)
    return true
}

package com.tuxunmanager.android

import java.io.ByteArrayOutputStream
import java.io.File
import java.security.MessageDigest
import java.util.zip.Adler32

// Edit one string constant inside a dex file (v0.1.39: the first
// dex edit; v0.1.40: the pool is re-sorted and every string index
// remapped, so the new value is unrestricted; the arsc and
// Manifest edit chains were already done).
// A string_data item is a uleb128 UTF-16 length, MUTF-8 bytes and a
// NUL terminator. When the new value sorts into the same slot, a
// same-size value is rewritten in place and anything else rebuilds
// the whole string_ids region (same idea as the v0.1.14 arsc pool
// rebuild) and shifts every stored offset that points past the
// region. When the new value leaves its slot, the pool is re-sorted
// and every string index site in the file is remapped old -> new.
// Method bodies are never touched. Pure Kotlin, no third-party
// libraries.

/** Any edit that cannot be done safely. The file is left untouched. */
open class DexEditException(message: String) : Exception(message)

/** What the edit page shows about one pool string: the old value in
 *  characters and in MUTF-8 bytes, and the old item's total byte span
 *  (length header + payload + NUL). The new value fits in place
 *  exactly when dexNewStringTotalBytes(new) <= oldSpan.
 *  [prevValue] / [nextValue] are the pool neighbours in sorted
 *  order (null at the ends, v0.1.40): the edit page uses them to
 *  tell whether the new value would leave its slot and trigger a
 *  pool reorder. */
data class DexStringInfo(
    val oldCharLength: Int,
    val oldByteLength: Int,
    val oldSpan: Int,
    val prevValue: String? = null,
    val nextValue: String? = null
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
        // v0.1.97: a file offset read as a u32 can be >= 0x80000000
        // and arrive here negative — reject it instead of indexing
        // bytes[-1].
        if (p < 0 || p >= bytes.size) {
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
    // v0.1.97: the length header is not always minimal — measure
    // the actual header instead of assuming dexUleb128Size, or a
    // hand-built/non-minimal dex reports the wrong byte length.
    val (_, afterHeader) = dexReadUleb128(bytes, off.toInt())
    val headerSize = afterHeader - off.toInt()
    val byteLength = item.span - headerSize - 1
    if (byteLength < 0) throw DexEditException("string item too short")
    fun neighbour(i: Int): String {
        val neighbourOff = dexReadU32(bytes, header.stringIdsOff + i * 4)
            .toLong() and 0xFFFFFFFFL
        return dexReadStringItem(bytes, neighbourOff.toInt()).value
    }
    val prevValue = if (stringIndex > 0) neighbour(stringIndex - 1) else null
    val nextValue =
        if (stringIndex < header.stringIdsSize - 1) neighbour(stringIndex + 1) else null
    return DexStringInfo(item.value.length, byteLength, item.span, prevValue, nextValue)
}

// ------------------------------------------------------------------
// v0.1.40: string pool reorder + remap. The new value is no longer
// confined to its old slot: the pool is re-sorted by the new
// values, and every place that holds a string index is remapped
// old -> new. A "site" is one such place.
// ------------------------------------------------------------------

/** How one string index is stored in the file. */
private enum class DexSiteKind {
    /** Fixed 4-byte little-endian (type/proto/field/method
     *  name, source_file, const-string/jumbo index field). */
    U32,
    /** Fixed 2-byte little-endian (const-string index). */
    U16,
    /** uleb128 (annotation member name, debug source file). */
    ULEB,
    /** uleb128 storing index+1, where 0 means "no name"
     *  (debug parameter names). */
    ULEB_P1,
    /** encoded_value VALUE_STRING payload: value_arg+1 fixed
     *  little-endian bytes (NOT uleb128). */
    FIXED_LE
}

/** One place in the file that holds a string index. [pos] is the
 *  file offset of the index itself ([pos] - 1 is the header byte
 *  for FIXED_LE). [width] is the old byte length for ULEB/ULEB_P1,
 *  the payload byte count for FIXED_LE, and unused otherwise. */
private data class DexStringSite(
    val pos: Int,
    val kind: DexSiteKind,
    val oldIndex: Int,
    val width: Int
)

/** Read one sleb128 at [pos]; returns the value and the position
 *  just past it. Only used to skip debug_info payloads. */
private fun dexReadSleb128(bytes: ByteArray, pos: Int): Pair<Int, Int> {
    var result = 0L
    var shift = 0
    var p = pos
    while (true) {
        // v0.1.97: same negative-position guard as dexReadUleb128.
        if (p < 0 || p >= bytes.size) {
            throw DexEditException("sleb128 runs past end of file")
        }
        val b = bytes[p].toInt() and 0xFF
        p++
        result = result or ((b and 0x7F).toLong() shl shift)
        shift += 7
        if (shift >= 35) throw DexEditException("sleb128 too long")
        if (b and 0x80 == 0) {
            if (shift < 32 && b and 0x40 != 0) result = result or (-1L shl shift)
            break
        }
    }
    if (result > Int.MAX_VALUE || result < Int.MIN_VALUE) {
        throw DexEditException("sleb128 value too large")
    }
    return result.toInt() to p
}

/** Instruction width in 16-bit units, by opcode. Transcribed from
 *  the opcode table in SmaliDecoder.kt (the same source of truth
 *  as the disassembler); unknown opcodes fall back to 1 unit, the
 *  same fallback the decoder uses. */
private fun dexInsnUnits(op: Int): Int = when (op) {
    0x00, 0x01, 0x04, 0x07, 0x0e, 0x1d, 0x1e, 0x21, 0x27, 0x28,
    in 0x0a..0x12, in 0x7b..0x8f, in 0xb0..0xcf -> 1
    0x02, 0x05, 0x08, 0x13, 0x15, 0x16, 0x19, 0x1a, 0x1c, 0x1f, 0x20,
    0x22, 0x23, 0x29,
    in 0x2d..0x3d, in 0x44..0x6d, in 0x90..0xaf, in 0xd0..0xe2,
    0xfe, 0xff -> 2
    0x03, 0x06, 0x09, 0x14, 0x17, 0x1b, 0x24, 0x25, 0x26, 0x2a, 0x2b,
    0x2c, 0xee, 0xef, 0xfc, 0xfd,
    in 0x6e..0x72, in 0x74..0x78 -> 3
    // v0.1.97: the real opcodes are 0xfa-0xff (AOSP); 0xf0-0xf5
    // are unused and fall through to the 1-unit default below.
    0xfa, 0xfb -> 4
    0x18 -> 5
    else -> 1
}

/** Payload size in 16-bit units at [pc] (pc points at the pseudo
 *  opcode 0x0100 packed-switch, 0x0200 sparse-switch, or 0x0300
 *  fill-array-data). Same arithmetic as SmaliDecoder.payloadUnits. */
private fun dexPayloadUnits(insns: IntArray, pc: Int): Int {
    return when (insns[pc]) {
        0x0100 -> {
            if (pc + 1 >= insns.size) {
                throw DexEditException("truncated packed-switch payload")
            }
            4 + insns[pc + 1] * 2
        }
        0x0200 -> {
            if (pc + 1 >= insns.size) {
                throw DexEditException("truncated sparse-switch payload")
            }
            2 + insns[pc + 1] * 4
        }
        else -> {
            if (pc + 3 >= insns.size) {
                throw DexEditException("truncated fill-array-data payload")
            }
            val width = insns[pc + 1]
            val size = insns[pc + 2] or (insns[pc + 3] shl 16)
            if (width != 1 && width != 2 && width != 4 && width != 8) {
                throw DexEditException("bad fill-array-data element width: $width")
            }
            // v0.1.97: a negative element count is corrupt, not an
            // empty payload — without this the total below stays
            // small and the walker silently mis-reads the file.
            if (size < 0) {
                throw DexEditException(
                    "fill-array-data payload has a negative element count: $size"
                )
            }
            val total = 4 + (size.toLong() * width + 1) / 2
            if (total > Int.MAX_VALUE) {
                throw DexEditException("fill-array-data payload too large")
            }
            total.toInt()
        }
    }
}

/** Walk one code item's instructions, calling [handle] for every
 *  real instruction (payload units are skipped, never decoded).
 *  Corrupt code (an instruction or payload running past the end)
 *  throws instead of being silently misread. */
private fun dexScanInsns(insns: IntArray, handle: (pc: Int, op: Int) -> Unit) {
    var pc = 0
    while (pc < insns.size) {
        val unit = insns[pc]
        if (unit == 0x0100 || unit == 0x0200 || unit == 0x0300) {
            val size = dexPayloadUnits(insns, pc)
            if (size <= 0 || pc + size > insns.size) {
                throw DexEditException("instruction payload runs past end of code")
            }
            pc += size
            continue
        }
        val op = unit and 0xFF
        handle(pc, op)
        val width = dexInsnUnits(op)
        if (width <= 0 || pc + width > insns.size) {
            throw DexEditException("instruction runs past end of code")
        }
        pc += width
    }
}

/** Remap the const-string operands of one method's instructions
 *  (opcode 0x1a const-string, 21c, 16-bit index; 0x1b
 *  const-string/jumbo, 31c, 32-bit index). v0.1.44: [typeOldToNew]
 *  also remaps the type operands (0x1c check-cast, 0x1f
 *  const-class, 0x20 instance-of, 0x22 new-instance, 0x23
 *  new-array, 0x24/0x25 filled-new-array,
 *  21c/22c/35c at insns[pc+1]) and [protoOldToNew] the
 *  invoke-polymorphic proto operands (0xfa/0xfb, 45cc/4rcc, at
 *  insns[pc+3] — the 4th unit, per the AOSP instruction-formats
 *  doc; NOT pc+2, which is the register nibbles) and, v0.1.46,
 *  the const-method-type proto operand (0xff, 21c, at
 *  insns[pc+1]). Both maps are optional; existing string-only
 *  callers pass neither. Internal so the tests can compare the
 *  editor's remap against the file it wrote. */
internal fun dexRemapInsns(
    insns: IntArray,
    oldToNew: IntArray,
    typeOldToNew: IntArray? = null,
    protoOldToNew: IntArray? = null,
    // v0.1.73: method/field index maps for an id-table reorder.
    methodOldToNew: IntArray? = null,
    fieldOldToNew: IntArray? = null
): IntArray {
    val out = insns.copyOf()
    dexScanInsns(insns) { pc, op ->
        when (op) {
            0x1a -> {
                val oldIndex = insns[pc + 1]
                if (oldIndex < 0 || oldIndex >= oldToNew.size) {
                    throw DexEditException("const-string index out of range: $oldIndex")
                }
                val newIndex = oldToNew[oldIndex]
                if (newIndex >= 65536) {
                    throw DexEditException("const-string index no longer fits in 16 bits")
                }
                out[pc + 1] = newIndex
            }
            0x1b -> {
                val oldIndex = insns[pc + 1] or (insns[pc + 2] shl 16)
                if (oldIndex < 0 || oldIndex >= oldToNew.size) {
                    throw DexEditException("const-string/jumbo index out of range: $oldIndex")
                }
                val newIndex = oldToNew[oldIndex]
                out[pc + 1] = newIndex and 0xFFFF
                out[pc + 2] = (newIndex ushr 16) and 0xFFFF
            }
            0x1c, 0x1f, 0x20, 0x22, 0x23, 0x24, 0x25 -> {
                // v0.1.44: type operand at insns[pc+1].
                // v0.1.48: 0x25 is filled-new-array/range; 0x26 is
                // fill-array-data (31t, a branch offset, not a type).
                // v0.1.49: 0x20 instance-of and 0x23 new-array are
                // 22c, type operand at insns[pc+1] like the rest.
                val map = typeOldToNew ?: return@dexScanInsns
                val oldIndex = insns[pc + 1]
                if (oldIndex < 0 || oldIndex >= map.size) {
                    throw DexEditException("type index out of range: $oldIndex")
                }
                val newIndex = map[oldIndex]
                if (newIndex >= 65536) {
                    throw DexEditException("type index no longer fits in 16 bits")
                }
                out[pc + 1] = newIndex
            }
            0xfa, 0xfb -> {
                // v0.1.97: invoke-polymorphic proto operand at
                // insns[pc+3] (45cc/4rcc: A|G|op BBBB F|E|D|C
                // HHHH — the proto is the 4th unit; pc+2 holds
                // the register nibbles). The v0.1.44 code read
                // pc+2 and remapped the registers as a proto.
                val map = protoOldToNew ?: return@dexScanInsns
                val oldIndex = insns[pc + 3]
                if (oldIndex < 0 || oldIndex >= map.size) {
                    throw DexEditException("proto index out of range: $oldIndex")
                }
                out[pc + 3] = map[oldIndex]
            }
            0xff -> {
                // v0.1.46: const-method-type proto operand at
                // insns[pc+1] (21c, not the 45cc/4rcc pair above).
                val map = protoOldToNew ?: return@dexScanInsns
                val oldIndex = insns[pc + 1]
                if (oldIndex < 0 || oldIndex >= map.size) {
                    throw DexEditException("proto index out of range: $oldIndex")
                }
                out[pc + 1] = map[oldIndex]
            }
            in 0x6e..0x72, in 0x74..0x78, 0xfa -> {
                // v0.1.73: invoke method index at pc+1 for 35c,
                // 3rc and 45cc alike (0xfa's proto is at pc+3,
                // handled in the branch above).
                val map = methodOldToNew ?: return@dexScanInsns
                val oldIndex = insns[pc + 1]
                if (oldIndex < 0 || oldIndex >= map.size) {
                    throw DexEditException("invoke method index out of range: $oldIndex")
                }
                out[pc + 1] = map[oldIndex]
            }
            in 0x52..0x6d -> {
                // v0.1.73: field access index at pc+1 (22c/21c).
                val map = fieldOldToNew ?: return@dexScanInsns
                val oldIndex = insns[pc + 1]
                if (oldIndex < 0 || oldIndex >= map.size) {
                    throw DexEditException("field access index out of range: $oldIndex")
                }
                out[pc + 1] = map[oldIndex]
            }
        }
    }
    return out
}

/** New pool order after editing string [index] to [newValue].
 *  Returns (newOrder, oldToNew): newOrder[newIdx] = oldIdx, and
 *  oldToNew[oldIdx] = newIdx. The sort is by decoded value
 *  (Kotlin String.compareTo, the same order dex requires), with
 *  ties broken by old index so an edit that keeps its slot (or
 *  only ties with a neighbour) is an identity order. Internal so
 *  the tests can compute the expected order the same way. */
internal fun dexNewOrder(
    values: List<String>,
    index: Int,
    newValue: String
): Pair<IntArray, IntArray> {
    val newValues = values.toMutableList()
    newValues[index] = newValue
    val newOrder = newValues.indices
        .sortedWith(compareBy<Int> { newValues[it] }.thenBy { it })
        .toIntArray()
    val oldToNew = IntArray(values.size)
    for (newIdx in newOrder.indices) oldToNew[newOrder[newIdx]] = newIdx
    return newOrder to oldToNew
}

private const val DEX_MAX_ENCODED_DEPTH = 32

/** Walk one encoded_value at [pos], collecting string sites, and
 *  return the position just past it. Reference payloads (type,
 *  field, method, enum, method type, method handle) are value_arg+1
 *  fixed little-endian bytes, NOT uleb128; only VALUE_STRING
 *  (0x17) holds a string index. Arrays and annotations recurse.
 *  Mirrors DexParser.decodeEncodedValue's value types. */
private fun dexWalkEncodedValue(
    bytes: ByteArray,
    pos: Int,
    sites: MutableList<DexStringSite>,
    stringCount: Int,
    depth: Int,
    // v0.1.43: when non-null, VALUE_METHOD_TYPE (0x15) sites are
    // collected here (payload position, width, proto index).
    methodTypeSites: MutableList<Triple<Int, Int, Int>>? = null,
    // v0.1.44: when non-null, VALUE_TYPE (0x18) payloads are
    // collected here as FIXED_LE type sites (a type insert must
    // remap them too).
    typeSites: MutableList<DexStringSite>? = null,
    typeCount: Int = 0,
    // v0.1.47: when non-null, VALUE_METHOD (0x1a) payloads are
    // collected here (payload position, width, method index) and
    // VALUE_FIELD (0x19) / VALUE_ENUM (0x1b) payloads in
    // [fieldValueSites] — a method/field delete counts these as
    // references, so deleting a method only named in an annotation
    // is still refused.
    methodValueSites: MutableList<Triple<Int, Int, Int>>? = null,
    fieldValueSites: MutableList<Triple<Int, Int, Int>>? = null,
    methodCount: Int = 0,
    fieldCount: Int = 0,
    // v0.1.97: proto table size, for range-checking VALUE_METHOD_TYPE
    // (0x15) indices — 0 when the caller does not collect them.
    protoCount: Int = 0
): Int {
    if (depth > DEX_MAX_ENCODED_DEPTH) {
        throw DexEditException("encoded value nested too deep")
    }
    if (pos >= bytes.size) {
        throw DexEditException("encoded value runs past end of file")
    }
    val first = bytes[pos].toInt() and 0xFF
    val valueArg = (first ushr 5) and 0x7
    val valueType = first and 0x1F
    val payloadPos = pos + 1
    val payloadBytes = valueArg + 1
    fun need(n: Int) {
        if (payloadPos + n > bytes.size) {
            throw DexEditException("encoded value runs past end of file")
        }
    }
    // v0.1.97: reference payloads are value_arg+1 fixed
    // little-endian bytes. Kotlin Int shl masks the shift by 31,
    // so bytes 4-7 landed at the wrong bit positions (a 5-byte
    // payload [0x05,0,0,0,0x01] read as 5 instead of
    // 0x100000005). Read with a Long and refuse an index that
    // does not fit in an Int.
    fun fixedLeIndex(): Int {
        var longIndex = 0L
        for (b in 0 until payloadBytes) {
            longIndex = longIndex or
                ((bytes[payloadPos + b].toInt() and 0xFF).toLong() shl (b * 8))
        }
        if (longIndex > Int.MAX_VALUE) {
            throw DexEditException("annotation index too large: $longIndex")
        }
        return longIndex.toInt()
    }
    return when (valueType) {
        // byte, short, char, int, long, float, double: fixed payload
        0x00, 0x02, 0x03, 0x04, 0x06, 0x10, 0x11 -> {
            need(payloadBytes)
            payloadPos + payloadBytes
        }
        // type, field, method, enum, method type, method handle:
        // fixed payload, not a string index
        0x15, 0x16, 0x18, 0x19, 0x1a, 0x1b -> {
            need(payloadBytes)
            if (valueType == 0x15 && methodTypeSites != null) {
                val index = fixedLeIndex()
                // v0.1.97: VALUE_METHOD_TYPE had no range check —
                // a corrupt 5-byte payload read as a small live
                // index and a dead proto looked live. Check it
                // like the other reference payloads below.
                if (protoCount > 0 && (index < 0 || index >= protoCount)) {
                    throw DexEditException("annotation proto index out of range: $index")
                }
                methodTypeSites.add(Triple(payloadPos, payloadBytes, index))
            }
            if (valueType == 0x18 && typeSites != null) {
                val index = fixedLeIndex()
                if (index < 0 || index >= typeCount) {
                    throw DexEditException("annotation type index out of range: $index")
                }
                typeSites.add(
                    DexStringSite(payloadPos, DexSiteKind.FIXED_LE, index, payloadBytes)
                )
            }
            // v0.1.47: a VALUE_METHOD (0x1a) names a method, a
            // VALUE_FIELD (0x19) / VALUE_ENUM (0x1b) names a field
            // — both count as a reference for the delete guard.
            if (valueType == 0x1a && methodValueSites != null) {
                val index = fixedLeIndex()
                if (index < 0 || index >= methodCount) {
                    throw DexEditException("annotation method index out of range: $index")
                }
                methodValueSites.add(Triple(payloadPos, payloadBytes, index))
            }
            if ((valueType == 0x19 || valueType == 0x1b) && fieldValueSites != null) {
                val index = fixedLeIndex()
                if (index < 0 || index >= fieldCount) {
                    throw DexEditException("annotation field index out of range: $index")
                }
                fieldValueSites.add(Triple(payloadPos, payloadBytes, index))
            }
            payloadPos + payloadBytes
        }
        0x17 -> {
            need(payloadBytes)
            val index = fixedLeIndex()
            if (index < 0 || index >= stringCount) {
                throw DexEditException("annotation string index out of range: $index")
            }
            sites.add(DexStringSite(payloadPos, DexSiteKind.FIXED_LE, index, payloadBytes))
            payloadPos + payloadBytes
        }
        0x1c -> {
            val (count, afterCount) = dexReadUleb128(bytes, payloadPos)
            if (count < 0 || count > 10_000) {
                throw DexEditException("bad encoded array size")
            }
            var p = afterCount
            repeat(count) {
                p = dexWalkEncodedValue(
                    bytes, p, sites, stringCount, depth + 1, methodTypeSites,
                    typeSites, typeCount, methodValueSites, fieldValueSites,
                    methodCount, fieldCount, protoCount
                )
            }
            p
        }
        0x1d -> dexWalkEncodedAnnotation(
            bytes, payloadPos, sites, stringCount, depth + 1, methodTypeSites,
            typeSites, typeCount, methodValueSites, fieldValueSites,
            methodCount, fieldCount, protoCount
        )
        0x1e -> payloadPos // null: no payload
        0x1f -> payloadPos // boolean: value_arg is the value
        else -> throw DexEditException("unknown encoded value type: $valueType")
    }
}

/** Walk one encoded_annotation at [pos] (type_idx, then member
 *  name_idx + value pairs), collecting string sites, and return
 *  the position just past it. Member names are uleb128 string
 *  indices. The annotation TYPE itself is a uleb128 type index:
 *  when [typeSites] is non-null it is collected too (a type
 *  insert must remap it). */
private fun dexWalkEncodedAnnotation(
    bytes: ByteArray,
    pos: Int,
    sites: MutableList<DexStringSite>,
    stringCount: Int,
    depth: Int,
    methodTypeSites: MutableList<Triple<Int, Int, Int>>? = null,
    typeSites: MutableList<DexStringSite>? = null,
    typeCount: Int = 0,
    // v0.1.47: VALUE_METHOD / VALUE_FIELD / VALUE_ENUM sites, same
    // shape as dexWalkEncodedValue.
    methodValueSites: MutableList<Triple<Int, Int, Int>>? = null,
    fieldValueSites: MutableList<Triple<Int, Int, Int>>? = null,
    methodCount: Int = 0,
    fieldCount: Int = 0,
    // v0.1.97: proto table size, threaded to dexWalkEncodedValue.
    protoCount: Int = 0
): Int {
    if (depth > DEX_MAX_ENCODED_DEPTH) {
        throw DexEditException("encoded annotation nested too deep")
    }
    val (typeIdx, afterType) = dexReadUleb128(bytes, pos)
    if (typeSites != null) {
        if (typeIdx < 0 || typeIdx >= typeCount) {
            throw DexEditException("annotation type index out of range: $typeIdx")
        }
        typeSites.add(
            DexStringSite(pos, DexSiteKind.ULEB, typeIdx, afterType - pos)
        )
    }
    val (count, afterCount) = dexReadUleb128(bytes, afterType)
    if (count < 0 || count > 10_000) {
        throw DexEditException("bad encoded annotation size")
    }
    var p = afterCount
    repeat(count) {
        val namePos = p
        val (nameIdx, afterName) = dexReadUleb128(bytes, p)
        if (nameIdx < 0 || nameIdx >= stringCount) {
            throw DexEditException("annotation member name index out of range: $nameIdx")
        }
        sites.add(DexStringSite(namePos, DexSiteKind.ULEB, nameIdx, afterName - namePos))
        p = afterName
        p = dexWalkEncodedValue(
            bytes, p, sites, stringCount, depth + 1, methodTypeSites,
            typeSites, typeCount, methodValueSites, fieldValueSites,
            methodCount, fieldCount, protoCount
        )
    }
    return p
}

/** Walk one annotation_item at [itemOff] (visibility byte, then an
 *  encoded_annotation), collecting string sites. Shared items are
 *  walked once ([seen] dedupes). */
private fun dexWalkAnnotationItem(
    bytes: ByteArray,
    itemOff: Int,
    sites: MutableList<DexStringSite>,
    seen: MutableSet<Int>,
    stringCount: Int,
    methodTypeSites: MutableList<Triple<Int, Int, Int>>? = null,
    typeSites: MutableList<DexStringSite>? = null,
    typeCount: Int = 0,
    // v0.1.47: VALUE_METHOD / VALUE_FIELD / VALUE_ENUM sites, same
    // shape as dexWalkEncodedValue.
    methodValueSites: MutableList<Triple<Int, Int, Int>>? = null,
    fieldValueSites: MutableList<Triple<Int, Int, Int>>? = null,
    methodCount: Int = 0,
    fieldCount: Int = 0,
    // v0.1.97: proto table size, threaded to dexWalkEncodedAnnotation.
    protoCount: Int = 0
) {
    if (itemOff == 0 || !seen.add(itemOff)) return
    // v0.1.97: a negative offset is corrupt, not the file header —
    // itemOff + 1 wraps to 0 for Int.MAX_VALUE too, so check the
    // sign first instead of only comparing against the size.
    if (itemOff < 0 || itemOff + 1 > bytes.size) {
        throw DexEditException("annotation offset out of bounds")
    }
    dexWalkEncodedAnnotation(
        bytes, itemOff + 1, sites, stringCount, 0, methodTypeSites,
        typeSites, typeCount, methodValueSites, fieldValueSites,
        methodCount, fieldCount, protoCount
    )
}

/** Walk one encoded_array at [arrayOff] (uleb128 count, then
 *  values), collecting string sites. Used for call_site arrays
 *  and static_values arrays. Shared arrays are walked once.
 *  Returns the position just past the array (v0.1.47: the delete
 *  code needs the span to cut a static_values array). */
private fun dexWalkEncodedArray(
    bytes: ByteArray,
    arrayOff: Int,
    sites: MutableList<DexStringSite>,
    seen: MutableSet<Int>,
    stringCount: Int,
    methodTypeSites: MutableList<Triple<Int, Int, Int>>? = null,
    typeSites: MutableList<DexStringSite>? = null,
    typeCount: Int = 0,
    // v0.1.47: VALUE_METHOD / VALUE_FIELD / VALUE_ENUM sites, same
    // shape as dexWalkEncodedValue.
    methodValueSites: MutableList<Triple<Int, Int, Int>>? = null,
    fieldValueSites: MutableList<Triple<Int, Int, Int>>? = null,
    methodCount: Int = 0,
    fieldCount: Int = 0,
    // v0.1.97: proto table size, threaded to dexWalkEncodedValue.
    protoCount: Int = 0
): Int {
    if (arrayOff == 0 || !seen.add(arrayOff)) return arrayOff
    // v0.1.97: a negative offset is corrupt (a u32 file offset
    // >= 0x80000000 arrives here negative).
    if (arrayOff < 0 || arrayOff >= bytes.size) {
        throw DexEditException("encoded array offset out of bounds")
    }
    val (count, afterCount) = dexReadUleb128(bytes, arrayOff)
    if (count < 0 || count > 10_000) {
        throw DexEditException("bad encoded array size")
    }
    var p = afterCount
    repeat(count) {
        p = dexWalkEncodedValue(
            bytes, p, sites, stringCount, 0, methodTypeSites,
            typeSites, typeCount, methodValueSites, fieldValueSites,
            methodCount, fieldCount, protoCount
        )
    }
    return p
}

/** Walk one debug_info item at [debugOff], collecting string
 *  sites: parameter names (uleb128p1, stored value is index+1)
 *  and DBG_SET_FILE (0x09) source file names (uleb128). Line
 *  numbers are not string indices and are left alone. Shared
 *  debug items are walked once. */
private fun dexWalkDebugInfo(
    bytes: ByteArray,
    debugOff: Int,
    sites: MutableList<DexStringSite>,
    seen: MutableSet<Int>,
    stringCount: Int
) {
    if (debugOff == 0 || !seen.add(debugOff)) return
    // v0.1.97: a negative offset is corrupt (a u32 file offset
    // >= 0x80000000 arrives here negative).
    if (debugOff < 0 || debugOff >= bytes.size) {
        throw DexEditException("debug info offset out of bounds")
    }
    var p = debugOff
    val (_, afterLine) = dexReadUleb128(bytes, p)
    p = afterLine
    val (paramCount, afterCount) = dexReadUleb128(bytes, p)
    p = afterCount
    if (paramCount < 0 || paramCount > 10_000) {
        throw DexEditException("bad debug info parameter count")
    }
    repeat(paramCount) {
        val (stored, afterName) = dexReadUleb128(bytes, p)
        if (stored != 0) {
            val idx = stored - 1
            if (idx < 0 || idx >= stringCount) {
                throw DexEditException("debug parameter name index out of range: $idx")
            }
            sites.add(DexStringSite(p, DexSiteKind.ULEB_P1, idx, afterName - p))
        }
        p = afterName
    }
    var steps = 0
    while (true) {
        if (p >= bytes.size) {
            throw DexEditException("debug info runs past end of file")
        }
        if (steps++ > 1_000_000) {
            throw DexEditException("debug info too long")
        }
        val op = bytes[p].toInt() and 0xFF
        p++
        when (op) {
            0x00 -> break // DBG_END_SEQUENCE
            0x01 -> { // DBG_ADVANCE_PC
                val (_, q) = dexReadUleb128(bytes, p)
                p = q
            }
            0x02 -> { // DBG_ADVANCE_LINE
                val (_, q) = dexReadSleb128(bytes, p)
                p = q
            }
            0x03, 0x04 -> { // DBG_START_LOCAL / START_LOCAL_EXTENDED
                repeat(if (op == 0x03) 3 else 4) {
                    val (_, q) = dexReadUleb128(bytes, p)
                    p = q
                }
            }
            0x05, 0x06 -> { // DBG_END_LOCAL / RESTART_LOCAL
                val (_, q) = dexReadUleb128(bytes, p)
                p = q
            }
            0x07, 0x08 -> Unit // DBG_SET_PROLOGUE_END / SET_EPILOGUE_BEGIN
            0x09 -> { // DBG_SET_FILE
                val (idx, q) = dexReadUleb128(bytes, p)
                if (idx < 0 || idx >= stringCount) {
                    throw DexEditException("debug source file index out of range: $idx")
                }
                sites.add(DexStringSite(p, DexSiteKind.ULEB, idx, q - p))
                p = q
            }
            else -> Unit // 0x0A..0xFF: special opcodes, no payload
        }
    }
}

/** Collect the const-string sites of one code item at [codeOff]:
 *  opcode 0x1a (21c, 16-bit index) and 0x1b (31c, 32-bit index).
 *  The index field sits at codeOff + 16 + pc * 2 + 2.
 *  v0.1.44: when [typeSites] is non-null, the type references
 *  are collected too — 0x1c check-cast, 0x1f const-class, 0x20
 *  instance-of, 0x22 new-instance (21c/22c, type index at pc+1),
 *  0x23 new-array (22c, type index at pc+1) and 0x24
 *  filled-new-array / 0x25 filled-new-array/range (35c/3rc,
 *  type index at pc+1) — as U16 type sites; and when
 *  [protoCodeSites] is non-null, the proto references of
 *  invoke-polymorphic 0xfa (45cc) / 0xfb (4rcc) — proto index at
 *  pc+3 (the 4th unit; v0.1.97 fixed the v0.1.44 pc+2 read,
 *  which collected the register nibbles as a proto) — as
 *  (position, width 2, proto index). v0.1.46: the proto
 *  reference of const-method-type 0xff (21c) — proto index at
 *  pc+1, NOT pc+3 — goes into the same list, so a proto only
 *  referenced by a 0xff instruction counts as live.
 *  v0.1.47: when [methodCodeSites] is non-null, the method
 *  references of invoke 0x6e-0x72 (35c) / 0x74-0x78 (3rc) /
 *  invoke-polymorphic 0xfa (45cc) — method index at pc+1 for
 *  all three shapes — and when [fieldCodeSites] is non-null,
 *  the field references of iget/iput/sget/sput 0x52-0x6d
 *  (22c/21c, field index at pc+1). A method/field delete
 *  counts these as references. */
private fun dexCollectCodeSites(
    bytes: ByteArray,
    codeOff: Int,
    sites: MutableList<DexStringSite>,
    stringCount: Int,
    typeSites: MutableList<DexStringSite>? = null,
    typeCount: Int = 0,
    protoCodeSites: MutableList<Triple<Int, Int, Int>>? = null,
    // v0.1.47: method / field references in code, same
    // (position, width, index) shape as protoCodeSites.
    methodCodeSites: MutableList<Triple<Int, Int, Int>>? = null,
    fieldCodeSites: MutableList<Triple<Int, Int, Int>>? = null,
    methodCount: Int = 0,
    fieldCount: Int = 0,
    // v0.1.97: proto table size, for range-checking the proto
    // indices collected below (0 when the caller does not care).
    protoCount: Int = 0
) {
    if (codeOff + 16 > bytes.size) {
        throw DexEditException("code offset out of bounds")
    }
    val insnsSize = dexReadU32(bytes, codeOff + 12)
    if (insnsSize < 0 || insnsSize > 1_000_000 ||
        codeOff + 16 + insnsSize.toLong() * 2 > bytes.size
    ) {
        throw DexEditException("code size out of bounds")
    }
    val insns = IntArray(insnsSize)
    for (i in 0 until insnsSize) {
        val off = codeOff + 16 + i * 2
        insns[i] = (bytes[off].toInt() and 0xFF) or
            ((bytes[off + 1].toInt() and 0xFF) shl 8)
    }
    dexScanInsns(insns) { pc, op ->
        when (op) {
            0x1a -> {
                val index = insns[pc + 1]
                if (index < 0 || index >= stringCount) {
                    throw DexEditException("const-string index out of range: $index")
                }
                sites.add(
                    DexStringSite(
                        codeOff + 16 + pc * 2 + 2, DexSiteKind.U16, index, 0
                    )
                )
            }
            0x1b -> {
                val index = insns[pc + 1] or (insns[pc + 2] shl 16)
                if (index < 0 || index >= stringCount) {
                    throw DexEditException("const-string/jumbo index out of range: $index")
                }
                sites.add(
                    DexStringSite(
                        codeOff + 16 + pc * 2 + 2, DexSiteKind.U32, index, 0
                    )
                )
            }
            0x1c, 0x1f, 0x20, 0x22, 0x23, 0x24, 0x25 -> {
                if (typeSites != null) {
                    val index = insns[pc + 1]
                    if (index < 0 || index >= typeCount) {
                        throw DexEditException("code type index out of range: $index")
                    }
                    typeSites.add(
                        DexStringSite(
                            codeOff + 16 + pc * 2 + 2, DexSiteKind.U16, index, 0
                        )
                    )
                }
            }
            0xfa, 0xfb -> {
                // v0.1.97: proto at pc+3 (45cc/4rcc 4th unit),
                // range-checked like every other code operand —
                // the v0.1.44 code read pc+2 (registers) unchecked.
                if (protoCodeSites != null) {
                    val index = insns[pc + 3]
                    if (index < 0 || index >= protoCount) {
                        throw DexEditException("code proto index out of range: $index")
                    }
                    protoCodeSites.add(
                        Triple(codeOff + 16 + (pc + 3) * 2, 2, index)
                    )
                }
            }
            0xff -> {
                // v0.1.46: const-method-type is 21c, two units —
                // the proto index sits at pc+1, not pc+3 like
                // the 45cc/4rcc invoke-polymorphic pair above.
                if (protoCodeSites != null) {
                    val index = insns[pc + 1]
                    if (index < 0 || index >= protoCount) {
                        throw DexEditException("code proto index out of range: $index")
                    }
                    protoCodeSites.add(
                        Triple(codeOff + 16 + (pc + 1) * 2, 2, index)
                    )
                }
            }
            in 0x6e..0x72, in 0x74..0x78, 0xfa -> {
                // v0.1.47: invoke method index at pc+1 for 35c,
                // 3rc and 45cc alike (0xfa's proto is at pc+3,
                // not here).
                if (methodCodeSites != null) {
                    val index = insns[pc + 1]
                    if (index < 0 || index >= methodCount) {
                        throw DexEditException("invoke method index out of range: $index")
                    }
                    methodCodeSites.add(
                        Triple(codeOff + 16 + (pc + 1) * 2, 2, index)
                    )
                }
            }
            in 0x52..0x6d -> {
                // v0.1.47: iget/iput/sget/sput field index at
                // pc+1 (22c/21c).
                if (fieldCodeSites != null) {
                    val index = insns[pc + 1]
                    if (index < 0 || index >= fieldCount) {
                        throw DexEditException("field access index out of range: $index")
                    }
                    fieldCodeSites.add(
                        Triple(codeOff + 16 + (pc + 1) * 2, 2, index)
                    )
                }
            }
        }
    }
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
    // v0.1.43: the end offset of every class_data item — a
    // widening splice pads at the END OF THE SECTION (after the
    // last item), never in the middle of it: the section must
    // stay contiguous (dexdump walks it), and a pad after the
    // widened item derails the walk ("Static/instance field not
    // in expected list", caught 2026-12-06 by dexdump on the
    // E2E repack; probeC pads at the section end and passes).
    val classDataItemEnds = ArrayList<Int>()
    // v0.1.43: (payload position, payload width, proto index) of
    // every VALUE_METHOD_TYPE (0x15) encoded value — a proto
    // insert must remap these too (method_ids are not the only
    // proto references). The real dex has none; synthetic tests
    // cover this path.
    val methodTypeSites = ArrayList<Triple<Int, Int, Int>>()
    // v0.1.44: every place in the file that holds a TYPE index
    // (proto return, type_list entries, field type, method class,
    // class_def class/superclass, annotation type, VALUE_TYPE
    // payloads, code const-class / new-instance / check-cast /
    // filled-new-array), as (pos, kind, oldIndex, width) — the
    // same shape as a string site, so the remap can reuse the
    // splice machinery. A type insert remaps all of these.
    val typeSites = ArrayList<DexStringSite>()
    // v0.1.44: (instruction unit position, width, proto index)
    // of every invoke-polymorphic (0xfa) / -range (0xfb)
    // instruction — a proto insert or delete must remap these
    // too (v0.1.43 missed them; the real dex has none, synthetic
    // tests cover this path). The position is the file offset of
    // the proto index field (codeOff + 16 + (pc+3)*2). v0.1.46:
    // const-method-type (0xff, 21c) joins the same list — its
    // proto index sits at pc+1 (codeOff + 16 + (pc+1)*2), and a
    // proto only referenced by a 0xff counts as live.
    val protoCodeSites = ArrayList<Triple<Int, Int, Int>>()
    // v0.1.47: (instruction unit position, width, method index)
    // of every invoke (0x6e-0x72, 0x74-0x78, 0xfa) — the method
    // index sits at pc+1 for all three shapes — and the same
    // shape for every field read/write (0x52-0x6d, field index
    // at pc+1). A method/field delete counts these as references.
    val methodCodeSites = ArrayList<Triple<Int, Int, Int>>()
    val fieldCodeSites = ArrayList<Triple<Int, Int, Int>>()
    // v0.1.47: (payload position, width, method index) of every
    // VALUE_METHOD (0x1a) encoded value, and the same shape for
    // VALUE_FIELD (0x19) / VALUE_ENUM (0x1b) payloads — a method
    // or field only named in an annotation still counts as used.
    val methodValueSites = ArrayList<Triple<Int, Int, Int>>()
    val fieldValueSites = ArrayList<Triple<Int, Int, Int>>()
    // v0.1.47: method/field indices named by method_handle_ids
    // entries (map 0x0008): kinds 4-8 name a method, kinds 0-3
    // name a field. Positions are not kept: v0.1.47 never remaps
    // them, it only counts.
    val handleMethodRefs = ArrayList<Int>()
    val handleFieldRefs = ArrayList<Int>()
    // v0.1.73: the same entries as (position, width, index)
    // triples, so an id-table reorder can remap them in place
    // (the index sits at record +4, a u16).
    val handleMethodSites = ArrayList<Triple<Int, Int, Int>>()
    val handleFieldSites = ArrayList<Triple<Int, Int, Int>>()
    // Starts of every section we know about, for finding where the
    // string region ends.
    val sectionStarts = ArrayList<Int>()
    // v0.1.40: every place in the file that holds a string index
    // (id tables, code, annotations, debug info, call sites,
    // static values), so a pool reorder can remap them all.
    val stringSites = ArrayList<DexStringSite>()
}

private fun dexWalkOffsets(
    bytes: ByteArray,
    header: DexHeader,
    items: List<DexStringItem>,
    // v0.1.97: the proto bound for the range checks below. Normally
    // the header count — except in dexDeleteProto, where the header
    // was already decremented but the method-type / code proto sites
    // still hold pre-remap indices (up to the old count - 1), so
    // the caller passes the old count instead.
    protoCountOverride: Int = -1
): DexOffsetWalk {
    val walk = DexOffsetWalk()
    // The proto bound for the checks below: the header count,
    // unless the caller says the operands still use an older one.
    val protoBound =
        if (protoCountOverride >= 0) protoCountOverride else header.protoIdsSize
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

    // v0.1.40: one string index site in an id table (always a
    // fixed u32). An out-of-range index means the file is corrupt,
    // not a site to remap.
    fun addStringSite(pos: Int, idx: Int) {
        if (idx < 0 || idx >= header.stringIdsSize) {
            throw DexEditException("string index out of range: $idx")
        }
        walk.stringSites.add(DexStringSite(pos, DexSiteKind.U32, idx, 0))
    }

    // v0.1.44: one type index site. An out-of-range index means
    // the file is corrupt, not a site to remap.
    fun addTypeSite(pos: Int, kind: DexSiteKind, idx: Int, width: Int = 0) {
        if (idx < 0 || idx >= header.typeIdsSize) {
            throw DexEditException("type index out of range: $idx")
        }
        walk.typeSites.add(DexStringSite(pos, kind, idx, width))
    }

    // type_ids: descriptor_idx (u32 at +0).
    for (i in 0 until header.typeIdsSize) {
        addStringSite(header.typeIdsOff + i * 4, dexReadU32(bytes, header.typeIdsOff + i * 4))
    }
    // proto_ids: shorty_idx (u32 at +0).
    for (i in 0 until header.protoIdsSize) {
        addStringSite(header.protoIdsOff + i * 12, dexReadU32(bytes, header.protoIdsOff + i * 12))
    }
    // field_ids: name_idx (u32 at +4).
    for (i in 0 until header.fieldIdsSize) {
        addStringSite(header.fieldIdsOff + i * 8 + 4, dexReadU32(bytes, header.fieldIdsOff + i * 8 + 4))
    }
    // method_ids: name_idx (u32 at +4).
    for (i in 0 until header.methodIdsSize) {
        addStringSite(header.methodIdsOff + i * 8 + 4, dexReadU32(bytes, header.methodIdsOff + i * 8 + 4))
    }

    // v0.1.44: type index sites in the id tables — proto return
    // (u32 at +4), field class (u16 at +0) AND field type (u16 at
    // +2), method class (u16 at +0). A type insert remaps all of
    // these. A field record is class@+0, type@+2, name@+4 — only
    // collecting +0 remaps the class but leaves the type stale,
    // so the field reads back with the wrong type after an insert
    // (caught 2026-12-06 by the v0.1.44 harness: "field names
    // changed after edit").
    for (i in 0 until header.protoIdsSize) {
        addTypeSite(
            header.protoIdsOff + i * 12 + 4, DexSiteKind.U32,
            dexReadU32(bytes, header.protoIdsOff + i * 12 + 4)
        )
    }
    for (i in 0 until header.fieldIdsSize) {
        addTypeSite(
            header.fieldIdsOff + i * 8, DexSiteKind.U16,
            dexReadU16(bytes, header.fieldIdsOff + i * 8)
        )
        addTypeSite(
            header.fieldIdsOff + i * 8 + 2, DexSiteKind.U16,
            dexReadU16(bytes, header.fieldIdsOff + i * 8 + 2)
        )
    }
    for (i in 0 until header.methodIdsSize) {
        addTypeSite(
            header.methodIdsOff + i * 8, DexSiteKind.U16,
            dexReadU16(bytes, header.methodIdsOff + i * 8)
        )
    }

    // proto_ids: parameters_off is the only offset in the record.
    for (i in 0 until header.protoIdsSize) {
        val pos = header.protoIdsOff + i * 12 + 8
        addFixedU32(pos, dexReadU32(bytes, pos))
    }

    // v0.1.44: every type_list entry is a u16 type index. The
    // lists are collected from three places and deduped by list
    // offset (a proto's parameter list and an interface list can
    // be the same physical list, and the map section walk reads
    // each list once already): the contiguous TYPE_LIST section
    // from the map, every proto's parameters_off, and every
    // class_def's interfaces_off.
    val seenTypeLists = HashSet<Int>()
    fun addTypeListEntries(off: Int) {
        if (off == 0 || !seenTypeLists.add(off)) return
        val size = dexReadU32(bytes, off)
        if (size < 0 || size > 10_000 || off + 4 + size.toLong() * 2 > bytes.size) {
            throw DexEditException("bad type list size")
        }
        for (j in 0 until size) {
            val pos = off + 4 + j * 2
            addTypeSite(pos, DexSiteKind.U16, dexReadU16(bytes, pos))
        }
    }
    if (header.mapOff != 0) {
        val section = dexMapEntry(bytes, header.mapOff, 0x1001)
        if (section != null) {
            val (listSize, listOff) = section
            var pos = listOff
            for (k in 0 until listSize) {
                if (pos < 0 || pos + 4 > bytes.size) {
                    throw DexEditException("type list section is not contiguous")
                }
                addTypeListEntries(pos)
                val cnt = dexReadU32(bytes, pos)
                pos += 4 + cnt * 2
                if (k + 1 < listSize) pos = (pos + 3) / 4 * 4
            }
        }
    }
    for (i in 0 until header.protoIdsSize) {
        addTypeListEntries(dexReadU32(bytes, header.protoIdsOff + i * 12 + 8))
    }

    // class_defs: interfaces_off, annotations_off, class_data_off,
    // static_values_off (at +12, +20, +24, +28).
    val classDataOffs = ArrayList<Int>(header.classDefsSize)
    val annotationsOffs = ArrayList<Int>(header.classDefsSize)
    val staticValuesOffs = ArrayList<Int>(header.classDefsSize)
    for (i in 0 until header.classDefsSize) {
        val base = header.classDefsOff + i * 32
        // v0.1.44: class_idx (u32 at +0) and superclass_idx (u32
        // at +8, NO_INDEX is -1) are type indices too. +4 is
        // access_flags, not the superclass — reading it as a type
        // index breaks the walk on any class with flags >= the
        // type count (e.g. PUBLIC SYNTHETIC 0x1001 on the real
        // dex, caught 2026-12-06 by the v0.1.44 harness).
        addTypeSite(base, DexSiteKind.U32, dexReadU32(bytes, base))
        val superIdx = dexReadU32(bytes, base + 8)
        if (superIdx != -1) {
            addTypeSite(base + 8, DexSiteKind.U32, superIdx)
        }
        addFixedU32(base + 12, dexReadU32(bytes, base + 12))
        // v0.1.44: the interfaces list holds type indices.
        addTypeListEntries(dexReadU32(bytes, base + 12))
        // v0.1.40: source_file_idx (u32 at +16); NO_INDEX is -1.
        val sourceIdx = dexReadU32(bytes, base + 16)
        if (sourceIdx != -1) addStringSite(base + 16, sourceIdx)
        val annOff = dexReadU32(bytes, base + 20)
        addFixedU32(base + 20, annOff)
        val dataOff = dexReadU32(bytes, base + 24)
        addFixedU32(base + 24, dataOff)
        val staticOff = dexReadU32(bytes, base + 28)
        addFixedU32(base + 28, staticOff)
        if (dataOff != 0) classDataOffs.add(dataOff)
        if (annOff != 0) annotationsOffs.add(annOff)
        if (staticOff != 0) staticValuesOffs.add(staticOff)
    }

    // class_data items: walk the entries, collect every code_off
    // (uleb128) and every code item's debug_info_off (fixed u32).
    val seenClassData = HashSet<Int>()
    val seenCode = HashSet<Int>()
    val seenDebug = HashSet<Int>()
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
                    val debugOff = dexReadU32(bytes, codeOff + 8)
                    addFixedU32(codeOff + 8, debugOff)
                    // v0.1.40: const-string sites in this code item,
                    // and string sites in its debug_info. v0.1.44:
                    // type sites and invoke-polymorphic proto sites
                    // in the same code item. v0.1.47: method and
                    // field references in the same code item.
                    dexCollectCodeSites(
                        bytes, codeOff, walk.stringSites, header.stringIdsSize,
                        walk.typeSites, header.typeIdsSize, walk.protoCodeSites,
                        walk.methodCodeSites, walk.fieldCodeSites,
                        header.methodIdsSize, header.fieldIdsSize,
                        protoBound
                    )
                    dexWalkDebugInfo(bytes, debugOff, walk.stringSites, seenDebug, header.stringIdsSize)
                }
            }
        }
        // v0.1.43: p is the item end once the methods are parsed.
        walk.classDataItemEnds.add(p)
    }

    // annotations: one directory per class that has any.
    val seenSets = HashSet<Int>()
    val seenRefLists = HashSet<Int>()
    val seenAnnotationItems = HashSet<Int>()
    val seenEncodedArrays = HashSet<Int>()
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
            val itemOff = dexReadU32(bytes, pos)
            addFixedU32(pos, itemOff)
            // v0.1.40: the annotation item itself holds string
            // indices (member names, VALUE_STRING values).
            // v0.1.44: and type indices (annotation type, VALUE_TYPE).
            // v0.1.47: and method/field indices (VALUE_METHOD,
            // VALUE_FIELD, VALUE_ENUM payloads).
            dexWalkAnnotationItem(
                bytes, itemOff, walk.stringSites,
                seenAnnotationItems, header.stringIdsSize,
                walk.methodTypeSites, walk.typeSites, header.typeIdsSize,
                walk.methodValueSites, walk.fieldValueSites,
                header.methodIdsSize, header.fieldIdsSize,
                protoBound
            )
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

    // v0.1.40: static_values encoded arrays hold string indices
    // too (VALUE_STRING values inside them). v0.1.44: and type
    // indices (annotation types, VALUE_TYPE values). v0.1.47:
    // and method/field indices (VALUE_METHOD / VALUE_FIELD /
    // VALUE_ENUM payloads).
    for (staticOff in staticValuesOffs) {
        dexWalkEncodedArray(
            bytes, staticOff, walk.stringSites,
            seenEncodedArrays, header.stringIdsSize,
            walk.methodTypeSites, walk.typeSites, header.typeIdsSize,
            walk.methodValueSites, walk.fieldValueSites,
            header.methodIdsSize, header.fieldIdsSize,
            protoBound
        )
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
        // v0.1.47: the method_handle id table (0x0008) names
        // methods (kinds 4-8) and fields (kinds 0-3) — a method
        // or field only named here still counts as used.
        var handleOff = 0
        var handleCount = 0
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
            if (type == 0x0008) {
                handleOff = off
                handleCount = size
            }
        }
        if (callSiteOff != 0) {
            if (callSiteOff + callSiteCount.toLong() * 4 > bytes.size) {
                throw DexEditException("call site table out of bounds")
            }
            for (i in 0 until callSiteCount) {
                val pos = callSiteOff + i * 4
                val arrayOff = dexReadU32(bytes, pos)
                addFixedU32(pos, arrayOff)
                // v0.1.40: the call_site encoded array holds string
                // indices (VALUE_STRING values inside it).
                // v0.1.44: and type indices. v0.1.47: and
                // method/field indices.
                dexWalkEncodedArray(
                    bytes, arrayOff, walk.stringSites,
                    seenEncodedArrays, header.stringIdsSize,
                    walk.methodTypeSites, walk.typeSites, header.typeIdsSize,
                    walk.methodValueSites, walk.fieldValueSites,
                    header.methodIdsSize, header.fieldIdsSize,
                    protoBound
                )
            }
        }
        if (handleOff != 0) {
            if (handleOff + handleCount.toLong() * 8 > bytes.size) {
                throw DexEditException("method handle table out of bounds")
            }
            for (i in 0 until handleCount) {
                val base = handleOff + i * 8
                val kind = dexReadU16(bytes, base)
                val index = dexReadU16(bytes, base + 4)
                // +2 is reserved, +6 is the unused field_id (v0.1.46
                // probe: all zero on the real dex).
                when (kind) {
                    in 0..3 -> {
                        if (index < 0 || index >= header.fieldIdsSize) {
                            throw DexEditException("method handle field index out of range: $index")
                        }
                        walk.handleFieldRefs.add(index)
                        walk.handleFieldSites.add(Triple(base + 4, 2, index))
                    }
                    in 4..8 -> {
                        if (index < 0 || index >= header.methodIdsSize) {
                            throw DexEditException("method handle method index out of range: $index")
                        }
                        walk.handleMethodRefs.add(index)
                        walk.handleMethodSites.add(Triple(base + 4, 2, index))
                    }
                    else -> throw DexEditException("bad method handle kind: $kind")
                }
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
// v0.1.40 reorder: re-sort the string_ids table by the new values
// and remap every string index site old -> new. [mid] is the bytes
// after Phase A (the region rebuild, when the edited item changed
// size; otherwise the original bytes): the pool is still in old
// order there, only the edited value is new. [items] are the
// string_data items of [mid], indexed by old pool index. All byte
// replacements are sorted by original file position and spliced
// into a new file in one pass; after splicing, every stored offset
// is recomputed through the position map, and any offset landing
// inside a replaced range refuses the edit.
// ------------------------------------------------------------------

/** Minimal uleb128 bytes for [value]. */
private fun dexUlebBytes(value: Int): ByteArray {
    val buf = ByteArray(dexUleb128Size(value))
    dexWriteUleb128(buf, 0, value)
    return buf
}

/** Whether [value] fits in [bytes] fixed little-endian bytes. */
private fun dexFitsInBytes(value: Int, bytes: Int): Boolean {
    if (bytes <= 0 || bytes > 4) return false
    return value ushr (bytes * 8) == 0
}

/** Smallest fixed little-endian byte count holding [value]. */
private fun dexBytesNeeded(value: Int): Int {
    var n = 1
    while (n < 4 && value ushr (n * 8) != 0) n++
    return n
}

/** One byte replacement inside the file: replace [oldLen] bytes at
 *  [pos] with [newBytes]. */
private data class DexSplice(val pos: Int, val oldLen: Int, val newBytes: ByteArray)

private fun dexReadU16(bytes: ByteArray, off: Int): Int {
    if (off < 0 || off + 2 > bytes.size) {
        throw DexEditException("dex offset out of bounds: $off")
    }
    return (bytes[off].toInt() and 0xFF) or ((bytes[off + 1].toInt() and 0xFF) shl 8)
}

private fun dexWriteU16(bytes: ByteArray, off: Int, value: Int) {
    if (off < 0 || off + 2 > bytes.size) {
        throw DexEditException("dex offset out of bounds: $off")
    }
    bytes[off] = (value and 0xFF).toByte()
    bytes[off + 1] = ((value ushr 8) and 0xFF).toByte()
}

// ------------------------------------------------------------------
// v0.1.43 generic insert: splice new bytes in anywhere in the file
// (a proto record, a type_list, a string table entry, a string_data
// item), shifting every stored offset through the same position
// map the reorder uses. Extracted from dexReorderAndRemap so both
// paths share one assembly and one offset shift; the reorder
// path's behaviour is unchanged (its splices never move a table,
// so the header table offsets map to themselves there).
// ------------------------------------------------------------------

/**
 * Shared splice core: sort + overlap-check the splices, assemble
 * the output in one pass, shift every stored offset through the
 * position map, and rewrite the header table offsets. The caller
 * does its own extra writes (string_ids table, in-place sites)
 * with the returned map, then fixes the checksums last.
 *
 * [keepOffsetValues]: the original offsets of sections being
 * extended or cut at their own start (a table insert at position
 * 0, or a delete that cuts the first item of a section): those
 * header values stay put — the inserted record IS the new first
 * entry, or the next item slides into the cut one's place —
 * while every other offset at or past the splice point shifts.
 * Empty for ordinary splices. v0.1.47: a set, not one value —
 * dexDeleteClass can cut the first item of several sections
 * (class_data, code, annotations, encoded arrays) in one pass.
 */
private fun dexAssembleSplices(
    bytes: ByteArray,
    header: DexHeader,
    walk: DexOffsetWalk,
    splices: List<DexSplice>,
    keepOffsetValues: Set<Int> = emptySet(),
    // v0.1.44: when a splice deletes a whole record, the fixed
    // u32 fields inside the deleted range are gone with it and
    // must not be written (their positions no longer exist).
    // v0.1.47: a list — a class delete cuts several ranges at once.
    dropFixedU32Ranges: List<IntRange> = emptyList()
): Pair<ByteArray, (Int) -> Int> {
    val ordered = splices.sortedBy { it.pos }
    for (i in 0 until ordered.size - 1) {
        if (ordered[i].pos + ordered[i].oldLen > ordered[i + 1].pos) {
            throw DexEditException("overlapping string index edits")
        }
    }
    val totalDelta = ordered.sumOf { it.newBytes.size - it.oldLen }
    // Position map: where an original file position lands in the
    // output. A stored offset landing inside a replaced range
    // refuses the edit instead of writing a broken file.
    val mapPosition: (Int) -> Int = { p ->
        for (s in ordered) {
            if (p >= s.pos && p < s.pos + s.oldLen) {
                throw DexEditException("stored offset points inside a rewritten string index")
            }
        }
        var d = 0
        for (s in ordered) {
            if (s.pos + s.oldLen <= p) d += s.newBytes.size - s.oldLen
        }
        p + d
    }
    // Assemble the output in one pass.
    val out = ByteArray(bytes.size + totalDelta)
    var srcPos = 0
    var dstPos = 0
    for (s in ordered) {
        bytes.copyInto(out, dstPos, srcPos, s.pos)
        dstPos += s.pos - srcPos
        s.newBytes.copyInto(out, dstPos)
        dstPos += s.newBytes.size
        srcPos = s.pos + s.oldLen
    }
    bytes.copyInto(out, dstPos, srcPos, bytes.size)
    // Header: file size grows by the splice delta; data grows only
    // by the splices inside the data section; every table offset
    // moves with its section.
    fun mapHeaderOffset(value: Int): Int {
        if (value == 0) return 0
        if (value in keepOffsetValues) return value
        return mapPosition(value)
    }
    dexWriteU32(out, 32, out.size)
    dexWriteU32(out, 60, mapHeaderOffset(header.stringIdsOff))
    dexWriteU32(out, 68, mapHeaderOffset(header.typeIdsOff))
    dexWriteU32(out, 76, mapHeaderOffset(header.protoIdsOff))
    dexWriteU32(out, 84, mapHeaderOffset(header.fieldIdsOff))
    dexWriteU32(out, 92, mapHeaderOffset(header.methodIdsOff))
    dexWriteU32(out, 100, mapHeaderOffset(header.classDefsOff))
    var dataDelta = 0
    for (s in ordered) {
        if (s.pos >= header.dataOff) dataDelta += s.newBytes.size - s.oldLen
    }
    dexWriteU32(out, 104, header.dataSize + dataDelta)
    dexWriteU32(out, 108, mapHeaderOffset(header.dataOff))
    if (header.mapOff != 0) dexWriteU32(out, 52, mapPosition(header.mapOff))
    if (header.linkOff != 0) dexWriteU32(out, 48, mapPosition(header.linkOff))
    // Every other stored offset. v0.1.44: the VALUE goes through
    // mapHeaderOffset too, not plain mapPosition — a section
    // start that a splice must keep (keepOffsetValues, e.g. a
    // proto table inserted at position 0) is a value as well as
    // a header field, and mapping it would corrupt the map entry
    // that points at it (the v0.1.43 insert-at-0 case wrote
    // protoIdsOff+12 into the map).
    for ((pos, value) in walk.fixedU32) {
        if (dropFixedU32Ranges.any { pos in it }) continue
        dexWriteU32(out, mapPosition(pos), mapHeaderOffset(value))
    }
    // uleb128 code_offs: same shift, but the byte width must not
    // change — unless a widening splice already rewrote this one
    // (the insert path), in which case the splice bytes stand.
    // A width change refuses the edit instead of writing a broken
    // file (v0.1.39 fail safe, kept for the reorder path).
    for ((pos, value, byteLen) in walk.codeOffs) {
        if (ordered.any { it.oldLen > 0 && pos >= it.pos && pos < it.pos + it.oldLen }) {
            continue
        }
        val newPos = mapPosition(pos)
        val newValue = if (value == 0) 0 else mapPosition(value)
        if (dexUleb128Size(newValue) != dexUleb128Size(value) ||
            byteLen != dexUleb128Size(value)
        ) {
            throw DexEditException("code offset would change uleb128 width")
        }
        dexWriteUleb128(out, newPos, newValue)
    }
    return out to mapPosition
}

/**
 * Splice list for a generic byte insert: the insert itself, plus a
 * fixed-point loop that widens any code_off whose shifted value
 * needs a wider uleb128 (the v0.1.39 fail safe would refuse the
 * whole edit; the real dex has exactly one such code_off,
 * 2097148, so refusing is not an option). A widening splice
 * shifts every byte after it by +1, which would break the 4-byte
 * alignment of the next section — so the section's end (after
 * the last class_data item) gets zero padding, bringing the
 * cumulative shift back to a multiple of 4. The pad must NOT go
 * at the widened item's end: the class_data section has to stay
 * contiguous (dexdump walks it), and a pad in the middle derails
 * the walk ("Static/instance field not in expected list",
 * caught 2026-12-06 by dexdump on the E2E repack; probeC pads
 * at the section end and passes).
 */
private fun dexBuildInsertSplices(
    walk: DexOffsetWalk,
    insertPos: Int,
    newBytes: ByteArray
): List<DexSplice> =
    dexBuildSplices(walk, listOf(DexSplice(insertPos, 0, newBytes)))

/**
 * Splice list for a generic byte deletion (v0.1.44): the mirror
 * of the insert builder. Deleting shifts every offset after it
 * DOWN, so a code_off sitting on a power-of-two boundary can
 * NARROW (4 bytes to 3, 2 bytes to 1) — the same fixed-point
 * loop rewrites it — and the same section-end padding keeps the
 * sections after the class_data section 4-byte aligned.
 */
private fun dexBuildDeleteSplices(
    walk: DexOffsetWalk,
    deletePos: Int,
    deleteLen: Int
): List<DexSplice> =
    dexBuildSplices(walk, listOf(DexSplice(deletePos, deleteLen, ByteArray(0))))

/** Fixed-point splice builder shared by the insert and delete
 *  paths: starting from [initial] splices, widen or narrow any
 *  code_off whose shifted value needs a different uleb128 width,
 *  and pad at the end of the class_data section so the cumulative
 *  shift stays a multiple of 4. [excludeCodeOffRanges] (v0.1.47):
 *  code_offs whose POSITION or VALUE falls in one of these ranges
 *  belong to a replaced or deleted item — the replace caller
 *  computes their values itself, a delete drops the item — so
 *  the widening loop must not touch them: a splice at a position
 *  inside a replaced range would overlap, and mapPosition throws
 *  on a value inside a deleted range. */
private fun dexBuildSplices(
    walk: DexOffsetWalk,
    initial: List<DexSplice>,
    excludeCodeOffRanges: List<IntRange> = emptyList()
): List<DexSplice> {
    val splices = ArrayList(initial)
    fun mapPosition(p: Int): Int {
        for (s in splices) {
            if (p >= s.pos && p < s.pos + s.oldLen) {
                throw DexEditException("stored offset points inside a rewritten string index")
            }
        }
        var d = 0
        for (s in splices) {
            if (s.pos + s.oldLen <= p) d += s.newBytes.size - s.oldLen
        }
        return p + d
    }
    var rounds = 0
    while (true) {
        if (++rounds > 100) {
            throw DexEditException("code offset widening did not converge")
        }
        var changed = false
        for ((pos, value, byteLen) in walk.codeOffs) {
            // v0.1.47: a code_off of a replaced/deleted item is
            // the caller's own business, not the loop's.
            if (excludeCodeOffRanges.any { pos in it || value in it }) continue
            val newValue = mapPosition(value)
            if (dexUleb128Size(newValue) != byteLen) {
                val newUleb = dexUlebBytes(newValue)
                val existing = splices.indexOfFirst { it.pos == pos && it.oldLen > 0 }
                if (existing < 0) {
                    splices.add(DexSplice(pos, byteLen, newUleb))
                    changed = true
                } else if (!splices[existing].newBytes.contentEquals(newUleb)) {
                    splices[existing] = DexSplice(pos, byteLen, newUleb)
                    changed = true
                }
            }
        }
        // Padding at the END OF THE CLASS_DATA SECTION (after the
        // last item), sized from the shift WITHOUT any pad already
        // there (a stale pad must shrink or go away, not stack).
        // The pad must NOT go at the widened item's end: the
        // section has to stay contiguous (dexdump walks it), and a
        // pad in the middle derails the walk ("Static/instance
        // field not in expected list", caught 2026-12-06 by
        // dexdump on the E2E repack; probeC pads at the section
        // end and passes). The pad brings the cumulative shift
        // back to a multiple of 4 so every section after keeps
        // its alignment.
        val sectionEnd = walk.classDataItemEnds.maxOrNull()
        // The pad is never splices[0] (the insert/delete itself);
        // only look past it, so a splice landing exactly on the
        // section end cannot be mistaken for the pad.
        val padIdx = splices.withIndex().indexOfFirst { (idx, it) ->
            idx > 0 && it.oldLen == 0 && sectionEnd != null && it.pos == sectionEnd
        }
        if (sectionEnd == null ||
            splices.none { it.oldLen > 0 }
        ) {
            if (padIdx >= 0) {
                splices.removeAt(padIdx)
                changed = true
            }
        } else {
            val shiftWithoutPad = splices
                .filterIndexed { idx, it ->
                    idx != padIdx && it.pos + it.oldLen <= sectionEnd
                }
                .sumOf { it.newBytes.size - it.oldLen }
            val pad = (4 - (shiftWithoutPad % 4)) % 4
            if (pad == 0) {
                if (padIdx >= 0) {
                    splices.removeAt(padIdx)
                    changed = true
                }
            } else if (padIdx < 0) {
                splices.add(DexSplice(sectionEnd, 0, ByteArray(pad)))
                changed = true
            } else if (splices[padIdx].newBytes.size != pad) {
                splices[padIdx] = DexSplice(sectionEnd, 0, ByteArray(pad))
                changed = true
            }
        }
        if (!changed) break
    }
    return splices
}

/**
 * Generic byte insert: splice [newBytes] in at [insertPos],
 * widening any code_off that needs it and keeping every stored
 * offset (including the string_ids table, whose entries are file
 * offsets, not indices) in step. Returns the new bytes and the
 * position map for the caller's own writes. [items] is the string
 * table read from [bytes] before the insert — the walk only uses
 * it for section starts, so a chained insert may pass the items
 * read before the first insert of the chain.
 */
private fun dexInsertBytes(
    bytes: ByteArray,
    items: List<DexStringItem>,
    insertPos: Int,
    newBytes: ByteArray,
    keepOffsetValue: Int? = null
): Pair<ByteArray, (Int) -> Int> {
    val header = dexReadHeader(bytes)
    val walk = dexWalkOffsets(bytes, header, items)
    val splices = dexBuildInsertSplices(walk, insertPos, newBytes)
    val (out, mapPosition) = dexAssembleSplices(
        bytes, header, walk, splices,
        keepOffsetValues = keepOffsetValue?.let { setOf(it) } ?: emptySet()
    )
    // The string_ids table holds FILE OFFSETS (not indices): every
    // entry pointing at or past the insertion must shift too. The
    // walk does not collect them (the string-edit paths rewrite
    // the whole table explicitly), so the generic insert shifts
    // them here. type_ids / field_ids / method_ids hold indices,
    // not offsets, and need no shift. (Probe lesson: missing this
    // made dexdump fail with "No data map entry found @ 22926e;
    // expected 2002".)
    for (i in 0 until header.stringIdsSize) {
        val entryPos = header.stringIdsOff + i * 4
        val value = dexReadU32(bytes, entryPos)
        dexWriteU32(out, mapPosition(entryPos), mapPosition(value))
    }
    dexFixChecksums(out)
    return out to mapPosition
}

/**
 * Generic byte deletion (v0.1.44): cut [deleteLen] bytes out at
 * [deletePos], narrowing any code_off that needs it and keeping
 * every stored offset (including the string_ids table) in step.
 * The fixed u32 fields inside the deleted range are dropped
 * with it (a deleted proto record's own parameters_off field
 * has no position any more). Returns the new bytes and the
 * position map for the caller's own writes. [items] is the
 * string table read from [bytes] before the deletion.
 */
private fun dexDeleteBytes(
    bytes: ByteArray,
    items: List<DexStringItem>,
    deletePos: Int,
    deleteLen: Int,
    keepOffsetValue: Int? = null
): Pair<ByteArray, (Int) -> Int> {
    val header = dexReadHeader(bytes)
    val walk = dexWalkOffsets(bytes, header, items)
    val splices = dexBuildDeleteSplices(walk, deletePos, deleteLen)
    val (out, mapPosition) = dexAssembleSplices(
        bytes, header, walk, splices,
        keepOffsetValues = keepOffsetValue?.let { setOf(it) } ?: emptySet(),
        dropFixedU32Ranges = listOf(deletePos until deletePos + deleteLen)
    )
    // The string_ids table holds FILE OFFSETS: every entry
    // pointing at or past the deletion shifts down too.
    for (i in 0 until header.stringIdsSize) {
        val entryPos = header.stringIdsOff + i * 4
        val value = dexReadU32(bytes, entryPos)
        dexWriteU32(out, mapPosition(entryPos), mapPosition(value))
    }
    dexFixChecksums(out)
    return out to mapPosition
}

/** Read one type_list at [off] (0 means empty): the u16 type indices. */
private fun dexReadTypeList(bytes: ByteArray, off: Int): List<Int> {
    if (off == 0) return emptyList()
    val size = dexReadU32(bytes, off)
    if (size < 0 || size > 10_000 || off + 4 + size.toLong() * 2 > bytes.size) {
        throw DexEditException("bad type list size")
    }
    return List(size) { dexReadU16(bytes, off + 4 + it * 2) }
}

/** Proto sort order (dex spec): return type first, then the
 *  parameter list, element by element (a prefix sorts first). */
private fun dexCompareProtoKeys(
    returnA: Int, paramsA: List<Int>,
    returnB: Int, paramsB: List<Int>
): Int {
    if (returnA != returnB) return returnA.compareTo(returnB)
    val n = minOf(paramsA.size, paramsB.size)
    for (i in 0 until n) {
        if (paramsA[i] != paramsB[i]) return paramsA[i].compareTo(paramsB[i])
    }
    return paramsA.size.compareTo(paramsB.size)
}

/** The proto index with exactly this (return, params), or -1. */
private fun dexFindProto(
    bytes: ByteArray,
    header: DexHeader,
    returnTypeIdx: Int,
    params: List<Int>
): Int {
    for (i in 0 until header.protoIdsSize) {
        val base = header.protoIdsOff + i * 12
        if (dexReadU32(bytes, base + 4) != returnTypeIdx) continue
        if (dexReadTypeList(bytes, dexReadU32(bytes, base + 8)) == params) return i
    }
    return -1
}

/** Where a new (return, params) proto sorts: the first existing
 *  proto that is greater. */
private fun dexProtoInsertPos(
    bytes: ByteArray,
    header: DexHeader,
    returnTypeIdx: Int,
    params: List<Int>
): Int {
    for (i in 0 until header.protoIdsSize) {
        val base = header.protoIdsOff + i * 12
        val ret = dexReadU32(bytes, base + 4)
        val ps = dexReadTypeList(bytes, dexReadU32(bytes, base + 8))
        if (dexCompareProtoKeys(returnTypeIdx, params, ret, ps) < 0) return i
    }
    return header.protoIdsSize
}

/** The offset of a type_list holding exactly [params], or -1.
 *  Only lists referenced by a proto are found (an unreferenced
 *  list with the same params cannot be found without walking the
 *  whole data section; appending a duplicate is legal). */
private fun dexFindTypeList(bytes: ByteArray, header: DexHeader, params: List<Int>): Int {
    if (params.isEmpty()) return 0
    for (i in 0 until header.protoIdsSize) {
        val off = dexReadU32(bytes, header.protoIdsOff + i * 12 + 8)
        if (off != 0 && dexReadTypeList(bytes, off) == params) return off
    }
    return -1
}

/** Increment the size of the map entry for [type] (proto_ids,
 *  type_list). The map itself must exist; a missing entry means
 *  the file is not what the editor thinks it is. */
private fun dexBumpMapEntrySize(
    bytes: ByteArray, mapOff: Int, type: Int, delta: Int = 1,
    // v0.1.44: false when the entry may be absent (the type_ids
    // entry): a missing entry has nothing to go stale, so the
    // bump is skipped instead of refusing the edit.
    required: Boolean = true
) {
    val size = dexReadU32(bytes, mapOff)
    if (size < 0 || size > 1_000 || mapOff + 4 + size.toLong() * 12 > bytes.size) {
        throw DexEditException("bad map list size")
    }
    for (i in 0 until size) {
        val base = mapOff + 4 + i * 12
        if ((dexReadU32(bytes, base) and 0xFFFF) == type) {
            dexWriteU32(bytes, base + 4, dexReadU32(bytes, base + 4) + delta)
            return
        }
    }
    if (required) throw DexEditException("map entry not found for type $type")
}

/** The (size, offset) of one map entry, or null when the map
 *  has no such entry. */
private fun dexMapEntry(bytes: ByteArray, mapOff: Int, type: Int): Pair<Int, Int>? {
    if (mapOff == 0) return null
    val size = dexReadU32(bytes, mapOff)
    if (size < 0 || size > 1_000 || mapOff + 4 + size.toLong() * 12 > bytes.size) return null
    for (i in 0 until size) {
        val base = mapOff + 4 + i * 12
        if ((dexReadU32(bytes, base) and 0xFFFF) == type) {
            return dexReadU32(bytes, base + 4) to dexReadU32(bytes, base + 8)
        }
    }
    return null
}

/**
 * Where the contiguous type_list section ends. dexdump walks
 * the section sequentially from the map's TYPE_LIST offset,
 * reading [size] lists with each list padded to a multiple of
 * 4 — so a new list must be appended at the section end, NOT
 * before the map (the v0.1.43 first version did that, and
 * dexdump read string_data bytes as the (size+1)-th list:
 * "List too large for type_list", with the garbage count
 * 16779521 matching the string_data bytes exactly; the
 * pre-v0.1.43 probe note saying the lists were "not
 * contiguous" was wrong — its walk never padded to 4).
 * Returns the content end of the last list, or -1 when the
 * section holds no lists. Throws when the section is present
 * but cannot be walked (an insane count, an overrun).
 */
private fun dexTypeListSectionEnd(bytes: ByteArray, header: DexHeader): Int {
    val entry = dexMapEntry(bytes, header.mapOff, 0x1001) ?: return -1
    val (listSize, listOff) = entry
    if (listSize <= 0) return -1
    var pos = listOff
    for (k in 0 until listSize) {
        if (pos < 0 || pos + 4 > bytes.size) {
            throw DexEditException("type list section is not contiguous")
        }
        val cnt = dexReadU32(bytes, pos)
        if (cnt < 0 || cnt > 10_000 || pos + 4 + cnt.toLong() * 2 > bytes.size) {
            throw DexEditException("type list section is not contiguous")
        }
        pos += 4 + cnt * 2
        if (k + 1 < listSize) pos = (pos + 3) / 4 * 4
    }
    return pos
}

/**
 * The type_list for [params] in [bytes]: the existing one when
 * there is one, otherwise a new list appended at the end of
 * the contiguous type_list section (see
 * dexTypeListSectionEnd), with the map's TYPE_LIST size
 * bumped. Returns the new bytes, the list's offset (0 when
 * [params] is empty — a proto with no parameters stores
 * parameters_off 0, never a list), and whether a list was
 * appended. [items] is the string table of [bytes].
 */
private fun dexAppendTypeList(
    bytes: ByteArray,
    items: List<DexStringItem>,
    params: List<Int>
): Triple<ByteArray, Int, Boolean> {
    if (params.isEmpty()) return Triple(bytes, 0, false)
    val header = dexReadHeader(bytes)
    val existing = dexFindTypeList(bytes, header, params)
    if (existing >= 0) return Triple(bytes, existing, false)
    if (header.mapOff == 0) {
        throw DexEditException("cannot append a type list without a map")
    }
    val raw = ByteArray(4 + params.size * 2)
    dexWriteU32(raw, 0, params.size)
    for (i in params.indices) dexWriteU16(raw, 4 + i * 2, params[i])
    // Pad the list itself to a multiple of 4.
    val paddedSize = (raw.size + 3) / 4 * 4
    val listBytes = raw.copyOf(paddedSize)
    // The new list goes at the end of the contiguous section.
    // When the section is empty there is no end to append to,
    // so fall back to before the map (a dex with no type_lists
    // at all).
    val sectionEnd = dexTypeListSectionEnd(bytes, header)
    val insertPos: Int
    val listOff: Int
    val chunk: ByteArray
    if (sectionEnd < 0) {
        insertPos = header.mapOff
        listOff = header.mapOff
        chunk = listBytes
    } else {
        // The list must start 4-aligned; the pad before it and
        // the pad after it keep the total inserted chunk a
        // multiple of 4, so every section after keeps its
        // alignment (the section end itself can sit at ≡2 mod 4
        // — the last list's content end is where string_data
        // starts in the real dex).
        val padBefore = (4 - (sectionEnd % 4)) % 4
        val padAfter = padBefore
        chunk = ByteArray(padBefore) + listBytes + ByteArray(padAfter)
        insertPos = sectionEnd
        listOff = sectionEnd + padBefore
    }
    val (out, mapPosition) = dexInsertBytes(bytes, items, insertPos, chunk)
    dexBumpMapEntrySize(out, mapPosition(header.mapOff), 0x1001)
    dexFixChecksums(out)
    return Triple(out, listOff, true)
}

/**
 * Insert a proto record for (return, params) at its sorted
 * position, remapping every method proto_idx at or past it (a
 * dead proto still shifts them — forgetting that breaks
 * constructors: probe C) and every VALUE_METHOD_TYPE site the
 * same way. [paramsOff] is the type_list offset in [bytes]
 * (0 for no parameters). Returns the new bytes and the new
 * proto's index. [items] is the string table of [bytes].
 */
private fun dexInsertProto(
    bytes: ByteArray,
    items: List<DexStringItem>,
    shortyIdx: Int,
    returnTypeIdx: Int,
    paramsOff: Int
): Pair<ByteArray, Int> {
    val header = dexReadHeader(bytes)
    if (header.mapOff == 0) {
        throw DexEditException("cannot insert a proto without a map")
    }
    val params = dexReadTypeList(bytes, paramsOff)
    val k = dexProtoInsertPos(bytes, header, returnTypeIdx, params)
    // The record's parameters_off is written after the insert:
    // its final value is the position-mapped old offset, which
    // depends on the insert's total delta (probe D did the same).
    val record = ByteArray(12)
    dexWriteU32(record, 0, shortyIdx)
    dexWriteU32(record, 4, returnTypeIdx)
    val insertPos = header.protoIdsOff + k * 12
    val (out, mapPosition) = dexInsertBytes(
        bytes, items, insertPos, record,
        keepOffsetValue = if (k == 0) header.protoIdsOff else null
    )
    // The new record sits at insertPos in the output (the insert
    // splice put it there); only the parameters_off VALUE is a
    // mapped old position. mapPosition(insertPos) would be
    // insertPos + 12 — the record after the new one — and writing
    // there would corrupt its parameters_off (caught 2026-12-06
    // by the v0.1.43 insert tests: "proto table changed").
    dexWriteU32(out, insertPos + 8, mapPosition(paramsOff))
    // One more proto in the table and in the map.
    val newHeader0 = dexReadHeader(out)
    dexWriteU32(out, 72, newHeader0.protoIdsSize + 1)
    // The walk below must see the incremented count (same stale
    // header trap as dexDeleteProto, mirrored: reading before
    // the write would miss the new record's own sites).
    val newHeader = dexReadHeader(out)
    dexBumpMapEntrySize(out, mapPosition(header.mapOff), 0x0003)
    // Every method at or past the insertion keeps pointing at the
    // same proto it pointed at before.
    for (i in 0 until newHeader.methodIdsSize) {
        val pos = newHeader.methodIdsOff + i * 8 + 2
        val v = dexReadU16(out, pos)
        if (v >= k) dexWriteU16(out, pos, v + 1)
    }
    // VALUE_METHOD_TYPE sites hold proto indices too.
    val walk = dexWalkOffsets(out, newHeader, dexReadStringItems(out, newHeader))
    for ((payloadPos, width, protoIdx) in walk.methodTypeSites) {
        if (protoIdx >= k) {
            val newIdx = protoIdx + 1
            if (newIdx >= (1 shl (width * 8))) {
                throw DexEditException("method type index would outgrow its encoding")
            }
            for (b in 0 until width) {
                out[payloadPos + b] = ((newIdx ushr (b * 8)) and 0xFF).toByte()
            }
        }
    }
    // v0.1.44: invoke-polymorphic instructions hold proto indices
    // too (0xfa/0xfb, at pc+3). The v0.1.43 code never remapped
    // them; the real dex has none of these instructions, so it
    // never fired there, but the gap is real. v0.1.46:
    // const-method-type (0xff, at pc+1) rides the same list.
    for ((pos, _, protoIdx) in walk.protoCodeSites) {
        if (protoIdx >= k) dexWriteU16(out, pos, protoIdx + 1)
    }
    dexFixChecksums(out)
    return out to k
}

/**
 * Delete the proto at index [protoIdx] (v0.1.44): cut its
 * 12-byte record out, then remap every proto index past it down
 * one (method table, VALUE_METHOD_TYPE sites, code
 * invoke-polymorphic / const-method-type sites). The deleted
 * proto's own type_list stays in place as an orphan — dexdump
 * walks the type_list section by map count only, so an orphan
 * list does not disturb the walk. Returns the new bytes. The
 * caller must make sure the proto is really dead first (see
 * dexDeleteDeadProtos).
 */
private fun dexDeleteProto(
    bytes: ByteArray,
    items: List<DexStringItem>,
    protoIdx: Int
): ByteArray {
    val header = dexReadHeader(bytes)
    if (header.mapOff == 0) {
        throw DexEditException("cannot delete a proto without a map")
    }
    if (protoIdx < 0 || protoIdx >= header.protoIdsSize) {
        throw DexEditException("proto index out of range: $protoIdx")
    }
    val deletePos = header.protoIdsOff + protoIdx * 12
    val (out, mapPosition) = dexDeleteBytes(
        bytes, items, deletePos, 12,
        keepOffsetValue = if (protoIdx == 0) header.protoIdsOff else null
    )
    val newHeader0 = dexReadHeader(out)
    dexWriteU32(out, 72, newHeader0.protoIdsSize - 1)
    // The walk below must see the decremented count: the header
    // read before the write still says the old size, so it would
    // read one record past the shrunken table — the first field
    // record, misread as a proto (its (class, type) pair looks
    // like a shorty of 0x10001/0x20001, caught 2026-12-06 by the
    // v0.1.44 probe).
    val newHeader = dexReadHeader(out)
    dexBumpMapEntrySize(out, mapPosition(header.mapOff), 0x0003, -1)
    // Every method past the deletion keeps pointing at the same
    // proto it pointed at before.
    for (i in 0 until newHeader.methodIdsSize) {
        val pos = newHeader.methodIdsOff + i * 8 + 2
        val v = dexReadU16(out, pos)
        if (v > protoIdx) dexWriteU16(out, pos, v - 1)
    }
    // v0.1.97: the walk runs on the decremented header, but the
    // method-type / code proto sites still hold pre-remap indices
    // (up to the old count - 1) — the remap loop below is what
    // brings them down. Pass the old count as the bound, or the
    // range check refuses a file that is only mid-delete (caught
    // by the v0.1.97 harness: methodTypeDex, "code proto index
    // out of range: 2").
    val walk = dexWalkOffsets(
        out, newHeader, dexReadStringItems(out, newHeader),
        protoCountOverride = newHeader.protoIdsSize + 1
    )
    for ((payloadPos, width, idx) in walk.methodTypeSites) {
        if (idx > protoIdx) {
            val newIdx = idx - 1
            for (b in 0 until width) {
                out[payloadPos + b] = ((newIdx ushr (b * 8)) and 0xFF).toByte()
            }
        }
    }
    // v0.1.44: invoke-polymorphic code sites hold proto indices too.
    // v0.1.46: const-method-type (0xff) rides the same list.
    for ((pos, _, idx) in walk.protoCodeSites) {
        if (idx > protoIdx) dexWriteU16(out, pos, idx - 1)
    }
    dexFixChecksums(out)
    return out
}

/**
 * Plant a dead proto in [file] (v0.1.44): insert the proto for
 * ([returnType], [params]) without repointing any method at it,
 * so dexDeleteDeadProtos has something to clean. Internal so the
 * tests can exercise the manual cleanup path — a signature edit
 * never leaves a dead proto behind (it deletes its own), so no
 * public path can plant one. Returns the new proto's index.
 */
internal fun dexPlantDeadProto(
    file: File,
    returnType: String,
    params: List<String>
): Int {
    var bytes = file.readBytes()
    // The descriptor strings first (inserting a string is a
    // no-op when it is already there).
    for (descriptor in (listOf(returnType) + params).distinct()) {
        val header0 = dexReadHeader(bytes)
        val items0 = dexReadStringItems(bytes, header0)
        if (items0.any { it.value == descriptor }) continue
        val (out, _) = dexInsertPoolString(bytes, items0, descriptor)
        bytes = out
    }
    // The types, then the type_list, then the proto itself.
    for (descriptor in (listOf(returnType) + params).distinct()) {
        if (dexCurrentTypeIndex(bytes, descriptor) >= 0) continue
        val header0 = dexReadHeader(bytes)
        val items0 = dexReadStringItems(bytes, header0)
        val (out, _) = dexInsertType(bytes, items0, descriptor)
        bytes = out
    }
    val returnIdx = dexCurrentTypeIndex(bytes, returnType)
    val paramIdx = params.map { dexCurrentTypeIndex(bytes, it) }
    if (returnIdx < 0 || paramIdx.any { it < 0 }) {
        throw DexEditException("type missing after insert")
    }
    // The shorty BEFORE the type_list: inserting a shorty string
    // puts its data at the end of the string_data region and
    // shifts every type_list after it, so a paramsOff taken
    // before the shorty insert would be stale (it would point
    // four bytes early, into the previous list's tail).
    val header1 = dexReadHeader(bytes)
    val items1 = dexReadStringItems(bytes, header1)
    val shorty = dexShortyOf(returnType, params)
    var shortyIdx = items1.indexOfFirst { it.value == shorty }
    if (shortyIdx < 0) {
        val (out, idx) = dexInsertPoolString(bytes, items1, shorty)
        bytes = out
        shortyIdx = idx
    }
    val header2 = dexReadHeader(bytes)
    val items2 = dexReadStringItems(bytes, header2)
    val (bytes2, paramsOff, _) = dexAppendTypeList(bytes, items2, paramIdx)
    bytes = bytes2
    val header3 = dexReadHeader(bytes)
    val items3 = dexReadStringItems(bytes, header3)
    if (dexFindProto(bytes, header3, returnIdx, paramIdx) >= 0) {
        throw DexEditException("proto already exists")
    }
    val (out, k) = dexInsertProto(bytes, items3, shortyIdx, returnIdx, paramsOff)
    bytes = out
    dexFixChecksums(bytes)
    dexVerifyChecksums(bytes)
    file.writeBytes(bytes)
    return k
}

/**
 * Delete every dead proto in [file] (v0.1.44). A proto is dead
 * when no method references it AND no VALUE_METHOD_TYPE encoded
 * value references it AND no invoke-polymorphic (0xfa/0xfb) or
 * const-method-type (0xff, v0.1.46) instruction references it —
 * counting only the method table is not enough. Deletes highest
 * index first, re-reading and re-computing after each deletion,
 * then verifies once (checksums + a full structural re-walk) and
 * writes once. Returns the number of protos deleted; 0 leaves
 * the file untouched.
 */
fun dexDeleteDeadProtos(file: File): Int {
    var bytes = file.readBytes()
    var deleted = 0
    while (true) {
        val header = dexReadHeader(bytes)
        val items = dexReadStringItems(bytes, header)
        val walk = dexWalkOffsets(bytes, header, items)
        val live = BooleanArray(header.protoIdsSize)
        for (i in 0 until header.methodIdsSize) {
            val p = dexReadU16(bytes, header.methodIdsOff + i * 8 + 2)
            if (p >= live.size) {
                throw DexEditException("method proto index out of range: $p")
            }
            live[p] = true
        }
        for ((_, _, idx) in walk.methodTypeSites) live[idx] = true
        for ((_, _, idx) in walk.protoCodeSites) live[idx] = true
        val dead = (header.protoIdsSize - 1 downTo 0).firstOrNull { !live[it] } ?: break
        bytes = dexDeleteProto(bytes, items, dead)
        deleted++
    }
    if (deleted == 0) return 0
    // Verify the result before writing anything: a full
    // structural re-walk throws on any corruption, and the
    // checksums are fixed last.
    val header = dexReadHeader(bytes)
    dexWalkOffsets(bytes, header, dexReadStringItems(bytes, header))
    dexFixChecksums(bytes)
    file.writeBytes(bytes)
    return deleted
}

/**
 * Delete the type at index [typeIdx] (v0.1.45): cut its 4-byte
 * record out, then remap every type index past it down one
 * through dexRemapTypeSites. The mirror of dexDeleteProto with a
 * 4-byte record instead of 12. The deleted type's descriptor
 * string stays in the pool (it may be used as a plain string
 * elsewhere), and no proto record changes — a monotone
 * decreasing remap preserves the proto sort order, and the
 * type table stays sorted after removing one entry. The caller
 * must make sure the type is really dead first (see
 * dexDeleteDeadTypes); this function re-checks on the input
 * bytes and refuses when any type site still holds the index.
 */
private fun dexDeleteType(
    bytes: ByteArray,
    items: List<DexStringItem>,
    typeIdx: Int
): ByteArray {
    val header = dexReadHeader(bytes)
    if (header.mapOff == 0) {
        throw DexEditException("cannot delete a type without a map")
    }
    if (typeIdx < 0 || typeIdx >= header.typeIdsSize) {
        throw DexEditException("type index out of range: $typeIdx")
    }
    // Self-check: no type site may still hold this index. The
    // walk is on the input bytes, so the indices are the old
    // ones; a hit here means the caller miscounted liveness.
    val checkWalk = dexWalkOffsets(bytes, header, items)
    if (checkWalk.typeSites.any { it.oldIndex == typeIdx }) {
        throw DexEditException("type $typeIdx is still referenced")
    }
    // Remap FIRST, while the table still has all N records: the
    // walk inside dexRemapTypeSites validates type indices
    // against the table count, and the sites still hold old
    // indices (up to N-1) — remapping after the record is cut
    // throws "type index out of range" on the largest old index
    // (caught 2026-12-06 by the v0.1.45 harness: deleting type 5
    // of 11 failed on a site holding 10, and the real dex failed
    // on 3837). The deleted index maps to itself as a
    // placeholder — no site holds it (checked above), so it is
    // never consulted.
    val oldToNew = IntArray(header.typeIdsSize) {
        if (it < typeIdx) it else if (it == typeIdx) typeIdx else it - 1
    }
    val remapped = dexRemapTypeSites(bytes, oldToNew)
    val remappedHeader = dexReadHeader(remapped)
    val remappedItems = dexReadStringItems(remapped, remappedHeader)
    val deletePos = remappedHeader.typeIdsOff + typeIdx * 4
    val (out, mapPosition) = dexDeleteBytes(
        remapped, remappedItems, deletePos, 4,
        keepOffsetValue = if (typeIdx == 0) remappedHeader.typeIdsOff else null
    )
    val newHeader0 = dexReadHeader(out)
    dexWriteU32(out, 64, newHeader0.typeIdsSize - 1)
    dexBumpMapEntrySize(out, mapPosition(remappedHeader.mapOff), 0x0002, -1, false)
    dexFixChecksums(out)
    return out
}

/**
 * Delete every dead type in [file] (v0.1.45). A type is dead
 * when no type site in the walk holds its index — class_def
 * class/superclass, field class/type, method class, proto
 * return/params, interfaces, annotation types, VALUE_TYPE
 * encoded values, and code const-class / new-instance /
 * check-cast / filled-new-array references (see the v0.1.45
 * design card for the full list; the walk also counts every
 * type_list in the map section, orphan or not, so an orphan
 * list keeps its types alive — conservative by design).
 * Deletes highest index first, re-reading and re-computing
 * after each deletion, then verifies once (checksums + a full
 * structural re-walk) and writes once. Returns the number of
 * types deleted; 0 leaves the file untouched.
 */
fun dexDeleteDeadTypes(file: File): Int {
    var bytes = file.readBytes()
    var deleted = 0
    while (true) {
        val header = dexReadHeader(bytes)
        val items = dexReadStringItems(bytes, header)
        val walk = dexWalkOffsets(bytes, header, items)
        val live = BooleanArray(header.typeIdsSize)
        for (site in walk.typeSites) live[site.oldIndex] = true
        val dead = (header.typeIdsSize - 1 downTo 0).firstOrNull { !live[it] } ?: break
        bytes = dexDeleteType(bytes, items, dead)
        deleted++
    }
    if (deleted == 0) return 0
    // Verify the result before writing anything: a full
    // structural re-walk throws on any corruption, and the
    // checksums are fixed last.
    val header = dexReadHeader(bytes)
    dexWalkOffsets(bytes, header, dexReadStringItems(bytes, header))
    dexFixChecksums(bytes)
    file.writeBytes(bytes)
    return deleted
}

/**
 * Plant a dead type in [file] (v0.1.45): insert the type for
 * [descriptor] without referencing it anywhere, so
 * dexDeleteDeadTypes has something to clean. Internal so the
 * tests can exercise the manual cleanup path — a signature edit
 * never leaves a dead type behind (it only inserts types that
 * the new signature uses), so no public path can plant one.
 * Returns the new type's index.
 */
internal fun dexPlantDeadType(file: File, descriptor: String): Int {
    var bytes = file.readBytes()
    val header0 = dexReadHeader(bytes)
    val items0 = dexReadStringItems(bytes, header0)
    if (items0.none { it.value == descriptor }) {
        val (out, _) = dexInsertPoolString(bytes, items0, descriptor)
        bytes = out
    }
    val header1 = dexReadHeader(bytes)
    val items1 = dexReadStringItems(bytes, header1)
    val (out, k) = dexInsertType(bytes, items1, descriptor)
    bytes = out
    dexFixChecksums(bytes)
    dexVerifyChecksums(bytes)
    file.writeBytes(bytes)
    return k
}

// ------------------------------------------------------------------
// Delete class / method / field (v0.1.47)
//
// A delete never shifts an index: method_ids / field_ids records
// stay where they are (orphans), so no remap is ever needed and
// every other absolute index in the file keeps meaning the same
// thing. What goes away is the class_def record (delete class),
// the class_data entry (delete method/field), the annotations
// directory entry, the static_values entry (delete static field),
// and — for a class — the class_data, annotations directory,
// static_values and code item bytes themselves.
// ------------------------------------------------------------------

/** Lifecycle method names: deleting one of these from a class
 *  the manifest does not list is a warning, deleting one from a
 *  manifest component is a block (the UI owns the manifest set;
 *  the editor only knows the names). */
val DEX_LIFECYCLE_METHODS = setOf(
    "onCreate", "onStart", "onResume", "onPause",
    "onStop", "onDestroy", "onRestart", "onNewIntent"
)

/** True when [name] is an Android lifecycle method name. */
fun dexIsLifecycleMethod(name: String): Boolean = name in DEX_LIFECYCLE_METHODS

/** Resolve a manifest component name to a type descriptor:
 *  ".Foo" takes the package in front, "Foo" takes the package
 *  plus a dot, "com.x.Foo" is already complete. */
fun dexManifestDescriptor(packageName: String, componentName: String): String {
    val full = when {
        componentName.startsWith(".") -> packageName + componentName
        "." in componentName -> componentName
        else -> "$packageName.$componentName"
    }
    return "L" + full.replace('.', '/') + ";"
}

/** Where one method/field is referenced from: code (invokes /
 *  field reads and writes), method_handle table entries, and
 *  encoded values (annotations, static values, call sites).
 *  [total] is what the delete guard and the UI report. */
class DexRefCounts(val code: Int, val handles: Int, val annotations: Int) {
    val total: Int get() = code + handles + annotations
}

/** The class_def index for the type [typeIdx], or -1 when the
 *  type has no class definition in this dex. */
private fun dexFindClassDef(bytes: ByteArray, header: DexHeader, typeIdx: Int): Int {
    for (i in 0 until header.classDefsSize) {
        if (dexReadU32(bytes, header.classDefsOff + i * 32) == typeIdx) return i
    }
    return -1
}

/** The name string of method [methodIdx]. */
private fun dexMethodName(bytes: ByteArray, header: DexHeader, methodIdx: Int): String {
    val nameIdx = dexReadU32(bytes, header.methodIdsOff + methodIdx * 8 + 4)
    val items = dexReadStringItems(bytes, header)
    if (nameIdx < 0 || nameIdx >= items.size) {
        throw DexEditException("method name index out of range: $nameIdx")
    }
    return items[nameIdx].value
}

/** The name string of field [fieldIdx]. */
private fun dexFieldName(bytes: ByteArray, header: DexHeader, fieldIdx: Int): String {
    val nameIdx = dexReadU32(bytes, header.fieldIdsOff + fieldIdx * 8 + 4)
    val items = dexReadStringItems(bytes, header)
    if (nameIdx < 0 || nameIdx >= items.size) {
        throw DexEditException("field name index out of range: $nameIdx")
    }
    return items[nameIdx].value
}

/** Reference counts for method [methodIndex] on the given bytes:
 *  code invokes (0x6e-0x72, 0x74-0x78, 0xfa), method_handle
 *  entries (kinds 4-8), VALUE_METHOD encoded values. */
private fun dexCountMethodRefsBytes(bytes: ByteArray, methodIndex: Int): DexRefCounts {
    val header = dexReadHeader(bytes)
    if (methodIndex < 0 || methodIndex >= header.methodIdsSize) {
        throw DexEditException("method index out of range: $methodIndex")
    }
    val items = dexReadStringItems(bytes, header)
    val walk = dexWalkOffsets(bytes, header, items)
    return DexRefCounts(
        code = walk.methodCodeSites.count { it.third == methodIndex },
        handles = walk.handleMethodRefs.count { it == methodIndex },
        annotations = walk.methodValueSites.count { it.third == methodIndex }
    )
}

/** Reference counts for method [methodIndex] in [file]. */
fun dexCountMethodRefs(file: File, methodIndex: Int): DexRefCounts =
    dexCountMethodRefsBytes(file.readBytes(), methodIndex)

/** Reference counts for field [fieldIndex] on the given bytes:
 *  code field reads/writes (0x52-0x6d), method_handle entries
 *  (kinds 0-3), VALUE_FIELD / VALUE_ENUM encoded values. */
private fun dexCountFieldRefsBytes(bytes: ByteArray, fieldIndex: Int): DexRefCounts {
    val header = dexReadHeader(bytes)
    if (fieldIndex < 0 || fieldIndex >= header.fieldIdsSize) {
        throw DexEditException("field index out of range: $fieldIndex")
    }
    val items = dexReadStringItems(bytes, header)
    val walk = dexWalkOffsets(bytes, header, items)
    return DexRefCounts(
        code = walk.fieldCodeSites.count { it.third == fieldIndex },
        handles = walk.handleFieldRefs.count { it == fieldIndex },
        annotations = walk.fieldValueSites.count { it.third == fieldIndex }
    )
}

/** Reference counts for field [fieldIndex] in [file]. */
fun dexCountFieldRefs(file: File, fieldIndex: Int): DexRefCounts =
    dexCountFieldRefsBytes(file.readBytes(), fieldIndex)

/** How many type sites hold the type of [descriptor], minus the
 *  class_def's own class_idx site: the number of places outside
 *  the class itself that use it (superclass, field class/type,
 *  method class, proto return/params, interfaces, annotation
 *  types, VALUE_TYPE values, code type references — the v0.1.45
 *  dead-type table). 0 when the type or the class is missing. */
fun dexCountClassRefs(file: File, descriptor: String): Int {
    val bytes = file.readBytes()
    val header = dexReadHeader(bytes)
    val items = dexReadStringItems(bytes, header)
    val walk = dexWalkOffsets(bytes, header, items)
    val typeIdx = dexCurrentTypeIndex(bytes, descriptor)
    if (typeIdx < 0) return 0
    val own = if (dexFindClassDef(bytes, header, typeIdx) < 0) 0 else 1
    return walk.typeSites.count { it.oldIndex == typeIdx } - own
}

// ------------------------------------------------------------------
// v0.1.48: reference lookup ("who uses it"). Read-only: one pass
// over the file, collecting every place that names a class, a
// method or a field, with its owner (the class / method that holds
// the reference) so the UI can show it in plain words and jump to
// the smali of that method. Unlike the delete counters above,
// this lists references per USE: an annotation set shared by two
// methods counts once per method, and a class's own field/method
// declarations are not references at all (the delete counter
// counts them conservatively; this list does not — the page says
// so in its footer).
// ------------------------------------------------------------------

/** Which kind of reference a [DexRef] is. */
enum class DexRefKind {
    /** An invoke (0x6e-0x72, 0x74-0x78, 0xfa) naming a method. */
    CODE_CALL,
    /** A field read (iget/sget, 0x52-0x58 / 0x60-0x66). */
    CODE_FIELD_READ,
    /** A field write (iput/sput, 0x59-0x5f / 0x67-0x6d). */
    CODE_FIELD_WRITE,
    /** A type instruction (check-cast / const-class / instance-of
     *  / new-instance / new-array / filled-new-array, 0x1c / 0x1f
     *  / 0x20 / 0x22 / 0x23 / 0x24 / 0x25). v0.1.49: instance-of
     *  (0x20) and new-array (0x23) were missing before — both are
     *  22c with the type index at pc+1, like the rest here. */
    CODE_TYPE,
    /** A const-string / const-string/jumbo (0x1a / 0x1b) loading
     *  a string. v0.1.50: string references. */
    CODE_STRING,
    /** A type in a declaration: superclass, interface, field
     *  type, proto return type or proto parameter. */
    TYPE_DECL,
    /** A name inside an annotation, a static value or a call
     *  site (VALUE_METHOD / VALUE_FIELD / VALUE_ENUM / VALUE_TYPE
     *  / VALUE_STRING payloads, or the annotation's own type).
     *  v0.1.51: VALUE_STRING payloads count for string targets. */
    ANNOTATION,
    /** A method_handle table entry naming a method or a field. */
    HANDLE
}

/** One place that uses a class, a method or a field. [ownerClass]
 *  is the descriptor of the class that holds the reference (empty
 *  when the reference has no owning class: a proto, a call site, a
 *  handle). [ownerMethod] is the method_ids index of the method
 *  that holds the reference, or -1. [codeOff] is that method's
 *  code_off (0 when the method has no code). [pc] is the
 *  instruction address in 16-bit units, or -1 when the reference
 *  is not an instruction. [ordinal] is the 1-based instruction
 *  number inside the method (payloads do not count), or -1.
 *  [opName] is the smali mnemonic (invoke-virtual, iget-wide, …),
 *  or "" when the reference is not an instruction. [detail] is the
 *  human-readable second line: the enclosing annotation's type, a
 *  handle kind + number, or the declaration kind + signature.
 *  [ownerField] is the field_ids index of the field that holds an
 *  annotation, or -1 (v0.1.52: only field annotation rows carry
 *  one, so the dex viewer knows which field to expand; the finder
 *  counts nothing differently for it). */
data class DexRef(
    val kind: DexRefKind,
    val ownerClass: String,
    val ownerMethod: Int,
    val codeOff: Long,
    val pc: Int,
    val ordinal: Int,
    val opName: String,
    val detail: String,
    val ownerField: Int = -1
)

/** The smali mnemonic for a reference opcode, or "" for anything
 *  that is not a reference opcode. */
private fun dexRefOpcodeName(op: Int): String = when (op) {
    0x1a -> "const-string"
    0x1b -> "const-string/jumbo"
    0x1c -> "check-cast"
    0x1f -> "const-class"
    0x20 -> "instance-of"
    0x22 -> "new-instance"
    0x23 -> "new-array"
    0x24 -> "filled-new-array"
    0x25 -> "filled-new-array/range"
    0x52 -> "iget"
    0x53 -> "iget-wide"
    0x54 -> "iget-object"
    0x55 -> "iget-boolean"
    0x56 -> "iget-byte"
    0x57 -> "iget-char"
    0x58 -> "iget-short"
    0x59 -> "iput"
    0x5a -> "iput-wide"
    0x5b -> "iput-object"
    0x5c -> "iput-boolean"
    0x5d -> "iput-byte"
    0x5e -> "iput-char"
    0x5f -> "iput-short"
    0x60 -> "sget"
    0x61 -> "sget-wide"
    0x62 -> "sget-object"
    0x63 -> "sget-boolean"
    0x64 -> "sget-byte"
    0x65 -> "sget-char"
    0x66 -> "sget-short"
    0x67 -> "sput"
    0x68 -> "sput-wide"
    0x69 -> "sput-object"
    0x6a -> "sput-boolean"
    0x6b -> "sput-byte"
    0x6c -> "sput-char"
    0x6d -> "sput-short"
    0x6e -> "invoke-virtual"
    0x6f -> "invoke-super"
    0x70 -> "invoke-direct"
    0x71 -> "invoke-static"
    0x72 -> "invoke-interface"
    0x74 -> "invoke-virtual/range"
    0x75 -> "invoke-super/range"
    0x76 -> "invoke-direct/range"
    0x77 -> "invoke-static/range"
    0x78 -> "invoke-interface/range"
    0xfa -> "invoke-polymorphic"
    // v0.1.97: the real opcodes are 0xfa-0xff (AOSP); 0xfb-0xff
    // were missing here, so a reference from one rendered as "".
    0xfb -> "invoke-polymorphic/range"
    0xfc -> "invoke-custom"
    0xfd -> "invoke-custom/range"
    0xfe -> "const-method-handle"
    0xff -> "const-method-type"
    else -> ""
}

/** The method_handle kind name (Dalvik spec), or "" for a kind
 *  that does not exist. */
private fun dexHandleKindName(kind: Int): String = when (kind) {
    0 -> "static-put"
    1 -> "static-get"
    2 -> "instance-put"
    3 -> "instance-get"
    4 -> "invoke-static"
    5 -> "invoke-instance"
    6 -> "invoke-constructor"
    7 -> "invoke-direct"
    8 -> "invoke-interface"
    else -> ""
}

private sealed interface DexRefTarget {
    data class Method(val index: Int) : DexRefTarget
    data class Field(val index: Int) : DexRefTarget
    data class Class(val typeIdx: Int) : DexRefTarget
    /** v0.1.50: a string, by string_ids index. */
    data class String(val index: Int) : DexRefTarget
}

/** One class_def row, as the finder needs it. */
private data class DexRefClassDef(
    val classIdx: Int,
    val superclassIdx: Int,
    val interfacesOff: Int,
    val annotationsOff: Int,
    val classDataOff: Int,
    val staticValuesOff: Int
)

/** The descriptor of type [typeIdx] (items are the decoded string
 *  pool, typeIdsOff + i * 4 holds the descriptor's string index). */
private fun dexRefTypeDescriptor(
    bytes: ByteArray,
    header: DexHeader,
    items: List<DexStringItem>,
    typeIdx: Int
): String {
    val stringIdx = dexReadU32(bytes, header.typeIdsOff + typeIdx * 4)
    if (stringIdx < 0 || stringIdx >= items.size) {
        throw DexEditException("type descriptor index out of range: $stringIdx")
    }
    return items[stringIdx].value
}

/** "(params)ret" for proto [protoIdx], descriptors in Java form
 *  (e.g. "(Ljava/lang/String;)V"). */
private fun dexRefProtoSig(
    bytes: ByteArray,
    header: DexHeader,
    items: List<DexStringItem>,
    protoIdx: Int
): String {
    val base = header.protoIdsOff + protoIdx * 12
    val returnType = dexRefTypeDescriptor(
        bytes, header, items, dexReadU32(bytes, base + 4)
    )
    val paramsOff = dexReadU32(bytes, base + 8)
    val params = if (paramsOff == 0) {
        emptyList()
    } else {
        dexReadTypeList(bytes, paramsOff).map { typeIdx ->
            dexRefTypeDescriptor(bytes, header, items, typeIdx)
        }
    }
    return "(" + params.joinToString("") + ")" + returnType
}

/** "LClass;->name:type" for field [fieldIdx]. */
private fun dexRefFieldSig(
    bytes: ByteArray,
    header: DexHeader,
    items: List<DexStringItem>,
    fieldIdx: Int
): String {
    val base = header.fieldIdsOff + fieldIdx * 8
    val classDesc = dexRefTypeDescriptor(
        bytes, header, items, dexReadU16(bytes, base)
    )
    val typeDesc = dexRefTypeDescriptor(
        bytes, header, items, dexReadU16(bytes, base + 2)
    )
    val nameIdx = dexReadU32(bytes, base + 4)
    if (nameIdx < 0 || nameIdx >= items.size) {
        throw DexEditException("field name index out of range: $nameIdx")
    }
    return "$classDesc->${items[nameIdx].value}:$typeDesc"
}

/** "LClass;->name(params)ret" for method [methodIdx]. */
private fun dexRefMethodSig(
    bytes: ByteArray,
    header: DexHeader,
    items: List<DexStringItem>,
    methodIdx: Int
): String {
    val base = header.methodIdsOff + methodIdx * 8
    val classDesc = dexRefTypeDescriptor(
        bytes, header, items, dexReadU16(bytes, base)
    )
    val protoIdx = dexReadU16(bytes, base + 2)
    val nameIdx = dexReadU32(bytes, base + 4)
    if (nameIdx < 0 || nameIdx >= items.size) {
        throw DexEditException("method name index out of range: $nameIdx")
    }
    val proto = dexRefProtoSig(bytes, header, items, protoIdx)
    return "$classDesc->${items[nameIdx].value}$proto"
}

/** All references to [target] in [bytes], in group order (code,
 *  type declarations, annotations, handles), then by owner class,
 *  owner method and pc. Read-only; a corrupt file throws
 *  DexEditException and nothing is written. */
private fun dexFindRefsBytes(bytes: ByteArray, target: DexRefTarget): List<DexRef> {
    val header = dexReadHeader(bytes)
    val items = dexReadStringItems(bytes, header)
    val out = ArrayList<DexRef>()

    fun typeDescriptor(typeIdx: Int): String =
        dexRefTypeDescriptor(bytes, header, items, typeIdx)

    // One class_def row per class, in file order.
    val classDefs = ArrayList<DexRefClassDef>(header.classDefsSize)
    for (i in 0 until header.classDefsSize) {
        val base = header.classDefsOff + i * 32
        classDefs.add(
            DexRefClassDef(
                classIdx = dexReadU32(bytes, base),
                superclassIdx = dexReadU32(bytes, base + 8),
                interfacesOff = dexReadU32(bytes, base + 12),
                annotationsOff = dexReadU32(bytes, base + 20),
                classDataOff = dexReadU32(bytes, base + 24),
                staticValuesOff = dexReadU32(bytes, base + 28)
            )
        )
    }

    // Code references: scan every method that has code. The
    // instruction ordinal counts real instructions only (payload
    // units are skipped, never counted).
    for (def in classDefs) {
        if (def.classDataOff == 0) continue
        val ownerClass = typeDescriptor(def.classIdx)
        val data = dexParseClassData(bytes, def.classDataOff)
        val methods = data.directMethods + data.virtualMethods
        for (entry in methods) {
            if (entry.codeOff == 0) continue
            val codeOff = entry.codeOff
            if (codeOff + 16 > bytes.size) {
                throw DexEditException("code offset out of bounds")
            }
            val insnsSize = dexReadU32(bytes, codeOff + 12)
            if (insnsSize < 0 || insnsSize > 1_000_000 ||
                codeOff + 16 + insnsSize.toLong() * 2 > bytes.size
            ) {
                throw DexEditException("code size out of bounds")
            }
            val insns = IntArray(insnsSize)
            for (i in 0 until insnsSize) {
                val off = codeOff + 16 + i * 2
                insns[i] = (bytes[off].toInt() and 0xFF) or
                    ((bytes[off + 1].toInt() and 0xFF) shl 8)
            }
            var ordinal = 0
            dexScanInsns(insns) { pc, op ->
                ordinal++
                val index = if (pc + 1 < insns.size) insns[pc + 1] else -1
                when (target) {
                    is DexRefTarget.Method -> {
                        if (op in 0x6e..0x72 || op in 0x74..0x78 || op == 0xfa) {
                            if (index < 0 || index >= header.methodIdsSize) {
                                throw DexEditException(
                                    "invoke method index out of range: $index"
                                )
                            }
                            if (index == target.index) {
                                out.add(
                                    DexRef(
                                        DexRefKind.CODE_CALL, ownerClass,
                                        entry.methodIdx, codeOff.toLong(), pc,
                                        ordinal, dexRefOpcodeName(op), ""
                                    )
                                )
                            }
                        }
                    }
                    is DexRefTarget.Field -> {
                        if (op in 0x52..0x6d) {
                            if (index < 0 || index >= header.fieldIdsSize) {
                                throw DexEditException(
                                    "field access index out of range: $index"
                                )
                            }
                            if (index == target.index) {
                                val isRead = op in 0x52..0x58 || op in 0x60..0x66
                                out.add(
                                    DexRef(
                                        if (isRead) DexRefKind.CODE_FIELD_READ
                                        else DexRefKind.CODE_FIELD_WRITE,
                                        ownerClass, entry.methodIdx,
                                        codeOff.toLong(), pc, ordinal,
                                        dexRefOpcodeName(op), ""
                                    )
                                )
                            }
                        }
                    }
                    is DexRefTarget.Class -> {
                        if (op == 0x1c || op == 0x1f || op == 0x20 ||
                            op == 0x22 || op == 0x23 || op == 0x24 ||
                            op == 0x25
                        ) {
                            if (index < 0 || index >= header.typeIdsSize) {
                                throw DexEditException(
                                    "code type index out of range: $index"
                                )
                            }
                            if (index == target.typeIdx) {
                                out.add(
                                    DexRef(
                                        DexRefKind.CODE_TYPE, ownerClass,
                                        entry.methodIdx, codeOff.toLong(), pc,
                                        ordinal, dexRefOpcodeName(op), ""
                                    )
                                )
                            }
                        }
                    }
                    is DexRefTarget.String -> {
                        // v0.1.50: const-string (0x1a, 21c, 16-bit
                        // index at pc+1) and const-string/jumbo
                        // (0x1b, 31c, 32-bit index across pc+1 and
                        // pc+2). The index is the string_ids index.
                        if (op == 0x1a || op == 0x1b) {
                            val stringIndex = if (op == 0x1a) {
                                index
                            } else if (pc + 2 < insns.size) {
                                insns[pc + 1] or (insns[pc + 2] shl 16)
                            } else {
                                -1
                            }
                            if (stringIndex < 0 ||
                                stringIndex >= header.stringIdsSize
                            ) {
                                throw DexEditException(
                                    "const-string index out of range: $stringIndex"
                                )
                            }
                            if (stringIndex == target.index) {
                                out.add(
                                    DexRef(
                                        DexRefKind.CODE_STRING, ownerClass,
                                        entry.methodIdx, codeOff.toLong(), pc,
                                        ordinal, dexRefOpcodeName(op), ""
                                    )
                                )
                            }
                        }
                    }
                }
            }
        }
    }
    fun walkAnnotationRefs(
        itemOff: Int,
        ownerClass: String,
        ownerMethod: Int,
        ownerCodeOff: Long,
        ownerField: Int = -1
    ) {
        if (itemOff == 0 || itemOff + 1 > bytes.size) {
            throw DexEditException("annotation offset out of bounds")
        }
        // The annotation type itself: a uleb128 type index just
        // past the visibility byte.
        val (annTypeIdx, afterType) = dexReadUleb128(bytes, itemOff + 1)
        if (annTypeIdx < 0 || annTypeIdx >= header.typeIdsSize) {
            throw DexEditException("annotation type index out of range: $annTypeIdx")
        }
        val annDesc = typeDescriptor(annTypeIdx)
        if (target is DexRefTarget.Class && annTypeIdx == target.typeIdx) {
            out.add(
                DexRef(
                    DexRefKind.ANNOTATION, ownerClass, ownerMethod,
                    ownerCodeOff, -1, -1, "", annDesc, ownerField
                )
            )
        }
        // The members: name_idx + value pairs. Walk each value
        // with the annotation's type as its detail.
        val (memberCount, afterCount) = dexReadUleb128(bytes, afterType)
        if (memberCount < 0 || memberCount > 10_000) {
            throw DexEditException("bad encoded annotation size")
        }
        var p = afterCount
        repeat(memberCount) {
            val (_, afterName) = dexReadUleb128(bytes, p)
            p = afterName
            val valuePos = p
            // Reuse the value walker: it walks one encoded_value
            // and returns the position past it.
            val stringSites = ArrayList<DexStringSite>()
            val methodTypeSites = ArrayList<Triple<Int, Int, Int>>()
            val valueTypeSites = ArrayList<DexStringSite>()
            val methodValueSites = ArrayList<Triple<Int, Int, Int>>()
            val fieldValueSites = ArrayList<Triple<Int, Int, Int>>()
            p = dexWalkEncodedValue(
                bytes, valuePos, stringSites, header.stringIdsSize, 0,
                methodTypeSites, valueTypeSites, header.typeIdsSize,
                methodValueSites, fieldValueSites,
                header.methodIdsSize, header.fieldIdsSize
            )
            // Nested annotations recurse through the same walker,
            // so their payloads are already collected above; the
            // nested annotation's own type is a ULEB type site
            // inside valueTypeSites — it is a reference too when
            // the target is a class.
            when (target) {
                is DexRefTarget.Method -> {
                    for ((_, _, idx) in methodValueSites) {
                        if (idx == target.index) {
                            out.add(
                                DexRef(
                                    DexRefKind.ANNOTATION, ownerClass,
                                    ownerMethod, ownerCodeOff, -1, -1, "",
                                    annDesc, ownerField
                                )
                            )
                        }
                    }
                }
                is DexRefTarget.Field -> {
                    for ((_, _, idx) in fieldValueSites) {
                        if (idx == target.index) {
                            out.add(
                                DexRef(
                                    DexRefKind.ANNOTATION, ownerClass,
                                    ownerMethod, ownerCodeOff, -1, -1, "",
                                    annDesc, ownerField
                                )
                            )
                        }
                    }
                }
                is DexRefTarget.Class -> {
                    for (site in valueTypeSites) {
                        if (site.oldIndex != target.typeIdx) continue
                        if (site.kind == DexSiteKind.FIXED_LE) {
                            out.add(
                                DexRef(
                                    DexRefKind.ANNOTATION, ownerClass,
                                    ownerMethod, ownerCodeOff, -1, -1, "",
                                    annDesc, ownerField
                                )
                            )
                        } else if (site.kind == DexSiteKind.ULEB) {
                            // A nested annotation whose type is the
                            // target class.
                            out.add(
                                DexRef(
                                    DexRefKind.ANNOTATION, ownerClass,
                                    ownerMethod, ownerCodeOff, -1, -1, "",
                                    annDesc, ownerField
                                )
                            )
                        }
                    }
                }
                // v0.1.51: a string target counts VALUE_STRING
                // payloads (0x17) in annotation bodies. They land
                // in stringSites as FIXED_LE sites (value_arg+1
                // fixed little-endian bytes); member names are
                // ULEB sites, not values, and are not counted.
                // One row per occurrence, detail is the outermost
                // annotation's type.
                is DexRefTarget.String -> {
                    for (site in stringSites) {
                        if (site.kind == DexSiteKind.FIXED_LE &&
                            site.oldIndex == target.index
                        ) {
                            out.add(
                                DexRef(
                                    DexRefKind.ANNOTATION, ownerClass,
                                    ownerMethod, ownerCodeOff, -1, -1, "",
                                    annDesc, ownerField
                                )
                            )
                        }
                    }
                }
            }
        }
    }

    fun walkAnnotationSet(
        setOff: Int,
        ownerClass: String,
        ownerMethod: Int,
        ownerCodeOff: Long,
        ownerField: Int = -1
    ) {
        if (setOff == 0) return
        if (setOff + 4 > bytes.size) {
            throw DexEditException("annotation set offset out of bounds")
        }
        val size = dexReadU32(bytes, setOff)
        if (size < 0 || size > 10_000 ||
            setOff + 4 + size.toLong() * 4 > bytes.size
        ) {
            throw DexEditException("bad annotation set size")
        }
        for (i in 0 until size) {
            val itemOff = dexReadU32(bytes, setOff + 4 + i * 4)
            walkAnnotationRefs(itemOff, ownerClass, ownerMethod, ownerCodeOff, ownerField)
        }
    }

    fun walkRefList(
        refOff: Int,
        ownerClass: String,
        ownerMethod: Int,
        ownerCodeOff: Long
    ) {
        if (refOff == 0) return
        if (refOff + 4 > bytes.size) {
            throw DexEditException("annotation ref list offset out of bounds")
        }
        val size = dexReadU32(bytes, refOff)
        if (size < 0 || size > 10_000 ||
            refOff + 4 + size.toLong() * 4 > bytes.size
        ) {
            throw DexEditException("bad annotation ref list size")
        }
        for (i in 0 until size) {
            val setOff = dexReadU32(bytes, refOff + 4 + i * 4)
            walkAnnotationSet(setOff, ownerClass, ownerMethod, ownerCodeOff)
        }
    }

    // Method code_off by method index, for annotation refs on a
    // method (so the UI can jump to its smali when it has code).
    val methodCodeOffs = HashMap<Int, Long>()
    for (def in classDefs) {
        if (def.classDataOff == 0) continue
        val data = dexParseClassData(bytes, def.classDataOff)
        for (entry in data.directMethods + data.virtualMethods) {
            methodCodeOffs[entry.methodIdx] = entry.codeOff.toLong()
        }
    }

    for (def in classDefs) {
        val ownerClass = typeDescriptor(def.classIdx)
        if (def.annotationsOff != 0) {
            val dirOff = def.annotationsOff
            if (dirOff + 16 > bytes.size) {
                throw DexEditException("annotations directory offset out of bounds")
            }
            // Class annotations.
            walkAnnotationSet(
                dexReadU32(bytes, dirOff), ownerClass, -1, 0
            )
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
                // field_idx is a 4-byte absolute index (never a
                // delta, never uleb128). v0.1.52: it is kept, not
                // discarded, so a field annotation row knows which
                // field to expand in the dex viewer.
                val fieldIdx = dexReadU32(bytes, p)
                p += 4
                val setOff = dexReadU32(bytes, p)
                walkAnnotationSet(setOff, ownerClass, -1, 0, fieldIdx)
                p += 4
            }
            repeat(methodSize) {
                // method_idx is a 4-byte absolute index.
                val methodIdx = dexReadU32(bytes, p)
                p += 4
                val setOff = dexReadU32(bytes, p)
                walkAnnotationSet(
                    setOff, ownerClass, methodIdx,
                    methodCodeOffs[methodIdx] ?: 0
                )
                p += 4
            }
            repeat(paramSize) {
                // method_idx is a 4-byte absolute index.
                val methodIdx = dexReadU32(bytes, p)
                p += 4
                val refOff = dexReadU32(bytes, p)
                walkRefList(
                    refOff, ownerClass, methodIdx,
                    methodCodeOffs[methodIdx] ?: 0
                )
                p += 4
            }
        }
        // Static values: the class's own encoded array.
        if (def.staticValuesOff != 0) {
            val stringSites = ArrayList<DexStringSite>()
            val methodTypeSites = ArrayList<Triple<Int, Int, Int>>()
            val valueTypeSites = ArrayList<DexStringSite>()
            val methodValueSites = ArrayList<Triple<Int, Int, Int>>()
            val fieldValueSites = ArrayList<Triple<Int, Int, Int>>()
            val seen = HashSet<Int>()
            dexWalkEncodedArray(
                bytes, def.staticValuesOff, stringSites, seen,
                header.stringIdsSize, methodTypeSites, valueTypeSites,
                header.typeIdsSize, methodValueSites, fieldValueSites,
                header.methodIdsSize, header.fieldIdsSize
            )
            when (target) {
                is DexRefTarget.Method -> {
                    for ((_, _, idx) in methodValueSites) {
                        if (idx == target.index) {
                            out.add(
                                DexRef(
                                    DexRefKind.ANNOTATION, ownerClass, -1, 0,
                                    -1, -1, "", "static-values"
                                )
                            )
                        }
                    }
                }
                is DexRefTarget.Field -> {
                    for ((_, _, idx) in fieldValueSites) {
                        if (idx == target.index) {
                            out.add(
                                DexRef(
                                    DexRefKind.ANNOTATION, ownerClass, -1, 0,
                                    -1, -1, "", "static-values"
                                )
                            )
                        }
                    }
                }
                is DexRefTarget.Class -> {
                    for (site in valueTypeSites) {
                        if (site.oldIndex == target.typeIdx) {
                            out.add(
                                DexRef(
                                    DexRefKind.ANNOTATION, ownerClass, -1, 0,
                                    -1, -1, "", "static-values"
                                )
                            )
                        }
                    }
                }
                // v0.1.51: a string target counts VALUE_STRING
                // payloads in static values (FIXED_LE sites in
                // stringSites; member names are ULEB and are not
                // counted). One row per occurrence.
                is DexRefTarget.String -> {
                    for (site in stringSites) {
                        if (site.kind == DexSiteKind.FIXED_LE &&
                            site.oldIndex == target.index
                        ) {
                            out.add(
                                DexRef(
                                    DexRefKind.ANNOTATION, ownerClass, -1, 0,
                                    -1, -1, "", "static-values"
                                )
                            )
                        }
                    }
                }
            }
        }
    }

    // Call sites: encoded arrays with no owning class.
    // Method handles: the map's 0x0008 table.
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
        var handleOff = 0
        var handleCount = 0
        for (i in 0 until mapSize) {
            val base = mapOff + 4 + i * 12
            val type = dexReadU32(bytes, base) and 0xFFFF
            val size = dexReadU32(bytes, base + 4)
            val off = dexReadU32(bytes, base + 8)
            if (type == 0x0007) {
                callSiteOff = off
                callSiteCount = size
            }
            if (type == 0x0008) {
                handleOff = off
                handleCount = size
            }
        }
        if (callSiteOff != 0) {
            if (callSiteOff + callSiteCount.toLong() * 4 > bytes.size) {
                throw DexEditException("call site table out of bounds")
            }
            for (i in 0 until callSiteCount) {
                val arrayOff = dexReadU32(bytes, callSiteOff + i * 4)
                val stringSites = ArrayList<DexStringSite>()
                val methodTypeSites = ArrayList<Triple<Int, Int, Int>>()
                val valueTypeSites = ArrayList<DexStringSite>()
                val methodValueSites = ArrayList<Triple<Int, Int, Int>>()
                val fieldValueSites = ArrayList<Triple<Int, Int, Int>>()
                val seen = HashSet<Int>()
                dexWalkEncodedArray(
                    bytes, arrayOff, stringSites, seen,
                    header.stringIdsSize, methodTypeSites, valueTypeSites,
                    header.typeIdsSize, methodValueSites, fieldValueSites,
                    header.methodIdsSize, header.fieldIdsSize
                )
                val detail = "call-site #$i"
                when (target) {
                    is DexRefTarget.Method -> {
                        for ((_, _, idx) in methodValueSites) {
                            if (idx == target.index) {
                                out.add(
                                    DexRef(
                                        DexRefKind.ANNOTATION, "", -1, 0,
                                        -1, -1, "", detail
                                    )
                                )
                            }
                        }
                    }
                    is DexRefTarget.Field -> {
                        for ((_, _, idx) in fieldValueSites) {
                            if (idx == target.index) {
                                out.add(
                                    DexRef(
                                        DexRefKind.ANNOTATION, "", -1, 0,
                                        -1, -1, "", detail
                                    )
                                )
                            }
                        }
                    }
                    is DexRefTarget.Class -> {
                        for (site in valueTypeSites) {
                            if (site.oldIndex == target.typeIdx) {
                                out.add(
                                    DexRef(
                                        DexRefKind.ANNOTATION, "", -1, 0,
                                        -1, -1, "", detail
                                    )
                                )
                            }
                        }
                    }
                    // v0.1.51: a string target counts VALUE_STRING
                    // payloads in call_site arrays (FIXED_LE sites
                    // in stringSites). One row per occurrence.
                    is DexRefTarget.String -> {
                        for (site in stringSites) {
                            if (site.kind == DexSiteKind.FIXED_LE &&
                                site.oldIndex == target.index
                            ) {
                                out.add(
                                    DexRef(
                                        DexRefKind.ANNOTATION, "", -1, 0,
                                        -1, -1, "", detail
                                    )
                                )
                            }
                        }
                    }
                }
            }
        }
        if (handleOff != 0) {
            if (handleOff + handleCount.toLong() * 8 > bytes.size) {
                throw DexEditException("method handle table out of bounds")
            }
            for (i in 0 until handleCount) {
                val base = handleOff + i * 8
                val kind = dexReadU16(bytes, base)
                val index = dexReadU16(bytes, base + 4)
                val detail = "${dexHandleKindName(kind)} #$i"
                when (target) {
                    is DexRefTarget.Method -> {
                        if (kind in 4..8 && index == target.index) {
                            out.add(
                                DexRef(
                                    DexRefKind.HANDLE, "", -1, 0,
                                    -1, -1, "", detail
                                )
                            )
                        }
                    }
                    is DexRefTarget.Field -> {
                        if (kind in 0..3 && index == target.index) {
                            out.add(
                                DexRef(
                                    DexRefKind.HANDLE, "", -1, 0,
                                    -1, -1, "", detail
                                )
                            )
                        }
                    }
                    is DexRefTarget.Class -> Unit // handles name methods/fields, never types
                    // Handles never name strings.
                    is DexRefTarget.String -> Unit
                }
            }
        }
    }

    // Type declarations (class targets only): superclass,
    // interfaces, field types, proto return types and proto
    // parameters. A class's own field/method declarations (field
    // class_idx, method class_idx, class_def class_idx) are the
    // class itself, not uses of it, and are left out.
    if (target is DexRefTarget.Class) {
        for (def in classDefs) {
            val ownerClass = typeDescriptor(def.classIdx)
            if (def.superclassIdx != -1 && def.superclassIdx == target.typeIdx) {
                out.add(
                    DexRef(
                        DexRefKind.TYPE_DECL, ownerClass, -1, 0,
                        -1, -1, "", "superclass"
                    )
                )
            }
            if (def.interfacesOff != 0) {
                for (typeIdx in dexReadTypeList(bytes, def.interfacesOff)) {
                    if (typeIdx == target.typeIdx) {
                        out.add(
                            DexRef(
                                DexRefKind.TYPE_DECL, ownerClass, -1, 0,
                                -1, -1, "", "interface"
                            )
                        )
                    }
                }
            }
        }
        for (i in 0 until header.fieldIdsSize) {
            val base = header.fieldIdsOff + i * 8
            val fieldTypeIdx = dexReadU16(bytes, base + 2)
            if (fieldTypeIdx == target.typeIdx) {
                val fieldClass = typeDescriptor(dexReadU16(bytes, base))
                out.add(
                    DexRef(
                        DexRefKind.TYPE_DECL, fieldClass, -1, 0,
                        -1, -1, "",
                        "field-type " + dexRefFieldSig(bytes, header, items, i)
                    )
                )
            }
        }
        for (i in 0 until header.protoIdsSize) {
            val proto = dexRefProtoSig(bytes, header, items, i)
            val base = header.protoIdsOff + i * 12
            if (dexReadU32(bytes, base + 4) == target.typeIdx) {
                out.add(
                    DexRef(
                        DexRefKind.TYPE_DECL, "", -1, 0,
                        -1, -1, "", "proto-return $proto"
                    )
                )
            }
            val paramsOff = dexReadU32(bytes, base + 8)
            if (paramsOff != 0) {
                // One row per occurrence: a proto taking the same
                // type twice uses it twice (same count as the
                // delete counter and the probe).
                for (typeIdx in dexReadTypeList(bytes, paramsOff)) {
                    if (typeIdx == target.typeIdx) {
                        out.add(
                            DexRef(
                                DexRefKind.TYPE_DECL, "", -1, 0,
                                -1, -1, "", "proto-param $proto"
                            )
                        )
                    }
                }
            }
        }
    }

    // Group order: code, type declarations, annotations, handles;
    // inside a group by owner class, owner method, pc.
    val groupOrder: (DexRef) -> Int = { ref ->
        when (ref.kind) {
            DexRefKind.CODE_CALL, DexRefKind.CODE_FIELD_READ,
            DexRefKind.CODE_FIELD_WRITE, DexRefKind.CODE_TYPE,
            DexRefKind.CODE_STRING -> 0
            DexRefKind.TYPE_DECL -> 1
            DexRefKind.ANNOTATION -> 2
            DexRefKind.HANDLE -> 3
        }
    }
    out.sortWith(
        compareBy(groupOrder)
            .thenBy { it.ownerClass }
            .thenBy { it.ownerMethod }
            .thenBy { it.pc }
            .thenBy { it.detail }
    )
    return out
}

/** Every place that uses method [methodIndex] in [file]. */
fun dexFindMethodRefs(file: File, methodIndex: Int): List<DexRef> {
    val bytes = file.readBytes()
    val header = dexReadHeader(bytes)
    if (methodIndex < 0 || methodIndex >= header.methodIdsSize) {
        throw DexEditException("method index out of range: $methodIndex")
    }
    return dexFindRefsBytes(bytes, DexRefTarget.Method(methodIndex))
}

/** Every place that uses field [fieldIndex] in [file]. */
fun dexFindFieldRefs(file: File, fieldIndex: Int): List<DexRef> {
    val bytes = file.readBytes()
    val header = dexReadHeader(bytes)
    if (fieldIndex < 0 || fieldIndex >= header.fieldIdsSize) {
        throw DexEditException("field index out of range: $fieldIndex")
    }
    return dexFindRefsBytes(bytes, DexRefTarget.Field(fieldIndex))
}

/** Every place that uses the class [descriptor] in [file]
 *  (0 when the type is not in the dex). A class's own field and
 *  method declarations are not counted as uses. */
fun dexFindClassRefs(file: File, descriptor: String): List<DexRef> {
    val bytes = file.readBytes()
    val typeIdx = dexCurrentTypeIndex(bytes, descriptor)
    if (typeIdx < 0) return emptyList()
    return dexFindRefsBytes(bytes, DexRefTarget.Class(typeIdx))
}

/** Every place that loads string [stringIndex] with a
 *  const-string / const-string/jumbo in [file], or names it in
 *  an annotation body, a static value or a call site (v0.1.51:
 *  VALUE_STRING payloads count too; annotation member names do
 *  not — they are names, not values). */
fun dexFindStringRefs(file: File, stringIndex: Int): List<DexRef> {
    val bytes = file.readBytes()
    val header = dexReadHeader(bytes)
    if (stringIndex < 0 || stringIndex >= header.stringIdsSize) {
        throw DexEditException("string index out of range: $stringIndex")
    }
    return dexFindRefsBytes(bytes, DexRefTarget.String(stringIndex))
}

/** One class_data entry: a field ([fieldIdx] set) or a method
 *  ([methodIdx] set) with its access flags and — for a method —
 *  its code_off, the position of that code_off's uleb128 and the
 *  uleb128's byte width. */
private data class DexClassDataEntry(
    val fieldIdx: Int,
    val methodIdx: Int,
    val accessFlags: Int,
    val codeOff: Int,
    val codePos: Int,
    val codeWidth: Int
)

/** A parsed class_data item: the four groups in file order,
 *  with absolute indices resolved from the uleb128 deltas
 *  (each group restarts its delta base at 0). */
private data class DexClassData(
    val staticFields: List<DexClassDataEntry>,
    val instanceFields: List<DexClassDataEntry>,
    val directMethods: List<DexClassDataEntry>,
    val virtualMethods: List<DexClassDataEntry>,
    val span: Int,
    val start: Int
)

/** Parse the class_data item at [off]. */
private fun dexParseClassData(bytes: ByteArray, off: Int): DexClassData {
    var p = off
    val (staticCount, p1) = dexReadUleb128(bytes, p)
    p = p1
    val (instanceCount, p2) = dexReadUleb128(bytes, p)
    p = p2
    val (directCount, p3) = dexReadUleb128(bytes, p)
    p = p3
    val (virtualCount, p4) = dexReadUleb128(bytes, p)
    p = p4
    if (staticCount < 0 || staticCount > 100_000 ||
        instanceCount < 0 || instanceCount > 100_000 ||
        directCount < 0 || directCount > 100_000 ||
        virtualCount < 0 || virtualCount > 100_000
    ) {
        throw DexEditException("class_data count too large")
    }
    fun readFields(count: Int): List<DexClassDataEntry> {
        val out = ArrayList<DexClassDataEntry>(count)
        var idx = 0
        repeat(count) {
            val (delta, afterDelta) = dexReadUleb128(bytes, p)
            p = afterDelta
            idx += delta
            val (flags, afterFlags) = dexReadUleb128(bytes, p)
            p = afterFlags
            out.add(DexClassDataEntry(idx, -1, flags, 0, 0, 0))
        }
        return out
    }
    fun readMethods(count: Int): List<DexClassDataEntry> {
        val out = ArrayList<DexClassDataEntry>(count)
        var idx = 0
        repeat(count) {
            val (delta, afterDelta) = dexReadUleb128(bytes, p)
            p = afterDelta
            idx += delta
            val (flags, afterFlags) = dexReadUleb128(bytes, p)
            p = afterFlags
            val codePos = p
            val (codeOff, afterCode) = dexReadUleb128(bytes, p)
            p = afterCode
            out.add(DexClassDataEntry(-1, idx, flags, codeOff, codePos, afterCode - codePos))
        }
        return out
    }
    val staticFields = readFields(staticCount)
    val instanceFields = readFields(instanceCount)
    val directMethods = readMethods(directCount)
    val virtualMethods = readMethods(virtualCount)
    return DexClassData(
        staticFields, instanceFields, directMethods, virtualMethods,
        p - off, off
    )
}

/** Serialise a parsed class_data item back to bytes: counts,
 *  then each group with diffs from the previous absolute index
 *  (each group restarts at 0). */
private fun dexBuildClassData(data: DexClassData): ByteArray {
    val out = ByteArrayOutputStream()
    fun writeUleb(v: Int) {
        out.write(dexUlebBytes(v))
    }
    writeUleb(data.staticFields.size)
    writeUleb(data.instanceFields.size)
    writeUleb(data.directMethods.size)
    writeUleb(data.virtualMethods.size)
    fun writeFields(list: List<DexClassDataEntry>) {
        var prev = 0
        for (e in list) {
            writeUleb(e.fieldIdx - prev)
            writeUleb(e.accessFlags)
            prev = e.fieldIdx
        }
    }
    fun writeMethods(list: List<DexClassDataEntry>) {
        var prev = 0
        for (e in list) {
            writeUleb(e.methodIdx - prev)
            writeUleb(e.accessFlags)
            writeUleb(e.codeOff)
            prev = e.methodIdx
        }
    }
    writeFields(data.staticFields)
    writeFields(data.instanceFields)
    writeMethods(data.directMethods)
    writeMethods(data.virtualMethods)
    return out.toByteArray()
}

/** Byte span of the code item at [codeOff]: 16-byte header
 *  (registers/ins/outs/tries at +0/+2/+4/+6, debug_info_off at
 *  +8, insns_size u32 at +12), insns_size*2 bytes, padding to a
 *  4-byte boundary when tries are present, tries*8 bytes, then
 *  the catch-handler table (uleb128 count, then per handler a
 *  sleb128 size — negative means a catch-all address follows —
 *  and (type_idx, address) uleb128 pairs). Validated against the
 *  real dex: span rounded up to 4 equals the stride to the next
 *  code item for all 13,046 items. */
private fun dexCodeItemSpan(bytes: ByteArray, codeOff: Int): Int {
    if (codeOff < 0 || codeOff + 16 > bytes.size) {
        throw DexEditException("code offset out of bounds")
    }
    val triesSize = dexReadU16(bytes, codeOff + 6)
    val insnsSize = dexReadU32(bytes, codeOff + 12)
    if (insnsSize < 0 || insnsSize > 1_000_000 ||
        codeOff + 16 + insnsSize.toLong() * 2 > bytes.size
    ) {
        throw DexEditException("bad code size")
    }
    var p = codeOff + 16 + insnsSize * 2
    if (triesSize > 0 && p % 4 != 0) p += 4 - (p % 4)
    if (triesSize < 0 || triesSize > 10_000 ||
        p + triesSize.toLong() * 8 > bytes.size
    ) {
        throw DexEditException("bad tries size")
    }
    p += triesSize * 8
    if (triesSize > 0) {
        val (size, afterSize) = dexReadUleb128(bytes, p)
        p = afterSize
        if (size < 0 || size > 10_000) {
            throw DexEditException("bad catch handler size")
        }
        repeat(size) {
            val (typeCount, afterCount) = dexReadSleb128(bytes, p)
            p = afterCount
            if (typeCount < -10_000 || typeCount > 10_000) {
                throw DexEditException("bad catch handler type count")
            }
            repeat(kotlin.math.abs(typeCount)) {
                val (_, afterType) = dexReadUleb128(bytes, p)
                p = afterType
                val (_, afterAddr) = dexReadUleb128(bytes, p)
                p = afterAddr
            }
            if (typeCount <= 0) {
                val (_, afterCatchAll) = dexReadUleb128(bytes, p)
                p = afterCatchAll
            }
        }
    }
    return p - codeOff
}

/** Byte span of the annotations directory at [dirOff]: 16-byte
 *  header plus 8 bytes per field/method/param table entry
 *  (absolute index + set offset each). */
private fun dexAnnotationsDirectorySpan(bytes: ByteArray, dirOff: Int): Int {
    if (dirOff < 0 || dirOff + 16 > bytes.size) {
        throw DexEditException("annotations directory offset out of bounds")
    }
    val fieldSize = dexReadU32(bytes, dirOff + 4)
    val methodSize = dexReadU32(bytes, dirOff + 8)
    val paramSize = dexReadU32(bytes, dirOff + 12)
    if (fieldSize < 0 || fieldSize > 10_000 ||
        methodSize < 0 || methodSize > 10_000 ||
        paramSize < 0 || paramSize > 10_000
    ) {
        throw DexEditException("bad annotations directory size")
    }
    return 16 + (fieldSize + methodSize + paramSize) * 8
}

/** Byte span of the encoded array at [arrayOff]: uleb128 count
 *  plus the values, walked with the same walker the offset walk
 *  uses so the span is exact. */
private fun dexEncodedArraySpan(bytes: ByteArray, arrayOff: Int): Int {
    val header = dexReadHeader(bytes)
    val end = dexWalkEncodedArray(
        bytes, arrayOff, ArrayList(), HashSet(), header.stringIdsSize,
        ArrayList(), ArrayList(), header.typeIdsSize,
        ArrayList(), ArrayList(), header.methodIdsSize, header.fieldIdsSize
    )
    return end - arrayOff
}

/** The raw bytes of each value in the encoded array at
 *  [arrayOff] (header byte + payload, exactly as stored), in
 *  order — the p-th static field owns the p-th value. */
private fun dexReadEncodedArrayValues(bytes: ByteArray, arrayOff: Int): List<ByteArray> {
    val header = dexReadHeader(bytes)
    val (count, afterCount) = dexReadUleb128(bytes, arrayOff)
    if (count < 0 || count > 10_000) {
        throw DexEditException("bad encoded array size")
    }
    val out = ArrayList<ByteArray>(count)
    var p = afterCount
    repeat(count) {
        val end = dexWalkEncodedValue(
            bytes, p, ArrayList(), header.stringIdsSize, 0,
            null, null, 0, null, null, 0, 0
        )
        out.add(bytes.copyOfRange(p, end))
        p = end
    }
    return out
}

/** Rebuild an encoded array from raw per-value bytes. */
private fun dexBuildEncodedArray(values: List<ByteArray>): ByteArray {
    val out = ByteArrayOutputStream()
    out.write(dexUlebBytes(values.size))
    for (v in values) out.write(v)
    return out.toByteArray()
}

/**
 * Generic byte replacement (v0.1.47): replace [oldLen] bytes at
 * [replacePos] with [newBytes], widening/narrowing any code_off
 * outside the replaced range that needs it and keeping every
 * stored offset in step. The code_offs INSIDE the replaced range
 * are the caller's own business — they are skipped by both the
 * widening loop (via excludeCodeOffRanges) and the assemble step
 * (which already skips code_offs inside a replaced range) — so
 * the caller must have written the final values into [newBytes]
 * itself. [keepOffsetValue] keeps one section-start value put
 * (a class_data_off / annotations_off / static_values_off that
 * points at the replaced item's own start). Returns the new
 * bytes and the position map for the caller's own writes.
 */
private fun dexReplaceBytes(
    bytes: ByteArray,
    items: List<DexStringItem>,
    replacePos: Int,
    oldLen: Int,
    newBytes: ByteArray,
    keepOffsetValue: Int? = null
): Pair<ByteArray, (Int) -> Int> {
    val header = dexReadHeader(bytes)
    val walk = dexWalkOffsets(bytes, header, items)
    val splices = dexBuildSplices(
        walk, listOf(DexSplice(replacePos, oldLen, newBytes)),
        excludeCodeOffRanges = listOf(replacePos until replacePos + oldLen)
    )
    val (out, mapPosition) = dexAssembleSplices(
        bytes, header, walk, splices,
        keepOffsetValues = keepOffsetValue?.let { setOf(it) } ?: emptySet(),
        dropFixedU32Ranges = listOf(replacePos until replacePos + oldLen)
    )
    // The string_ids table holds FILE OFFSETS: every entry
    // pointing at or past the replacement shifts too.
    for (i in 0 until header.stringIdsSize) {
        val entryPos = header.stringIdsOff + i * 4
        val value = dexReadU32(bytes, entryPos)
        dexWriteU32(out, mapPosition(entryPos), mapPosition(value))
    }
    dexFixChecksums(out)
    return out to mapPosition
}

/**
 * Replace the class_data item at [pos] (old length [oldLen])
 * with [newData], recomputing every code_off inside it to its
 * post-splice value. The code_offs start at their old values;
 * each round rebuilds the bytes with the values the previous
 * round's splice map produced for the ORIGINAL offsets, until
 * they stop moving (a wider uleb shifts the code items after
 * the replaced item, which moves the values). At most 10
 * rounds; no convergence throws instead of writing a broken
 * file. Returns the new bytes and the position map.
 */
private fun dexReplaceClassData(
    bytes: ByteArray,
    items: List<DexStringItem>,
    pos: Int,
    oldLen: Int,
    newData: DexClassData
): Pair<ByteArray, (Int) -> Int> {
    val origDirect = newData.directMethods.map { it.codeOff }
    val origVirtual = newData.virtualMethods.map { it.codeOff }
    var curDirect = origDirect
    var curVirtual = origVirtual
    var round = 0
    while (true) {
        if (++round > 10) {
            throw DexEditException("class_data code offsets did not converge")
        }
        val working = DexClassData(
            newData.staticFields, newData.instanceFields,
            newData.directMethods.mapIndexed { i, e -> e.copy(codeOff = curDirect[i]) },
            newData.virtualMethods.mapIndexed { i, e -> e.copy(codeOff = curVirtual[i]) },
            newData.span, newData.start
        )
        val built = dexBuildClassData(working)
        val (out, mapPosition) = dexReplaceBytes(
            bytes, items, pos, oldLen, built,
            keepOffsetValue = pos
        )
        val nextDirect = origDirect.map { if (it == 0) 0 else mapPosition(it) }
        val nextVirtual = origVirtual.map { if (it == 0) 0 else mapPosition(it) }
        if (nextDirect == curDirect && nextVirtual == curVirtual) return out to mapPosition
        curDirect = nextDirect
        curVirtual = nextVirtual
    }
}

/** A parsed annotations directory: the class annotation set
 *  offset and the three tables (absolute index + set offset,
 *  or ref-list offset for params). */
private data class DexAnnotationsDirectory(
    val classAnnOff: Int,
    val fieldEntries: List<Pair<Int, Int>>,
    val methodEntries: List<Pair<Int, Int>>,
    val paramEntries: List<Pair<Int, Int>>
)

/** Parse the annotations directory at [dirOff]. */
private fun dexParseAnnotationsDirectory(
    bytes: ByteArray,
    dirOff: Int,
    // v0.1.97: field/method table sizes, for range-checking the
    // directory entries (0 = do not check, for callers that only
    // read the sizes).
    fieldCount: Int = 0,
    methodCount: Int = 0
): DexAnnotationsDirectory {
    val classAnnOff = dexReadU32(bytes, dirOff)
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
    fun readEntries(count: Int, limit: Int, what: String): List<Pair<Int, Int>> {
        val out = ArrayList<Pair<Int, Int>>(count)
        repeat(count) {
            val idx = dexReadU32(bytes, p)
            p += 4
            val off = dexReadU32(bytes, p)
            p += 4
            // v0.1.97: the entries' indices come from the file
            // unchecked — the reorder below indexed the maps with
            // them and threw ArrayIndexOutOfBoundsException.
            if (limit > 0 && (idx < 0 || idx >= limit)) {
                throw DexEditException("annotation directory $what index out of range: $idx")
            }
            out.add(idx to off)
        }
        return out
    }
    val fields = readEntries(fieldSize, fieldCount, "field")
    val methods = readEntries(methodSize, methodCount, "method")
    val params = readEntries(paramSize, methodCount, "parameter")
    return DexAnnotationsDirectory(classAnnOff, fields, methods, params)
}

/** Serialise a parsed annotations directory back to bytes. */
private fun dexBuildAnnotationsDirectory(dir: DexAnnotationsDirectory): ByteArray {
    val out = ByteArray(16 + (dir.fieldEntries.size + dir.methodEntries.size + dir.paramEntries.size) * 8)
    dexWriteU32(out, 0, dir.classAnnOff)
    dexWriteU32(out, 4, dir.fieldEntries.size)
    dexWriteU32(out, 8, dir.methodEntries.size)
    dexWriteU32(out, 12, dir.paramEntries.size)
    var p = 16
    fun writeEntries(list: List<Pair<Int, Int>>) {
        for ((idx, off) in list) {
            dexWriteU32(out, p, idx)
            p += 4
            dexWriteU32(out, p, off)
            p += 4
        }
    }
    writeEntries(dir.fieldEntries)
    writeEntries(dir.methodEntries)
    writeEntries(dir.paramEntries)
    return out
}

/**
 * Replace the annotations directory at [dirOff] with [newDir].
 * The surviving set_off / ref_list_off values in the new
 * directory still hold old positions: they are patched through
 * the splice map after the replace (the replace itself drops
 * the old directory's fixed-u32 fields, so nothing is written
 * twice). The delta is exactly -8 per removed entry, a multiple
 * of 4, so no padding is needed. Returns the new bytes and the
 * position map.
 */
private fun dexReplaceAnnotationsDirectory(
    bytes: ByteArray,
    items: List<DexStringItem>,
    dirOff: Int,
    newDir: DexAnnotationsDirectory
): Pair<ByteArray, (Int) -> Int> {
    val oldSpan = dexAnnotationsDirectorySpan(bytes, dirOff)
    val built = dexBuildAnnotationsDirectory(newDir)
    val (out, mapPosition) = dexReplaceBytes(
        bytes, items, dirOff, oldSpan, built,
        keepOffsetValue = dirOff
    )
    // The new directory sits at dirOff in the output (kept);
    // patch each surviving offset through the map. The entries
    // are laid out field, method, param, 8 bytes each, offset
    // at +4 within the entry.
    var p = dirOff + 16
    fun patch(list: List<Pair<Int, Int>>) {
        for ((_, off) in list) {
            if (off != 0) {
                dexWriteU32(out, p + 4, mapPosition(off))
            }
            p += 8
        }
    }
    patch(newDir.fieldEntries)
    patch(newDir.methodEntries)
    patch(newDir.paramEntries)
    if (newDir.classAnnOff != 0) {
        dexWriteU32(out, dirOff, mapPosition(newDir.classAnnOff))
    }
    dexFixChecksums(out)
    return out to mapPosition
}

/**
 * Replace the static_values array at [staticOff] with
 * [newBytes] (a rebuilt encoded array). The new array is zero
 * padded so the total delta is a multiple of 4: encoded arrays
 * are packed byte streams, not 4-byte aligned, and the sections
 * after them (annotation sets, the map) are. Returns the new
 * bytes and the position map.
 */
private fun dexReplaceStaticValues(
    bytes: ByteArray,
    items: List<DexStringItem>,
    staticOff: Int,
    newBytes: ByteArray
): Pair<ByteArray, (Int) -> Int> {
    val oldSpan = dexEncodedArraySpan(bytes, staticOff)
    val delta = newBytes.size - oldSpan
    val pad = (4 - (delta % 4)) % 4
    val padded = if (pad == 0) newBytes else newBytes + ByteArray(pad)
    return dexReplaceBytes(
        bytes, items, staticOff, oldSpan, padded,
        keepOffsetValue = staticOff
    )
}

/**
 * Cut several byte ranges out of [bytes] in one pass (v0.1.47):
 * one walk on the intact file, one splice table, one assemble.
 * Cutting one range at a time and re-reading between cuts is
 * wrong — after a code item is cut, the class_data code_off
 * pointing at it is stale and the next walk reads garbage as
 * a code item. [splices] are the cuts (a static_values cut
 * carries its pad as replacement bytes — see dexDeleteClass);
 * a code item cut must already be rounded up to a multiple of
 * 4 (trailing pad bytes are zeros). [keepOffsetValues] are
 * section-start values that stay put (a cut first item: the
 * next item slides into its place). Returns the new bytes and
 * the position map.
 */
private fun dexDeleteRanges(
    bytes: ByteArray,
    items: List<DexStringItem>,
    splices: List<DexSplice>,
    keepOffsetValues: Set<Int> = emptySet()
): Pair<ByteArray, (Int) -> Int> {
    val header = dexReadHeader(bytes)
    val walk = dexWalkOffsets(bytes, header, items)
    val ranges = splices.map { it.pos until it.pos + it.oldLen }
    val built = dexBuildSplices(
        walk, splices,
        excludeCodeOffRanges = ranges
    )
    val (out, mapPosition) = dexAssembleSplices(
        bytes, header, walk, built,
        keepOffsetValues = keepOffsetValues,
        dropFixedU32Ranges = ranges
    )
    // The string_ids table holds FILE OFFSETS: every entry
    // pointing at or past a cut shifts too.
    for (i in 0 until header.stringIdsSize) {
        val entryPos = header.stringIdsOff + i * 4
        val value = dexReadU32(bytes, entryPos)
        dexWriteU32(out, mapPosition(entryPos), mapPosition(value))
    }
    dexFixChecksums(out)
    return out to mapPosition
}

/**
 * Remove the annotations-directory entry for [index] (a method
 * when [isMethod], else a field) from [classDescriptor]'s
 * directory, if the class has one and the entry is listed.
 * Returns the new bytes, unchanged when there is nothing to
 * drop — or when the directory is shared with another class
 * (its entries belong to both classes). The parameter table
 * entries for a deleted method stay as orphans (v0.1.44 rule).
 */
private fun dexDropAnnotationsEntry(
    bytes: ByteArray,
    classDescriptor: String,
    isMethod: Boolean,
    index: Int
): ByteArray {
    val header = dexReadHeader(bytes)
    val typeIdx = dexCurrentTypeIndex(bytes, classDescriptor)
    if (typeIdx < 0) return bytes
    val classDefIdx = dexFindClassDef(bytes, header, typeIdx)
    if (classDefIdx < 0) return bytes
    val annOff = dexReadU32(bytes, header.classDefsOff + classDefIdx * 32 + 20)
    if (annOff == 0) return bytes
    val shared = (0 until header.classDefsSize).count {
        dexReadU32(bytes, header.classDefsOff + it * 32 + 20) == annOff
    } > 1
    if (shared) return bytes
    val dir = dexParseAnnotationsDirectory(
        bytes, annOff, header.fieldIdsSize, header.methodIdsSize
    )
    val list = if (isMethod) dir.methodEntries else dir.fieldEntries
    if (list.none { it.first == index }) return bytes
    val newDir = if (isMethod) {
        dir.copy(methodEntries = dir.methodEntries.filter { it.first != index })
    } else {
        dir.copy(fieldEntries = dir.fieldEntries.filter { it.first != index })
    }
    val items = dexReadStringItems(bytes, header)
    val (out, _) = dexReplaceAnnotationsDirectory(bytes, items, annOff, newDir)
    return out
}

/** Verify a delete result before it is written: a full
 *  structural re-walk (throws on any corruption), the app's own
 *  parser opening the file, and valid checksums. */
private fun dexVerifyDeleteResult(bytes: ByteArray, file: File) {
    val header = dexReadHeader(bytes)
    dexWalkOffsets(bytes, header, dexReadStringItems(bytes, header))
    dexFixChecksums(bytes)
    dexVerifyChecksums(bytes)
    val tmp = File.createTempFile("dex-delete-verify", ".dex", file.parentFile)
    try {
        tmp.writeBytes(bytes)
        DexFile.open(tmp).use { dex ->
            dex.classCount
        }
    } finally {
        tmp.delete()
    }
}

/**
 * Delete the class [descriptor] from [file] (v0.1.47): cut its
 * class_def record, its class_data, its annotations directory,
 * its static_values array and every method's code item, all in
 * one splice pass on the intact bytes (see dexDeleteRanges).
 * The type record, its strings, the method_ids / field_ids
 * records, annotation sets and debug_info stay as orphans —
 * indices never shift, so nothing else needs remapping.
 * [protectedDescriptors] (manifest components, supplied by the
 * UI) are refused. Reference counts do NOT block here — the UI
 * confirms first; the counts are only for its dialog. Returns
 * true; throws DexEditException and leaves the file untouched
 * on any refusal or failure.
 */
fun dexDeleteClass(
    file: File,
    descriptor: String,
    protectedDescriptors: Set<String> = emptySet()
): Boolean {
    if (descriptor in protectedDescriptors) {
        throw DexEditException("class is protected: $descriptor")
    }
    val bytes = file.readBytes()
    val header = dexReadHeader(bytes)
    val typeIdx = dexCurrentTypeIndex(bytes, descriptor)
    if (typeIdx < 0) throw DexEditException("class not found: $descriptor")
    val classDefIdx = dexFindClassDef(bytes, header, typeIdx)
    if (classDefIdx < 0) {
        throw DexEditException("class has no definition: $descriptor")
    }
    val classDefBase = header.classDefsOff + classDefIdx * 32
    val dataOff = dexReadU32(bytes, classDefBase + 24)
    val annOff = dexReadU32(bytes, classDefBase + 20)
    val staticOff = dexReadU32(bytes, classDefBase + 28)
    val items = dexReadStringItems(bytes, header)
    val walk = dexWalkOffsets(bytes, header, items)
    // Sharing: another class using the same item means the bytes
    // stay — only the class_def record goes. (A shared class_data
    // also shares its methods' code items, so those stay too.)
    fun sharedAt(fieldOff: Int, off: Int): Boolean =
        off != 0 && (0 until header.classDefsSize).count {
            dexReadU32(bytes, header.classDefsOff + it * 32 + fieldOff) == off
        } > 1
    val classDataShared = sharedAt(24, dataOff)
    val annShared = sharedAt(20, annOff)
    val staticShared = sharedAt(28, staticOff)
    val codeUseCount = HashMap<Int, Int>()
    for ((_, value, _) in walk.codeOffs) {
        if (value != 0) codeUseCount[value] = (codeUseCount[value] ?: 0) + 1
    }
    val data = if (dataOff != 0) dexParseClassData(bytes, dataOff) else null
    val splices = ArrayList<DexSplice>()
    splices.add(DexSplice(classDefBase, 32, ByteArray(0)))
    var cutClassData = false
    if (data != null && !classDataShared) {
        splices.add(DexSplice(dataOff, data.span, ByteArray(0)))
        cutClassData = true
    }
    var cutAnnDir = false
    if (annOff != 0 && !annShared) {
        splices.add(DexSplice(annOff, dexAnnotationsDirectorySpan(bytes, annOff), ByteArray(0)))
        cutAnnDir = true
    }
    var cutStatic = false
    if (staticOff != 0 && !staticShared) {
        // Encoded arrays are packed byte streams: replace the
        // array with span%4 zero bytes so the total delta stays
        // a multiple of 4 (the sections after are 4-aligned).
        val span = dexEncodedArraySpan(bytes, staticOff)
        splices.add(DexSplice(staticOff, span, ByteArray(span % 4)))
        cutStatic = true
    }
    var cutCode = 0
    if (data != null && !classDataShared) {
        for (e in data.directMethods + data.virtualMethods) {
            if (e.codeOff == 0) continue
            if ((codeUseCount[e.codeOff] ?: 0) > 1) continue
            // Round the cut up to a multiple of 4: the stride to
            // the next code item is roundUp4(span) and the gap
            // bytes are zeros (real dex: 13,046/13,046).
            val span = dexCodeItemSpan(bytes, e.codeOff)
            splices.add(DexSplice(e.codeOff, (span + 3) / 4 * 4, ByteArray(0)))
            cutCode++
        }
    }
    // Section starts that are cut keep their value: the next
    // item slides into the cut one's place.
    val keep = HashSet<Int>()
    if (classDefIdx == 0) keep.add(header.classDefsOff)
    val classDataStart = dexMapEntry(bytes, header.mapOff, 0x2000)?.second
    if (cutClassData && classDataStart != null && classDataStart == dataOff) keep.add(dataOff)
    val codeStart = dexMapEntry(bytes, header.mapOff, 0x2001)?.second
    if (codeStart != null && splices.any { it.pos == codeStart }) keep.add(codeStart)
    val encodedStart = dexMapEntry(bytes, header.mapOff, 0x2005)?.second
    if (cutStatic && encodedStart != null && encodedStart == staticOff) keep.add(staticOff)
    val annDirStart = dexMapEntry(bytes, header.mapOff, 0x2006)?.second
    if (cutAnnDir && annDirStart != null && annDirStart == annOff) keep.add(annOff)
    val (out, mapPosition) = dexDeleteRanges(bytes, items, splices, keep)
    val newHeader = dexReadHeader(out)
    dexWriteU32(out, 96, newHeader.classDefsSize - 1)
    // Map sizes follow the bytes that actually went away. All
    // bumps are required=false: a dex may have no map at all
    // (mapOff == 0 — the synthetic fixture only writes one with
    // call sites / method handles), and a map may lack an entry
    // for an empty section; a missing entry has nothing for
    // dexdump to check, so skipping it is safe. The real dex
    // carries every entry, and the E2E repack proves the bumps
    // land there.
    if (header.mapOff != 0) {
        val newMapOff = mapPosition(header.mapOff)
        dexBumpMapEntrySize(out, newMapOff, 0x0006, -1, false)
        if (cutClassData) dexBumpMapEntrySize(out, newMapOff, 0x2000, -1, false)
        if (cutAnnDir) dexBumpMapEntrySize(out, newMapOff, 0x2006, -1, false)
        if (cutStatic) dexBumpMapEntrySize(out, newMapOff, 0x2005, -1, false)
        if (cutCode > 0) dexBumpMapEntrySize(out, newMapOff, 0x2001, -cutCode, false)
    }
    dexVerifyDeleteResult(out, file)
    file.writeBytes(out)
    return true
}

/**
 * Delete method [methodIndex] from class [classDescriptor]
 * (v0.1.47): rebuild the class's class_data without the entry
 * (the next entry's diff absorbs the deleted diff) and drop
 * the method's annotations-directory entry. The method's code
 * bytes and its method_ids record stay as orphans; indices
 * never shift. Refuses (file untouched) when the method is
 * still referenced (code / handle / annotation), when its name
 * is <init> or <clinit>, or when it is not in the class.
 */
fun dexDeleteMethod(file: File, classDescriptor: String, methodIndex: Int): Boolean {
    val bytes = file.readBytes()
    val header = dexReadHeader(bytes)
    val typeIdx = dexCurrentTypeIndex(bytes, classDescriptor)
    if (typeIdx < 0) throw DexEditException("class not found: $classDescriptor")
    val classDefIdx = dexFindClassDef(bytes, header, typeIdx)
    if (classDefIdx < 0) {
        throw DexEditException("class has no definition: $classDescriptor")
    }
    val classDefBase = header.classDefsOff + classDefIdx * 32
    val dataOff = dexReadU32(bytes, classDefBase + 24)
    if (dataOff == 0) throw DexEditException("class has no code: $classDescriptor")
    if ((0 until header.classDefsSize).count {
            dexReadU32(bytes, header.classDefsOff + it * 32 + 24) == dataOff
        } > 1
    ) {
        throw DexEditException("class data is shared with another class")
    }
    val data = dexParseClassData(bytes, dataOff)
    val inDirect = data.directMethods.any { it.methodIdx == methodIndex }
    val inVirtual = data.virtualMethods.any { it.methodIdx == methodIndex }
    if (!inDirect && !inVirtual) {
        throw DexEditException("method is not in this class")
    }
    val name = dexMethodName(bytes, header, methodIndex)
    if (name == "<init>" || name == "<clinit>") {
        throw DexEditException("cannot delete $name")
    }
    val refs = dexCountMethodRefsBytes(bytes, methodIndex)
    if (refs.total > 0) {
        throw DexEditException(
            "method is still referenced (${refs.code} code, " +
                "${refs.handles} handle, ${refs.annotations} annotation)"
        )
    }
    val newData = DexClassData(
        data.staticFields, data.instanceFields,
        data.directMethods.filter { it.methodIdx != methodIndex },
        data.virtualMethods.filter { it.methodIdx != methodIndex },
        data.span, data.start
    )
    val items = dexReadStringItems(bytes, header)
    val (bytes1, _) = dexReplaceClassData(bytes, items, dataOff, data.span, newData)
    val bytes2 = dexDropAnnotationsEntry(bytes1, classDescriptor, true, methodIndex)
    dexVerifyDeleteResult(bytes2, file)
    file.writeBytes(bytes2)
    return true
}

/**
 * Delete field [fieldIndex] from class [classDescriptor]
 * (v0.1.47): rebuild the class's class_data without the entry
 * (the next entry's diff absorbs the deleted diff), drop the
 * field's annotations-directory entry, and — for a static field
 * — drop the matching value from the static_values array (the
 * p-th static field owns the p-th value). The field_ids record
 * stays as an orphan; indices never shift. Refuses (file
 * untouched) when the field is still referenced, when it is not
 * in the class, when the static_values array does not match the
 * static fields, or when the array is shared with another class.
 */
fun dexDeleteField(file: File, classDescriptor: String, fieldIndex: Int): Boolean {
    val bytes = file.readBytes()
    val header = dexReadHeader(bytes)
    val typeIdx = dexCurrentTypeIndex(bytes, classDescriptor)
    if (typeIdx < 0) throw DexEditException("class not found: $classDescriptor")
    val classDefIdx = dexFindClassDef(bytes, header, typeIdx)
    if (classDefIdx < 0) {
        throw DexEditException("class has no definition: $classDescriptor")
    }
    val classDefBase = header.classDefsOff + classDefIdx * 32
    val dataOff = dexReadU32(bytes, classDefBase + 24)
    if (dataOff == 0) throw DexEditException("class has no code: $classDescriptor")
    if ((0 until header.classDefsSize).count {
            dexReadU32(bytes, header.classDefsOff + it * 32 + 24) == dataOff
        } > 1
    ) {
        throw DexEditException("class data is shared with another class")
    }
    val data = dexParseClassData(bytes, dataOff)
    val isStatic = data.staticFields.any { it.fieldIdx == fieldIndex }
    val isInstance = data.instanceFields.any { it.fieldIdx == fieldIndex }
    if (!isStatic && !isInstance) {
        throw DexEditException("field is not in this class")
    }
    val refs = dexCountFieldRefsBytes(bytes, fieldIndex)
    if (refs.total > 0) {
        throw DexEditException(
            "field is still referenced (${refs.code} code, " +
                "${refs.handles} handle, ${refs.annotations} annotation)"
        )
    }
    // Static values first, on the original bytes: the rebuilt
    // array holds only encoded values (no offsets), so it stays
    // valid after the class_data replacement below.
    var newStaticValues: ByteArray? = null
    if (isStatic) {
        val staticOff = dexReadU32(bytes, classDefBase + 28)
        if (staticOff != 0) {
            if ((0 until header.classDefsSize).count {
                    dexReadU32(bytes, header.classDefsOff + it * 32 + 28) == staticOff
                } > 1
            ) {
                throw DexEditException("static values are shared with another class")
            }
            val p = data.staticFields.indexOfFirst { it.fieldIdx == fieldIndex }
            val values = dexReadEncodedArrayValues(bytes, staticOff)
            if (values.size != data.staticFields.size) {
                throw DexEditException("static values do not match static fields")
            }
            val kept = values.filterIndexed { i, _ -> i != p }
            newStaticValues = dexBuildEncodedArray(kept)
        }
    }
    val newData = DexClassData(
        data.staticFields.filter { it.fieldIdx != fieldIndex },
        data.instanceFields.filter { it.fieldIdx != fieldIndex },
        data.directMethods, data.virtualMethods,
        data.span, data.start
    )
    val items = dexReadStringItems(bytes, header)
    val (bytes1, _) = dexReplaceClassData(bytes, items, dataOff, data.span, newData)
    var out = dexDropAnnotationsEntry(bytes1, classDescriptor, false, fieldIndex)
    if (newStaticValues != null) {
        val header1 = dexReadHeader(out)
        val typeIdx1 = dexCurrentTypeIndex(out, classDescriptor)
        val classDefIdx1 = dexFindClassDef(out, header1, typeIdx1)
        val staticOff1 = dexReadU32(out, header1.classDefsOff + classDefIdx1 * 32 + 28)
        val items1 = dexReadStringItems(out, header1)
        val (bytes2, _) = dexReplaceStaticValues(out, items1, staticOff1, newStaticValues)
        out = bytes2
    }
    dexVerifyDeleteResult(out, file)
    file.writeBytes(out)
    return true
}

/**
 * Insert [newValue] as a new pool string at its sorted position
 * (the pool must already be sorted) and remap every string index
 * at or past it. The string bytes go in at the end of the
 * string_data region first (so the table insert can point at
 * them), then the table entry, then the index remap through the
 * reorder machinery. Returns the new bytes and the new string's
 * index. Shorty coverage on the real dex is only 52.2%, so this
 * is not optional: refusing a missing shorty would fail about
 * half of all plausible signature edits.
 */
private fun dexInsertPoolString(
    bytes: ByteArray,
    items: List<DexStringItem>,
    newValue: String
): Pair<ByteArray, Int> {
    val header = dexReadHeader(bytes)
    val k = items.indexOfFirst { it.value > newValue }.let { if (it < 0) items.size else it }
    // The new item goes at the end of the string_data region; its
    // offset after the table insert below is regionEnd + 4.
    val regionEnd = items.maxOf { it.offset + it.span }
    val itemBytes = dexUlebBytes(newValue.length) +
        arscEncodeMutf8(newValue) + byteArrayOf(0)
    val paddedSize = (itemBytes.size + 3) / 4 * 4
    val itemPadded = itemBytes.copyOf(paddedSize)
    // Data first: the table insert below points at regionEnd + 4.
    val (bytesB, _) = dexInsertBytes(bytes, items, regionEnd, itemPadded)
    // Table entry: value regionEnd + 4 (the item moved by the
    // 4-byte entry itself).
    val entryBytes = ByteArray(4)
    dexWriteU32(entryBytes, 0, regionEnd + 4)
    val (bytesA, _) = dexInsertBytes(
        bytesB, items, header.stringIdsOff + k * 4, entryBytes,
        keepOffsetValue = if (k == 0) header.stringIdsOff else null
    )
    dexWriteU32(bytesA, 56, header.stringIdsSize + 1)
    // The map tracks the pool too: its string_ids and
    // string_data sizes grow by one as well (dexdump verifies
    // them — a missing bump fails with "Bad size for section",
    // caught 2026-12-06 by dexdump on the E2E repack).
    val headerA0 = dexReadHeader(bytesA)
    if (headerA0.mapOff != 0) {
        dexBumpMapEntrySize(bytesA, headerA0.mapOff, 0x0001)
        dexBumpMapEntrySize(bytesA, headerA0.mapOff, 0x2002)
    }
    dexFixChecksums(bytesA)
    // Remap every string index at or past the insertion through
    // the reorder machinery; the table is already in its new
    // order, so the reorder is identity there and only the sites
    // move.
    val headerA = dexReadHeader(bytesA)
    val itemsA = dexReadStringItems(bytesA, headerA)
    val oldToNew = IntArray(header.stringIdsSize) { if (it < k) it else it + 1 }
    val identity = IntArray(header.stringIdsSize + 1) { it }
    val out = dexReorderAndRemap(bytesA, headerA, itemsA, identity, oldToNew)
    return out to k
}

/**
 * Remap every type index in [bytes] by [oldToNew] (old index ->
 * new index), for a type table insertion or a re-sort. The walk
 * collects every type site (proto return, type_list entries,
 * field type, method class, class_def class/superclass,
 * annotation type, VALUE_TYPE payloads, code type references);
 * U32/U16 sites are rewritten in place, ULEB/FIXED_LE sites
 * whose new index needs a different byte width go through a
 * splice (a FIXED_LE payload grows together with its header
 * byte's value_arg, the string-site rule). The string table
 * itself is untouched — only type indices move.
 */
private fun dexRemapTypeSites(
    bytes: ByteArray,
    oldToNew: IntArray
): ByteArray {
    val header = dexReadHeader(bytes)
    val items = dexReadStringItems(bytes, header)
    val walk = dexWalkOffsets(bytes, header, items)
    val splices = ArrayList<DexSplice>()
    val inPlace = ArrayList<DexStringSite>()
    for (site in walk.typeSites) {
        val newIndex = oldToNew[site.oldIndex]
        when (site.kind) {
            DexSiteKind.U32 -> inPlace.add(site)
            DexSiteKind.U16 -> {
                if (newIndex >= 65536) {
                    throw DexEditException("type index no longer fits in 16 bits")
                }
                inPlace.add(site)
            }
            DexSiteKind.ULEB -> {
                if (dexUleb128Size(newIndex) == site.width) inPlace.add(site)
                else splices.add(DexSplice(site.pos, site.width, dexUlebBytes(newIndex)))
            }
            DexSiteKind.FIXED_LE -> {
                if (dexFitsInBytes(newIndex, site.width)) {
                    inPlace.add(site)
                } else {
                    // The payload no longer fits: grow it, and the
                    // header byte's value_arg with it. The splice
                    // covers the header byte too (pos - 1).
                    val newWidth = dexBytesNeeded(newIndex)
                    val newBytes = ByteArray(1 + newWidth)
                    newBytes[0] = (((newWidth - 1) shl 5) or 0x18).toByte()
                    for (b in 0 until newWidth) {
                        newBytes[1 + b] = ((newIndex ushr (b * 8)) and 0xFF).toByte()
                    }
                    splices.add(DexSplice(site.pos - 1, site.width + 1, newBytes))
                }
            }
            DexSiteKind.ULEB_P1 -> {
                throw DexEditException("type index stored as uleb128p1")
            }
        }
    }
    // v0.1.44: assembly, header, stored offsets and code_offs all
    // go through the shared splice core, like dexReorderAndRemap.
    val (out, mapPosition) = dexAssembleSplices(bytes, header, walk, splices)
    // The string_ids table holds FILE OFFSETS: a splice before a
    // string_data item would move it (no type site sits before
    // the string data in practice, but the map is exact either
    // way).
    for (i in 0 until header.stringIdsSize) {
        val entryPos = header.stringIdsOff + i * 4
        val value = dexReadU32(bytes, entryPos)
        dexWriteU32(out, mapPosition(entryPos), mapPosition(value))
    }
    // In-place site rewrites (index values, not file offsets).
    for (site in inPlace) {
        val newIndex = oldToNew[site.oldIndex]
        val newPos = mapPosition(site.pos)
        when (site.kind) {
            DexSiteKind.U32 -> dexWriteU32(out, newPos, newIndex)
            DexSiteKind.U16 -> {
                out[newPos] = (newIndex and 0xFF).toByte()
                out[newPos + 1] = ((newIndex ushr 8) and 0xFF).toByte()
            }
            DexSiteKind.ULEB -> dexWriteUleb128(out, newPos, newIndex)
            DexSiteKind.FIXED_LE -> {
                for (b in 0 until site.width) {
                    out[newPos + b] = ((newIndex ushr (b * 8)) and 0xFF).toByte()
                }
            }
            DexSiteKind.ULEB_P1 -> {
                throw DexEditException("type index stored as uleb128p1")
            }
        }
    }
    dexFixChecksums(out)
    return out
}

/**
 * Remap every proto index in [bytes] by [oldToNew] (old index ->
 * new index), for an id-table re-sort after a pool reorder.
 * Sites: the proto_idx in every method_ids record (u16 at +2),
 * every invoke-polymorphic / const-method-type proto operand in
 * code (walk.protoCodeSites, u16), and every VALUE_METHOD_TYPE
 * (0x15) encoded value (FIXED_LE, grown together with its header
 * byte's value_arg when it no longer fits). Mirrors
 * dexRemapTypeSites: the string_ids table holds file offsets,
 * so it goes through the splice map too.
 */
private fun dexRemapProtoSites(
    bytes: ByteArray,
    oldToNew: IntArray
): ByteArray {
    val header = dexReadHeader(bytes)
    val items = dexReadStringItems(bytes, header)
    val walk = dexWalkOffsets(bytes, header, items)
    val splices = ArrayList<DexSplice>()
    val inPlace = ArrayList<DexStringSite>()
    for (i in 0 until header.methodIdsSize) {
        val pos = header.methodIdsOff + i * 8 + 2
        val old = dexReadU16(bytes, pos)
        if (old < 0 || old >= oldToNew.size) {
            throw DexEditException("proto index out of range: $old")
        }
        if (oldToNew[old] >= 65536) {
            throw DexEditException("proto index no longer fits in 16 bits")
        }
        inPlace.add(DexStringSite(pos, DexSiteKind.U16, old, 0))
    }
    for ((pos, _, old) in walk.protoCodeSites) {
        // v0.1.97: the collection step range-checks now, but this
        // is the last line of defence for a site built elsewhere.
        if (old < 0 || old >= oldToNew.size) {
            throw DexEditException("proto index out of range: $old")
        }
        if (oldToNew[old] >= 65536) {
            throw DexEditException("proto index no longer fits in 16 bits")
        }
        inPlace.add(DexStringSite(pos, DexSiteKind.U16, old, 0))
    }
    for ((pos, width, old) in walk.methodTypeSites) {
        // v0.1.97: same range check — an unchecked old here
        // indexed the map out of range on a corrupt dex.
        if (old < 0 || old >= oldToNew.size) {
            throw DexEditException("proto index out of range: $old")
        }
        val newIndex = oldToNew[old]
        if (dexFitsInBytes(newIndex, width)) {
            inPlace.add(DexStringSite(pos, DexSiteKind.FIXED_LE, old, width))
        } else {
            val newWidth = dexBytesNeeded(newIndex)
            val newBytes = ByteArray(1 + newWidth)
            newBytes[0] = (((newWidth - 1) shl 5) or 0x15).toByte()
            for (b in 0 until newWidth) {
                newBytes[1 + b] = ((newIndex ushr (b * 8)) and 0xFF).toByte()
            }
            splices.add(DexSplice(pos - 1, width + 1, newBytes))
        }
    }
    val (out, mapPosition) = dexAssembleSplices(bytes, header, walk, splices)
    for (i in 0 until header.stringIdsSize) {
        val entryPos = header.stringIdsOff + i * 4
        val value = dexReadU32(bytes, entryPos)
        dexWriteU32(out, mapPosition(entryPos), mapPosition(value))
    }
    for (site in inPlace) {
        val newIndex = oldToNew[site.oldIndex]
        val newPos = mapPosition(site.pos)
        when (site.kind) {
            DexSiteKind.U16 -> {
                out[newPos] = (newIndex and 0xFF).toByte()
                out[newPos + 1] = ((newIndex ushr 8) and 0xFF).toByte()
            }
            DexSiteKind.FIXED_LE -> {
                for (b in 0 until site.width) {
                    out[newPos + b] = ((newIndex ushr (b * 8)) and 0xFF).toByte()
                }
            }
            else -> throw DexEditException("unexpected proto site kind")
        }
    }
    dexFixChecksums(out)
    return out
}

/**
 * Remap every method and field index in [bytes] by
 * [methodOldToNew] / [fieldOldToNew], for an id-table re-sort
 * after a pool reorder. Sites: every invoke method operand and
 * every field read/write operand in code (u16), every method /
 * field index named by a method_handle record (u16), and every
 * VALUE_METHOD (0x1a) / VALUE_FIELD (0x19) / VALUE_ENUM (0x1b)
 * encoded value (FIXED_LE, grown together with its header
 * byte's value_arg when it no longer fits — the header byte's
 * value type is read from the file, not assumed). Annotation
 * directory entries are NOT in here: the directory rewrite in
 * dexReorderIdTables changes their indices and re-sorts them in
 * one step, and a second remap would move them twice.
 */
private fun dexRemapFieldMethodSites(
    bytes: ByteArray,
    fieldOldToNew: IntArray,
    methodOldToNew: IntArray
): ByteArray {
    val header = dexReadHeader(bytes)
    val items = dexReadStringItems(bytes, header)
    val walk = dexWalkOffsets(bytes, header, items)
    val splices = ArrayList<DexSplice>()
    // Each in-place site carries the map it remaps with, in the
    // parallel list below — method and field sites share the
    // same shapes, so the position alone cannot tell them apart.
    val inPlace = ArrayList<DexStringSite>()
    val inPlaceMaps = ArrayList<IntArray>()
    fun addU16(pos: Int, old: Int, map: IntArray) {
        if (old < 0 || old >= map.size) {
            throw DexEditException("method or field index out of range: $old")
        }
        if (map[old] >= 65536) {
            throw DexEditException("method or field index no longer fits in 16 bits")
        }
        inPlace.add(DexStringSite(pos, DexSiteKind.U16, old, 0))
        inPlaceMaps.add(map)
    }
    fun addFixed(pos: Int, width: Int, old: Int, map: IntArray) {
        val newIndex = map[old]
        if (dexFitsInBytes(newIndex, width)) {
            inPlace.add(DexStringSite(pos, DexSiteKind.FIXED_LE, old, width))
            inPlaceMaps.add(map)
        } else {
            val valueType = bytes[pos - 1].toInt() and 0x1F
            val newWidth = dexBytesNeeded(newIndex)
            val newBytes = ByteArray(1 + newWidth)
            newBytes[0] = (((newWidth - 1) shl 5) or valueType).toByte()
            for (b in 0 until newWidth) {
                newBytes[1 + b] = ((newIndex ushr (b * 8)) and 0xFF).toByte()
            }
            splices.add(DexSplice(pos - 1, width + 1, newBytes))
        }
    }
    for ((pos, _, old) in walk.methodCodeSites) addU16(pos, old, methodOldToNew)
    for ((pos, _, old) in walk.fieldCodeSites) addU16(pos, old, fieldOldToNew)
    for ((pos, _, old) in walk.handleMethodSites) addU16(pos, old, methodOldToNew)
    for ((pos, _, old) in walk.handleFieldSites) addU16(pos, old, fieldOldToNew)
    for ((pos, width, old) in walk.methodValueSites) addFixed(pos, width, old, methodOldToNew)
    for ((pos, width, old) in walk.fieldValueSites) addFixed(pos, width, old, fieldOldToNew)
    val (out, mapPosition) = dexAssembleSplices(bytes, header, walk, splices)
    for (i in 0 until header.stringIdsSize) {
        val entryPos = header.stringIdsOff + i * 4
        val value = dexReadU32(bytes, entryPos)
        dexWriteU32(out, mapPosition(entryPos), mapPosition(value))
    }
    for ((site, map) in inPlace.zip(inPlaceMaps)) {
        val newIndex = map[site.oldIndex]
        val newPos = mapPosition(site.pos)
        when (site.kind) {
            DexSiteKind.U16 -> {
                out[newPos] = (newIndex and 0xFF).toByte()
                out[newPos + 1] = ((newIndex ushr 8) and 0xFF).toByte()
            }
            DexSiteKind.FIXED_LE -> {
                for (b in 0 until site.width) {
                    out[newPos + b] = ((newIndex ushr (b * 8)) and 0xFF).toByte()
                }
            }
            else -> throw DexEditException("unexpected method or field site kind")
        }
    }
    dexFixChecksums(out)
    return out
}

/**
 * Re-sort the four groups of every class_data item whose order
 * moved under the field/method re-sort, and permute the
 * static_values array of the same class so each value stays
 * attached to its field. Classes whose relative order did not
 * change are left byte-identical. A static_values array whose
 * entry count does not match the static field count refuses the
 * edit instead of mis-attaching values.
 */
private fun dexReorderClassData(
    bytes: ByteArray,
    fieldOldToNew: IntArray,
    methodOldToNew: IntArray
): ByteArray {
    val header0 = dexReadHeader(bytes)
    val plans = ArrayList<Triple<Int, DexClassData, Int>>()
    val staticNewValues = HashMap<Int, List<ByteArray>>()
    for (def in 0 until header0.classDefsSize) {
        val base = header0.classDefsOff + def * 32
        val dataOff = dexReadU32(bytes, base + 24)
        if (dataOff == 0) continue
        val data = dexParseClassData(bytes, dataOff)
        val newStatic = data.staticFields.sortedBy { fieldOldToNew[it.fieldIdx] }
        val newInstance = data.instanceFields.sortedBy { fieldOldToNew[it.fieldIdx] }
        val newDirect = data.directMethods.sortedBy { methodOldToNew[it.methodIdx] }
        val newVirtual = data.virtualMethods.sortedBy { methodOldToNew[it.methodIdx] }
        // dexBuildClassData writes diffs of the indices the
        // entries carry, so the entries must hold the NEW
        // indices here — sorting old indices into new order
        // and writing them as-is would emit a negative delta
        // the moment two entries swap (count/flag -> flag/count
        // wrote -1 and the next walk died on the uleb128).
        val renamedStatic =
            newStatic.map { it.copy(fieldIdx = fieldOldToNew[it.fieldIdx]) }
        val renamedInstance =
            newInstance.map { it.copy(fieldIdx = fieldOldToNew[it.fieldIdx]) }
        val renamedDirect =
            newDirect.map { it.copy(methodIdx = methodOldToNew[it.methodIdx]) }
        val renamedVirtual =
            newVirtual.map { it.copy(methodIdx = methodOldToNew[it.methodIdx]) }
        // Skip only when nothing moved at all: a group whose
        // relative order did not change still has to be
        // rewritten when its indices moved (the table was
        // permuted under it — Foo's [hello, run] keeps its
        // order but hello is no longer method 0, and leaving
        // the old indices in class_data points the code at
        // the wrong method).
        if (renamedStatic == data.staticFields &&
            renamedInstance == data.instanceFields &&
            renamedDirect == data.directMethods &&
            renamedVirtual == data.virtualMethods
        ) {
            continue
        }
        val staticOff = dexReadU32(bytes, base + 28)
        if (staticOff != 0) {
            val values = dexReadEncodedArrayValues(bytes, staticOff)
            if (values.size != data.staticFields.size) {
                throw DexEditException("static values count does not match static field count")
            }
            val oldPosByField =
                data.staticFields.mapIndexed { i, e -> e.fieldIdx to i }.toMap()
            staticNewValues[def] =
                newStatic.map { values[oldPosByField[it.fieldIdx]!!] }
        }
        plans.add(
            Triple(
                def,
                DexClassData(
                    renamedStatic, renamedInstance, renamedDirect, renamedVirtual,
                    data.span, data.start
                ),
                staticOff
            )
        )
    }
    if (plans.isEmpty()) return bytes
    var cur = bytes
    for ((def, data, _) in plans) {
        val header = dexReadHeader(cur)
        val items = dexReadStringItems(cur, header)
        val dataOff = dexReadU32(cur, header.classDefsOff + def * 32 + 24)
        val (out, _) = dexReplaceClassData(cur, items, dataOff, data.span, data)
        cur = out
    }
    for ((def, newValues) in staticNewValues) {
        val header = dexReadHeader(cur)
        val items = dexReadStringItems(cur, header)
        val staticOff = dexReadU32(cur, header.classDefsOff + def * 32 + 28)
        val (out, _) = dexReplaceStaticValues(
            cur, items, staticOff, dexBuildEncodedArray(newValues)
        )
        cur = out
    }
    return cur
}

/**
 * Re-sort the field/method/param tables of every annotations
 * directory whose entries moved under the field/method re-sort,
 * remapping the absolute indices at the same time. Directories
 * whose entries did not move are left byte-identical. The
 * annotation sets themselves are untouched.
 */
private fun dexReorderAnnotationDirs(
    bytes: ByteArray,
    fieldOldToNew: IntArray,
    methodOldToNew: IntArray
): ByteArray {
    val header0 = dexReadHeader(bytes)
    val plans = ArrayList<Pair<Int, DexAnnotationsDirectory>>()
    for (def in 0 until header0.classDefsSize) {
        val annOff = dexReadU32(bytes, header0.classDefsOff + def * 32 + 20)
        if (annOff == 0) continue
        val dir = dexParseAnnotationsDirectory(
            bytes, annOff, header0.fieldIdsSize, header0.methodIdsSize
        )
        val newFields = dir.fieldEntries
            .map { (idx, off) -> fieldOldToNew[idx] to off }.sortedBy { it.first }
        val newMethods = dir.methodEntries
            .map { (idx, off) -> methodOldToNew[idx] to off }.sortedBy { it.first }
        val newParams = dir.paramEntries
            .map { (idx, off) -> methodOldToNew[idx] to off }.sortedBy { it.first }
        if (newFields == dir.fieldEntries &&
            newMethods == dir.methodEntries && newParams == dir.paramEntries
        ) {
            continue
        }
        plans.add(
            def to DexAnnotationsDirectory(
                dir.classAnnOff, newFields, newMethods, newParams
            )
        )
    }
    var cur = bytes
    for ((def, dir) in plans) {
        val header = dexReadHeader(cur)
        val items = dexReadStringItems(cur, header)
        val annOff = dexReadU32(cur, header.classDefsOff + def * 32 + 20)
        val (out, _) = dexReplaceAnnotationsDirectory(cur, items, annOff, dir)
        cur = out
    }
    return cur
}

/**
 * Permute the id-table records into their new order, in place:
 * the records' index fields were already remapped by the
 * remap passes, so this only moves whole records. class_defs
 * do NOT move: their order is not sorted by class index (R8's
 * own output has 237 class_idx inversions and passes dexdump)
 * — the rule dexdump enforces is superclass-before-subclass,
 * and sorting by class index would break it the moment a
 * subclass descriptor sorts before its superclass's.
 * Leaving the records in place keeps that order intact: the
 * (class, super) pairs still name the same types, only
 * renumbered.
 */
private fun dexPermuteIdTables(
    bytes: ByteArray,
    typeOldToNew: IntArray,
    protoOldToNew: IntArray,
    fieldOldToNew: IntArray,
    methodOldToNew: IntArray
): ByteArray {
    val header = dexReadHeader(bytes)
    val out = bytes.copyOf()
    for (old in 0 until header.typeIdsSize) {
        val new = typeOldToNew[old]
        bytes.copyInto(
            out, header.typeIdsOff + new * 4,
            header.typeIdsOff + old * 4, header.typeIdsOff + old * 4 + 4
        )
    }
    for (old in 0 until header.protoIdsSize) {
        val new = protoOldToNew[old]
        bytes.copyInto(
            out, header.protoIdsOff + new * 12,
            header.protoIdsOff + old * 12, header.protoIdsOff + old * 12 + 12
        )
    }
    for (old in 0 until header.fieldIdsSize) {
        val new = fieldOldToNew[old]
        bytes.copyInto(
            out, header.fieldIdsOff + new * 8,
            header.fieldIdsOff + old * 8, header.fieldIdsOff + old * 8 + 8
        )
    }
    for (old in 0 until header.methodIdsSize) {
        val new = methodOldToNew[old]
        bytes.copyInto(
            out, header.methodIdsOff + new * 8,
            header.methodIdsOff + old * 8, header.methodIdsOff + old * 8 + 8
        )
    }
    return out
}

/** The result of an id-table reorder: the new bytes and the
 *  four old -> new index maps. A plain class, not a data class:
 *  no generated toString, so the dex pool paren count does not
 *  move. */
private class DexIdReorder(
    val bytes: ByteArray,
    val typeOldToNew: IntArray,
    val protoOldToNew: IntArray,
    val fieldOldToNew: IntArray,
    val methodOldToNew: IntArray
)

/** Inverse of an old -> new permutation: inv[new] = old. */
private fun dexInvertOrder(oldToNew: IntArray): IntArray {
    val inv = IntArray(oldToNew.size)
    for (old in oldToNew.indices) inv[oldToNew[old]] = old
    return inv
}

/**
 * Re-sort the id tables after a pool reorder moved their sort
 * keys, and remap every method/field/type/proto reference to
 * follow. The pool itself must already be re-sorted (the string
 * indices in the file are the new ones when this runs, so the
 * sort keys are read straight from the current records). Order
 * of work matters: class_data and annotation directories are
 * rewritten first (variable-length rewrites through the splice
 * machinery), then the type/proto/field/method reference sites
 * are remapped in place, and only then are the table records
 * permuted — remapping after a permutation would move the new
 * values a second time. When all four maps are identity the
 * input bytes are returned untouched.
 */
private fun dexReorderIdTables(bytes: ByteArray): DexIdReorder {
    val header = dexReadHeader(bytes)
    val items = dexReadStringItems(bytes, header)
    // Types sort by descriptor string value (the pool is already
    // in its new order, so the descriptor index in each record
    // is the new one).
    val typeOrder = (0 until header.typeIdsSize).sortedWith(
        compareBy<Int> {
            items[dexReadU32(bytes, header.typeIdsOff + it * 4)].value
        }.thenBy { it }
    )
    val typeOldToNew = IntArray(header.typeIdsSize)
    for (newIdx in typeOrder.indices) typeOldToNew[typeOrder[newIdx]] = newIdx
    // Protos sort by (new return type, new parameter list).
    val protoKeys = (0 until header.protoIdsSize).map { i ->
        val base = header.protoIdsOff + i * 12
        val ret = typeOldToNew[dexReadU32(bytes, base + 4)]
        val params = dexReadTypeList(bytes, dexReadU32(bytes, base + 8))
            .map { typeOldToNew[it] }
        ret to params
    }
    val protoOrder = protoKeys.indices.sortedWith { a, b ->
        val c = dexCompareProtoKeys(
            protoKeys[a].first, protoKeys[a].second,
            protoKeys[b].first, protoKeys[b].second
        )
        if (c != 0) c else a.compareTo(b)
    }
    val protoOldToNew = IntArray(header.protoIdsSize)
    for (newIdx in protoOrder.indices) protoOldToNew[protoOrder[newIdx]] = newIdx
    // Fields sort by (new class, new name string index, new type).
    val fieldOrder = (0 until header.fieldIdsSize).sortedWith(
        compareBy<Int> { typeOldToNew[dexReadU16(bytes, header.fieldIdsOff + it * 8)] }
            .thenBy { dexReadU32(bytes, header.fieldIdsOff + it * 8 + 4) }
            .thenBy { typeOldToNew[dexReadU16(bytes, header.fieldIdsOff + it * 8 + 2)] }
            .thenBy { it }
    )
    val fieldOldToNew = IntArray(header.fieldIdsSize)
    for (newIdx in fieldOrder.indices) fieldOldToNew[fieldOrder[newIdx]] = newIdx
    // Methods sort by (new class, new name string index, new proto).
    val methodOrder = (0 until header.methodIdsSize).sortedWith(
        compareBy<Int> { typeOldToNew[dexReadU16(bytes, header.methodIdsOff + it * 8)] }
            .thenBy { dexReadU32(bytes, header.methodIdsOff + it * 8 + 4) }
            .thenBy { protoOldToNew[dexReadU16(bytes, header.methodIdsOff + it * 8 + 2)] }
            .thenBy { it }
    )
    val methodOldToNew = IntArray(header.methodIdsSize)
    for (newIdx in methodOrder.indices) methodOldToNew[methodOrder[newIdx]] = newIdx
    fun isIdentity(map: IntArray): Boolean = map.indices.all { map[it] == it }
    if (isIdentity(typeOldToNew) && isIdentity(protoOldToNew) &&
        isIdentity(fieldOldToNew) && isIdentity(methodOldToNew)
    ) {
        return DexIdReorder(
            bytes, typeOldToNew, protoOldToNew, fieldOldToNew, methodOldToNew
        )
    }
    var cur = dexReorderClassData(bytes, fieldOldToNew, methodOldToNew)
    cur = dexReorderAnnotationDirs(cur, fieldOldToNew, methodOldToNew)
    cur = dexRemapTypeSites(cur, typeOldToNew)
    cur = dexRemapProtoSites(cur, protoOldToNew)
    cur = dexRemapFieldMethodSites(cur, fieldOldToNew, methodOldToNew)
    cur = dexPermuteIdTables(
        cur, typeOldToNew, protoOldToNew, fieldOldToNew, methodOldToNew
    )
    dexFixChecksums(cur)
    return DexIdReorder(
        cur, typeOldToNew, protoOldToNew, fieldOldToNew, methodOldToNew
    )
}

/**
 * Insert [descriptor] as a new type at its sorted position in
 * type_ids and remap every type index at or past it. The
 * descriptor's string must already be in the pool (the caller
 * inserts it first when missing). Returns the new bytes and the
 * new type's index. The proto table needs no re-sort: a monotone
 * type remap preserves the relative order of the proto sort keys.
 */
private fun dexInsertType(
    bytes: ByteArray,
    items: List<DexStringItem>,
    descriptor: String
): Pair<ByteArray, Int> {
    val header = dexReadHeader(bytes)
    if (header.mapOff == 0) {
        throw DexEditException("cannot insert a type without a map")
    }
    val stringIdx = items.indexOfFirst { it.value == descriptor }
    if (stringIdx < 0) {
        throw DexEditException("type descriptor not in pool: $descriptor")
    }
    // Where the new type sorts: the first existing type whose
    // descriptor is greater; an existing type is a no-op.
    var k = header.typeIdsSize
    for (i in 0 until header.typeIdsSize) {
        val descIdx = dexReadU32(bytes, header.typeIdsOff + i * 4)
        if (items[descIdx].value == descriptor) return bytes to i
        if (items[descIdx].value > descriptor) {
            k = i
            break
        }
    }
    val record = ByteArray(4)
    dexWriteU32(record, 0, stringIdx)
    val insertPos = header.typeIdsOff + k * 4
    val (out, mapPosition) = dexInsertBytes(
        bytes, items, insertPos, record,
        keepOffsetValue = if (k == 0) header.typeIdsOff else null
    )
    // One more type in the table and in the map (when the map
    // carries a type_ids entry at all).
    val newHeader = dexReadHeader(out)
    dexWriteU32(out, 64, newHeader.typeIdsSize + 1)
    dexBumpMapEntrySize(out, mapPosition(header.mapOff), 0x0002, 1, false)
    // Every type index at or past the insertion moves up one.
    val oldToNew = IntArray(header.typeIdsSize) { if (it < k) it else it + 1 }
    val remapped = dexRemapTypeSites(out, oldToNew)
    dexFixChecksums(remapped)
    return remapped to k
}

private fun dexReorderAndRemap(
    mid: ByteArray,
    header: DexHeader,
    items: List<DexStringItem>,
    newOrder: IntArray,
    oldToNew: IntArray
): ByteArray {
    val walk = dexWalkOffsets(mid, header, items)
    val sites = walk.stringSites
    val splices = ArrayList<DexSplice>()
    val inPlace = ArrayList<DexStringSite>()
    for (site in sites) {
        val newIndex = oldToNew[site.oldIndex]
        when (site.kind) {
            DexSiteKind.U32 -> inPlace.add(site)
            DexSiteKind.U16 -> {
                if (newIndex >= 65536) {
                    throw DexEditException("const-string index no longer fits in 16 bits")
                }
                inPlace.add(site)
            }
            DexSiteKind.ULEB -> {
                if (dexUleb128Size(newIndex) == site.width) inPlace.add(site)
                else splices.add(DexSplice(site.pos, site.width, dexUlebBytes(newIndex)))
            }
            DexSiteKind.ULEB_P1 -> {
                if (dexUleb128Size(newIndex + 1) == site.width) inPlace.add(site)
                else splices.add(
                    DexSplice(site.pos, site.width, dexUlebBytes(newIndex + 1))
                )
            }
            DexSiteKind.FIXED_LE -> {
                if (dexFitsInBytes(newIndex, site.width)) {
                    inPlace.add(site)
                } else {
                    // The payload no longer fits: grow it, and the
                    // header byte's value_arg with it. The splice
                    // covers the header byte too (pos - 1).
                    val newWidth = dexBytesNeeded(newIndex)
                    val newBytes = ByteArray(1 + newWidth)
                    newBytes[0] = (((newWidth - 1) shl 5) or 0x17).toByte()
                    for (b in 0 until newWidth) {
                        newBytes[1 + b] = ((newIndex ushr (b * 8)) and 0xFF).toByte()
                    }
                    splices.add(DexSplice(site.pos - 1, site.width + 1, newBytes))
                }
            }
        }
    }
    // v0.1.43: assembly, header, stored offsets and code_offs all
    // go through the shared splice core now.
    val (out, mapPosition) = dexAssembleSplices(mid, header, walk, splices)
    // string_ids table: the new order (string_data blocks do not
    // move; only the table is re-sorted).
    for (newIdx in newOrder.indices) {
        val oldIdx = newOrder[newIdx]
        dexWriteU32(
            out, header.stringIdsOff + newIdx * 4,
            mapPosition(items[oldIdx].offset)
        )
    }
    // In-place site rewrites (index values, not file offsets).
    for (site in inPlace) {
        val newIndex = oldToNew[site.oldIndex]
        val newPos = mapPosition(site.pos)
        when (site.kind) {
            DexSiteKind.U32 -> dexWriteU32(out, newPos, newIndex)
            DexSiteKind.U16 -> {
                out[newPos] = (newIndex and 0xFF).toByte()
                out[newPos + 1] = ((newIndex ushr 8) and 0xFF).toByte()
            }
            DexSiteKind.ULEB -> dexWriteUleb128(out, newPos, newIndex)
            DexSiteKind.ULEB_P1 -> dexWriteUleb128(out, newPos, newIndex + 1)
            DexSiteKind.FIXED_LE -> {
                for (b in 0 until site.width) {
                    out[newPos + b] = ((newIndex ushr (b * 8)) and 0xFF).toByte()
                }
            }
        }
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
    val insns: IntArray,
    /** v0.1.40: debug line numbers must not move either. */
    val lineByPc: Map<Int, Int>
)

private class DexExpected(
    val strings: List<String>,
    val classCount: Int,
    val methodCount: Int,
    /** v0.1.42: keyed by class-def index, not descriptor — a
     *  class rename changes the descriptor itself, so a
     *  descriptor key would miss the renamed class entirely
     *  (v0.1.40's verifier threw "annotations changed after
     *  edit" on every class rename). Class-def order never
     *  moves on an edit, so the index is stable. */
    val annotationTotals: Map<Int, Int>,
    /** v0.1.40: everything a pool reorder must leave identical
     *  (resolved values, not indices). Keyed by class-def
     *  index, same reason as annotationTotals. */
    val annotationTexts: Map<Int, String>,
    /** v0.1.73: class descriptors in class-def order, so the
     *  string-edit verifier can find a class by descriptor when
     *  the class-def table itself was re-sorted (the index keys
     *  above no longer mean the same class). */
    val descriptors: List<String>,
    val typeDescriptors: List<String>,
    val protoShorties: List<String>,
    /** v0.1.43: one protoAt text per proto, so the signature
     *  verifier can compare the proto table as resolved values. */
    val protoSigs: List<String>,
    val fieldNames: List<String>,
    val methodNames: List<String>,
    val sourceFiles: List<String?>,
    val callSiteTexts: List<String>,
    val methodHandleTexts: List<String>,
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

/** One canonical string for all annotations of a class, so the
 *  verifier can compare them as text. */
private fun dexAnnotationText(ann: DexClassAnnotations): String {
    val sb = StringBuilder()
    for (a in ann.classAnnotations) sb.append(a.render()).append('\n')
    for ((k, v) in ann.fieldAnnotations.entries.sortedBy { it.key }) {
        for (a in v) sb.append("f").append(k).append(':').append(a.render()).append('\n')
    }
    for ((k, v) in ann.methodAnnotations.entries.sortedBy { it.key }) {
        for (a in v) sb.append("m").append(k).append(':').append(a.render()).append('\n')
    }
    for ((mk, perParam) in ann.paramAnnotations.entries.sortedBy { it.key }) {
        for ((pk, v) in perParam.entries.sortedBy { it.key }) {
            for (a in v) sb.append("p").append(mk).append('.').append(pk)
                .append(':').append(a.render()).append('\n')
        }
    }
    return sb.toString()
}

/** Escape a string the way DexParser renders it inside an
 *  annotation string value (quotes, backslashes, control chars). */
private fun dexEscapeForAnnotation(s: String): String {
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

/** The annotation text a string edit should produce: the old
 *  value, in every rendered form it can take (quoted string
 *  value, member name, annotation type, type descriptor inside a
 *  reference, field/method name inside a reference), replaced by
 *  the new value. Each form is anchored (quotes, '=', '@', '->',
 *  '(', ':') so a longer string that merely contains the old
 *  value is not touched. Internal so the tests can compute the
 *  same expected text. */
internal fun dexSubstituteAnnotationText(
    text: String,
    oldValue: String,
    newValue: String
): String {
    var out = text
    val escapedOld = dexEscapeForAnnotation(oldValue)
    val escapedNew = dexEscapeForAnnotation(newValue)
    out = out.replace("\"$escapedOld\"", "\"$escapedNew\"")
    if (oldValue.isNotEmpty()) {
        out = out.replace("$oldValue=", "$newValue=")
        out = out.replace("@$oldValue", "@$newValue")
        if (oldValue.startsWith("L") && oldValue.endsWith(";")) {
            out = out.replace(oldValue, newValue)
        }
        out = out.replace("->$oldValue(", "->$newValue(")
        out = out.replace("->$oldValue:", "->$newValue:")
    }
    return out
}

/** Replace whole descriptors inside a concatenated descriptor
 *  list (method parameters): "I" inside "(I)V" is a type, but
 *  "I" inside "Lcom/test/IService;" is not. */
private fun dexSubstituteDescriptorList(
    text: String,
    oldValue: String,
    newValue: String
): String {
    val sb = StringBuilder()
    var i = 0
    while (i < text.length) {
        val start = i
        while (i < text.length && text[i] == '[') i++
        if (i < text.length && text[i] == 'L') {
            val semi = text.indexOf(';', i)
            if (semi < 0) return text // malformed; leave alone
            i = semi + 1
        } else if (i < text.length) {
            i++
        }
        val desc = text.substring(start, i)
        sb.append(if (desc == oldValue) newValue else desc)
    }
    return sb.toString()
}

/** The field reference a string edit should produce:
 *  "LClass;->name:Type", with the class, the name, or the type
 *  replaced when it equals the old value. Internal so the tests
 *  can compute the same expected reference. */
internal fun dexSubstituteFieldRef(
    ref: String,
    oldValue: String,
    newValue: String
): String {
    val arrow = ref.indexOf("->")
    if (arrow < 0) return ref
    val colon = ref.indexOf(':', arrow + 2)
    if (colon < 0) return ref
    val cls = ref.substring(0, arrow)
    val name = ref.substring(arrow + 2, colon)
    val type = ref.substring(colon + 1)
    val newCls = if (cls == oldValue) newValue else cls
    val newName = if (name == oldValue) newValue else name
    val newType = if (type == oldValue) newValue else type
    return "$newCls->$newName:$newType"
}

/** The method reference a string edit should produce:
 *  "LClass;->name(params)ret", with the class, the name, a
 *  parameter type, or the return type replaced when it equals
 *  the old value. Internal so the tests can compute the same
 *  expected reference. */
internal fun dexSubstituteMethodRef(
    ref: String,
    oldValue: String,
    newValue: String
): String {
    val arrow = ref.indexOf("->")
    if (arrow < 0) return ref
    val paren = ref.indexOf('(', arrow + 2)
    if (paren < 0) return ref
    val close = ref.indexOf(')', paren)
    if (close < 0) return ref
    val cls = ref.substring(0, arrow)
    val name = ref.substring(arrow + 2, paren)
    val params = ref.substring(paren + 1, close)
    val ret = ref.substring(close + 1)
    val newCls = if (cls == oldValue) newValue else cls
    val newName = if (name == oldValue) newValue else name
    val newParams = dexSubstituteDescriptorList(params, oldValue, newValue)
    val newRet = if (ret == oldValue) newValue else ret
    return "$newCls->$newName($newParams)$newRet"
}

private fun dexCollectExpected(file: File): DexExpected {
    DexFile.open(file).use { dex ->
        val strings = (0 until dex.stringCount).map { dex.stringAt(it) }
        val annotationTotals = LinkedHashMap<Int, Int>()
        val annotationTexts = LinkedHashMap<Int, String>()
        val codeSample = ArrayList<DexCodeSample>()
        for ((classIndex, descriptor) in dex.classDescriptors().withIndex()) {
            val ann = dex.annotationsOfClass(descriptor)
            annotationTotals[classIndex] = dexAnnotationTotal(ann)
            annotationTexts[classIndex] = dexAnnotationText(ann)
            if (codeSample.size < 50) {
                for (entry in dex.methodsWithCode(descriptor)) {
                    if (entry.codeOff == 0L) continue
                    if (codeSample.size >= 50) break
                    val code = dex.readCode(entry.codeOff)
                    codeSample.add(
                        DexCodeSample(
                            descriptor, entry.methodIndex, code.insns, code.lineByPc
                        )
                    )
                }
            }
        }
        return DexExpected(
            strings = strings,
            classCount = dex.classCount,
            methodCount = dex.methodCount,
            annotationTotals = annotationTotals,
            annotationTexts = annotationTexts,
            descriptors = dex.classDescriptors(),
            typeDescriptors = (0 until dex.typeCount).map { dex.typeAt(it) },
            protoShorties = (0 until dex.protoCount).map { dex.protoShorty(it) },
            protoSigs = (0 until dex.protoCount).map { dex.protoAt(it) },
            fieldNames = (0 until dex.fieldCount).map { dex.fieldAt(it) },
            methodNames = (0 until dex.methodCount).map { dex.methodAt(it) },
            sourceFiles = dex.classDescriptors().map { dex.sourceFileOfClass(it) },
            callSiteTexts = (0 until dex.callSiteCount).map { dex.callSiteAt(it) },
            methodHandleTexts =
                (0 until dex.methodHandleCount).map { dex.methodHandleAt(it) },
            codeSample = codeSample
        )
    }
}

/** The proto signature a string edit should produce:
 *  "(params)ret", with a parameter type or the return type
 *  replaced when it equals the old value. Built from slices of
 *  the original text, so no paren literals are introduced. */
private fun dexSubstituteProtoSig(
    sig: String,
    oldValue: String,
    newValue: String
): String {
    val close = sig.indexOf(')')
    if (close < 0) return sig
    val params = dexSubstituteDescriptorList(
        sig.substring(1, close), oldValue, newValue
    )
    val ret = sig.substring(close + 1)
    return sig.substring(0, 1) + params + sig.substring(close, close + 1) +
        (if (ret == oldValue) newValue else ret)
}

private fun dexVerifyEditedBytes(
    newBytes: ByteArray,
    expected: DexExpected,
    index: Int,
    newValue: String,
    originalFile: File,
    newOrder: IntArray,
    oldToNew: IntArray,
    // v0.1.73: id-table reorder maps (null means identity — the
    // fast path, where the tables did not move).
    typeOldToNew: IntArray? = null,
    protoOldToNew: IntArray? = null,
    fieldOldToNew: IntArray? = null,
    methodOldToNew: IntArray? = null
) {
    val tmp = File.createTempFile("dex-edit-verify", ".dex", originalFile.parentFile)
    try {
        tmp.writeBytes(newBytes)
        DexFile.open(tmp).use { dex ->
            if (dex.stringCount != expected.strings.size) {
                throw DexEditException("string count changed after edit")
            }
            // The pool is re-sorted: newOrder[newIdx] is the old
            // index of the string now at newIdx.
            for (newIdx in newOrder.indices) {
                val oldIdx = newOrder[newIdx]
                val want = if (oldIdx == index) newValue else expected.strings[oldIdx]
                if (dex.stringAt(newIdx) != want) {
                    throw DexEditException("string $newIdx mismatch after edit")
                }
            }
            if (dex.classCount != expected.classCount) {
                throw DexEditException("class count changed after edit")
            }
            if (dex.methodCount != expected.methodCount) {
                throw DexEditException("method count changed after edit")
            }
            // Every resolved reference must read the same as
            // before, except where the edited string itself is
            // the value (a renamed method, a renamed type, a
            // source file, a string inside a call site).
            val oldValue = expected.strings[index]
            fun substOne(value: String): String =
                if (value == oldValue) newValue else value
            // v0.1.73: the id tables may have been re-sorted, so
            // every ordered comparison below goes through the
            // inverse maps (new index -> old index). A null map
            // is the identity (the fast path).
            val typeMap = typeOldToNew
                ?: IntArray(expected.typeDescriptors.size) { it }
            val protoMap = protoOldToNew
                ?: IntArray(expected.protoShorties.size) { it }
            val fieldMap = fieldOldToNew
                ?: IntArray(expected.fieldNames.size) { it }
            val methodMap = methodOldToNew
                ?: IntArray(expected.methodNames.size) { it }
            val invType = dexInvertOrder(typeMap)
            val invProto = dexInvertOrder(protoMap)
            val invField = dexInvertOrder(fieldMap)
            val invMethod = dexInvertOrder(methodMap)
            val typeDescriptors = (0 until dex.typeCount).map { dex.typeAt(it) }
            val wantTypes = invType.map { substOne(expected.typeDescriptors[it]) }
            if (typeDescriptors != wantTypes) {
                throw DexEditException("type descriptors changed after edit")
            }
            val protoShorties = (0 until dex.protoCount).map { dex.protoShorty(it) }
            val wantShorties = invProto.map { substOne(expected.protoShorties[it]) }
            if (protoShorties != wantShorties) {
                throw DexEditException("proto shorties changed after edit")
            }
            val protoSigs = (0 until dex.protoCount).map { dex.protoAt(it) }
            val wantProtos = invProto.map {
                dexSubstituteProtoSig(expected.protoSigs[it], oldValue, newValue)
            }
            if (protoSigs != wantProtos) {
                throw DexEditException("proto table changed after edit")
            }
            val fieldNames = (0 until dex.fieldCount).map { dex.fieldAt(it) }
            val wantFields = invField.map {
                dexSubstituteFieldRef(expected.fieldNames[it], oldValue, newValue)
            }
            if (fieldNames != wantFields) {
                throw DexEditException("field names changed after edit")
            }
            val methodNames = (0 until dex.methodCount).map { dex.methodAt(it) }
            val wantMethods = invMethod.map {
                dexSubstituteMethodRef(expected.methodNames[it], oldValue, newValue)
            }
            if (methodNames != wantMethods) {
                throw DexEditException("method names changed after edit")
            }
            // The class-def table may have been re-sorted, so
            // source files are compared per descriptor, not per
            // position.
            val wantSources = expected.descriptors.mapIndexed { i, desc ->
                (if (desc == oldValue) newValue else desc) to
                    expected.sourceFiles[i]?.let { substOne(it) }
            }.toMap()
            val newSources = dex.classDescriptors()
                .associateWith { dex.sourceFileOfClass(it) }
            if (newSources != wantSources) {
                throw DexEditException("class source files changed after edit")
            }
            val callSiteTexts = (0 until dex.callSiteCount).map { dex.callSiteAt(it) }
            val wantCallSites = expected.callSiteTexts.map {
                dexSubstituteAnnotationText(it, oldValue, newValue)
            }
            if (callSiteTexts != wantCallSites) {
                throw DexEditException("call sites changed after edit")
            }
            val methodHandleTexts =
                (0 until dex.methodHandleCount).map { dex.methodHandleAt(it) }
            val wantHandles = expected.methodHandleTexts.map {
                dexSubstituteAnnotationText(it, oldValue, newValue)
            }
            if (methodHandleTexts != wantHandles) {
                throw DexEditException("method handles changed after edit")
            }
            for (descriptor in dex.classDescriptors()) {
                // The class-def table may have been re-sorted, so
                // the expected entry is found by descriptor, not
                // by class-def index. A renamed class looks up
                // under its old descriptor.
                val oldDescriptor =
                    if (descriptor == newValue) oldValue else descriptor
                val classIndex = expected.descriptors.indexOf(oldDescriptor)
                if (classIndex < 0) {
                    throw DexEditException("annotations changed after edit")
                }
                val ann = dex.annotationsOfClass(descriptor)
                val total = dexAnnotationTotal(ann)
                val wantTotal = expected.annotationTotals[classIndex]
                    ?: throw DexEditException("annotations changed after edit")
                if (total != wantTotal) {
                    throw DexEditException("annotations changed after edit")
                }
                val wantText = dexSubstituteAnnotationText(
                    expected.annotationTexts[classIndex] ?: "",
                    oldValue, newValue
                )
                // Annotation text lines carry the field/method
                // index as a prefix (f12: / m12: / p12.3:). The
                // expected text still holds the old indices, so
                // they are remapped to the new ones before the
                // lines are compared as a sorted set (the line
                // order moved with the re-sort too).
                fun remapAnnLine(line: String): String {
                    val colon = line.indexOf(':')
                    if (colon <= 1) return line
                    if (line.startsWith("f")) {
                        val oldIdx = line.substring(1, colon).toIntOrNull()
                            ?: return line
                        return "f" + fieldMap[oldIdx] + line.substring(colon)
                    }
                    if (line.startsWith("m")) {
                        val oldIdx = line.substring(1, colon).toIntOrNull()
                            ?: return line
                        return "m" + methodMap[oldIdx] + line.substring(colon)
                    }
                    if (line.startsWith("p")) {
                        val dot = line.indexOf('.')
                        if (dot !in 1 until colon) return line
                        val oldIdx = line.substring(1, dot).toIntOrNull()
                            ?: return line
                        return "p" + methodMap[oldIdx] + line.substring(dot)
                    }
                    return line
                }
                val newLines = dexAnnotationText(ann)
                    .split('\n').filter { it.isNotEmpty() }.sorted()
                val wantLines = wantText
                    .split('\n').filter { it.isNotEmpty() }
                    .map { remapAnnLine(it) }.sorted()
                if (newLines != wantLines) {
                    throw DexEditException("annotation text changed after edit")
                }
            }
            for (sample in expected.codeSample) {
                // A renamed class changes its own descriptor:
                // look the sample up under the new name, or the
                // verifier reports the method as vanished. The
                // method index itself moved with the re-sort.
                val sampleDescriptor =
                    if (sample.descriptor == oldValue) newValue else sample.descriptor
                val entry = dex.methodsWithCode(sampleDescriptor)
                    .firstOrNull { it.methodIndex == methodMap[sample.methodIndex] }
                    ?: throw DexEditException("method vanished after edit")
                if (entry.codeOff == 0L) {
                    throw DexEditException("method lost its code after edit")
                }
                val code = dex.readCode(entry.codeOff)
                val wantInsns = dexRemapInsns(
                    sample.insns, oldToNew,
                    typeMap, protoMap, methodMap, fieldMap
                )
                if (!code.insns.contentEquals(wantInsns)) {
                    throw DexEditException(
                        "method code changed after edit: " +
                            sample.descriptor + " method " +
                            sample.methodIndex + " -> " +
                            methodMap[sample.methodIndex] +
                            " want " + wantInsns.contentToString() +
                            " got " + code.insns.contentToString()
                    )
                }
                if (code.lineByPc != sample.lineByPc) {
                    throw DexEditException("debug line numbers changed after edit")
                }
            }
        }
    } finally {
        tmp.delete()
    }
}

/**
 * Verify a signature edit (v0.1.43, extended v0.1.44): re-open
 * the edited bytes with the real parser and compare everything
 * that must not have changed. Unlike the string edit, the pool
 * may have gained strings ([insertedStrings], each at its sorted
 * position), the type table may have gained types (compared
 * directly against [expectedTypeDescriptors]), and the proto
 * table may have gained one proto (the new signature at
 * [newProtoIndex] when [protoInserted]) and lost one (the old
 * proto at [deletedProtoIndex], in post-insert coordinates, when
 * it went dead); everything else must read the same, except the
 * target method's own reference. [oldToNew] is the string-index
 * remap of the string inserts (identity when none were
 * inserted); [typeOldToNew] / [protoOldToNew] are the composed
 * type/proto remaps (null when no type was inserted and no
 * proto was inserted or deleted): code type operands and
 * invoke-polymorphic proto operands move with them.
 */
private fun dexVerifySignatureEditedBytes(
    newBytes: ByteArray,
    expected: DexExpected,
    originalFile: File,
    methodIndex: Int,
    oldMethodRef: String,
    newMethodRef: String,
    newProtoSig: String,
    newProtoIndex: Int,
    newShorty: String,
    protoInserted: Boolean,
    insertedStrings: List<String>,
    oldToNew: IntArray,
    typeListAppended: Boolean,
    expectedTypeDescriptors: List<String>,
    typeOldToNew: IntArray?,
    protoOldToNew: IntArray?,
    deletedProtoIndex: Int?
) {
    val tmp = File.createTempFile("dex-sig-verify", ".dex", originalFile.parentFile)
    try {
        tmp.writeBytes(newBytes)
        DexFile.open(tmp).use { dex ->
            // Strings: identical, except possibly inserted ones.
            val wantStringCount = expected.strings.size + insertedStrings.size
            if (dex.stringCount != wantStringCount) {
                throw DexEditException("string count changed after edit")
            }
            if (insertedStrings.isEmpty()) {
                for (i in expected.strings.indices) {
                    if (dex.stringAt(i) != expected.strings[i]) {
                        throw DexEditException("string $i mismatch after edit")
                    }
                }
            } else {
                val want = expected.strings.toMutableList()
                for (inserted in insertedStrings) {
                    val at = want.indexOfFirst { it > inserted }
                        .let { if (it < 0) want.size else it }
                    want.add(at, inserted)
                }
                for (i in want.indices) {
                    if (dex.stringAt(i) != want[i]) {
                        throw DexEditException("string $i mismatch after edit")
                    }
                }
            }
            if (dex.classCount != expected.classCount) {
                throw DexEditException("class count changed after edit")
            }
            if (dex.methodCount != expected.methodCount) {
                throw DexEditException("method count changed after edit")
            }
            // v0.1.44: the type table may have grown — compare
            // the final table directly, not the old one.
            val typeDescriptors = (0 until dex.typeCount).map { dex.typeAt(it) }
            if (typeDescriptors != expectedTypeDescriptors) {
                throw DexEditException("type descriptors changed after edit")
            }
            // Protos: the old table, plus the new proto at its
            // index when one was inserted, minus the old proto
            // when it went dead (insert first, then delete, in
            // post-insert coordinates).
            val wantProtos = expected.protoSigs.toMutableList()
            if (protoInserted) wantProtos.add(newProtoIndex, newProtoSig)
            if (deletedProtoIndex != null) wantProtos.removeAt(deletedProtoIndex)
            val protoSigs = (0 until dex.protoCount).map { dex.protoAt(it) }
            if (protoSigs != wantProtos) {
                throw DexEditException("proto table changed after edit")
            }
            val wantShorties = expected.protoShorties.toMutableList()
            if (protoInserted) wantShorties.add(newProtoIndex, newShorty)
            if (deletedProtoIndex != null) wantShorties.removeAt(deletedProtoIndex)
            val protoShorties = (0 until dex.protoCount).map { dex.protoShorty(it) }
            if (protoShorties != wantShorties) {
                throw DexEditException("proto shorties changed after edit")
            }
            val fieldNames = (0 until dex.fieldCount).map { dex.fieldAt(it) }
            if (fieldNames != expected.fieldNames) {
                throw DexEditException("field names changed after edit")
            }
            // Methods: identical except the target, whose
            // reference carries the new signature — and no two
            // methods may collide into one reference.
            val methodNames = (0 until dex.methodCount).map { dex.methodAt(it) }
            val wantMethods = expected.methodNames.toMutableList()
            wantMethods[methodIndex] = newMethodRef
            if (methodNames != wantMethods) {
                throw DexEditException("method names changed after edit")
            }
            if (methodNames.toSet().size != methodNames.size) {
                throw DexEditException("duplicate method after edit")
            }
            val sourceFiles =
                dex.classDescriptors().map { dex.sourceFileOfClass(it) }
            if (sourceFiles != expected.sourceFiles) {
                throw DexEditException("class source files changed after edit")
            }
            val callSiteTexts = (0 until dex.callSiteCount).map { dex.callSiteAt(it) }
            if (callSiteTexts != expected.callSiteTexts) {
                throw DexEditException("call sites changed after edit")
            }
            val methodHandleTexts =
                (0 until dex.methodHandleCount).map { dex.methodHandleAt(it) }
            if (methodHandleTexts != expected.methodHandleTexts) {
                throw DexEditException("method handles changed after edit")
            }
            for ((classIndex, descriptor) in dex.classDescriptors().withIndex()) {
                val ann = dex.annotationsOfClass(descriptor)
                val total = dexAnnotationTotal(ann)
                val wantTotal = expected.annotationTotals[classIndex]
                    ?: throw DexEditException("annotations changed after edit")
                if (total != wantTotal) {
                    throw DexEditException("annotations changed after edit")
                }
                // The target method's old reference reads as the
                // new one now; every other annotation is untouched.
                val wantText = (expected.annotationTexts[classIndex] ?: "")
                    .replace(oldMethodRef, newMethodRef)
                if (dexAnnotationText(ann) != wantText) {
                    throw DexEditException("annotation text changed after edit")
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
                if (!code.insns.contentEquals(
                        dexRemapInsns(sample.insns, oldToNew, typeOldToNew, protoOldToNew)
                    )
                ) {
                    throw DexEditException("method code changed after edit")
                }
                if (code.lineByPc != sample.lineByPc) {
                    throw DexEditException("debug line numbers changed after edit")
                }
            }
            // Map sizes dexdump checks (a wrong size is the first
            // thing it reports: "Bad size for section"), and the
            // type_list section must still walk cleanly when a
            // list was appended — the v0.1.43 first version passed
            // every check above while dexdump rejected the dex.
            val newHeader = dexReadHeader(newBytes)
            val mapChecks = listOf(
                0x0001 to dex.stringCount,
                0x0002 to dex.typeCount,
                0x0003 to dex.protoCount,
                0x2002 to dex.stringCount
            )
            for ((type, want) in mapChecks) {
                val entry = dexMapEntry(newBytes, newHeader.mapOff, type)
                if (entry != null && entry.first != want) {
                    throw DexEditException("map size changed after edit")
                }
            }
            if (typeListAppended) {
                val end = try {
                    dexTypeListSectionEnd(newBytes, newHeader)
                } catch (_: DexEditException) {
                    -1
                }
                if (end < 0) {
                    throw DexEditException("type list section changed after edit")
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
 * Change one string constant in [file] to [newValue]. v0.1.40: the
 * new value is unrestricted — the pool is re-sorted by the new
 * values and every string index in the file is remapped old -> new
 * (type/proto/field/method names, class source files, code
 * const-string, annotation strings, debug parameter names and
 * source files, call sites, static values). When the new value
 * sorts into the same slot, the v0.1.39 route is used instead
 * (exact-size in-place rewrite, otherwise a region rebuild) and
 * no remap happens. The file is re-opened and fully verified
 * before it is written: on any mismatch the original bytes stay
 * put and a DexEditException is thrown.
 */
// ------------------------------------------------------------------
// Renaming a class, method or field (v0.1.42): a rename is a
// rename of the name's string value, so the whole v0.1.39/40
// editDexString machinery applies unchanged. Only the validation
// is new: the new name must be a legal descriptor / member name,
// must not already exist anywhere in the pool (two identical
// values make dexdump reject the file: "Out-of-order
// string_ids"), and a constructor (<init> / <clinit>) cannot be
// renamed at all.
// ------------------------------------------------------------------

enum class DexRenameKind { CLASS, METHOD, FIELD }

enum class DexRenameProblem { EMPTY, INVALID_FORMAT, DUPLICATE, CONSTRUCTOR }

/** A legal dex member name (method or field): a Java identifier
 *  (letters, digits, '_' and '$', not starting with a digit;
 *  Chinese names are legal identifiers too). */
fun isValidDexMemberName(name: String): Boolean {
    if (name.isEmpty()) return false
    if (!Character.isJavaIdentifierStart(name[0])) return false
    for (i in 1 until name.length) {
        if (!Character.isJavaIdentifierPart(name[i])) return false
    }
    return true
}

/** A legal dex class descriptor: "L" + '/'-separated identifier
 *  segments + ";". Inner classes ("Outer$Inner") are one segment.
 *  Array descriptors and primitive types are not class names. */
fun isValidDexClassDescriptor(name: String): Boolean {
    if (name.length < 3) return false
    if (!name.startsWith("L") || !name.endsWith(";")) return false
    val body = name.substring(1, name.length - 1)
    if (body.isEmpty()) return false
    for (segment in body.split('/')) {
        if (segment.isEmpty() || !isValidDexMemberName(segment)) return false
    }
    return true
}

/** Validate a rename before anything is written. [poolValues] is
 *  the whole string pool (from DexFile.allStrings); the new value
 *  must not already be in it — a duplicate value would be a second
 *  pool entry holding the same string, and dexdump rejects the
 *  file for it. Null means the rename may go ahead. */
fun validateDexRename(
    kind: DexRenameKind,
    oldValue: String,
    newValue: String,
    poolValues: Set<String>
): DexRenameProblem? {
    if (newValue.isEmpty()) return DexRenameProblem.EMPTY
    if (kind != DexRenameKind.CLASS && (oldValue == "<init>" || oldValue == "<clinit>")) {
        return DexRenameProblem.CONSTRUCTOR
    }
    val formatOk = when (kind) {
        DexRenameKind.CLASS -> isValidDexClassDescriptor(newValue)
        DexRenameKind.METHOD, DexRenameKind.FIELD -> isValidDexMemberName(newValue)
    }
    if (!formatOk) return DexRenameProblem.INVALID_FORMAT
    if (newValue != oldValue && newValue in poolValues) return DexRenameProblem.DUPLICATE
    return null
}

/** Rename one name string, refusing an illegal or duplicate new
 *  value before anything is written (v0.1.42). The file is left
 *  untouched when validation fails; the rename page pre-validates
 *  live for the disabled-save UX, and this is the backstop. */
fun renameDexName(
    file: File,
    stringIndex: Int,
    kind: DexRenameKind,
    oldValue: String,
    newValue: String
) {
    val poolValues = DexFile.open(file).use { it.allStrings().toSet() }
    val problem = validateDexRename(kind, oldValue, newValue, poolValues)
    if (problem != null) throw DexEditException("rename refused: $problem")
    editDexString(file, stringIndex, newValue)
}

// ------------------------------------------------------------------
// Changing a method signature (v0.1.43): only the parameters /
// return type change, never the name. The target (return, params)
// either reuses an existing proto (just the method's proto_idx
// moves) or inserts a new proto record at its sorted position
// (method proto_idx values at or past it shift +1); a missing
// type_list is appended before the map, and a missing shorty is
// inserted into the pool first. Validation refuses an illegal
// signature before anything is written.
// ------------------------------------------------------------------

/** A Java type as a dex descriptor: "int" -> "I",
 *  "java.lang.String" -> "Ljava/lang/String;", "String[]" ->
 *  "[Ljava/lang/String;", "int[][]" -> "[[I". A bare class name
 *  means java.lang (so "String" is java.lang.String); anything
 *  else must be fully qualified. Null when the text is not a
 *  Java type. [knownTypes], when given, is the set of type
 *  descriptors the dex actually has: a dotted name is ambiguous
 *  ("java.util.Map.Entry" may be the nested class Map$Entry),
 *  so the conversion tries the plain form first, then replaces
 *  dots with '$' right to left, and the first candidate the dex
 *  has wins. Without it the plain slash form is returned, as
 *  before. */
fun javaToDescriptor(javaType: String, knownTypes: Set<String>? = null): String? {
    var t = javaType.trim()
    if (t.isEmpty()) return null
    var arrays = 0
    while (t.endsWith("[]")) {
        arrays++
        t = t.substring(0, t.length - 2).trim()
    }
    if (t.isEmpty()) return null
    val base: String = when (t) {
        "boolean" -> "Z"
        "byte" -> "B"
        "short" -> "S"
        "char" -> "C"
        "int" -> "I"
        "long" -> "J"
        "float" -> "F"
        "double" -> "D"
        "void" -> "V"
        else -> {
            val segments = t.split('.')
            if (segments.any { it.isEmpty() || !isValidDexMemberName(it) }) return null
            val fq = if (segments.size == 1) "java.lang.$t" else t
            val slash = "L" + fq.replace('.', '/') + ";"
            if (knownTypes == null) {
                slash
            } else {
                // v0.1.97: try the plain form, then one '$' at a
                // time from the rightmost dot leftward; the first
                // candidate the dex actually has wins.
                var candidate: String? = null
                if (slash in knownTypes) {
                    candidate = slash
                } else {
                    val parts = fq.split('.')
                    for (dollarAt in parts.size - 1 downTo 1) {
                        val nested = "L" +
                            parts.subList(0, dollarAt).joinToString("/") +
                            "$" +
                            parts.subList(dollarAt, parts.size).joinToString("$") +
                            ";"
                        if (nested in knownTypes) {
                            candidate = nested
                            break
                        }
                    }
                }
                candidate ?: slash
            }
        }
    }
    return "[".repeat(arrays) + base
}

/** A legal dex type descriptor: primitives, "V" (bare only,
 *  never an array), or "L" + '/'-separated identifiers + ";",
 *  with any number of "[" array prefixes. */
fun isValidDexDescriptor(desc: String): Boolean {
    if (desc.isEmpty()) return false
    var i = 0
    while (i < desc.length && desc[i] == '[') i++
    if (i >= desc.length) return false
    val c = desc[i]
    if (c == 'V') return i == 0 && i == desc.length - 1
    if (c == 'L') {
        if (i == desc.length - 1) return false
        return desc.endsWith(";") && isValidDexClassDescriptor(desc.substring(i))
    }
    return (c == 'Z' || c == 'B' || c == 'S' || c == 'C' || c == 'I' ||
        c == 'J' || c == 'F' || c == 'D') && i == desc.length - 1
}

/** The shorty letter of one type: its primitive letter, or 'L'
 *  for any class or array type. */
fun dexShortyChar(desc: String): Char {
    if (desc.startsWith("[") || desc.startsWith("L")) return 'L'
    if (desc.length == 1) return desc[0]
    throw DexEditException("bad descriptor for shorty: $desc")
}

/** The shorty of a (return, params) signature: the return
 *  letter first, then one letter per parameter. */
fun dexShortyOf(returnType: String, paramTypes: List<String>): String {
    val sb = StringBuilder()
    sb.append(dexShortyChar(returnType))
    for (p in paramTypes) sb.append(dexShortyChar(p))
    return sb.toString()
}

enum class DexSignatureProblem {
    EMPTY_TYPE,
    INVALID_DESCRIPTOR,
    VOID_PARAMETER,
    TOO_MANY_PARAMS,
    COLLISION,
    INIT_RETURN,
    CLINIT,
    DEBUG_INFO,
    PARAM_ANNOTATIONS,
    PROTO_UNSORTED,
    TYPE_UNSORTED,
    POOL_UNSORTED,
    NO_MAP
}

/** Validate a signature change before anything is written. The
 *  descriptors are the new return type and parameters;
 *  [siblingSignatures] is (name, "(params)ret") for every OTHER
 *  method in the same class; [targetProtoExists] /
 *  [targetTypeListExists] / [shortyExists] say whether the target
 *  proto, its type_list, and its shorty already exist. A -1 in
 *  [newReturnIdx] / [newParamIdx] means the type is NOT in the
 *  dex yet — v0.1.44 inserts it instead of refusing, so -1 is
 *  legal here; [typesSorted] must hold then (a new type has to
 *  go into its sorted slot), and [needsPoolInsert] says whether
 *  any new descriptor string still has to go into the pool. Null
 *  means the change may go ahead. */
fun validateDexSignature(
    methodName: String,
    newReturnType: String,
    newParamTypes: List<String>,
    oldParamCount: Int,
    newReturnIdx: Int,
    newParamIdx: List<Int>,
    siblingSignatures: List<Pair<String, String>>,
    hasDebugInfo: Boolean,
    hasParamAnnotations: Boolean,
    protoSorted: Boolean,
    typesSorted: Boolean,
    poolSorted: Boolean,
    hasMap: Boolean,
    targetProtoExists: Boolean,
    targetTypeListExists: Boolean,
    shortyExists: Boolean,
    needsPoolInsert: Boolean
): DexSignatureProblem? {
    if (newReturnType.isEmpty() || newParamTypes.any { it.isEmpty() }) {
        return DexSignatureProblem.EMPTY_TYPE
    }
    if (methodName == "<clinit>") return DexSignatureProblem.CLINIT
    if (methodName == "<init>" && newReturnType != "V") {
        return DexSignatureProblem.INIT_RETURN
    }
    if (!isValidDexDescriptor(newReturnType) ||
        newParamTypes.any { !isValidDexDescriptor(it) }
    ) {
        return DexSignatureProblem.INVALID_DESCRIPTOR
    }
    if (newParamTypes.any { it == "V" }) return DexSignatureProblem.VOID_PARAMETER
    if (newParamTypes.size > 32) return DexSignatureProblem.TOO_MANY_PARAMS
    val newProtoSig = "(" + newParamTypes.joinToString("") + ")" + newReturnType
    if (siblingSignatures.any { (name, sig) -> name == methodName && sig == newProtoSig }) {
        return DexSignatureProblem.COLLISION
    }
    if (newParamTypes.size != oldParamCount && hasDebugInfo) {
        return DexSignatureProblem.DEBUG_INFO
    }
    if (newParamTypes.size != oldParamCount && hasParamAnnotations) {
        return DexSignatureProblem.PARAM_ANNOTATIONS
    }
    if (!protoSorted) return DexSignatureProblem.PROTO_UNSORTED
    // v0.1.44: a missing type is inserted, not refused — but
    // only into a sorted type table.
    val needsTypeInsert = newReturnIdx < 0 || newParamIdx.any { it < 0 }
    if (needsTypeInsert && !typesSorted) return DexSignatureProblem.TYPE_UNSORTED
    if ((!shortyExists || needsPoolInsert) && !poolSorted) {
        return DexSignatureProblem.POOL_UNSORTED
    }
    val needsProtoInsert = !targetProtoExists
    val needsTypeListAppend = newParamTypes.isNotEmpty() && !targetTypeListExists
    if ((needsProtoInsert || needsTypeListAppend || needsTypeInsert) && !hasMap) {
        return DexSignatureProblem.NO_MAP
    }
    return null
}

/** Everything editDexMethodSignature reads through DexFile before
 *  touching a byte: the method's identity, its old signature,
 *  the validation context, and the type indices of the new
 *  signature. */
private data class DexSignatureEditContext(
    val methodName: String,
    val classDescriptor: String,
    val oldProtoIndex: Int,
    val oldReturnType: String,
    val oldParamTypes: List<String>,
    val oldMethodRef: String,
    val siblingSignatures: List<Pair<String, String>>,
    val hasDebugInfo: Boolean,
    val hasParamAnnotations: Boolean,
    val protoSorted: Boolean,
    val typesSorted: Boolean,
    val poolSorted: Boolean,
    val newReturnIdx: Int,
    val newParamIdx: List<Int>,
    /** v0.1.44: descriptors not in type_ids yet, return first
     *  then parameters, deduped — these get inserted. */
    val newTypeDescriptors: List<String>,
    /** v0.1.44: whether any new descriptor string still has to
     *  go into the pool. */
    val needsPoolInsert: Boolean,
    val shortyIdx: Int,
    val targetProtoExists: Boolean,
    val targetTypeListExists: Boolean
)

/** The current type index of [descriptor] in [bytes]
 *  (re-reads the header and pool): -1 when the type is not in
 *  the dex. Used after a type insert, when the context's indices
 *  are stale. */
private fun dexCurrentTypeIndex(bytes: ByteArray, descriptor: String): Int {
    val header = dexReadHeader(bytes)
    val items = dexReadStringItems(bytes, header)
    val stringIdx = items.indexOfFirst { it.value == descriptor }
    if (stringIdx < 0) return -1
    for (i in 0 until header.typeIdsSize) {
        if (dexReadU32(bytes, header.typeIdsOff + i * 4) == stringIdx) return i
    }
    return -1
}

private fun dexSignatureEditContext(
    dex: DexFile,
    header: DexHeader,
    bytes: ByteArray,
    methodIndex: Int,
    newReturnType: String,
    newParamTypes: List<String>
): DexSignatureEditContext {
    val methodName = dex.methodName(methodIndex)
    val classDescriptor = dex.methodClassDescriptor(methodIndex)
    val oldProtoIndex = dex.methodProtoIndex(methodIndex)
    val siblingSignatures = dex.methodIndicesOfClass(classDescriptor)
        .filter { it != methodIndex }
        .map { dex.methodName(it) to dex.methodProtoSig(it) }
    val newReturnIdx = dex.typeIndexOf(newReturnType)
    val newParamIdx = newParamTypes.map { dex.typeIndexOf(it) }
    // v0.1.44: descriptors not in type_ids yet, return first
    // then parameters, deduped.
    val newTypeDescriptors = (listOf(newReturnType) + newParamTypes)
        .filter { dex.typeIndexOf(it) < 0 }
        .distinct()
    val needsPoolInsert = newTypeDescriptors.any { dex.stringIndexOf(it) < 0 }
    return DexSignatureEditContext(
        methodName = methodName,
        classDescriptor = classDescriptor,
        oldProtoIndex = oldProtoIndex,
        oldReturnType = dex.protoReturnType(oldProtoIndex),
        oldParamTypes = dex.protoParamDescriptors(oldProtoIndex),
        oldMethodRef = dex.methodAt(methodIndex),
        siblingSignatures = siblingSignatures,
        hasDebugInfo = dex.methodHasDebugInfo(methodIndex),
        hasParamAnnotations = dex.methodHasParamAnnotations(methodIndex),
        protoSorted = dex.protosSorted(),
        typesSorted = dex.typesSorted(),
        poolSorted = dex.poolSorted(),
        newReturnIdx = newReturnIdx,
        newParamIdx = newParamIdx,
        newTypeDescriptors = newTypeDescriptors,
        needsPoolInsert = needsPoolInsert,
        shortyIdx = dex.stringIndexOf(dexShortyOf(newReturnType, newParamTypes)),
        targetProtoExists = dexFindProto(bytes, header, dex.typeIndexOf(newReturnType),
            newParamTypes.map { dex.typeIndexOf(it) }) >= 0,
        targetTypeListExists = newParamTypes.isEmpty() ||
            dexFindTypeList(bytes, header, newParamTypes.map { dex.typeIndexOf(it) }) >= 0
    )
}

/**
 * Change one method's signature (parameters / return type only;
 * the name never changes). [newReturnType] and [newParamTypes]
 * are descriptors ("I", "Ljava/lang/String;"). Seven phases,
 * each re-reading the header from the current bytes: (0a) every
 * new descriptor string into the pool when missing, (0b) every
 * new type into type_ids at its sorted position, remapping all
 * type indices, (1) shorty into the pool when missing, (2)
 * type_list for the new params when missing, (3) reuse or insert
 * the proto, (4) point the method at it, (4b) delete the old
 * proto when nothing references it any more, (5) checksums, full
 * verification, write. The file is only written once the new
 * bytes already passed, so a refusal or a verification failure
 * leaves it untouched.
 */
fun editDexMethodSignature(
    file: File,
    methodIndex: Int,
    newReturnType: String,
    newParamTypes: List<String>
) {
    val original = file.readBytes()
    val header = dexReadHeader(original)
    if (methodIndex < 0 || methodIndex >= header.methodIdsSize) {
        throw DexEditException("method index out of range: $methodIndex")
    }
    val expected = dexCollectExpected(file)
    val ctx = DexFile.open(file).use { dex ->
        dexSignatureEditContext(dex, header, original, methodIndex, newReturnType, newParamTypes)
    }
    // No change is a no-op (the page disables save then, but the
    // backstop must not refuse it either).
    if (newReturnType == ctx.oldReturnType && newParamTypes == ctx.oldParamTypes) return
    val problem = validateDexSignature(
        methodName = ctx.methodName,
        newReturnType = newReturnType,
        newParamTypes = newParamTypes,
        oldParamCount = ctx.oldParamTypes.size,
        newReturnIdx = ctx.newReturnIdx,
        newParamIdx = ctx.newParamIdx,
        siblingSignatures = ctx.siblingSignatures,
        hasDebugInfo = ctx.hasDebugInfo,
        hasParamAnnotations = ctx.hasParamAnnotations,
        protoSorted = ctx.protoSorted,
        typesSorted = ctx.typesSorted,
        poolSorted = ctx.poolSorted,
        hasMap = header.mapOff != 0,
        targetProtoExists = ctx.targetProtoExists,
        targetTypeListExists = ctx.targetTypeListExists,
        shortyExists = ctx.shortyIdx >= 0,
        needsPoolInsert = ctx.needsPoolInsert
    )
    if (problem != null) throw DexEditException("signature refused: $problem")
    val newShorty = dexShortyOf(newReturnType, newParamTypes)
    val newProtoSig = "(" + newParamTypes.joinToString("") + ")" + newReturnType
    val newMethodRef = ctx.classDescriptor + "->" + ctx.methodName + newProtoSig
    var bytes = original
    // Composed old -> new index maps over the ORIGINAL tables,
    // for the verifier's code comparison. Each insert shifts
    // every old index at or past its (current) position by one;
    // a proto deletion shifts every old index past it down one.
    var stringOldToNew: IntArray? = null
    var typeOldToNew: IntArray? = null
    var protoOldToNew: IntArray? = null
    val insertedStrings = ArrayList<String>()
    // (final index, descriptor) of every inserted type, kept
    // current as later inserts shift them, for the verifier's
    // expected type table.
    val insertedTypes = ArrayList<Pair<Int, String>>()
    // Phase 0a: every new descriptor string into the pool when
    // missing. A descriptor string can equal the shorty (e.g.
    // "I"), so the shorty index is re-resolved after this.
    for (descriptor in ctx.newTypeDescriptors) {
        val header0 = dexReadHeader(bytes)
        val items0 = dexReadStringItems(bytes, header0)
        if (items0.any { it.value == descriptor }) continue
        val (out, idx) = dexInsertPoolString(bytes, items0, descriptor)
        bytes = out
        insertedStrings.add(descriptor)
        if (stringOldToNew == null) {
            stringOldToNew = IntArray(header.stringIdsSize) { it }
        }
        for (i in stringOldToNew.indices) {
            if (stringOldToNew[i] >= idx) stringOldToNew[i]++
        }
    }
    // Phase 0b: every new type into type_ids at its sorted
    // position, remapping all type indices.
    for (descriptor in ctx.newTypeDescriptors) {
        if (dexCurrentTypeIndex(bytes, descriptor) >= 0) continue
        val header0 = dexReadHeader(bytes)
        val items0 = dexReadStringItems(bytes, header0)
        val (out, k) = dexInsertType(bytes, items0, descriptor)
        bytes = out
        if (typeOldToNew == null) {
            typeOldToNew = IntArray(header.typeIdsSize) { it }
        }
        for (i in typeOldToNew.indices) {
            if (typeOldToNew[i] >= k) typeOldToNew[i]++
        }
        for (j in insertedTypes.indices) {
            if (insertedTypes[j].first >= k) {
                insertedTypes[j] = insertedTypes[j].first + 1 to insertedTypes[j].second
            }
        }
        insertedTypes.add(k to descriptor)
    }
    // The context's type indices are stale now: re-resolve the
    // new signature's types in the current bytes.
    val curReturnIdx = dexCurrentTypeIndex(bytes, newReturnType)
    val curParamIdx = newParamTypes.map { dexCurrentTypeIndex(bytes, it) }
    if (curReturnIdx < 0 || curParamIdx.any { it < 0 }) {
        throw DexEditException("new type missing after insert")
    }
    // Phase 1: shorty into the pool when missing (re-resolved:
    // phase 0a may have inserted the same string already).
    var shortyIdx = run {
        val header1 = dexReadHeader(bytes)
        dexReadStringItems(bytes, header1).indexOfFirst { it.value == newShorty }
    }
    if (shortyIdx < 0) {
        val header1 = dexReadHeader(bytes)
        val items1 = dexReadStringItems(bytes, header1)
        val (out, idx) = dexInsertPoolString(bytes, items1, newShorty)
        bytes = out
        shortyIdx = idx
        insertedStrings.add(newShorty)
        if (stringOldToNew == null) {
            stringOldToNew = IntArray(header.stringIdsSize) { it }
        }
        for (i in stringOldToNew.indices) {
            if (stringOldToNew[i] >= idx) stringOldToNew[i]++
        }
    }
    // Phase 2: type_list for the new params when missing.
    val header2 = dexReadHeader(bytes)
    val items2 = dexReadStringItems(bytes, header2)
    val (bytes2, paramsOff, typeListAppended) =
        dexAppendTypeList(bytes, items2, curParamIdx)
    bytes = bytes2
    // Phase 3: reuse or insert the proto.
    val header3 = dexReadHeader(bytes)
    val items3 = dexReadStringItems(bytes, header3)
    val foundProto = dexFindProto(bytes, header3, curReturnIdx, curParamIdx)
    var targetProtoIndex: Int
    var protoInserted = false
    if (foundProto >= 0) {
        targetProtoIndex = foundProto
    } else {
        val (out, k) = dexInsertProto(bytes, items3, shortyIdx, curReturnIdx, paramsOff)
        bytes = out
        targetProtoIndex = k
        protoInserted = true
        if (protoOldToNew == null) {
            protoOldToNew = IntArray(header.protoIdsSize) { it }
        }
        for (i in protoOldToNew.indices) {
            if (protoOldToNew[i] >= k) protoOldToNew[i]++
        }
    }
    // Phase 4: point the method at the target proto.
    val header4 = dexReadHeader(bytes)
    dexWriteU16(bytes, header4.methodIdsOff + methodIndex * 8 + 2, targetProtoIndex)
    // Phase 4b: the old proto is dead when nothing references it
    // any more — no method, no VALUE_METHOD_TYPE value, no
    // invoke-polymorphic / const-method-type (0xff, v0.1.46)
    // instruction — so delete it. Its current index moved up
    // one if the new proto was inserted at or before it.
    var oldProtoCurrent = ctx.oldProtoIndex
    if (protoInserted && oldProtoCurrent >= targetProtoIndex) oldProtoCurrent++
    var deletedProtoIndex: Int? = null
    run {
        val header5 = dexReadHeader(bytes)
        val items5 = dexReadStringItems(bytes, header5)
        val walk5 = dexWalkOffsets(bytes, header5, items5)
        var dead = true
        for (i in 0 until header5.methodIdsSize) {
            if (dexReadU16(bytes, header5.methodIdsOff + i * 8 + 2) == oldProtoCurrent) {
                dead = false
                break
            }
        }
        if (dead) {
            for ((_, _, idx) in walk5.methodTypeSites) {
                if (idx == oldProtoCurrent) {
                    dead = false
                    break
                }
            }
        }
        if (dead) {
            for ((_, _, idx) in walk5.protoCodeSites) {
                if (idx == oldProtoCurrent) {
                    dead = false
                    break
                }
            }
        }
        if (dead) {
            bytes = dexDeleteProto(bytes, items5, oldProtoCurrent)
            deletedProtoIndex = oldProtoCurrent
            if (protoOldToNew == null) {
                protoOldToNew = IntArray(header.protoIdsSize) { it }
            }
            for (i in protoOldToNew.indices) {
                if (protoOldToNew[i] > oldProtoCurrent) protoOldToNew[i]--
            }
        }
    }
    // Phase 5: checksums, verification, write.
    dexFixChecksums(bytes)
    dexVerifyChecksums(bytes)
    val stringMap = stringOldToNew ?: IntArray(header.stringIdsSize) { it }
    // The verifier compares the final type table directly: the
    // old table with every inserted type at its final index
    // (ascending order, so each insert lands on its own slot).
    val wantTypes = expected.typeDescriptors.toMutableList()
    for ((at, descriptor) in insertedTypes.sortedBy { it.first }) {
        wantTypes.add(at, descriptor)
    }
    dexVerifySignatureEditedBytes(
        bytes, expected, file, methodIndex,
        ctx.oldMethodRef, newMethodRef,
        newProtoSig, targetProtoIndex, newShorty,
        protoInserted, insertedStrings, stringMap, typeListAppended,
        wantTypes, typeOldToNew, protoOldToNew, deletedProtoIndex
    )
    file.writeBytes(bytes)
}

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
    val (newOrder, oldToNew) = dexNewOrder(items.map { it.value }, stringIndex, newValue)
    val identity = newOrder.indices.all { newOrder[it] == it }
    val newBytes: ByteArray
    var typeMap: IntArray? = null
    var protoMap: IntArray? = null
    var fieldMap: IntArray? = null
    var methodMap: IntArray? = null
    if (identity) {
        // v0.1.39 route, unchanged.
        newBytes = if (dexNewStringTotalBytes(newValue) == target.span) {
            dexEditInPlace(original, target, newValue)
        } else {
            dexRebuildString(original, header, items, stringIndex, newValue)
        }
    } else {
        // Reorder route. Phase A: rebuild the region only when the
        // edited item changes size (the v0.1.39 rebuild, which
        // shifts every stored offset past the region); when the
        // size is the same, write the new value in place instead
        // (the region rebuild is skipped, but the new value still
        // has to land in the string_data item). Phase B: re-sort
        // the table and remap every string index site.
        val mid: ByteArray
        val midHeader: DexHeader
        val midItems: List<DexStringItem>
        if (dexNewStringTotalBytes(newValue) != target.span) {
            mid = dexRebuildString(original, header, items, stringIndex, newValue)
            midHeader = dexReadHeader(mid)
            midItems = dexReadStringItems(mid, midHeader)
        } else {
            mid = dexEditInPlace(original, target, newValue)
            midHeader = header
            midItems = items
        }
        val stringRemapped = dexReorderAndRemap(mid, midHeader, midItems, newOrder, oldToNew)
        // v0.1.73: the pool reorder moved the sort keys of the
        // id tables — re-sort them too, with every reference.
        val idReorder = dexReorderIdTables(stringRemapped)
        newBytes = idReorder.bytes
        typeMap = idReorder.typeOldToNew
        protoMap = idReorder.protoOldToNew
        fieldMap = idReorder.fieldOldToNew
        methodMap = idReorder.methodOldToNew
    }
    dexVerifyChecksums(newBytes)
    dexVerifyEditedBytes(
        newBytes, expected, stringIndex, newValue, file, newOrder, oldToNew,
        typeMap, protoMap, fieldMap, methodMap
    )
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

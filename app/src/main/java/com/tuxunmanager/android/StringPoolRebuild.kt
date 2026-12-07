package com.tuxunmanager.android

import java.io.ByteArrayOutputStream

class PoolRebuildException(message: String) : Exception(message)

// ---- little-endian readers/writers over a byte array. Names are
// prefixed on purpose: ArscParser.kt / ManifestParser.kt define
// same-shaped private helpers, and a slip of the `private` keyword
// would collide across files in one package. ----

private fun poolU16(bytes: ByteArray, pos: Int): Int {
    if (pos < 0 || pos + 2 > bytes.size) {
        throw PoolRebuildException("read past end of file at $pos")
    }
    return (bytes[pos].toInt() and 0xFF) or
        ((bytes[pos + 1].toInt() and 0xFF) shl 8)
}

private fun poolU32(bytes: ByteArray, pos: Int): Long {
    if (pos < 0 || pos + 4 > bytes.size) {
        throw PoolRebuildException("read past end of file at $pos")
    }
    return (bytes[pos].toLong() and 0xFF) or
        ((bytes[pos + 1].toLong() and 0xFF) shl 8) or
        ((bytes[pos + 2].toLong() and 0xFF) shl 16) or
        ((bytes[pos + 3].toLong() and 0xFF) shl 24)
}

private fun poolPutU16(out: ByteArrayOutputStream, v: Int) {
    out.write(v and 0xFF)
    out.write((v shr 8) and 0xFF)
}

private fun poolPutU32(out: ByteArrayOutputStream, v: Int) {
    out.write(v and 0xFF)
    out.write((v shr 8) and 0xFF)
    out.write((v shr 16) and 0xFF)
    out.write((v shr 24) and 0xFF)
}

/**
 * Decode MUTF-8 bytes (the string-pool encoding). It is UTF-8 except
 * that U+0000 is written as the two bytes 0xC0 0x80, which a plain
 * UTF-8 decoder would reject as overlong. Same rules as the decoders
 * in ArscParser.kt / ManifestParser.kt.
 */
private fun poolDecodeMutf8(bytes: ByteArray, start: Int, length: Int): String {
    val sb = StringBuilder()
    var i = start
    val end = start + length
    while (i < end) {
        val b0 = bytes[i].toInt() and 0xFF
        when {
            b0 < 0x80 -> {
                sb.append(b0.toChar())
                i += 1
            }
            b0 and 0xE0 == 0xC0 -> {
                if (i + 1 >= end) throw PoolRebuildException("truncated MUTF-8")
                val b1 = bytes[i + 1].toInt() and 0xFF
                sb.append(((b0 and 0x1F) shl 6 or (b1 and 0x3F)).toChar())
                i += 2
            }
            b0 and 0xF0 == 0xE0 -> {
                if (i + 2 >= end) throw PoolRebuildException("truncated MUTF-8")
                val b1 = bytes[i + 1].toInt() and 0xFF
                val b2 = bytes[i + 2].toInt() and 0xFF
                sb.append(
                    ((b0 and 0x0F) shl 12 or ((b1 and 0x3F) shl 6) or (b2 and 0x3F)).toChar()
                )
                i += 3
            }
            else -> throw PoolRebuildException("bad MUTF-8 byte")
        }
    }
    return sb.toString()
}

private fun poolReadUtf8Length(bytes: ByteArray, pos: Int): Int {
    if (pos < 0 || pos >= bytes.size) {
        throw PoolRebuildException("read past end of file at $pos")
    }
    val b0 = bytes[pos].toInt() and 0xFF
    return if (b0 and 0x80 != 0) {
        if (pos + 1 >= bytes.size) {
            throw PoolRebuildException("read past end of file at ${pos + 1}")
        }
        val b1 = bytes[pos + 1].toInt() and 0xFF
        ((b0 and 0x7F) shl 8) or b1
    } else {
        b0
    }
}

private fun poolUtf8LengthEnd(pos: Int, bytes: ByteArray): Int {
    if (pos < 0 || pos >= bytes.size) {
        throw PoolRebuildException("read past end of file at $pos")
    }
    val b0 = bytes[pos].toInt() and 0xFF
    return if (b0 and 0x80 != 0) pos + 2 else pos + 1
}

private fun poolReadUtf16Length(bytes: ByteArray, pos: Int): Int {
    val first = poolU16(bytes, pos)
    return if (first and 0x8000 != 0) {
        val second = poolU16(bytes, pos + 2)
        ((first and 0x7FFF) shl 16) or second
    } else {
        first
    }
}

private fun poolUtf16LengthEnd(pos: Int, bytes: ByteArray): Int {
    val first = poolU16(bytes, pos)
    return if (first and 0x8000 != 0) pos + 4 else pos + 2
}

// A UTF-8 pool length is 1 byte under 0x80 and 2 bytes up to
// 0x7FFF; a UTF-16 pool length is one u16 under 0x8000 and two u16s
// above that. Anything longer cannot be written at all.
private fun poolWriteUtf8Length(out: ByteArrayOutputStream, value: Int) {
    if (value < 0 || value > 0x7FFF) {
        throw PoolRebuildException("string too long for a UTF-8 pool: $value")
    }
    if (value < 0x80) {
        out.write(value)
    } else {
        out.write(0x80 or (value shr 8))
        out.write(value and 0xFF)
    }
}

private fun poolWriteUtf16Length(out: ByteArrayOutputStream, value: Int) {
    if (value < 0) throw PoolRebuildException("negative string length: $value")
    if (value < 0x8000) {
        poolPutU16(out, value)
    } else {
        poolPutU16(out, 0x8000 or (value shr 16))
        poolPutU16(out, value and 0xFFFF)
    }
}

/**
 * Rebuild the string pool chunk at [poolChunkStart] inside
 * [fileBytes], replacing pool string [index] with [newValue], and
 * return the new file bytes. The pool keeps its encoding (UTF-8 or
 * UTF-16); the offsets table, the chunk size, stylesStart and the
 * file header's total size are all recomputed. Bytes before the pool
 * chunk and after it are copied verbatim, so nothing else in the
 * file moves except by the pool's size delta. The string data is
 * padded with NUL bytes to a 4-byte boundary and the chunk size
 * itself is a multiple of 4: aapt2 rejects a pool whose chunk size
 * is not ("not on an integer boundary"), which is what an unpadded
 * rebuild produces.
 *
 * This is shared by the arsc editor (the global string pool of
 * resources.arsc) and the manifest editor (the single string pool
 * of AndroidManifest.xml): both files are a top header whose size
 * field sits at offset 4, followed by the pool chunk, followed by
 * the rest. The length rules are identical in both.
 *
 * Throws [PoolRebuildException] when the pool is malformed, the
 * index is out of range, or the new value cannot be written at all
 * (a UTF-8 pool length tops out at 32767 chars / 32767 bytes).
 * The caller's file is never touched here; write the returned bytes
 * only after this succeeds.
 */
fun rebuildPoolString(
    fileBytes: ByteArray,
    poolChunkStart: Int,
    index: Int,
    newValue: String
): ByteArray {
    if (poolChunkStart < 0 || poolChunkStart + 28 > fileBytes.size) {
        throw PoolRebuildException("string pool chunk out of bounds")
    }
    if (poolU16(fileBytes, poolChunkStart) != 0x0001) {
        throw PoolRebuildException("expected string pool chunk")
    }
    val count = poolU32(fileBytes, poolChunkStart + 8).toInt()
    if (index < 0 || index >= count) {
        throw PoolRebuildException("string index out of range: $index")
    }
    return rebuildPoolWith(fileBytes, poolChunkStart) { values ->
        values[index] = newValue
    }.first
}

/**
 * Append [values] to the string pool chunk at [poolChunkStart] and
 * return the new file bytes plus the pool index of each requested
 * string, in order. A string already in the pool is reused, not
 * added twice, so the returned index may point at an old entry.
 * When every requested string is already there, the input bytes
 * are returned untouched — no rebuild, no byte moved.
 *
 * Only appended, never inserted mid-pool and never reordered: the
 * existing pool indexes (and the resource map chunk, whose entry i
 * is the resource id of pool string i) keep their meaning.
 * Throws [PoolRebuildException] when the pool is malformed or a
 * value cannot be written at all (a UTF-8 pool length tops out at
 * 32767 chars / 32767 bytes). The caller's file is never touched
 * here; write the returned bytes only after this succeeds.
 */
fun appendPoolStrings(
    fileBytes: ByteArray,
    poolChunkStart: Int,
    values: List<String>
): Pair<ByteArray, List<Int>> {
    if (poolChunkStart < 0 || poolChunkStart + 28 > fileBytes.size) {
        throw PoolRebuildException("string pool chunk out of bounds")
    }
    if (poolU16(fileBytes, poolChunkStart) != 0x0001) {
        throw PoolRebuildException("expected string pool chunk")
    }
    val oldCount = poolU32(fileBytes, poolChunkStart + 8).toInt()
    if (oldCount < 0 || oldCount > 1_000_000) {
        throw PoolRebuildException("bad string pool count: $oldCount")
    }
    val (rebuilt, finalValues) = rebuildPoolWith(fileBytes, poolChunkStart) { pool ->
        for (v in values) {
            if (!pool.contains(v)) pool.add(v)
        }
    }
    // Nothing was added: the rebuild would be byte-identical, so
    // hand the input back untouched instead of rewriting the pool.
    val outBytes = if (finalValues.size == oldCount) fileBytes else rebuilt
    val indices = values.map { v ->
        val index = finalValues.indexOf(v)
        if (index < 0) throw PoolRebuildException("appended string missing: $v")
        index
    }
    return outBytes to indices
}

/**
 * The shared pool-rebuild engine: decode every string in the pool
 * chunk at [poolChunkStart], let [mutate] change the list (replace
 * one entry, append new ones), re-encode everything in canonical
 * minimal length form, and splice the rebuilt chunk back into the
 * file. Returns the new file bytes plus the final string list (so
 * callers can resolve the pool index of a string they appended).
 * The offsets table, the chunk size, stylesStart and the file
 * header's total size are all recomputed; the string data is padded
 * with NUL bytes to a 4-byte boundary and the chunk size itself is
 * a multiple of 4: aapt2 rejects a pool whose chunk size is not
 * ("not on an integer boundary"), which is what an unpadded rebuild
 * produces. Bytes before the pool chunk and after it are copied
 * verbatim, so nothing else in the file moves except by the pool's
 * size delta.
 */
private fun rebuildPoolWith(
    fileBytes: ByteArray,
    poolChunkStart: Int,
    mutate: (ArrayList<String>) -> Unit
): Pair<ByteArray, List<String>> {
    if (poolChunkStart < 0 || poolChunkStart + 28 > fileBytes.size) {
        throw PoolRebuildException("string pool chunk out of bounds")
    }
    if (poolU16(fileBytes, poolChunkStart) != 0x0001) {
        throw PoolRebuildException("expected string pool chunk")
    }
    val oldChunkSize = poolU32(fileBytes, poolChunkStart + 4).toInt()
    if (oldChunkSize < 28 || poolChunkStart + oldChunkSize > fileBytes.size) {
        throw PoolRebuildException("string pool chunk out of bounds")
    }
    val chunkEnd = poolChunkStart + oldChunkSize
    val count = poolU32(fileBytes, poolChunkStart + 8).toInt()
    val styleCount = poolU32(fileBytes, poolChunkStart + 12).toInt()
    val flags = poolU32(fileBytes, poolChunkStart + 16).toInt()
    val stringsStart = poolU32(fileBytes, poolChunkStart + 20).toInt()
    val stylesStart = poolU32(fileBytes, poolChunkStart + 24).toInt()
    val isUtf8 = flags and 0x100 != 0
    if (count < 0 || count > 1_000_000) {
        throw PoolRebuildException("bad string pool count: $count")
    }
    if (stringsStart < 28 + count * 4 || poolChunkStart + stringsStart > chunkEnd) {
        throw PoolRebuildException("bad stringsStart in string pool")
    }
    if (styleCount < 0 || styleCount > 1_000_000) {
        throw PoolRebuildException("bad style count: $styleCount")
    }
    if (styleCount > 0 &&
        (stylesStart < stringsStart || poolChunkStart + stylesStart > chunkEnd)
    ) {
        throw PoolRebuildException("bad stylesStart in string pool")
    }

    // Decode every string in the pool. Offsets are relative to the
    // string data area (stringsStart), not to the chunk start.
    val values = ArrayList<String>(count)
    for (i in 0 until count) {
        val off = poolU32(fileBytes, poolChunkStart + 28 + i * 4).toInt()
        val pos = poolChunkStart + stringsStart + off
        if (pos < poolChunkStart || pos >= chunkEnd) {
            throw PoolRebuildException("string offset out of bounds")
        }
        values.add(
            if (isUtf8) {
                val byteLenPos = poolUtf8LengthEnd(pos, fileBytes)
                val byteLen = poolReadUtf8Length(fileBytes, byteLenPos)
                val dataStart = poolUtf8LengthEnd(byteLenPos, fileBytes)
                if (byteLen < 0 || dataStart + byteLen > chunkEnd) {
                    throw PoolRebuildException("utf8 string length out of bounds")
                }
                poolDecodeMutf8(fileBytes, dataStart, byteLen)
            } else {
                val len = poolReadUtf16Length(fileBytes, pos)
                val dataStart = poolUtf16LengthEnd(pos, fileBytes)
                if (len < 0 || dataStart + len * 2 > chunkEnd) {
                    throw PoolRebuildException("utf16 string length out of bounds")
                }
                String(fileBytes, dataStart, len * 2, Charsets.UTF_16LE)
            }
        )
    }
    mutate(values)
    val newCount = values.size

    // Re-encode everything in canonical minimal length form and
    // recompute the offsets table.
    val data = ByteArrayOutputStream()
    val offsets = IntArray(newCount)
    var dataOff = 0
    for ((i, s) in values.withIndex()) {
        offsets[i] = dataOff
        if (isUtf8) {
            val payload = arscEncodeMutf8(s)
            poolWriteUtf8Length(data, s.length)
            poolWriteUtf8Length(data, payload.size)
            data.write(payload)
            data.write(0)
            dataOff += (if (s.length < 0x80) 1 else 2) +
                (if (payload.size < 0x80) 1 else 2) + payload.size + 1
        } else {
            val payload = s.toByteArray(Charsets.UTF_16LE)
            poolWriteUtf16Length(data, s.length)
            data.write(payload)
            poolPutU16(data, 0)
            dataOff += (if (s.length < 0x8000) 2 else 4) + payload.size + 2
        }
    }
    var newDataSize = data.size()

    // AAPT pads the string data to a 4-byte boundary (and the whole
    // chunk with it): aapt2 rejects a pool whose chunk size is not
    // a multiple of 4 ("not on an integer boundary"). The offsets
    // are relative to the data start, so trailing padding moves
    // nothing; it only shifts what follows the pool.
    val dataPad = (4 - newDataSize % 4) % 4
    repeat(dataPad) { data.write(0) }
    newDataSize = data.size()

    // Styles, when present, move verbatim behind the new string
    // data; only stylesStart moves. The span data references pool
    // indexes, not byte offsets, so shifting it is safe.
    // The offsets table grows with the count: appending strings
    // moves the string data (and the styles behind it) by 4 bytes
    // per added string, so the old stringsStart is only valid
    // when the count does not change (the replace path).
    val gapSize = stringsStart - (28 + count * 4)
    val newStringsStart = 28 + newCount * 4 + gapSize
    val stylesSize = if (styleCount > 0) oldChunkSize - stylesStart else 0
    val newStylesStart = if (styleCount > 0) newStringsStart + newDataSize else 0
    var newChunkSize = newStringsStart + newDataSize + stylesSize
    // Belt and braces: the chunk size itself must be a multiple of
    // 4 even for a pool whose styles blob or gap is odd-sized.
    val tailPad = (4 - newChunkSize % 4) % 4
    newChunkSize += tailPad

    val chunk = ByteArrayOutputStream()
    poolPutU16(chunk, 0x0001)
    poolPutU16(chunk, 28)
    poolPutU32(chunk, newChunkSize)
    poolPutU32(chunk, newCount)
    poolPutU32(chunk, styleCount)
    poolPutU32(chunk, flags)
    poolPutU32(chunk, newStringsStart)
    poolPutU32(chunk, newStylesStart)
    for (off in offsets) poolPutU32(chunk, off)
    // Any gap between the offsets table and the string data (not
    // present in aapt output, but legal) is preserved verbatim.
    val gapStart = poolChunkStart + 28 + count * 4
    val gapEnd = poolChunkStart + stringsStart
    if (gapEnd > gapStart) {
        chunk.write(fileBytes, gapStart, gapEnd - gapStart)
    }
    chunk.write(data.toByteArray())
    if (styleCount > 0) {
        chunk.write(fileBytes, poolChunkStart + stylesStart, stylesSize)
    }
    repeat(tailPad) { chunk.write(0) }
    val newChunk = chunk.toByteArray()
    if (newChunk.size != newChunkSize) {
        throw PoolRebuildException("rebuilt chunk size mismatch")
    }

    // Splice the rebuilt chunk back into the file and fix the total
    // size in the file header (offset 4 in both resources.arsc and
    // AndroidManifest.xml). The stored size must already equal the
    // old file size, otherwise the field is not what we think it is
    // and rewriting it would corrupt the file.
    val oldFileSize = poolU32(fileBytes, 4).toInt()
    if (oldFileSize != fileBytes.size) {
        throw PoolRebuildException("file header size does not match file size")
    }
    val out = ByteArrayOutputStream(
        maxOf(0, fileBytes.size + (newChunkSize - oldChunkSize))
    )
    out.write(fileBytes, 0, poolChunkStart)
    out.write(newChunk)
    out.write(fileBytes, chunkEnd, fileBytes.size - chunkEnd)
    val rebuilt = out.toByteArray()
    val newSize = rebuilt.size
    rebuilt[4] = (newSize and 0xFF).toByte()
    rebuilt[5] = ((newSize shr 8) and 0xFF).toByte()
    rebuilt[6] = ((newSize shr 16) and 0xFF).toByte()
    rebuilt[7] = ((newSize shr 24) and 0xFF).toByte()
    return rebuilt to values
}

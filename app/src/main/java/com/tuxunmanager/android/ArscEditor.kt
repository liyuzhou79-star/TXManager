package com.tuxunmanager.android

import java.io.ByteArrayOutputStream
import java.io.File
import java.io.RandomAccessFile

open class ArscEditException(message: String) : Exception(message)

/** The new value does not fit in the pool slot: either its encoded
 *  bytes are longer than the old value's, or its length does not fit
 *  in the width the length fields were written with. The file is
 *  left untouched. */
class ArscEditTooLongException : ArscEditException("new value does not fit in the pool slot")

/**
 * Encode a string as MUTF-8, the string-pool encoding: plain UTF-8
 * except that U+0000 is written as the two bytes 0xC0 0x80, and
 * characters outside the BMP are written as two 3-byte sequences
 * (one per UTF-16 surrogate), never as one 4-byte sequence.
 */
fun arscEncodeMutf8(value: String): ByteArray {
    val out = ByteArrayOutputStream(value.length * 3)
    for (ch in value) {
        val c = ch.code
        when {
            c == 0 -> {
                out.write(0xC0)
                out.write(0x80)
            }
            c < 0x80 -> out.write(c)
            c < 0x800 -> {
                out.write(0xC0 or (c shr 6))
                out.write(0x80 or (c and 0x3F))
            }
            else -> {
                out.write(0xE0 or (c shr 12))
                out.write(0x80 or ((c shr 6) and 0x3F))
                out.write(0x80 or (c and 0x3F))
            }
        }
    }
    return out.toByteArray()
}

/** Encoded payload size of [value] in a pool of the given encoding,
 *  not counting the length prefix or the NUL terminator. */
fun arscEncodedByteLength(value: String, utf8: Boolean): Int {
    return if (utf8) arscEncodeMutf8(value).size else value.length * 2
}

// A UTF-8 pool length field is 1 byte for values under 0x80 and
// 2 bytes up to 0x7FFF; a UTF-16 pool length field is one u16 for
// values under 0x8000 and two u16s (32-bit length) above that.
private fun arscLengthFits(value: Int, widthBytes: Int, isUtf16: Boolean): Boolean {
    return when {
        widthBytes == 1 -> value in 0..0x7F
        widthBytes == 2 && !isUtf16 -> value in 0..0x7FFF
        widthBytes == 2 && isUtf16 -> value in 0..0x7FFF
        widthBytes == 4 -> value in 0..0x7FFFFFFF
        else -> false
    }
}

private fun arscWriteUtf8Length(raf: RandomAccessFile, value: Int, widthBytes: Int) {
    if (widthBytes == 1) {
        raf.write(value)
    } else {
        raf.write(0x80 or (value shr 8))
        raf.write(value and 0xFF)
    }
}

private fun arscWriteUtf16Length(raf: RandomAccessFile, value: Int, widthBytes: Int) {
    if (widthBytes == 2) {
        raf.write(value and 0xFF)
        raf.write((value shr 8) and 0xFF)
    } else {
        val first = 0x8000 or (value shr 16)
        raf.write(first and 0xFF)
        raf.write((first shr 8) and 0xFF)
        raf.write(value and 0xFF)
        raf.write((value shr 8) and 0xFF)
    }
}

/**
 * Rewrite one pool string inside [file]. The slot described by
 * [info] (from [ArscFile.poolStringInfo]) keeps its length-field
 * widths when the new value fits in the old payload — that is the
 * old in-place path (v0.1.7), untouched.
 *
 * When the new value is longer than the old slot (v0.1.14), the
 * whole string pool is rebuilt instead of failing: every string is
 * re-encoded, the offsets table, chunk size and file size are
 * recomputed, and the rest of the file is copied verbatim. Only a
 * value the length fields cannot express at all (a UTF-8 pool
 * string over 32767 chars / 32767 bytes) still throws
 * [ArscEditTooLongException], with the file left untouched.
 *
 * After writing either way, the file is re-opened and the string
 * re-read: the edit only counts as done when the value read back
 * equals [newValue].
 */
fun editArscPoolString(file: File, info: ArscPoolStringInfo, newValue: String) {
    val payload: ByteArray
    val newCharLength = newValue.length
    val newByteLength: Int
    if (info.isUtf8) {
        payload = arscEncodeMutf8(newValue)
        newByteLength = payload.size
    } else {
        payload = newValue.toByteArray(Charsets.UTF_16LE)
        newByteLength = payload.size
    }
    val fitsInPlace = if (info.isUtf8) {
        newByteLength <= info.oldByteLength &&
            arscLengthFits(newCharLength, info.firstLengthWidth, false) &&
            arscLengthFits(newByteLength, info.secondLengthWidth, false)
    } else {
        newByteLength <= info.oldByteLength &&
            arscLengthFits(newCharLength, info.firstLengthWidth, true)
    }
    if (!fitsInPlace) {
        rebuildArscPoolString(file, info.index, newValue)
        ArscFile.open(file).use { arsc ->
            val readBack = arsc.poolStringInfo(info.index).value
            if (readBack != newValue) {
                throw ArscEditException("verify failed after write")
            }
        }
        return
    }
    RandomAccessFile(file, "rw").use { raf ->
        raf.seek(info.dataPos)
        if (info.isUtf8) {
            arscWriteUtf8Length(raf, newCharLength, info.firstLengthWidth)
            arscWriteUtf8Length(raf, newByteLength, info.secondLengthWidth)
        } else {
            arscWriteUtf16Length(raf, newCharLength, info.firstLengthWidth)
        }
        raf.write(payload)
        // NUL terminator right after the new payload. Any old bytes
        // left past it are never read: readers take exactly the new
        // length, so a shorter value leaves harmless stale bytes.
        if (info.isUtf8) {
            raf.write(0)
        } else {
            raf.write(0)
            raf.write(0)
        }
    }
    ArscFile.open(file).use { arsc ->
        val readBack = arsc.poolStringInfo(info.index).value
        if (readBack != newValue) {
            throw ArscEditException("verify failed after write")
        }
    }
}

/**
 * Rebuild the global string pool of [file] with pool string [index]
 * replaced by [newValue] (v0.1.14). The rebuilt bytes are written
 * over the file only after the rebuild succeeds; a value the pool
 * cannot express is reported as [ArscEditTooLongException] and the
 * file is left untouched.
 */
fun rebuildArscPoolString(file: File, index: Int, newValue: String) {
    val poolStart = ArscFile.open(file).use { it.poolChunkStart }
    val rebuilt = try {
        rebuildPoolString(file.readBytes(), poolStart, index, newValue)
    } catch (e: PoolRebuildException) {
        throw ArscEditTooLongException()
    }
    file.writeBytes(rebuilt)
}

/** The backup file next to an arsc working copy. */
fun arscBackupFile(file: File): File = File(file.absolutePath + ".bak")

/**
 * Copy [file] to its .bak, but only the first time: the backup
 * always holds the pre-edit original, so restoring undoes every
 * edit made since. Returns the backup file.
 */
fun backupArscFile(file: File): File {
    val backup = arscBackupFile(file)
    if (!backup.exists()) {
        file.copyTo(backup, overwrite = false)
    }
    return backup
}

/** Copy the .bak back over [file]. False when there is no backup. */
fun restoreArscBackup(file: File): Boolean {
    val backup = arscBackupFile(file)
    if (!backup.exists()) return false
    backup.copyTo(file, overwrite = true)
    return true
}

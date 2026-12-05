package com.tuxunmanager.android

import java.io.File
import java.io.RandomAccessFile

open class ManifestEditException(message: String) : Exception(message)

/** The new value does not fit in the pool slot: either its encoded
 *  bytes are longer than the old value's, or its length does not fit
 *  in the width the length fields were written with. The file is
 *  left untouched. */
class ManifestEditTooLongException : ManifestEditException("new value does not fit in the pool slot")

// A UTF-8 pool length field is 1 byte for values under 0x80 and
// 2 bytes up to 0x7FFF; a UTF-16 pool length field is one u16 for
// values under 0x8000 and two u16s (32-bit length) above that.
private fun manEditLengthFits(value: Int, widthBytes: Int, isUtf16: Boolean): Boolean {
    return when {
        widthBytes == 1 -> value in 0..0x7F
        widthBytes == 2 && !isUtf16 -> value in 0..0x7FFF
        widthBytes == 2 && isUtf16 -> value in 0..0x7FFF
        widthBytes == 4 -> value in 0..0x7FFFFFFF
        else -> false
    }
}

private fun manEditWriteUtf8Length(raf: RandomAccessFile, value: Int, widthBytes: Int) {
    if (widthBytes == 1) {
        raf.write(value)
    } else {
        raf.write(0x80 or (value shr 8))
        raf.write(value and 0xFF)
    }
}

private fun manEditWriteUtf16Length(raf: RandomAccessFile, value: Int, widthBytes: Int) {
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
 * Rewrite one pool string in place inside [file]. The slot described
 * by [info] (from [ManifestFile.poolStringInfo]) keeps its
 * length-field widths; the new value must fit in the old payload,
 * otherwise [ManifestEditTooLongException] is thrown and the file is
 * untouched. After writing, the file is re-opened and the string
 * re-read: the edit only counts as done when the value read back
 * equals [newValue]. Same rules as the arsc editor (ArscEditor.kt);
 * the MUTF-8 encoder is shared with it.
 */
fun editManifestPoolString(file: File, info: ManifestPoolStringInfo, newValue: String) {
    val payload: ByteArray
    val newCharLength = newValue.length
    val newByteLength: Int
    if (info.isUtf8) {
        payload = arscEncodeMutf8(newValue)
        newByteLength = payload.size
        if (newByteLength > info.oldByteLength ||
            !manEditLengthFits(newCharLength, info.firstLengthWidth, false) ||
            !manEditLengthFits(newByteLength, info.secondLengthWidth, false)
        ) {
            throw ManifestEditTooLongException()
        }
    } else {
        payload = newValue.toByteArray(Charsets.UTF_16LE)
        newByteLength = payload.size
        if (newByteLength > info.oldByteLength ||
            !manEditLengthFits(newCharLength, info.firstLengthWidth, true)
        ) {
            throw ManifestEditTooLongException()
        }
    }
    RandomAccessFile(file, "rw").use { raf ->
        raf.seek(info.dataPos)
        if (info.isUtf8) {
            manEditWriteUtf8Length(raf, newCharLength, info.firstLengthWidth)
            manEditWriteUtf8Length(raf, newByteLength, info.secondLengthWidth)
        } else {
            manEditWriteUtf16Length(raf, newCharLength, info.firstLengthWidth)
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
    val readBack = ManifestFile.open(file).poolStringInfo(info.index).value
    if (readBack != newValue) {
        throw ManifestEditException("verify failed after write")
    }
}

/** Range check for a numeric attribute before it is written:
 *  versionCode must not be negative, SDK values must be at least 1.
 *  An invalid value is rejected with a prompt and the file is left
 *  untouched. "debuggable" is a switch, not a number, so it has no
 *  range here. */
fun manifestNumericValid(field: String, value: Int): Boolean {
    return when (field) {
        "versionCode" -> value >= 0
        "minSdk", "targetSdk", "compileSdk" -> value >= 1
        else -> false
    }
}

/**
 * Rewrite one fixed-size typed attribute value in place inside
 * [file]: write [newValue] as a 4-byte little-endian integer at
 * [dataPos] (from [ManifestBasic], recorded by the parser). Only
 * for values stored as INT_DEC (versionCode, SDK values) or
 * INT_BOOLEAN (debuggable, 0 or 1) — the string pool is never
 * touched, so there is no length limit to hit. After writing, the
 * file is re-opened and re-parsed: the edit only counts as done
 * when [verify] holds on the freshly parsed data.
 */
fun editManifestTypedInt(
    file: File,
    dataPos: Long,
    newValue: Int,
    verify: (ManifestData) -> Boolean
) {
    RandomAccessFile(file, "rw").use { raf ->
        raf.seek(dataPos)
        raf.write(newValue and 0xFF)
        raf.write((newValue shr 8) and 0xFF)
        raf.write((newValue shr 16) and 0xFF)
        raf.write((newValue shr 24) and 0xFF)
    }
    val data = ManifestFile.open(file).data
    if (!verify(data)) {
        throw ManifestEditException("verify failed after write")
    }
}

/** The backup file next to a manifest working copy. */
fun manifestBackupFile(file: File): File = File(file.absolutePath + ".bak")

/**
 * Copy [file] to its .bak, but only the first time: the backup
 * always holds the pre-edit original, so restoring undoes every
 * edit made since. Returns the backup file.
 */
fun backupManifestFile(file: File): File {
    val backup = manifestBackupFile(file)
    if (!backup.exists()) {
        file.copyTo(backup, overwrite = false)
    }
    return backup
}

/** Copy the .bak back over [file]. False when there is no backup. */
fun restoreManifestBackup(file: File): Boolean {
    val backup = manifestBackupFile(file)
    if (!backup.exists()) return false
    backup.copyTo(file, overwrite = true)
    return true
}

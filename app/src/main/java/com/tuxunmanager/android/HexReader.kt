package com.tuxunmanager.android

import java.io.Closeable
import java.io.File
import java.io.RandomAccessFile

/** Bytes shown on one hex row. */
const val HEX_BYTES_PER_ROW = 16

/** Rows shown on one page. */
const val HEX_ROWS_PER_PAGE = 256

/** Bytes read for one page (16 * 256). */
const val HEX_PAGE_BYTES = HEX_BYTES_PER_ROW * HEX_ROWS_PER_PAGE

/** Chars of the address part "00000000  " at the start of a row. */
const val HEX_ROW_ADDR_CHARS = 10

/** Chars from the row start to the ASCII column ("00000000  " + hex part + " |"). */
const val HEX_ROW_ASCII_START = 61

/**
 * Hex digits needed to print the largest row address of a file
 * this long: the last row starts at length - 1. Eight digits
 * cover everything below 4 GiB; a file past 4 GiB needs nine,
 * and the row grows one char wider, so the highlight math has
 * to know the width too — that is what [addrWidth] is for.
 */
fun hexAddressWidth(fileLength: Long): Int {
    if (fileLength <= 0L) return 8
    var digits = 0
    var v = fileLength - 1
    while (v > 0) {
        digits++
        v = v ushr 4
    }
    return maxOf(8, digits)
}

/** Chunk size for streaming search: the file is never read whole. */
private const val HEX_SEARCH_CHUNK = 64 * 1024

/** Printable ASCII range shown as-is; everything else shows as '.'. */
fun asciiOf(bytes: ByteArray, length: Int): String {
    val sb = StringBuilder(length)
    for (i in 0 until length) {
        val b = bytes[i].toInt() and 0xFF
        sb.append(if (b in 0x20..0x7E) b.toChar() else '.')
    }
    return sb.toString()
}

/**
 * One row of the hex view:
 * "00000000  48 65 6C 6C 6F 20 77 6F 72 6C 64 2E 2E 2E 2E 2E  |Hello world.....|"
 * The last row of a file may be short: missing bytes show as blanks.
 */
fun formatHexRow(offset: Long, bytes: ByteArray, length: Int, addrWidth: Int = 8): String {
    val sb = StringBuilder()
    sb.append("%0${addrWidth}X  ".format(offset))
    for (i in 0 until HEX_BYTES_PER_ROW) {
        if (i == 8) sb.append(' ')
        if (i < length) sb.append("%02X ".format(bytes[i].toInt() and 0xFF))
        else sb.append("   ")
    }
    sb.append(" |")
    sb.append(asciiOf(bytes, length))
    sb.append('|')
    return sb.toString()
}

/** Char index where byte [byteIndex] (0..15) starts inside a formatted row. */
fun hexCharStart(byteIndex: Int, addrWidth: Int = 8): Int {
    return addrWidth + 2 + byteIndex * 3 + if (byteIndex >= 8) 1 else 0
}

/** Char index where byte [byteIndex] (0..15) starts inside the ASCII column. */
fun asciiCharStart(byteIndex: Int, addrWidth: Int = 8): Int {
    return addrWidth + 53 + byteIndex
}

/**
 * Parse a search box input.
 * Hex first: "48 65" or "4865" -> bytes 0x48 0x65. Anything that is not
 * even-length hex (odd nibbles, non-hex letters) is searched as UTF-8 text.
 * Blank input -> null.
 */
fun parseSearchQuery(query: String): ByteArray? {
    val trimmed = query.trim()
    if (trimmed.isEmpty()) return null
    val compact = trimmed.replace("\\s".toRegex(), "")
    val looksHex = compact.length % 2 == 0 &&
        compact.all { it in '0'..'9' || it in 'a'..'f' || it in 'A'..'F' }
    return if (looksHex) {
        ByteArray(compact.length / 2) { i ->
            ((compact[i * 2].digitToInt(16) shl 4) + compact[i * 2 + 1].digitToInt(16)).toByte()
        }
    } else {
        trimmed.toByteArray(Charsets.UTF_8)
    }
}

/**
 * Reads a file page by page with RandomAccessFile: only the current
 * 4096-byte page is ever in memory, so a 100 MB file opens fine.
 */
class HexFileReader(private val file: File) : Closeable {
    val length: Long = file.length()

    val pageCount: Int
        get() = if (length == 0L) 0 else ((length + HEX_PAGE_BYTES - 1) / HEX_PAGE_BYTES).toInt()

    /** Bytes of page [page] (0-based); empty array past the end. */
    fun readPage(page: Int): ByteArray {
        if (page < 0) return ByteArray(0)
        val start = page.toLong() * HEX_PAGE_BYTES
        if (start >= length) return ByteArray(0)
        val wanted = minOf(HEX_PAGE_BYTES.toLong(), length - start).toInt()
        val out = ByteArray(wanted)
        RandomAccessFile(file, "r").use { raf ->
            raf.seek(start)
            var read = 0
            while (read < wanted) {
                val n = raf.read(out, read, wanted - read)
                if (n <= 0) break
                read += n
            }
            return if (read == wanted) out else out.copyOf(read)
        }
    }

    /**
     * First offset >= [fromOffset] where [needle] occurs, or null.
     * Streams 64 KB at a time with a needle-sized overlap, so a match
     * straddling a chunk boundary is still found.
     */
    fun find(needle: ByteArray, fromOffset: Long): Long? {
        if (needle.isEmpty() || fromOffset >= length) return null
        RandomAccessFile(file, "r").use { raf ->
            raf.seek(fromOffset)
            val chunk = ByteArray(HEX_SEARCH_CHUNK + needle.size - 1)
            var base = fromOffset
            var carry = 0
            while (true) {
                val read = raf.read(chunk, carry, HEX_SEARCH_CHUNK)
                val total = carry + maxOf(read, 0)
                if (total < needle.size) {
                    // Not enough bytes yet to hold the needle: a needle
                    // longer than one 64KB chunk used to give up on the
                    // first chunk and report "not found" without ever
                    // reading further. Keep what we have and read more.
                    if (read <= 0) return null
                    carry = total
                    continue
                }
                val idx = indexOfBytes(chunk, total, needle)
                if (idx >= 0) return base + idx
                if (read <= 0) return null
                val keep = needle.size - 1
                chunk.copyInto(chunk, 0, total - keep, total)
                carry = keep
                base += total - keep
            }
        }
    }

    override fun close() {
        // Nothing held open: every read opens and closes its own handle.
    }
}

private fun indexOfBytes(buf: ByteArray, length: Int, needle: ByteArray): Int {
    outer@ for (i in 0..length - needle.size) {
        for (j in needle.indices) {
            if (buf[i + j] != needle[j]) continue@outer
        }
        return i
    }
    return -1
}

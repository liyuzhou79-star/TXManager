package com.tuxunmanager.android

import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.File

class HexReaderTest {

    @get:Rule
    val tempFolder = TemporaryFolder()

    private fun helloRowBytes(): ByteArray {
        return byteArrayOf(
            0x48, 0x65, 0x6C, 0x6C, 0x6F, 0x20, 0x77, 0x6F,
            0x72, 0x6C, 0x64, 0x2E, 0x2E, 0x2E, 0x2E, 0x2E
        )
    }

    @Test
    fun formatRow_fullRow() {
        val row = formatHexRow(0L, helloRowBytes(), 16)
        assertEquals(
            "00000000  48 65 6C 6C 6F 20 77 6F  72 6C 64 2E 2E 2E 2E 2E  |Hello world.....|",
            row
        )
    }

    @Test
    fun formatRow_offsetShown() {
        val row = formatHexRow(0x1234L, helloRowBytes(), 16)
        assertTrue(row.startsWith("00001234  "))
    }

    @Test
    fun formatRow_shortRow() {
        val row = formatHexRow(0L, byteArrayOf(0x48, 0x65, 0x6C), 3)
        assertTrue(row.startsWith("00000000  48 65 6C"))
        assertTrue(row.endsWith("|Hel|"))
    }

    @Test
    fun formatRow_charOffsetsMatchLayout() {
        val row = formatHexRow(0L, helloRowBytes(), 16)
        // Byte 8 ("72") sits where hexCharStart(8) says it does.
        assertEquals("72", row.substring(hexCharStart(8), hexCharStart(8) + 2))
        // ASCII column: 'H' at 0, space at 5.
        assertEquals('H', row[asciiCharStart(0)])
        assertEquals(' ', row[asciiCharStart(5)])
        // ASCII column starts where the constant says.
        assertEquals(HEX_ROW_ASCII_START, row.indexOf("Hello"))
    }

    @Test
    fun addressWidth_boundaries() {
        // v0.1.99: the largest row address is length - 1, so a
        // file of exactly 4 GiB still fits in 8 digits — only
        // the first byte past 4 GiB needs a ninth digit.
        assertEquals(8, hexAddressWidth(0L))
        assertEquals(8, hexAddressWidth(1L))
        assertEquals(8, hexAddressWidth(0xFFFFFFFFL))
        assertEquals(8, hexAddressWidth(0x100000000L))
        assertEquals(9, hexAddressWidth(0x100000001L))
        assertEquals(9, hexAddressWidth(0x100000000L + 16))
    }

    @Test
    fun formatRow_nineDigitAddress_highlightsLineUp() {
        // v0.1.99: past 4 GiB the address is 9 digits wide; the
        // hex and ASCII columns move one char right with it, so
        // the highlight math has to use the same width.
        val bytes = helloRowBytes()
        val row = formatHexRow(0x100000000L, bytes, 16, 9)
        assertTrue(row.startsWith("100000000  "))
        for (j in 0 until 16) {
            assertEquals(
                "%02X".format(bytes[j].toInt() and 0xFF),
                row.substring(hexCharStart(j, 9), hexCharStart(j, 9) + 2)
            )
        }
        assertEquals(
            "Hello world.....",
            row.substring(asciiCharStart(0, 9), asciiCharStart(0, 9) + 16)
        )
        assertEquals(62, row.indexOf("Hello"))
    }

    @Test
    fun formatRow_addressWidthFromLength() {
        // v0.1.99: the width function and the formatter agree —
        // a file one byte past 4 GiB formats its 4 GiB row with
        // a 9-digit address.
        val width = hexAddressWidth(0x100000001L)
        val row = formatHexRow(0x100000000L, helloRowBytes(), 16, width)
        assertEquals(9, width)
        assertTrue(row.startsWith("100000000  "))
        assertEquals(
            "48",
            row.substring(hexCharStart(0, width), hexCharStart(0, width) + 2)
        )
    }

    @Test
    fun asciiOf_nonPrintableBecomesDot() {
        val out = asciiOf(byteArrayOf(0x41, 0x00, 0x7F, 0x20, 0x7E), 5)
        assertEquals("A.. ~", out)
    }

    @Test
    fun parseQuery_hexWithSpaces() {
        assertArrayEquals(
            byteArrayOf(0x48, 0x65),
            parseSearchQuery("48 65")
        )
    }

    @Test
    fun parseQuery_hexWithoutSpaces() {
        assertArrayEquals(
            byteArrayOf(0x48, 0x65),
            parseSearchQuery("4865")
        )
    }

    @Test
    fun parseQuery_plainText() {
        assertArrayEquals(
            "Hello".toByteArray(Charsets.UTF_8),
            parseSearchQuery("Hello")
        )
    }

    @Test
    fun parseQuery_blankIsNull() {
        assertNull(parseSearchQuery(""))
        assertNull(parseSearchQuery("   "))
    }

    @Test
    fun parseQuery_oddNibblesIsText() {
        // "4 8" compacts to "48", which is valid hex.
        assertArrayEquals(byteArrayOf(0x48), parseSearchQuery("4 8"))
        // "zz" has no hex reading, so it is searched as text.
        assertArrayEquals(
            "zz".toByteArray(Charsets.UTF_8),
            parseSearchQuery("zz")
        )
    }

    private fun patternFile(size: Int): File {
        val file = tempFolder.newFile("pattern.bin")
        val data = ByteArray(size) { (it % 256).toByte() }
        file.writeBytes(data)
        return file
    }

    @Test
    fun reader_pages() {
        val reader = HexFileReader(patternFile(10000))
        assertEquals(10000L, reader.length)
        assertEquals(3, reader.pageCount)
        val first = reader.readPage(0)
        assertEquals(4096, first.size)
        assertEquals(0.toByte(), first[0])
        assertEquals(255.toByte(), first[4095])
        val last = reader.readPage(2)
        assertEquals(1808, last.size)
        assertEquals(0, reader.readPage(3).size)
        assertEquals(0, reader.readPage(-1).size)
    }

    @Test
    fun reader_findPlain() {
        val file = tempFolder.newFile("find.bin")
        val data = ByteArray(1000) { 0 }
        "Hello".toByteArray(Charsets.UTF_8).copyInto(data, 100)
        file.writeBytes(data)
        val reader = HexFileReader(file)
        assertEquals(100L, reader.find("Hello".toByteArray(Charsets.UTF_8), 0L) ?: -1L)
        assertEquals(-1L, reader.find("Hello".toByteArray(Charsets.UTF_8), 101L) ?: -1L)
        assertEquals(-1L, reader.find("World".toByteArray(Charsets.UTF_8), 0L) ?: -1L)
    }

    @Test
    fun reader_findAcrossChunkBoundary() {
        // 64 KB search chunks: a match starting at 65534 straddles the
        // boundary between the first and second chunk.
        val file = tempFolder.newFile("boundary.bin")
        val data = ByteArray(200_000) { 0 }
        "Hello".toByteArray(Charsets.UTF_8).copyInto(data, 65534)
        file.writeBytes(data)
        val reader = HexFileReader(file)
        assertEquals(
            65534L,
            reader.find("Hello".toByteArray(Charsets.UTF_8), 0L) ?: -1L
        )
    }

    @Test
    fun reader_findNeedleLongerThanChunk() {
        // v0.1.95: a needle longer than the 64KB search chunk used to
        // give up on the first chunk and report "not found".
        val file = tempFolder.newFile("longneedle.bin")
        val data = ByteArray(300_000) { 0 }
        val needle = ByteArray(70_000) { 0x41 }
        needle.copyInto(data, 100_000)
        file.writeBytes(data)
        val reader = HexFileReader(file)
        assertEquals(100_000L, reader.find(needle, 0L) ?: -1L)
    }

    @Test
    fun reader_findNeedleJustOverChunk() {
        val file = tempFolder.newFile("overchunk.bin")
        val data = ByteArray(300_000) { 0 }
        val needle = ByteArray(65_537) { 0x43 }
        needle.copyInto(data, 70_000)
        file.writeBytes(data)
        val reader = HexFileReader(file)
        assertEquals(70_000L, reader.find(needle, 0L) ?: -1L)
    }

    @Test
    fun reader_emptyFile() {
        val file = tempFolder.newFile("empty.bin")
        val reader = HexFileReader(file)
        assertEquals(0L, reader.length)
        assertEquals(0, reader.pageCount)
        assertEquals(0, reader.readPage(0).size)
        assertNull(reader.find(byteArrayOf(0x48), 0L))
    }
}

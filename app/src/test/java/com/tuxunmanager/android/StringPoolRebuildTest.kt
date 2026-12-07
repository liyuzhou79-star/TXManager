package com.tuxunmanager.android

import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.ByteArrayOutputStream
import java.io.File

class StringPoolRebuildTest {

    @get:Rule
    val tempFolder = TemporaryFolder()

    // ---- little-endian writers (same shapes as ArscEditorTest) ----

    private fun putU8(out: ByteArrayOutputStream, v: Int) {
        out.write(v and 0xFF)
    }

    private fun putU16(out: ByteArrayOutputStream, v: Int) {
        out.write(v and 0xFF)
        out.write((v shr 8) and 0xFF)
    }

    private fun putU32(out: ByteArrayOutputStream, v: Int) {
        out.write(v and 0xFF)
        out.write((v shr 8) and 0xFF)
        out.write((v shr 16) and 0xFF)
        out.write((v shr 24) and 0xFF)
    }

    private fun chunkHeader(out: ByteArrayOutputStream, type: Int, headerSize: Int, size: Int) {
        putU16(out, type)
        putU16(out, headerSize)
        putU32(out, size)
    }

    // A UTF-8 pool length is one byte under 0x80, two bytes above it.
    private fun putUtf8Length(out: ByteArrayOutputStream, v: Int) {
        if (v < 0x80) {
            putU8(out, v)
        } else {
            putU8(out, 0x80 or (v shr 8))
            putU8(out, v and 0xFF)
        }
    }

    /** One string pool chunk. Offsets are relative to the string data
     *  area (stringsStart), the real AOSP format. [styles] is an
     *  opaque blob copied after the string data when non-null: the
     *  parser never reads it, the rebuild must preserve it verbatim. */
    private fun stringPoolChunk(
        strings: List<String>,
        utf8: Boolean,
        styles: ByteArray? = null
    ): ByteArray {
        val out = ByteArrayOutputStream()
        val data = ByteArrayOutputStream()
        val offsets = ArrayList<Int>()
        var dataOff = 0
        for (s in strings) {
            offsets.add(dataOff)
            if (utf8) {
                val bytes = s.toByteArray(Charsets.UTF_8)
                putUtf8Length(data, s.length)
                putUtf8Length(data, bytes.size)
                data.write(bytes)
                data.write(0)
                dataOff += (if (s.length < 0x80) 1 else 2) +
                    (if (bytes.size < 0x80) 1 else 2) + bytes.size + 1
            } else {
                val bytes = s.toByteArray(Charsets.UTF_16LE)
                putU16(data, s.length)
                data.write(bytes)
                putU16(data, 0)
                dataOff += 2 + bytes.size + 2
            }
        }
        val stringsStart = 28 + strings.size * 4
        val stylesStart = if (styles != null) stringsStart + data.size() else 0
        val size = stringsStart + data.size() + (styles?.size ?: 0)
        chunkHeader(out, 0x0001, 28, size)
        putU32(out, strings.size)
        putU32(out, if (styles != null) 1 else 0) // styleCount
        putU32(out, if (utf8) 0x100 else 0) // flags: UTF8_FLAG
        putU32(out, stringsStart)
        putU32(out, stylesStart)
        for (off in offsets) putU32(out, off)
        out.write(data.toByteArray())
        if (styles != null) out.write(styles)
        return out.toByteArray()
    }

    /** Table with only a global pool and no packages: enough for
     *  pool rebuilds, which work on pool indexes directly. */
    private fun poolOnlyArsc(strings: List<String>, utf8: Boolean): ByteArray {
        val pool = stringPoolChunk(strings, utf8)
        val table = ByteArrayOutputStream()
        chunkHeader(table, 0x0002, 12, 12 + pool.size)
        putU32(table, 0) // packageCount
        table.write(pool)
        return table.toByteArray()
    }

    private fun u16(bytes: ByteArray, pos: Int): Int {
        return (bytes[pos].toInt() and 0xFF) or
            ((bytes[pos + 1].toInt() and 0xFF) shl 8)
    }

    private fun u32(bytes: ByteArray, pos: Int): Long {
        return (bytes[pos].toLong() and 0xFF) or
            ((bytes[pos + 1].toLong() and 0xFF) shl 8) or
            ((bytes[pos + 2].toLong() and 0xFF) shl 16) or
            ((bytes[pos + 3].toLong() and 0xFF) shl 24)
    }

    private var tmpCounter = 0

    private fun poolValues(bytes: ByteArray, poolStart: Int): List<String> {
        // Read the rebuilt pool back through the real parser by
        // wrapping it in a pool-only table.
        val table = ByteArrayOutputStream()
        val pool = bytes.copyOfRange(poolStart, bytes.size)
        chunkHeader(table, 0x0002, 12, 12 + pool.size)
        putU32(table, 0)
        table.write(pool)
        val file = tempFolder.newFile("rebuilt-${tmpCounter++}.arsc")
        file.writeBytes(table.toByteArray())
        ArscFile.open(file).use { arsc ->
            return (0 until arsc.stringPoolCount).map { arsc.poolStringInfo(it).value }
        }
    }

    @Test
    fun rebuildUtf8_longerMiddleString() {
        val original = poolOnlyArsc(listOf("hello", "world", "foo"), true)
        val rebuilt = rebuildPoolString(original, 12, 1, "worldwide!")
        // File header size follows the new file size.
        assertEquals(rebuilt.size.toLong(), u32(rebuilt, 4))
        assertEquals("worldwide!", poolValues(rebuilt, 12)[1])
        assertEquals(listOf("hello", "worldwide!", "foo"), poolValues(rebuilt, 12))
        // The pool chunk grew by the payload delta plus one NUL of
        // 4-byte padding: "world" (1+1+5+1 = 8 bytes) became
        // "worldwide!" (1+1+10+1 = 13), so the data went 22 -> 27
        // bytes and is padded to 28.
        assertEquals(original.size + 6, rebuilt.size)
        // The rebuilt chunk is 4-byte aligned, as aapt2 requires.
        assertEquals(0, u32(rebuilt, 12 + 4).toInt() % 4)
        // The later string moved by the same delta: its length
        // prefix sits 5 bytes further on.
        val beforePos = ArscFile.open(tempFile(original)).use { it.poolStringInfo(2).dataPos }
        val afterPos = ArscFile.open(tempFile(rebuilt)).use { it.poolStringInfo(2).dataPos }
        assertEquals(beforePos + 5, afterPos)
    }

    private fun tempFile(bytes: ByteArray): File {
        val file = tempFolder.newFile("t-${tmpCounter++}.arsc")
        file.writeBytes(bytes)
        return file
    }

    @Test
    fun rebuildUtf8_lengthWidthCrossing() {
        // "hi" uses 1-byte lengths; a 200-char value needs 2-byte
        // lengths. The rebuild must switch widths and stay readable.
        val original = poolOnlyArsc(listOf("hi", "tail"), true)
        val long = "a".repeat(200)
        val rebuilt = rebuildPoolString(original, 12, 0, long)
        assertEquals(listOf(long, "tail"), poolValues(rebuilt, 12))
        // The new data is already a multiple of 4, so no padding
        // is added and the chunk stays aligned.
        assertEquals(0, u32(rebuilt, 12 + 4).toInt() % 4)
        ArscFile.open(tempFile(rebuilt)).use { arsc ->
            val info = arsc.poolStringInfo(0)
            assertEquals(2, info.firstLengthWidth)
            assertEquals(2, info.secondLengthWidth)
            assertEquals(200, info.oldCharLength)
            assertEquals(200, info.oldByteLength)
        }
    }

    @Test
    fun rebuildUtf16_longerString() {
        val original = poolOnlyArsc(listOf("你好", "a"), false)
        val rebuilt = rebuildPoolString(original, 12, 1, "abcde")
        assertEquals(listOf("你好", "abcde"), poolValues(rebuilt, 12))
        // Shortening through the rebuild path also works.
        val shorter = rebuildPoolString(rebuilt, 12, 0, "你")
        assertEquals(listOf("你", "abcde"), poolValues(shorter, 12))
    }

    @Test
    fun rebuildUtf8_nulCjkEmoji() {
        val original = poolOnlyArsc(listOf("hello"), true)
        val value = "a\u0000你好\uD83D\uDE00"
        val rebuilt = rebuildPoolString(original, 12, 0, value)
        assertEquals(listOf(value), poolValues(rebuilt, 12))
    }

    @Test
    fun rebuildKeepsTrailingBytes() {
        val pool = stringPoolChunk(listOf("hello", "world"), true)
        val table = ByteArrayOutputStream()
        val trailing = byteArrayOf(9, 8, 7, 6, 5, 4, 3, 2, 1, 0, 0x7F, 0x01)
        val dummy = ByteArrayOutputStream()
        chunkHeader(dummy, 0x9999, 8, 8 + trailing.size)
        dummy.write(trailing)
        chunkHeader(table, 0x0002, 12, 12 + pool.size + dummy.size())
        putU32(table, 0)
        table.write(pool)
        table.write(dummy.toByteArray())
        val original = table.toByteArray()
        val rebuilt = rebuildPoolString(original, 12, 0, "hello world!")
        // The dummy chunk after the pool is byte-identical, just
        // shifted by the pool's growth.
        val poolSizeBefore = u32(original, 12 + 4).toInt()
        val poolSizeAfter = u32(rebuilt, 12 + 4).toInt()
        val delta = poolSizeAfter - poolSizeBefore
        val dummyBefore = original.copyOfRange(12 + poolSizeBefore, original.size)
        val dummyAfter = rebuilt.copyOfRange(12 + poolSizeAfter, rebuilt.size)
        assertArrayEquals(dummyBefore, dummyAfter)
        assertEquals(delta, rebuilt.size - original.size)
        // The table still parses: the dummy chunk is skipped.
        ArscFile.open(tempFile(rebuilt)).use { arsc ->
            assertEquals("hello world!", arsc.poolStringInfo(0).value)
            assertEquals("world", arsc.poolStringInfo(1).value)
        }
    }

    @Test
    fun rebuildPreservesStyles() {
        // Styles are opaque to the parser; the rebuild must carry
        // the blob verbatim and move stylesStart with the data.
        val styles = ByteArray(16) { (it * 7).toByte() }
        val pool = stringPoolChunk(listOf("hello", "world"), true, styles)
        val original = poolOnlyArsc(listOf("hello", "world"), true)
        val table = ByteArrayOutputStream()
        chunkHeader(table, 0x0002, 12, 12 + pool.size)
        putU32(table, 0)
        table.write(pool)
        val styled = table.toByteArray()
        val rebuilt = rebuildPoolString(styled, 12, 0, "hello world, longer")
        val poolSizeAfter = u32(rebuilt, 12 + 4).toInt()
        val stylesStartAfter = u32(rebuilt, 12 + 24).toInt()
        val blobAfter = rebuilt.copyOfRange(
            12 + stylesStartAfter, 12 + poolSizeAfter
        )
        assertArrayEquals(styles, blobAfter)
        assertEquals(listOf("hello world, longer", "world"), poolValues(rebuilt, 12))
        // "hello" (8 bytes) became "hello world, longer" (22 bytes),
        // so the data went 16 -> 30 bytes and is padded to 32.
        assertEquals(original.size + 16, rebuilt.size - styles.size)
        // Chunk and stylesStart stay 4-byte aligned, as aapt2 needs.
        assertEquals(0, poolSizeAfter % 4)
        assertEquals(0, stylesStartAfter % 4)
    }

    @Test
    fun rebuildTooLongExtreme() {
        val original = poolOnlyArsc(listOf("hello"), true)
        var threw = false
        try {
            // 40000 chars cannot fit in a 2-byte UTF-8 pool length
            // (max 32767): the rebuild must refuse, not corrupt.
            rebuildPoolString(original, 12, 0, "a".repeat(40000))
        } catch (e: PoolRebuildException) {
            threw = true
        }
        assertTrue("40000 chars must not fit a UTF-8 pool", threw)
    }

    @Test
    fun rebuildRejectsBadInput() {
        val original = poolOnlyArsc(listOf("hello", "world"), true)
        // Index out of range.
        var threw = false
        try {
            rebuildPoolString(original, 12, 2, "x")
        } catch (e: PoolRebuildException) {
            threw = true
        }
        assertTrue("index out of range must be rejected", threw)
        // Not a pool chunk at the given offset.
        threw = false
        try {
            rebuildPoolString(original, 0, 0, "x")
        } catch (e: PoolRebuildException) {
            threw = true
        }
        assertTrue("wrong chunk type must be rejected", threw)
        // Header size field lying about the file size.
        val lying = original.copyOf()
        lying[4] = 1
        threw = false
        try {
            rebuildPoolString(lying, 12, 0, "hello!")
        } catch (e: PoolRebuildException) {
            threw = true
        }
        assertTrue("mismatched header size must be rejected", threw)
        // Truncated file.
        threw = false
        try {
            rebuildPoolString(original.copyOfRange(0, 20), 12, 0, "hello!")
        } catch (e: PoolRebuildException) {
            threw = true
        }
        assertTrue("truncated file must be rejected", threw)
    }

    // ---- synthetic manifest (same shapes as ManifestEditorTest) ----

    private data class Attr(val ns: Int, val name: Int, val type: Int, val data: Int)

    private fun startElement(out: ByteArrayOutputStream, name: Int, attrs: List<Attr>) {
        val size = 36 + attrs.size * 20
        chunkHeader(out, 0x0102, 16, size)
        putU32(out, 0)
        putU32(out, 0xFFFFFFFF.toInt())
        putU32(out, 0xFFFFFFFF.toInt())
        putU32(out, name)
        putU16(out, 20)
        putU16(out, 20)
        putU16(out, attrs.size)
        putU16(out, 0)
        putU16(out, 0)
        putU16(out, 0)
        for (attr in attrs) {
            putU32(out, attr.ns)
            putU32(out, attr.name)
            putU32(out, 0xFFFFFFFF.toInt())
            putU16(out, 8)
            putU8(out, 0)
            putU8(out, attr.type)
            putU32(out, attr.data)
        }
    }

    private fun endElement(out: ByteArrayOutputStream, name: Int) {
        chunkHeader(out, 0x0103, 16, 24)
        putU32(out, 0)
        putU32(out, 0xFFFFFFFF.toInt())
        putU32(out, 0xFFFFFFFF.toInt())
        putU32(out, name)
    }

    private fun startNamespace(out: ByteArrayOutputStream, prefix: Int, uri: Int) {
        chunkHeader(out, 0x0100, 16, 24)
        putU32(out, 0)
        putU32(out, 0xFFFFFFFF.toInt())
        putU32(out, prefix)
        putU32(out, uri)
    }

    private fun endNamespace(out: ByteArrayOutputStream, prefix: Int, uri: Int) {
        chunkHeader(out, 0x0101, 16, 24)
        putU32(out, 0)
        putU32(out, 0xFFFFFFFF.toInt())
        putU32(out, prefix)
        putU32(out, uri)
    }

    private fun strAttr(name: Int, valueIndex: Int, ns: Int = 0): Attr {
        return Attr(ns, name, 0x03, valueIndex)
    }

    private val manifestStrings = listOf(
        "http://schemas.android.com/apk/res/android",
        "android",
        "manifest",
        "package",
        "com.example.test",
        "versionName",
        "1.2.3",
        "application",
        "label",
        "Test App"
    )

    private fun buildManifest(utf8: Boolean): ByteArray {
        val body = ByteArrayOutputStream()
        body.write(stringPoolChunk(manifestStrings, utf8))
        startNamespace(body, 1, 0)
        startElement(
            body, 2, listOf(
                Attr(-1, 3, 0x03, 4),
                strAttr(5, 6)
            )
        )
        startElement(body, 7, listOf(strAttr(8, 9)))
        endElement(body, 7)
        endElement(body, 2)
        endNamespace(body, 1, 0)
        val out = ByteArrayOutputStream()
        val total = 8 + body.size()
        chunkHeader(out, 0x0003, 8, total)
        out.write(body.toByteArray())
        return out.toByteArray()
    }

    @Test
    fun rebuildManifest_longerLabel() {
        val original = buildManifest(utf8 = true)
        val rebuilt = rebuildPoolString(original, 8, 9, "Test Application Plus")
        assertEquals(rebuilt.size.toLong(), u32(rebuilt, 4))
        val data = ManifestFile.parse(rebuilt).data
        assertEquals("Test Application Plus", data.basic.appLabel)
        // Everything else in the manifest is untouched.
        assertEquals("com.example.test", data.basic.packageName)
        assertEquals("1.2.3", data.basic.versionName)
        assertEquals("Test Application Plus", ManifestFile.parse(rebuilt).let {
            it.poolStringInfo(9).value
        })
    }

    @Test
    fun rebuildManifestUtf16_longerLabel() {
        val original = buildManifest(utf8 = false)
        val rebuilt = rebuildPoolString(original, 8, 6, "1.2.3.4.5")
        val data = ManifestFile.parse(rebuilt).data
        assertEquals("1.2.3.4.5", data.basic.versionName)
        assertEquals("com.example.test", data.basic.packageName)
        assertEquals("Test App", data.basic.appLabel)
    }

    @Test
    fun rebuildManifest_poolChunkStartExposed() {
        val parsed = ManifestFile.parse(buildManifest(utf8 = true))
        assertEquals(8, parsed.poolChunkStart)
        val file = tempFolder.newFile("t.arsc")
        file.writeBytes(poolOnlyArsc(listOf("hello"), true))
        ArscFile.open(file).use { arsc ->
            assertEquals(12, arsc.poolChunkStart)
        }
    }

    // ---- appendPoolStrings (v0.1.24) ----

    @Test
    fun appendNewStringsUtf8() {
        val original = poolOnlyArsc(listOf("hello", "world", "foo"), true)
        val (rebuilt, indices) = appendPoolStrings(original, 12, listOf("bar", "world"))
        assertEquals(listOf(3, 1), indices)
        assertEquals(listOf("hello", "world", "foo", "bar"), poolValues(rebuilt, 12))
        assertEquals(0, rebuilt.size % 4)
    }

    @Test
    fun appendNewStringsUtf16() {
        val original = poolOnlyArsc(listOf("hello", "world"), false)
        val (rebuilt, indices) = appendPoolStrings(original, 12, listOf("world", "new"))
        assertEquals(listOf(1, 2), indices)
        assertEquals(listOf("hello", "world", "new"), poolValues(rebuilt, 12))
        assertEquals(0, rebuilt.size % 4)
    }

    @Test
    fun appendAllExistingReturnsSameBytes() {
        val original = poolOnlyArsc(listOf("hello", "world"), true)
        val (rebuilt, indices) = appendPoolStrings(original, 12, listOf("world", "hello"))
        assertArrayEquals(original, rebuilt)
        assertEquals(listOf(1, 0), indices)
    }

    @Test
    fun appendEmptyReturnsSameBytes() {
        val original = poolOnlyArsc(listOf("hello"), false)
        val (rebuilt, indices) = appendPoolStrings(original, 12, emptyList())
        assertArrayEquals(original, rebuilt)
        assertTrue(indices.isEmpty())
    }

    // v0.1.96: a 2-byte UTF-8 length whose second byte is the last
    // byte of the file must fail as PoolRebuildException, not as a
    // raw ArrayIndexOutOfBoundsException from the length reader.
    @Test
    fun rebuildPool_eofLength_throwsPoolRebuildException() {
        val out = ByteArrayOutputStream()
        putU16(out, 0x0002); putU16(out, 8); putU32(out, 42)
        // Pool chunk at 8, size 34 (ends at 42 == file size).
        putU16(out, 0x0001); putU16(out, 28); putU32(out, 34)
        putU32(out, 1); putU32(out, 0); putU32(out, 0x100)
        putU32(out, 32); putU32(out, 0)
        putU32(out, 0) // offsets[0] -> data at 8+32 = 40
        putU8(out, 0x00) // charLen 0, 1 byte
        putU8(out, 0x80) // byteLen high bit set -> second byte is at 42, past EOF
        assertThrows(PoolRebuildException::class.java) {
            rebuildPoolString(out.toByteArray(), 8, 0, "x")
        }
    }

}

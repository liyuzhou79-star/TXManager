package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.ByteArrayOutputStream
import java.io.File

class ArscParserTest {

    @get:Rule
    val tempFolder = TemporaryFolder()

    // ---- little-endian writers for the synthetic table ----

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

    /** One string pool chunk (UTF-8 when [utf8] is true, UTF-16 otherwise). */
    private fun stringPoolChunk(strings: List<String>, utf8: Boolean): ByteArray {
        val out = ByteArrayOutputStream()
        val data = ByteArrayOutputStream()
        val offsets = ArrayList<Int>()
        var dataOff = 0
        for (s in strings) {
            offsets.add(dataOff)
            if (utf8) {
                val bytes = s.toByteArray(Charsets.UTF_8)
                val utf16Len = s.length
                putU8(data, utf16Len)
                putU8(data, bytes.size)
                data.write(bytes)
                data.write(0)
                dataOff += 2 + bytes.size + 1
            } else {
                val bytes = s.toByteArray(Charsets.UTF_16LE)
                putU16(data, s.length)
                data.write(bytes)
                putU16(data, 0)
                dataOff += 2 + bytes.size + 2
            }
        }
        val stringsStart = 28 + strings.size * 4
        val size = stringsStart + data.size()
        chunkHeader(out, 0x0001, 28, size)
        putU32(out, strings.size)
        putU32(out, 0) // styleCount
        putU32(out, if (utf8) 0x100 else 0) // flags: UTF8_FLAG
        putU32(out, stringsStart)
        putU32(out, 0) // stylesStart
        for (off in offsets) putU32(out, stringsStart + off)
        out.write(data.toByteArray())
        return out.toByteArray()
    }

    /** One type chunk: [entries] are (keyIndex, dataType, data) triples. */
    private fun typeChunk(typeId: Int, entries: List<Triple<Int, Int, Int>>): ByteArray {
        val out = ByteArrayOutputStream()
        val entryCount = entries.size
        val entriesStart = 20 + 64 // header (20) + config (64)
        val tableSize = entryCount * 4
        val entriesSize = entryCount * 16
        val size = entriesStart + tableSize + entriesSize
        chunkHeader(out, 0x0201, 20, size)
        putU8(out, typeId)
        putU8(out, 0) // flags
        putU16(out, 0) // reserved
        putU32(out, entryCount)
        putU32(out, entriesStart)
        repeat(64) { out.write(0) } // config, all zeros
        for (i in entries.indices) putU32(out, tableSize + i * 16)
        for ((keyIndex, dataType, data) in entries) {
            putU16(out, 8) // entry size
            putU16(out, 0) // entry flags: simple
            putU32(out, keyIndex)
            putU16(out, 8) // value size
            putU8(out, 0) // res0
            putU8(out, dataType)
            putU32(out, data)
        }
        return out.toByteArray()
    }

    private fun typeSpecChunk(typeId: Int, entryCount: Int): ByteArray {
        val out = ByteArrayOutputStream()
        chunkHeader(out, 0x0202, 16, 16 + entryCount * 4)
        putU8(out, typeId)
        putU8(out, 0)
        putU16(out, 0)
        putU32(out, entryCount)
        repeat(entryCount) { putU32(out, 0) }
        return out.toByteArray()
    }

    /** Full synthetic table: global pool ["hello","world","app_name"],
     *  one package com.example.test (id 0x7f) with types "string" and
     *  "drawable"; string entries app_name->hello, title->world, plus
     *  one int entry that must not be listed as a string. */
    private fun syntheticArsc(): ByteArray {
        val globalPool = stringPoolChunk(listOf("hello", "world", "app_name"), utf8 = true)
        val typePool = stringPoolChunk(listOf("string", "drawable"), utf8 = true)
        val keyPool = stringPoolChunk(listOf("app_name", "title"), utf8 = true)
        val spec = typeSpecChunk(1, 2)
        val stringType = typeChunk(
            1,
            listOf(Triple(0, 0x03, 0), Triple(1, 0x03, 1))
        )
        val drawableType = typeChunk(2, listOf(Triple(0, 0x10, 42)))
        val pkgBodySize = 288 + typePool.size + keyPool.size +
            spec.size + stringType.size + drawableType.size
        val pkg = ByteArrayOutputStream()
        chunkHeader(pkg, 0x0200, 288, pkgBodySize)
        putU32(pkg, 0x7f)
        val nameBytes = "com.example.test".toByteArray(Charsets.UTF_16LE)
        pkg.write(nameBytes)
        repeat(256 - nameBytes.size) { pkg.write(0) }
        putU32(pkg, 288) // typeStrings offset
        putU32(pkg, 0) // lastPublicType
        putU32(pkg, 288 + typePool.size) // keyStrings offset
        putU32(pkg, 0) // lastPublicKey
        putU32(pkg, 0) // typeIdOffset
        pkg.write(typePool)
        pkg.write(keyPool)
        pkg.write(spec)
        pkg.write(stringType)
        pkg.write(drawableType)
        val pkgBytes = pkg.toByteArray()

        val table = ByteArrayOutputStream()
        val totalSize = 12 + globalPool.size + pkgBytes.size
        chunkHeader(table, 0x0002, 12, totalSize)
        putU32(table, 1) // packageCount
        table.write(globalPool)
        table.write(pkgBytes)
        return table.toByteArray()
    }

    /** Table with only a UTF-16 global pool and no packages. */
    private fun utf16OnlyArsc(): ByteArray {
        val pool = stringPoolChunk(listOf("你好", "a"), utf8 = false)
        val table = ByteArrayOutputStream()
        chunkHeader(table, 0x0002, 12, 12 + pool.size)
        putU32(table, 0)
        table.write(pool)
        return table.toByteArray()
    }

    private fun writeArsc(bytes: ByteArray): File {
        val file = tempFolder.newFile("test.arsc")
        file.writeBytes(bytes)
        return file
    }

    @Test
    fun parseSynthetic_packageAndCounts() {
        ArscFile.open(writeArsc(syntheticArsc())).use { arsc ->
            assertEquals(listOf(ArscPackageInfo(0x7f, "com.example.test")), arsc.packages)
            assertEquals(3, arsc.stringPoolCount)
            assertEquals(2, arsc.stringEntryCount)
        }
    }

    @Test
    fun parseSynthetic_groupsAndRows() {
        ArscFile.open(writeArsc(syntheticArsc())).use { arsc ->
            val groups = arsc.groups()
            assertEquals(2, groups.size)
            val stringGroup = groups[0]
            assertEquals("string", stringGroup.name)
            assertTrue(!stringGroup.isOther)
            assertEquals(
                listOf(
                    ArscStringRow("app_name", "hello"),
                    ArscStringRow("title", "world")
                ),
                arsc.entriesInGroup(stringGroup, 0, 100)
            )
            // The pool string no entry points at lands in its own group.
            val otherGroup = groups[1]
            assertTrue(otherGroup.isOther)
            assertEquals(
                listOf(ArscStringRow(null, "app_name")),
                arsc.entriesInGroup(otherGroup, 0, 100)
            )
        }
    }

    @Test
    fun parseSynthetic_paging() {
        ArscFile.open(writeArsc(syntheticArsc())).use { arsc ->
            val group = arsc.groups()[0]
            assertEquals(
                listOf(ArscStringRow("title", "world")),
                arsc.entriesInGroup(group, 1, 1)
            )
            assertEquals(emptyList<ArscStringRow>(), arsc.entriesInGroup(group, 5, 10))
            assertEquals(emptyList<ArscStringRow>(), arsc.entriesInGroup(group, 0, 0))
        }
    }

    @Test
    fun parseSynthetic_search() {
        ArscFile.open(writeArsc(syntheticArsc())).use { arsc ->
            assertEquals(2, arsc.searchEntries("app", 200).size)
            assertEquals(
                listOf(ArscStringRow("title", "world")),
                arsc.searchEntries("WORLD", 200)
            )
            assertEquals(emptyList<ArscStringRow>(), arsc.searchEntries("zzz", 200))
        }
    }

    @Test
    fun parseUtf16Pool() {
        ArscFile.open(writeArsc(utf16OnlyArsc())).use { arsc ->
            assertEquals(2, arsc.stringPoolCount)
            assertEquals(0, arsc.stringEntryCount)
            assertTrue(arsc.packages.isEmpty())
            val groups = arsc.groups()
            assertEquals(1, groups.size)
            assertTrue(groups[0].isOther)
            assertEquals(
                listOf(ArscStringRow(null, "你好"), ArscStringRow(null, "a")),
                arsc.entriesInGroup(groups[0], 0, 100)
            )
        }
    }

    @Test(expected = ArscParseException::class)
    fun open_wrongTopType_throws() {
        val bytes = syntheticArsc()
        bytes[0] = 0x01 // top chunk type 0x0001 instead of 0x0002
        ArscFile.open(writeArsc(bytes))
    }

    @Test(expected = ArscParseException::class)
    fun open_truncated_throws() {
        ArscFile.open(writeArsc(byteArrayOf(0x02, 0x00, 0x0C, 0x00, 0x10)))
    }

    @Test(expected = ArscParseException::class)
    fun open_noStringPool_throws() {
        // Top header only, claiming a size that ends right after it.
        val out = ByteArrayOutputStream()
        chunkHeader(out, 0x0002, 12, 12)
        putU32(out, 0)
        ArscFile.open(writeArsc(out.toByteArray()))
    }
}

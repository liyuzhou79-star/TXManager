package com.tuxunmanager.android

import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Assume.assumeTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.ByteArrayOutputStream
import java.io.File
import java.util.zip.ZipFile

class ArscEditorTest {

    @get:Rule
    val tempFolder = TemporaryFolder()

    // ---- little-endian writers (same shapes as ArscParserTest) ----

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
     *  area (stringsStart), the real AOSP format. */
    private fun stringPoolChunk(strings: List<String>, utf8: Boolean): ByteArray {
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
        val size = stringsStart + data.size()
        chunkHeader(out, 0x0001, 28, size)
        putU32(out, strings.size)
        putU32(out, 0) // styleCount
        putU32(out, if (utf8) 0x100 else 0) // flags: UTF8_FLAG
        putU32(out, stringsStart)
        putU32(out, 0) // stylesStart
        for (off in offsets) putU32(out, off)
        out.write(data.toByteArray())
        return out.toByteArray()
    }

    /** Table with only a global pool and no packages: enough for
     *  pool editing, which works on pool indexes directly. */
    private fun poolOnlyArsc(strings: List<String>, utf8: Boolean): ByteArray {
        val pool = stringPoolChunk(strings, utf8)
        val table = ByteArrayOutputStream()
        chunkHeader(table, 0x0002, 12, 12 + pool.size)
        putU32(table, 0) // packageCount
        table.write(pool)
        return table.toByteArray()
    }

    private fun writeArsc(bytes: ByteArray, name: String = "test.arsc"): File {
        val file = tempFolder.newFile(name)
        file.writeBytes(bytes)
        return file
    }

    private fun readValue(file: File, index: Int): String {
        ArscFile.open(file).use { arsc ->
            return arsc.poolStringInfo(index).value
        }
    }

    @Test
    fun encodeMutf8_asciiNulAndCjk() {
        assertArrayEquals(
            byteArrayOf(0x61, 0xC0.toByte(), 0x80.toByte(), 0x62),
            arscEncodeMutf8("a\u0000b")
        )
        assertArrayEquals("你好".toByteArray(Charsets.UTF_8), arscEncodeMutf8("你好"))
        // One emoji is two UTF-16 surrogates: two 3-byte sequences,
        // never one 4-byte sequence.
        assertEquals(6, arscEncodeMutf8("\uD83D\uDE00").size)
        assertEquals(3, arscEncodedByteLength("你", true))
        assertEquals(4, arscEncodedByteLength("你好", false))
    }

    @Test
    fun editUtf8_shorterAndSameLength() {
        val file = writeArsc(poolOnlyArsc(listOf("hello", "world"), true))
        ArscFile.open(file).use { arsc ->
            editArscPoolString(file, arsc.poolStringInfo(0), "hi")
        }
        assertEquals("hi", readValue(file, 0))
        assertEquals("world", readValue(file, 1))
        ArscFile.open(file).use { arsc ->
            editArscPoolString(file, arsc.poolStringInfo(1), "WORLD")
        }
        assertEquals("WORLD", readValue(file, 1))
    }

    @Test
    fun editUtf8_longerRebuildsPool() {
        // v0.1.14: a longer value rebuilds the pool instead of being
        // rejected. "hello" (5 bytes) becomes "hello!" (6 bytes).
        val file = writeArsc(poolOnlyArsc(listOf("hello", "world"), true))
        val beforeSize = file.length()
        ArscFile.open(file).use { arsc ->
            editArscPoolString(file, arsc.poolStringInfo(0), "hello!")
        }
        assertEquals("hello!", readValue(file, 0))
        assertEquals("world", readValue(file, 1))
        assertTrue("rebuilt file must be longer", file.length() > beforeSize)
    }

    @Test
    fun editUtf8_absurdlyLongStillRejected() {
        // Only a value the length fields cannot express at all is
        // still rejected: 40000 chars tops out the 2-byte UTF-8
        // pool length (max 32767). The file is left untouched.
        val file = writeArsc(poolOnlyArsc(listOf("hello", "world"), true))
        val before = file.readBytes()
        var threw = false
        try {
            ArscFile.open(file).use { arsc ->
                editArscPoolString(file, arsc.poolStringInfo(0), "a".repeat(40000))
            }
        } catch (e: ArscEditTooLongException) {
            threw = true
        }
        assertTrue("40000 chars must be rejected", threw)
        assertArrayEquals("file must not change on rejection", before, file.readBytes())
        assertEquals("hello", readValue(file, 0))
    }

    @Test
    fun editUtf8_longStringTwoByteLength() {
        val long = "a".repeat(200)
        val file = writeArsc(poolOnlyArsc(listOf(long), true))
        // The 200-byte value uses two-byte length fields; shortening
        // to 150 must rewrite them in the same width and read back.
        ArscFile.open(file).use { arsc ->
            val info = arsc.poolStringInfo(0)
            assertEquals(2, info.firstLengthWidth)
            assertEquals(2, info.secondLengthWidth)
            editArscPoolString(file, info, "a".repeat(150))
        }
        assertEquals("a".repeat(150), readValue(file, 0))
        // v0.1.14: growing back past the old slot rebuilds the pool.
        ArscFile.open(file).use { arsc ->
            editArscPoolString(file, arsc.poolStringInfo(0), "a".repeat(201))
        }
        assertEquals("a".repeat(201), readValue(file, 0))
    }

    @Test
    fun editUtf16_shorterAndLonger() {
        val file = writeArsc(poolOnlyArsc(listOf("你好", "a"), false))
        ArscFile.open(file).use { arsc ->
            editArscPoolString(file, arsc.poolStringInfo(0), "你")
        }
        assertEquals("你", readValue(file, 0))
        assertEquals("a", readValue(file, 1))
        // v0.1.14: 2 chars in a 1-char UTF-16 slot rebuilds the pool.
        ArscFile.open(file).use { arsc ->
            editArscPoolString(file, arsc.poolStringInfo(1), "ab")
        }
        assertEquals("ab", readValue(file, 1))
        assertEquals("你", readValue(file, 0))
    }

    @Test
    fun editUtf8_nulInsideValue() {
        val file = writeArsc(poolOnlyArsc(listOf("hello"), true))
        ArscFile.open(file).use { arsc ->
            editArscPoolString(file, arsc.poolStringInfo(0), "a\u0000b")
        }
        assertEquals("a\u0000b", readValue(file, 0))
    }

    @Test
    fun backupAndRestore() {
        val file = writeArsc(poolOnlyArsc(listOf("hello"), true))
        val original = file.readBytes()
        assertFalse("no backup before the first edit", arscBackupFile(file).exists())
        backupArscFile(file)
        assertArrayEquals(original, arscBackupFile(file).readBytes())
        ArscFile.open(file).use { arsc ->
            editArscPoolString(file, arsc.poolStringInfo(0), "hi")
        }
        assertEquals("hi", readValue(file, 0))
        // A second backup keeps the first one: it still holds the
        // pre-edit original, so restore undoes every edit.
        backupArscFile(file)
        assertArrayEquals(original, arscBackupFile(file).readBytes())
        assertTrue(restoreArscBackup(file))
        assertArrayEquals(original, file.readBytes())
        assertEquals("hello", readValue(file, 0))
        assertFalse(restoreArscBackup(tempFolder.newFile("nobackup.arsc")))
    }

    // ---- real-table regression test (same lookup as ArscParserTest) ----

    private fun findSelfApk(): File? {
        val prop = System.getProperty("txmanager.selfApk", "")
        if (prop.isNotEmpty()) {
            val f = File(prop)
            if (f.isFile) return f
        }
        val dirs = listOf(
            File("../../release-staging"),
            File("../../../release-staging"),
            File(
                (System.getenv("HOME") ?: System.getProperty("user.home")) +
                    "/workspace/manager-project/release-staging"
            )
        )
        val apks = dirs.filter { it.isDirectory }
            .flatMap { dir -> dir.listFiles()?.toList().orEmpty() }
            .filter { it.isFile && it.name.startsWith("TXManager-v") && it.name.endsWith(".apk") }
        if (apks.isEmpty()) return null
        fun versionKey(name: String): String {
            val v = name.removePrefix("TXManager-v").removeSuffix(".apk")
            return v.split(".", "-")
                .joinToString(".") { (it.toIntOrNull() ?: 0).toString().padStart(6, '0') }
        }
        return apks.maxByOrNull { versionKey(it.name) }
    }

    @Test
    fun editRealSelfApkResources() {
        val apk = findSelfApk()
        assumeTrue("self APK not present (local-only regression test)", apk != null)
        val arscFile = tempFolder.newFile("resources.arsc")
        ZipFile(apk).use { zip ->
            val entry = zip.getEntry("resources.arsc")
            assertNotNull("APK has no resources.arsc", entry)
            zip.getInputStream(entry).use { input ->
                arscFile.outputStream().use { out -> input.copyTo(out) }
            }
        }
        val index = ArscFile.open(arscFile).use { arsc ->
            val hit = arsc.searchEntries("TX管理器", 200)
                .firstOrNull { it.value == "TX管理器" }
            assertNotNull("app name TX管理器 not found in real arsc", hit)
            hit!!.valueIndex
        }
        backupArscFile(arscFile)
        assertTrue("backup must exist after backup", arscBackupFile(arscFile).exists())
        ArscFile.open(arscFile).use { arsc ->
            editArscPoolString(arscFile, arsc.poolStringInfo(index), "TX管理")
        }
        assertEquals("TX管理", readValue(arscFile, index))
        assertTrue("edited file must still parse as a table", ArscFile.open(arscFile).use {
            it.stringPoolCount > 0 && it.packages.any { p -> p.name == "com.tuxunmanager.android" }
        })
        assertTrue(restoreArscBackup(arscFile))
        assertEquals("TX管理器", readValue(arscFile, index))
    }

    @Test
    fun editRealSelfApkResourcesLonger() {
        // v0.1.14: the app name grows longer than its slot. The
        // rebuilt table must re-parse fully, with every other pool
        // string byte-identical to before.
        val apk = findSelfApk()
        assumeTrue("self APK not present (local-only regression test)", apk != null)
        val arscFile = tempFolder.newFile("resources-long.arsc")
        ZipFile(apk).use { zip ->
            val entry = zip.getEntry("resources.arsc")
            assertNotNull("APK has no resources.arsc", entry)
            zip.getInputStream(entry).use { input ->
                arscFile.outputStream().use { out -> input.copyTo(out) }
            }
        }
        val index = ArscFile.open(arscFile).use { arsc ->
            val hit = arsc.searchEntries("TX管理器", 200)
                .firstOrNull { it.value == "TX管理器" }
            assertNotNull("app name TX管理器 not found in real arsc", hit)
            hit!!.valueIndex
        }
        val beforeValues = ArscFile.open(arscFile).use { arsc ->
            (0 until arsc.stringPoolCount).map { arsc.poolStringInfo(it).value }
        }
        val beforeSize = arscFile.length()
        val longer = "TX管理器加长版"
        backupArscFile(arscFile)
        ArscFile.open(arscFile).use { arsc ->
            editArscPoolString(arscFile, arsc.poolStringInfo(index), longer)
        }
        assertEquals(longer, readValue(arscFile, index))
        assertTrue("rebuilt file must be longer", arscFile.length() > beforeSize)
        val afterValues = ArscFile.open(arscFile).use { arsc ->
            assertEquals(
                "pool count must not change",
                beforeValues.size, arsc.stringPoolCount
            )
            assertTrue(
                "rebuilt file must still parse as a table",
                arsc.packages.any { p -> p.name == "com.tuxunmanager.android" }
            )
            assertTrue(
                "edited value must be searchable",
                arsc.searchEntries("加长版", 200).any { it.value == longer }
            )
            (0 until arsc.stringPoolCount).map { arsc.poolStringInfo(it).value }
        }
        for (i in beforeValues.indices) {
            if (i == index) continue
            assertEquals("pool string #$i must be unchanged", beforeValues[i], afterValues[i])
        }
        assertEquals(longer, afterValues[index])
        assertTrue(restoreArscBackup(arscFile))
        val restoredValues = ArscFile.open(arscFile).use { arsc ->
            (0 until arsc.stringPoolCount).map { arsc.poolStringInfo(it).value }
        }
        assertEquals(beforeValues, restoredValues)
    }
}

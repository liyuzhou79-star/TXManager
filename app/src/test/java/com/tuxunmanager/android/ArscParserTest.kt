package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Assume.assumeTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.ByteArrayOutputStream
import java.io.File
import java.util.zip.ZipFile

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

    /** One string pool chunk (UTF-8 when [utf8] is true, UTF-16 otherwise).
     *  NOTE: the offsets in the table are relative to the string data
     *  area (stringsStart), which is the real AOSP format — verified
     *  against a real APK. (An earlier version of this builder wrote
     *  them relative to the chunk start instead, matching the old buggy
     *  parser; do not copy that.) */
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
        for (off in offsets) putU32(out, off)
        out.write(data.toByteArray())
        return out.toByteArray()
    }

    /** One type chunk: [entries] are (keyIndex, dataType, data) triples.
     *  Written in the real aapt/aapt2 layout: 20-byte type header +
     *  64-byte config (headerSize 84), then the entry-offsets array,
     *  then the entries. entriesStart points past the offsets array to
     *  the entry data, and offsets are relative to entriesStart. */
    private fun typeChunk(typeId: Int, entries: List<Triple<Int, Int, Int>>): ByteArray {
        val out = ByteArrayOutputStream()
        val entryCount = entries.size
        val entriesStart = 84 + entryCount * 4
        val entriesSize = entryCount * 16
        val size = entriesStart + entriesSize
        chunkHeader(out, 0x0201, 84, size)
        putU8(out, typeId)
        putU8(out, 0) // flags
        putU16(out, 0) // reserved
        putU32(out, entryCount)
        putU32(out, entriesStart)
        repeat(64) { out.write(0) } // config, all zeros
        for (i in entries.indices) putU32(out, i * 16)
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
                    ArscStringRow("app_name", "hello", 0),
                    ArscStringRow("title", "world", 1)
                ),
                arsc.entriesInGroup(stringGroup, 0, 100)
            )
            // The pool string no entry points at lands in its own group.
            val otherGroup = groups[1]
            assertTrue(otherGroup.isOther)
            assertEquals(
                listOf(ArscStringRow(null, "app_name", 2)),
                arsc.entriesInGroup(otherGroup, 0, 100)
            )
        }
    }

    @Test
    fun parseSynthetic_paging() {
        ArscFile.open(writeArsc(syntheticArsc())).use { arsc ->
            val group = arsc.groups()[0]
            assertEquals(
                listOf(ArscStringRow("title", "world", 1)),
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
                listOf(ArscStringRow("title", "world", 1)),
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
                listOf(ArscStringRow(null, "你好", 0), ArscStringRow(null, "a", 1)),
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

    // ---- real-table regression test (v0.1.6) ----

    /** The app's own APK, for the real-table regression test. Looks in
     *  the workspace release-staging dir (present on the dev machine,
     *  absent in CI — the test then skips) and picks the newest
     *  TXManager-v*.apk. A system property can point at one file. */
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

    /** Like [typeChunk], but a null entry means "no entry here"
     *  (offset 0xFFFFFFFF): the entry index still counts, so a
     *  later entry keeps its own index. */
    private fun typeChunkWithGaps(
        typeId: Int,
        entries: List<Triple<Int, Int, Int>?>
    ): ByteArray {
        val out = ByteArrayOutputStream()
        val entryCount = entries.size
        val present = entries.filterNotNull()
        val entriesStart = 84 + entryCount * 4
        val entriesSize = present.size * 16
        val size = entriesStart + entriesSize
        chunkHeader(out, 0x0201, 84, size)
        putU8(out, typeId)
        putU8(out, 0) // flags
        putU16(out, 0) // reserved
        putU32(out, entryCount)
        putU32(out, entriesStart)
        repeat(64) { out.write(0) } // config, all zeros
        var dataOff = 0
        for (entry in entries) {
            if (entry == null) {
                putU32(out, 0xFFFFFFFF.toInt())
            } else {
                putU32(out, dataOff)
                dataOff += 16
            }
        }
        for ((keyIndex, dataType, data) in present) {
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

    /** Table like [syntheticArsc], but the string type chunk has a
     *  gap at entry index 1: entry 0 -> "hello", entry 2 ->
     *  "world". The resource id follows the entry index, not the
     *  order of the entries that exist. */
    private fun gapsArsc(): ByteArray {
        val globalPool = stringPoolChunk(listOf("hello", "world", "app_name"), utf8 = true)
        val typePool = stringPoolChunk(listOf("string", "drawable"), utf8 = true)
        val keyPool = stringPoolChunk(listOf("app_name", "title"), utf8 = true)
        val spec = typeSpecChunk(1, 3)
        val stringType = typeChunkWithGaps(
            1,
            listOf(Triple(0, 0x03, 0), null, Triple(1, 0x03, 1))
        )
        val pkgBodySize = 288 + typePool.size + keyPool.size +
            spec.size + stringType.size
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
        val pkgBytes = pkg.toByteArray()

        val table = ByteArrayOutputStream()
        val totalSize = 12 + globalPool.size + pkgBytes.size
        chunkHeader(table, 0x0002, 12, totalSize)
        putU32(table, 1) // packageCount
        table.write(globalPool)
        table.write(pkgBytes)
        return table.toByteArray()
    }

    /** Table like [syntheticArsc], but the string type appears in
     *  two chunks (two configs): the first says app_name is
     *  "hello", the second says it is "world". The id lookup keeps
     *  the first config's value, like the (type, key) dedup. */
    private fun twoConfigArsc(): ByteArray {
        val globalPool = stringPoolChunk(listOf("hello", "world", "app_name"), utf8 = true)
        val typePool = stringPoolChunk(listOf("string", "drawable"), utf8 = true)
        val keyPool = stringPoolChunk(listOf("app_name", "title"), utf8 = true)
        val spec = typeSpecChunk(1, 2)
        val stringTypeFirst = typeChunk(
            1,
            listOf(Triple(0, 0x03, 0), Triple(1, 0x03, 1))
        )
        val stringTypeSecond = typeChunk(1, listOf(Triple(0, 0x03, 1)))
        val drawableType = typeChunk(2, listOf(Triple(0, 0x10, 42)))
        val pkgBodySize = 288 + typePool.size + keyPool.size +
            spec.size + stringTypeFirst.size + stringTypeSecond.size +
            drawableType.size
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
        pkg.write(stringTypeFirst)
        pkg.write(stringTypeSecond)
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

    @Test
    fun parseRealSelfApkResources() {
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
        ArscFile.open(arscFile).use { arsc ->
            assertTrue(
                "self package not found: ${arsc.packages}",
                arsc.packages.any { it.name == "com.tuxunmanager.android" }
            )
            assertTrue("string pool is empty", arsc.stringPoolCount > 0)
            val hits = arsc.searchEntries("TX管理器", 200)
            assertTrue(
                "app name TX管理器 not readable from real arsc",
                hits.any { it.value == "TX管理器" }
            )
        }
    }

    @Test
    fun resolveReference_synthetic() {
        ArscFile.open(writeArsc(syntheticArsc())).use { arsc ->
            // (package 0x7f, type 1 "string", entry 0) -> "hello".
            assertEquals("hello", arsc.resolveReference(0x7f010000))
            assertEquals("world", arsc.resolveReference(0x7f010001))
            // A non-string value (the drawable int entry) is not
            // in the table, and neither is an id that was never
            // defined: both read as "no value", not an error.
            assertNull(arsc.resolveReference(0x7f020000))
            assertNull(arsc.resolveReference(0x7f010099))
        }
    }

    @Test
    fun resolveReference_firstConfigWins() {
        ArscFile.open(writeArsc(twoConfigArsc())).use { arsc ->
            assertEquals("hello", arsc.resolveReference(0x7f010000))
            assertEquals("world", arsc.resolveReference(0x7f010001))
        }
    }

    @Test
    fun resolveReference_gapEntrySkipped() {
        ArscFile.open(writeArsc(gapsArsc())).use { arsc ->
            assertEquals("hello", arsc.resolveReference(0x7f010000))
            // Entry index 1 has no entry at all.
            assertNull(arsc.resolveReference(0x7f010001))
            // Entry index 2 still resolves to its own value.
            assertEquals("world", arsc.resolveReference(0x7f010002))
        }
    }

    @Test
    fun resolveRealSelfApkReferences() {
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
        ArscFile.open(arscFile).use { arsc ->
            // Ground truth, aapt2 dump resources on the v0.1.87
            // self APK: 0x7f090019 is string/app_name "TX管理器"
            // (0x7f09000c in v0.1.34–v0.1.86; v0.1.87 added 13
            // about_* strings and aapt2 renumbered past them).
            assertEquals("TX管理器", arsc.resolveReference(0x7f090019))
            // 0x7f0c0000 is xml/file_paths: its arsc value is the
            // file path string, so it resolves too.
            assertEquals("res/8K.xml", arsc.resolveReference(0x7f0c0000))
        }
    }

    // v0.1.96: a pool string whose declared payload runs past the end
    // of file must fail as ArscParseException, not as a raw
    // EOFException from readFully. The length check used to count
    // from the length prefix instead of from the data start, so a
    // length that exactly reached EOF passed the check and died in
    // the read.
    private fun truncatedArscBytes(utf8: Boolean): ByteArray {
        val poolData = ByteArrayOutputStream()
        val payload = 8 // bytes actually present after the length fields
        if (utf8) {
            putU8(poolData, 3)
            putU8(poolData, payload + 2)
        } else {
            putU16(poolData, 5)
        }
        repeat(payload) { poolData.write('a'.code) }
        val data = poolData.toByteArray()
        val chunkSize = 28 + 4 + data.size
        val total = 12 + chunkSize
        val out = ByteArrayOutputStream()
        chunkHeader(out, 0x0002, 12, total)
        putU32(out, 0) // packageCount
        chunkHeader(out, 0x0001, 28, chunkSize)
        putU32(out, 1) // count
        putU32(out, 0) // styleCount
        putU32(out, if (utf8) 0x100 else 0) // flags: UTF8_FLAG
        putU32(out, 32) // stringsStart
        putU32(out, 0) // stylesStart
        putU32(out, 0) // offsets[0]
        out.write(data)
        return out.toByteArray()
    }

    @Test
    fun truncatedUtf8String_throwsArscParseException() {
        val file = writeArsc(truncatedArscBytes(utf8 = true))
        assertThrows(ArscParseException::class.java) {
            ArscFile.open(file).use { it.poolString(0) }
        }
    }

    @Test
    fun truncatedUtf16String_throwsArscParseException() {
        val file = writeArsc(truncatedArscBytes(utf8 = false))
        assertThrows(ArscParseException::class.java) {
            ArscFile.open(file).use { it.poolString(0) }
        }
    }

}

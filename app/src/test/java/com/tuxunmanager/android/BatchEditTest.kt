package com.tuxunmanager.android

import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Assert.fail
import org.junit.Assume.assumeTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.ByteArrayOutputStream
import java.io.File
import java.security.MessageDigest
import java.util.zip.ZipFile

class BatchEditTest {

    @get:Rule
    val tempFolder = TemporaryFolder()

    // ---- little-endian writers (same shapes as ArscEditorTest /
    // ManifestStructureEditorTest) ----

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

    // ---- arsc builders (ArscEditorTest shapes) ----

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
    private fun arscStringPoolChunk(strings: List<String>, utf8: Boolean): ByteArray {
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
        val pool = arscStringPoolChunk(strings, utf8)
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

    private fun readArscValue(file: File, index: Int): String {
        ArscFile.open(file).use { arsc ->
            return arsc.poolStringInfo(index).value
        }
    }

    // ---- manifest builders (ManifestStructureEditorTest shapes) ----

    private fun manifestStringPoolChunk(strings: List<String>, utf8: Boolean): ByteArray {
        val out = ByteArrayOutputStream()
        val data = ByteArrayOutputStream()
        val offsets = ArrayList<Int>()
        var dataOff = 0
        for (s in strings) {
            offsets.add(dataOff)
            if (utf8) {
                val bytes = s.toByteArray(Charsets.UTF_8)
                putU8(data, s.length)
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

    /** One attribute: (namespace index or -1, name index, data type, data). */
    private data class Attr(val ns: Int, val name: Int, val type: Int, val data: Int)

    private fun startElement(out: ByteArrayOutputStream, name: Int, attrs: List<Attr>) {
        val size = 36 + attrs.size * 20
        chunkHeader(out, 0x0102, 16, size)
        putU32(out, 0) // lineNumber
        putU32(out, 0xFFFFFFFF.toInt()) // comment
        putU32(out, 0xFFFFFFFF.toInt()) // ns
        putU32(out, name)
        putU16(out, 20) // attributeStart: from end of the 16-byte node header
        putU16(out, 20) // attributeSize
        putU16(out, attrs.size)
        putU16(out, 0) // idIndex
        putU16(out, 0) // classIndex
        putU16(out, 0) // styleIndex
        for (attr in attrs) {
            putU32(out, attr.ns)
            putU32(out, attr.name)
            putU32(out, 0xFFFFFFFF.toInt()) // rawValue: none
            putU16(out, 8) // value size
            putU8(out, 0) // res0
            putU8(out, attr.type)
            putU32(out, attr.data)
        }
    }

    private fun endElement(out: ByteArrayOutputStream, name: Int) {
        chunkHeader(out, 0x0103, 16, 24)
        putU32(out, 0) // lineNumber
        putU32(out, 0xFFFFFFFF.toInt()) // comment
        putU32(out, 0xFFFFFFFF.toInt()) // ns
        putU32(out, name)
    }

    private fun startNamespace(out: ByteArrayOutputStream, prefix: Int, uri: Int) {
        chunkHeader(out, 0x0100, 16, 24)
        putU32(out, 0) // lineNumber
        putU32(out, 0xFFFFFFFF.toInt()) // comment
        putU32(out, prefix)
        putU32(out, uri)
    }

    private fun endNamespace(out: ByteArrayOutputStream, prefix: Int, uri: Int) {
        chunkHeader(out, 0x0101, 16, 24)
        putU32(out, 0) // lineNumber
        putU32(out, 0xFFFFFFFF.toInt()) // comment
        putU32(out, prefix)
        putU32(out, uri)
    }

    private fun strAttr(name: Int, valueIndex: Int, ns: Int = 0): Attr {
        return Attr(ns, name, 0x03, valueIndex)
    }

    private fun boolAttr(name: Int, value: Boolean, ns: Int = 0): Attr {
        return Attr(ns, name, 0x12, if (value) 1 else 0)
    }

    private val batchStrings = listOf(
        "http://schemas.android.com/apk/res/android", // 0
        "android", // 1 — the namespace prefix: startNamespace(1, 0)
        // maps the android URI to this prefix, so attributes read
        // as "android:name" / "android:value". (First draft had
        // "manifest" here and every namespaced attribute came out
        // "manifest:name" — nothing parsed.)
        "manifest", // 2
        "package", // 3
        "com.example.test", // 4
        "versionCode", // 5
        "1.2.3", // 6
        "versionName", // 7
        "application", // 8
        "label", // 9
        "Test App", // 10
        "activity", // 11
        ".MainActivity", // 12
        "exported", // 13
        "meta-data", // 14
        "name", // 15
        "value", // 16
        "com.example.APP_STR", // 17
        "app-hello", // 18
        "com.example.APP_INT", // 19
        "com.example.APP_BOOL", // 20
        "com.example.TOP_STR", // 21
        "top-hello", // 22
        "com.example.TOP_INT", // 23
        "com.example.TOP_BOOL", // 24
        "com.example.KEY", // 25
        "hello", // 26
        "com.example.SHARED", // 27
        "shared-one", // 28
        "shared-two", // 29
        "com.example.KEY_INT", // 30
        "com.example.KEY_BOOL", // 31
        "debuggable", // 32
        // Appended at the end (v0.1.71) so the indices above never
        // shift: the uses-sdk element and the compile SDK attr
        // (numeric batch), and a second component (component
        // batch).
        "uses-sdk", // 33
        "minSdkVersion", // 34
        "targetSdkVersion", // 35
        "compileSdkVersion", // 36
        ".SecondActivity", // 37
        // Appended at the end (v0.1.72) so the indices above never
        // shift: the uses-permission element and two permission
        // names (permission batch).
        "uses-permission", // 38
        "android.permission.INTERNET", // 39
        "android.permission.CAMERA", // 40
        // Appended at the end (v0.1.77) so the indices above never
        // shift: the intent-filter elements and child names (name
        // batch). Filter 0 gets two actions (MAIN + VIEW) so the
        // same-scope duplicate rule has something to bite on.
        "intent-filter", // 41
        "action", // 42
        "category", // 43
        "android.intent.action.MAIN", // 44
        "android.intent.action.VIEW", // 45
        "android.intent.category.LAUNCHER", // 46
        "android.intent.category.DEFAULT", // 47
        "data", // 48
        "scheme", // 49
        "https", // 50
        // Appended at the end (v0.1.79) so the indices above never
        // shift: a second data element in filter 1 (data batch).
        "host", // 51
        "example.com", // 52
        "port", // 53
        "8080", // 54
        "mimeType", // 55
        "text/plain", // 56
        "path", // 57
        "/a" // 58
    )

    /** Manifest with meta-data on all three layers. Component layer
     *  (.MainActivity): KEY "hello", SHARED "shared-one" (pool 28),
     *  SHARED "shared-two" (pool 29), SHARED "shared-one" again
     *  (pool 28 — same slot as the first SHARED), KEY_INT 7,
     *  KEY_BOOL true. */
    private fun buildBatchManifest(utf8: Boolean): ByteArray {
        val body = ByteArrayOutputStream()
        body.write(manifestStringPoolChunk(batchStrings, utf8))
        startNamespace(body, 1, 0)
        startElement(
            body, 2, listOf(
                Attr(-1, 3, 0x03, 4),
                // versionCode carries the android namespace (ns 0),
                // like a real manifest: with ns -1 the parser never
                // records it and the numeric batch has nothing to
                // write (v0.1.71).
                Attr(0, 5, 0x10, 42),
                strAttr(7, 6),
                Attr(0, 36, 0x10, 35)
            )
        )
        // Manifest layer.
        startElement(body, 14, listOf(strAttr(15, 21), strAttr(16, 22)))
        endElement(body, 14)
        startElement(body, 14, listOf(strAttr(15, 23), Attr(0, 16, 0x10, 43)))
        endElement(body, 14)
        startElement(body, 14, listOf(strAttr(15, 24), boolAttr(16, false)))
        endElement(body, 14)
        // uses-sdk (v0.1.71): minSdk 29, targetSdk 35, both INT_DEC
        // so the parser records their data positions.
        startElement(body, 33, listOf(Attr(0, 34, 0x10, 29), Attr(0, 35, 0x10, 35)))
        endElement(body, 33)
        // uses-permission (v0.1.72): two permissions, direct
        // children of the manifest element.
        startElement(body, 38, listOf(strAttr(15, 39)))
        endElement(body, 38)
        startElement(body, 38, listOf(strAttr(15, 40)))
        endElement(body, 38)
        // Application element.
        startElement(body, 8, listOf(strAttr(9, 10), boolAttr(32, true)))
        // Application layer.
        startElement(body, 14, listOf(strAttr(15, 17), strAttr(16, 18)))
        endElement(body, 14)
        startElement(body, 14, listOf(strAttr(15, 19), Attr(0, 16, 0x10, 44)))
        endElement(body, 14)
        startElement(body, 14, listOf(strAttr(15, 20), boolAttr(16, true)))
        endElement(body, 14)
        // Component layer: .MainActivity.
        startElement(body, 11, listOf(strAttr(15, 12), boolAttr(13, true)))
        startElement(body, 14, listOf(strAttr(15, 25), strAttr(16, 26)))
        endElement(body, 14)
        startElement(body, 14, listOf(strAttr(15, 27), strAttr(16, 28)))
        endElement(body, 14)
        startElement(body, 14, listOf(strAttr(15, 27), strAttr(16, 29)))
        endElement(body, 14)
        startElement(body, 14, listOf(strAttr(15, 27), strAttr(16, 28)))
        endElement(body, 14)
        startElement(body, 14, listOf(strAttr(15, 30), Attr(0, 16, 0x10, 7)))
        endElement(body, 14)
        startElement(body, 14, listOf(strAttr(15, 31), boolAttr(16, true)))
        endElement(body, 14)
        // Two intent-filters (v0.1.77): filter 0 has two actions
        // (MAIN + VIEW) and a LAUNCHER category; filter 1 has one
        // action (VIEW), a DEFAULT category and two data elements
        // — (scheme=https) and (scheme=https, host=example.com).
        // The data children have no name to rename.
        startElement(body, 41, emptyList())
        startElement(body, 42, listOf(strAttr(15, 44)))
        endElement(body, 42)
        startElement(body, 42, listOf(strAttr(15, 45)))
        endElement(body, 42)
        startElement(body, 43, listOf(strAttr(15, 46)))
        endElement(body, 43)
        endElement(body, 41)
        startElement(body, 41, emptyList())
        startElement(body, 42, listOf(strAttr(15, 45)))
        endElement(body, 42)
        startElement(body, 43, listOf(strAttr(15, 47)))
        endElement(body, 43)
        startElement(body, 48, listOf(strAttr(49, 50)))
        endElement(body, 48)
        startElement(body, 48, listOf(strAttr(49, 50), strAttr(51, 52)))
        endElement(body, 48)
        endElement(body, 41)
        endElement(body, 11)
        // A second component (v0.1.71): the component batch needs
        // two renames in one save.
        startElement(body, 11, listOf(strAttr(15, 37), boolAttr(13, false)))
        endElement(body, 11)
        endElement(body, 8)
        endElement(body, 2)
        endNamespace(body, 1, 0)

        val out = ByteArrayOutputStream()
        val total = 8 + body.size()
        chunkHeader(out, 0x0003, 8, total)
        out.write(body.toByteArray())
        return out.toByteArray()
    }

    private fun writeManifest(bytes: ByteArray, name: String = "AndroidManifest.xml"): File {
        val file = tempFolder.newFile(name)
        file.writeBytes(bytes)
        return file
    }

    private fun readManifestData(file: File): ManifestData {
        return ManifestFile.open(file).data
    }

    /** The parsed fixture, pinned: names and values in order on all
     *  three layers. Every manifest test below starts here, so a
     *  builder slip fails here first instead of halfway through. */
    private fun assertBatchFixture(data: ManifestData) {
        assertEquals(
            listOf("com.example.TOP_STR", "com.example.TOP_INT", "com.example.TOP_BOOL"),
            data.manifestMetaData.map { it.name }
        )
        assertEquals(
            listOf("top-hello", "43", "false"),
            data.manifestMetaData.map { it.value }
        )
        assertEquals(
            listOf("com.example.APP_STR", "com.example.APP_INT", "com.example.APP_BOOL"),
            data.applicationMetaData.map { it.name }
        )
        assertEquals(
            listOf("app-hello", "44", "true"),
            data.applicationMetaData.map { it.value }
        )
        val component = data.groups.flatMap { it.components }
            .single { it.name == ".MainActivity" }
        assertEquals(
            listOf(
                "com.example.KEY", "com.example.SHARED", "com.example.SHARED",
                "com.example.SHARED", "com.example.KEY_INT", "com.example.KEY_BOOL"
            ),
            component.metaData.map { it.name }
        )
        assertEquals(
            listOf("hello", "shared-one", "shared-two", "shared-one", "7", "true"),
            component.metaData.map { it.value }
        )
        // The two "shared-one" entries really share one pool slot.
        assertEquals(
            component.metaData[1].valuePoolIndex,
            component.metaData[3].valuePoolIndex
        )
        // Basic info (v0.1.71): all five numeric rows parse, each
        // with a writable data position; the second component is
        // there too.
        // Basic-info strings (v0.1.75): package, version name and
        // app label are all pool strings — package pool 4,
        // version name pool 6, label pool 10 (batchStrings above).
        assertEquals("com.example.test", data.basic.packageName)
        assertEquals("1.2.3", data.basic.versionName)
        assertEquals("Test App", data.basic.appLabel)
        assertEquals(4, data.basic.packagePoolIndex)
        assertEquals(6, data.basic.versionNamePoolIndex)
        assertEquals(10, data.basic.appLabelPoolIndex)
        assertEquals(42, data.basic.versionCode)
        assertEquals(29, data.basic.minSdkVersion)
        assertEquals(35, data.basic.targetSdkVersion)
        assertEquals("35", data.basic.compileSdkVersion)
        assertEquals(true, data.basic.debuggable)
        assertNotNull(data.basic.versionCodeDataPos)
        assertNotNull(data.basic.minSdkDataPos)
        assertNotNull(data.basic.targetSdkDataPos)
        assertNotNull(data.basic.compileSdkDataPos)
        assertNotNull(data.basic.debuggableDataPos)
        assertEquals(
            listOf(".MainActivity", ".SecondActivity"),
            data.groups.flatMap { it.components }.map { it.name }
        )
        // Permissions (v0.1.72): two rows, both pool strings. The
        // parser sorts them by name, so CAMERA comes first.
        assertEquals(
            listOf("android.permission.CAMERA", "android.permission.INTERNET"),
            data.permissions.map { it.name }
        )
        assertEquals(listOf(40, 39), data.permissions.map { it.poolIndex })
        // Meta-data names (v0.1.77): every name is a pool string
        // with a recorded data field — the rename writes a new
        // pool index there.
        assertEquals(
            listOf(21, 23, 24),
            data.manifestMetaData.map { it.namePoolIndex }
        )
        assertEquals(
            listOf(17, 19, 20),
            data.applicationMetaData.map { it.namePoolIndex }
        )
        assertEquals(
            listOf(25, 27, 27, 27, 30, 31),
            component.metaData.map { it.namePoolIndex }
        )
        for (entry in data.manifestMetaData + data.applicationMetaData +
            component.metaData
        ) {
            assertNotNull(entry.nameDataPos)
        }
        // Intent-filters (v0.1.77): filter 0 has two actions and a
        // category, filter 1 an action, a category and two data
        // elements. The data children have no name to rename.
        assertEquals(2, component.intentFilters.size)
        val filter0 = component.intentFilters[0]
        assertEquals(
            listOf(
                "android.intent.action.MAIN", "android.intent.action.VIEW",
                "android.intent.category.LAUNCHER"
            ),
            filter0.children.map { it.value }
        )
        assertEquals(listOf(44, 45, 46), filter0.children.map { it.namePoolIndex })
        val filter1 = component.intentFilters[1]
        assertEquals(
            listOf(
                "android.intent.action.VIEW",
                "android.intent.category.DEFAULT", "scheme=https",
                "scheme=https, host=example.com"
            ),
            filter1.children.map { it.value }
        )
        assertEquals(45, filter1.children[0].namePoolIndex)
        assertEquals(47, filter1.children[1].namePoolIndex)
        assertNull(filter1.children[2].namePoolIndex)
        assertNull(filter1.children[2].nameDataPos)
        assertNull(filter1.children[3].namePoolIndex)
        assertNull(filter1.children[3].nameDataPos)
        // The two data children (v0.1.79): the first carries only
        // a scheme, the second a scheme and a host.
        assertEquals(
            listOf("scheme"),
            filter1.children[2].dataAttrs.map { it.name }
        )
        assertEquals(
            listOf("scheme", "host"),
            filter1.children[3].dataAttrs.map { it.name }
        )
    }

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

    private fun sha256(bytes: ByteArray): ByteArray {
        return MessageDigest.getInstance("SHA-256").digest(bytes)
    }

    // ---- validatePoolStringValue ----

    @Test
    fun validatePoolStringValueLimits() {
        assertEquals(BatchValueError.EMPTY, validatePoolStringValue("", true))
        assertEquals(BatchValueError.EMPTY, validatePoolStringValue("", false))
        assertEquals(null, validatePoolStringValue("hello", true))
        assertEquals(null, validatePoolStringValue("hello", false))
        assertEquals(null, validatePoolStringValue("x".repeat(32767), true))
        assertEquals(
            BatchValueError.TOO_LONG, validatePoolStringValue("x".repeat(32768), true)
        )
        // UTF-16 pools have no 32767 limit.
        assertEquals(null, validatePoolStringValue("x".repeat(40000), false))
    }

    // ---- arsc batch ----

    @Test
    fun batchEditsThreeStringsAtOnce() {
        for (utf8 in listOf(false, true)) {
            val original = poolOnlyArsc(listOf("alpha", "beta", "gamma", "delta"), utf8)
            val file = writeArsc(original, "batch-$utf8.arsc")
            val errors = saveArscBatch(
                file,
                listOf(
                    ArscBatchEdit(0, "alpha", "alpha", "one"),
                    ArscBatchEdit(1, "beta", "beta", "two"),
                    ArscBatchEdit(2, "gamma", "gamma", "three")
                )
            )
            assertTrue("errors: $errors", errors.isEmpty())
            assertEquals("one", readArscValue(file, 0))
            assertEquals("two", readArscValue(file, 1))
            assertEquals("three", readArscValue(file, 2))
            assertEquals("delta", readArscValue(file, 3))
            assertTrue("backup must exist after a batch save", arscBackupFile(file).exists())
            assertTrue(restoreArscBackup(file))
            assertArrayEquals(original, file.readBytes())
        }
    }

    @Test
    fun batchEmptyValueBlocksWholeBatch() {
        val original = poolOnlyArsc(listOf("alpha", "beta", "gamma"), true)
        val file = writeArsc(original, "batch-empty.arsc")
        val errors = saveArscBatch(
            file,
            listOf(
                ArscBatchEdit(0, "alpha", "alpha", "one"),
                ArscBatchEdit(1, "beta", "beta", ""),
                ArscBatchEdit(2, "gamma", "gamma", "three")
            )
        )
        assertEquals(mapOf(1 to BatchValueError.EMPTY), errors)
        assertArrayEquals("nothing may be written when one item fails", original, file.readBytes())
        assertFalse("no backup when validation fails", arscBackupFile(file).exists())
    }

    @Test
    fun batchTooLongValueBlocksWholeBatch() {
        val original = poolOnlyArsc(listOf("alpha", "beta", "gamma"), true)
        val file = writeArsc(original, "batch-long.arsc")
        val errors = saveArscBatch(
            file,
            listOf(
                ArscBatchEdit(0, "alpha", "alpha", "one"),
                ArscBatchEdit(1, "beta", "beta", "x".repeat(32768))
            )
        )
        assertEquals(mapOf(1 to BatchValueError.TOO_LONG), errors)
        assertArrayEquals("nothing may be written when one item fails", original, file.readBytes())
        assertFalse("no backup when validation fails", arscBackupFile(file).exists())
    }

    @Test
    fun batchSkipsUnchangedItems() {
        // Nothing changed at all: no backup, no write.
        val original = poolOnlyArsc(listOf("alpha", "beta"), true)
        val file = writeArsc(original, "batch-unchanged.arsc")
        val errors = saveArscBatch(
            file,
            listOf(
                ArscBatchEdit(0, "alpha", "alpha", "alpha"),
                ArscBatchEdit(1, "beta", "beta", "beta")
            )
        )
        assertTrue(errors.isEmpty())
        assertFalse("no backup when nothing changed", arscBackupFile(file).exists())
        assertArrayEquals(original, file.readBytes())
        // One changed, one not: only the changed one lands.
        val errors2 = saveArscBatch(
            file,
            listOf(
                ArscBatchEdit(0, "alpha", "alpha", "alpha"),
                ArscBatchEdit(1, "beta", "beta", "two")
            )
        )
        assertTrue(errors2.isEmpty())
        assertEquals("alpha", readArscValue(file, 0))
        assertEquals("two", readArscValue(file, 1))
    }

    @Test
    fun batchRebuildMidBatchKeepsLaterItems() {
        // The first item grows long enough to rebuild the whole
        // pool (every offset moves); the second item must still
        // land — the write path re-resolves each slot first.
        val original = poolOnlyArsc(listOf("a", "bb", "ccc"), true)
        val file = writeArsc(original, "batch-rebuild.arsc")
        val errors = saveArscBatch(
            file,
            listOf(
                ArscBatchEdit(0, "a", "a", "a".repeat(200)),
                ArscBatchEdit(1, "bb", "bb", "cc"),
                ArscBatchEdit(2, "ccc", "ccc", "ddd")
            )
        )
        assertTrue("errors: $errors", errors.isEmpty())
        assertEquals("a".repeat(200), readArscValue(file, 0))
        assertEquals("cc", readArscValue(file, 1))
        assertEquals("ddd", readArscValue(file, 2))
        assertTrue(restoreArscBackup(file))
        assertArrayEquals(original, file.readBytes())
    }

    @Test
    fun batchUtf16LongValueAllowed() {
        val original = poolOnlyArsc(listOf("alpha", "beta"), false)
        val file = writeArsc(original, "batch-utf16.arsc")
        val errors = saveArscBatch(
            file,
            listOf(
                ArscBatchEdit(0, "alpha", "alpha", "x".repeat(40000)),
                ArscBatchEdit(1, "beta", "beta", "two")
            )
        )
        assertTrue("errors: $errors", errors.isEmpty())
        assertEquals("x".repeat(40000), readArscValue(file, 0))
        assertEquals("two", readArscValue(file, 1))
    }

    // ---- manifest batch ----

    @Test
    fun batchEditsAllThreeLayersAtOnce() {
        for (utf8 in listOf(false, true)) {
            val original = buildBatchManifest(utf8)
            val file = writeManifest(original, "batch-$utf8.xml")
            assertBatchFixture(readManifestData(file))
            val errors = saveManifestBatch(
                file,
                listOf(
                    ManifestBatchEdit(
                        "application", null, 0, "com.example.APP_STR",
                        ManifestBatchKind.STRING, "app-hello", "app-new", 18
                    ),
                    ManifestBatchEdit(
                        "application", null, 1, "com.example.APP_INT",
                        ManifestBatchKind.INT, "44", "45"
                    ),
                    ManifestBatchEdit(
                        "application", null, 2, "com.example.APP_BOOL",
                        ManifestBatchKind.BOOL, "true", "false"
                    ),
                    ManifestBatchEdit(
                        "manifest", null, 0, "com.example.TOP_STR",
                        ManifestBatchKind.STRING, "top-hello", "top-new", 22
                    ),
                    ManifestBatchEdit(
                        "component", ".MainActivity", 0, "com.example.KEY",
                        ManifestBatchKind.STRING, "hello", "world", 26
                    ),
                    ManifestBatchEdit(
                        "component", ".MainActivity", 4, "com.example.KEY_INT",
                        ManifestBatchKind.INT, "7", "8"
                    ),
                    ManifestBatchEdit(
                        "component", ".MainActivity", 5, "com.example.KEY_BOOL",
                        ManifestBatchKind.BOOL, "true", "false"
                    )
                )
            )
            assertTrue("errors: $errors", errors.isEmpty())
            val data = readManifestData(file)
            assertEquals(
                listOf("top-new", "43", "false"),
                data.manifestMetaData.map { it.value }
            )
            assertEquals(
                listOf("app-new", "45", "false"),
                data.applicationMetaData.map { it.value }
            )
            val component = data.groups.flatMap { it.components }
                .single { it.name == ".MainActivity" }
            assertEquals(
                listOf("world", "shared-one", "shared-two", "shared-one", "8", "false"),
                component.metaData.map { it.value }
            )
            verifyManifestStructure(file.readBytes())
            assertTrue("backup must exist after a batch save", manifestBackupFile(file).exists())
            assertTrue(restoreManifestBackup(file))
            assertArrayEquals(original, file.readBytes())
        }
    }

    @Test
    fun batchBadIntBlocksWholeBatch() {
        val original = buildBatchManifest(true)
        val file = writeManifest(original, "batch-badint.xml")
        assertBatchFixture(readManifestData(file))
        val errors = saveManifestBatch(
            file,
            listOf(
                ManifestBatchEdit(
                    "application", null, 0, "com.example.APP_STR",
                    ManifestBatchKind.STRING, "app-hello", "app-new", 18
                ),
                ManifestBatchEdit(
                    "application", null, 1, "com.example.APP_INT",
                    ManifestBatchKind.INT, "44", "4x"
                )
            )
        )
        assertEquals(mapOf(1 to BatchValueError.NOT_INT), errors)
        assertArrayEquals("nothing may be written when one item fails", original, file.readBytes())
        assertFalse("no backup when validation fails", manifestBackupFile(file).exists())
    }

    @Test
    fun batchEmptyStringBlocksWholeBatch() {
        val original = buildBatchManifest(true)
        val file = writeManifest(original, "batch-empty.xml")
        val errors = saveManifestBatch(
            file,
            listOf(
                ManifestBatchEdit(
                    "manifest", null, 0, "com.example.TOP_STR",
                    ManifestBatchKind.STRING, "top-hello", "top-new", 22
                ),
                ManifestBatchEdit(
                    "component", ".MainActivity", 0, "com.example.KEY",
                    ManifestBatchKind.STRING, "hello", "", 26
                )
            )
        )
        assertEquals(mapOf(1 to BatchValueError.EMPTY), errors)
        assertArrayEquals("nothing may be written when one item fails", original, file.readBytes())
        assertFalse("no backup when validation fails", manifestBackupFile(file).exists())
    }

    @Test
    fun batchSharedPoolConflictBlocksWholeBatch() {
        val original = buildBatchManifest(true)
        val file = writeManifest(original, "batch-conflict.xml")
        assertBatchFixture(readManifestData(file))
        // Index 1 and index 3 of the component list share pool
        // slot 27; two different new values cannot both land.
        val errors = saveManifestBatch(
            file,
            listOf(
                ManifestBatchEdit(
                    "component", ".MainActivity", 1, "com.example.SHARED",
                    ManifestBatchKind.STRING, "shared-one", "x", 28
                ),
                ManifestBatchEdit(
                    "component", ".MainActivity", 3, "com.example.SHARED",
                    ManifestBatchKind.STRING, "shared-one", "y", 28
                )
            )
        )
        assertEquals(mapOf(1 to BatchValueError.CONFLICT), errors)
        assertArrayEquals("nothing may be written on conflict", original, file.readBytes())
        assertFalse("no backup when validation fails", manifestBackupFile(file).exists())
    }

    @Test
    fun batchSharedPoolSameValueWritesOnce() {
        val original = buildBatchManifest(true)
        val file = writeManifest(original, "batch-shared.xml")
        assertBatchFixture(readManifestData(file))
        val errors = saveManifestBatch(
            file,
            listOf(
                ManifestBatchEdit(
                    "component", ".MainActivity", 1, "com.example.SHARED",
                    ManifestBatchKind.STRING, "shared-one", "shared-new", 28
                ),
                ManifestBatchEdit(
                    "component", ".MainActivity", 3, "com.example.SHARED",
                    ManifestBatchKind.STRING, "shared-one", "shared-new", 28
                )
            )
        )
        assertTrue("errors: $errors", errors.isEmpty())
        val component = readManifestData(file).groups.flatMap { it.components }
            .single { it.name == ".MainActivity" }
        // Both rows read the new value: they are one slot.
        assertEquals("shared-new", component.metaData[1].value)
        assertEquals("shared-new", component.metaData[3].value)
        assertEquals("shared-two", component.metaData[2].value)
        assertTrue(restoreManifestBackup(file))
        assertArrayEquals(original, file.readBytes())
    }

    @Test
    fun batchSameNamePicksByIndex() {
        val original = buildBatchManifest(true)
        val file = writeManifest(original, "batch-index.xml")
        assertBatchFixture(readManifestData(file))
        // Only the middle SHARED (index 2, pool 28) changes; the
        // other two SHARED rows keep "shared-one".
        val errors = saveManifestBatch(
            file,
            listOf(
                ManifestBatchEdit(
                    "component", ".MainActivity", 2, "com.example.SHARED",
                    ManifestBatchKind.STRING, "shared-two", "by-index", 29
                )
            )
        )
        assertTrue("errors: $errors", errors.isEmpty())
        val component = readManifestData(file).groups.flatMap { it.components }
            .single { it.name == ".MainActivity" }
        assertEquals("shared-one", component.metaData[1].value)
        assertEquals("by-index", component.metaData[2].value)
        assertEquals("shared-one", component.metaData[3].value)
        assertTrue(restoreManifestBackup(file))
        assertArrayEquals(original, file.readBytes())
    }

    @Test
    fun batchItemsSnapshotFromSelection() {
        for (utf8 in listOf(false, true)) {
            val original = buildBatchManifest(utf8)
            val file = writeManifest(original, "batch-snapshot-$utf8.xml")
            val data = readManifestData(file)
            val items = manifestBatchItems(
                data,
                linkedSetOf(
                    Triple("application", null, 0),
                    Triple("application", null, 1),
                    Triple("application", null, 2),
                    Triple("manifest", null, 0),
                    Triple("component", ".MainActivity", 0),
                    Triple("component", ".MainActivity", 4),
                    Triple("component", ".MainActivity", 5)
                )
            )
            assertEquals(7, items.size)
            // The kind follows the value, not the name.
            assertEquals(
                listOf(
                    ManifestBatchKind.STRING, ManifestBatchKind.INT,
                    ManifestBatchKind.BOOL, ManifestBatchKind.STRING,
                    ManifestBatchKind.STRING, ManifestBatchKind.INT,
                    ManifestBatchKind.BOOL
                ),
                items.map { it.kind }
            )
            assertEquals(
                listOf("app-hello", "44", "true", "top-hello", "hello", "7", "true"),
                items.map { it.oldValue }
            )
            assertEquals(
                listOf(18, null, null, 22, 26, null, null),
                items.map { it.valuePoolIndex }
            )
            // A row that is out of range or on an unknown layer is
            // skipped, not crashed on.
            val withBad = manifestBatchItems(
                data,
                linkedSetOf(
                    Triple("application", null, 99),
                    Triple("nope", null, 0)
                )
            )
            assertTrue(withBad.isEmpty())
        }
    }

    @Test
    fun batchRestoreReturnsOriginalBytes() {
        val original = buildBatchManifest(true)
        val file = writeManifest(original, "batch-restore.xml")
        val errors = saveManifestBatch(
            file,
            listOf(
                ManifestBatchEdit(
                    "application", null, 0, "com.example.APP_STR",
                    ManifestBatchKind.STRING, "app-hello", "app-new", 18
                ),
                ManifestBatchEdit(
                    "manifest", null, 1, "com.example.TOP_INT",
                    ManifestBatchKind.INT, "43", "44"
                )
            )
        )
        assertTrue("errors: $errors", errors.isEmpty())
        assertFalse("edited bytes must differ", original.contentEquals(file.readBytes()))
        assertTrue(restoreManifestBackup(file))
        assertArrayEquals(original, file.readBytes())
    }

    // ---- basic-info numeric batch (v0.1.71) ----

    @Test
    fun batchEditsAllFiveNumericFieldsAtOnce() {
        for (utf8 in listOf(false, true)) {
            val original = buildBatchManifest(utf8)
            val file = writeManifest(original, "batch-numeric-$utf8.xml")
            assertBatchFixture(readManifestData(file))
            val errors = saveManifestBatch(
                file,
                listOf(
                    ManifestBatchEdit(
                        "basic", null, -1, "Version code",
                        ManifestBatchKind.INT, "42", "43",
                        field = "versionCode"
                    ),
                    ManifestBatchEdit(
                        "basic", null, -1, "Min SDK",
                        ManifestBatchKind.INT, "29", "30",
                        field = "minSdk"
                    ),
                    ManifestBatchEdit(
                        "basic", null, -1, "Target SDK",
                        ManifestBatchKind.INT, "35", "36",
                        field = "targetSdk"
                    ),
                    ManifestBatchEdit(
                        "basic", null, -1, "Compile SDK",
                        ManifestBatchKind.INT, "35", "34",
                        field = "compileSdk"
                    ),
                    ManifestBatchEdit(
                        "basic", null, -1, "Debuggable",
                        ManifestBatchKind.BOOL, "true", "false",
                        field = "debuggable"
                    )
                )
            )
            assertTrue("errors: $errors", errors.isEmpty())
            val basic = readManifestData(file).basic
            assertEquals(43, basic.versionCode)
            assertEquals(30, basic.minSdkVersion)
            assertEquals(36, basic.targetSdkVersion)
            assertEquals("34", basic.compileSdkVersion)
            assertEquals(false, basic.debuggable)
            verifyManifestStructure(file.readBytes())
            assertTrue(restoreManifestBackup(file))
            assertArrayEquals(original, file.readBytes())
        }
    }

    @Test
    fun batchBadNumericBlocksWholeBatch() {
        // Three bad values, each on a fresh file: not a number,
        // a negative versionCode, and an SDK of 0. Each blocks the
        // whole batch and leaves the file untouched.
        val cases = listOf(
            Triple("targetSdk", "35", "4x"),
            Triple("versionCode", "42", "-1"),
            Triple("minSdk", "29", "0")
        )
        for ((field, old, bad) in cases) {
            val original = buildBatchManifest(true)
            val file = writeManifest(original, "batch-numeric-bad-$field.xml")
            assertBatchFixture(readManifestData(file))
            val errors = saveManifestBatch(
                file,
                listOf(
                    ManifestBatchEdit(
                        "basic", null, -1, "Version code",
                        ManifestBatchKind.INT, "42", "43",
                        field = "versionCode"
                    ),
                    ManifestBatchEdit(
                        "basic", null, -1, field,
                        ManifestBatchKind.INT, old, bad,
                        field = field
                    )
                )
            )
            // The bad item is the second one in the list.
            assertEquals(mapOf(1 to BatchValueError.NOT_INT), errors)
            assertArrayEquals(
                "nothing may be written when one item fails",
                original, file.readBytes()
            )
            assertFalse("no backup when validation fails", manifestBackupFile(file).exists())
        }
    }

    @Test
    fun batchNumericSkipsUnchangedItems() {
        val original = buildBatchManifest(true)
        val file = writeManifest(original, "batch-numeric-unchanged.xml")
        assertBatchFixture(readManifestData(file))
        val errors = saveManifestBatch(
            file,
            listOf(
                ManifestBatchEdit(
                    "basic", null, -1, "Version code",
                    ManifestBatchKind.INT, "42", "42",
                    field = "versionCode"
                ),
                ManifestBatchEdit(
                    "basic", null, -1, "Target SDK",
                    ManifestBatchKind.INT, "35", "35",
                    field = "targetSdk"
                ),
                ManifestBatchEdit(
                    "basic", null, -1, "Debuggable",
                    ManifestBatchKind.BOOL, "true", "true",
                    field = "debuggable"
                )
            )
        )
        assertTrue("errors: $errors", errors.isEmpty())
        assertArrayEquals("unchanged rows must not write", original, file.readBytes())
        assertFalse("no backup when nothing changed", manifestBackupFile(file).exists())
    }

    @Test
    fun batchNumericItemsSnapshotFromSelection() {
        val original = buildBatchManifest(true)
        val file = writeManifest(original, "batch-numeric-snapshot.xml")
        val data = readManifestData(file)
        val labels = mapOf(
            "versionCode" to "Version code",
            "minSdk" to "Min SDK",
            "targetSdk" to "Target SDK",
            "compileSdk" to "Compile SDK",
            "debuggable" to "Debuggable"
        )
        val items = manifestBasicBatchItems(
            data,
            linkedSetOf("versionCode", "minSdk", "targetSdk", "compileSdk", "debuggable"),
            labels
        )
        assertEquals(5, items.size)
        assertEquals(
            listOf(
                ManifestBatchKind.INT, ManifestBatchKind.INT,
                ManifestBatchKind.INT, ManifestBatchKind.INT,
                ManifestBatchKind.BOOL
            ),
            items.map { it.kind }
        )
        assertEquals(
            listOf("42", "29", "35", "35", "true"),
            items.map { it.oldValue }
        )
        assertEquals(
            listOf("versionCode", "minSdk", "targetSdk", "compileSdk", "debuggable"),
            items.map { it.field }
        )
        // A stale field and a missing label are skipped, not
        // crashed on.
        assertTrue(
            manifestBasicBatchItems(data, setOf("nope"), labels).isEmpty()
        )
        assertTrue(
            manifestBasicBatchItems(data, setOf("versionCode"), emptyMap()).isEmpty()
        )
    }

    // ---- component-name batch (v0.1.71) ----

    @Test
    fun batchRenamesTwoComponentsAtOnce() {
        for (utf8 in listOf(false, true)) {
            val original = buildBatchManifest(utf8)
            val file = writeManifest(original, "batch-component-$utf8.xml")
            assertBatchFixture(readManifestData(file))
            val errors = saveManifestBatch(
                file,
                listOf(
                    ManifestBatchEdit(
                        "componentName", ".MainActivity", -1, ".MainActivity",
                        ManifestBatchKind.STRING, ".MainActivity", ".MainActivity2", 12
                    ),
                    ManifestBatchEdit(
                        "componentName", ".SecondActivity", -1, ".SecondActivity",
                        ManifestBatchKind.STRING, ".SecondActivity", ".SecondActivity2", 37
                    )
                )
            )
            assertTrue("errors: $errors", errors.isEmpty())
            assertEquals(
                listOf(".MainActivity2", ".SecondActivity2"),
                readManifestData(file).groups.flatMap { it.components }.map { it.name }
            )
            verifyManifestStructure(file.readBytes())
            assertTrue(restoreManifestBackup(file))
            assertArrayEquals(original, file.readBytes())
        }
    }

    @Test
    fun batchComponentEmptyBlocksWholeBatch() {
        val original = buildBatchManifest(true)
        val file = writeManifest(original, "batch-component-empty.xml")
        assertBatchFixture(readManifestData(file))
        val errors = saveManifestBatch(
            file,
            listOf(
                ManifestBatchEdit(
                    "componentName", ".MainActivity", -1, ".MainActivity",
                    ManifestBatchKind.STRING, ".MainActivity", ".MainActivity2", 12
                ),
                ManifestBatchEdit(
                    "componentName", ".SecondActivity", -1, ".SecondActivity",
                    ManifestBatchKind.STRING, ".SecondActivity", "", 37
                )
            )
        )
        assertEquals(mapOf(1 to BatchValueError.EMPTY), errors)
        assertArrayEquals("nothing may be written when one item fails", original, file.readBytes())
        assertFalse("no backup when validation fails", manifestBackupFile(file).exists())
    }

    @Test
    fun batchComponentItemsSnapshotFromSelection() {
        val original = buildBatchManifest(true)
        val file = writeManifest(original, "batch-component-snapshot.xml")
        val data = readManifestData(file)
        val items = manifestComponentBatchItems(
            data, linkedSetOf(".MainActivity", ".SecondActivity")
        )
        assertEquals(2, items.size)
        assertEquals(
            listOf(".MainActivity", ".SecondActivity"),
            items.map { it.oldValue }
        )
        assertEquals(listOf(12, 37), items.map { it.valuePoolIndex })
        assertTrue(items.all { it.layer == "componentName" })
        // A stale name is skipped, not crashed on.
        assertTrue(
            manifestComponentBatchItems(data, setOf(".Nope")).isEmpty()
        )
    }

    /** Two components sharing one name pool slot (v0.1.71): both
     *  activity elements point at pool 12 (".MainActivity"), so
     *  the two rows are one slot. Two different new values cannot
     *  both land; the same new value is written once and both
     *  rows read it. A dedicated builder: the main fixture's two
     *  components have different names by design. */
    private fun buildSharedComponentManifest(): ByteArray {
        val body = ByteArrayOutputStream()
        body.write(manifestStringPoolChunk(batchStrings, true))
        startNamespace(body, 1, 0)
        startElement(
            body, 2, listOf(
                Attr(-1, 3, 0x03, 4),
                Attr(0, 5, 0x10, 42),
                strAttr(7, 6)
            )
        )
        startElement(body, 8, listOf(strAttr(9, 10)))
        startElement(body, 11, listOf(strAttr(15, 12), boolAttr(13, true)))
        endElement(body, 11)
        startElement(body, 11, listOf(strAttr(15, 12), boolAttr(13, false)))
        endElement(body, 11)
        endElement(body, 8)
        endElement(body, 2)
        endNamespace(body, 1, 0)

        val out = ByteArrayOutputStream()
        val total = 8 + body.size()
        chunkHeader(out, 0x0003, 8, total)
        out.write(body.toByteArray())
        return out.toByteArray()
    }

    @Test
    fun batchSharedComponentConflictBlocksWholeBatch() {
        val original = buildSharedComponentManifest()
        val file = writeManifest(original, "batch-component-shared-conflict.xml")
        val data = readManifestData(file)
        assertEquals(
            listOf(".MainActivity", ".MainActivity"),
            data.groups.flatMap { it.components }.map { it.name }
        )
        val errors = saveManifestBatch(
            file,
            listOf(
                ManifestBatchEdit(
                    "componentName", ".MainActivity", -1, ".MainActivity",
                    ManifestBatchKind.STRING, ".MainActivity", ".One", 12
                ),
                ManifestBatchEdit(
                    "componentName", ".MainActivity", -1, ".MainActivity",
                    ManifestBatchKind.STRING, ".MainActivity", ".Two", 12
                )
            )
        )
        assertEquals(mapOf(1 to BatchValueError.CONFLICT), errors)
        assertArrayEquals("nothing may be written on conflict", original, file.readBytes())
        assertFalse("no backup when validation fails", manifestBackupFile(file).exists())
    }

    @Test
    fun batchSharedComponentSameValueWritesOnce() {
        val original = buildSharedComponentManifest()
        val file = writeManifest(original, "batch-component-shared.xml")
        val errors = saveManifestBatch(
            file,
            listOf(
                ManifestBatchEdit(
                    "componentName", ".MainActivity", -1, ".MainActivity",
                    ManifestBatchKind.STRING, ".MainActivity", ".Renamed", 12
                ),
                ManifestBatchEdit(
                    "componentName", ".MainActivity", -1, ".MainActivity",
                    ManifestBatchKind.STRING, ".MainActivity", ".Renamed", 12
                )
            )
        )
        assertTrue("errors: $errors", errors.isEmpty())
        assertEquals(
            listOf(".Renamed", ".Renamed"),
            readManifestData(file).groups.flatMap { it.components }.map { it.name }
        )
        assertTrue(restoreManifestBackup(file))
        assertArrayEquals(original, file.readBytes())
    }

    // ---- permission-name batch (v0.1.72) ----

    @Test
    fun batchRenamesTwoPermissionsAtOnce() {
        for (utf8 in listOf(false, true)) {
            val original = buildBatchManifest(utf8)
            val file = writeManifest(original, "batch-permission-$utf8.xml")
            assertBatchFixture(readManifestData(file))
            val errors = saveManifestBatch(
                file,
                listOf(
                    ManifestBatchEdit(
                        "permission", null, -1, "android.permission.INTERNET",
                        ManifestBatchKind.STRING, "android.permission.INTERNET",
                        "android.permission.INTERNET2", 39
                    ),
                    ManifestBatchEdit(
                        "permission", null, -1, "android.permission.CAMERA",
                        ManifestBatchKind.STRING, "android.permission.CAMERA",
                        "android.permission.CAMERA2", 40
                    )
                )
            )
            assertTrue("errors: $errors", errors.isEmpty())
            assertEquals(
                listOf("android.permission.CAMERA2", "android.permission.INTERNET2"),
                readManifestData(file).permissions.map { it.name }
            )
            verifyManifestStructure(file.readBytes())
            assertTrue(restoreManifestBackup(file))
            assertArrayEquals(original, file.readBytes())
        }
    }

    @Test
    fun batchPermissionEmptyBlocksWholeBatch() {
        val original = buildBatchManifest(true)
        val file = writeManifest(original, "batch-permission-empty.xml")
        assertBatchFixture(readManifestData(file))
        val errors = saveManifestBatch(
            file,
            listOf(
                ManifestBatchEdit(
                    "permission", null, -1, "android.permission.INTERNET",
                    ManifestBatchKind.STRING, "android.permission.INTERNET",
                    "android.permission.INTERNET2", 39
                ),
                ManifestBatchEdit(
                    "permission", null, -1, "android.permission.CAMERA",
                    ManifestBatchKind.STRING, "android.permission.CAMERA",
                    "", 40
                )
            )
        )
        assertEquals(mapOf(1 to BatchValueError.EMPTY), errors)
        assertArrayEquals("nothing may be written when one item fails", original, file.readBytes())
        assertFalse("no backup when validation fails", manifestBackupFile(file).exists())
    }

    @Test
    fun batchPermissionItemsSnapshotFromSelection() {
        val original = buildBatchManifest(true)
        val file = writeManifest(original, "batch-permission-snapshot.xml")
        val data = readManifestData(file)
        val items = manifestPermissionBatchItems(
            data, linkedSetOf(
                "android.permission.INTERNET", "android.permission.CAMERA"
            )
        )
        assertEquals(2, items.size)
        assertEquals(
            listOf("android.permission.INTERNET", "android.permission.CAMERA"),
            items.map { it.oldValue }
        )
        assertEquals(listOf(39, 40), items.map { it.valuePoolIndex })
        assertTrue(items.all { it.layer == "permission" })
        // A stale name is skipped, not crashed on.
        assertTrue(
            manifestPermissionBatchItems(data, setOf("android.permission.NOPE")).isEmpty()
        )
    }

    /** Two uses-permission elements with the same name (v0.1.72):
     *  both point at pool 39 ("android.permission.INTERNET"), so
     *  the two rows are one slot. The parser dedupes them into one
     *  row, but the batch save works on items: two different new
     *  values cannot both land; the same new value is written once
     *  and both read it. */
    private fun buildSharedPermissionManifest(): ByteArray {
        val body = ByteArrayOutputStream()
        body.write(manifestStringPoolChunk(batchStrings, true))
        startNamespace(body, 1, 0)
        startElement(
            body, 2, listOf(
                Attr(-1, 3, 0x03, 4),
                Attr(0, 5, 0x10, 42),
                strAttr(7, 6)
            )
        )
        startElement(body, 38, listOf(strAttr(15, 39)))
        endElement(body, 38)
        startElement(body, 38, listOf(strAttr(15, 39)))
        endElement(body, 38)
        startElement(body, 8, listOf(strAttr(9, 10)))
        endElement(body, 8)
        endElement(body, 2)
        endNamespace(body, 1, 0)

        val out = ByteArrayOutputStream()
        val total = 8 + body.size()
        chunkHeader(out, 0x0003, 8, total)
        out.write(body.toByteArray())
        return out.toByteArray()
    }

    @Test
    fun batchSharedPermissionConflictBlocksWholeBatch() {
        val original = buildSharedPermissionManifest()
        val file = writeManifest(original, "batch-permission-shared-conflict.xml")
        val data = readManifestData(file)
        assertEquals(
            listOf("android.permission.INTERNET"),
            data.permissions.map { it.name }
        )
        val errors = saveManifestBatch(
            file,
            listOf(
                ManifestBatchEdit(
                    "permission", null, -1, "android.permission.INTERNET",
                    ManifestBatchKind.STRING, "android.permission.INTERNET",
                    "android.permission.ONE", 39
                ),
                ManifestBatchEdit(
                    "permission", null, -1, "android.permission.INTERNET",
                    ManifestBatchKind.STRING, "android.permission.INTERNET",
                    "android.permission.TWO", 39
                )
            )
        )
        assertEquals(mapOf(1 to BatchValueError.CONFLICT), errors)
        assertArrayEquals("nothing may be written on conflict", original, file.readBytes())
        assertFalse("no backup when validation fails", manifestBackupFile(file).exists())
    }

    @Test
    fun batchSharedPermissionSameValueWritesOnce() {
        val original = buildSharedPermissionManifest()
        val file = writeManifest(original, "batch-permission-shared.xml")
        val errors = saveManifestBatch(
            file,
            listOf(
                ManifestBatchEdit(
                    "permission", null, -1, "android.permission.INTERNET",
                    ManifestBatchKind.STRING, "android.permission.INTERNET",
                    "android.permission.RENAMED", 39
                ),
                ManifestBatchEdit(
                    "permission", null, -1, "android.permission.INTERNET",
                    ManifestBatchKind.STRING, "android.permission.INTERNET",
                    "android.permission.RENAMED", 39
                )
            )
        )
        assertTrue("errors: $errors", errors.isEmpty())
        assertEquals(
            listOf("android.permission.RENAMED"),
            readManifestData(file).permissions.map { it.name }
        )
        assertTrue(restoreManifestBackup(file))
        assertArrayEquals(original, file.readBytes())
    }

    // ---- basic-info string batch (v0.1.75) ----

    @Test
    fun batchEditsBasicStringsAtOnce() {
        for (utf8 in listOf(false, true)) {
            val original = buildBatchManifest(utf8)
            val file = writeManifest(original, "batch-basic-string-$utf8.xml")
            assertBatchFixture(readManifestData(file))
            val errors = saveManifestBatch(
                file,
                listOf(
                    ManifestBatchEdit(
                        "basicString", null, -1, "Package name",
                        ManifestBatchKind.STRING, "com.example.test",
                        "com.example.batch", 4
                    ),
                    ManifestBatchEdit(
                        "basicString", null, -1, "Version name",
                        ManifestBatchKind.STRING, "1.2.3",
                        "9.9.9-batch-longer-value", 6
                    ),
                    ManifestBatchEdit(
                        "basicString", null, -1, "App label",
                        ManifestBatchKind.STRING, "Test App",
                        "Batch App", 10
                    )
                )
            )
            assertTrue("errors: $errors", errors.isEmpty())
            val after = readManifestData(file)
            assertEquals("com.example.batch", after.basic.packageName)
            assertEquals("9.9.9-batch-longer-value", after.basic.versionName)
            assertEquals("Batch App", after.basic.appLabel)
            // The version name is longer than the original, so the
            // pool was rebuilt mid-batch — the label after it must
            // still land on the right slot.
            verifyManifestStructure(file.readBytes())
            assertTrue(restoreManifestBackup(file))
            assertArrayEquals(original, file.readBytes())
        }
    }

    @Test
    fun batchBasicStringEmptyBlocksWholeBatch() {
        val original = buildBatchManifest(true)
        val file = writeManifest(original, "batch-basic-string-empty.xml")
        assertBatchFixture(readManifestData(file))
        val errors = saveManifestBatch(
            file,
            listOf(
                ManifestBatchEdit(
                    "basicString", null, -1, "Package name",
                    ManifestBatchKind.STRING, "com.example.test",
                    "com.example.ok", 4
                ),
                ManifestBatchEdit(
                    "basicString", null, -1, "Version name",
                    ManifestBatchKind.STRING, "1.2.3", "", 6
                )
            )
        )
        assertEquals(mapOf(1 to BatchValueError.EMPTY), errors)
        assertArrayEquals("nothing may be written when one item fails", original, file.readBytes())
        assertFalse("no backup when validation fails", manifestBackupFile(file).exists())
    }

    @Test
    fun batchBasicStringTooLongBlocksWholeBatch() {
        val original = buildBatchManifest(true)
        val file = writeManifest(original, "batch-basic-string-long.xml")
        assertBatchFixture(readManifestData(file))
        val errors = saveManifestBatch(
            file,
            listOf(
                ManifestBatchEdit(
                    "basicString", null, -1, "Package name",
                    ManifestBatchKind.STRING, "com.example.test",
                    "com.example.ok", 4
                ),
                ManifestBatchEdit(
                    "basicString", null, -1, "Version name",
                    ManifestBatchKind.STRING, "1.2.3", "x".repeat(32768), 6
                )
            )
        )
        assertEquals(mapOf(1 to BatchValueError.TOO_LONG), errors)
        assertArrayEquals("nothing may be written when one item fails", original, file.readBytes())
        assertFalse("no backup when validation fails", manifestBackupFile(file).exists())
    }

    @Test
    fun batchBasicStringMixedWithNumeric() {
        val original = buildBatchManifest(true)
        val file = writeManifest(original, "batch-basic-string-mixed.xml")
        assertBatchFixture(readManifestData(file))
        val errors = saveManifestBatch(
            file,
            listOf(
                ManifestBatchEdit(
                    "basicString", null, -1, "Package name",
                    ManifestBatchKind.STRING, "com.example.test",
                    "com.example.batch", 4
                ),
                ManifestBatchEdit(
                    "basic", null, -1, "Version code",
                    ManifestBatchKind.INT, "42", "43",
                    field = "versionCode"
                )
            )
        )
        assertTrue("errors: $errors", errors.isEmpty())
        val after = readManifestData(file)
        assertEquals("com.example.batch", after.basic.packageName)
        assertEquals(43, after.basic.versionCode)
        verifyManifestStructure(file.readBytes())
        assertTrue(restoreManifestBackup(file))
        assertArrayEquals(original, file.readBytes())
    }

    @Test
    fun batchBasicStringItemsSnapshotFromSelection() {
        val original = buildBatchManifest(true)
        val file = writeManifest(original, "batch-basic-string-snapshot.xml")
        val data = readManifestData(file)
        val items = manifestBasicStringBatchItems(
            data,
            linkedSetOf("packageName", "versionName", "appLabel"),
            mapOf(
                "packageName" to "Package name",
                "versionName" to "Version name",
                "appLabel" to "App label"
            )
        )
        assertEquals(3, items.size)
        assertEquals(
            listOf("Package name", "Version name", "App label"),
            items.map { it.name }
        )
        assertEquals(
            listOf("com.example.test", "1.2.3", "Test App"),
            items.map { it.oldValue }
        )
        assertEquals(listOf(4, 6, 10), items.map { it.valuePoolIndex })
        assertTrue(items.all { it.layer == "basicString" })
        assertTrue(items.all { it.kind == ManifestBatchKind.STRING })
        // A stale field is skipped, not crashed on.
        assertTrue(
            manifestBasicStringBatchItems(
                data, setOf("packageName", "noSuchField"),
                mapOf("packageName" to "Package name")
            ).map { it.name } == listOf("Package name")
        )
    }

    /** Package name and version name sharing one pool slot
     *  (v0.1.75): both attributes point at pool 4
     *  ("com.example.test"), so the two rows are one slot. Two
     *  different new values cannot both land; the same new value
     *  is written once and both read it. */
    private fun buildSharedBasicStringManifest(): ByteArray {
        val body = ByteArrayOutputStream()
        body.write(manifestStringPoolChunk(batchStrings, true))
        startNamespace(body, 1, 0)
        startElement(
            body, 2, listOf(
                Attr(-1, 3, 0x03, 4),
                Attr(0, 5, 0x10, 42),
                strAttr(7, 4)
            )
        )
        startElement(body, 8, listOf(strAttr(9, 10)))
        endElement(body, 8)
        endElement(body, 2)
        endNamespace(body, 1, 0)

        val out = ByteArrayOutputStream()
        val total = 8 + body.size()
        chunkHeader(out, 0x0003, 8, total)
        out.write(body.toByteArray())
        return out.toByteArray()
    }

    @Test
    fun batchSharedBasicStringConflictBlocksWholeBatch() {
        val original = buildSharedBasicStringManifest()
        val file = writeManifest(original, "batch-basic-string-shared-conflict.xml")
        val data = readManifestData(file)
        assertEquals("com.example.test", data.basic.packageName)
        assertEquals("com.example.test", data.basic.versionName)
        assertEquals(4, data.basic.packagePoolIndex)
        assertEquals(4, data.basic.versionNamePoolIndex)
        val errors = saveManifestBatch(
            file,
            listOf(
                ManifestBatchEdit(
                    "basicString", null, -1, "Package name",
                    ManifestBatchKind.STRING, "com.example.test",
                    "com.example.one", 4
                ),
                ManifestBatchEdit(
                    "basicString", null, -1, "Version name",
                    ManifestBatchKind.STRING, "com.example.test",
                    "com.example.two", 4
                )
            )
        )
        assertEquals(mapOf(1 to BatchValueError.CONFLICT), errors)
        assertArrayEquals("nothing may be written on conflict", original, file.readBytes())
        assertFalse("no backup when validation fails", manifestBackupFile(file).exists())
    }

    @Test
    fun batchSharedBasicStringSameValueWritesOnce() {
        val original = buildSharedBasicStringManifest()
        val file = writeManifest(original, "batch-basic-string-shared.xml")
        val errors = saveManifestBatch(
            file,
            listOf(
                ManifestBatchEdit(
                    "basicString", null, -1, "Package name",
                    ManifestBatchKind.STRING, "com.example.test",
                    "com.example.shared", 4
                ),
                ManifestBatchEdit(
                    "basicString", null, -1, "Version name",
                    ManifestBatchKind.STRING, "com.example.test",
                    "com.example.shared", 4
                )
            )
        )
        assertTrue("errors: $errors", errors.isEmpty())
        val after = readManifestData(file)
        assertEquals("com.example.shared", after.basic.packageName)
        assertEquals("com.example.shared", after.basic.versionName)
        assertTrue(restoreManifestBackup(file))
        assertArrayEquals(original, file.readBytes())
    }

    // ---- meta-data / intent-filter name batch (v0.1.77) ----

    /** A meta-data name item, as the batch page builder makes it. */
    private fun metaNameItem(
        layer: String, componentName: String?, index: Int,
        oldName: String, newName: String, poolIndex: Int,
        groupType: String? = null
    ) = ManifestBatchEdit(
        layer, componentName, index, oldName,
        ManifestBatchKind.NAME, oldName, newName, poolIndex,
        groupType = groupType
    )

    /** An intent-filter child name item, as the batch page builder makes it. */
    private fun filterNameItem(
        componentName: String, filterIndex: Int, childIndex: Int,
        kind: String, oldValue: String, newValue: String, poolIndex: Int
    ) = ManifestBatchEdit(
        "filterChild", componentName, childIndex, oldValue,
        ManifestBatchKind.NAME, oldValue, newValue, poolIndex,
        groupType = "Activity", filterIndex = filterIndex,
        childKind = kind
    )

    @Test
    fun batchRenamesMetaNamesOnAllThreeLayers() {
        for (utf8 in listOf(false, true)) {
            val original = buildBatchManifest(utf8)
            val file = writeManifest(original, "batch-names-$utf8.xml")
            assertBatchFixture(readManifestData(file))
            val errors = saveManifestBatch(
                file,
                listOf(
                    metaNameItem(
                        "manifest", null, 0,
                        "com.example.TOP_STR", "com.example.TOP_STR2", 21
                    ),
                    metaNameItem(
                        "application", null, 0,
                        "com.example.APP_STR", "com.example.APP_STR2", 17
                    ),
                    metaNameItem(
                        "component", ".MainActivity", 1,
                        "com.example.SHARED", "com.example.SHARED2", 27,
                        groupType = "Activity"
                    )
                )
            )
            assertTrue("errors: $errors", errors.isEmpty())
            val after = readManifestData(file)
            assertEquals(
                listOf("com.example.TOP_STR2", "com.example.TOP_INT", "com.example.TOP_BOOL"),
                after.manifestMetaData.map { it.name }
            )
            // The values are untouched by a rename.
            assertEquals("top-hello", after.manifestMetaData[0].value)
            assertEquals(
                listOf("com.example.APP_STR2", "com.example.APP_INT", "com.example.APP_BOOL"),
                after.applicationMetaData.map { it.name }
            )
            assertEquals("app-hello", after.applicationMetaData[0].value)
            val component = after.groups.flatMap { it.components }
                .single { it.name == ".MainActivity" }
            assertEquals(
                listOf(
                    "com.example.KEY", "com.example.SHARED2",
                    "com.example.SHARED", "com.example.SHARED",
                    "com.example.KEY_INT", "com.example.KEY_BOOL"
                ),
                component.metaData.map { it.name }
            )
            assertEquals("shared-one", component.metaData[1].value)
            verifyManifestStructure(file.readBytes())
            assertTrue(restoreManifestBackup(file))
            assertArrayEquals(original, file.readBytes())
        }
    }

    @Test
    fun batchRenamesFilterChildren() {
        for (utf8 in listOf(false, true)) {
            val original = buildBatchManifest(utf8)
            val file = writeManifest(original, "batch-filter-names-$utf8.xml")
            assertBatchFixture(readManifestData(file))
            val errors = saveManifestBatch(
                file,
                listOf(
                    filterNameItem(
                        ".MainActivity", 0, 0, "action",
                        "android.intent.action.MAIN",
                        "android.intent.action.SEND", 44
                    ),
                    filterNameItem(
                        ".MainActivity", 0, 2, "category",
                        "android.intent.category.LAUNCHER",
                        "android.intent.category.HOME", 46
                    ),
                    filterNameItem(
                        ".MainActivity", 1, 0, "action",
                        "android.intent.action.VIEW",
                        "android.intent.action.PICK", 45
                    )
                )
            )
            assertTrue("errors: $errors", errors.isEmpty())
            val component = readManifestData(file).groups.flatMap { it.components }
                .single { it.name == ".MainActivity" }
            assertEquals(
                listOf(
                    "android.intent.action.SEND", "android.intent.action.VIEW",
                    "android.intent.category.HOME"
                ),
                component.intentFilters[0].children.map { it.value }
            )
            assertEquals(
                listOf(
                    "android.intent.action.PICK",
                    "android.intent.category.DEFAULT", "scheme=https",
                    "scheme=https, host=example.com"
                ),
                component.intentFilters[1].children.map { it.value }
            )
            verifyManifestStructure(file.readBytes())
            assertTrue(restoreManifestBackup(file))
            assertArrayEquals(original, file.readBytes())
        }
    }

    @Test
    fun batchRenamesMetaNamesAndFilterChildrenTogether() {
        val original = buildBatchManifest(true)
        val file = writeManifest(original, "batch-names-mixed.xml")
        assertBatchFixture(readManifestData(file))
        val errors = saveManifestBatch(
            file,
            listOf(
                metaNameItem(
                    "manifest", null, 2,
                    "com.example.TOP_BOOL", "com.example.TOP_BOOL2", 24
                ),
                metaNameItem(
                    "component", ".MainActivity", 0,
                    "com.example.KEY", "com.example.KEY2", 25,
                    groupType = "Activity"
                ),
                filterNameItem(
                    ".MainActivity", 1, 1, "category",
                    "android.intent.category.DEFAULT",
                    "android.intent.category.BROWSABLE", 47
                )
            )
        )
        assertTrue("errors: $errors", errors.isEmpty())
        val after = readManifestData(file)
        assertEquals("com.example.TOP_BOOL2", after.manifestMetaData[2].name)
        val component = after.groups.flatMap { it.components }
            .single { it.name == ".MainActivity" }
        assertEquals("com.example.KEY2", component.metaData[0].name)
        assertEquals(
            "android.intent.category.BROWSABLE",
            component.intentFilters[1].children[1].value
        )
        verifyManifestStructure(file.readBytes())
        assertTrue(restoreManifestBackup(file))
        assertArrayEquals(original, file.readBytes())
    }

    @Test
    fun batchNameEmptyBlocksWholeBatch() {
        val original = buildBatchManifest(true)
        val file = writeManifest(original, "batch-names-empty.xml")
        assertBatchFixture(readManifestData(file))
        val errors = saveManifestBatch(
            file,
            listOf(
                metaNameItem(
                    "component", ".MainActivity", 0,
                    "com.example.KEY", "com.example.KEY2", 25,
                    groupType = "Activity"
                ),
                metaNameItem(
                    "manifest", null, 0,
                    "com.example.TOP_STR", "", 21
                )
            )
        )
        assertEquals(mapOf(1 to BatchValueError.EMPTY), errors)
        assertArrayEquals("nothing may be written when one item fails", original, file.readBytes())
        assertFalse("no backup when validation fails", manifestBackupFile(file).exists())
    }

    @Test
    fun batchNameTooLongBlocksWholeBatch() {
        val original = buildBatchManifest(true)
        val file = writeManifest(original, "batch-names-long.xml")
        assertBatchFixture(readManifestData(file))
        val errors = saveManifestBatch(
            file,
            listOf(
                metaNameItem(
                    "manifest", null, 0,
                    "com.example.TOP_STR", "x".repeat(32768), 21
                )
            )
        )
        assertEquals(mapOf(0 to BatchValueError.TOO_LONG), errors)
        assertArrayEquals("nothing may be written when one item fails", original, file.readBytes())
        assertFalse("no backup when validation fails", manifestBackupFile(file).exists())
    }

    @Test
    fun batchNameSharedPoolConflictBlocksWholeBatch() {
        // The two SHARED entries share name slot 27: two different
        // new values cannot both land under one journal key.
        val original = buildBatchManifest(true)
        val file = writeManifest(original, "batch-names-shared-conflict.xml")
        assertBatchFixture(readManifestData(file))
        val errors = saveManifestBatch(
            file,
            listOf(
                metaNameItem(
                    "component", ".MainActivity", 1,
                    "com.example.SHARED", "com.example.ONE", 27,
                    groupType = "Activity"
                ),
                metaNameItem(
                    "component", ".MainActivity", 2,
                    "com.example.SHARED", "com.example.TWO", 27,
                    groupType = "Activity"
                )
            )
        )
        assertEquals(mapOf(1 to BatchValueError.CONFLICT), errors)
        assertArrayEquals("nothing may be written on conflict", original, file.readBytes())
        assertFalse("no backup when validation fails", manifestBackupFile(file).exists())
    }

    @Test
    fun batchNameSharedPoolSameValueWritesBoth() {
        // The same slot, the same new value: each pointer is
        // rewritten, both entries read the new name — and the
        // third SHARED entry, not in the batch, keeps the old one.
        val original = buildBatchManifest(true)
        val file = writeManifest(original, "batch-names-shared.xml")
        assertBatchFixture(readManifestData(file))
        val errors = saveManifestBatch(
            file,
            listOf(
                metaNameItem(
                    "component", ".MainActivity", 1,
                    "com.example.SHARED", "com.example.SHARED2", 27,
                    groupType = "Activity"
                ),
                metaNameItem(
                    "component", ".MainActivity", 2,
                    "com.example.SHARED", "com.example.SHARED2", 27,
                    groupType = "Activity"
                )
            )
        )
        assertTrue("errors: $errors", errors.isEmpty())
        val component = readManifestData(file).groups.flatMap { it.components }
            .single { it.name == ".MainActivity" }
        assertEquals(
            listOf(
                "com.example.KEY", "com.example.SHARED2",
                "com.example.SHARED2", "com.example.SHARED",
                "com.example.KEY_INT", "com.example.KEY_BOOL"
            ),
            component.metaData.map { it.name }
        )
        assertEquals(
            listOf("hello", "shared-one", "shared-two", "shared-one"),
            component.metaData.take(4).map { it.value }
        )
        verifyManifestStructure(file.readBytes())
        assertTrue(restoreManifestBackup(file))
        assertArrayEquals(original, file.readBytes())
    }

    @Test
    fun batchNameDuplicateBlocksWholeBatch() {
        // A: two actions in one filter take the same new name.
        var original = buildBatchManifest(true)
        var file = writeManifest(original, "batch-names-dup-a.xml")
        var errors = saveManifestBatch(
            file,
            listOf(
                filterNameItem(
                    ".MainActivity", 0, 0, "action",
                    "android.intent.action.MAIN",
                    "android.intent.action.SEND", 44
                ),
                filterNameItem(
                    ".MainActivity", 0, 1, "action",
                    "android.intent.action.VIEW",
                    "android.intent.action.SEND", 45
                )
            )
        )
        assertEquals(mapOf(1 to BatchValueError.DUPLICATE), errors)
        assertArrayEquals("nothing may be written on duplicate", original, file.readBytes())
        assertFalse("no backup when validation fails", manifestBackupFile(file).exists())
        // B: two meta names in one list take the same new name.
        original = buildBatchManifest(true)
        file = writeManifest(original, "batch-names-dup-b.xml")
        errors = saveManifestBatch(
            file,
            listOf(
                metaNameItem(
                    "manifest", null, 0,
                    "com.example.TOP_STR", "com.example.X", 21
                ),
                metaNameItem(
                    "manifest", null, 1,
                    "com.example.TOP_INT", "com.example.X", 23
                )
            )
        )
        assertEquals(mapOf(1 to BatchValueError.DUPLICATE), errors)
        assertArrayEquals("nothing may be written on duplicate", original, file.readBytes())
        assertFalse("no backup when validation fails", manifestBackupFile(file).exists())
        // C: a new name colliding with an unselected sibling.
        original = buildBatchManifest(true)
        file = writeManifest(original, "batch-names-dup-c.xml")
        errors = saveManifestBatch(
            file,
            listOf(
                filterNameItem(
                    ".MainActivity", 0, 0, "action",
                    "android.intent.action.MAIN",
                    "android.intent.action.VIEW", 44
                )
            )
        )
        assertEquals(mapOf(0 to BatchValueError.DUPLICATE), errors)
        assertArrayEquals("nothing may be written on duplicate", original, file.readBytes())
        assertFalse("no backup when validation fails", manifestBackupFile(file).exists())
    }

    @Test
    fun batchNameSwapBlocked() {
        // [MAIN→VIEW, VIEW→MAIN] needs two batches: in one batch
        // each new name collides with the other's current name.
        val original = buildBatchManifest(true)
        val file = writeManifest(original, "batch-names-swap.xml")
        val errors = saveManifestBatch(
            file,
            listOf(
                filterNameItem(
                    ".MainActivity", 0, 0, "action",
                    "android.intent.action.MAIN",
                    "android.intent.action.VIEW", 44
                ),
                filterNameItem(
                    ".MainActivity", 0, 1, "action",
                    "android.intent.action.VIEW",
                    "android.intent.action.MAIN", 45
                )
            )
        )
        assertEquals(
            mapOf(0 to BatchValueError.DUPLICATE, 1 to BatchValueError.DUPLICATE),
            errors
        )
        assertArrayEquals("nothing may be written on duplicate", original, file.readBytes())
        assertFalse("no backup when validation fails", manifestBackupFile(file).exists())
    }

    @Test
    fun batchNameItemsSnapshotFromSelection() {
        val original = buildBatchManifest(true)
        val file = writeManifest(original, "batch-names-snapshot.xml")
        val data = readManifestData(file)
        val metaItems = manifestMetaDataNameBatchItems(
            data, linkedSetOf(
                Triple("manifest", null, 2),
                Triple("application", null, 0),
                Triple("component", ".MainActivity", 1),
                Triple("component", ".MainActivity", 5)
            )
        )
        assertEquals(4, metaItems.size)
        assertEquals(
            listOf(
                "com.example.TOP_BOOL", "com.example.APP_STR",
                "com.example.SHARED", "com.example.KEY_BOOL"
            ),
            metaItems.map { it.oldValue }
        )
        assertEquals(listOf(24, 17, 27, 31), metaItems.map { it.valuePoolIndex })
        assertEquals(
            listOf("manifest", "application", "component", "component"),
            metaItems.map { it.layer }
        )
        assertTrue(metaItems.all { it.kind == ManifestBatchKind.NAME })
        // A stale selection is skipped, not crashed on.
        assertTrue(
            manifestMetaDataNameBatchItems(
                data, setOf(Triple("manifest", null, 9))
            ).isEmpty()
        )
        val filterItems = manifestFilterChildBatchItems(
            data, linkedSetOf(
                ManifestFilterTarget("Activity", ".MainActivity", 0) to 0,
                ManifestFilterTarget("Activity", ".MainActivity", 0) to 2,
                ManifestFilterTarget("Activity", ".MainActivity", 1) to 0,
                // The data child has no name: skipped.
                ManifestFilterTarget("Activity", ".MainActivity", 1) to 2
            )
        )
        assertEquals(3, filterItems.size)
        assertEquals(
            listOf(
                "android.intent.action.MAIN",
                "android.intent.category.LAUNCHER",
                "android.intent.action.VIEW"
            ),
            filterItems.map { it.oldValue }
        )
        assertEquals(listOf(44, 46, 45), filterItems.map { it.valuePoolIndex })
        assertEquals(
            listOf(
                "MainActivity · intent-filter 1 · action",
                "MainActivity · intent-filter 1 · category",
                "MainActivity · intent-filter 2 · action"
            ),
            filterItems.map { it.recordLabel }
        )
        assertTrue(filterItems.all { it.layer == "filterChild" })
        // A stale child index is skipped, not crashed on.
        assertTrue(
            manifestFilterChildBatchItems(
                data,
                setOf(ManifestFilterTarget("Activity", ".MainActivity", 0) to 9)
            ).isEmpty()
        )
    }

    @Test
    fun batchNameRestoreReturnsOriginalBytes() {
        val original = buildBatchManifest(true)
        val file = writeManifest(original, "batch-names-restore.xml")
        val errors = saveManifestBatch(
            file,
            listOf(
                metaNameItem(
                    "component", ".MainActivity", 0,
                    "com.example.KEY", "com.example.KEY2", 25,
                    groupType = "Activity"
                ),
                filterNameItem(
                    ".MainActivity", 0, 0, "action",
                    "android.intent.action.MAIN",
                    "android.intent.action.SEND", 44
                )
            )
        )
        assertTrue("errors: $errors", errors.isEmpty())
        assertTrue(restoreManifestBackup(file))
        assertArrayEquals(original, file.readBytes())
    }

    // ---- intent-filter data batch (v0.1.79) ----

    /** An edited data item, as the batch page builds it from the
     *  builder's snapshot: the new attribute list replaces the
     *  old snapshot, and the new display line replaces the new
     *  value. [values] are attribute name -> new text; a name
     *  absent from [values] keeps its old value, an empty text
     *  drops the attribute. */
    private fun editedData(
        item: ManifestBatchEdit,
        vararg values: Pair<String, String>
    ): ManifestBatchEdit {
        val map = item.dataAttrs.associate { it.name to it.value } + values.toMap()
        val edits = manifestFilterDataAttrNames.mapNotNull { name ->
            map[name]?.takeIf { it.isNotEmpty() }?.let { value ->
                val original = item.dataAttrs.find { it.name == name }
                ManifestDataEdit(
                    name, value, original?.dataType ?: 0x03, original?.data ?: -1
                )
            }
        }
        return item.copy(
            newValue = manifestDataValuesDisplayLine(map),
            dataAttrs = edits
        )
    }

    private fun dataSelection(): Set<Pair<ManifestFilterTarget, Int>> {
        return linkedSetOf(
            ManifestFilterTarget("Activity", ".MainActivity", 1) to 2,
            ManifestFilterTarget("Activity", ".MainActivity", 1) to 3
        )
    }

    private fun dataLines(file: File): List<String> {
        val data = readManifestData(file)
        val component = data.groups.flatMap { it.components }
            .single { it.name == ".MainActivity" }
        return component.intentFilters[1].children
            .filter { it.kind == "data" }.map { it.value }
    }

    @Test
    fun batchDataItemsSnapshotFromSelection() {
        val original = buildBatchManifest(true)
        val file = writeManifest(original, "batch-data-snapshot.xml")
        val data = readManifestData(file)
        val items = manifestFilterDataBatchItems(data, dataSelection())
        assertEquals(2, items.size)
        assertEquals(
            listOf("scheme=https", "scheme=https, host=example.com"),
            items.map { it.oldValue }
        )
        assertTrue(items.all { it.kind == ManifestBatchKind.DATA })
        assertTrue(items.all { it.layer == "filterData" })
        assertEquals(
            listOf(
                "MainActivity · intent-filter 2 · data",
                "MainActivity · intent-filter 2 · data"
            ),
            items.map { it.recordLabel }
        )
        assertEquals(
            listOf(listOf("scheme"), listOf("scheme", "host")),
            items.map { item -> item.dataAttrs.map { it.name } }
        )
        assertEquals(
            listOf(50, 50),
            items.map { item -> item.dataAttrs.first().data }
        )
        // An action child is not a data row: skipped.
        assertTrue(
            manifestFilterDataBatchItems(
                data,
                setOf(ManifestFilterTarget("Activity", ".MainActivity", 1) to 0)
            ).isEmpty()
        )
        // A stale child index is skipped, not crashed on.
        assertTrue(
            manifestFilterDataBatchItems(
                data,
                setOf(ManifestFilterTarget("Activity", ".MainActivity", 1) to 9)
            ).isEmpty()
        )
    }

    @Test
    fun batchRewritesTwoDataAtOnce() {
        for (utf8 in listOf(false, true)) {
            val original = buildBatchManifest(utf8)
            val file = writeManifest(original, "batch-data-two-$utf8.xml")
            assertBatchFixture(readManifestData(file))
            val data = readManifestData(file)
            val items = manifestFilterDataBatchItems(data, dataSelection())
            val edited = listOf(
                // Grow: scheme only -> scheme + host + port.
                editedData(
                    items[0],
                    "scheme" to "http", "host" to "example.org", "port" to "9090"
                ),
                // Shrink: scheme + host -> host only.
                editedData(items[1], "scheme" to "", "host" to "example.net")
            )
            val errors = saveManifestBatch(file, edited)
            assertTrue("errors: $errors", errors.isEmpty())
            assertEquals(
                listOf(
                    "scheme=http, host=example.org, port=9090",
                    "host=example.net"
                ),
                dataLines(file)
            )
            // Everything else in the filter and the manifest is
            // untouched: actions, categories, meta-data, basic info.
            val after = readManifestData(file)
            val component = after.groups.flatMap { it.components }
                .single { it.name == ".MainActivity" }
            assertEquals(
                listOf(
                    "android.intent.action.MAIN", "android.intent.action.VIEW",
                    "android.intent.category.LAUNCHER"
                ),
                component.intentFilters[0].children.map { it.value }
            )
            assertEquals(
                listOf("android.intent.action.VIEW", "android.intent.category.DEFAULT"),
                component.intentFilters[1].children
                    .filter { it.kind != "data" }.map { it.value }
            )
            assertEquals(
                listOf("top-hello", "43", "false"),
                after.manifestMetaData.map { it.value }
            )
            assertEquals("com.example.test", after.basic.packageName)
            verifyManifestStructure(file.readBytes())
        }
    }

    @Test
    fun batchDataEmptyBlocksWholeBatch() {
        val original = buildBatchManifest(true)
        val file = writeManifest(original, "batch-data-empty.xml")
        val data = readManifestData(file)
        val items = manifestFilterDataBatchItems(data, dataSelection())
        val edited = listOf(
            editedData(items[0], "scheme" to "http"),
            // Cleared to no attributes at all.
            editedData(items[1], "scheme" to "", "host" to "")
        )
        val errors = saveManifestBatch(file, edited)
        assertEquals(mapOf(1 to BatchValueError.EMPTY), errors)
        assertArrayEquals("nothing may be written when one item fails", original, file.readBytes())
        assertFalse("no backup when validation fails", manifestBackupFile(file).exists())
    }

    @Test
    fun batchDataTooLongBlocksWholeBatch() {
        val original = buildBatchManifest(true)
        val file = writeManifest(original, "batch-data-long.xml")
        val data = readManifestData(file)
        val items = manifestFilterDataBatchItems(data, dataSelection())
        val edited = listOf(
            editedData(items[0], "scheme" to "http"),
            editedData(items[1], "host" to "x".repeat(32768))
        )
        val errors = saveManifestBatch(file, edited)
        assertEquals(mapOf(1 to BatchValueError.TOO_LONG), errors)
        assertArrayEquals("nothing may be written when one item fails", original, file.readBytes())
        assertFalse("no backup when validation fails", manifestBackupFile(file).exists())
    }

    @Test
    fun batchDataUtf16LongValueAllowed() {
        val original = buildBatchManifest(false)
        val file = writeManifest(original, "batch-data-utf16-long.xml")
        val data = readManifestData(file)
        val items = manifestFilterDataBatchItems(data, dataSelection())
        val longHost = "y".repeat(40000)
        val edited = listOf(editedData(items[0], "host" to longHost))
        val errors = saveManifestBatch(file, edited)
        assertTrue("errors: $errors", errors.isEmpty())
        assertEquals(
            listOf("scheme=https, host=$longHost", "scheme=https, host=example.com"),
            dataLines(file)
        )
    }

    @Test
    fun batchDataDuplicateBlocksWholeBatch() {
        // A: a new line colliding with an unselected sibling's line.
        val original = buildBatchManifest(true)
        val file = writeManifest(original, "batch-data-dup-a.xml")
        val data = readManifestData(file)
        val items = manifestFilterDataBatchItems(data, dataSelection())
        val edited = listOf(
            editedData(items[0], "host" to "example.com")
        )
        val errors = saveManifestBatch(file, edited)
        assertEquals(mapOf(0 to BatchValueError.DUPLICATE), errors)
        assertArrayEquals("nothing may be written on duplicate", original, file.readBytes())
        assertFalse("no backup when validation fails", manifestBackupFile(file).exists())
        // B: two items in one batch take the same new line.
        val originalB = buildBatchManifest(true)
        val fileB = writeManifest(originalB, "batch-data-dup-b.xml")
        val dataB = readManifestData(fileB)
        val itemsB = manifestFilterDataBatchItems(dataB, dataSelection())
        val editedB = listOf(
            editedData(itemsB[0], "scheme" to "ftp", "host" to "example.org"),
            editedData(itemsB[1], "scheme" to "ftp", "host" to "example.org")
        )
        val errorsB = saveManifestBatch(fileB, editedB)
        assertEquals(mapOf(1 to BatchValueError.DUPLICATE), errorsB)
        assertArrayEquals("nothing may be written on duplicate", originalB, fileB.readBytes())
        assertFalse("no backup when validation fails", manifestBackupFile(fileB).exists())
    }

    @Test
    fun batchDataSwapBlocked() {
        // [A→B, B→A] needs two batches: each new line already
        // exists in the filter, and the parser dedupes identical
        // children on re-read (ManFilterBuilder.build) — after
        // the first write the second item would be unlocatable.
        val original = buildBatchManifest(true)
        val file = writeManifest(original, "batch-data-swap.xml")
        val data = readManifestData(file)
        val items = manifestFilterDataBatchItems(data, dataSelection())
        val edited = listOf(
            editedData(items[0], "host" to "example.com"),
            editedData(items[1], "scheme" to "https", "host" to "")
        )
        // items[0] becomes "scheme=https, host=example.com"
        // (items[1]'s old line); items[1] becomes "scheme=https"
        // (items[0]'s old line).
        assertEquals("scheme=https, host=example.com", edited[0].newValue)
        assertEquals("scheme=https", edited[1].newValue)
        val errors = saveManifestBatch(file, edited)
        assertEquals(
            mapOf(0 to BatchValueError.DUPLICATE, 1 to BatchValueError.DUPLICATE),
            errors
        )
        assertArrayEquals("nothing may be written on duplicate", original, file.readBytes())
        assertFalse("no backup when validation fails", manifestBackupFile(file).exists())
    }

    @Test
    fun batchDataSkipsUnchangedItems() {
        val original = buildBatchManifest(true)
        val file = writeManifest(original, "batch-data-unchanged.xml")
        val data = readManifestData(file)
        val items = manifestFilterDataBatchItems(data, dataSelection())
        val edited = listOf(
            editedData(items[0], "scheme" to "http"),
            items[1]
        )
        val errors = saveManifestBatch(file, edited)
        assertTrue("errors: $errors", errors.isEmpty())
        assertEquals(
            listOf("scheme=http", "scheme=https, host=example.com"),
            dataLines(file)
        )
    }

    @Test
    fun batchDataRestoreReturnsOriginalBytes() {
        val original = buildBatchManifest(true)
        val file = writeManifest(original, "batch-data-restore.xml")
        val data = readManifestData(file)
        val items = manifestFilterDataBatchItems(data, dataSelection())
        val edited = listOf(
            editedData(items[0], "scheme" to "http", "host" to "example.org"),
            editedData(items[1], "port" to "8080", "mimeType" to "text/plain")
        )
        val errors = saveManifestBatch(file, edited)
        assertTrue("errors: $errors", errors.isEmpty())
        assertFalse("edited bytes must differ", original.contentEquals(file.readBytes()))
        assertTrue(restoreManifestBackup(file))
        assertArrayEquals(original, file.readBytes())
    }

    private fun dataLinesInFilter(file: File, filterIndex: Int): List<String> {
        val data = readManifestData(file)
        val component = data.groups.flatMap { it.components }
            .single { it.name == ".MainActivity" }
        return component.intentFilters[filterIndex].children
            .filter { it.kind == "data" }.map { it.value }
    }

    @Test
    fun batchAddDataTargetsInManifestOrder() {
        val original = buildBatchManifest(true)
        val file = writeManifest(original, "batch-add-targets.xml")
        val data = readManifestData(file)
        // Selected in the opposite order — the result still
        // follows the manifest's own order, filter 0 before
        // filter 1.
        val targets = manifestFilterAddDataTargets(
            data,
            linkedSetOf(
                ManifestFilterTarget("Activity", ".MainActivity", 1),
                ManifestFilterTarget("Activity", ".MainActivity", 0)
            )
        )
        assertEquals(
            listOf(
                ManifestFilterTarget("Activity", ".MainActivity", 0),
                ManifestFilterTarget("Activity", ".MainActivity", 1)
            ),
            targets
        )
        // A stale filter index is skipped, not crashed on.
        assertTrue(
            manifestFilterAddDataTargets(
                data,
                setOf(ManifestFilterTarget("Activity", ".MainActivity", 5))
            ).isEmpty()
        )
        assertTrue(manifestFilterAddDataTargets(data, emptySet()).isEmpty())
    }

    @Test
    fun batchAddsOneDataToTwoFiltersAtOnce() {
        for (utf8 in listOf(false, true)) {
            val original = buildBatchManifest(utf8)
            val file = writeManifest(original, "batch-add-two-$utf8.xml")
            assertBatchFixture(readManifestData(file))
            val data = readManifestData(file)
            val targets = manifestFilterAddDataTargets(
                data,
                setOf(
                    ManifestFilterTarget("Activity", ".MainActivity", 0),
                    ManifestFilterTarget("Activity", ".MainActivity", 1)
                )
            )
            assertEquals(2, targets.size)
            val errors = saveManifestBatchAddData(
                file, targets,
                listOf("scheme" to "ftp", "host" to "example.org")
            )
            assertTrue("errors: $errors", errors.isEmpty())
            // Filter 0 had no data at all; filter 1 gains a third.
            assertEquals(
                listOf("scheme=ftp, host=example.org"),
                dataLinesInFilter(file, 0)
            )
            assertEquals(
                listOf(
                    "scheme=https",
                    "scheme=https, host=example.com",
                    "scheme=ftp, host=example.org"
                ),
                dataLinesInFilter(file, 1)
            )
            // Everything else in the manifest is untouched.
            val after = readManifestData(file)
            val component = after.groups.flatMap { it.components }
                .single { it.name == ".MainActivity" }
            assertEquals(
                listOf(
                    "android.intent.action.MAIN", "android.intent.action.VIEW",
                    "android.intent.category.LAUNCHER"
                ),
                component.intentFilters[0].children
                    .filter { it.kind != "data" }.map { it.value }
            )
            verifyManifestStructure(file.readBytes())
        }
    }

    @Test
    fun batchAddDataDuplicateBlocksWholeBatch() {
        val original = buildBatchManifest(true)
        val file = writeManifest(original, "batch-add-dup.xml")
        val data = readManifestData(file)
        val targets = manifestFilterAddDataTargets(
            data,
            setOf(
                ManifestFilterTarget("Activity", ".MainActivity", 0),
                ManifestFilterTarget("Activity", ".MainActivity", 1)
            )
        )
        // "scheme=https" already lives in filter 1; filter 0 is
        // fine on its own — the batch still writes nothing.
        val errors = saveManifestBatchAddData(
            file, targets, listOf("scheme" to "https")
        )
        assertEquals(mapOf(1 to BatchValueError.DUPLICATE), errors)
        assertArrayEquals("nothing may be written on duplicate", original, file.readBytes())
        assertFalse("no backup when validation fails", manifestBackupFile(file).exists())
    }

    @Test
    fun batchAddDataEmptyBlocksWholeBatch() {
        val original = buildBatchManifest(true)
        val file = writeManifest(original, "batch-add-empty.xml")
        val data = readManifestData(file)
        val targets = manifestFilterAddDataTargets(
            data,
            setOf(
                ManifestFilterTarget("Activity", ".MainActivity", 0),
                ManifestFilterTarget("Activity", ".MainActivity", 1)
            )
        )
        val errors = saveManifestBatchAddData(file, targets, emptyList())
        assertEquals(
            mapOf(0 to BatchValueError.EMPTY, 1 to BatchValueError.EMPTY),
            errors
        )
        assertArrayEquals("nothing may be written when empty", original, file.readBytes())
        assertFalse("no backup when validation fails", manifestBackupFile(file).exists())
    }

    @Test
    fun batchAddDataTooLongBlocksWholeBatch() {
        val original = buildBatchManifest(true)
        val file = writeManifest(original, "batch-add-long.xml")
        val data = readManifestData(file)
        val targets = manifestFilterAddDataTargets(
            data,
            setOf(
                ManifestFilterTarget("Activity", ".MainActivity", 0),
                ManifestFilterTarget("Activity", ".MainActivity", 1)
            )
        )
        val errors = saveManifestBatchAddData(
            file, targets, listOf("host" to "x".repeat(32768))
        )
        assertEquals(
            mapOf(0 to BatchValueError.TOO_LONG, 1 to BatchValueError.TOO_LONG),
            errors
        )
        assertArrayEquals("nothing may be written when too long", original, file.readBytes())
        assertFalse("no backup when validation fails", manifestBackupFile(file).exists())
    }

    @Test
    fun batchAddDataRestoreReturnsOriginalBytes() {
        val original = buildBatchManifest(true)
        val file = writeManifest(original, "batch-add-restore.xml")
        val data = readManifestData(file)
        val targets = manifestFilterAddDataTargets(
            data,
            setOf(
                ManifestFilterTarget("Activity", ".MainActivity", 0),
                ManifestFilterTarget("Activity", ".MainActivity", 1)
            )
        )
        val errors = saveManifestBatchAddData(
            file, targets,
            listOf("scheme" to "ftp", "host" to "example.org")
        )
        assertTrue("errors: $errors", errors.isEmpty())
        assertFalse("edited bytes must differ", original.contentEquals(file.readBytes()))
        assertTrue(restoreManifestBackup(file))
        assertArrayEquals(original, file.readBytes())
    }

    @Test
    fun batchDeletesTwoDataAtOnce() {
        val original = buildBatchManifest(true)
        val file = writeManifest(original, "batch-delete-two.xml")
        val data = readManifestData(file)
        val items = manifestFilterDataBatchItems(data, dataSelection())
        assertEquals(2, items.size)
        deleteManifestBatchData(file, items)
        assertTrue("filter 1 must have no data left", dataLinesInFilter(file, 1).isEmpty())
        // The other children are untouched, in both filters.
        val after = readManifestData(file)
        val component = after.groups.flatMap { it.components }
            .single { it.name == ".MainActivity" }
        assertEquals(
            listOf(
                "android.intent.action.MAIN", "android.intent.action.VIEW",
                "android.intent.category.LAUNCHER"
            ),
            component.intentFilters[0].children.map { it.value }
        )
        assertEquals(
            listOf("android.intent.action.VIEW", "android.intent.category.DEFAULT"),
            component.intentFilters[1].children.map { it.value }
        )
        verifyManifestStructure(file.readBytes())
        assertTrue(restoreManifestBackup(file))
        assertArrayEquals(original, file.readBytes())
    }

    @Test
    fun batchDeletesOneDataLeavesTheOther() {
        val original = buildBatchManifest(true)
        val file = writeManifest(original, "batch-delete-one.xml")
        val data = readManifestData(file)
        val items = manifestFilterDataBatchItems(data, dataSelection())
        deleteManifestBatchData(file, listOf(items[0]))
        assertEquals(
            listOf("scheme=https, host=example.com"),
            dataLinesInFilter(file, 1)
        )
        verifyManifestStructure(file.readBytes())
        assertTrue(restoreManifestBackup(file))
        assertArrayEquals(original, file.readBytes())
    }

    @Test
    fun batchDeleteDataStaleBlocksWholeBatch() {
        val original = buildBatchManifest(true)
        val file = writeManifest(original, "batch-delete-stale.xml")
        val data = readManifestData(file)
        val items = manifestFilterDataBatchItems(data, dataSelection())
        // The first item points past the end of the filter: the
        // whole batch must abort before anything is written.
        val stale = items[0].copy(index = 9)
        try {
            deleteManifestBatchData(file, listOf(stale, items[1]))
            fail("a stale item must abort the batch")
        } catch (_: ManifestEditException) {
            // Expected.
        }
        assertArrayEquals("nothing may be written when one item is stale", original, file.readBytes())
        assertFalse("no backup when validation fails", manifestBackupFile(file).exists())
    }

    // ---- real packages ----

    @Test
    fun batchRealSelfApkArsc() {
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
        val original = arscFile.readBytes()
        val rows = ArscFile.open(arscFile).use { arsc ->
            val group = arsc.groups().firstOrNull { it.name == "string" }
            assertNotNull("no string group in real arsc", group)
            arsc.entriesInGroup(group!!, 0, 100)
                .distinctBy { it.valueIndex }.take(3)
        }
        assertEquals("need three distinct string rows", 3, rows.size)
        val oldValues = rows.map { it.value }
        val errors = saveArscBatch(
            arscFile,
            listOf(
                ArscBatchEdit(rows[0].valueIndex, rows[0].key ?: "row 0", rows[0].value, "B1"),
                ArscBatchEdit(rows[1].valueIndex, rows[1].key ?: "row 1", rows[1].value, "batch-two"),
                ArscBatchEdit(
                    rows[2].valueIndex, rows[2].key ?: "row 2", rows[2].value,
                    "batch-three-value-that-is-quite-a-bit-longer-than-most"
                )
            )
        )
        assertTrue("errors: $errors", errors.isEmpty())
        for (i in rows.indices) {
            val expected = listOf(
                "B1", "batch-two",
                "batch-three-value-that-is-quite-a-bit-longer-than-most"
            )[i]
            assertEquals(expected, readArscValue(arscFile, rows[i].valueIndex))
        }
        assertTrue("edited table must still parse", ArscFile.open(arscFile).use {
            it.stringPoolCount > 0 && it.packages.any { p -> p.name == "com.tuxunmanager.android" }
        })
        assertTrue(restoreArscBackup(arscFile))
        assertArrayEquals(original, arscFile.readBytes())
        for (i in rows.indices) {
            assertEquals(oldValues[i], readArscValue(arscFile, rows[i].valueIndex))
        }
        println("REAL_PACKAGE_BATCH_ARSC_OK")
    }

    @Test
    fun batchRealSelfApkManifestSharedStartup() {
        val apk = findSelfApk()
        assumeTrue("self APK not present (local-only regression test)", apk != null)
        val manifestFile = tempFolder.newFile("AndroidManifest.xml")
        ZipFile(apk).use { zip ->
            val entry = zip.getEntry("AndroidManifest.xml")
            assertNotNull("APK has no AndroidManifest.xml", entry)
            zip.getInputStream(entry).use { input ->
                manifestFile.outputStream().use { out -> input.copyTo(out) }
            }
        }
        val original = manifestFile.readBytes()
        val data = readManifestData(manifestFile)
        val component = data.groups.flatMap { it.components }
            .single { it.name.contains("InitializationProvider") }
        val startup = component.metaData
            .withIndex().filter { it.value.value == "androidx.startup" }
        assertEquals("expected three androidx.startup values", 3, startup.size)
        val poolIndex = startup[0].value.valuePoolIndex
        assertNotNull("startup value must be a pool string", poolIndex)
        // Change the first two to the same new value: one slot, so
        // all three read the new value afterwards.
        val errors = saveManifestBatch(
            manifestFile,
            startup.take(2).map { (index, meta) ->
                ManifestBatchEdit(
                    "component", component.name, index, meta.name,
                    ManifestBatchKind.STRING, meta.value, "androidx.batch", poolIndex
                )
            }
        )
        assertTrue("errors: $errors", errors.isEmpty())
        val after = readManifestData(manifestFile).groups.flatMap { it.components }
            .single { it.name.contains("InitializationProvider") }
        assertEquals(
            listOf("androidx.batch", "androidx.batch", "androidx.batch"),
            // Names are the three *Initializer classes; the shared
            // value is what changed, so filter by value.
            after.metaData.filter { it.value == "androidx.batch" }.map { it.value }
        )
        verifyManifestStructure(manifestFile.readBytes())
        assertTrue(restoreManifestBackup(manifestFile))
        assertArrayEquals(original, manifestFile.readBytes())
        println("REAL_PACKAGE_BATCH_MANIFEST_OK")
    }

    @Test
    fun batchRealTopmetaApk() {
        val bytes = javaClass.classLoader
            ?.getResourceAsStream("topmeta.apk")?.readBytes()
        assumeTrue("topmeta.apk fixture not present", bytes != null)
        val apkFile = tempFolder.newFile("topmeta.apk")
        apkFile.writeBytes(bytes!!)
        val manifestFile = tempFolder.newFile("AndroidManifest.xml")
        ZipFile(apkFile).use { zip ->
            val entry = zip.getEntry("AndroidManifest.xml")
            assertNotNull("APK has no AndroidManifest.xml", entry)
            zip.getInputStream(entry).use { input ->
                manifestFile.outputStream().use { out -> input.copyTo(out) }
            }
        }
        val original = manifestFile.readBytes()
        val parsed = ManifestFile.open(manifestFile)
        assertEquals(
            listOf("com.example.APP_STR", "com.example.APP_INT", "com.example.APP_BOOL"),
            parsed.data.applicationMetaData.map { it.name }
        )
        assertEquals(
            listOf(
                "com.example.MANIFEST_STR", "com.example.MANIFEST_INT",
                "com.example.MANIFEST_BOOL", "com.example.MANIFEST_REF"
            ),
            parsed.data.manifestMetaData.map { it.name }
        )
        // One save across both top layers: string + int + bool each.
        val errors = saveManifestBatch(
            manifestFile,
            listOf(
                ManifestBatchEdit(
                    "application", null, 0, "com.example.APP_STR",
                    ManifestBatchKind.STRING, "app-hello", "app-batch",
                    parsed.data.applicationMetaData[0].valuePoolIndex
                ),
                ManifestBatchEdit(
                    "application", null, 1, "com.example.APP_INT",
                    ManifestBatchKind.INT, "44", "45"
                ),
                ManifestBatchEdit(
                    "application", null, 2, "com.example.APP_BOOL",
                    ManifestBatchKind.BOOL, "true", "false"
                ),
                ManifestBatchEdit(
                    "manifest", null, 0, "com.example.MANIFEST_STR",
                    ManifestBatchKind.STRING, "top-hello", "top-batch",
                    parsed.data.manifestMetaData[0].valuePoolIndex
                ),
                ManifestBatchEdit(
                    "manifest", null, 1, "com.example.MANIFEST_INT",
                    ManifestBatchKind.INT, "43", "44"
                ),
                ManifestBatchEdit(
                    "manifest", null, 2, "com.example.MANIFEST_BOOL",
                    ManifestBatchKind.BOOL, "false", "true"
                )
            )
        )
        assertTrue("errors: $errors", errors.isEmpty())
        val after = readManifestData(manifestFile)
        assertEquals(
            listOf("app-batch", "45", "false"),
            after.applicationMetaData.map { it.value }
        )
        assertEquals(
            listOf("top-batch", "44", "true", "@0x0106000b"),
            after.manifestMetaData.map { it.value }
        )
        verifyManifestStructure(manifestFile.readBytes())
        // One bad integer blocks the whole batch: nothing changes.
        val badErrors = saveManifestBatch(
            manifestFile,
            listOf(
                ManifestBatchEdit(
                    "application", null, 0, "com.example.APP_STR",
                    ManifestBatchKind.STRING, "app-batch", "app-again",
                    after.applicationMetaData[0].valuePoolIndex
                ),
                ManifestBatchEdit(
                    "application", null, 1, "com.example.APP_INT",
                    ManifestBatchKind.INT, "45", "4x"
                )
            )
        )
        assertEquals(mapOf(1 to BatchValueError.NOT_INT), badErrors)
        assertEquals(
            listOf("app-batch", "45", "false"),
            readManifestData(manifestFile).applicationMetaData.map { it.value }
        )
        assertTrue(restoreManifestBackup(manifestFile))
        assertArrayEquals(original, manifestFile.readBytes())
        println("REAL_PACKAGE_BATCH_TOPMETA_OK")
    }

    @Test
    fun batchRealSelfApkNumeric() {
        val apk = findSelfApk()
        assumeTrue("self APK not present (local-only regression test)", apk != null)
        val manifestFile = tempFolder.newFile("AndroidManifest.xml")
        ZipFile(apk).use { zip ->
            val entry = zip.getEntry("AndroidManifest.xml")
            assertNotNull("APK has no AndroidManifest.xml", entry)
            zip.getInputStream(entry).use { input ->
                manifestFile.outputStream().use { out -> input.copyTo(out) }
            }
        }
        val original = manifestFile.readBytes()
        val data = readManifestData(manifestFile)
        // Current values are read, not pinned: the next version
        // bumps versionCode and this test must still pass on it.
        val versionCode = data.basic.versionCode
        val targetSdk = data.basic.targetSdkVersion
        assertNotNull("targetSdk must be present", targetSdk)
        val errors = saveManifestBatch(
            manifestFile,
            listOf(
                ManifestBatchEdit(
                    "basic", null, -1, "Version code",
                    ManifestBatchKind.INT, versionCode.toString(),
                    (versionCode + 1).toString(),
                    field = "versionCode"
                ),
                ManifestBatchEdit(
                    "basic", null, -1, "Target SDK",
                    ManifestBatchKind.INT, targetSdk.toString(),
                    (targetSdk!! + 1).toString(),
                    field = "targetSdk"
                )
            )
        )
        assertTrue("errors: $errors", errors.isEmpty())
        val after = readManifestData(manifestFile)
        assertEquals(versionCode + 1, after.basic.versionCode)
        assertEquals(targetSdk!! + 1, after.basic.targetSdkVersion)
        verifyManifestStructure(manifestFile.readBytes())
        assertTrue(restoreManifestBackup(manifestFile))
        assertArrayEquals(original, manifestFile.readBytes())
        println("REAL_PACKAGE_BATCH_NUMERIC_OK")
    }

    @Test
    fun batchRealSelfApkComponentNames() {
        val apk = findSelfApk()
        assumeTrue("self APK not present (local-only regression test)", apk != null)
        val manifestFile = tempFolder.newFile("AndroidManifest.xml")
        ZipFile(apk).use { zip ->
            val entry = zip.getEntry("AndroidManifest.xml")
            assertNotNull("APK has no AndroidManifest.xml", entry)
            zip.getInputStream(entry).use { input ->
                manifestFile.outputStream().use { out -> input.copyTo(out) }
            }
        }
        val original = manifestFile.readBytes()
        val data = readManifestData(manifestFile)
        val components = data.groups.flatMap { it.components }
            .filter { it.poolIndex != null }.take(2)
        assertEquals("need two renamable components", 2, components.size)
        val errors = saveManifestBatch(
            manifestFile,
            components.map { component ->
                ManifestBatchEdit(
                    "componentName", component.name, -1, component.name,
                    ManifestBatchKind.STRING, component.name,
                    component.name + "X", component.poolIndex
                )
            }
        )
        assertTrue("errors: $errors", errors.isEmpty())
        val after = readManifestData(manifestFile).groups.flatMap { it.components }
        for (component in components) {
            assertTrue(
                "renamed component must read back: ${component.name}X",
                after.any { it.name == component.name + "X" }
            )
        }
        verifyManifestStructure(manifestFile.readBytes())
        assertTrue(restoreManifestBackup(manifestFile))
        assertArrayEquals(original, manifestFile.readBytes())
        println("REAL_PACKAGE_BATCH_COMPONENT_OK")
    }

    @Test
    fun batchRealSelfApkPermissions() {
        val apk = findSelfApk()
        assumeTrue("self APK not present (local-only regression test)", apk != null)
        val manifestFile = tempFolder.newFile("AndroidManifest.xml")
        ZipFile(apk).use { zip ->
            val entry = zip.getEntry("AndroidManifest.xml")
            assertNotNull("APK has no AndroidManifest.xml", entry)
            zip.getInputStream(entry).use { input ->
                manifestFile.outputStream().use { out -> input.copyTo(out) }
            }
        }
        val original = manifestFile.readBytes()
        val data = readManifestData(manifestFile)
        val permissions = data.permissions
            .filter { it.poolIndex != null }.take(3)
        assertEquals("need three renamable permissions", 3, permissions.size)
        val errors = saveManifestBatch(
            manifestFile,
            permissions.map { permission ->
                ManifestBatchEdit(
                    "permission", null, -1, permission.name,
                    ManifestBatchKind.STRING, permission.name,
                    permission.name + "X", permission.poolIndex
                )
            }
        )
        assertTrue("errors: $errors", errors.isEmpty())
        val after = readManifestData(manifestFile).permissions
        for (permission in permissions) {
            assertTrue(
                "renamed permission must read back: ${permission.name}X",
                after.any { it.name == permission.name + "X" }
            )
        }
        verifyManifestStructure(manifestFile.readBytes())
        assertTrue(restoreManifestBackup(manifestFile))
        assertArrayEquals(original, manifestFile.readBytes())
        println("REAL_PACKAGE_BATCH_PERMISSION_OK")
    }

    @Test
    fun batchRealSelfApkBasicStrings() {
        val apk = findSelfApk()
        assumeTrue("self APK not present (local-only regression test)", apk != null)
        val manifestFile = tempFolder.newFile("AndroidManifest.xml")
        ZipFile(apk).use { zip ->
            val entry = zip.getEntry("AndroidManifest.xml")
            assertNotNull("APK has no AndroidManifest.xml", entry)
            zip.getInputStream(entry).use { input ->
                manifestFile.outputStream().use { out -> input.copyTo(out) }
            }
        }
        val original = manifestFile.readBytes()
        val data = readManifestData(manifestFile)
        assertNotNull("package name must be a pool string", data.basic.packagePoolIndex)
        assertNotNull("version name must be a pool string", data.basic.versionNamePoolIndex)
        // The app label in our own APK is a resource reference, so
        // it has no pool index and the batch builder must skip it
        // — the batch page shows no selection circle on that row.
        val items = manifestBasicStringBatchItems(
            data,
            setOf("packageName", "versionName", "appLabel"),
            mapOf(
                "packageName" to "Package name",
                "versionName" to "Version name",
                "appLabel" to "App label"
            )
        )
        if (data.basic.appLabelPoolIndex == null) {
            assertEquals(
                "label is a reference, so only two rows are batchable",
                listOf("Package name", "Version name"),
                items.map { it.name }
            )
        }
        assertTrue("need two batchable basic strings", items.size >= 2)
        val oldPackage = data.basic.packageName
        val oldVersion = data.basic.versionName
        val edited = items.map { item ->
            item.copy(
                newValue = when (item.name) {
                    "Package name" -> item.oldValue + "X"
                    "Version name" -> item.oldValue + "-batch"
                    else -> item.oldValue + "X"
                }
            )
        }
        val errors = saveManifestBatch(manifestFile, edited)
        assertTrue("errors: $errors", errors.isEmpty())
        val after = readManifestData(manifestFile)
        assertEquals(oldPackage + "X", after.basic.packageName)
        assertEquals(oldVersion + "-batch", after.basic.versionName)
        verifyManifestStructure(manifestFile.readBytes())
        assertTrue(restoreManifestBackup(manifestFile))
        assertArrayEquals(original, manifestFile.readBytes())
        println("REAL_PACKAGE_BATCH_BASIC_STRING_OK")
    }

    @Test
    fun batchRealSelfApkNames() {
        val apk = findSelfApk()
        assumeTrue("self APK not present (local-only regression test)", apk != null)
        val manifestFile = tempFolder.newFile("AndroidManifest.xml")
        ZipFile(apk).use { zip ->
            val entry = zip.getEntry("AndroidManifest.xml")
            assertNotNull("APK has no AndroidManifest.xml", entry)
            zip.getInputStream(entry).use { input ->
                manifestFile.outputStream().use { out -> input.copyTo(out) }
            }
        }
        val original = manifestFile.readBytes()
        val data = readManifestData(manifestFile)
        val components = data.groups.flatMap { it.components }
        val receiver = components
            .single { it.name == "androidx.profileinstaller.ProfileInstallReceiver" }
        val receiverGroup = data.groups
            .single { group -> group.components.any { it.name == receiver.name } }
        // The receiver has four filters, one action each — find
        // the (filter, child) pair for each action instead of
        // assuming one filter holds them all.
        fun findAction(suffix: String): Pair<Int, Int> {
            for ((filterIndex, filter) in receiver.intentFilters.withIndex()) {
                val childIndex = filter.children
                    .indexOfFirst { it.value.endsWith(suffix) }
                if (childIndex >= 0) return filterIndex to childIndex
            }
            return -1 to -1
        }
        val (skipFilter, skipIndex) = findAction("SKIP_FILE")
        val (saveFilter, saveIndex) = findAction("SAVE_PROFILE")
        assertTrue("receiver needs SKIP_FILE action", skipIndex >= 0)
        assertTrue("receiver needs SAVE_PROFILE action", saveIndex >= 0)
        val provider = components
            .single { it.name == "androidx.startup.InitializationProvider" }
        val providerGroup = data.groups
            .single { group -> group.components.any { it.name == provider.name } }
        val emojiIndex = provider.metaData
            .indexOfFirst { it.name.endsWith("EmojiCompatInitializer") }
        val lifecycleIndex = provider.metaData
            .indexOfFirst { it.name.endsWith("ProcessLifecycleInitializer") }
        assertTrue("provider needs EmojiCompatInitializer", emojiIndex >= 0)
        assertTrue("provider needs ProcessLifecycleInitializer", lifecycleIndex >= 0)
        // The launcher filter stays untouched: renaming MAIN or
        // LAUNCHER would break the launcher entry.
        val metaItems = manifestMetaDataNameBatchItems(
            data, linkedSetOf(
                Triple("component", provider.name, emojiIndex),
                Triple("component", provider.name, lifecycleIndex)
            )
        )
        val filterItems = manifestFilterChildBatchItems(
            data, linkedSetOf(
                ManifestFilterTarget(receiverGroup.type, receiver.name, skipFilter) to skipIndex,
                ManifestFilterTarget(receiverGroup.type, receiver.name, saveFilter) to saveIndex
            )
        )
        assertEquals(2, metaItems.size)
        assertEquals(2, filterItems.size)
        assertEquals(providerGroup.type, metaItems[0].groupType)
        val edited = (metaItems + filterItems).map { item ->
            item.copy(newValue = item.oldValue + "X")
        }
        val errors = saveManifestBatch(manifestFile, edited)
        assertTrue("errors: $errors", errors.isEmpty())
        val after = readManifestData(manifestFile)
        val providerAfter = after.groups.flatMap { it.components }
            .single { it.name == provider.name }
        assertEquals(
            setOf(
                "androidx.emoji2.text.EmojiCompatInitializerX",
                "androidx.lifecycle.ProcessLifecycleInitializerX",
                "androidx.profileinstaller.ProfileInstallerInitializer"
            ),
            providerAfter.metaData.map { it.name }.toSet()
        )
        // The values are untouched: all three still share "androidx.startup".
        assertTrue(providerAfter.metaData.all { it.value == "androidx.startup" })
        val receiverAfter = after.groups.flatMap { it.components }
            .single { it.name == receiver.name }
        val actionValues = receiverAfter.intentFilters
            .flatMap { it.children }.map { it.value }
        assertTrue(actionValues.any { it.endsWith("SKIP_FILEX") })
        assertTrue(actionValues.any { it.endsWith("SAVE_PROFILEX") })
        assertTrue(actionValues.any { it.endsWith("INSTALL_PROFILE") })
        assertTrue(actionValues.any { it.endsWith("BENCHMARK_OPERATION") })
        val mainAfter = after.groups.flatMap { it.components }
            .single { it.name == "com.tuxunmanager.android.MainActivity" }
        assertEquals(
            listOf(
                "android.intent.action.MAIN",
                "android.intent.category.LAUNCHER"
            ),
            mainAfter.intentFilters.single().children.map { it.value }
        )
        verifyManifestStructure(manifestFile.readBytes())
        assertTrue(restoreManifestBackup(manifestFile))
        assertArrayEquals(original, manifestFile.readBytes())
        println("REAL_PACKAGE_BATCH_NAMES_OK")
    }

    @Test
    fun batchRealDataTestApk() {
        // The aapt2-built fixture (datatest.apk): one activity,
        // one filter, three data elements — the shipped APK has
        // no data elements at all, so the batch has nothing to
        // rewrite there (see batchRealSelfApkNoData below).
        val bytes = javaClass.classLoader
            ?.getResourceAsStream("datatest.apk")?.readBytes()
        assumeTrue("datatest.apk fixture not present", bytes != null)
        val apkFile = tempFolder.newFile("datatest.apk")
        apkFile.writeBytes(bytes!!)
        val manifestFile = tempFolder.newFile("AndroidManifest.xml")
        ZipFile(apkFile).use { zip ->
            val entry = zip.getEntry("AndroidManifest.xml")
            assertNotNull("APK has no AndroidManifest.xml", entry)
            zip.getInputStream(entry).use { input ->
                manifestFile.outputStream().use { out -> input.copyTo(out) }
            }
        }
        val original = manifestFile.readBytes()
        val data = readManifestData(manifestFile)
        assertEquals("com.example.datatest", data.basic.packageName)
        val component = data.groups.flatMap { it.components }
            .single { it.name == ".MainActivity" }
        val group = data.groups
            .single { it.components.any { it.name == ".MainActivity" } }
        val filter = component.intentFilters.single()
        assertEquals(
            listOf(
                "android.intent.action.MAIN",
                "android.intent.category.LAUNCHER",
                "scheme=https, host=example.com",
                "scheme=https, host=example.com, port=8080, path=/a, mimeType=text/plain",
                "pathPattern=/x.*"
            ),
            filter.children.map { it.value }
        )
        val items = manifestFilterDataBatchItems(
            data, linkedSetOf(
                ManifestFilterTarget(group.type, ".MainActivity", 0) to 2,
                ManifestFilterTarget(group.type, ".MainActivity", 0) to 3,
                ManifestFilterTarget(group.type, ".MainActivity", 0) to 4
            )
        )
        assertEquals(3, items.size)
        val edited = listOf(
            // Grow: add a port to the two-attribute element.
            editedData(items[0], "port" to "8443"),
            // Shrink: five attributes down to scheme + mimeType.
            editedData(
                items[1], "host" to "", "port" to "", "path" to "",
                "mimeType" to "application/json"
            ),
            // Rewrite the only attribute.
            editedData(items[2], "pathPattern" to "/y.*")
        )
        val errors = saveManifestBatch(manifestFile, edited)
        assertTrue("errors: $errors", errors.isEmpty())
        val after = readManifestData(manifestFile)
        val filterAfter = after.groups.flatMap { it.components }
            .single { it.name == ".MainActivity" }.intentFilters.single()
        assertEquals(
            listOf(
                "android.intent.action.MAIN",
                "android.intent.category.LAUNCHER",
                "scheme=https, host=example.com, port=8443",
                "scheme=https, mimeType=application/json",
                "pathPattern=/y.*"
            ),
            filterAfter.children.map { it.value }
        )
        verifyManifestStructure(manifestFile.readBytes())
        assertTrue(restoreManifestBackup(manifestFile))
        assertArrayEquals(original, manifestFile.readBytes())
        println("REAL_PACKAGE_BATCH_DATA_OK")
    }

    @Test
    fun batchRealDataTestApkDelete() {
        // The same aapt2-built fixture (datatest.apk): delete the
        // first two of its three data elements at once.
        val bytes = javaClass.classLoader
            ?.getResourceAsStream("datatest.apk")?.readBytes()
        assumeTrue("datatest.apk fixture not present", bytes != null)
        val apkFile = tempFolder.newFile("datatest.apk")
        apkFile.writeBytes(bytes!!)
        val manifestFile = tempFolder.newFile("AndroidManifest.xml")
        ZipFile(apkFile).use { zip ->
            val entry = zip.getEntry("AndroidManifest.xml")
            assertNotNull("APK has no AndroidManifest.xml", entry)
            zip.getInputStream(entry).use { input ->
                manifestFile.outputStream().use { out -> input.copyTo(out) }
            }
        }
        val original = manifestFile.readBytes()
        val data = readManifestData(manifestFile)
        val group = data.groups
            .single { it.components.any { it.name == ".MainActivity" } }
        val items = manifestFilterDataBatchItems(
            data, linkedSetOf(
                ManifestFilterTarget(group.type, ".MainActivity", 0) to 2,
                ManifestFilterTarget(group.type, ".MainActivity", 0) to 3
            )
        )
        assertEquals(2, items.size)
        deleteManifestBatchData(manifestFile, items)
        val after = readManifestData(manifestFile)
        val filterAfter = after.groups.flatMap { it.components }
            .single { it.name == ".MainActivity" }.intentFilters.single()
        assertEquals(
            listOf(
                "android.intent.action.MAIN",
                "android.intent.category.LAUNCHER",
                "pathPattern=/x.*"
            ),
            filterAfter.children.map { it.value }
        )
        verifyManifestStructure(manifestFile.readBytes())
        assertTrue(restoreManifestBackup(manifestFile))
        assertArrayEquals(original, manifestFile.readBytes())
        println("REAL_PACKAGE_BATCH_DATA_DELETE_OK")
    }

    @Test
    fun batchRealSelfApkAddData() {
        // The shipped APK has five intent-filters and no data
        // elements at all: add one new data element to two of its
        // filters at once — MainActivity's filter and the first
        // ProfileInstallReceiver filter.
        val apk = findSelfApk()
        assumeTrue("self APK not present (local-only regression test)", apk != null)
        val manifestFile = tempFolder.newFile("AndroidManifest.xml")
        ZipFile(apk).use { zip ->
            val entry = zip.getEntry("AndroidManifest.xml")
            assertNotNull("APK has no AndroidManifest.xml", entry)
            zip.getInputStream(entry).use { input ->
                manifestFile.outputStream().use { out -> input.copyTo(out) }
            }
        }
        val original = manifestFile.readBytes()
        val data = readManifestData(manifestFile)
        val components = data.groups.flatMap { it.components }
        val mainActivity = components.single { it.name.endsWith("MainActivity") }
        val receiver = components.single { it.name.contains("ProfileInstallReceiver") }
        val groupTypeOf = { name: String ->
            data.groups.single { group ->
                group.components.any { it.name == name }
            }.type
        }
        assertTrue(
            "shipped APK unexpectedly has data elements",
            components.flatMap { it.intentFilters }
                .flatMap { it.children }.none { it.kind == "data" }
        )
        val targets = manifestFilterAddDataTargets(
            data,
            setOf(
                ManifestFilterTarget(groupTypeOf(mainActivity.name), mainActivity.name, 0),
                ManifestFilterTarget(groupTypeOf(receiver.name), receiver.name, 0)
            )
        )
        assertEquals(2, targets.size)
        val errors = saveManifestBatchAddData(
            manifestFile, targets,
            listOf("scheme" to "https", "host" to "example.com")
        )
        assertTrue("errors: $errors", errors.isEmpty())
        val after = readManifestData(manifestFile)
        val afterComponents = after.groups.flatMap { it.components }
        assertEquals(
            listOf("scheme=https, host=example.com"),
            afterComponents.single { it.name == mainActivity.name }
                .intentFilters[0].children
                .filter { it.kind == "data" }.map { it.value }
        )
        assertEquals(
            listOf("scheme=https, host=example.com"),
            afterComponents.single { it.name == receiver.name }
                .intentFilters[0].children
                .filter { it.kind == "data" }.map { it.value }
        )
        verifyManifestStructure(manifestFile.readBytes())
        assertTrue(restoreManifestBackup(manifestFile))
        assertArrayEquals(original, manifestFile.readBytes())
        println("REAL_PACKAGE_BATCH_ADD_DATA_OK")
    }

    @Test
    fun batchRealSelfApkNoData() {
        // The shipped APK has no data elements: the data batch
        // builder finds nothing to build, so the batch bar never
        // shows a "batch edit data" button for it.
        val apk = findSelfApk()
        assumeTrue("self APK not present (local-only regression test)", apk != null)
        val manifestFile = tempFolder.newFile("AndroidManifest.xml")
        ZipFile(apk).use { zip ->
            val entry = zip.getEntry("AndroidManifest.xml")
            assertNotNull("APK has no AndroidManifest.xml", entry)
            zip.getInputStream(entry).use { input ->
                manifestFile.outputStream().use { out -> input.copyTo(out) }
            }
        }
        val data = readManifestData(manifestFile)
        val allChildren = data.groups.flatMap { it.components }
            .flatMap { component ->
                component.intentFilters.flatMapIndexed { filterIndex, filter ->
                    filter.children.mapIndexed { childIndex, _ ->
                        ManifestFilterTarget(
                            data.groups.single { group ->
                                group.components.any { it.name == component.name }
                            }.type,
                            component.name, filterIndex
                        ) to childIndex
                    }
                }
            }
        assertTrue(
            "shipped APK unexpectedly has data elements",
            data.groups.flatMap { it.components }
                .flatMap { it.intentFilters }
                .flatMap { it.children }.none { it.kind == "data" }
        )
        assertTrue(
            manifestFilterDataBatchItems(data, allChildren.toSet()).isEmpty()
        )
        println("REAL_PACKAGE_SELF_NO_DATA_OK")
    }
}

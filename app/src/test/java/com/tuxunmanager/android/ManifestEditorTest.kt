package com.tuxunmanager.android

import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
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

class ManifestEditorTest {

    @get:Rule
    val tempFolder = TemporaryFolder()

    // ---- little-endian writers (same shapes as ManifestParserTest) ----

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

    private fun intAttr(name: Int, value: Int, ns: Int = 0): Attr {
        return Attr(ns, name, 0x10, value)
    }

    private fun boolAttr(name: Int, value: Boolean, ns: Int = 0): Attr {
        return Attr(ns, name, 0x12, if (value) 1 else 0)
    }

    /** Manifest with numeric attributes (v0.1.9): versionCode 42,
     *  compileSdkVersion 35, uses-sdk min 29 / target 35,
     *  application debuggable true. Pool indices 10-15 are the new
     *  names appended to the shared table. */
    private fun buildManifestNumeric(
        utf8: Boolean,
        versionCodeAttr: Attr = intAttr(10, 42)
    ): ByteArray {
        val poolStrings = strings + listOf(
            "versionCode", "uses-sdk", "minSdkVersion",
            "targetSdkVersion", "compileSdkVersion", "debuggable"
        )
        val body = ByteArrayOutputStream()
        body.write(stringPoolChunk(poolStrings, utf8))
        startNamespace(body, 1, 0)
        startElement(
            body, 2, listOf(
                Attr(-1, 3, 0x03, 4),
                strAttr(5, 6),
                versionCodeAttr,
                intAttr(14, 35)
            )
        )
        startElement(body, 11, listOf(intAttr(12, 29), intAttr(13, 35)))
        endElement(body, 11)
        startElement(body, 7, listOf(strAttr(8, 9), boolAttr(15, true)))
        endElement(body, 7)
        endElement(body, 2)
        endNamespace(body, 1, 0)
        val out = ByteArrayOutputStream()
        val total = 8 + body.size()
        chunkHeader(out, 0x0003, 8, total)
        out.write(body.toByteArray())
        return out.toByteArray()
    }

    /** The shared string table for the synthetic manifests below:
     *  0 android URI, 1 "android", 2 "manifest", 3 "package",
     *  4 "com.example.test", 5 "versionName", 6 "1.2.3",
     *  7 "application", 8 "label", 9 "Test App". */
    private val strings = listOf(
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

    /** Minimal manifest: manifest element (package + versionName)
     *  and application element (label). [labelAttr] defaults to a
     *  string label; pass a reference attr to test that case. */
    private fun buildManifest(
        utf8: Boolean,
        labelAttr: Attr = strAttr(8, 9),
        labelValue: String = "Test App"
    ): ByteArray {
        val poolStrings = if (labelValue == "Test App") strings else strings.dropLast(1) + labelValue
        val body = ByteArrayOutputStream()
        body.write(stringPoolChunk(poolStrings, utf8))
        startNamespace(body, 1, 0)
        startElement(
            body, 2, listOf(
                Attr(-1, 3, 0x03, 4),
                strAttr(5, 6)
            )
        )
        startElement(body, 7, listOf(labelAttr))
        endElement(body, 7)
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

    /** Manifest with one permission and one component (v0.1.10):
     *  uses-permission android.permission.INTERNET (pool 12) and
     *  activity .MainActivity (pool 14). */
    private fun buildManifestWithEntries(utf8: Boolean): ByteArray {
        val poolStrings = strings + listOf(
            "uses-permission", "name", "android.permission.INTERNET",
            "activity", ".MainActivity"
        )
        val body = ByteArrayOutputStream()
        body.write(stringPoolChunk(poolStrings, utf8))
        startNamespace(body, 1, 0)
        startElement(
            body, 2, listOf(
                Attr(-1, 3, 0x03, 4),
                strAttr(5, 6)
            )
        )
        startElement(body, 10, listOf(strAttr(11, 12)))
        endElement(body, 10)
        startElement(body, 7, listOf(strAttr(8, 9)))
        startElement(body, 13, listOf(strAttr(11, 14)))
        endElement(body, 13)
        endElement(body, 7)
        endElement(body, 2)
        endNamespace(body, 1, 0)
        val out = ByteArrayOutputStream()
        val total = 8 + body.size()
        chunkHeader(out, 0x0003, 8, total)
        out.write(body.toByteArray())
        return out.toByteArray()
    }

    private fun readValue(file: File, index: Int): String {
        return ManifestFile.open(file).poolStringInfo(index).value
    }

    /** Manifest with one activity carrying three meta-data entries
     *  (v0.1.23): a string value "hello" (pool 16), an integer 42
     *  and a boolean true. Pool indices 10-18 are the appended
     *  names. */
    private fun buildManifestWithMetaData(utf8: Boolean): ByteArray {
        val poolStrings = strings + listOf(
            "activity", ".MainActivity", "meta-data", "name",
            "com.example.KEY", "value", "hello",
            "com.example.INT", "com.example.BOOL"
        )
        val body = ByteArrayOutputStream()
        body.write(stringPoolChunk(poolStrings, utf8))
        startNamespace(body, 1, 0)
        startElement(
            body, 2, listOf(
                Attr(-1, 3, 0x03, 4),
                strAttr(5, 6)
            )
        )
        startElement(body, 7, listOf(strAttr(8, 9)))
        startElement(body, 10, listOf(strAttr(13, 11)))
        startElement(body, 12, listOf(strAttr(13, 14), strAttr(15, 16)))
        endElement(body, 12)
        startElement(body, 12, listOf(strAttr(13, 17), intAttr(15, 42)))
        endElement(body, 12)
        startElement(body, 12, listOf(strAttr(13, 18), boolAttr(15, true)))
        endElement(body, 12)
        endElement(body, 10)
        endElement(body, 7)
        endElement(body, 2)
        endNamespace(body, 1, 0)
        val out = ByteArrayOutputStream()
        val total = 8 + body.size()
        chunkHeader(out, 0x0003, 8, total)
        out.write(body.toByteArray())
        return out.toByteArray()
    }

    /** The current value of one meta-data entry, or null when the
     *  component or the entry is not there. */
    private fun metaValue(
        data: ManifestData,
        componentName: String,
        metaName: String
    ): String? {
        return data.groups.flatMap { it.components }
            .find { it.name == componentName }
            ?.metaData?.find { it.name == metaName }
            ?.value
    }

    /** The current value of one top-level meta-data entry, or null
     *  when the layer or the entry is not there (v0.1.28). */
    private fun topMetaValue(
        data: ManifestData,
        layer: String,
        metaName: String
    ): String? {
        val list = when (layer) {
            "application" -> data.applicationMetaData
            "manifest" -> data.manifestMetaData
            else -> return null
        }
        return list.find { it.name == metaName }?.value
    }

    /** Manifest with top-level meta-data (v0.1.28): the manifest
     *  element carries a string, an integer, a boolean and a
     *  "com.example.SHARED" integer (200); the application element
     *  carries a string, an integer, a boolean, a resource
     *  reference and a "com.example.SHARED" integer (100). Pool
     *  indices 10-23 are the appended names. */
    private fun buildManifestWithTopMetaData(utf8: Boolean): ByteArray {
        val poolStrings = strings + listOf(
            "meta-data", "name", "value",
            "com.example.APP_STR", "app-hello",
            "com.example.APP_INT", "com.example.APP_BOOL",
            "com.example.MANIFEST_STR", "top-hello",
            "com.example.MANIFEST_INT", "com.example.MANIFEST_BOOL",
            "com.example.APP_REF", "resource", "com.example.SHARED"
        )
        val body = ByteArrayOutputStream()
        body.write(stringPoolChunk(poolStrings, utf8))
        startNamespace(body, 1, 0)
        startElement(
            body, 2, listOf(
                Attr(-1, 3, 0x03, 4),
                strAttr(5, 6)
            )
        )
        startElement(body, 10, listOf(strAttr(11, 17), strAttr(12, 18)))
        endElement(body, 10)
        startElement(body, 10, listOf(strAttr(11, 19), intAttr(12, 43)))
        endElement(body, 10)
        startElement(body, 10, listOf(strAttr(11, 20), boolAttr(12, false)))
        endElement(body, 10)
        startElement(body, 10, listOf(strAttr(11, 23), intAttr(12, 200)))
        endElement(body, 10)
        startElement(body, 7, listOf(strAttr(8, 9)))
        startElement(body, 10, listOf(strAttr(11, 13), strAttr(12, 14)))
        endElement(body, 10)
        startElement(body, 10, listOf(strAttr(11, 15), intAttr(12, 44)))
        endElement(body, 10)
        startElement(body, 10, listOf(strAttr(11, 16), boolAttr(12, true)))
        endElement(body, 10)
        startElement(
            body, 10, listOf(
                strAttr(11, 21), Attr(0, 22, 0x01, 0x7F0C0001)
            )
        )
        endElement(body, 10)
        startElement(body, 10, listOf(strAttr(11, 23), intAttr(12, 100)))
        endElement(body, 10)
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
    fun poolIndicesRecordedForStringAttributes() {
        val parsed = ManifestFile.parse(buildManifest(utf8 = true)).data.basic
        assertEquals(4, parsed.packagePoolIndex)
        assertEquals(6, parsed.versionNamePoolIndex)
        assertEquals(9, parsed.appLabelPoolIndex)
        val parsed16 = ManifestFile.parse(buildManifest(utf8 = false)).data.basic
        assertEquals(4, parsed16.packagePoolIndex)
        assertEquals(6, parsed16.versionNamePoolIndex)
        assertEquals(9, parsed16.appLabelPoolIndex)
    }

    @Test
    fun referenceLabelHasNoPoolIndex() {
        // aapt2 usually writes android:label as a resource reference:
        // the value shows as @0x... and the row must not be editable.
        val bytes = buildManifest(
            utf8 = false,
            labelAttr = Attr(0, 8, 0x01, 0x7F010000)
        )
        val basic = ManifestFile.parse(bytes).data.basic
        assertEquals("@0x7f010000", basic.appLabel)
        assertNull(basic.appLabelPoolIndex)
        assertEquals(4, basic.packagePoolIndex)
    }

    @Test
    fun editUtf8_shorterAndSameLength() {
        val file = writeManifest(buildManifest(utf8 = true))
        ManifestFile.open(file).let { parsed ->
            editManifestPoolString(file, parsed.poolStringInfo(9), "Test")
        }
        assertEquals("Test", readValue(file, 9))
        assertEquals("1.2.3", readValue(file, 6))
        assertEquals("com.example.test", readValue(file, 4))
        ManifestFile.open(file).let { parsed ->
            editManifestPoolString(file, parsed.poolStringInfo(6), "1.2.4")
        }
        assertEquals("1.2.4", readValue(file, 6))
        // The edited file still parses as a manifest.
        val data = ManifestFile.open(file).data
        assertEquals("Test", data.basic.appLabel)
        assertEquals("1.2.4", data.basic.versionName)
        assertEquals("com.example.test", data.basic.packageName)
    }

    @Test
    fun editUtf8_longerRebuildsPool() {
        // v0.1.14: a longer value rebuilds the pool instead of being
        // rejected. "Test App" (8 bytes) becomes "Test App Plus".
        val file = writeManifest(buildManifest(utf8 = true))
        val beforeSize = file.length()
        ManifestFile.open(file).let { parsed ->
            editManifestPoolString(file, parsed.poolStringInfo(9), "Test App Plus")
        }
        assertEquals("Test App Plus", readValue(file, 9))
        assertEquals("1.2.3", readValue(file, 6))
        assertTrue("rebuilt file must be longer", file.length() > beforeSize)
        // The edited file still parses as a manifest.
        val data = ManifestFile.open(file).data
        assertEquals("Test App Plus", data.basic.appLabel)
        assertEquals("1.2.3", data.basic.versionName)
        assertEquals("com.example.test", data.basic.packageName)
    }

    @Test
    fun editUtf8_absurdlyLongStillRejected() {
        // Only a value the length fields cannot express at all is
        // still rejected: 40000 chars tops out the 2-byte UTF-8
        // pool length (max 32767). The file is left untouched.
        val file = writeManifest(buildManifest(utf8 = true))
        val before = file.readBytes()
        var threw = false
        try {
            ManifestFile.open(file).let { parsed ->
                editManifestPoolString(file, parsed.poolStringInfo(9), "a".repeat(40000))
            }
        } catch (e: ManifestEditTooLongException) {
            threw = true
        }
        assertTrue("40000 chars must be rejected", threw)
        assertArrayEquals("file must not change on rejection", before, file.readBytes())
        assertEquals("Test App", readValue(file, 9))
    }

    @Test
    fun editUtf8_longStringTwoByteLength() {
        val long = "a".repeat(200)
        val file = writeManifest(buildManifest(utf8 = true, labelValue = long))
        // The 200-byte value uses two-byte length fields; shortening
        // to 150 must rewrite them in the same width and read back.
        ManifestFile.open(file).let { parsed ->
            val info = parsed.poolStringInfo(9)
            assertEquals(2, info.firstLengthWidth)
            assertEquals(2, info.secondLengthWidth)
            editManifestPoolString(file, info, "a".repeat(150))
        }
        assertEquals("a".repeat(150), readValue(file, 9))
        // v0.1.14: growing back past the old slot rebuilds the pool.
        ManifestFile.open(file).let { parsed ->
            editManifestPoolString(file, parsed.poolStringInfo(9), "a".repeat(201))
        }
        assertEquals("a".repeat(201), readValue(file, 9))
    }

    @Test
    fun editUtf16_shorterAndLonger() {
        val file = writeManifest(buildManifest(utf8 = false))
        ManifestFile.open(file).let { parsed ->
            editManifestPoolString(file, parsed.poolStringInfo(9), "Test")
        }
        assertEquals("Test", readValue(file, 9))
        assertEquals("1.2.3", readValue(file, 6))
        // v0.1.14: 7 chars in a 5-char UTF-16 slot rebuilds the pool.
        ManifestFile.open(file).let { parsed ->
            editManifestPoolString(file, parsed.poolStringInfo(6), "1.2.3.4")
        }
        assertEquals("1.2.3.4", readValue(file, 6))
        assertEquals("Test", readValue(file, 9))
    }

    // ---- v0.1.9: fixed-size typed attributes ----

    @Test
    fun numericPositionsRecorded() {
        val basic = ManifestFile.parse(buildManifestNumeric(utf8 = true)).data.basic
        assertEquals(42, basic.versionCode)
        assertNotNull(basic.versionCodeDataPos)
        assertEquals(29, basic.minSdkVersion)
        assertNotNull(basic.minSdkDataPos)
        assertEquals(35, basic.targetSdkVersion)
        assertNotNull(basic.targetSdkDataPos)
        assertEquals("35", basic.compileSdkVersion)
        assertNotNull(basic.compileSdkDataPos)
        assertEquals(true, basic.debuggable)
        assertNotNull(basic.debuggableDataPos)
        val basic16 = ManifestFile.parse(buildManifestNumeric(utf8 = false)).data.basic
        assertEquals(42, basic16.versionCode)
        assertNotNull(basic16.versionCodeDataPos)
        assertNotNull(basic16.debuggableDataPos)
    }

    @Test
    fun editNumericValues() {
        val file = writeManifest(buildManifestNumeric(utf8 = true))
        val basic = ManifestFile.open(file).data.basic
        editManifestTypedInt(file, basic.versionCodeDataPos!!, 43) {
            it.basic.versionCode == 43
        }
        editManifestTypedInt(file, basic.minSdkDataPos!!, 30) {
            it.basic.minSdkVersion == 30
        }
        editManifestTypedInt(file, basic.targetSdkDataPos!!, 34) {
            it.basic.targetSdkVersion == 34
        }
        editManifestTypedInt(file, basic.compileSdkDataPos!!, 34) {
            it.basic.compileSdkVersion?.toIntOrNull() == 34
        }
        val edited = ManifestFile.open(file).data.basic
        assertEquals(43, edited.versionCode)
        assertEquals(30, edited.minSdkVersion)
        assertEquals(34, edited.targetSdkVersion)
        assertEquals("34", edited.compileSdkVersion)
        // String attributes are untouched by the numeric edits.
        assertEquals("com.example.test", edited.packageName)
        assertEquals("1.2.3", edited.versionName)
        assertEquals("Test App", edited.appLabel)
    }

    @Test
    fun editDebuggableFlips() {
        val file = writeManifest(buildManifestNumeric(utf8 = true))
        val basic = ManifestFile.open(file).data.basic
        editManifestTypedInt(file, basic.debuggableDataPos!!, 0) {
            it.basic.debuggable == false
        }
        assertEquals(false, ManifestFile.open(file).data.basic.debuggable)
        editManifestTypedInt(file, basic.debuggableDataPos!!, 1) {
            it.basic.debuggable == true
        }
        assertEquals(true, ManifestFile.open(file).data.basic.debuggable)
    }

    @Test
    fun numericValidation() {
        assertTrue(manifestNumericValid("versionCode", 0))
        assertTrue(manifestNumericValid("versionCode", 42))
        assertFalse(manifestNumericValid("versionCode", -1))
        assertTrue(manifestNumericValid("minSdk", 1))
        assertFalse(manifestNumericValid("minSdk", 0))
        assertFalse(manifestNumericValid("targetSdk", -5))
        assertTrue(manifestNumericValid("compileSdk", 35))
        assertFalse(manifestNumericValid("debuggable", 1))
        assertFalse(manifestNumericValid("package", 1))
        // A meta-data integer has no lower bound (v0.1.23): any
        // integer is a legal meta-data value, negative included.
        assertTrue(manifestNumericValid("metaData", 0))
        assertTrue(manifestNumericValid("metaData", 42))
        assertTrue(manifestNumericValid("metaData", -5))
    }

    // ---- v0.1.23: meta-data values ----

    @Test
    fun editMetaDataStringValue() {
        val file = writeManifest(buildManifestWithMetaData(utf8 = true))
        val parsed = ManifestFile.open(file)
        val meta = parsed.data.groups[0].components[0].metaData[0]
        assertEquals("com.example.KEY", meta.name)
        assertEquals("hello", meta.value)
        assertEquals(16, meta.valuePoolIndex)
        assertTrue(meta.isStringValue)
        editManifestPoolString(file, parsed.poolStringInfo(16), "hi")
        val edited = ManifestFile.open(file).data
        assertEquals("hi", metaValue(edited, ".MainActivity", "com.example.KEY"))
        // The other meta-data entries are untouched.
        assertEquals("42", metaValue(edited, ".MainActivity", "com.example.INT"))
        assertEquals("true", metaValue(edited, ".MainActivity", "com.example.BOOL"))
        // v0.1.14: a longer value rebuilds the pool.
        ManifestFile.open(file).let { open ->
            editManifestPoolString(file, open.poolStringInfo(16), "hello world plus")
        }
        val grown = ManifestFile.open(file).data
        assertEquals(
            "hello world plus",
            metaValue(grown, ".MainActivity", "com.example.KEY")
        )
        assertEquals("42", metaValue(grown, ".MainActivity", "com.example.INT"))
        assertEquals("true", metaValue(grown, ".MainActivity", "com.example.BOOL"))
        assertEquals("com.example.test", grown.basic.packageName)
        assertEquals("1.2.3", grown.basic.versionName)
    }

    @Test
    fun editMetaDataNumericValues() {
        val file = writeManifest(buildManifestWithMetaData(utf8 = true))
        val parsed = ManifestFile.open(file)
        val metas = parsed.data.groups[0].components[0].metaData
        assertEquals(3, metas.size)
        val intMeta = metas[1]
        val boolMeta = metas[2]
        assertEquals("com.example.INT", intMeta.name)
        assertEquals("42", intMeta.value)
        assertNotNull(intMeta.valueDataPos)
        assertEquals(0x10, intMeta.valueDataType)
        assertTrue(intMeta.isNumericValue)
        assertEquals("com.example.BOOL", boolMeta.name)
        assertEquals("true", boolMeta.value)
        assertNotNull(boolMeta.valueDataPos)
        assertEquals(0x12, boolMeta.valueDataType)
        assertTrue(boolMeta.isBooleanValue)
        backupManifestFile(file)
        editManifestTypedInt(file, intMeta.valueDataPos!!, 43) {
            metaValue(it, ".MainActivity", "com.example.INT") == "43"
        }
        editManifestTypedInt(file, boolMeta.valueDataPos!!, 0) {
            metaValue(it, ".MainActivity", "com.example.BOOL") == "false"
        }
        val edited = ManifestFile.open(file).data
        assertEquals("43", metaValue(edited, ".MainActivity", "com.example.INT"))
        assertEquals("false", metaValue(edited, ".MainActivity", "com.example.BOOL"))
        assertEquals("hello", metaValue(edited, ".MainActivity", "com.example.KEY"))
        assertTrue(restoreManifestBackup(file))
        val restored = ManifestFile.open(file).data
        assertEquals("42", metaValue(restored, ".MainActivity", "com.example.INT"))
        assertEquals("true", metaValue(restored, ".MainActivity", "com.example.BOOL"))
        assertEquals("hello", metaValue(restored, ".MainActivity", "com.example.KEY"))
    }

    @Test
    fun editRealSelfApkMetaDataString() {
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
        val parsed = ManifestFile.open(manifestFile)
        assertEquals("com.tuxunmanager.android", parsed.data.basic.packageName)
        val startup = parsed.data.groups.flatMap { it.components }
            .single { it.name.endsWith("InitializationProvider") }
        assertEquals(3, startup.metaData.size)
        assertTrue(startup.metaData.all { it.value == "androidx.startup" })
        val editedIndex = startup.metaData[0].valuePoolIndex
        assertNotNull("meta-data value must be a pool string", editedIndex)
        // Entries sharing the edited entry's pool string change
        // together: that is how a string pool works, not a bug.
        val sharedCount = startup.metaData.count { it.valuePoolIndex == editedIndex }
        assertTrue("at least the edited entry shares its pool string", sharedCount >= 1)
        backupManifestFile(manifestFile)
        assertTrue("backup must exist after backup", manifestBackupFile(manifestFile).exists())
        val shorter = "androidx.startu"
        ManifestFile.open(manifestFile).let { open ->
            editManifestPoolString(manifestFile, open.poolStringInfo(editedIndex!!), shorter)
        }
        val edited = ManifestFile.open(manifestFile).data
        val startupEdited = edited.groups.flatMap { it.components }
            .single { it.name.endsWith("InitializationProvider") }
        assertEquals(
            sharedCount,
            startupEdited.metaData.count { it.value == shorter }
        )
        assertEquals(
            3 - sharedCount,
            startupEdited.metaData.count { it.value == "androidx.startup" }
        )
        // The resource-reference meta-data is untouched.
        val fileProvider = edited.groups.flatMap { it.components }
            .single { it.name.endsWith("FileProvider") }
        assertEquals("@0x7f0c0000", fileProvider.metaData[0].value)
        assertTrue(restoreManifestBackup(manifestFile))
        val restored = ManifestFile.open(manifestFile).data
        val startupRestored = restored.groups.flatMap { it.components }
            .single { it.name.endsWith("InitializationProvider") }
        assertTrue(startupRestored.metaData.all { it.value == "androidx.startup" })
    }

    /** The aapt2-built fixture (metatest.apk, built with aapt2 link
     *  from a text manifest): one activity with an integer meta-data
     *  (42), a boolean meta-data (true) and a string meta-data
     *  ("hello"). A real binary manifest, not a synthetic builder. */
    @Test
    fun editMetaTestApkMetaDataValues() {
        val bytes = javaClass.classLoader
            ?.getResourceAsStream("metatest.apk")?.readBytes()
        assumeTrue("metatest.apk fixture not present", bytes != null)
        val apkFile = tempFolder.newFile("metatest.apk")
        apkFile.writeBytes(bytes!!)
        val manifestFile = tempFolder.newFile("AndroidManifest.xml")
        ZipFile(apkFile).use { zip ->
            val entry = zip.getEntry("AndroidManifest.xml")
            assertNotNull("APK has no AndroidManifest.xml", entry)
            zip.getInputStream(entry).use { input ->
                manifestFile.outputStream().use { out -> input.copyTo(out) }
            }
        }
        val parsed = ManifestFile.open(manifestFile)
        assertEquals("com.example.metatest", parsed.data.basic.packageName)
        val activity = parsed.data.groups.flatMap { it.components }
            .single { it.name == ".MainActivity" }
        assertEquals(3, activity.metaData.size)
        val intMeta = activity.metaData[0]
        assertEquals("com.example.INT_VALUE", intMeta.name)
        assertEquals("42", intMeta.value)
        assertNull(intMeta.valuePoolIndex)
        assertNotNull(intMeta.valueDataPos)
        assertEquals(0x10, intMeta.valueDataType)
        assertTrue(intMeta.isNumericValue)
        val boolMeta = activity.metaData[1]
        assertEquals("com.example.BOOL_VALUE", boolMeta.name)
        assertEquals("true", boolMeta.value)
        assertNull(boolMeta.valuePoolIndex)
        assertNotNull(boolMeta.valueDataPos)
        assertEquals(0x12, boolMeta.valueDataType)
        assertTrue(boolMeta.isBooleanValue)
        val strMeta = activity.metaData[2]
        assertEquals("com.example.STR_VALUE", strMeta.name)
        assertEquals("hello", strMeta.value)
        assertNotNull(strMeta.valuePoolIndex)
        assertTrue(strMeta.isStringValue)
        backupManifestFile(manifestFile)
        assertTrue("backup must exist after backup", manifestBackupFile(manifestFile).exists())
        editManifestTypedInt(manifestFile, intMeta.valueDataPos!!, 43) {
            metaValue(it, ".MainActivity", "com.example.INT_VALUE") == "43"
        }
        editManifestTypedInt(manifestFile, boolMeta.valueDataPos!!, 0) {
            metaValue(it, ".MainActivity", "com.example.BOOL_VALUE") == "false"
        }
        ManifestFile.open(manifestFile).let { open ->
            editManifestPoolString(
                manifestFile, open.poolStringInfo(strMeta.valuePoolIndex!!), "hi"
            )
        }
        val edited = ManifestFile.open(manifestFile).data
        assertEquals("43", metaValue(edited, ".MainActivity", "com.example.INT_VALUE"))
        assertEquals("false", metaValue(edited, ".MainActivity", "com.example.BOOL_VALUE"))
        assertEquals("hi", metaValue(edited, ".MainActivity", "com.example.STR_VALUE"))
        assertTrue(restoreManifestBackup(manifestFile))
        val restored = ManifestFile.open(manifestFile).data
        assertEquals("42", metaValue(restored, ".MainActivity", "com.example.INT_VALUE"))
        assertEquals("true", metaValue(restored, ".MainActivity", "com.example.BOOL_VALUE"))
        assertEquals("hello", metaValue(restored, ".MainActivity", "com.example.STR_VALUE"))
    }

    /** Top-level meta-data editing (v0.1.28): every value on both
     *  layers, through the same edit functions the screens call.
     *  The resource reference has no editable position. */
    @Test
    fun editTopLevelMetaDataValues() {
        val file = writeManifest(buildManifestWithTopMetaData(utf8 = true))
        val parsed = ManifestFile.open(file).data
        assertEquals("com.example.test", parsed.basic.packageName)
        assertEquals(5, parsed.applicationMetaData.size)
        assertEquals(4, parsed.manifestMetaData.size)
        val appStr = parsed.applicationMetaData[0]
        assertEquals("com.example.APP_STR", appStr.name)
        assertEquals("app-hello", appStr.value)
        assertEquals(14, appStr.valuePoolIndex)
        assertTrue(appStr.isStringValue)
        val appInt = parsed.applicationMetaData[1]
        assertEquals("44", appInt.value)
        assertNotNull(appInt.valueDataPos)
        assertEquals(0x10, appInt.valueDataType)
        assertTrue(appInt.isNumericValue)
        val appBool = parsed.applicationMetaData[2]
        assertEquals("true", appBool.value)
        assertNotNull(appBool.valueDataPos)
        assertEquals(0x12, appBool.valueDataType)
        assertTrue(appBool.isBooleanValue)
        val appRef = parsed.applicationMetaData[3]
        assertEquals("@0x7f0c0001", appRef.value)
        assertNull(appRef.valuePoolIndex)
        assertNull(appRef.valueDataPos)
        assertNull(appRef.valueDataType)
        // Same name in both layers, different values: editing one
        // must not touch the other.
        assertEquals(
            "100", topMetaValue(parsed, "application", "com.example.SHARED")
        )
        assertEquals(
            "200", topMetaValue(parsed, "manifest", "com.example.SHARED")
        )
        backupManifestFile(file)
        assertTrue("backup must exist after backup", manifestBackupFile(file).exists())
        // Fixed-size values first: the long string edit below
        // rebuilds the pool and moves every recorded position.
        editManifestTypedInt(file, appInt.valueDataPos!!, 45) {
            topMetaValue(it, "application", "com.example.APP_INT") == "45"
        }
        editManifestTypedInt(file, appBool.valueDataPos!!, 0) {
            topMetaValue(it, "application", "com.example.APP_BOOL") == "false"
        }
        val manInt = parsed.manifestMetaData[1]
        editManifestTypedInt(file, manInt.valueDataPos!!, 42) {
            topMetaValue(it, "manifest", "com.example.MANIFEST_INT") == "42"
        }
        val manBool = parsed.manifestMetaData[2]
        editManifestTypedInt(file, manBool.valueDataPos!!, 1) {
            topMetaValue(it, "manifest", "com.example.MANIFEST_BOOL") == "true"
        }
        // Same name, different layer: only the application one moves.
        val appShared = parsed.applicationMetaData[4]
        editManifestTypedInt(file, appShared.valueDataPos!!, 101) {
            topMetaValue(it, "application", "com.example.SHARED") == "101"
        }
        assertEquals(
            "200",
            topMetaValue(
                ManifestFile.open(file).data, "manifest", "com.example.SHARED"
            )
        )
        // Strings: one shorter (in place), one longer (pool rebuild).
        ManifestFile.open(file).let { open ->
            editManifestPoolString(file, open.poolStringInfo(14), "app-hi")
        }
        ManifestFile.open(file).let { open ->
            editManifestPoolString(file, open.poolStringInfo(18), "top-hello-longer!")
        }
        val edited = ManifestFile.open(file).data
        assertEquals("app-hi", topMetaValue(edited, "application", "com.example.APP_STR"))
        assertEquals("45", topMetaValue(edited, "application", "com.example.APP_INT"))
        assertEquals("false", topMetaValue(edited, "application", "com.example.APP_BOOL"))
        assertEquals(
            "@0x7f0c0001", topMetaValue(edited, "application", "com.example.APP_REF")
        )
        assertEquals("101", topMetaValue(edited, "application", "com.example.SHARED"))
        assertEquals(
            "top-hello-longer!",
            topMetaValue(edited, "manifest", "com.example.MANIFEST_STR")
        )
        assertEquals("42", topMetaValue(edited, "manifest", "com.example.MANIFEST_INT"))
        assertEquals("true", topMetaValue(edited, "manifest", "com.example.MANIFEST_BOOL"))
        assertEquals("200", topMetaValue(edited, "manifest", "com.example.SHARED"))
        assertTrue(restoreManifestBackup(file))
        val restored = ManifestFile.open(file).data
        assertEquals(
            "app-hello", topMetaValue(restored, "application", "com.example.APP_STR")
        )
        assertEquals("44", topMetaValue(restored, "application", "com.example.APP_INT"))
        assertEquals("true", topMetaValue(restored, "application", "com.example.APP_BOOL"))
        assertEquals(
            "100", topMetaValue(restored, "application", "com.example.SHARED")
        )
        assertEquals(
            "top-hello", topMetaValue(restored, "manifest", "com.example.MANIFEST_STR")
        )
        assertEquals("43", topMetaValue(restored, "manifest", "com.example.MANIFEST_INT"))
        assertEquals(
            "false", topMetaValue(restored, "manifest", "com.example.MANIFEST_BOOL")
        )
        assertEquals("200", topMetaValue(restored, "manifest", "com.example.SHARED"))
    }

    /** The aapt2-built fixture (topmeta.apk, built with aapt2 link
     *  from a text manifest): three meta-data entries on each of
     *  the application and manifest elements (a string, an integer
     *  and a boolean), plus a resource reference on the manifest
     *  element. A real binary manifest, not a synthetic builder. */
    @Test
    fun editTopMetaApkMetaDataValues() {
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
        val parsed = ManifestFile.open(manifestFile)
        assertEquals("com.example.topmeta", parsed.data.basic.packageName)
        assertEquals(4, parsed.data.manifestMetaData.size)
        assertEquals(3, parsed.data.applicationMetaData.size)
        val manStr = parsed.data.manifestMetaData[0]
        assertEquals("com.example.MANIFEST_STR", manStr.name)
        assertEquals("top-hello", manStr.value)
        assertNotNull(manStr.valuePoolIndex)
        assertTrue(manStr.isStringValue)
        val manInt = parsed.data.manifestMetaData[1]
        assertEquals("com.example.MANIFEST_INT", manInt.name)
        assertEquals("43", manInt.value)
        assertNull(manInt.valuePoolIndex)
        assertNotNull(manInt.valueDataPos)
        assertEquals(0x10, manInt.valueDataType)
        assertTrue(manInt.isNumericValue)
        val manBool = parsed.data.manifestMetaData[2]
        assertEquals("com.example.MANIFEST_BOOL", manBool.name)
        assertEquals("false", manBool.value)
        assertNull(manBool.valuePoolIndex)
        assertNotNull(manBool.valueDataPos)
        assertEquals(0x12, manBool.valueDataType)
        assertTrue(manBool.isBooleanValue)
        val manRef = parsed.data.manifestMetaData[3]
        assertEquals("com.example.MANIFEST_REF", manRef.name)
        assertEquals("@0x0106000b", manRef.value)
        assertNull(manRef.valuePoolIndex)
        assertNull(manRef.valueDataPos)
        assertNull(manRef.valueDataType)
        val appStr = parsed.data.applicationMetaData[0]
        assertEquals("com.example.APP_STR", appStr.name)
        assertEquals("app-hello", appStr.value)
        assertNotNull(appStr.valuePoolIndex)
        assertTrue(appStr.isStringValue)
        val appInt = parsed.data.applicationMetaData[1]
        assertEquals("com.example.APP_INT", appInt.name)
        assertEquals("44", appInt.value)
        assertTrue(appInt.isNumericValue)
        val appBool = parsed.data.applicationMetaData[2]
        assertEquals("com.example.APP_BOOL", appBool.name)
        assertEquals("true", appBool.value)
        assertTrue(appBool.isBooleanValue)
        backupManifestFile(manifestFile)
        assertTrue("backup must exist after backup", manifestBackupFile(manifestFile).exists())
        editManifestTypedInt(manifestFile, manInt.valueDataPos!!, 42) {
            topMetaValue(it, "manifest", "com.example.MANIFEST_INT") == "42"
        }
        editManifestTypedInt(manifestFile, manBool.valueDataPos!!, 1) {
            topMetaValue(it, "manifest", "com.example.MANIFEST_BOOL") == "true"
        }
        editManifestTypedInt(manifestFile, appInt.valueDataPos!!, 45) {
            topMetaValue(it, "application", "com.example.APP_INT") == "45"
        }
        editManifestTypedInt(manifestFile, appBool.valueDataPos!!, 0) {
            topMetaValue(it, "application", "com.example.APP_BOOL") == "false"
        }
        ManifestFile.open(manifestFile).let { open ->
            editManifestPoolString(
                manifestFile, open.poolStringInfo(appStr.valuePoolIndex!!), "app-hi"
            )
        }
        ManifestFile.open(manifestFile).let { open ->
            editManifestPoolString(
                manifestFile, open.poolStringInfo(manStr.valuePoolIndex!!), "top-hello!"
            )
        }
        val edited = ManifestFile.open(manifestFile).data
        assertEquals(
            "top-hello!", topMetaValue(edited, "manifest", "com.example.MANIFEST_STR")
        )
        assertEquals("42", topMetaValue(edited, "manifest", "com.example.MANIFEST_INT"))
        assertEquals("true", topMetaValue(edited, "manifest", "com.example.MANIFEST_BOOL"))
        assertEquals(
            "@0x0106000b", topMetaValue(edited, "manifest", "com.example.MANIFEST_REF")
        )
        assertEquals("app-hi", topMetaValue(edited, "application", "com.example.APP_STR"))
        assertEquals("45", topMetaValue(edited, "application", "com.example.APP_INT"))
        assertEquals("false", topMetaValue(edited, "application", "com.example.APP_BOOL"))
        assertTrue(restoreManifestBackup(manifestFile))
        val restored = ManifestFile.open(manifestFile).data
        assertEquals(
            "top-hello", topMetaValue(restored, "manifest", "com.example.MANIFEST_STR")
        )
        assertEquals("43", topMetaValue(restored, "manifest", "com.example.MANIFEST_INT"))
        assertEquals(
            "false", topMetaValue(restored, "manifest", "com.example.MANIFEST_BOOL")
        )
        assertEquals(
            "app-hello", topMetaValue(restored, "application", "com.example.APP_STR")
        )
        assertEquals("44", topMetaValue(restored, "application", "com.example.APP_INT"))
        assertEquals("true", topMetaValue(restored, "application", "com.example.APP_BOOL"))
    }

    @Test
    fun hexVersionCodeHasNoDataPos() {
        // A versionCode stored as INT_HEX has no writable decimal
        // slot: the row must not be editable.
        val basic = ManifestFile.parse(
            buildManifestNumeric(utf8 = true, versionCodeAttr = Attr(0, 10, 0x11, 0x2A))
        ).data.basic
        assertNull(basic.versionCodeDataPos)
    }

    @Test
    fun backupAndRestore() {
        val file = writeManifest(buildManifest(utf8 = true))
        val original = file.readBytes()
        assertFalse("no backup before the first edit", manifestBackupFile(file).exists())
        backupManifestFile(file)
        assertArrayEquals(original, manifestBackupFile(file).readBytes())
        ManifestFile.open(file).let { parsed ->
            editManifestPoolString(file, parsed.poolStringInfo(9), "Test")
        }
        assertEquals("Test", readValue(file, 9))
        // A second backup keeps the first one: it still holds the
        // pre-edit original, so restore undoes every edit.
        backupManifestFile(file)
        assertArrayEquals(original, manifestBackupFile(file).readBytes())
        assertTrue(restoreManifestBackup(file))
        assertArrayEquals(original, file.readBytes())
        assertEquals("Test App", readValue(file, 9))
        assertFalse(restoreManifestBackup(tempFolder.newFile("nobackup.xml")))
    }

    // ---- real-manifest regression test (same lookup as ArscEditorTest) ----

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
    fun editRealSelfApkManifest() {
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
        val parsed = ManifestFile.open(manifestFile)
        assertEquals("com.tuxunmanager.android", parsed.data.basic.packageName)
        val originalVersion = parsed.data.basic.versionName
        assertTrue("version name must be present", originalVersion.isNotEmpty())
        assumeTrue("version name too short to shorten", originalVersion.length >= 3)
        val index = parsed.data.basic.versionNamePoolIndex
        assertNotNull("versionName must be a pool string in a real manifest", index)
        val shorter = originalVersion.dropLast(2)
        backupManifestFile(manifestFile)
        assertTrue("backup must exist after backup", manifestBackupFile(manifestFile).exists())
        ManifestFile.open(manifestFile).let { open ->
            editManifestPoolString(manifestFile, open.poolStringInfo(index!!), shorter)
        }
        assertEquals(shorter, readValue(manifestFile, index!!))
        val edited = ManifestFile.open(manifestFile).data
        assertEquals("com.tuxunmanager.android", edited.basic.packageName)
        assertEquals(shorter, edited.basic.versionName)
        assertTrue(restoreManifestBackup(manifestFile))
        assertEquals(originalVersion, readValue(manifestFile, index))
        assertEquals(
            originalVersion,
            ManifestFile.open(manifestFile).data.basic.versionName
        )
    }

    @Test
    fun editRealSelfApkManifestNumeric() {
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
        val basic = ManifestFile.open(manifestFile).data.basic
        assertEquals("com.tuxunmanager.android", basic.packageName)
        val origCode = basic.versionCode
        val origTarget = basic.targetSdkVersion
        assumeTrue("versionCode must be present", origCode != 0)
        assumeTrue("targetSdk must be present", origTarget != null)
        assertNotNull("versionCode must be INT_DEC in a real manifest", basic.versionCodeDataPos)
        assertNotNull("minSdk must be INT_DEC in a real manifest", basic.minSdkDataPos)
        assertNotNull("targetSdk must be INT_DEC in a real manifest", basic.targetSdkDataPos)
        assertNotNull("compileSdk must be INT_DEC in a real manifest", basic.compileSdkDataPos)
        assertNotNull("compileSdk must read as a number", basic.compileSdkVersion?.toIntOrNull())
        // Our release build sets no debuggable attribute.
        assertNull(basic.debuggableDataPos)
        backupManifestFile(manifestFile)
        assertTrue("backup must exist after backup", manifestBackupFile(manifestFile).exists())
        val codePos = basic.versionCodeDataPos!!
        val targetPos = basic.targetSdkDataPos!!
        val newCode = if (origCode > 0) origCode - 1 else 1
        val newTarget = origTarget!! - 1
        editManifestTypedInt(manifestFile, codePos, newCode) {
            it.basic.versionCode == newCode
        }
        assertEquals(newCode, ManifestFile.open(manifestFile).data.basic.versionCode)
        editManifestTypedInt(manifestFile, targetPos, newTarget) {
            it.basic.targetSdkVersion == newTarget
        }
        assertEquals(newTarget, ManifestFile.open(manifestFile).data.basic.targetSdkVersion)
        assertTrue(restoreManifestBackup(manifestFile))
        val restored = ManifestFile.open(manifestFile).data.basic
        assertEquals(origCode, restored.versionCode)
        assertEquals(origTarget, restored.targetSdkVersion)
        assertEquals(basic.minSdkVersion, restored.minSdkVersion)
    }

    // ---- v0.1.33: exported switch ----

    /** Manifest with one exported activity and one service
     *  without the attribute (v0.1.33). Extra pool indices:
     *  activity 10, .MainActivity 11, name 12, exported 13,
     *  service 14, .SyncService 15. */
    private fun buildManifestWithExported(utf8: Boolean): ByteArray {
        val poolStrings = strings + listOf(
            "activity", ".MainActivity", "name", "exported",
            "service", ".SyncService"
        )
        val body = ByteArrayOutputStream()
        body.write(stringPoolChunk(poolStrings, utf8))
        startNamespace(body, 1, 0)
        startElement(
            body, 2, listOf(
                Attr(-1, 3, 0x03, 4),
                strAttr(5, 6)
            )
        )
        startElement(body, 7, listOf(strAttr(8, 9)))
        startElement(
            body, 10, listOf(strAttr(12, 11), boolAttr(13, true))
        )
        endElement(body, 10)
        startElement(body, 14, listOf(strAttr(12, 15)))
        endElement(body, 14)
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
    fun editComponentExportedSynthetic() {
        val original = buildManifestWithExported(utf8 = true)
        val file = writeManifest(original)
        val parsed = ManifestFile.open(file)
        val activity = parsed.data.groups.single { it.type == "Activity" }
            .components.single()
        assertEquals(".MainActivity", activity.name)
        assertEquals(true, activity.exported)
        assertNotNull(activity.exportedDataPos)
        assertTrue(activity.isExportedEditable)
        val service = parsed.data.groups.single { it.type == "Service" }
            .components.single()
        assertNull(exportedOfComponent(parsed.data, ".SyncService"))
        assertFalse(service.isExportedEditable)
        assertNull(exportedOfComponent(parsed.data, ".NoSuchComponent"))
        // Flip true -> false, then back: aapt2 writes true as
        // 0xFFFFFFFF, false as 0.
        backupManifestFile(file)
        val dataPos = activity.exportedDataPos!!
        editManifestTypedInt(file, dataPos, 0) {
            exportedOfComponent(it, ".MainActivity") == false
        }
        assertEquals(
            false,
            exportedOfComponent(ManifestFile.open(file).data, ".MainActivity")
        )
        editManifestTypedInt(file, dataPos, 0xFFFFFFFF.toInt()) {
            exportedOfComponent(it, ".MainActivity") == true
        }
        assertEquals(
            true,
            exportedOfComponent(ManifestFile.open(file).data, ".MainActivity")
        )
        // In-place write: the file size never moves, and the
        // structure still walks cleanly.
        assertEquals(original.size, file.readBytes().size)
        verifyManifestStructure(file.readBytes())
        assertTrue(restoreManifestBackup(file))
        assertArrayEquals(original, file.readBytes())
        assertEquals(
            true,
            exportedOfComponent(ManifestFile.open(file).data, ".MainActivity")
        )
    }

    @Test
    fun editRealSelfApkComponentExported() {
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
        val data = ManifestFile.open(manifestFile).data
        assertEquals("com.tuxunmanager.android", data.basic.packageName)
        // aapt2 writes exported as a boolean (0x12): true is
        // 0xFFFFFFFF, false is 0. All four components declare it.
        val all = data.groups.flatMap { it.components }
        assertEquals(4, all.size)
        for (component in all) {
            assertNotNull(
                "${component.name} must declare exported",
                component.exportedDataPos
            )
            assertTrue(component.isExportedEditable)
        }
        assertEquals(
            true,
            exportedOfComponent(data, "com.tuxunmanager.android.MainActivity")
        )
        assertEquals(
            false,
            exportedOfComponent(data, "androidx.core.content.FileProvider")
        )
        backupManifestFile(manifestFile)
        val mainPos = all.single { it.name.endsWith("MainActivity") }.exportedDataPos!!
        val providerPos = all.single { it.name.endsWith("FileProvider") }.exportedDataPos!!
        editManifestTypedInt(manifestFile, mainPos, 0) {
            exportedOfComponent(it, "com.tuxunmanager.android.MainActivity") == false
        }
        assertEquals(
            false,
            exportedOfComponent(
                ManifestFile.open(manifestFile).data,
                "com.tuxunmanager.android.MainActivity"
            )
        )
        editManifestTypedInt(manifestFile, providerPos, 0xFFFFFFFF.toInt()) {
            exportedOfComponent(it, "androidx.core.content.FileProvider") == true
        }
        assertEquals(
            true,
            exportedOfComponent(
                ManifestFile.open(manifestFile).data,
                "androidx.core.content.FileProvider"
            )
        )
        // The other two components are untouched, and the file
        // size never moves (in-place 4-byte writes).
        assertEquals(
            false,
            exportedOfComponent(
                ManifestFile.open(manifestFile).data,
                "androidx.startup.InitializationProvider"
            )
        )
        assertEquals(
            true,
            exportedOfComponent(
                ManifestFile.open(manifestFile).data,
                "androidx.profileinstaller.ProfileInstallReceiver"
            )
        )
        assertEquals(original.size, manifestFile.readBytes().size)
        verifyManifestStructure(manifestFile.readBytes())
        assertTrue(restoreManifestBackup(manifestFile))
        assertArrayEquals(original, manifestFile.readBytes())
        assertEquals(
            true,
            exportedOfComponent(
                ManifestFile.open(manifestFile).data,
                "com.tuxunmanager.android.MainActivity"
            )
        )
        assertEquals(
            false,
            exportedOfComponent(
                ManifestFile.open(manifestFile).data,
                "androidx.core.content.FileProvider"
            )
        )
    }

    // ---- v0.1.10: component and permission names ----

    @Test
    fun componentAndPermissionPoolIndicesRecorded() {
        val data = ManifestFile.parse(buildManifestWithEntries(utf8 = true)).data
        assertEquals(
            listOf("android.permission.INTERNET"),
            data.permissions.map { it.name }
        )
        assertEquals(12, data.permissions[0].poolIndex)
        assertEquals(1, data.groups.size)
        assertEquals("Activity", data.groups[0].type)
        assertEquals(".MainActivity", data.groups[0].components[0].name)
        assertEquals(14, data.groups[0].components[0].poolIndex)
        val data16 = ManifestFile.parse(buildManifestWithEntries(utf8 = false)).data
        assertEquals(12, data16.permissions[0].poolIndex)
        assertEquals(14, data16.groups[0].components[0].poolIndex)
    }

    @Test
    fun editComponentAndPermissionNames() {
        val file = writeManifest(buildManifestWithEntries(utf8 = true))
        val parsed = ManifestFile.open(file)
        val permIndex = parsed.data.permissions[0].poolIndex!!
        val compIndex = parsed.data.groups[0].components[0].poolIndex!!
        editManifestPoolString(
            file, parsed.poolStringInfo(permIndex), "android.permission.INTERNE"
        )
        editManifestPoolString(file, parsed.poolStringInfo(compIndex), ".MainActivit")
        val edited = ManifestFile.open(file).data
        assertEquals(
            listOf("android.permission.INTERNE"),
            edited.permissions.map { it.name }
        )
        assertEquals(".MainActivit", edited.groups[0].components[0].name)
        // Basic info is untouched by the component/permission edits.
        assertEquals("com.example.test", edited.basic.packageName)
        assertEquals("1.2.3", edited.basic.versionName)
        assertEquals("Test App", edited.basic.appLabel)
        // v0.1.14: a longer component name rebuilds the pool.
        ManifestFile.open(file).let { open ->
            editManifestPoolString(
                file, open.poolStringInfo(compIndex), ".MainActivityX"
            )
        }
        assertEquals(
            ".MainActivityX",
            ManifestFile.open(file).data.groups[0].components[0].name
        )
    }

    @Test
    fun editRealSelfApkComponentAndPermission() {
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
        val parsed = ManifestFile.open(manifestFile)
        assertEquals("com.tuxunmanager.android", parsed.data.basic.packageName)
        val component = parsed.data.groups
            .flatMap { it.components }
            .firstOrNull { it.poolIndex != null && it.name.length >= 3 }
        val permission = parsed.data.permissions
            .firstOrNull { it.poolIndex != null && it.name.length >= 3 }
        assumeTrue("no editable component in self APK", component != null)
        assumeTrue("no editable permission in self APK", permission != null)
        val compIndex = component!!.poolIndex!!
        val permIndex = permission!!.poolIndex!!
        val origComp = component.name
        val origPerm = permission.name
        val shorterComp = origComp.dropLast(1)
        val shorterPerm = origPerm.dropLast(1)
        backupManifestFile(manifestFile)
        assertTrue("backup must exist after backup", manifestBackupFile(manifestFile).exists())
        ManifestFile.open(manifestFile).let { open ->
            editManifestPoolString(manifestFile, open.poolStringInfo(compIndex), shorterComp)
        }
        ManifestFile.open(manifestFile).let { open ->
            editManifestPoolString(manifestFile, open.poolStringInfo(permIndex), shorterPerm)
        }
        val edited = ManifestFile.open(manifestFile).data
        assertTrue(
            edited.groups.flatMap { it.components }.any { it.name == shorterComp }
        )
        assertTrue(edited.permissions.any { it.name == shorterPerm })
        assertTrue(restoreManifestBackup(manifestFile))
        val restored = ManifestFile.open(manifestFile).data
        assertTrue(
            restored.groups.flatMap { it.components }.any { it.name == origComp }
        )
        assertTrue(restored.permissions.any { it.name == origPerm })
    }

    @Test
    fun editRealSelfApkManifestLonger() {
        // v0.1.14: the version name grows longer than its slot. The
        // rebuilt manifest must re-parse fully, with everything
        // else byte-identical to before.
        val apk = findSelfApk()
        assumeTrue("self APK not present (local-only regression test)", apk != null)
        val manifestFile = tempFolder.newFile("AndroidManifest-long.xml")
        ZipFile(apk).use { zip ->
            val entry = zip.getEntry("AndroidManifest.xml")
            assertNotNull("APK has no AndroidManifest.xml", entry)
            zip.getInputStream(entry).use { input ->
                manifestFile.outputStream().use { out -> input.copyTo(out) }
            }
        }
        val parsed = ManifestFile.open(manifestFile)
        assertEquals("com.tuxunmanager.android", parsed.data.basic.packageName)
        val originalVersion = parsed.data.basic.versionName
        assertTrue("version name must be present", originalVersion.isNotEmpty())
        val index = parsed.data.basic.versionNamePoolIndex
        assertNotNull("versionName must be a pool string in a real manifest", index)
        val beforeData = parsed.data
        val beforeSize = manifestFile.length()
        val longer = originalVersion + "加长版"
        backupManifestFile(manifestFile)
        assertTrue("backup must exist after backup", manifestBackupFile(manifestFile).exists())
        ManifestFile.open(manifestFile).let { open ->
            editManifestPoolString(manifestFile, open.poolStringInfo(index!!), longer)
        }
        assertEquals(longer, readValue(manifestFile, index!!))
        assertTrue("rebuilt file must be longer", manifestFile.length() > beforeSize)
        val edited = ManifestFile.open(manifestFile).data
        assertEquals(longer, edited.basic.versionName)
        assertEquals(beforeData.basic.packageName, edited.basic.packageName)
        assertEquals(beforeData.basic.versionCode, edited.basic.versionCode)
        assertEquals(beforeData.basic.minSdkVersion, edited.basic.minSdkVersion)
        assertEquals(beforeData.basic.targetSdkVersion, edited.basic.targetSdkVersion)
        assertEquals(beforeData.basic.compileSdkVersion, edited.basic.compileSdkVersion)
        assertEquals(beforeData.basic.appLabel, edited.basic.appLabel)
        assertEquals(beforeData.permissions, edited.permissions)
        // Chunk positions move when the pool grows: compare the
        // groups with positions stripped (v0.1.24 records filter /
        // child positions, v0.1.25 the component's own positions,
        // v0.1.33 the exported attribute's data position).
        fun stripPositions(groups: List<ManifestGroup>): List<ManifestGroup> =
            groups.map { group ->
                group.copy(components = group.components.map { component ->
                    component.copy(
                        startPos = -1, endPos = -1,
                        exportedDataPos = null,
                        intentFilters = component.intentFilters.map { filter ->
                            filter.copy(
                                startPos = -1, endPos = -1,
                                children = filter.children.map { child ->
                                    child.copy(startPos = -1, endPos = -1, nameDataPos = null)
                                }
                            )
                        },
                        metaData = component.metaData.map { meta ->
                            meta.copy(
                                valueDataPos = null,
                                // v0.1.78: the name data position
                                // moves with the pool rebuild too
                                // (v0.1.77 records it) — strip it
                                // like the value position.
                                nameDataPos = null,
                                startPos = -1, endPos = -1
                            )
                        }
                    )
                })
            }
        assertEquals(stripPositions(beforeData.groups), stripPositions(edited.groups))
        assertTrue(restoreManifestBackup(manifestFile))
        val restored = ManifestFile.open(manifestFile).data
        assertEquals(originalVersion, restored.basic.versionName)
        assertEquals(beforeData, restored)
    }
}

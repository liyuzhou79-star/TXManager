package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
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

class ManifestParserTest {

    @get:Rule
    val tempFolder = TemporaryFolder()

    // ---- little-endian writers for the synthetic manifest ----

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

    /**
     * One string pool chunk (UTF-8 when [utf8] is true, UTF-16
     * otherwise). NOTE: the offsets in the table are relative to the
     * string data area (stringsStart), which is the real AOSP format —
     * verified against a real APK. (ArscParserTest's builder writes
     * them relative to the chunk start instead; do not copy it.)
     */
    private fun stringPoolChunk(strings: List<String>, utf8: Boolean): ByteArray {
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

    private fun intAttr(name: Int, value: Int, ns: Int = 0): Attr {
        return Attr(ns, name, 0x10, value)
    }

    private fun boolAttr(name: Int, value: Boolean, ns: Int = 0): Attr {
        return Attr(ns, name, 0x12, if (value) 1 else 0)
    }

    /** The shared string table for the synthetic manifests below. */
    private val strings = listOf(
        "http://schemas.android.com/apk/res/android", // 0
        "android", // 1
        "manifest", // 2
        "package", // 3
        "com.example.test", // 4
        "versionCode", // 5
        "versionName", // 6
        "1.2.3", // 7
        "compileSdkVersion", // 8
        "uses-sdk", // 9
        "minSdkVersion", // 10
        "targetSdkVersion", // 11
        "application", // 12
        "label", // 13
        "Test App", // 14
        "debuggable", // 15
        "uses-permission", // 16
        "name", // 17
        "android.permission.INTERNET", // 18
        "android.permission.CAMERA", // 19
        "activity", // 20
        ".MainActivity", // 21
        "exported", // 22
        "intent-filter", // 23
        "action", // 24
        "android.intent.action.MAIN", // 25
        "category", // 26
        "android.intent.category.LAUNCHER", // 27
        "service", // 28
        ".SyncService", // 29
        "receiver", // 30
        ".BootReceiver", // 31
        "provider", // 32
        ".DataProvider", // 33
        "meta-data", // 34
        "com.example.KEY", // 35
        "hello", // 36
        "value", // 37
        "resource", // 38
        "data", // 39
        "scheme", // 40
        "https", // 41
        "host", // 42
        "example.com", // 43
        "mimeType", // 44
        "text/plain", // 45
        "android.intent.action.SYNC", // 46
        "android.intent.action.VIEW", // 47
        "com.example.META2", // 48
        "com.example.APP_KEY", // 49
        "app-value", // 50
        "com.example.MANIFEST_KEY", // 51
        "manifest-value", // 52
        "com.example.APP_INT", // 53
        "com.example.APP_REF" // 54
    )

    private fun buildManifest(utf8: Boolean, withResourceMap: Boolean): ByteArray {
        val body = ByteArrayOutputStream()
        body.write(stringPoolChunk(strings, utf8))
        if (withResourceMap) {
            // A resource map chunk (0x0180) the parser must skip.
            chunkHeader(body, 0x0180, 8, 8 + 4 * 2)
            putU32(body, 0x01010000)
            putU32(body, 0x01010001)
        }
        startNamespace(body, 1, 0)
        startElement(
            body, 2, listOf(
                Attr(-1, 3, 0x03, 4),
                intAttr(5, 42),
                strAttr(6, 7),
                intAttr(8, 35)
            )
        )
        startElement(body, 9, listOf(intAttr(10, 29), intAttr(11, 35)))
        endElement(body, 9)
        startElement(body, 16, listOf(strAttr(17, 18)))
        endElement(body, 16)
        startElement(body, 16, listOf(strAttr(17, 19)))
        endElement(body, 16)
        startElement(body, 12, listOf(strAttr(13, 14), boolAttr(15, true)))
        startElement(body, 20, listOf(strAttr(17, 21), boolAttr(22, true)))
        startElement(body, 23, emptyList())
        startElement(body, 24, listOf(strAttr(17, 25)))
        endElement(body, 24)
        startElement(body, 26, listOf(strAttr(17, 27)))
        endElement(body, 26)
        endElement(body, 23)
        // A second filter on the same activity: VIEW + a data
        // element (scheme + host), no category.
        startElement(body, 23, emptyList())
        startElement(body, 24, listOf(strAttr(17, 47)))
        endElement(body, 24)
        startElement(
            body, 39, listOf(strAttr(40, 41), strAttr(42, 43))
        )
        endElement(body, 39)
        endElement(body, 23)
        // One meta-data entry with a string value.
        startElement(body, 34, listOf(strAttr(17, 35), strAttr(37, 36)))
        endElement(body, 34)
        endElement(body, 20)
        startElement(body, 28, listOf(strAttr(17, 29)))
        // The service has one filter: SYNC + a data element that
        // only carries a mimeType.
        startElement(body, 23, emptyList())
        startElement(body, 24, listOf(strAttr(17, 46)))
        endElement(body, 24)
        startElement(body, 39, listOf(strAttr(44, 45)))
        endElement(body, 39)
        endElement(body, 23)
        endElement(body, 28)
        startElement(body, 30, listOf(strAttr(17, 31)))
        endElement(body, 30)
        startElement(body, 32, listOf(strAttr(17, 33)))
        // The provider has one meta-data entry whose value is a
        // resource reference, not a string.
        startElement(
            body, 34, listOf(
                strAttr(17, 48), Attr(0, 38, 0x01, 0x7F0C0000)
            )
        )
        endElement(body, 34)
        endElement(body, 32)
        endElement(body, 12)
        endElement(body, 2)
        endNamespace(body, 1, 0)

        val out = ByteArrayOutputStream()
        val total = 8 + body.size()
        chunkHeader(out, 0x0003, 8, total)
        out.write(body.toByteArray())
        return out.toByteArray()
    }

    private fun assertFullManifest(data: ManifestData) {
        val basic = data.basic
        assertEquals("com.example.test", basic.packageName)
        assertEquals("1.2.3", basic.versionName)
        assertEquals(42, basic.versionCode)
        assertEquals(29, basic.minSdkVersion)
        assertEquals(35, basic.targetSdkVersion)
        assertEquals("35", basic.compileSdkVersion)
        assertEquals("Test App", basic.appLabel)
        assertEquals(true, basic.debuggable)
        assertEquals(
            listOf("android.permission.CAMERA", "android.permission.INTERNET"),
            data.permissions.map { it.name }
        )
        // Pool indices recorded for in-place editing (v0.1.10):
        // CAMERA is pool 19, INTERNET is pool 18 in the table below.
        assertEquals(19, data.permissions[0].poolIndex)
        assertEquals(18, data.permissions[1].poolIndex)
        assertEquals(4, data.groups.size)
        assertEquals("Activity", data.groups[0].type)
        // Top-level meta-data (v0.1.27): this manifest has none at
        // either level — the component entries below must not leak
        // up here.
        assertTrue(data.applicationMetaData.isEmpty())
        assertTrue(data.manifestMetaData.isEmpty())
        assertEquals(".MainActivity", data.groups[0].components[0].name)
        assertTrue(data.groups[0].components[0].isLauncher)
        assertEquals(21, data.groups[0].components[0].poolIndex)
        assertEquals("Service", data.groups[1].type)
        assertEquals(".SyncService", data.groups[1].components[0].name)
        assertFalse(data.groups[1].components[0].isLauncher)
        assertEquals(29, data.groups[1].components[0].poolIndex)
        assertEquals("Receiver", data.groups[2].type)
        assertEquals(".BootReceiver", data.groups[2].components[0].name)
        assertEquals(31, data.groups[2].components[0].poolIndex)
        assertEquals("Provider", data.groups[3].type)
        assertEquals(".DataProvider", data.groups[3].components[0].name)
        assertEquals(33, data.groups[3].components[0].poolIndex)
        // Intent-filters and meta-data (v0.1.22).
        val main = data.groups[0].components[0]
        assertEquals(2, main.intentFilters.size)
        assertEquals(
            listOf("android.intent.action.MAIN"),
            main.intentFilters[0].actions
        )
        assertEquals(
            listOf("android.intent.category.LAUNCHER"),
            main.intentFilters[0].categories
        )
        assertTrue(main.intentFilters[0].data.isEmpty())
        assertEquals(
            listOf("android.intent.action.VIEW"),
            main.intentFilters[1].actions
        )
        assertTrue(main.intentFilters[1].categories.isEmpty())
        assertEquals(
            listOf("scheme=https, host=example.com"),
            main.intentFilters[1].data
        )
        assertEquals(1, main.metaData.size)
        assertEquals("com.example.KEY", main.metaData[0].name)
        assertEquals("hello", main.metaData[0].value)
        // Value positions for in-place editing (v0.1.23): the string
        // value lives at pool index 36 ("hello").
        assertEquals(36, main.metaData[0].valuePoolIndex)
        assertNull(main.metaData[0].valueDataPos)
        assertNull(main.metaData[0].valueDataType)
        assertTrue(main.metaData[0].isStringValue)
        assertFalse(main.metaData[0].isNumericValue)
        assertFalse(main.metaData[0].isBooleanValue)
        val service = data.groups[1].components[0]
        assertEquals(1, service.intentFilters.size)
        assertEquals(
            listOf("android.intent.action.SYNC"),
            service.intentFilters[0].actions
        )
        assertTrue(service.intentFilters[0].categories.isEmpty())
        assertEquals(
            listOf("mimeType=text/plain"),
            service.intentFilters[0].data
        )
        assertTrue(service.metaData.isEmpty())
        val receiver = data.groups[2].components[0]
        assertTrue(receiver.intentFilters.isEmpty())
        assertTrue(receiver.metaData.isEmpty())
        val provider = data.groups[3].components[0]
        assertTrue(provider.intentFilters.isEmpty())
        assertEquals(1, provider.metaData.size)
        assertEquals("com.example.META2", provider.metaData[0].name)
        assertEquals("@0x7f0c0000", provider.metaData[0].value)
        // A resource reference has no editable position (v0.1.23):
        // the value is a reference, not a pool string or a number.
        assertNull(provider.metaData[0].valuePoolIndex)
        assertNull(provider.metaData[0].valueDataPos)
        assertNull(provider.metaData[0].valueDataType)
        assertFalse(provider.metaData[0].isStringValue)
        assertFalse(provider.metaData[0].isNumericValue)
        assertFalse(provider.metaData[0].isBooleanValue)
    }

    /** exported recording (v0.1.33): the activity declares
     *  exported=true as a boolean (0x12, data written as 1 by the
     *  synthetic builder), the other three components do not
     *  declare it at all — only the activity gets a switch. */
    @Test
    fun exportedAttributeRecorded() {
        val data = ManifestFile.parse(
            buildManifest(utf8 = true, withResourceMap = false)
        ).data
        val activity = data.groups[0].components[0]
        assertEquals(".MainActivity", activity.name)
        assertEquals(true, activity.exported)
        assertNotNull(activity.exportedDataPos)
        assertTrue(activity.isExportedEditable)
        for (group in data.groups.subList(1, data.groups.size)) {
            val component = group.components[0]
            assertNull("${component.name} has no exported attribute", component.exported)
            assertNull(component.exportedDataPos)
            assertFalse(component.isExportedEditable)
        }
    }

    /** exported in another type is not a boolean (v0.1.33): a
     *  string-typed exported attribute records nothing, so no
     *  switch shows up for that component. */
    @Test
    fun exportedStringTypeNotRecorded() {
        val poolStrings = strings + listOf("true")
        val body = ByteArrayOutputStream()
        body.write(stringPoolChunk(poolStrings, true))
        startNamespace(body, 1, 0)
        startElement(body, 2, listOf(Attr(-1, 3, 0x03, 4)))
        startElement(body, 12, emptyList())
        // Activity with a string-typed exported="true".
        startElement(
            body, 20, listOf(
                strAttr(17, 21), Attr(0, 22, 0x03, poolStrings.size - 1)
            )
        )
        endElement(body, 20)
        endElement(body, 12)
        endElement(body, 2)
        endNamespace(body, 1, 0)
        val out = ByteArrayOutputStream()
        val total = 8 + body.size()
        chunkHeader(out, 0x0003, 8, total)
        out.write(body.toByteArray())
        val activity = ManifestFile.parse(out.toByteArray()).data
            .groups.single().components.single()
        assertEquals(".MainActivity", activity.name)
        assertNull(activity.exported)
        assertNull(activity.exportedDataPos)
        assertFalse(activity.isExportedEditable)
    }

    /** Meta-data values of every kind on one activity (v0.1.23):
     *  a string, a decimal integer, a boolean and a float. Only the
     *  first three can be edited in place; the float is display-only. */
    @Test
    fun metaDataValuePositionsRecorded() {
        val poolStrings = strings + listOf(
            "com.example.INT", "com.example.BOOL", "com.example.FLOAT"
        )
        val body = ByteArrayOutputStream()
        body.write(stringPoolChunk(poolStrings, false))
        startNamespace(body, 1, 0)
        startElement(body, 2, listOf(Attr(-1, 3, 0x03, 4)))
        startElement(body, 12, emptyList())
        startElement(body, 20, listOf(strAttr(17, 21)))
        startElement(body, 34, listOf(strAttr(17, 35), strAttr(37, 36)))
        endElement(body, 34)
        startElement(body, 34, listOf(strAttr(17, 55), intAttr(37, 42)))
        endElement(body, 34)
        startElement(body, 34, listOf(strAttr(17, 56), boolAttr(37, true)))
        endElement(body, 34)
        startElement(
            body, 34, listOf(
                strAttr(17, 57),
                Attr(0, 37, 0x04, java.lang.Float.floatToRawIntBits(1.5f))
            )
        )
        endElement(body, 34)
        endElement(body, 20)
        endElement(body, 12)
        endElement(body, 2)
        endNamespace(body, 1, 0)
        val out = ByteArrayOutputStream()
        chunkHeader(out, 0x0003, 8, 8 + body.size())
        out.write(body.toByteArray())
        val main = ManifestFile.parse(out.toByteArray()).data
            .groups[0].components[0]
        assertEquals(4, main.metaData.size)
        val stringMeta = main.metaData[0]
        assertEquals("com.example.KEY", stringMeta.name)
        assertEquals("hello", stringMeta.value)
        assertEquals(36, stringMeta.valuePoolIndex)
        assertNull(stringMeta.valueDataPos)
        assertTrue(stringMeta.isStringValue)
        val intMeta = main.metaData[1]
        assertEquals("com.example.INT", intMeta.name)
        assertEquals("42", intMeta.value)
        assertNull(intMeta.valuePoolIndex)
        assertNotNull(intMeta.valueDataPos)
        assertEquals(0x10, intMeta.valueDataType)
        assertTrue(intMeta.isNumericValue)
        assertFalse(intMeta.isBooleanValue)
        val boolMeta = main.metaData[2]
        assertEquals("com.example.BOOL", boolMeta.name)
        assertEquals("true", boolMeta.value)
        assertNull(boolMeta.valuePoolIndex)
        assertNotNull(boolMeta.valueDataPos)
        assertEquals(0x12, boolMeta.valueDataType)
        assertTrue(boolMeta.isBooleanValue)
        assertFalse(boolMeta.isNumericValue)
        val floatMeta = main.metaData[3]
        assertEquals("com.example.FLOAT", floatMeta.name)
        assertEquals("1.5", floatMeta.value)
        assertNull(floatMeta.valuePoolIndex)
        assertNotNull(floatMeta.valueDataPos)
        assertEquals(0x04, floatMeta.valueDataType)
        assertFalse(floatMeta.isStringValue)
        assertFalse(floatMeta.isNumericValue)
        assertFalse(floatMeta.isBooleanValue)
        // Element positions for structural deletion (v0.1.29):
        // every entry has a start and an end chunk, in file order.
        var previousEnd = -1
        for (entry in main.metaData) {
            assertTrue(entry.startPos >= 0)
            assertTrue(entry.endPos > entry.startPos)
            assertTrue(entry.isEditable)
            assertTrue(entry.startPos > previousEnd)
            previousEnd = entry.endPos
        }
    }

    /** Top-level meta-data (v0.1.27): one string entry on the
     *  manifest element, and a string, an integer and a resource
     *  reference on the application element. The component's own
     *  meta-data must stay on the component and not leak up. */
    @Test
    fun topLevelMetaDataParsedAndSearchable() {
        val body = ByteArrayOutputStream()
        body.write(stringPoolChunk(strings, false))
        startNamespace(body, 1, 0)
        startElement(body, 2, listOf(Attr(-1, 3, 0x03, 4)))
        startElement(body, 34, listOf(strAttr(17, 51), strAttr(37, 52)))
        endElement(body, 34)
        startElement(body, 12, emptyList())
        startElement(body, 34, listOf(strAttr(17, 49), strAttr(37, 50)))
        endElement(body, 34)
        startElement(body, 34, listOf(strAttr(17, 53), intAttr(37, 7)))
        endElement(body, 34)
        startElement(
            body, 34, listOf(
                strAttr(17, 54), Attr(0, 38, 0x01, 0x7F0C0001)
            )
        )
        endElement(body, 34)
        startElement(body, 20, listOf(strAttr(17, 21)))
        startElement(body, 34, listOf(strAttr(17, 35), strAttr(37, 36)))
        endElement(body, 34)
        endElement(body, 20)
        endElement(body, 12)
        endElement(body, 2)
        endNamespace(body, 1, 0)
        val out = ByteArrayOutputStream()
        chunkHeader(out, 0x0003, 8, 8 + body.size())
        out.write(body.toByteArray())
        val file = ManifestFile.parse(out.toByteArray())
        val data = file.data
        assertEquals(1, data.manifestMetaData.size)
        assertEquals("com.example.MANIFEST_KEY", data.manifestMetaData[0].name)
        assertEquals("manifest-value", data.manifestMetaData[0].value)
        assertEquals(52, data.manifestMetaData[0].valuePoolIndex)
        assertTrue(data.manifestMetaData[0].isStringValue)
        assertEquals(3, data.applicationMetaData.size)
        assertEquals("com.example.APP_KEY", data.applicationMetaData[0].name)
        assertEquals("app-value", data.applicationMetaData[0].value)
        assertEquals(50, data.applicationMetaData[0].valuePoolIndex)
        assertTrue(data.applicationMetaData[0].isStringValue)
        val intMeta = data.applicationMetaData[1]
        assertEquals("com.example.APP_INT", intMeta.name)
        assertEquals("7", intMeta.value)
        assertNull(intMeta.valuePoolIndex)
        assertNotNull(intMeta.valueDataPos)
        assertEquals(0x10, intMeta.valueDataType)
        assertTrue(intMeta.isNumericValue)
        val refMeta = data.applicationMetaData[2]
        assertEquals("com.example.APP_REF", refMeta.name)
        assertEquals("@0x7f0c0001", refMeta.value)
        assertNull(refMeta.valuePoolIndex)
        assertNull(refMeta.valueDataPos)
        assertNull(refMeta.valueDataType)
        // The component entry stays on the component.
        val main = data.groups[0].components[0]
        assertEquals(1, main.metaData.size)
        assertEquals("com.example.KEY", main.metaData[0].name)
        assertEquals("hello", main.metaData[0].value)
        // Search finds the top levels by name and by value, and
        // the rows carry the entry and its layer (v0.1.28), so the
        // viewer can open the same edit pages as the list rows.
        val byAppValue = file.searchEntries("app-value", 200)
        assertEquals(1, byAppValue.size)
        assertEquals("appMetaData", byAppValue[0].kind)
        assertEquals("com.example.APP_KEY = app-value", byAppValue[0].text)
        assertEquals(50, byAppValue[0].poolIndex)
        assertEquals("application", byAppValue[0].metaLayer)
        assertEquals("com.example.APP_KEY", byAppValue[0].metaEntry?.name)
        assertEquals("app-value", byAppValue[0].metaEntry?.value)
        assertTrue(byAppValue[0].metaEntry?.isStringValue == true)
        val byManifestName = file.searchEntries("manifest_key", 200)
        assertEquals(1, byManifestName.size)
        assertEquals("manifestMetaData", byManifestName[0].kind)
        assertEquals(
            "com.example.MANIFEST_KEY = manifest-value",
            byManifestName[0].text
        )
        assertEquals(52, byManifestName[0].poolIndex)
        assertEquals("manifest", byManifestName[0].metaLayer)
        assertEquals("com.example.MANIFEST_KEY", byManifestName[0].metaEntry?.name)
        val byAppInt = file.searchEntries("app_int", 200)
        assertEquals(1, byAppInt.size)
        assertEquals("appMetaData", byAppInt[0].kind)
        assertNotNull(byAppInt[0].dataPos)
        assertEquals("application", byAppInt[0].metaLayer)
        assertTrue(byAppInt[0].metaEntry?.isNumericValue == true)
    }

    @Test
    fun parseUtf16Manifest() {
        val file = ManifestFile.parse(buildManifest(utf8 = false, withResourceMap = true))
        assertFullManifest(file.data)
    }

    @Test
    fun parseUtf8Manifest() {
        val file = ManifestFile.parse(buildManifest(utf8 = true, withResourceMap = false))
        assertFullManifest(file.data)
    }

    @Test
    fun openFromFile() {
        val file = tempFolder.newFile("AndroidManifest.xml")
        file.writeBytes(buildManifest(utf8 = false, withResourceMap = false))
        val parsed = ManifestFile.open(file)
        assertEquals("com.example.test", parsed.data.basic.packageName)
        assertEquals(42, parsed.data.basic.versionCode)
    }

    @Test
    fun searchFindsComponentPermissionAndBasic() {
        val file = ManifestFile.parse(buildManifest(utf8 = false, withResourceMap = false))
        val byComponent = file.searchEntries("main", 200)
        assertEquals(1, byComponent.size)
        assertEquals("component", byComponent[0].kind)
        assertEquals(".MainActivity", byComponent[0].text)
        assertTrue(byComponent[0].isLauncher)
        assertEquals(21, byComponent[0].poolIndex)
        val byPermission = file.searchEntries("camera", 200)
        assertEquals(1, byPermission.size)
        assertEquals("permission", byPermission[0].kind)
        assertEquals("android.permission.CAMERA", byPermission[0].text)
        assertEquals(19, byPermission[0].poolIndex)
        val byBasic = file.searchEntries("example", 200)
        // "example" now also hits the meta-data names on
        // .MainActivity (com.example.KEY) and .DataProvider
        // (com.example.META2), so the package row is joined by two
        // component rows (v0.1.22: search covers filter/meta-data).
        assertEquals(3, byBasic.size)
        assertEquals("basic", byBasic[0].kind)
        assertEquals("package", byBasic[0].detail)
        assertEquals("component", byBasic[1].kind)
        assertEquals(".MainActivity", byBasic[1].text)
        assertEquals("component", byBasic[2].kind)
        assertEquals(".DataProvider", byBasic[2].text)
        assertTrue(file.searchEntries("nosuchthing", 200).isEmpty())
    }

    @Test
    fun componentsPaging() {
        val file = ManifestFile.parse(buildManifest(utf8 = false, withResourceMap = false))
        val group = file.groups()[0]
        assertEquals(1, file.componentsInGroup(group, 0, 100).size)
        assertTrue(file.componentsInGroup(group, 1, 100).isEmpty())
        assertTrue(file.componentsInGroup(group, -1, 100).isEmpty())
    }

    @Test
    fun referenceAndHexValues() {
        // Label as a resource reference, versionCode as hex int.
        val body = ByteArrayOutputStream()
        body.write(stringPoolChunk(strings, false))
        startNamespace(body, 1, 0)
        startElement(
            body, 2, listOf(
                Attr(-1, 3, 0x03, 4),
                Attr(0, 5, 0x11, 0x2A),
                strAttr(6, 7)
            )
        )
        startElement(
            body, 12, listOf(
                Attr(0, 13, 0x01, 0x7F010000),
                boolAttr(15, false)
            )
        )
        endElement(body, 12)
        endElement(body, 2)
        endNamespace(body, 1, 0)
        val out = ByteArrayOutputStream()
        chunkHeader(out, 0x0003, 8, 8 + body.size())
        out.write(body.toByteArray())
        val data = ManifestFile.parse(out.toByteArray()).data
        assertEquals("@0x7f010000", data.basic.appLabel)
        assertEquals(false, data.basic.debuggable)
        assertEquals(0, data.basic.versionCode)
    }

    @Test
    fun rejectsNonManifest() {
        try {
            ManifestFile.parse("hello, not a manifest".toByteArray(Charsets.UTF_8))
            throw AssertionError("expected ManifestParseException")
        } catch (e: ManifestParseException) {
            // Expected.
        }
        try {
            ManifestFile.parse(ByteArray(0))
            throw AssertionError("expected ManifestParseException")
        } catch (e: ManifestParseException) {
            // Expected.
        }
        try {
            ManifestFile.open(tempFolder.newFile("empty.xml"))
            throw AssertionError("expected ManifestParseException")
        } catch (e: ManifestParseException) {
            // Expected.
        }
    }

    @Test
    fun rejectsTruncatedManifest() {
        val bytes = buildManifest(utf8 = false, withResourceMap = false)
        try {
            ManifestFile.parse(bytes.copyOf(bytes.size / 2))
            throw AssertionError("expected ManifestParseException")
        } catch (e: ManifestParseException) {
            // Expected.
        }
    }

    @Test
    fun activityWithoutLauncherFilterIsNotLauncher() {
        val body = ByteArrayOutputStream()
        body.write(stringPoolChunk(strings, false))
        startNamespace(body, 1, 0)
        startElement(body, 2, listOf(Attr(-1, 3, 0x03, 4)))
        startElement(body, 12, emptyList())
        startElement(body, 20, listOf(strAttr(17, 21)))
        startElement(body, 23, emptyList())
        startElement(body, 24, listOf(strAttr(17, 25)))
        endElement(body, 24)
        endElement(body, 23)
        endElement(body, 20)
        endElement(body, 12)
        endElement(body, 2)
        endNamespace(body, 1, 0)
        val out = ByteArrayOutputStream()
        chunkHeader(out, 0x0003, 8, 8 + body.size())
        out.write(body.toByteArray())
        val data = ManifestFile.parse(out.toByteArray()).data
        assertEquals(1, data.groups.size)
        assertEquals(".MainActivity", data.groups[0].components[0].name)
        assertFalse(data.groups[0].components[0].isLauncher)
        assertNull(data.basic.appLabel)
        assertNull(data.basic.debuggable)
    }

    @Test
    fun searchFindsFilterAndMetaDataText() {
        val file = ManifestFile.parse(buildManifest(utf8 = false, withResourceMap = false))
        // An action name finds its component.
        val byAction = file.searchEntries("sync", 200)
        assertEquals(1, byAction.size)
        assertEquals("component", byAction[0].kind)
        assertEquals(".SyncService", byAction[0].text)
        // A data value finds its component.
        val byData = file.searchEntries("example.com", 200)
        assertEquals(1, byData.size)
        assertEquals(".MainActivity", byData[0].text)
        // A meta-data name finds its component.
        val byMeta = file.searchEntries("com.example.key", 200)
        assertEquals(1, byMeta.size)
        assertEquals(".MainActivity", byMeta[0].text)
        // Name and filter action both match the same component, but
        // it still appears only once.
        val byMain = file.searchEntries("main", 200)
        assertEquals(1, byMain.size)
        assertEquals(".MainActivity", byMain[0].text)
    }

    // ---- real-APK regression test (same lookup as ManifestEditorTest) ----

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

    /** Ground truth checked against aapt2 dump xmltree on the v0.1.21
     *  self APK: 5 intent-filters and 4 meta-data entries in total.
     *  The v0.1.22 manifest has the same content, so the same counts
     *  must hold on the new package too. */
    @Test
    fun realSelfApkIntentFiltersAndMetaData() {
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
        val data = ManifestFile.open(manifestFile).data
        val all = data.groups.flatMap { it.components }
        assertEquals(5, all.sumOf { it.intentFilters.size })
        assertEquals(4, all.sumOf { it.metaData.size })
        // Top-level meta-data (v0.1.27): this APK has none at
        // either level — aapt2 dump xmltree shows no meta-data
        // directly under <application> or <manifest>.
        assertTrue(data.applicationMetaData.isEmpty())
        assertTrue(data.manifestMetaData.isEmpty())
        val main = all.single { it.name.endsWith("MainActivity") }
        assertEquals(1, main.intentFilters.size)
        assertEquals(
            listOf("android.intent.action.MAIN"),
            main.intentFilters[0].actions
        )
        assertEquals(
            listOf("android.intent.category.LAUNCHER"),
            main.intentFilters[0].categories
        )
        assertTrue(main.intentFilters[0].data.isEmpty())
        assertTrue(main.isLauncher)
        val fileProvider = all.single { it.name.endsWith("FileProvider") }
        assertTrue(fileProvider.intentFilters.isEmpty())
        assertEquals(1, fileProvider.metaData.size)
        assertEquals(
            "android.support.FILE_PROVIDER_PATHS",
            fileProvider.metaData[0].name
        )
        assertEquals("@0x7f0c0000", fileProvider.metaData[0].value)
        // A resource reference has no editable position (v0.1.23).
        assertNull(fileProvider.metaData[0].valuePoolIndex)
        assertNull(fileProvider.metaData[0].valueDataPos)
        assertNull(fileProvider.metaData[0].valueDataType)
        val startup = all.single { it.name.endsWith("InitializationProvider") }
        assertTrue(startup.intentFilters.isEmpty())
        assertEquals(3, startup.metaData.size)
        assertEquals(
            listOf(
                "androidx.emoji2.text.EmojiCompatInitializer",
                "androidx.lifecycle.ProcessLifecycleInitializer",
                "androidx.profileinstaller.ProfileInstallerInitializer"
            ),
            startup.metaData.map { it.name }
        )
        assertTrue(startup.metaData.all { it.value == "androidx.startup" })
        // The three string values are all pool strings (v0.1.23):
        // every one of them can be edited in place.
        assertTrue(startup.metaData.all { it.valuePoolIndex != null })
        assertTrue(startup.metaData.all { it.isStringValue })
        val receiver = all.single { it.name.endsWith("ProfileInstallReceiver") }
        assertEquals(4, receiver.intentFilters.size)
        assertEquals(
            listOf(
                "androidx.profileinstaller.action.INSTALL_PROFILE",
                "androidx.profileinstaller.action.SKIP_FILE",
                "androidx.profileinstaller.action.SAVE_PROFILE",
                "androidx.profileinstaller.action.BENCHMARK_OPERATION"
            ),
            receiver.intentFilters.map { it.actions.single() }
        )
        assertTrue(receiver.intentFilters.all { it.categories.isEmpty() })
        assertTrue(receiver.intentFilters.all { it.data.isEmpty() })
        assertTrue(receiver.metaData.isEmpty())
    }

    /** A minimal manifest whose only meta-data entry lives on the
     *  application element and whose value is a resource
     *  reference (com.example.APP_REF = @0x7f0c0001). */
    private fun buildAppRefMetaManifest(): ByteArray {
        val body = ByteArrayOutputStream()
        body.write(stringPoolChunk(strings, false))
        startNamespace(body, 1, 0)
        startElement(body, 2, listOf(Attr(-1, 3, 0x03, 4)))
        startElement(body, 12, emptyList())
        startElement(
            body, 34, listOf(
                strAttr(17, 54), Attr(0, 38, 0x01, 0x7F0C0001)
            )
        )
        endElement(body, 34)
        endElement(body, 12)
        endElement(body, 2)
        endNamespace(body, 1, 0)
        val out = ByteArrayOutputStream()
        chunkHeader(out, 0x0003, 8, 8 + body.size())
        out.write(body.toByteArray())
        return out.toByteArray()
    }

    @Test
    fun parseResourceReference_cases() {
        assertEquals(0x7f09000c, parseResourceReference("@0x7f09000c"))
        assertEquals(0x7f09000c, parseResourceReference("@0x7F09000C"))
        assertEquals(0x7f0c0000, parseResourceReference("@0x7f0c0000"))
        assertEquals(1, parseResourceReference("@0x1"))
        assertNull(parseResourceReference("hello"))
        assertNull(parseResourceReference(""))
        assertNull(parseResourceReference("@0x"))
        assertNull(parseResourceReference("0x7f09000c"))
        assertNull(parseResourceReference("@0x7f09000cg"))
        assertNull(parseResourceReference("@0x123456789"))
        assertNull(parseResourceReference("@0x7f09000c "))
    }

    @Test
    fun manifestReferenceIds_synthetic() {
        val data = ManifestFile.parse(
            buildManifest(utf8 = true, withResourceMap = false)
        ).data
        // The app label is a pool string ("Test App"); the only
        // reference in this manifest is the provider's meta-data
        // value. Component names and permission names are pool
        // strings and are not collected.
        assertEquals(setOf(0x7f0c0000), manifestReferenceIds(data))
    }

    @Test
    fun searchEntries_matchesResolvedValue() {
        val file = ManifestFile.parse(
            buildManifest(utf8 = true, withResourceMap = false)
        )
        val resolve: (Int) -> String? =
            { id -> if (id == 0x7f0c0000) "file_paths" else null }
        // The real value finds the component; without the resolver
        // the same query finds nothing.
        val byResolved = file.searchEntries("file_paths", 200, resolve)
        assertEquals(1, byResolved.size)
        assertEquals("component", byResolved[0].kind)
        assertEquals(".DataProvider", byResolved[0].text)
        assertTrue(file.searchEntries("file_paths", 200).isEmpty())
        // The raw reference still matches, with or without a
        // resolver.
        val byRaw = file.searchEntries("@0x7f0c0000", 200, resolve)
        assertEquals(1, byRaw.size)
        assertEquals(".DataProvider", byRaw[0].text)
        // A value that resolves to nothing matches neither way.
        val unresolvable: (Int) -> String? = { null }
        assertTrue(
            file.searchEntries("file_paths", 200, unresolvable).isEmpty()
        )
    }

    @Test
    fun searchEntries_topLevelMetaResolvedText() {
        val file = ManifestFile.parse(buildAppRefMetaManifest())
        val resolve: (Int) -> String? =
            { id -> if (id == 0x7f0c0001) "res/xml/file_paths" else null }
        val rows = file.searchEntries("file_paths", 200, resolve)
        assertEquals(1, rows.size)
        assertEquals("appMetaData", rows[0].kind)
        // The raw reference stays in the row text; the resolved
        // display string rides alongside it.
        assertEquals("com.example.APP_REF = @0x7f0c0001", rows[0].text)
        assertEquals(
            "com.example.APP_REF = res/xml/file_paths",
            rows[0].resolvedText
        )
        assertTrue(file.searchEntries("file_paths", 200).isEmpty())
    }

    @Test
    fun realSelfApkReferenceResolution() {
        val apk = findSelfApk()
        assumeTrue("self APK not present (local-only regression test)", apk != null)
        val arscFile = tempFolder.newFile("resources.arsc")
        val manifestFile = tempFolder.newFile("AndroidManifest.xml")
        ZipFile(apk).use { zip ->
            val arscEntry = zip.getEntry("resources.arsc")
            assertNotNull("APK has no resources.arsc", arscEntry)
            zip.getInputStream(arscEntry).use { input ->
                arscFile.outputStream().use { out -> input.copyTo(out) }
            }
            val manifestEntry = zip.getEntry("AndroidManifest.xml")
            assertNotNull("APK has no AndroidManifest.xml", manifestEntry)
            zip.getInputStream(manifestEntry).use { input ->
                manifestFile.outputStream().use { out -> input.copyTo(out) }
            }
        }
        val data = ManifestFile.open(manifestFile).data
        // Ground truth, aapt2 dump xmltree on the v0.1.87 self
        // APK: the only references the manifest page can show are
        // the app label and the FileProvider resource. The label
        // id moved from 0x7f09000c (v0.1.34–v0.1.86) to 0x7f090019
        // in v0.1.87 — that version added 13 about_* strings and
        // aapt2 renumbered the string ids after them.
        assertEquals(
            setOf(0x7f090019, 0x7f0c0000),
            manifestReferenceIds(data)
        )
        ArscFile.open(arscFile).use { arsc ->
            val resolve: (Int) -> String? = { arsc.resolveReference(it) }
            assertEquals("TX管理器", arsc.resolveReference(0x7f090019))
            // The FileProvider resource is xml/file_paths: its arsc
            // value is the file path string, so it resolves too.
            assertEquals("res/8K.xml", arsc.resolveReference(0x7f0c0000))
            // Searching the real value finds the label row; without
            // the resolver the same query finds nothing.
            val file = ManifestFile.open(manifestFile)
            val byValue = file.searchEntries("TX管理器", 200, resolve)
            assertEquals(1, byValue.size)
            assertEquals("basic", byValue[0].kind)
            assertEquals("label", byValue[0].detail)
            assertEquals("@0x7f090019", byValue[0].text)
            assertEquals("TX管理器", byValue[0].resolvedText)
            assertTrue(file.searchEntries("TX管理器", 200).isEmpty())
        }
    }

    // v0.1.96: same EOF length as the pool rebuild (StringPoolRebuild
    // v0.1.96): a 2-byte UTF-8 length whose second byte is the last
    // byte of the file must fail as ManifestParseException, not as a
    // raw ArrayIndexOutOfBoundsException from the length reader.
    @Test
    fun poolStringInfo_eofLength_throwsManifestParseException() {
        val out = ByteArrayOutputStream()
        putU16(out, 0x0003); putU16(out, 8); putU32(out, 42)
        // Pool chunk at 8, size 34 (ends at 42 == file size).
        putU16(out, 0x0001); putU16(out, 28); putU32(out, 34)
        putU32(out, 1); putU32(out, 0); putU32(out, 0x100)
        putU32(out, 32); putU32(out, 0)
        putU32(out, 0) // offsets[0] -> data at 8+32 = 40
        putU8(out, 0x00) // charLen 0, 1 byte
        putU8(out, 0x80) // byteLen high bit set -> second byte is at 42, past EOF
        assertThrows(ManifestParseException::class.java) {
            ManifestFile.parse(out.toByteArray()).poolStringInfo(0)
        }
    }

}

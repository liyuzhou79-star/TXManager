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

/** Structural intent-filter edits (v0.1.24): the synthetic
 *  manifest builder is a trimmed copy of ManifestParserTest's,
 *  with the same string table plus the data-attribute names and
 *  values the filter tests need. */
class ManifestStructureEditorTest {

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

    private fun boolAttr(name: Int, value: Boolean, ns: Int = 0): Attr {
        return Attr(ns, name, 0x12, if (value) 1 else 0)
    }

    /** Same table as ManifestParserTest, plus the data-attribute
     *  names / values and extra actions the filter tests need. */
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
        "port", // 49
        "8080", // 50
        "path", // 51
        "/a/b", // 52
        "pathPrefix", // 53
        "pathPattern", // 54
        "android.intent.action.EDIT", // 55
        "android.intent.category.DEFAULT", // 56
        "android.intent.action.SEND", // 57
        "com.example.APP_KEY", // 58
        "app-hello", // 59
        "com.example.APP_INT", // 60
        "com.example.APP_BOOL", // 61
        "com.example.MANIFEST_KEY", // 62
        "top-hello", // 63
        "com.example.MANIFEST_INT", // 64
        "com.example.SHARED", // 65
        "shared-app", // 66
        "shared-top", // 67
        "com.example.META_REF", // 68
        "bye" // 69
    )

    private fun buildManifest(utf8: Boolean): ByteArray {
        val body = ByteArrayOutputStream()
        body.write(stringPoolChunk(strings, utf8))
        startNamespace(body, 1, 0)
        startElement(
            body, 2, listOf(
                Attr(-1, 3, 0x03, 4),
                Attr(-1, 5, 0x10, 42),
                strAttr(6, 7)
            )
        )
        startElement(body, 12, listOf(strAttr(13, 14), boolAttr(15, true)))
        startElement(body, 20, listOf(strAttr(17, 21), boolAttr(22, true)))
        // Filter 0: MAIN + LAUNCHER.
        startElement(body, 23, emptyList())
        startElement(body, 24, listOf(strAttr(17, 25)))
        endElement(body, 24)
        startElement(body, 26, listOf(strAttr(17, 27)))
        endElement(body, 26)
        endElement(body, 23)
        // Filter 1: VIEW + a data element (scheme + host).
        startElement(body, 23, emptyList())
        startElement(body, 24, listOf(strAttr(17, 47)))
        endElement(body, 24)
        startElement(
            body, 39, listOf(strAttr(40, 41), strAttr(42, 43))
        )
        endElement(body, 39)
        endElement(body, 23)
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
        // A receiver with no intent-filter at all (v0.1.25).
        startElement(body, 30, listOf(strAttr(17, 31)))
        endElement(body, 30)
        endElement(body, 12)
        endElement(body, 2)
        endNamespace(body, 1, 0)

        val out = ByteArrayOutputStream()
        val total = 8 + body.size()
        chunkHeader(out, 0x0003, 8, total)
        out.write(body.toByteArray())
        return out.toByteArray()
    }

    /** A manifest with meta-data on all three layers (v0.1.29):
     *  manifest layer: a string, an integer, a string with the same
     *  name as one on the application layer, and a resource
     *  reference; application layer: a string, a boolean and the
     *  same-named string; the activity: two entries with the same
     *  name but different values (ordinal targeting), plus a
     *  resource reference. */
    private fun buildMetaManifest(utf8: Boolean): ByteArray {
        val body = ByteArrayOutputStream()
        body.write(stringPoolChunk(strings, utf8))
        startNamespace(body, 1, 0)
        startElement(
            body, 2, listOf(
                Attr(-1, 3, 0x03, 4),
                Attr(-1, 5, 0x10, 42),
                strAttr(6, 7)
            )
        )
        // Manifest layer.
        startElement(body, 34, listOf(strAttr(17, 62), strAttr(37, 63)))
        endElement(body, 34)
        startElement(body, 34, listOf(strAttr(17, 64), Attr(0, 37, 0x10, 43)))
        endElement(body, 34)
        startElement(body, 34, listOf(strAttr(17, 65), strAttr(37, 67)))
        endElement(body, 34)
        startElement(
            body, 34,
            listOf(strAttr(17, 68), Attr(0, 38, 0x01, 0x7f0c0000))
        )
        endElement(body, 34)
        startElement(body, 12, listOf(strAttr(13, 14), boolAttr(15, true)))
        // Application layer.
        startElement(body, 34, listOf(strAttr(17, 58), strAttr(37, 59)))
        endElement(body, 34)
        startElement(body, 34, listOf(strAttr(17, 61), boolAttr(37, true)))
        endElement(body, 34)
        startElement(body, 34, listOf(strAttr(17, 65), strAttr(37, 66)))
        endElement(body, 34)
        startElement(body, 20, listOf(strAttr(17, 21), boolAttr(22, true)))
        // Component layer: two same-named entries with different
        // values, then a resource reference.
        startElement(body, 34, listOf(strAttr(17, 35), strAttr(37, 36)))
        endElement(body, 34)
        startElement(body, 34, listOf(strAttr(17, 35), strAttr(37, 69)))
        endElement(body, 34)
        startElement(
            body, 34,
            listOf(strAttr(17, 68), Attr(0, 38, 0x01, 0x7f0c0000))
        )
        endElement(body, 34)
        endElement(body, 20)
        endElement(body, 12)
        endElement(body, 2)
        endNamespace(body, 1, 0)

        val out = ByteArrayOutputStream()
        val total = 8 + body.size()
        chunkHeader(out, 0x0003, 8, total)
        out.write(body.toByteArray())
        return out.toByteArray()
    }

    /** A manifest where one component's meta-data entries are not
     *  next to each other in the file (v0.1.67): the activity has
     *  meta-data A, then an intent-filter with one action, then
     *  meta-data B. The two entries are neighbours in the list
     *  but a whole filter sits between their byte ranges. */
    private fun buildInterleavedManifest(utf8: Boolean): ByteArray {
        val body = ByteArrayOutputStream()
        body.write(stringPoolChunk(strings, utf8))
        startNamespace(body, 1, 0)
        startElement(
            body, 2, listOf(
                Attr(-1, 3, 0x03, 4),
                Attr(-1, 5, 0x10, 42),
                strAttr(6, 7)
            )
        )
        startElement(body, 12, listOf(strAttr(13, 14), boolAttr(15, true)))
        startElement(body, 20, listOf(strAttr(17, 21), boolAttr(22, true)))
        startElement(body, 34, listOf(strAttr(17, 35), strAttr(37, 36)))
        endElement(body, 34)
        startElement(body, 23, emptyList())
        startElement(body, 24, listOf(strAttr(17, 47)))
        endElement(body, 24)
        endElement(body, 23)
        startElement(body, 34, listOf(strAttr(17, 48), strAttr(37, 69)))
        endElement(body, 34)
        endElement(body, 20)
        endElement(body, 12)
        endElement(body, 2)
        endNamespace(body, 1, 0)

        val out = ByteArrayOutputStream()
        val total = 8 + body.size()
        chunkHeader(out, 0x0003, 8, total)
        out.write(body.toByteArray())
        return out.toByteArray()
    }

    /** A manifest where one component's two intent-filters are
     *  not next to each other in the file (v0.1.68): the activity
     *  has filter 0 (MAIN), then a meta-data entry, then filter 1
     *  (VIEW). The two filters are neighbours in the list but a
     *  whole meta-data entry sits between their byte ranges. */
    private fun buildFilterInterleavedManifest(utf8: Boolean): ByteArray {
        val body = ByteArrayOutputStream()
        body.write(stringPoolChunk(strings, utf8))
        startNamespace(body, 1, 0)
        startElement(
            body, 2, listOf(
                Attr(-1, 3, 0x03, 4),
                Attr(-1, 5, 0x10, 42),
                strAttr(6, 7)
            )
        )
        startElement(body, 12, listOf(strAttr(13, 14), boolAttr(15, true)))
        startElement(body, 20, listOf(strAttr(17, 21), boolAttr(22, true)))
        // Filter 0: MAIN only.
        startElement(body, 23, emptyList())
        startElement(body, 24, listOf(strAttr(17, 25)))
        endElement(body, 24)
        endElement(body, 23)
        // A meta-data entry between the two filters.
        startElement(body, 34, listOf(strAttr(17, 35), strAttr(37, 36)))
        endElement(body, 34)
        // Filter 1: VIEW only.
        startElement(body, 23, emptyList())
        startElement(body, 24, listOf(strAttr(17, 47)))
        endElement(body, 24)
        endElement(body, 23)
        endElement(body, 20)
        endElement(body, 12)
        endElement(body, 2)
        endNamespace(body, 1, 0)

        val out = ByteArrayOutputStream()
        val total = 8 + body.size()
        chunkHeader(out, 0x0003, 8, total)
        out.write(body.toByteArray())
        return out.toByteArray()
    }

    // ---- helpers ----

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

    private fun parse(bytes: ByteArray): ManifestFile = ManifestFile.parse(bytes)

    private fun activity(bytes: ByteArray): ManifestComponent {
        return parse(bytes).data.groups
            .single { it.type == "Activity" }.components
            .single { it.name == ".MainActivity" }
    }

    private fun service(bytes: ByteArray): ManifestComponent {
        return parse(bytes).data.groups
            .single { it.type == "Service" }.components
            .single { it.name == ".SyncService" }
    }

    private fun receiver(bytes: ByteArray): ManifestComponent {
        return parse(bytes).data.groups
            .single { it.type == "Receiver" }.components
            .single { it.name == ".BootReceiver" }
    }

    private val activityFilter0 = ManifestFilterTarget("Activity", ".MainActivity", 0)
    private val activityFilter1 = ManifestFilterTarget("Activity", ".MainActivity", 1)
    private val serviceFilter0 = ManifestFilterTarget("Service", ".SyncService", 0)

    // ---- parser positions (the editor's ground truth) ----

    @Test
    fun filterAndChildPositionsRecorded() {
        for (utf8 in listOf(false, true)) {
            val bytes = buildManifest(utf8)
            val act = activity(bytes)
            assertEquals(2, act.intentFilters.size)
            val f0 = act.intentFilters[0]
            assertTrue("filter start must be recorded", f0.startPos >= 0)
            assertTrue("filter end must be recorded", f0.endPos > f0.startPos)
            assertEquals(0x0102, u16(bytes, f0.startPos))
            assertEquals(0x0103, u16(bytes, f0.endPos))
            assertEquals(listOf("android.intent.action.MAIN"), f0.actions)
            assertEquals(
                listOf("android.intent.category.LAUNCHER"), f0.categories
            )
            assertTrue(f0.data.isEmpty())
            val action = f0.children.single { it.kind == "action" }
            assertEquals(0x0102, u16(bytes, action.startPos))
            assertEquals(0x0103, u16(bytes, action.endPos))
            assertEquals(25, action.namePoolIndex)
            assertTrue(action.nameDataPos != null && action.nameDataPos > 0)
            // The data field of the action's name attribute holds
            // the pool index of its value, at the recorded offset.
            assertEquals(25L, u32(bytes, action.nameDataPos!!.toInt()))
            // Filter 1's data child carries scheme + host.
            val f1 = act.intentFilters[1]
            val dataChild = f1.children.single { it.kind == "data" }
            assertEquals(2, dataChild.dataAttrs.size)
            assertEquals("scheme", dataChild.dataAttrs[0].name)
            assertEquals("https", dataChild.dataAttrs[0].value)
            assertEquals("host", dataChild.dataAttrs[1].name)
            assertEquals("example.com", dataChild.dataAttrs[1].value)
            assertEquals("scheme=https, host=example.com", f1.data.single())
            // The service filter's data child only has a mimeType.
            val svc = service(bytes)
            val svcData = svc.intentFilters[0].children.single { it.kind == "data" }
            assertEquals(1, svcData.dataAttrs.size)
            assertEquals("mimeType", svcData.dataAttrs[0].name)
            assertEquals("text/plain", svcData.dataAttrs[0].value)
        }
    }

    // ---- component positions + add a whole filter (v0.1.25) ----

    @Test
    fun componentPositionsRecorded() {
        for (utf8 in listOf(false, true)) {
            val bytes = buildManifest(utf8)
            val act = activity(bytes)
            assertTrue("component start must be recorded", act.startPos >= 0)
            assertTrue("component end must be recorded", act.endPos > act.startPos)
            assertEquals(0x0102, u16(bytes, act.startPos))
            assertEquals(0x0103, u16(bytes, act.endPos))
            assertTrue(act.isEditable)
            val recv = receiver(bytes)
            assertTrue("receiver must have no filters", recv.intentFilters.isEmpty())
            assertTrue(recv.isEditable)
            assertEquals(0x0102, u16(bytes, recv.startPos))
            assertEquals(0x0103, u16(bytes, recv.endPos))
        }
    }

    @Test
    fun addFilterToComponentWithoutFilter() {
        for (utf8 in listOf(false, true)) {
            val before = buildManifest(utf8)
            val after = addManifestIntentFilter(
                before, ManifestComponentTarget("Receiver", ".BootReceiver")
            )
            verifyManifestStructure(after)
            val recv = receiver(after)
            assertEquals(1, recv.intentFilters.size)
            val filter = recv.intentFilters[0]
            assertTrue("new filter must be empty", filter.children.isEmpty())
            assertTrue(filter.isEditable)
            // The other components are untouched.
            assertEquals(2, activity(after).intentFilters.size)
            assertEquals(1, service(after).intentFilters.size)
            assertEquals(
                "com.example.test", parse(after).data.basic.packageName
            )
        }
    }

    @Test
    fun addSecondFilterToComponentWithFilters() {
        val before = buildManifest(false)
        val after = addManifestIntentFilter(
            before, ManifestComponentTarget("Activity", ".MainActivity")
        )
        verifyManifestStructure(after)
        val act = activity(after)
        assertEquals(3, act.intentFilters.size)
        val added = act.intentFilters[2]
        assertTrue(added.children.isEmpty())
        assertTrue(added.isEditable)
        // The two old filters are intact.
        assertEquals(
            listOf("android.intent.action.MAIN"),
            act.intentFilters[0].actions
        )
        assertEquals(
            listOf("android.intent.action.VIEW"),
            act.intentFilters[1].actions
        )
    }

    @Test
    fun addFilterReusesExistingPoolString() {
        // "intent-filter" is already in the pool (other filters
        // exist), so the file grows by exactly the two new chunks:
        // a 36-byte start chunk and a 24-byte end chunk.
        val before = buildManifest(false)
        val after = addManifestIntentFilter(
            before, ManifestComponentTarget("Receiver", ".BootReceiver")
        )
        assertEquals(60, after.size - before.size)
    }

    @Test
    fun addFilterUnknownComponentRejected() {
        try {
            addManifestIntentFilter(
                buildManifest(false),
                ManifestComponentTarget("Receiver", ".NoSuchReceiver")
            )
            fail("expected a ManifestStructureException")
        } catch (e: ManifestStructureException) {
            assertTrue(e.message!!.contains("not found"))
        }
    }

    // A minimal manifest whose pool has no "intent-filter" at all,
    // so adding a filter must append the element name to the pool.
    private val plainStrings = listOf(
        "http://schemas.android.com/apk/res/android", // 0
        "android", // 1
        "manifest", // 2
        "package", // 3
        "com.example.plain", // 4
        "application", // 5
        "activity", // 6
        "name", // 7 (bare: the android: prefix comes from the namespace)
        ".PlainActivity" // 8
    )

    private fun buildPlainManifest(utf8: Boolean): ByteArray {
        val body = ByteArrayOutputStream()
        body.write(stringPoolChunk(plainStrings, utf8))
        startNamespace(body, 1, 0)
        startElement(body, 2, listOf(Attr(-1, 3, 0x03, 4)))
        startElement(body, 5, emptyList())
        startElement(body, 6, listOf(strAttr(7, 8)))
        endElement(body, 6)
        endElement(body, 5)
        endElement(body, 2)
        endNamespace(body, 1, 0)
        val out = ByteArrayOutputStream()
        chunkHeader(out, 0x0003, 8, 8 + body.size())
        out.write(body.toByteArray())
        return out.toByteArray()
    }

    @Test
    fun addFilterAppendsElementNameToPool() {
        for (utf8 in listOf(false, true)) {
            val before = buildPlainManifest(utf8)
            val plainBefore = parse(before).data.groups
                .single { it.type == "Activity" }.components
                .single { it.name == ".PlainActivity" }
            assertTrue(plainBefore.intentFilters.isEmpty())
            val after = addManifestIntentFilter(
                before, ManifestComponentTarget("Activity", ".PlainActivity")
            )
            verifyManifestStructure(after)
            val act = parse(after).data.groups
                .single { it.type == "Activity" }.components
                .single { it.name == ".PlainActivity" }
            assertEquals(1, act.intentFilters.size)
            assertTrue(act.intentFilters[0].children.isEmpty())
            assertTrue(act.intentFilters[0].isEditable)
            // The pool grew (new string appended) on top of the 60
            // bytes of new chunks.
            assertTrue(
                "pool must grow for the new string",
                after.size > before.size + 60
            )
        }
    }

    // ---- add ----

    @Test
    fun addActionNewString() {
        for (utf8 in listOf(false, true)) {
            val before = buildManifest(utf8)
            val after = applyManifestFilterEdit(
                before, activityFilter0,
                ManifestFilterOp.AddAction("android.intent.action.EDIT")
            )
            assertTrue("file must grow", after.size > before.size)
            val f0 = activity(after).intentFilters[0]
            assertEquals(
                listOf(
                    "android.intent.action.MAIN",
                    "android.intent.action.EDIT"
                ),
                f0.actions
            )
            // The other filter and the service are untouched.
            assertEquals(
                listOf("android.intent.action.VIEW"),
                activity(after).intentFilters[1].actions
            )
            assertEquals(
                listOf("android.intent.action.SYNC"),
                service(after).intentFilters[0].actions
            )
            assertEquals("com.example.test", parse(after).data.basic.packageName)
            assertEquals("Test App", parse(after).data.basic.appLabel)
        }
    }

    @Test
    fun addActionExistingStringDoesNotGrowPool() {
        // VIEW is already in the pool: the file grows by exactly
        // the two new chunks (56 + 24), nothing is appended.
        val before = buildManifest(false)
        val after = applyManifestFilterEdit(
            before, activityFilter0,
            ManifestFilterOp.AddAction("android.intent.action.VIEW")
        )
        assertEquals(80, after.size - before.size)
        assertTrue(
            activity(after).intentFilters[0].actions.contains(
                "android.intent.action.VIEW"
            )
        )
    }

    @Test
    fun addCategoryAndData() {
        val before = buildManifest(false)
        var after = applyManifestFilterEdit(
            before, activityFilter0,
            ManifestFilterOp.AddCategory("android.intent.category.DEFAULT")
        )
        assertEquals(
            listOf(
                "android.intent.category.LAUNCHER",
                "android.intent.category.DEFAULT"
            ),
            activity(after).intentFilters[0].categories
        )
        // Data attrs are given out of canonical order on purpose:
        // the written element must come out in canonical order.
        after = applyManifestFilterEdit(
            after, activityFilter0,
            ManifestFilterOp.AddData(
                listOf(
                    "mimeType" to "text/plain",
                    "host" to "example.com",
                    "scheme" to "https",
                    "port" to "8080",
                    "path" to "/a/b"
                )
            )
        )
        assertEquals(
            listOf(
                "scheme=https, host=example.com, port=8080, path=/a/b, " +
                    "mimeType=text/plain"
            ),
            activity(after).intentFilters[0].data
        )
    }

    @Test
    fun addDuplicateRejected() {
        val before = buildManifest(false)
        try {
            applyManifestFilterEdit(
                before, activityFilter0,
                ManifestFilterOp.AddAction("android.intent.action.MAIN")
            )
            fail("duplicate add must throw")
        } catch (e: ManifestStructureException) {
            // expected
        }
        // A rejected edit leaves the input bytes untouched.
        assertEquals(
            listOf("android.intent.action.MAIN"),
            activity(before).intentFilters[0].actions
        )
    }

    // ---- rename ----

    @Test
    fun renameAction() {
        val before = buildManifest(false)
        // New string: appended to the pool.
        val after = applyManifestFilterEdit(
            before, activityFilter0,
            ManifestFilterOp.Rename("action", 0, "android.intent.action.SEND")
        )
        assertEquals(
            listOf("android.intent.action.SEND"),
            activity(after).intentFilters[0].actions
        )
        // The category in the same filter is untouched.
        assertEquals(
            listOf("android.intent.category.LAUNCHER"),
            activity(after).intentFilters[0].categories
        )
        // Rename to a string that is already in the pool: the pool
        // does not grow, so the file size stays the same.
        val renamed2 = applyManifestFilterEdit(
            before, activityFilter0,
            ManifestFilterOp.Rename("action", 0, "android.intent.action.VIEW")
        )
        assertEquals(before.size, renamed2.size)
        assertEquals(
            listOf("android.intent.action.VIEW"),
            activity(renamed2).intentFilters[0].actions
        )
    }

    @Test
    fun renameDuplicateRejected() {
        // Filter 1 gets a second action, then renaming it to the
        // first one's value must be refused.
        var bytes = buildManifest(false)
        bytes = applyManifestFilterEdit(
            bytes, activityFilter1,
            ManifestFilterOp.AddAction("android.intent.action.SEND")
        )
        try {
            applyManifestFilterEdit(
                bytes, activityFilter1,
                ManifestFilterOp.Rename("action", 1, "android.intent.action.VIEW")
            )
            fail("duplicate rename must throw")
        } catch (e: ManifestStructureException) {
            // expected
        }
    }

    // ---- rewrite data ----

    @Test
    fun rewriteDataDropAddChange() {
        val before = buildManifest(false)
        // Filter 1 data is scheme=https, host=example.com.
        // Drop the host, change the scheme, add a mimeType.
        val after = applyManifestFilterEdit(
            before, activityFilter1,
            ManifestFilterOp.RewriteData(
                0, listOf(
                    ManifestDataEdit("scheme", "http", 0x03, 41),
                    ManifestDataEdit("mimeType", "text/plain", 0x03, 45)
                )
            )
        )
        assertEquals(
            listOf("scheme=http, mimeType=text/plain"),
            activity(after).intentFilters[1].data
        )
        // The action in the same filter is untouched.
        assertEquals(
            listOf("android.intent.action.VIEW"),
            activity(after).intentFilters[1].actions
        )
    }

    @Test
    fun rewriteDataEmptyRejected() {
        val before = buildManifest(false)
        try {
            applyManifestFilterEdit(
                before, activityFilter1,
                ManifestFilterOp.RewriteData(0, emptyList())
            )
            fail("empty rewrite must throw")
        } catch (e: ManifestStructureException) {
            // expected
        }
    }

    // ---- delete ----

    @Test
    fun deleteEachKind() {
        val before = buildManifest(false)
        // Delete the action: the filter keeps its category.
        var after = applyManifestFilterEdit(
            before, activityFilter0,
            ManifestFilterOp.Delete("action", 0)
        )
        assertTrue(activity(after).intentFilters[0].actions.isEmpty())
        assertEquals(
            listOf("android.intent.category.LAUNCHER"),
            activity(after).intentFilters[0].categories
        )
        assertEquals(before.size - 80, after.size)
        // Delete the category: the filter is now empty, but the
        // file still parses and the filter is still there.
        after = applyManifestFilterEdit(
            after, activityFilter0,
            ManifestFilterOp.Delete("category", 0)
        )
        val f0 = activity(after).intentFilters[0]
        assertTrue(f0.actions.isEmpty())
        assertTrue(f0.categories.isEmpty())
        assertTrue(f0.children.isEmpty())
        assertTrue(f0.isEditable)
        // Delete the data element of filter 1.
        after = applyManifestFilterEdit(
            after, activityFilter1,
            ManifestFilterOp.Delete("data", 0)
        )
        assertTrue(activity(after).intentFilters[1].data.isEmpty())
        assertEquals(
            listOf("android.intent.action.VIEW"),
            activity(after).intentFilters[1].actions
        )
        // The service filter is untouched throughout.
        assertEquals(
            listOf("android.intent.action.SYNC"),
            service(after).intentFilters[0].actions
        )
        assertEquals(
            listOf("mimeType=text/plain"),
            service(after).intentFilters[0].data
        )
    }

    // ---- move a filter child up / down (v0.1.66) ----

    @Test
    fun moveChildUpSwapsWithPrevious() {
        for (utf8 in listOf(false, true)) {
            val before = buildManifest(utf8)
            // Filter 0 is MAIN then LAUNCHER: move the category
            // (child 1) up and the two trade places.
            val after = moveManifestFilterChild(before, activityFilter0, 1, true)
            assertEquals(before.size, after.size)
            val f0 = activity(after).intentFilters[0]
            assertEquals(
                listOf(
                    "android.intent.category.LAUNCHER",
                    "android.intent.action.MAIN"
                ),
                f0.children.map { it.value }
            )
            verifyManifestStructure(after)
            // Filter 1 and the service filter are untouched.
            assertEquals(
                listOf(
                    "android.intent.action.VIEW",
                    "scheme=https, host=example.com"
                ),
                activity(after).intentFilters[1].children.map { it.value }
            )
            assertEquals(
                listOf("android.intent.action.SYNC", "mimeType=text/plain"),
                service(after).intentFilters[0].children.map { it.value }
            )
        }
    }

    @Test
    fun moveChildDownSwapsWithNext() {
        for (utf8 in listOf(false, true)) {
            val before = buildManifest(utf8)
            // Move the action (child 0) down: LAUNCHER comes first.
            val after = moveManifestFilterChild(before, activityFilter0, 0, false)
            assertEquals(before.size, after.size)
            assertEquals(
                listOf(
                    "android.intent.category.LAUNCHER",
                    "android.intent.action.MAIN"
                ),
                activity(after).intentFilters[0].children.map { it.value }
            )
            verifyManifestStructure(after)
        }
    }

    @Test
    fun moveDataChildUp() {
        for (utf8 in listOf(false, true)) {
            val before = buildManifest(utf8)
            // Filter 1 is VIEW then a data element: move the data
            // (child 1) up and it comes first.
            val after = moveManifestFilterChild(before, activityFilter1, 1, true)
            assertEquals(before.size, after.size)
            assertEquals(
                listOf(
                    "scheme=https, host=example.com",
                    "android.intent.action.VIEW"
                ),
                activity(after).intentFilters[1].children.map { it.value }
            )
            verifyManifestStructure(after)
        }
    }

    @Test
    fun moveAtEndsRejected() {
        val before = buildManifest(false)
        // The top child cannot move up, the bottom child cannot
        // move down, and the file is left alone either way.
        try {
            moveManifestFilterChild(before, activityFilter0, 0, true)
            fail("expected a ManifestStructureException")
        } catch (e: ManifestStructureException) {
            assertTrue(e.message!!.contains("already at the end"))
        }
        try {
            moveManifestFilterChild(before, activityFilter0, 1, false)
            fail("expected a ManifestStructureException")
        } catch (e: ManifestStructureException) {
            assertTrue(e.message!!.contains("already at the end"))
        }
        try {
            moveManifestFilterChild(before, activityFilter0, 2, true)
            fail("expected a ManifestStructureException")
        } catch (e: ManifestStructureException) {
            assertTrue(e.message!!.contains("not found"))
        }
        try {
            moveManifestFilterChild(
                before,
                ManifestFilterTarget("Activity", ".MainActivity", 9),
                0, true
            )
            fail("expected a ManifestStructureException")
        } catch (e: ManifestStructureException) {
            assertTrue(e.message!!.contains("filter not found"))
        }
    }

    @Test
    fun moveTwiceRestoresOriginalBytes() {
        for (utf8 in listOf(false, true)) {
            val before = buildManifest(utf8)
            val moved = moveManifestFilterChild(before, activityFilter0, 1, true)
            val back = moveManifestFilterChild(moved, activityFilter0, 0, false)
            assertArrayEquals(before, back)
        }
    }

    // ---- move a component meta-data entry up / down (v0.1.67) ----

    private fun activityMetaTarget(index: Int): ManifestMetaDataTarget {
        return ManifestMetaDataTarget("component", "Activity", ".MainActivity", index)
    }

    @Test
    fun moveMetaDataUpSwapsWithPrevious() {
        for (utf8 in listOf(false, true)) {
            val before = buildMetaManifest(utf8)
            // The activity has three meta-data entries; move the
            // middle one (same name, different value) up and the
            // first two trade places.
            val beforePairs = activity(before).metaData.map { it.name to it.value }
            assertEquals(3, beforePairs.size)
            val after = moveManifestMetaData(before, activityMetaTarget(1), 1, true)
            assertEquals(before.size, after.size)
            assertEquals(
                listOf(beforePairs[1], beforePairs[0], beforePairs[2]),
                activity(after).metaData.map { it.name to it.value }
            )
            verifyManifestStructure(after)
            // The other layers are untouched.
            val parsed = parse(after)
            assertEquals(3, parsed.data.applicationMetaData.size)
            assertEquals(4, parsed.data.manifestMetaData.size)
        }
    }

    @Test
    fun moveMetaDataDownSwapsWithNext() {
        for (utf8 in listOf(false, true)) {
            val before = buildMetaManifest(utf8)
            val beforePairs = activity(before).metaData.map { it.name to it.value }
            val after = moveManifestMetaData(before, activityMetaTarget(0), 0, false)
            assertEquals(before.size, after.size)
            assertEquals(
                listOf(beforePairs[1], beforePairs[0], beforePairs[2]),
                activity(after).metaData.map { it.name to it.value }
            )
            verifyManifestStructure(after)
        }
    }

    @Test
    fun moveMetaDataAcrossFilter() {
        for (utf8 in listOf(false, true)) {
            val before = buildInterleavedManifest(utf8)
            // The two entries are neighbours in the list but a
            // whole intent-filter sits between their byte ranges:
            // moving B up must trade the two entries and leave
            // the filter exactly where it was.
            assertEquals(
                listOf("com.example.KEY", "com.example.META2"),
                activity(before).metaData.map { it.name }
            )
            assertEquals(
                listOf("android.intent.action.VIEW"),
                activity(before).intentFilters[0].actions
            )
            val after = moveManifestMetaData(before, activityMetaTarget(1), 1, true)
            assertEquals(before.size, after.size)
            assertEquals(
                listOf("com.example.META2", "com.example.KEY"),
                activity(after).metaData.map { it.name }
            )
            assertEquals(
                listOf("android.intent.action.VIEW"),
                activity(after).intentFilters[0].actions
            )
            verifyManifestStructure(after)
        }
    }

    @Test
    fun moveMetaDataAtEndsRejected() {
        val before = buildMetaManifest(false)
        // The top entry cannot move up, the bottom entry cannot
        // move down, and the function never touches the input.
        try {
            moveManifestMetaData(before, activityMetaTarget(0), 0, true)
            fail("expected a ManifestStructureException")
        } catch (e: ManifestStructureException) {
            assertTrue(e.message!!.contains("already at the end"))
        }
        try {
            moveManifestMetaData(before, activityMetaTarget(2), 2, false)
            fail("expected a ManifestStructureException")
        } catch (e: ManifestStructureException) {
            assertTrue(e.message!!.contains("already at the end"))
        }
        try {
            moveManifestMetaData(before, activityMetaTarget(3), 3, true)
            fail("expected a ManifestStructureException")
        } catch (e: ManifestStructureException) {
            assertTrue(e.message!!.contains("not found"))
        }
        assertEquals(3, activity(before).metaData.size)
    }

    @Test
    fun moveMetaDataTwiceRestoresOriginalBytes() {
        for (utf8 in listOf(false, true)) {
            val before = buildMetaManifest(utf8)
            val moved = moveManifestMetaData(before, activityMetaTarget(1), 1, true)
            val back = moveManifestMetaData(moved, activityMetaTarget(0), 0, false)
            assertArrayEquals(before, back)
            // Same across a filter: the middle stays put, so the
            // round trip is exact there too.
            val interleaved = buildInterleavedManifest(utf8)
            val moved2 = moveManifestMetaData(interleaved, activityMetaTarget(1), 1, true)
            val back2 = moveManifestMetaData(moved2, activityMetaTarget(0), 0, false)
            assertArrayEquals(interleaved, back2)
        }
    }

    @Test
    fun moveMetaDataOnRealSelfApk() {
        val apk = findSelfApk()
        assumeTrue("self APK not present (local-only regression test)", apk != null)
        val manifestFile = tempFolder.newFile("AndroidManifest.xml")
        extractManifest(apk!!, manifestFile)
        val original = manifestFile.readBytes()
        val originalHash = MessageDigest.getInstance("SHA-256").digest(original)
        val parsed = ManifestFile.open(manifestFile)
        val provider = parsed.data.groups.flatMap { it.components }
            .single { it.name == "androidx.startup.InitializationProvider" }
        assertEquals(
            listOf(
                "androidx.emoji2.text.EmojiCompatInitializer",
                "androidx.lifecycle.ProcessLifecycleInitializer",
                "androidx.profileinstaller.ProfileInstallerInitializer"
            ),
            provider.metaData.map { it.name }
        )
        backupManifestFile(manifestFile)
        val target0 = ManifestMetaDataTarget(
            "component", "Provider",
            "androidx.startup.InitializationProvider", 0
        )
        val target1 = ManifestMetaDataTarget(
            "component", "Provider",
            "androidx.startup.InitializationProvider", 1
        )
        // Move the first entry (EmojiCompatInitializer) down: it
        // lands after ProcessLifecycleInitializer.
        editManifestMoveMetaData(manifestFile, target0, 0, false)
        var re = ManifestFile.open(manifestFile)
        val moved = re.data.groups.flatMap { it.components }
            .single { it.name == "androidx.startup.InitializationProvider" }
        assertEquals(
            listOf(
                "androidx.lifecycle.ProcessLifecycleInitializer",
                "androidx.emoji2.text.EmojiCompatInitializer",
                "androidx.profileinstaller.ProfileInstallerInitializer"
            ),
            moved.metaData.map { it.name }
        )
        verifyManifestStructure(manifestFile.readBytes())
        // Move it back up and the file is byte-identical again.
        editManifestMoveMetaData(manifestFile, target1, 1, true)
        assertArrayEquals(
            originalHash,
            MessageDigest.getInstance("SHA-256").digest(manifestFile.readBytes())
        )
        re = ManifestFile.open(manifestFile)
        assertEquals(
            listOf(
                "androidx.emoji2.text.EmojiCompatInitializer",
                "androidx.lifecycle.ProcessLifecycleInitializer",
                "androidx.profileinstaller.ProfileInstallerInitializer"
            ),
            re.data.groups.flatMap { it.components }
                .single { it.name == "androidx.startup.InitializationProvider" }
                .metaData.map { it.name }
        )
        assertTrue(restoreManifestBackup(manifestFile))
        assertArrayEquals(
            originalHash,
            MessageDigest.getInstance("SHA-256").digest(manifestFile.readBytes())
        )
        println("REAL_PACKAGE_MOVE_META_DATA_OK")
    }

    // ---- move a top-level meta-data entry up / down (v0.1.69) ----
    // The pure move already branched on the layer in v0.1.67, so
    // these tests prove the application and manifest branches
    // actually hold — they were never exercised before, only the
    // component branch was.

    private fun appMetaTarget(index: Int): ManifestMetaDataTarget {
        return ManifestMetaDataTarget("application", index = index)
    }

    private fun manifestMetaTarget(index: Int): ManifestMetaDataTarget {
        return ManifestMetaDataTarget("manifest", index = index)
    }

    @Test
    fun moveTopMetaDataUpSwapsWithPrevious() {
        for (utf8 in listOf(false, true)) {
            val before = buildMetaManifest(utf8)
            // The application layer has three entries; move the
            // middle one (an integer value) up and the first two
            // trade places.
            val beforePairs = parse(before).data.applicationMetaData
                .map { it.name to it.value }
            assertEquals(
                listOf(
                    "com.example.APP_KEY" to "app-hello",
                    "com.example.APP_BOOL" to "true",
                    "com.example.SHARED" to "shared-app"
                ),
                beforePairs
            )
            val after = moveManifestMetaData(before, appMetaTarget(1), 1, true)
            assertEquals(before.size, after.size)
            assertEquals(
                listOf(beforePairs[1], beforePairs[0], beforePairs[2]),
                parse(after).data.applicationMetaData.map { it.name to it.value }
            )
            verifyManifestStructure(after)
            // The other layers are untouched.
            val parsed = parse(after)
            assertEquals(4, parsed.data.manifestMetaData.size)
            assertEquals(3, activity(after).metaData.size)
        }
    }

    @Test
    fun moveTopMetaDataDownSwapsWithNext() {
        for (utf8 in listOf(false, true)) {
            val before = buildMetaManifest(utf8)
            val beforeNames = parse(before).data.manifestMetaData
                .map { it.name }
            assertEquals(
                listOf(
                    "com.example.MANIFEST_KEY",
                    "com.example.MANIFEST_INT",
                    "com.example.SHARED",
                    "com.example.META_REF"
                ),
                beforeNames
            )
            val after = moveManifestMetaData(
                before, manifestMetaTarget(0), 0, false
            )
            assertEquals(before.size, after.size)
            assertEquals(
                listOf(
                    beforeNames[1], beforeNames[0],
                    beforeNames[2], beforeNames[3]
                ),
                parse(after).data.manifestMetaData.map { it.name }
            )
            verifyManifestStructure(after)
            // The other layers are untouched.
            val parsed = parse(after)
            assertEquals(3, parsed.data.applicationMetaData.size)
            assertEquals(3, activity(after).metaData.size)
        }
    }

    @Test
    fun moveTopMetaDataLayersDoNotMix() {
        for (utf8 in listOf(false, true)) {
            val before = buildMetaManifest(utf8)
            // Both top layers hold an entry called SHARED with a
            // different value: moving one layer's SHARED must not
            // touch the other layer's.
            val movedApp = moveManifestMetaData(before, appMetaTarget(2), 2, true)
            val appPairs = parse(movedApp).data.applicationMetaData
                .map { it.name to it.value }
            assertEquals(
                listOf(
                    "com.example.APP_KEY" to "app-hello",
                    "com.example.SHARED" to "shared-app",
                    "com.example.APP_BOOL" to "true"
                ),
                appPairs
            )
            assertEquals(
                listOf(
                    "com.example.MANIFEST_KEY" to "top-hello",
                    "com.example.MANIFEST_INT" to "43",
                    "com.example.SHARED" to "shared-top"
                ),
                parse(movedApp).data.manifestMetaData
                    .filter { it.name != "com.example.META_REF" }
                    .map { it.name to it.value }
            )
            val movedManifest = moveManifestMetaData(
                before, manifestMetaTarget(2), 2, false
            )
            assertEquals(
                listOf(
                    "com.example.MANIFEST_KEY",
                    "com.example.MANIFEST_INT",
                    "com.example.META_REF",
                    "com.example.SHARED"
                ),
                parse(movedManifest).data.manifestMetaData.map { it.name }
            )
            assertEquals(
                "shared-app",
                parse(movedManifest).data.applicationMetaData
                    .single { it.name == "com.example.SHARED" }.value
            )
        }
    }

    @Test
    fun moveTopMetaDataAtEndsRejected() {
        val before = buildMetaManifest(false)
        // The top entry cannot move up, the bottom entry cannot
        // move down, and the function never touches the input.
        try {
            moveManifestMetaData(before, appMetaTarget(0), 0, true)
            fail("expected a ManifestStructureException")
        } catch (e: ManifestStructureException) {
            assertTrue(e.message!!.contains("already at the end"))
        }
        try {
            moveManifestMetaData(before, manifestMetaTarget(3), 3, false)
            fail("expected a ManifestStructureException")
        } catch (e: ManifestStructureException) {
            assertTrue(e.message!!.contains("already at the end"))
        }
        try {
            moveManifestMetaData(before, appMetaTarget(3), 3, true)
            fail("expected a ManifestStructureException")
        } catch (e: ManifestStructureException) {
            assertTrue(e.message!!.contains("not found"))
        }
        try {
            moveManifestMetaData(
                before, ManifestMetaDataTarget("nonsense", index = 0), 0, true
            )
            fail("expected a ManifestStructureException")
        } catch (e: ManifestStructureException) {
            assertTrue(e.message!!.contains("unknown meta-data layer"))
        }
        assertEquals(3, parse(before).data.applicationMetaData.size)
        assertEquals(4, parse(before).data.manifestMetaData.size)
    }

    @Test
    fun moveTopMetaDataTwiceRestoresOriginalBytes() {
        for (utf8 in listOf(false, true)) {
            val before = buildMetaManifest(utf8)
            val movedApp = moveManifestMetaData(before, appMetaTarget(1), 1, true)
            val backApp = moveManifestMetaData(movedApp, appMetaTarget(0), 0, false)
            assertArrayEquals(before, backApp)
            val movedManifest = moveManifestMetaData(
                before, manifestMetaTarget(0), 0, false
            )
            val backManifest = moveManifestMetaData(
                movedManifest, manifestMetaTarget(1), 1, true
            )
            assertArrayEquals(before, backManifest)
        }
    }

    @Test
    fun moveTopMetaApkMetaData() {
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
        val originalHash = MessageDigest.getInstance("SHA-256").digest(original)
        val parsed = ManifestFile.open(manifestFile)
        assertEquals(
            listOf(
                "com.example.APP_STR",
                "com.example.APP_INT",
                "com.example.APP_BOOL"
            ),
            parsed.data.applicationMetaData.map { it.name }
        )
        assertEquals(
            listOf(
                "com.example.MANIFEST_STR",
                "com.example.MANIFEST_INT",
                "com.example.MANIFEST_BOOL",
                "com.example.MANIFEST_REF"
            ),
            parsed.data.manifestMetaData.map { it.name }
        )
        backupManifestFile(manifestFile)
        // Application layer: APP_STR moves down past APP_INT.
        editManifestMoveMetaData(
            manifestFile, ManifestMetaDataTarget("application", index = 0), 0, false
        )
        var re = ManifestFile.open(manifestFile)
        assertEquals(
            listOf(
                "com.example.APP_INT",
                "com.example.APP_STR",
                "com.example.APP_BOOL"
            ),
            re.data.applicationMetaData.map { it.name }
        )
        assertEquals(4, re.data.manifestMetaData.size)
        // Manifest layer: MANIFEST_STR moves down past MANIFEST_INT.
        editManifestMoveMetaData(
            manifestFile, ManifestMetaDataTarget("manifest", index = 0), 0, false
        )
        re = ManifestFile.open(manifestFile)
        assertEquals(
            listOf(
                "com.example.MANIFEST_INT",
                "com.example.MANIFEST_STR",
                "com.example.MANIFEST_BOOL",
                "com.example.MANIFEST_REF"
            ),
            re.data.manifestMetaData.map { it.name }
        )
        assertEquals(
            listOf(
                "com.example.APP_INT",
                "com.example.APP_STR",
                "com.example.APP_BOOL"
            ),
            re.data.applicationMetaData.map { it.name }
        )
        verifyManifestStructure(manifestFile.readBytes())
        // Move both back up and the file is byte-identical again.
        editManifestMoveMetaData(
            manifestFile, ManifestMetaDataTarget("manifest", index = 1), 1, true
        )
        editManifestMoveMetaData(
            manifestFile, ManifestMetaDataTarget("application", index = 1), 1, true
        )
        assertArrayEquals(
            originalHash,
            MessageDigest.getInstance("SHA-256").digest(manifestFile.readBytes())
        )
        assertTrue(restoreManifestBackup(manifestFile))
        assertArrayEquals(
            originalHash,
            MessageDigest.getInstance("SHA-256").digest(manifestFile.readBytes())
        )
        println("REAL_PACKAGE_MOVE_TOP_META_OK")
    }

    // ---- move a whole intent-filter (v0.1.68) ----

    @Test
    fun moveFilterDownSwapsWithNext() {
        for (utf8 in listOf(false, true)) {
            val before = buildManifest(utf8)
            // The activity has two filters: filter 0 is MAIN +
            // LAUNCHER, filter 1 is VIEW + data. Move filter 0
            // down and the two trade places.
            val after = moveManifestFilter(before, activityFilter0, 0, false)
            assertEquals(before.size, after.size)
            val filters = activity(after).intentFilters
            assertEquals(2, filters.size)
            assertEquals(
                listOf(
                    "android.intent.action.VIEW",
                    "scheme=https, host=example.com"
                ),
                filters[0].children.map { it.value }
            )
            assertEquals(
                listOf(
                    "android.intent.action.MAIN",
                    "android.intent.category.LAUNCHER"
                ),
                filters[1].children.map { it.value }
            )
            verifyManifestStructure(after)
            // The service filter is untouched.
            assertEquals(
                listOf("android.intent.action.SYNC", "mimeType=text/plain"),
                service(after).intentFilters[0].children.map { it.value }
            )
        }
    }

    @Test
    fun moveFilterUpSwapsWithPrevious() {
        for (utf8 in listOf(false, true)) {
            val before = buildManifest(utf8)
            val after = moveManifestFilter(before, activityFilter1, 1, true)
            assertEquals(before.size, after.size)
            val filters = activity(after).intentFilters
            assertEquals(
                listOf(
                    "android.intent.action.VIEW",
                    "scheme=https, host=example.com"
                ),
                filters[0].children.map { it.value }
            )
            assertEquals(
                listOf(
                    "android.intent.action.MAIN",
                    "android.intent.category.LAUNCHER"
                ),
                filters[1].children.map { it.value }
            )
            verifyManifestStructure(after)
        }
    }

    @Test
    fun moveFilterAcrossMetaData() {
        for (utf8 in listOf(false, true)) {
            val before = buildFilterInterleavedManifest(utf8)
            val actBefore = activity(before)
            assertEquals(2, actBefore.intentFilters.size)
            assertEquals(1, actBefore.metaData.size)
            // The meta-data entry sits between the two filters:
            // its bytes must survive the swap byte-for-byte.
            val f0 = actBefore.intentFilters[0]
            val f1 = actBefore.intentFilters[1]
            val middle = before.copyOfRange(
                f0.endPos + u32(before, f0.endPos + 4).toInt(),
                f1.startPos
            )
            val after = moveManifestFilter(before, activityFilter0, 0, false)
            assertEquals(before.size, after.size)
            val filters = activity(after).intentFilters
            assertEquals(
                listOf("android.intent.action.VIEW"),
                filters[0].children.map { it.value }
            )
            assertEquals(
                listOf("android.intent.action.MAIN"),
                filters[1].children.map { it.value }
            )
            // The meta-data entry is still there, same name and
            // value, and its bytes are unchanged — only its
            // position moved with the swap.
            assertEquals(
                listOf("com.example.KEY" to "hello"),
                activity(after).metaData.map { it.name to it.value }
            )
            val movedF0 = filters[0]
            val movedMiddle = after.copyOfRange(
                movedF0.endPos + u32(after, movedF0.endPos + 4).toInt(),
                filters[1].startPos
            )
            assertArrayEquals(middle, movedMiddle)
            verifyManifestStructure(after)
        }
    }

    @Test
    fun moveFilterAtEndsRejected() {
        val before = buildManifest(false)
        // The top filter cannot move up, the bottom filter cannot
        // move down, and the file is left alone either way.
        try {
            moveManifestFilter(before, activityFilter0, 0, true)
            fail("expected a ManifestStructureException")
        } catch (e: ManifestStructureException) {
            assertTrue(e.message!!.contains("already at the end"))
        }
        try {
            moveManifestFilter(before, activityFilter1, 1, false)
            fail("expected a ManifestStructureException")
        } catch (e: ManifestStructureException) {
            assertTrue(e.message!!.contains("already at the end"))
        }
        try {
            moveManifestFilter(
                before,
                ManifestFilterTarget("Activity", ".MainActivity", 9),
                9, true
            )
            fail("expected a ManifestStructureException")
        } catch (e: ManifestStructureException) {
            assertTrue(e.message!!.contains("filter not found"))
        }
        try {
            moveManifestFilter(before, activityFilter0, 2, false)
            fail("expected a ManifestStructureException")
        } catch (e: ManifestStructureException) {
            assertTrue(e.message!!.contains("does not match target"))
        }
        // A component with a single filter cannot move it either
        // way (the service has exactly one).
        try {
            moveManifestFilter(before, serviceFilter0, 0, true)
            fail("expected a ManifestStructureException")
        } catch (e: ManifestStructureException) {
            assertTrue(e.message!!.contains("already at the end"))
        }
        try {
            moveManifestFilter(before, serviceFilter0, 0, false)
            fail("expected a ManifestStructureException")
        } catch (e: ManifestStructureException) {
            assertTrue(e.message!!.contains("already at the end"))
        }
    }

    @Test
    fun moveFilterTwiceRestoresOriginalBytes() {
        for (utf8 in listOf(false, true)) {
            val before = buildManifest(utf8)
            val moved = moveManifestFilter(before, activityFilter0, 0, false)
            val back = moveManifestFilter(moved, activityFilter1, 1, true)
            assertArrayEquals(before, back)
            // Same across a meta-data entry: the middle stays put,
            // so the round trip is exact there too.
            val interleaved = buildFilterInterleavedManifest(utf8)
            val moved2 = moveManifestFilter(interleaved, activityFilter0, 0, false)
            val back2 = moveManifestFilter(moved2, activityFilter1, 1, true)
            assertArrayEquals(interleaved, back2)
        }
    }

    @Test
    fun moveFilterOnRealSelfApk() {
        val apk = findSelfApk()
        assumeTrue("self APK not present (local-only regression test)", apk != null)
        val manifestFile = tempFolder.newFile("AndroidManifest.xml")
        extractManifest(apk!!, manifestFile)
        val original = manifestFile.readBytes()
        val originalHash = MessageDigest.getInstance("SHA-256").digest(original)
        val parsed = ManifestFile.open(manifestFile)
        val receiver = parsed.data.groups.flatMap { it.components }
            .single { it.name == "androidx.profileinstaller.ProfileInstallReceiver" }
        assertEquals(
            listOf(
                "androidx.profileinstaller.action.INSTALL_PROFILE",
                "androidx.profileinstaller.action.SKIP_FILE",
                "androidx.profileinstaller.action.SAVE_PROFILE",
                "androidx.profileinstaller.action.BENCHMARK_OPERATION"
            ),
            receiver.intentFilters.map { it.children.single().value }
        )
        backupManifestFile(manifestFile)
        val target0 = ManifestFilterTarget(
            "Receiver",
            "androidx.profileinstaller.ProfileInstallReceiver", 0
        )
        val target1 = ManifestFilterTarget(
            "Receiver",
            "androidx.profileinstaller.ProfileInstallReceiver", 1
        )
        // Move the first filter (INSTALL_PROFILE) down: SKIP_FILE
        // comes first.
        editManifestMoveFilter(manifestFile, target0, 0, false)
        var re = ManifestFile.open(manifestFile)
        val moved = re.data.groups.flatMap { it.components }
            .single { it.name == "androidx.profileinstaller.ProfileInstallReceiver" }
        assertEquals(
            listOf(
                "androidx.profileinstaller.action.SKIP_FILE",
                "androidx.profileinstaller.action.INSTALL_PROFILE",
                "androidx.profileinstaller.action.SAVE_PROFILE",
                "androidx.profileinstaller.action.BENCHMARK_OPERATION"
            ),
            moved.intentFilters.map { it.children.single().value }
        )
        verifyManifestStructure(manifestFile.readBytes())
        // Move it back up and the file is byte-identical again.
        editManifestMoveFilter(manifestFile, target1, 1, true)
        assertArrayEquals(
            originalHash,
            MessageDigest.getInstance("SHA-256").digest(manifestFile.readBytes())
        )
        re = ManifestFile.open(manifestFile)
        assertEquals(
            listOf(
                "androidx.profileinstaller.action.INSTALL_PROFILE",
                "androidx.profileinstaller.action.SKIP_FILE",
                "androidx.profileinstaller.action.SAVE_PROFILE",
                "androidx.profileinstaller.action.BENCHMARK_OPERATION"
            ),
            re.data.groups.flatMap { it.components }
                .single { it.name == "androidx.profileinstaller.ProfileInstallReceiver" }
                .intentFilters.map { it.children.single().value }
        )
        assertTrue(restoreManifestBackup(manifestFile))
        assertArrayEquals(
            originalHash,
            MessageDigest.getInstance("SHA-256").digest(manifestFile.readBytes())
        )
        println("REAL_PACKAGE_MOVE_FILTER_OK")
    }

    // ---- delete a whole intent-filter (v0.1.26) ----

    @Test
    fun deleteOnlyFilter() {
        for (utf8 in listOf(false, true)) {
            // The service has exactly one filter: delete it and
            // the service is back to zero filters.
            val before = buildManifest(utf8)
            assertEquals(1, service(before).intentFilters.size)
            val svc = service(before).intentFilters[0]
            val span = svc.endPos + 24 - svc.startPos
            val after = deleteManifestIntentFilter(before, serviceFilter0)
            assertEquals(before.size - span, after.size)
            assertTrue(service(after).intentFilters.isEmpty())
            verifyManifestStructure(after)
            parse(after)
            // The activity's two filters are untouched.
            assertEquals(2, activity(after).intentFilters.size)
            assertEquals(
                listOf("android.intent.action.MAIN"),
                activity(after).intentFilters[0].actions
            )
            assertEquals(
                listOf("android.intent.action.VIEW"),
                activity(after).intentFilters[1].actions
            )
        }
    }

    @Test
    fun deleteOneOfMany() {
        for (utf8 in listOf(false, true)) {
            val before = buildManifest(utf8)
            // Delete filter 0 (MAIN + LAUNCHER): filter 1 survives
            // with its action and data element, in order.
            val f0 = activity(before).intentFilters[0]
            val span = f0.endPos + 24 - f0.startPos
            val after = deleteManifestIntentFilter(before, activityFilter0)
            assertEquals(before.size - span, after.size)
            val remaining = activity(after).intentFilters
            assertEquals(1, remaining.size)
            assertEquals(
                listOf("android.intent.action.VIEW"), remaining[0].actions
            )
            assertEquals(
                listOf("scheme=https, host=example.com"), remaining[0].data
            )
            assertTrue(remaining[0].isEditable)
            verifyManifestStructure(after)
            // The service filter is untouched.
            assertEquals(1, service(after).intentFilters.size)
            // Deleting the other one instead leaves filter 0.
            val after2 = deleteManifestIntentFilter(before, activityFilter1)
            assertEquals(1, activity(after2).intentFilters.size)
            assertEquals(
                listOf("android.intent.action.MAIN"),
                activity(after2).intentFilters[0].actions
            )
            assertEquals(
                listOf("android.intent.category.LAUNCHER"),
                activity(after2).intentFilters[0].categories
            )
        }
    }

    @Test
    fun deleteEmptyFilter() {
        // Delete the children of filter 0 first (deleteEachKind
        // leaves the filter itself), then delete the empty filter.
        val before = buildManifest(false)
        var bytes = applyManifestFilterEdit(
            before, activityFilter0, ManifestFilterOp.Delete("action", 0)
        )
        bytes = applyManifestFilterEdit(
            bytes, activityFilter0, ManifestFilterOp.Delete("category", 0)
        )
        val empty = activity(bytes).intentFilters[0]
        assertTrue(empty.children.isEmpty())
        assertTrue(empty.isEditable)
        val after = deleteManifestIntentFilter(bytes, activityFilter0)
        assertEquals(1, activity(after).intentFilters.size)
        assertEquals(
            listOf("android.intent.action.VIEW"),
            activity(after).intentFilters[0].actions
        )
        verifyManifestStructure(after)
    }

    @Test
    fun deleteUnknownFilterRejected() {
        val before = buildManifest(false)
        val copy = before.copyOf()
        try {
            deleteManifestIntentFilter(
                before, ManifestFilterTarget("Activity", ".MainActivity", 2)
            )
            fail("filter index out of range must throw")
        } catch (e: ManifestStructureException) {
            // expected
        }
        try {
            deleteManifestIntentFilter(
                before, ManifestFilterTarget("Activity", ".NoSuchActivity", 0)
            )
            fail("unknown component must throw")
        } catch (e: ManifestStructureException) {
            // expected
        }
        // A failed delete leaves the input bytes untouched.
        assertArrayEquals(copy, before)
    }

    @Test
    fun deleteUnclosedFilterRejected() {
        // A file cut off inside a filter: the parser still lists
        // the filter, but with endPos -1, so the editor must
        // refuse it instead of cutting at a bogus offset.
        val body = ByteArrayOutputStream()
        body.write(stringPoolChunk(strings, false))
        startNamespace(body, 1, 0)
        startElement(
            body, 2, listOf(
                Attr(-1, 3, 0x03, 4),
                Attr(-1, 5, 0x10, 42),
                strAttr(6, 7)
            )
        )
        startElement(body, 12, listOf(strAttr(13, 14), boolAttr(15, true)))
        startElement(body, 20, listOf(strAttr(17, 21), boolAttr(22, true)))
        startElement(body, 23, emptyList())
        startElement(body, 24, listOf(strAttr(17, 25)))
        endElement(body, 24)
        // The file ends here: no filter end, no component end.
        val out = ByteArrayOutputStream()
        val total = 8 + body.size()
        chunkHeader(out, 0x0003, 8, total)
        out.write(body.toByteArray())
        val bytes = out.toByteArray()
        verifyManifestStructure(bytes)
        val act = activity(bytes)
        assertEquals(1, act.intentFilters.size)
        assertFalse(act.intentFilters[0].isEditable)
        try {
            deleteManifestIntentFilter(bytes, activityFilter0)
            fail("unclosed filter must throw")
        } catch (e: ManifestStructureException) {
            // expected
        }
    }

    // ---- delete a whole component (v0.1.31) ----

    private val activityComponent =
        ManifestComponentTarget("Activity", ".MainActivity")
    private val serviceComponent =
        ManifestComponentTarget("Service", ".SyncService")
    private val receiverComponent =
        ManifestComponentTarget("Receiver", ".BootReceiver")

    private fun componentNamed(bytes: ByteArray, name: String): ManifestComponent? {
        return parse(bytes).data.groups.flatMap { it.components }
            .find { it.name == name }
    }

    @Test
    fun deleteComponentWithFilters() {
        for (utf8 in listOf(false, true)) {
            // The activity carries two filters: both go with it.
            val before = buildManifest(utf8)
            val act = activity(before)
            assertEquals(2, act.intentFilters.size)
            val span = act.endPos + 24 - act.startPos
            val after = deleteManifestComponent(before, activityComponent)
            assertEquals(before.size - span, after.size)
            assertNull(componentNamed(after, ".MainActivity"))
            verifyManifestStructure(after)
            parse(after)
            // The service's one filter and the receiver are untouched.
            assertEquals(1, service(after).intentFilters.size)
            assertNotNull(componentNamed(after, ".BootReceiver"))
            assertEquals(2, parse(after).data.groups.flatMap { it.components }.size)
        }
    }

    @Test
    fun deleteComponentWithMetaData() {
        // The meta manifest's activity carries three meta-data
        // entries: all three go with it, the two top layers keep
        // theirs.
        val before = buildMetaManifest(false)
        assertEquals(3, activity(before).metaData.size)
        assertEquals(3, parse(before).data.applicationMetaData.size)
        assertEquals(4, parse(before).data.manifestMetaData.size)
        val after = deleteManifestComponent(before, activityComponent)
        assertNull(componentNamed(after, ".MainActivity"))
        verifyManifestStructure(after)
        val re = parse(after)
        assertEquals(3, re.data.applicationMetaData.size)
        assertEquals(4, re.data.manifestMetaData.size)
        assertEquals(0, re.data.groups.flatMap { it.components }.size)
    }

    @Test
    fun deleteComponentWithoutChildren() {
        for (utf8 in listOf(false, true)) {
            // The receiver has no filter and no meta-data: deleting
            // it only cuts its own two chunks.
            val before = buildManifest(utf8)
            val rec = receiver(before)
            assertTrue(rec.intentFilters.isEmpty())
            assertTrue(rec.metaData.isEmpty())
            val span = rec.endPos + 24 - rec.startPos
            val after = deleteManifestComponent(before, receiverComponent)
            assertEquals(before.size - span, after.size)
            assertNull(componentNamed(after, ".BootReceiver"))
            verifyManifestStructure(after)
            assertEquals(2, activity(after).intentFilters.size)
            assertEquals(1, service(after).intentFilters.size)
        }
    }

    @Test
    fun deleteUnknownComponentRejected() {
        val before = buildManifest(false)
        val copy = before.copyOf()
        try {
            deleteManifestComponent(
                before, ManifestComponentTarget("Activity", ".NoSuchActivity")
            )
            fail("unknown component must throw")
        } catch (e: ManifestStructureException) {
            // expected
        }
        try {
            deleteManifestComponent(
                before, ManifestComponentTarget("Widget", ".MainActivity")
            )
            fail("unknown group must throw")
        } catch (e: ManifestStructureException) {
            // expected
        }
        // A failed delete leaves the input bytes untouched.
        assertArrayEquals(copy, before)
    }

    @Test
    fun deleteUnclosedComponentRejected() {
        // A file cut off inside a component: the parser still lists
        // the component, but with endPos -1, so the editor must
        // refuse it instead of cutting at a bogus offset. Same
        // truncated file as deleteUnclosedFilterRejected.
        val body = ByteArrayOutputStream()
        body.write(stringPoolChunk(strings, false))
        startNamespace(body, 1, 0)
        startElement(
            body, 2, listOf(
                Attr(-1, 3, 0x03, 4),
                Attr(-1, 5, 0x10, 42),
                strAttr(6, 7)
            )
        )
        startElement(body, 12, listOf(strAttr(13, 14), boolAttr(15, true)))
        startElement(body, 20, listOf(strAttr(17, 21), boolAttr(22, true)))
        startElement(body, 23, emptyList())
        startElement(body, 24, listOf(strAttr(17, 25)))
        endElement(body, 24)
        // The file ends here: no filter end, no component end.
        val out = ByteArrayOutputStream()
        val total = 8 + body.size()
        chunkHeader(out, 0x0003, 8, total)
        out.write(body.toByteArray())
        val bytes = out.toByteArray()
        verifyManifestStructure(bytes)
        val act = activity(bytes)
        assertFalse(act.isEditable)
        try {
            deleteManifestComponent(bytes, activityComponent)
            fail("unclosed component must throw")
        } catch (e: ManifestStructureException) {
            // expected
        }
    }

    // ---- delete meta-data (v0.1.29) ----

    @Test
    fun deleteTopLevelMetaData() {
        for (utf8 in listOf(false, true)) {
            val before = buildMetaManifest(utf8)
            val parsed = parse(before)
            assertEquals(4, parsed.data.manifestMetaData.size)
            assertEquals(3, parsed.data.applicationMetaData.size)
            // Every entry has recorded positions.
            for (entry in parsed.data.manifestMetaData +
                parsed.data.applicationMetaData
            ) {
                assertTrue(entry.isEditable)
            }
            // Delete the application layer's SHARED entry (index 2):
            // the manifest layer's same-named entry stays.
            val appShared = parsed.data.applicationMetaData[2]
            val span = appShared.endPos + 24 - appShared.startPos
            val after = deleteManifestMetaData(
                before, ManifestMetaDataTarget("application", index = 2)
            )
            assertEquals(before.size - span, after.size)
            verifyManifestStructure(after)
            val re = parse(after)
            assertEquals(2, re.data.applicationMetaData.size)
            assertEquals(
                listOf("com.example.APP_KEY", "com.example.APP_BOOL"),
                re.data.applicationMetaData.map { it.name }
            )
            assertEquals(4, re.data.manifestMetaData.size)
            assertEquals(
                "shared-top",
                re.data.manifestMetaData
                    .single { it.name == "com.example.SHARED" }.value
            )
            // Delete the manifest layer's string entry (index 0).
            val after2 = deleteManifestMetaData(
                after, ManifestMetaDataTarget("manifest", index = 0)
            )
            val re2 = parse(after2)
            assertEquals(3, re2.data.manifestMetaData.size)
            assertEquals(
                listOf(
                    "com.example.MANIFEST_INT", "com.example.SHARED",
                    "com.example.META_REF"
                ),
                re2.data.manifestMetaData.map { it.name }
            )
            // The component layer is untouched by both cuts.
            assertEquals(3, activity(after2).metaData.size)
        }
    }

    @Test
    fun deleteComponentMetaDataByIndex() {
        for (utf8 in listOf(false, true)) {
            val before = buildMetaManifest(utf8)
            val comp = activity(before)
            assertEquals(
                listOf(
                    "com.example.KEY", "com.example.KEY",
                    "com.example.META_REF"
                ),
                comp.metaData.map { it.name }
            )
            assertEquals(
                listOf("hello", "bye", "@0x7f0c0000"),
                comp.metaData.map { it.value }
            )
            // Delete the second same-named entry (index 1, "bye"):
            // the first ("hello") survives.
            val after = deleteManifestMetaData(
                before,
                ManifestMetaDataTarget(
                    "component", "Activity", ".MainActivity", 1
                )
            )
            verifyManifestStructure(after)
            assertEquals(
                listOf("hello", "@0x7f0c0000"),
                activity(after).metaData.map { it.value }
            )
            // Deleting index 0 instead leaves "bye".
            val after2 = deleteManifestMetaData(
                before,
                ManifestMetaDataTarget(
                    "component", "Activity", ".MainActivity", 0
                )
            )
            assertEquals(
                listOf("bye", "@0x7f0c0000"),
                activity(after2).metaData.map { it.value }
            )
            // The top levels are untouched by both cuts.
            assertEquals(4, parse(after2).data.manifestMetaData.size)
            assertEquals(3, parse(after2).data.applicationMetaData.size)
        }
    }

    @Test
    fun deleteMetaDataAllValueKinds() {
        val before = buildMetaManifest(false)
        // Integer (manifest index 1), boolean (application index 1)
        // and resource reference (manifest index 3) all delete the
        // same way: the cut does not care about the value's type.
        var bytes = deleteManifestMetaData(
            before, ManifestMetaDataTarget("manifest", index = 1)
        )
        var re = parse(bytes)
        assertEquals(3, re.data.manifestMetaData.size)
        assertEquals(
            listOf(
                "com.example.MANIFEST_KEY", "com.example.SHARED",
                "com.example.META_REF"
            ),
            re.data.manifestMetaData.map { it.name }
        )
        bytes = deleteManifestMetaData(
            bytes, ManifestMetaDataTarget("application", index = 1)
        )
        re = parse(bytes)
        assertEquals(2, re.data.applicationMetaData.size)
        assertEquals(
            listOf("com.example.APP_KEY", "com.example.SHARED"),
            re.data.applicationMetaData.map { it.name }
        )
        bytes = deleteManifestMetaData(
            bytes, ManifestMetaDataTarget("manifest", index = 2)
        )
        re = parse(bytes)
        assertEquals(2, re.data.manifestMetaData.size)
        assertFalse(
            re.data.manifestMetaData.any { it.name == "com.example.META_REF" }
        )
        verifyManifestStructure(bytes)
    }

    @Test
    fun deleteUnknownMetaDataRejected() {
        val before = buildMetaManifest(false)
        val copy = before.copyOf()
        try {
            deleteManifestMetaData(
                before, ManifestMetaDataTarget("application", index = 3)
            )
            fail("meta-data index out of range must throw")
        } catch (e: ManifestStructureException) {
            // expected
        }
        try {
            deleteManifestMetaData(
                before, ManifestMetaDataTarget("bogus", index = 0)
            )
            fail("unknown layer must throw")
        } catch (e: ManifestStructureException) {
            // expected
        }
        try {
            deleteManifestMetaData(
                before,
                ManifestMetaDataTarget(
                    "component", "Activity", ".NoSuchActivity", 0
                )
            )
            fail("unknown component must throw")
        } catch (e: ManifestStructureException) {
            // expected
        }
        // A failed delete leaves the input bytes untouched.
        assertArrayEquals(copy, before)
    }

    @Test
    fun deleteUnclosedMetaDataRejected() {
        // A file cut off inside a meta-data element: the parser
        // still lists the entry, but with endPos -1, so the editor
        // must refuse it instead of cutting at a bogus offset.
        val body = ByteArrayOutputStream()
        body.write(stringPoolChunk(strings, false))
        startNamespace(body, 1, 0)
        startElement(
            body, 2, listOf(
                Attr(-1, 3, 0x03, 4),
                Attr(-1, 5, 0x10, 42),
                strAttr(6, 7)
            )
        )
        startElement(body, 12, listOf(strAttr(13, 14), boolAttr(15, true)))
        startElement(body, 34, listOf(strAttr(17, 58), strAttr(37, 59)))
        // The file ends here: no meta-data end, no application end.
        val out = ByteArrayOutputStream()
        val total = 8 + body.size()
        chunkHeader(out, 0x0003, 8, total)
        out.write(body.toByteArray())
        val bytes = out.toByteArray()
        verifyManifestStructure(bytes)
        val parsed = parse(bytes)
        assertEquals(1, parsed.data.applicationMetaData.size)
        assertFalse(parsed.data.applicationMetaData[0].isEditable)
        try {
            deleteManifestMetaData(
                bytes, ManifestMetaDataTarget("application", index = 0)
            )
            fail("unclosed meta-data must throw")
        } catch (e: ManifestStructureException) {
            // expected
        }
    }

    /** Real package (v0.1.29): the topmeta.apk fixture has three
     *  meta-data entries on the application element and four on
     *  the manifest element. Delete one from each layer through
     *  the file API (backup first, like the UI does), confirm the
     *  other layer is untouched, then restore from the .bak — the
     *  bytes are identical to the original. */
    @Test
    fun deleteTopMetaApkMetaData() {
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
        val originalHash = MessageDigest.getInstance("SHA-256").digest(original)
        val parsed = ManifestFile.open(manifestFile)
        assertEquals(3, parsed.data.applicationMetaData.size)
        assertEquals(4, parsed.data.manifestMetaData.size)
        backupManifestFile(manifestFile)
        assertTrue(manifestBackupFile(manifestFile).exists())
        editManifestDeleteMetaData(
            manifestFile, ManifestMetaDataTarget("application", index = 0)
        )
        var re = ManifestFile.open(manifestFile)
        assertEquals(2, re.data.applicationMetaData.size)
        assertFalse(
            re.data.applicationMetaData.any { it.name == "com.example.APP_STR" }
        )
        assertEquals(4, re.data.manifestMetaData.size)
        editManifestDeleteMetaData(
            manifestFile, ManifestMetaDataTarget("manifest", index = 1)
        )
        re = ManifestFile.open(manifestFile)
        assertEquals(3, re.data.manifestMetaData.size)
        assertFalse(
            re.data.manifestMetaData.any { it.name == "com.example.MANIFEST_INT" }
        )
        assertEquals(
            "top-hello",
            re.data.manifestMetaData
                .single { it.name == "com.example.MANIFEST_STR" }.value
        )
        verifyManifestStructure(manifestFile.readBytes())
        assertTrue(restoreManifestBackup(manifestFile))
        assertArrayEquals(
            originalHash,
            MessageDigest.getInstance("SHA-256").digest(manifestFile.readBytes())
        )
        re = ManifestFile.open(manifestFile)
        assertEquals(3, re.data.applicationMetaData.size)
        assertEquals(4, re.data.manifestMetaData.size)
        println("REAL_PACKAGE_DELETE_TOP_META_OK")
    }

    /** Real package (v0.1.29): the self APK's
     *  InitializationProvider has three meta-data entries whose
     *  value is "androidx.startup" (one per initializer class).
     *  Delete the first one by index — exactly one goes, the other
     *  two stay — and the FileProvider's resource-reference entry
     *  is untouched; restore from the .bak and the bytes are
     *  identical. */
    @Test
    fun deleteComponentMetaDataFromRealSelfApk() {
        val apk = findSelfApk()
        assumeTrue("self APK not present (local-only regression test)", apk != null)
        val manifestFile = tempFolder.newFile("AndroidManifest.xml")
        extractManifest(apk!!, manifestFile)
        val original = manifestFile.readBytes()
        val originalHash = MessageDigest.getInstance("SHA-256").digest(original)
        val parsed = ManifestFile.open(manifestFile)
        val group = parsed.data.groups.single {
            it.components.any {
                c -> c.name == "androidx.startup.InitializationProvider"
            }
        }
        val provider = group.components.single {
            it.name == "androidx.startup.InitializationProvider"
        }
        assertEquals(3, provider.metaData.size)
        assertTrue(provider.metaData.all { it.value == "androidx.startup" })
        assertEquals(
            listOf(
                "androidx.emoji2.text.EmojiCompatInitializer",
                "androidx.lifecycle.ProcessLifecycleInitializer",
                "androidx.profileinstaller.ProfileInstallerInitializer"
            ),
            provider.metaData.map { it.name }
        )
        assertTrue(provider.metaData.all { it.isEditable })
        val fileProvider = parsed.data.groups.flatMap { it.components }
            .single { it.name == "androidx.core.content.FileProvider" }
        assertEquals(1, fileProvider.metaData.size)
        backupManifestFile(manifestFile)
        editManifestDeleteMetaData(
            manifestFile,
            ManifestMetaDataTarget(
                "component", group.type, provider.name, 0
            )
        )
        var re = ManifestFile.open(manifestFile)
        val after = re.data.groups.flatMap { it.components }
            .single { it.name == "androidx.startup.InitializationProvider" }
        assertEquals(2, after.metaData.size)
        assertTrue(after.metaData.all { it.value == "androidx.startup" })
        assertEquals(
            listOf(
                "androidx.lifecycle.ProcessLifecycleInitializer",
                "androidx.profileinstaller.ProfileInstallerInitializer"
            ),
            after.metaData.map { it.name }
        )
        val fileProviderAfter = re.data.groups.flatMap { it.components }
            .single { it.name == "androidx.core.content.FileProvider" }
        assertEquals(1, fileProviderAfter.metaData.size)
        assertEquals(
            "android.support.FILE_PROVIDER_PATHS",
            fileProviderAfter.metaData[0].name
        )
        verifyManifestStructure(manifestFile.readBytes())
        assertTrue(restoreManifestBackup(manifestFile))
        assertArrayEquals(
            originalHash,
            MessageDigest.getInstance("SHA-256").digest(manifestFile.readBytes())
        )
        re = ManifestFile.open(manifestFile)
        assertEquals(
            3,
            re.data.groups.flatMap { it.components }
                .single { it.name == "androidx.startup.InitializationProvider" }
                .metaData.size
        )
        println("REAL_PACKAGE_DELETE_COMPONENT_META_OK")
    }

    @Test
    fun moveFilterChildOnRealSelfApk() {
        val apk = findSelfApk()
        assumeTrue("self APK not present (local-only regression test)", apk != null)
        val manifestFile = tempFolder.newFile("AndroidManifest.xml")
        extractManifest(apk!!, manifestFile)
        val original = manifestFile.readBytes()
        val originalHash = MessageDigest.getInstance("SHA-256").digest(original)
        val parsed = ManifestFile.open(manifestFile)
        val mainActivity = parsed.data.groups.flatMap { it.components }
            .single { it.name == "com.tuxunmanager.android.MainActivity" }
        val filter = mainActivity.intentFilters.single()
        assertEquals(
            listOf(
                "android.intent.action.MAIN",
                "android.intent.category.LAUNCHER"
            ),
            filter.children.map { it.value }
        )
        backupManifestFile(manifestFile)
        val target = ManifestFilterTarget("Activity", "com.tuxunmanager.android.MainActivity", 0)
        // Move the category (child 1) up: it comes first now.
        editManifestMoveFilterChild(manifestFile, target, 1, true)
        var re = ManifestFile.open(manifestFile)
        val moved = re.data.groups.flatMap { it.components }
            .single { it.name == "com.tuxunmanager.android.MainActivity" }.intentFilters.single()
        assertEquals(
            listOf(
                "android.intent.category.LAUNCHER",
                "android.intent.action.MAIN"
            ),
            moved.children.map { it.value }
        )
        verifyManifestStructure(manifestFile.readBytes())
        // Move it back down and the file is byte-identical again.
        editManifestMoveFilterChild(manifestFile, target, 0, false)
        assertArrayEquals(
            originalHash,
            MessageDigest.getInstance("SHA-256").digest(manifestFile.readBytes())
        )
        re = ManifestFile.open(manifestFile)
        assertEquals(
            listOf(
                "android.intent.action.MAIN",
                "android.intent.category.LAUNCHER"
            ),
            re.data.groups.flatMap { it.components }
                .single { it.name == "com.tuxunmanager.android.MainActivity" }
                .intentFilters.single().children.map { it.value }
        )
        assertTrue(restoreManifestBackup(manifestFile))
        assertArrayEquals(
            originalHash,
            MessageDigest.getInstance("SHA-256").digest(manifestFile.readBytes())
        )
        println("REAL_PACKAGE_MOVE_FILTER_CHILD_OK")
    }

    // ---- rename a meta-data entry (v0.1.77) ----

    @Test
    fun metaDataNamePositionsRecorded() {
        for (utf8 in listOf(false, true)) {
            val before = buildMetaManifest(utf8)
            val parsed = parse(before)
            val component = parsed.data.groups.flatMap { it.components }
                .single { it.name == ".MainActivity" }
            // Every meta-data name is a pool string with a recorded
            // data field — the rename writes a new pool index
            // there, the same write the filter-child rename uses.
            for (entry in parsed.data.manifestMetaData +
                parsed.data.applicationMetaData + component.metaData
            ) {
                assertNotNull(entry.namePoolIndex)
                assertNotNull(entry.nameDataPos)
            }
            // The two same-named component entries share one name slot.
            assertEquals(35, component.metaData[0].namePoolIndex)
            assertEquals(35, component.metaData[1].namePoolIndex)
            assertEquals(62, parsed.data.manifestMetaData[0].namePoolIndex)
            assertEquals(58, parsed.data.applicationMetaData[0].namePoolIndex)
        }
    }

    @Test
    fun renameMetaDataName() {
        for (utf8 in listOf(false, true)) {
            val before = buildMetaManifest(utf8)
            // New string: appended to the pool.
            val after = renameManifestMetaDataName(
                before,
                ManifestMetaDataTarget("component", "Activity", ".MainActivity", 0),
                "com.example.KEY2"
            )
            verifyManifestStructure(after)
            val comp = parse(after).data.groups.flatMap { it.components }
                .single { it.name == ".MainActivity" }
            assertEquals(
                listOf("com.example.KEY2", "com.example.KEY", "com.example.META_REF"),
                comp.metaData.map { it.name }
            )
            // Values are untouched — renaming the name never touches
            // the value, not even when the value is shared.
            assertEquals(
                listOf("hello", "bye", "@0x7f0c0000"),
                comp.metaData.map { it.value }
            )
            // The other layers are untouched.
            assertEquals(4, parse(after).data.manifestMetaData.size)
            assertEquals(3, parse(after).data.applicationMetaData.size)
            // Rename to a string already in the pool: the pool does
            // not grow, so the file size stays the same.
            val renamed2 = renameManifestMetaDataName(
                before,
                ManifestMetaDataTarget("component", "Activity", ".MainActivity", 0),
                "com.example.SHARED"
            )
            assertEquals(before.size, renamed2.size)
            assertEquals(
                "com.example.SHARED",
                parse(renamed2).data.groups.flatMap { it.components }
                    .single { it.name == ".MainActivity" }.metaData[0].name
            )
        }
    }

    @Test
    fun renameMetaDataNameDuplicateRejected() {
        val before = buildMetaManifest(false)
        // The sibling (index 1) already has this name.
        try {
            renameManifestMetaDataName(
                before,
                ManifestMetaDataTarget("component", "Activity", ".MainActivity", 0),
                "com.example.KEY"
            )
            fail("duplicate rename must throw")
        } catch (e: ManifestStructureException) {
            // expected
        }
        try {
            renameManifestMetaDataName(
                before,
                ManifestMetaDataTarget("component", "Activity", ".MainActivity", 0),
                "com.example.META_REF"
            )
            fail("duplicate rename must throw")
        } catch (e: ManifestStructureException) {
            // expected
        }
        // Blank, and a missing index, are rejected too.
        try {
            renameManifestMetaDataName(
                before,
                ManifestMetaDataTarget("component", "Activity", ".MainActivity", 0),
                "   "
            )
            fail("blank rename must throw")
        } catch (e: ManifestStructureException) {
            // expected
        }
        try {
            renameManifestMetaDataName(
                before,
                ManifestMetaDataTarget("component", "Activity", ".MainActivity", 9),
                "com.example.KEY2"
            )
            fail("missing entry must throw")
        } catch (e: ManifestStructureException) {
            // expected
        }
    }

    @Test
    fun renameMetaDataNameTopLayers() {
        for (utf8 in listOf(false, true)) {
            val before = buildMetaManifest(utf8)
            // The manifest and application layers each have a SHARED
            // entry: renaming one to the same new name is fine, the
            // scopes are different lists.
            val after = renameManifestMetaDataName(
                before, ManifestMetaDataTarget("manifest", index = 2),
                "com.example.SHARED2"
            )
            val after2 = renameManifestMetaDataName(
                after, ManifestMetaDataTarget("application", index = 2),
                "com.example.SHARED2"
            )
            verifyManifestStructure(after2)
            val re = parse(after2)
            assertEquals("com.example.SHARED2", re.data.manifestMetaData[2].name)
            assertEquals("com.example.SHARED2", re.data.applicationMetaData[2].name)
            assertEquals("shared-top", re.data.manifestMetaData[2].value)
            assertEquals("shared-app", re.data.applicationMetaData[2].value)
            // The component layer is untouched.
            assertEquals(
                listOf("com.example.KEY", "com.example.KEY", "com.example.META_REF"),
                re.data.groups.flatMap { it.components }
                    .single { it.name == ".MainActivity" }.metaData.map { it.name }
            )
        }
    }

    @Test
    fun renameMetaDataNameRefEntry() {
        // The name of a resource-reference entry renames like any
        // other: only the name pointer moves, the value stays a
        // reference.
        val before = buildMetaManifest(false)
        val after = renameManifestMetaDataName(
            before,
            ManifestMetaDataTarget("component", "Activity", ".MainActivity", 2),
            "com.example.META_REF2"
        )
        verifyManifestStructure(after)
        val entry = parse(after).data.groups.flatMap { it.components }
            .single { it.name == ".MainActivity" }.metaData[2]
        assertEquals("com.example.META_REF2", entry.name)
        assertEquals("@0x7f0c0000", entry.value)
    }

    @Test
    fun renameMetaDataNameOnRealSelfApk() {
        // Single-entry rename through the file-level write the
        // rename page calls (v0.1.78): one provider meta name,
        // re-read, rename back, restore — byte-identical.
        val apk = findSelfApk()
        assumeTrue("self APK not present (local-only regression test)", apk != null)
        val manifestFile = tempFolder.newFile("AndroidManifest.xml")
        extractManifest(apk!!, manifestFile)
        val original = manifestFile.readBytes()
        val originalHash = MessageDigest.getInstance("SHA-256").digest(original)
        val parsed = ManifestFile.open(manifestFile)
        val provider = parsed.data.groups.flatMap { it.components }
            .single { it.name == "androidx.startup.InitializationProvider" }
        assertEquals(
            listOf(
                "androidx.emoji2.text.EmojiCompatInitializer",
                "androidx.lifecycle.ProcessLifecycleInitializer",
                "androidx.profileinstaller.ProfileInstallerInitializer"
            ),
            provider.metaData.map { it.name }
        )
        backupManifestFile(manifestFile)
        val target = ManifestMetaDataTarget(
            "component", "Provider",
            "androidx.startup.InitializationProvider", 0
        )
        editManifestMetaDataName(
            manifestFile, target,
            "androidx.emoji2.text.EmojiCompatInitializerX"
        )
        var re = ManifestFile.open(manifestFile)
        val renamed = re.data.groups.flatMap { it.components }
            .single { it.name == "androidx.startup.InitializationProvider" }
        assertEquals(
            listOf(
                "androidx.emoji2.text.EmojiCompatInitializerX",
                "androidx.lifecycle.ProcessLifecycleInitializer",
                "androidx.profileinstaller.ProfileInstallerInitializer"
            ),
            renamed.metaData.map { it.name }
        )
        // The values are untouched — all three still share the
        // one "androidx.startup" pool slot.
        assertEquals(
            listOf("androidx.startup", "androidx.startup", "androidx.startup"),
            renamed.metaData.map { it.value }
        )
        verifyManifestStructure(manifestFile.readBytes())
        // Renaming onto a sibling's name is rejected and the
        // file is left exactly as it was.
        val beforeDup = manifestFile.readBytes()
        try {
            editManifestMetaDataName(
                manifestFile, target,
                "androidx.lifecycle.ProcessLifecycleInitializer"
            )
            fail("duplicate rename must throw")
        } catch (e: ManifestStructureException) {
            // expected
        }
        assertArrayEquals(beforeDup, manifestFile.readBytes())
        // Rename back to the original name: the pointer lands
        // back on the original pool slot, and the names read
        // back exactly as before. The file is NOT byte-identical
        // here — the first rename appended the new name to the
        // pool, and renaming back never shrinks the pool — so
        // byte-identical is only expected after the restore
        // below, which copies the backup back.
        editManifestMetaDataName(
            manifestFile, target,
            "androidx.emoji2.text.EmojiCompatInitializer"
        )
        verifyManifestStructure(manifestFile.readBytes())
        re = ManifestFile.open(manifestFile)
        assertEquals(
            listOf(
                "androidx.emoji2.text.EmojiCompatInitializer",
                "androidx.lifecycle.ProcessLifecycleInitializer",
                "androidx.profileinstaller.ProfileInstallerInitializer"
            ),
            re.data.groups.flatMap { it.components }
                .single { it.name == "androidx.startup.InitializationProvider" }
                .metaData.map { it.name }
        )
        assertTrue(restoreManifestBackup(manifestFile))
        assertArrayEquals(
            originalHash,
            MessageDigest.getInstance("SHA-256").digest(manifestFile.readBytes())
        )
        println("REAL_PACKAGE_RENAME_META_DATA_NAME_OK")
    }

    // ---- structure verification ----

    @Test
    fun structureVerifyRejectsBadFiles() {
        val good = buildManifest(false)
        verifyManifestStructure(good)
        // Truncated file.
        try {
            verifyManifestStructure(good.copyOfRange(0, good.size - 10))
            fail("truncated file must throw")
        } catch (e: ManifestStructureException) {
            // expected
        }
        // Header size lying about the file length.
        val badSize = good.copyOf()
        badSize[4] = (good.size + 100).toByte()
        badSize[5] = ((good.size + 100) shr 8).toByte()
        badSize[6] = ((good.size + 100) shr 16).toByte()
        badSize[7] = ((good.size + 100) shr 24).toByte()
        try {
            verifyManifestStructure(badSize)
            fail("wrong header size must throw")
        } catch (e: ManifestStructureException) {
            // expected
        }
        // A chunk claiming a size past the end of the file.
        val badChunk = good.copyOf()
        // The pool chunk starts at offset 8; its size field is at +4.
        val poolSize = (badChunk[12].toInt() and 0xFF) or
            ((badChunk[13].toInt() and 0xFF) shl 8)
        badChunk[12] = (poolSize + 10000).toByte()
        badChunk[13] = ((poolSize + 10000) shr 8).toByte()
        try {
            verifyManifestStructure(badChunk)
            fail("oversized chunk must throw")
        } catch (e: ManifestStructureException) {
            // expected
        }
    }

    // ---- real-package regression (same lookup as ManifestEditorTest) ----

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

    private fun extractManifest(apk: File, out: File): File {
        ZipFile(apk).use { zip ->
            val entry = zip.getEntry("AndroidManifest.xml")
            assertNotNull("APK has no AndroidManifest.xml", entry)
            zip.getInputStream(entry).use { input ->
                out.outputStream().use { o -> input.copyTo(o) }
            }
        }
        return out
    }

    private fun mainActivity(file: ManifestFile): ManifestComponent {
        return file.data.groups.flatMap { it.components }
            .single { it.name.endsWith("MainActivity") }
    }

    private fun mainActivityTarget(file: ManifestFile): ManifestFilterTarget {
        val group = file.data.groups.single {
            it.components.any { c -> c.name.endsWith("MainActivity") }
        }
        val component = group.components.single { it.name.endsWith("MainActivity") }
        return ManifestFilterTarget(group.type, component.name, 0)
    }

    @Test
    fun editRealSelfApkIntentFilter() {
        val apk = findSelfApk()
        assumeTrue("self APK not present (local-only regression test)", apk != null)
        val manifestFile = tempFolder.newFile("AndroidManifest.xml")
        extractManifest(apk!!, manifestFile)
        val original = manifestFile.readBytes()
        val parsed = ManifestFile.open(manifestFile)
        assertEquals("com.tuxunmanager.android", parsed.data.basic.packageName)
        val activity = mainActivity(parsed)
        assertTrue("MainActivity must have a filter", activity.intentFilters.isNotEmpty())
        val target = mainActivityTarget(parsed)
        val f0 = activity.intentFilters[0]
        assertTrue("real filter must be editable", f0.isEditable)
        assertTrue(
            "real filter must have at least one action",
            f0.actions.isNotEmpty()
        )
        val originalActions = f0.actions
        val originalData = f0.data

        // Add a VIEW action, re-read, confirm it is there.
        var bytes = applyManifestFilterEdit(
            original, target, ManifestFilterOp.AddAction("android.intent.action.VIEW")
        )
        var re = ManifestFile.parse(bytes)
        assertTrue(
            mainActivity(re).intentFilters[0].actions.contains(
                "android.intent.action.VIEW"
            )
        )
        // Rename the added action to SEND.
        val viewOrdinal = mainActivity(re).intentFilters[0].actions
            .indexOf("android.intent.action.VIEW")
        bytes = applyManifestFilterEdit(
            bytes, target,
            ManifestFilterOp.Rename("action", viewOrdinal, "android.intent.action.SEND")
        )
        re = ManifestFile.parse(bytes)
        assertTrue(
            mainActivity(re).intentFilters[0].actions.contains(
                "android.intent.action.SEND"
            )
        )
        assertFalse(
            mainActivity(re).intentFilters[0].actions.contains(
                "android.intent.action.VIEW"
            )
        )
        // Delete the added action again.
        val sendOrdinal = mainActivity(re).intentFilters[0].actions
            .indexOf("android.intent.action.SEND")
        bytes = applyManifestFilterEdit(
            bytes, target, ManifestFilterOp.Delete("action", sendOrdinal)
        )
        re = ManifestFile.parse(bytes)
        assertEquals(originalActions, mainActivity(re).intentFilters[0].actions)

        // Add a data element (scheme + host + mimeType), re-read.
        bytes = applyManifestFilterEdit(
            bytes, target,
            ManifestFilterOp.AddData(
                listOf(
                    "scheme" to "https",
                    "host" to "example.com",
                    "mimeType" to "text/plain"
                )
            )
        )
        re = ManifestFile.parse(bytes)
        assertEquals(
            listOf("scheme=https, host=example.com, mimeType=text/plain"),
            mainActivity(re).intentFilters[0].data
        )
        // Rewrite it: drop the host, change the scheme.
        val dataAttrs = mainActivity(re).intentFilters[0].children
            .single { it.kind == "data" }.dataAttrs
        bytes = applyManifestFilterEdit(
            bytes, target,
            ManifestFilterOp.RewriteData(
                0,
                dataAttrs.filter { it.name != "host" }.map {
                    ManifestDataEdit(
                        it.name,
                        if (it.name == "scheme") "http" else it.value,
                        it.dataType, it.data
                    )
                }
            )
        )
        re = ManifestFile.parse(bytes)
        assertEquals(
            listOf("scheme=http, mimeType=text/plain"),
            mainActivity(re).intentFilters[0].data
        )
        // Delete the data element.
        bytes = applyManifestFilterEdit(
            bytes, target, ManifestFilterOp.Delete("data", 0)
        )
        re = ManifestFile.parse(bytes)
        assertEquals(originalData, mainActivity(re).intentFilters[0].data)

        // The content is back to the original: same actions and
        // data on the filter. The bytes are NOT identical: the pool
        // is append-only, so strings added along the way (VIEW,
        // SEND, scheme/host/mimeType...) stay in the pool even
        // after the elements that used them are deleted. A real
        // restore uses the .bak file, covered by
        // editManifestFilterFileRoundTrip below.
        val finalParsed = ManifestFile.parse(bytes)
        assertEquals(
            originalActions, mainActivity(finalParsed).intentFilters[0].actions
        )
        assertEquals(
            originalData, mainActivity(finalParsed).intentFilters[0].data
        )
        verifyManifestStructure(bytes)
        println("REAL_PACKAGE_INTENT_FILTER_OK")
    }

    private fun fileProvider(file: ManifestFile): ManifestComponent {
        return file.data.groups.flatMap { it.components }
            .single { it.name == "androidx.core.content.FileProvider" }
    }

    /** Real package (v0.1.25): FileProvider has no intent-filter.
     *  Add an empty one, add a VIEW action into it (v0.1.24 flow),
     *  then restore from the .bak — the filter is gone and the
     *  bytes are identical to the original. */
    @Test
    fun addFilterToRealSelfApkFileProvider() {
        val apk = findSelfApk()
        assumeTrue("self APK not present (local-only regression test)", apk != null)
        val manifestFile = tempFolder.newFile("AndroidManifest.xml")
        extractManifest(apk!!, manifestFile)
        val original = manifestFile.readBytes()
        val parsed = ManifestFile.open(manifestFile)
        val provider = fileProvider(parsed)
        assertTrue(
            "FileProvider must start with no filters",
            provider.intentFilters.isEmpty()
        )
        assertTrue("FileProvider must be editable", provider.isEditable)
        val target = ManifestComponentTarget("Provider", provider.name)
        val originalHash = MessageDigest.getInstance("SHA-256").digest(original)

        // Add an empty filter through the file API (backup first,
        // like the UI does), re-read, confirm it is there and empty.
        backupManifestFile(manifestFile)
        assertTrue(manifestBackupFile(manifestFile).exists())
        editManifestAddFilter(manifestFile, target)
        var re = ManifestFile.open(manifestFile)
        var filters = fileProvider(re).intentFilters
        assertEquals(1, filters.size)
        assertTrue(filters[0].children.isEmpty())
        assertTrue(filters[0].isEditable)
        verifyManifestStructure(manifestFile.readBytes())

        // Add an action into the brand-new filter (v0.1.24 flow),
        // re-read, confirm it is there.
        editManifestFilter(
            manifestFile,
            ManifestFilterTarget("Provider", provider.name, 0),
            ManifestFilterOp.AddAction("android.intent.action.VIEW")
        )
        re = ManifestFile.open(manifestFile)
        assertTrue(
            fileProvider(re).intentFilters[0].actions.contains(
                "android.intent.action.VIEW"
            )
        )

        // Restore: the filter is gone again, bytes identical.
        assertTrue(restoreManifestBackup(manifestFile))
        assertArrayEquals(
            originalHash,
            MessageDigest.getInstance("SHA-256").digest(manifestFile.readBytes())
        )
        re = ManifestFile.open(manifestFile)
        assertTrue(fileProvider(re).intentFilters.isEmpty())
        println("REAL_PACKAGE_ADD_FILTER_OK")
    }

    /** Real package (v0.1.26): FileProvider has no intent-filter.
     *  Add an empty one, add a VIEW action into it (v0.1.25 flow),
     *  then delete the whole filter — it is gone, the other
     *  components are untouched; restore from the .bak and the
     *  bytes are identical to the original. */
    @Test
    fun deleteFilterFromRealSelfApkFileProvider() {
        val apk = findSelfApk()
        assumeTrue("self APK not present (local-only regression test)", apk != null)
        val manifestFile = tempFolder.newFile("AndroidManifest.xml")
        extractManifest(apk!!, manifestFile)
        val original = manifestFile.readBytes()
        val parsed = ManifestFile.open(manifestFile)
        val provider = fileProvider(parsed)
        assertTrue(
            "FileProvider must start with no filters",
            provider.intentFilters.isEmpty()
        )
        val target = ManifestComponentTarget("Provider", provider.name)
        val filterTarget = ManifestFilterTarget("Provider", provider.name, 0)
        val originalHash = MessageDigest.getInstance("SHA-256").digest(original)

        backupManifestFile(manifestFile)
        assertTrue(manifestBackupFile(manifestFile).exists())
        editManifestAddFilter(manifestFile, target)
        editManifestFilter(
            manifestFile, filterTarget,
            ManifestFilterOp.AddAction("android.intent.action.VIEW")
        )
        var re = ManifestFile.open(manifestFile)
        assertEquals(1, fileProvider(re).intentFilters.size)
        assertTrue(
            fileProvider(re).intentFilters[0].actions.contains(
                "android.intent.action.VIEW"
            )
        )
        verifyManifestStructure(manifestFile.readBytes())

        // Delete the whole filter: gone, MainActivity untouched.
        editManifestDeleteFilter(manifestFile, filterTarget)
        re = ManifestFile.open(manifestFile)
        assertTrue(fileProvider(re).intentFilters.isEmpty())
        assertEquals(1, mainActivity(re).intentFilters.size)
        verifyManifestStructure(manifestFile.readBytes())

        // Restore: the filter is gone again, bytes identical.
        assertTrue(restoreManifestBackup(manifestFile))
        assertArrayEquals(
            originalHash,
            MessageDigest.getInstance("SHA-256").digest(manifestFile.readBytes())
        )
        re = ManifestFile.open(manifestFile)
        assertTrue(fileProvider(re).intentFilters.isEmpty())
        println("REAL_PACKAGE_DELETE_FILTER_OK")
    }

    /** Real package (v0.1.31): delete ProfileInstallReceiver — it
     *  carries four intent-filters, all four go with it; the other
     *  components are untouched; restore from the .bak and the
     *  bytes are identical to the original. */
    @Test
    fun deleteComponentFromRealSelfApk() {
        val apk = findSelfApk()
        assumeTrue("self APK not present (local-only regression test)", apk != null)
        val manifestFile = tempFolder.newFile("AndroidManifest.xml")
        extractManifest(apk!!, manifestFile)
        val original = manifestFile.readBytes()
        val parsed = ManifestFile.open(manifestFile)
        val receiverName = "androidx.profileinstaller.ProfileInstallReceiver"
        val receiver = parsed.data.groups.flatMap { it.components }
            .single { it.name == receiverName }
        assertEquals(4, receiver.intentFilters.size)
        assertTrue("real component must be editable", receiver.isEditable)
        val groupType = parsed.data.groups.single {
            it.components.any { c -> c.name == receiverName }
        }.type
        val originalHash = MessageDigest.getInstance("SHA-256").digest(original)

        backupManifestFile(manifestFile)
        assertTrue(manifestBackupFile(manifestFile).exists())
        editManifestDeleteComponent(
            manifestFile, ManifestComponentTarget(groupType, receiverName)
        )
        var re = ManifestFile.open(manifestFile)
        assertNull(
            re.data.groups.flatMap { it.components }
                .find { it.name == receiverName }
        )
        // MainActivity's one filter and the providers' four
        // meta-data entries are untouched.
        assertEquals(1, mainActivity(re).intentFilters.size)
        assertEquals(1, fileProvider(re).metaData.size)
        assertEquals(
            3,
            re.data.groups.flatMap { it.components }
                .single { it.name == "androidx.startup.InitializationProvider" }
                .metaData.size
        )
        assertEquals(0, re.data.applicationMetaData.size)
        assertEquals(0, re.data.manifestMetaData.size)
        verifyManifestStructure(manifestFile.readBytes())

        // Restore: the receiver is back, bytes identical.
        assertTrue(restoreManifestBackup(manifestFile))
        assertArrayEquals(
            originalHash,
            MessageDigest.getInstance("SHA-256").digest(manifestFile.readBytes())
        )
        re = ManifestFile.open(manifestFile)
        assertEquals(
            4,
            re.data.groups.flatMap { it.components }
                .single { it.name == receiverName }.intentFilters.size
        )
        println("REAL_PACKAGE_DELETE_COMPONENT_OK")
    }

    /** Real package (v0.1.31): delete FileProvider — it carries one
     *  meta-data entry, which goes with it; the other components
     *  are untouched; restore from the .bak and the bytes are
     *  identical to the original. */
    @Test
    fun deleteComponentWithMetaDataFromRealSelfApk() {
        val apk = findSelfApk()
        assumeTrue("self APK not present (local-only regression test)", apk != null)
        val manifestFile = tempFolder.newFile("AndroidManifest.xml")
        extractManifest(apk!!, manifestFile)
        val original = manifestFile.readBytes()
        val parsed = ManifestFile.open(manifestFile)
        val provider = fileProvider(parsed)
        assertEquals(1, provider.metaData.size)
        assertTrue("real component must be editable", provider.isEditable)
        val groupType = parsed.data.groups.single {
            it.components.any { c -> c.name == provider.name }
        }.type
        val originalHash = MessageDigest.getInstance("SHA-256").digest(original)

        backupManifestFile(manifestFile)
        assertTrue(manifestBackupFile(manifestFile).exists())
        editManifestDeleteComponent(
            manifestFile, ManifestComponentTarget(groupType, provider.name)
        )
        var re = ManifestFile.open(manifestFile)
        assertNull(
            re.data.groups.flatMap { it.components }
                .find { it.name == provider.name }
        )
        // MainActivity's one filter, the receiver's four filters and
        // InitializationProvider's three meta-data entries untouched.
        assertEquals(1, mainActivity(re).intentFilters.size)
        assertEquals(
            4,
            re.data.groups.flatMap { it.components }
                .single {
                    it.name == "androidx.profileinstaller.ProfileInstallReceiver"
                }.intentFilters.size
        )
        assertEquals(
            3,
            re.data.groups.flatMap { it.components }
                .single { it.name == "androidx.startup.InitializationProvider" }
                .metaData.size
        )
        verifyManifestStructure(manifestFile.readBytes())

        // Restore: the provider is back, bytes identical.
        assertTrue(restoreManifestBackup(manifestFile))
        assertArrayEquals(
            originalHash,
            MessageDigest.getInstance("SHA-256").digest(manifestFile.readBytes())
        )
        re = ManifestFile.open(manifestFile)
        assertEquals(1, fileProvider(re).metaData.size)
        println("REAL_PACKAGE_DELETE_COMPONENT_META_OK")
    }

    @Test
    fun editManifestFilterFileRoundTrip() {
        val apk = findSelfApk()
        assumeTrue("self APK not present (local-only regression test)", apk != null)
        val manifestFile = tempFolder.newFile("AndroidManifest.xml")
        extractManifest(apk!!, manifestFile)
        val original = manifestFile.readBytes()
        val target = mainActivityTarget(ManifestFile.open(manifestFile))
        val originalHash = MessageDigest.getInstance("SHA-256").digest(original)
        backupManifestFile(manifestFile)
        assertTrue(manifestBackupFile(manifestFile).exists())
        editManifestFilter(
            manifestFile, target,
            ManifestFilterOp.AddAction("android.intent.action.VIEW")
        )
        val after = ManifestFile.open(manifestFile)
        assertTrue(
            mainActivity(after).intentFilters[0].actions.contains(
                "android.intent.action.VIEW"
            )
        )
        assertTrue(restoreManifestBackup(manifestFile))
        assertArrayEquals(originalHash, MessageDigest.getInstance("SHA-256").digest(manifestFile.readBytes()))
        println("FILE_ROUND_TRIP_OK")
    }

    // ---- add one meta-data entry (v0.1.30) ----

    @Test
    fun parentPositionsRecorded() {
        val parsed = parse(buildMetaManifest(false))
        val data = parsed.data
        assertTrue(data.applicationStartPos >= 0)
        assertTrue(data.applicationEndPos > data.applicationStartPos)
        assertTrue(data.manifestStartPos >= 0)
        assertTrue(data.manifestEndPos > data.manifestStartPos)
        assertTrue(data.isMetaDataAddable("application"))
        assertTrue(data.isMetaDataAddable("manifest"))
        assertFalse(data.isMetaDataAddable("bogus"))
        // The application element ends before the manifest element.
        assertTrue(data.applicationEndPos < data.manifestEndPos)
        // A component's own positions are what its meta-data add uses.
        assertTrue(activity(buildMetaManifest(false)).isEditable)
    }

    @Test
    fun addMetaDataStringToAllLayers() {
        val before = buildMetaManifest(false)
        assertEquals(3, parse(before).data.applicationMetaData.size)
        assertEquals(4, parse(before).data.manifestMetaData.size)
        assertEquals(3, activity(before).metaData.size)
        var bytes = addManifestMetaData(
            before, ManifestMetaDataParentTarget("application"),
            "com.example.NEW_APP", "string", "new-app"
        )
        var re = parse(bytes)
        assertEquals(4, re.data.applicationMetaData.size)
        assertEquals("com.example.NEW_APP", re.data.applicationMetaData.last().name)
        assertEquals("new-app", re.data.applicationMetaData.last().value)
        assertEquals(4, re.data.manifestMetaData.size)
        assertEquals(3, activity(bytes).metaData.size)
        verifyManifestStructure(bytes)
        bytes = addManifestMetaData(
            bytes, ManifestMetaDataParentTarget("manifest"),
            "com.example.NEW_TOP", "string", "new-top"
        )
        re = parse(bytes)
        assertEquals(5, re.data.manifestMetaData.size)
        assertEquals("new-top", re.data.manifestMetaData.last().value)
        assertEquals(4, re.data.applicationMetaData.size)
        bytes = addManifestMetaData(
            bytes,
            ManifestMetaDataParentTarget("component", "Activity", ".MainActivity"),
            "com.example.NEW_COMP", "string", "new-comp"
        )
        re = parse(bytes)
        assertEquals(4, activity(bytes).metaData.size)
        assertEquals("new-comp", activity(bytes).metaData.last().value)
        assertEquals(4, re.data.applicationMetaData.size)
        assertEquals(5, re.data.manifestMetaData.size)
        verifyManifestStructure(bytes)
    }

    @Test
    fun addMetaDataAllValueKinds() {
        val before = buildMetaManifest(false)
        // Integer, negative, and a leading zero (reads back canonical).
        var bytes = addManifestMetaData(
            before, ManifestMetaDataParentTarget("application"),
            "com.example.NEG", "int", "-7"
        )
        var re = parse(bytes)
        assertEquals("-7", re.data.applicationMetaData.last().value)
        bytes = addManifestMetaData(
            bytes, ManifestMetaDataParentTarget("application"),
            "com.example.ZERO", "int", "042"
        )
        re = parse(bytes)
        assertEquals("42", re.data.applicationMetaData.last().value)
        // Boolean true and false.
        bytes = addManifestMetaData(
            bytes, ManifestMetaDataParentTarget("manifest"),
            "com.example.FLAG", "bool", "true"
        )
        re = parse(bytes)
        assertEquals("true", re.data.manifestMetaData.last().value)
        bytes = addManifestMetaData(
            bytes, ManifestMetaDataParentTarget("manifest"),
            "com.example.FLAG_OFF", "bool", "false"
        )
        re = parse(bytes)
        assertEquals("false", re.data.manifestMetaData.last().value)
        verifyManifestStructure(bytes)
        // The raw bytes of the new entries: an integer's and a
        // boolean's value attribute carry rawValue -1 (aapt2's
        // convention, checked byte by byte against topmeta.apk),
        // while a string value's rawValue is its pool index.
        val intEntry = re.data.applicationMetaData.last()
        assertEquals(0xFFFFFFFFL, u32(bytes, intEntry.startPos + 36 + 20 + 8))
        assertEquals(0x10, bytes[intEntry.startPos + 36 + 20 + 15].toInt() and 0xFF)
        assertEquals(42L, u32(bytes, intEntry.startPos + 36 + 20 + 16))
        val boolEntry = re.data.manifestMetaData.last()
        assertEquals(0xFFFFFFFFL, u32(bytes, boolEntry.startPos + 36 + 20 + 8))
        assertEquals(0x12, bytes[boolEntry.startPos + 36 + 20 + 15].toInt() and 0xFF)
        assertEquals(0L, u32(bytes, boolEntry.startPos + 36 + 20 + 16))
        // A newly added string entry: its rawValue is the value's
        // pool index (the parser records it as valuePoolIndex).
        // The synthetic builder writes rawValue -1 for its own
        // entries, so the original entries cannot be used here.
        bytes = addManifestMetaData(
            bytes, ManifestMetaDataParentTarget("application"),
            "com.example.STR", "string", "str-val"
        )
        re = parse(bytes)
        val stringEntry = re.data.applicationMetaData.last()
        assertEquals("str-val", stringEntry.value)
        assertEquals(
            stringEntry.valuePoolIndex!!.toLong(),
            u32(bytes, stringEntry.startPos + 36 + 20 + 8)
        )
        assertEquals(0x03, bytes[stringEntry.startPos + 36 + 20 + 15].toInt() and 0xFF)
    }

    @Test
    fun addMetaDataValidationRejected() {
        val before = buildMetaManifest(false)
        val copy = before.copyOf()
        val parent = ManifestMetaDataParentTarget("application")
        for ((name, kind, value) in listOf(
            Triple("", "string", "x"),
            Triple("   ", "string", "x"),
            Triple("com.example.K", "string", ""),
            Triple("com.example.K", "int", "12x"),
            Triple("com.example.K", "int", ""),
            Triple("com.example.K", "bool", "yes"),
            Triple("com.example.K", "bool", "1"),
            Triple("com.example.K", "bogus", "x")
        )) {
            try {
                addManifestMetaData(before, parent, name, kind, value)
                fail("add must throw for $name/$kind/$value")
            } catch (e: ManifestStructureException) {
                // expected
            }
        }
        try {
            addManifestMetaData(
                before, ManifestMetaDataParentTarget("bogus"),
                "k", "string", "v"
            )
            fail("unknown layer must throw")
        } catch (e: ManifestStructureException) {
            // expected
        }
        try {
            addManifestMetaData(
                before,
                ManifestMetaDataParentTarget("component", "Activity", ".NoSuch"),
                "k", "string", "v"
            )
            fail("unknown component must throw")
        } catch (e: ManifestStructureException) {
            // expected
        }
        // A failed add leaves the input bytes untouched.
        assertArrayEquals(copy, before)
    }

    @Test
    fun addMetaDataUnclosedParentRejected() {
        // The same truncated file as
        // deleteUnclosedMetaDataRejected: the application element
        // never closes, so there is no end chunk to splice before.
        val body = ByteArrayOutputStream()
        body.write(stringPoolChunk(strings, false))
        startNamespace(body, 1, 0)
        startElement(
            body, 2, listOf(
                Attr(-1, 3, 0x03, 4),
                Attr(-1, 5, 0x10, 42),
                strAttr(6, 7)
            )
        )
        startElement(body, 12, listOf(strAttr(13, 14), boolAttr(15, true)))
        startElement(body, 34, listOf(strAttr(17, 58), strAttr(37, 59)))
        // The file ends here: no meta-data end, no application end.
        val out = ByteArrayOutputStream()
        val total = 8 + body.size()
        chunkHeader(out, 0x0003, 8, total)
        out.write(body.toByteArray())
        val bytes = out.toByteArray()
        verifyManifestStructure(bytes)
        val parsed = parse(bytes)
        assertFalse(parsed.data.isMetaDataAddable("application"))
        try {
            addManifestMetaData(
                bytes, ManifestMetaDataParentTarget("application"),
                "k", "string", "v"
            )
            fail("unclosed parent must throw")
        } catch (e: ManifestStructureException) {
            // expected
        }
    }

    @Test
    fun addMetaDataAppendsElementNameToPool() {
        // A manifest whose pool has no "meta-data" and no "value":
        // the add must append them (and the entry name and value),
        // and the strings that were already there keep their
        // indexes. UTF-8 pool, so the padding to a 4-byte boundary
        // is exercised too (v0.1.14 lesson).
        val poolStrings = listOf(
            "http://schemas.android.com/apk/res/android", // 0
            "android", // 1
            "manifest", // 2
            "package", // 3
            "com.example.test", // 4
            "application", // 5
            "activity", // 6
            ".MainActivity", // 7
            "name" // 8
        )
        val body = ByteArrayOutputStream()
        body.write(stringPoolChunk(poolStrings, true))
        startNamespace(body, 1, 0)
        startElement(body, 2, listOf(Attr(-1, 3, 0x03, 4)))
        startElement(body, 5, emptyList())
        startElement(body, 6, listOf(strAttr(8, 7)))
        endElement(body, 6)
        endElement(body, 5)
        endElement(body, 2)
        endNamespace(body, 1, 0)
        val out = ByteArrayOutputStream()
        val total = 8 + body.size()
        chunkHeader(out, 0x0003, 8, total)
        out.write(body.toByteArray())
        val before = out.toByteArray()
        val parsed = parse(before)
        assertEquals(0, parsed.data.applicationMetaData.size)
        assertTrue(parsed.data.isMetaDataAddable("application"))
        val bytes = addManifestMetaData(
            before,
            ManifestMetaDataParentTarget("component", "Activity", ".MainActivity"),
            "com.example.NEW", "string", "new-value"
        )
        val re = parse(bytes)
        assertEquals(1, activity(bytes).metaData.size)
        assertEquals("com.example.NEW", activity(bytes).metaData[0].name)
        assertEquals("new-value", activity(bytes).metaData[0].value)
        // Strings that were already there kept their meaning.
        assertEquals("com.example.test", re.data.basic.packageName)
        assertEquals(".MainActivity", activity(bytes).name)
        // The rebuilt pool chunk is 4-byte aligned.
        assertEquals(0L, u32(bytes, 8 + 4) % 4)
        verifyManifestStructure(bytes)
    }

    /** Real package (v0.1.30): the topmeta.apk fixture has three
     *  meta-data entries on the application element and four on
     *  the manifest element. Add one of each kind through the file
     *  API (backup first, like the UI does), confirm the other
     *  layer is untouched, then restore from the .bak — the bytes
     *  are identical to the original. */
    @Test
    fun addTopMetaApkMetaData() {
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
        val originalHash = MessageDigest.getInstance("SHA-256").digest(original)
        val parsed = ManifestFile.open(manifestFile)
        assertEquals(3, parsed.data.applicationMetaData.size)
        assertEquals(4, parsed.data.manifestMetaData.size)
        backupManifestFile(manifestFile)
        assertTrue(manifestBackupFile(manifestFile).exists())
        editManifestAddMetaData(
            manifestFile, ManifestMetaDataParentTarget("application"),
            "com.example.NEW_APP", "string", "new-app"
        )
        editManifestAddMetaData(
            manifestFile, ManifestMetaDataParentTarget("manifest"),
            "com.example.NEW_INT", "int", "-5"
        )
        editManifestAddMetaData(
            manifestFile, ManifestMetaDataParentTarget("manifest"),
            "com.example.NEW_BOOL", "bool", "true"
        )
        var re = ManifestFile.open(manifestFile)
        assertEquals(4, re.data.applicationMetaData.size)
        assertEquals("new-app", re.data.applicationMetaData.last().value)
        assertEquals(6, re.data.manifestMetaData.size)
        assertEquals(
            "-5",
            re.data.manifestMetaData
                .single { it.name == "com.example.NEW_INT" }.value
        )
        assertEquals(
            "true",
            re.data.manifestMetaData
                .single { it.name == "com.example.NEW_BOOL" }.value
        )
        assertEquals(
            "top-hello",
            re.data.manifestMetaData
                .single { it.name == "com.example.MANIFEST_STR" }.value
        )
        verifyManifestStructure(manifestFile.readBytes())
        assertTrue(restoreManifestBackup(manifestFile))
        assertArrayEquals(
            originalHash,
            MessageDigest.getInstance("SHA-256").digest(manifestFile.readBytes())
        )
        re = ManifestFile.open(manifestFile)
        assertEquals(3, re.data.applicationMetaData.size)
        assertEquals(4, re.data.manifestMetaData.size)
        println("REAL_PACKAGE_ADD_TOP_META_OK")
    }

    /** Real package (v0.1.30): the self APK has no meta-data on
     *  the application or the manifest element, and FileProvider
     *  has one resource-reference entry. Add one entry to each of
     *  the three layers — a string, an integer and a boolean —
     *  then restore from the .bak and the bytes are identical to
     *  the original. */
    @Test
    fun addMetaDataToRealSelfApk() {
        val apk = findSelfApk()
        assumeTrue("self APK not present (local-only regression test)", apk != null)
        val manifestFile = tempFolder.newFile("AndroidManifest.xml")
        extractManifest(apk!!, manifestFile)
        val original = manifestFile.readBytes()
        val originalHash = MessageDigest.getInstance("SHA-256").digest(original)
        val parsed = ManifestFile.open(manifestFile)
        assertEquals(0, parsed.data.applicationMetaData.size)
        assertEquals(0, parsed.data.manifestMetaData.size)
        val provider = fileProvider(parsed)
        assertEquals(1, provider.metaData.size)
        assertTrue(provider.isEditable)
        backupManifestFile(manifestFile)
        assertTrue(manifestBackupFile(manifestFile).exists())
        editManifestAddMetaData(
            manifestFile, ManifestMetaDataParentTarget("application"),
            "com.example.APP_KEY", "string", "app-hello"
        )
        editManifestAddMetaData(
            manifestFile, ManifestMetaDataParentTarget("manifest"),
            "com.example.MANIFEST_INT", "int", "42"
        )
        editManifestAddMetaData(
            manifestFile,
            ManifestMetaDataParentTarget(
                "component", "Provider", provider.name
            ),
            "com.example.PROVIDER_FLAG", "bool", "true"
        )
        var re = ManifestFile.open(manifestFile)
        assertEquals(1, re.data.applicationMetaData.size)
        assertEquals("app-hello", re.data.applicationMetaData.last().value)
        assertEquals(1, re.data.manifestMetaData.size)
        assertEquals("42", re.data.manifestMetaData.last().value)
        assertEquals(2, fileProvider(re).metaData.size)
        assertEquals("true", fileProvider(re).metaData.last().value)
        verifyManifestStructure(manifestFile.readBytes())
        assertTrue(restoreManifestBackup(manifestFile))
        assertArrayEquals(
            originalHash,
            MessageDigest.getInstance("SHA-256").digest(manifestFile.readBytes())
        )
        re = ManifestFile.open(manifestFile)
        assertEquals(0, re.data.applicationMetaData.size)
        assertEquals(0, re.data.manifestMetaData.size)
        assertEquals(1, fileProvider(re).metaData.size)
        println("REAL_PACKAGE_ADD_META_OK")
    }

    // ---- add a whole component (v0.1.32) ----

    /** One raw attribute of a component's start-element chunk:
     *  (rawValue, data type, data). Reads the bytes directly so
     *  the test checks the exported flag the way aapt2 writes it,
     *  not just what the parser shows (the parser does not record
     *  exported at all). */
    private fun componentAttr(
        bytes: ByteArray,
        component: ManifestComponent,
        index: Int
    ): Triple<Int, Int, Int> {
        val base = component.startPos + 36 + index * 20
        val raw = (bytes[base + 8].toInt() and 0xFF) or
            ((bytes[base + 9].toInt() and 0xFF) shl 8) or
            ((bytes[base + 10].toInt() and 0xFF) shl 16) or
            ((bytes[base + 11].toInt() and 0xFF) shl 24)
        val type = bytes[base + 15].toInt() and 0xFF
        val data = (bytes[base + 16].toInt() and 0xFF) or
            ((bytes[base + 17].toInt() and 0xFF) shl 8) or
            ((bytes[base + 18].toInt() and 0xFF) shl 16) or
            ((bytes[base + 19].toInt() and 0xFF) shl 24)
        return Triple(raw, type, data)
    }

    private fun groupSizes(parsed: ManifestFile): Map<String, Int> {
        return parsed.data.groups.associate { it.type to it.components.size }
    }

    @Test
    fun addComponentActivity() {
        val before = buildManifest(true)
        val copy = before.copyOf()
        val parsed = ManifestFile.parse(before)
        assertEquals(
            mapOf("Activity" to 1, "Service" to 1, "Receiver" to 1),
            groupSizes(parsed)
        )
        assertTrue(parsed.data.isComponentAddable())
        val after = addManifestComponent(before, "activity", ".NewActivity", true)
        verifyManifestStructure(after)
        val re = ManifestFile.parse(after)
        assertEquals(
            mapOf("Activity" to 2, "Service" to 1, "Receiver" to 1),
            groupSizes(re)
        )
        val activity = re.data.groups.single { it.type == "Activity" }
            .components.last()
        assertEquals(".NewActivity", activity.name)
        assertTrue(activity.isEditable)
        assertTrue(activity.intentFilters.isEmpty())
        assertTrue(activity.metaData.isEmpty())
        // The attributes, read off the raw bytes: name is a pool
        // string (rawValue is its pool index), exported is a
        // boolean written the way aapt2 writes it (0xFFFFFFFF).
        val (nameRaw, nameType, nameData) = componentAttr(after, activity, 0)
        assertEquals(0x03, nameType)
        assertEquals(nameRaw, nameData)
        val (exportedRaw, exportedType, exportedData) =
            componentAttr(after, activity, 1)
        assertEquals(-1, exportedRaw)
        assertEquals(0x12, exportedType)
        assertEquals(0xFFFFFFFF.toInt(), exportedData)
        assertEquals(0, re.data.applicationMetaData.size)
        assertEquals(0, re.data.manifestMetaData.size)
        // The input bytes are untouched.
        assertArrayEquals(copy, before)
        println("ADD_COMPONENT_ACTIVITY_OK")
    }

    @Test
    fun addComponentNewGroupProvider() {
        val before = buildManifest(false)
        val parsed = ManifestFile.parse(before)
        assertNull(parsed.data.groups.find { it.type == "Provider" })
        val after = addManifestComponent(before, "provider", ".DataProvider", false)
        verifyManifestStructure(after)
        val re = ManifestFile.parse(after)
        // The new group appears, in the parser's fixed order:
        // Activity, Service, Receiver, Provider.
        assertEquals(
            listOf("Activity", "Service", "Receiver", "Provider"),
            re.data.groups.map { it.type }
        )
        val provider = re.data.groups.single { it.type == "Provider" }
            .components.single()
        assertEquals(".DataProvider", provider.name)
        assertTrue(provider.isEditable)
        val (_, exportedType, exportedData) = componentAttr(after, provider, 1)
        assertEquals(0x12, exportedType)
        assertEquals(0, exportedData)
        println("ADD_COMPONENT_NEW_GROUP_OK")
    }

    @Test
    fun addComponentAllKinds() {
        var bytes = buildManifest(true)
        for ((kind, name, exported) in listOf(
            Triple("service", ".SyncService2", true),
            Triple("receiver", ".BootReceiver2", false),
            Triple("provider", ".DataProvider2", true),
            Triple("activity", ".SecondActivity", false)
        )) {
            bytes = addManifestComponent(bytes, kind, name, exported)
            verifyManifestStructure(bytes)
        }
        val re = ManifestFile.parse(bytes)
        assertEquals(
            mapOf(
                "Activity" to 2, "Service" to 2,
                "Receiver" to 2, "Provider" to 1
            ),
            groupSizes(re)
        )
        for (name in listOf(
            ".SyncService2", ".BootReceiver2",
            ".DataProvider2", ".SecondActivity"
        )) {
            val component = re.data.groups.flatMap { it.components }
                .single { it.name == name }
            assertTrue(component.isEditable)
            assertTrue(component.intentFilters.isEmpty())
            assertTrue(component.metaData.isEmpty())
        }
        println("ADD_COMPONENT_ALL_KINDS_OK")
    }

    @Test
    fun addComponentValidationRejected() {
        val before = buildManifest(true)
        val copy = before.copyOf()
        for ((kind, name, exported) in listOf(
            Triple("activity", "", false),
            Triple("activity", "   ", false),
            Triple("activity", ".MainActivity", false),
            Triple("service", ".SyncService", true),
            Triple("activity-alias", ".AliasActivity", false),
            Triple("widget", ".Widget", false)
        )) {
            try {
                addManifestComponent(before, kind, name, exported)
                fail("add must throw for $kind/$name")
            } catch (e: ManifestStructureException) {
                // expected
            }
        }
        // A failed add leaves the input bytes untouched.
        assertArrayEquals(copy, before)
        println("ADD_COMPONENT_VALIDATION_OK")
    }

    /** Real package (v0.1.32): one of each kind — a Service (the
     *  self APK has no Service group, so the group is new), an
     *  Activity, a Receiver and a Provider; exported on for the
     *  service and the provider, off for the activity and the
     *  receiver. Re-read confirms all four are there, everything
     *  else is untouched; restore from the .bak and the bytes are
     *  identical to the original. */
    @Test
    fun addComponentToRealSelfApk() {
        val apk = findSelfApk()
        assumeTrue("self APK not present (local-only regression test)", apk != null)
        val manifestFile = tempFolder.newFile("AndroidManifest.xml")
        extractManifest(apk!!, manifestFile)
        val original = manifestFile.readBytes()
        val originalHash = MessageDigest.getInstance("SHA-256").digest(original)
        val parsed = ManifestFile.open(manifestFile)
        assertEquals(4, parsed.data.groups.flatMap { it.components }.size)
        assertEquals(1, mainActivity(parsed).intentFilters.size)
        assertNull(parsed.data.groups.find { it.type == "Service" })
        assertTrue(parsed.data.isComponentAddable())
        backupManifestFile(manifestFile)
        assertTrue(manifestBackupFile(manifestFile).exists())
        editManifestAddComponent(
            manifestFile, "service", "com.example.TestService", true
        )
        editManifestAddComponent(
            manifestFile, "activity", "com.example.TestActivity", false
        )
        editManifestAddComponent(
            manifestFile, "receiver", "com.example.TestReceiver", false
        )
        editManifestAddComponent(
            manifestFile, "provider", "com.example.TestProvider", true
        )
        var re = ManifestFile.open(manifestFile)
        assertEquals(8, re.data.groups.flatMap { it.components }.size)
        assertEquals(
            listOf("Activity", "Service", "Receiver", "Provider"),
            re.data.groups.map { it.type }
        )
        for (name in listOf(
            "com.example.TestService", "com.example.TestActivity",
            "com.example.TestReceiver", "com.example.TestProvider"
        )) {
            val component = re.data.groups.flatMap { it.components }
                .single { it.name == name }
            assertTrue(component.isEditable)
            assertTrue(component.intentFilters.isEmpty())
            assertTrue(component.metaData.isEmpty())
        }
        val service = re.data.groups.single { it.type == "Service" }
            .components.single()
        val (_, _, serviceExported) =
            componentAttr(manifestFile.readBytes(), service, 1)
        assertEquals(0xFFFFFFFF.toInt(), serviceExported)
        val activity = re.data.groups.single { it.type == "Activity" }
            .components.single { it.name == "com.example.TestActivity" }
        val (_, _, activityExported) =
            componentAttr(manifestFile.readBytes(), activity, 1)
        assertEquals(0, activityExported)
        // The old components are untouched.
        assertEquals(1, mainActivity(re).intentFilters.size)
        assertEquals(1, fileProvider(re).metaData.size)
        assertEquals(5, re.data.groups.flatMap { it.components }.sumOf { it.intentFilters.size })
        assertEquals(4, re.data.groups.flatMap { it.components }.sumOf { it.metaData.size })
        assertEquals(0, re.data.applicationMetaData.size)
        assertEquals(0, re.data.manifestMetaData.size)
        verifyManifestStructure(manifestFile.readBytes())
        assertTrue(restoreManifestBackup(manifestFile))
        assertArrayEquals(
            originalHash,
            MessageDigest.getInstance("SHA-256").digest(manifestFile.readBytes())
        )
        re = ManifestFile.open(manifestFile)
        assertEquals(4, re.data.groups.flatMap { it.components }.size)
        assertNull(re.data.groups.find { it.type == "Service" })
        println("REAL_PACKAGE_ADD_COMPONENT_OK")
    }

    // ---- add exported to a component without one (v0.1.34) ----

    private fun serviceTarget() = ManifestComponentTarget("Service", ".SyncService")

    private fun receiverTarget() = ManifestComponentTarget("Receiver", ".BootReceiver")

    private fun activityTarget() = ManifestComponentTarget("Activity", ".MainActivity")

    /** A manifest that stops right after the service's start
     *  chunk: the service never gets its end chunk, so the
     *  parser files it with endPos -1 and it is not editable. */
    private fun buildTruncatedManifest(): ByteArray {
        val body = ByteArrayOutputStream()
        body.write(stringPoolChunk(strings, true))
        startNamespace(body, 1, 0)
        startElement(
            body, 2, listOf(
                Attr(-1, 3, 0x03, 4),
                Attr(-1, 5, 0x10, 42),
                strAttr(6, 7)
            )
        )
        startElement(body, 12, listOf(strAttr(13, 14), boolAttr(15, true)))
        startElement(body, 28, listOf(strAttr(17, 29)))
        val out = ByteArrayOutputStream()
        val total = 8 + body.size()
        chunkHeader(out, 0x0003, 8, total)
        out.write(body.toByteArray())
        return out.toByteArray()
    }

    private fun containsUtf16le(bytes: ByteArray, s: String): Boolean {
        val needle = s.toByteArray(Charsets.UTF_16LE)
        if (needle.isEmpty() || bytes.size < needle.size) return false
        outer@ for (i in 0..bytes.size - needle.size) {
            for (j in needle.indices) {
                if (bytes[i + j] != needle[j]) continue@outer
            }
            return true
        }
        return false
    }

    private fun loadNoExportFixture(): File {
        val bytes = javaClass.classLoader
            ?.getResourceAsStream("noexport.apk")?.readBytes()
        assumeTrue("noexport.apk fixture not present", bytes != null)
        val apkFile = tempFolder.newFile("noexport.apk")
        apkFile.writeBytes(bytes!!)
        return apkFile
    }

    @Test
    fun addExportedToServiceOn() {
        for (utf8 in listOf(false, true)) {
            val before = buildManifest(utf8)
            val copy = before.copyOf()
            val parsed = ManifestFile.parse(before)
            val svcBefore = service(before)
            assertNull("service must start without exported", svcBefore.exported)
            assertEquals(1, svcBefore.intentFilters.size)
            assertEquals(
                mapOf("Activity" to 1, "Service" to 1, "Receiver" to 1),
                groupSizes(parsed)
            )
            val after = addManifestComponentExported(before, serviceTarget(), true)
            verifyManifestStructure(after)
            val re = ManifestFile.parse(after)
            assertEquals(
                mapOf("Activity" to 1, "Service" to 1, "Receiver" to 1),
                groupSizes(re)
            )
            val svc = service(after)
            assertEquals(true, svc.exported)
            assertNotNull(svc.exportedDataPos)
            assertTrue(svc.isExportedEditable)
            assertTrue(svc.isEditable)
            assertEquals(1, svc.intentFilters.size)
            assertTrue(svc.metaData.isEmpty())
            // The old name attribute is copied verbatim (rawValue
            // -1 as the builder writes it, type string, data is
            // the name's pool index); the new attribute is second.
            val (nameRaw, nameType, nameData) = componentAttr(after, svc, 0)
            assertEquals(-1, nameRaw)
            assertEquals(0x03, nameType)
            assertEquals(29, nameData)
            val (exportedRaw, exportedType, exportedData) =
                componentAttr(after, svc, 1)
            assertEquals(-1, exportedRaw)
            assertEquals(0x12, exportedType)
            assertEquals(0xFFFFFFFF.toInt(), exportedData)
            // Every other component is untouched.
            assertEquals(true, activity(after).exported)
            assertNull(receiver(after).exported)
            assertEquals(0, re.data.applicationMetaData.size)
            assertEquals(0, re.data.manifestMetaData.size)
            // The input bytes are untouched.
            assertArrayEquals(copy, before)
        }
        println("ADD_EXPORTED_SERVICE_ON_OK")
    }

    @Test
    fun addExportedToServiceOff() {
        val before = buildManifest(true)
        val after = addManifestComponentExported(before, serviceTarget(), false)
        verifyManifestStructure(after)
        val svc = service(after)
        assertEquals(false, svc.exported)
        assertNotNull(svc.exportedDataPos)
        val (_, exportedType, exportedData) = componentAttr(after, svc, 1)
        assertEquals(0x12, exportedType)
        assertEquals(0, exportedData)
        assertEquals(true, activity(after).exported)
        println("ADD_EXPORTED_SERVICE_OFF_OK")
    }

    @Test
    fun addExportedToReceiverWithNoChildren() {
        val before = buildManifest(true)
        val after = addManifestComponentExported(before, receiverTarget(), true)
        verifyManifestStructure(after)
        val rcv = receiver(after)
        assertEquals(true, rcv.exported)
        assertNotNull(rcv.exportedDataPos)
        assertTrue(rcv.intentFilters.isEmpty())
        assertTrue(rcv.metaData.isEmpty())
        assertEquals(true, activity(after).exported)
        assertNull(service(after).exported)
        println("ADD_EXPORTED_RECEIVER_OK")
    }

    @Test
    fun addExportedRejected() {
        val before = buildManifest(true)
        val copy = before.copyOf()
        // The activity already declares exported: that is the
        // switch's job (v0.1.33), not this one.
        try {
            addManifestComponentExported(before, activityTarget(), false)
            fail("add must throw for a component that already has exported")
        } catch (e: ManifestStructureException) {
            // expected
        }
        // Wrong group, and a component that is not there at all.
        for (target in listOf(
            ManifestComponentTarget("Service", ".MainActivity"),
            ManifestComponentTarget("Service", ".NoSuchService")
        )) {
            try {
                addManifestComponentExported(before, target, true)
                fail("add must throw for $target")
            } catch (e: ManifestStructureException) {
                // expected
            }
        }
        // A failed add leaves the input bytes untouched.
        assertArrayEquals(copy, before)
        println("ADD_EXPORTED_REJECTED_OK")
    }

    @Test
    fun addExportedUnclosedComponentRejected() {
        val before = buildTruncatedManifest()
        val parsed = ManifestFile.parse(before)
        val svc = service(before)
        assertEquals(-1, svc.endPos)
        assertFalse("unclosed component must not be editable", svc.isEditable)
        assertNull(svc.exported)
        try {
            addManifestComponentExported(before, serviceTarget(), true)
            fail("add must throw for an unclosed component")
        } catch (e: ManifestStructureException) {
            // expected
        }
        println("ADD_EXPORTED_UNCLOSED_REJECTED_OK")
    }

    /** Real package (v0.1.34): the aapt2-built noexport.apk
     *  fixture — three components, none declaring exported, and
     *  the string "exported" is not in its pool at all, so the
     *  add has to append it. Add on to the activity and off to
     *  the service, re-read to confirm both, restore from the
     *  .bak and the bytes are identical to the original. */
    @Test
    fun addExportedToNoExportFixture() {
        val apkFile = loadNoExportFixture()
        val manifestFile = tempFolder.newFile("AndroidManifest.xml")
        extractManifest(apkFile, manifestFile)
        val original = manifestFile.readBytes()
        val originalHash = MessageDigest.getInstance("SHA-256").digest(original)
        val parsed = ManifestFile.open(manifestFile)
        assertEquals("com.example.noexport", parsed.data.basic.packageName)
        val all = parsed.data.groups.flatMap { it.components }
        assertEquals(3, all.size)
        assertTrue("fixture components must start without exported",
            all.all { it.exported == null })
        assertFalse(
            "fixture pool must not carry 'exported' yet",
            containsUtf16le(original, "exported")
        )
        val actBefore = all.single { it.name == ".MainActivity" }
        assertEquals(1, actBefore.intentFilters.size)
        backupManifestFile(manifestFile)
        assertTrue(manifestBackupFile(manifestFile).exists())
        editManifestAddComponentExported(
            manifestFile, ManifestComponentTarget("Activity", ".MainActivity"), true
        )
        editManifestAddComponentExported(
            manifestFile, ManifestComponentTarget("Service", ".SyncService"), false
        )
        val re = ManifestFile.open(manifestFile)
        val act = re.data.groups.flatMap { it.components }
            .single { it.name == ".MainActivity" }
        assertEquals(true, act.exported)
        assertNotNull(act.exportedDataPos)
        assertTrue(act.isExportedEditable)
        assertEquals(1, act.intentFilters.size)
        val svc = re.data.groups.flatMap { it.components }
            .single { it.name == ".SyncService" }
        assertEquals(false, svc.exported)
        assertNotNull(svc.exportedDataPos)
        val rcv = re.data.groups.flatMap { it.components }
            .single { it.name == ".BootReceiver" }
        assertNull("receiver must stay without exported", rcv.exported)
        assertTrue(
            "pool must have gained 'exported'",
            containsUtf16le(manifestFile.readBytes(), "exported")
        )
        // The new attribute, read off the raw bytes: the second
        // attribute of the activity, boolean, true as aapt2
        // writes it (0xFFFFFFFF).
        val (_, exportedType, exportedData) =
            componentAttr(manifestFile.readBytes(), act, 1)
        assertEquals(0x12, exportedType)
        assertEquals(0xFFFFFFFF.toInt(), exportedData)
        verifyManifestStructure(manifestFile.readBytes())
        assertTrue(restoreManifestBackup(manifestFile))
        assertArrayEquals(
            originalHash,
            MessageDigest.getInstance("SHA-256").digest(manifestFile.readBytes())
        )
        val restored = ManifestFile.open(manifestFile).data
        assertTrue(restored.groups.flatMap { it.components }.all { it.exported == null })
        println("ADD_EXPORTED_NOEXPORT_FIXTURE_OK")
    }

    /** Real-package regression (v0.1.34): our own APK declares
     *  exported on all four components, so the add row must
     *  never appear for it — adding to any of them throws. */
    @Test
    fun addExportedToRealSelfApkRejected() {
        val apk = findSelfApk()
        assumeTrue("self APK not present (local-only regression test)", apk != null)
        val manifestFile = tempFolder.newFile("AndroidManifest.xml")
        extractManifest(apk!!, manifestFile)
        val parsed = ManifestFile.open(manifestFile)
        val all = parsed.data.groups.flatMap { it.components }
        assertEquals(4, all.size)
        assertTrue(all.all { it.exported != null })
        for (group in parsed.data.groups) {
            for (component in group.components) {
                try {
                    addManifestComponentExported(
                        manifestFile.readBytes(),
                        ManifestComponentTarget(group.type, component.name),
                        true
                    )
                    fail("add must throw for ${component.name}")
                } catch (e: ManifestStructureException) {
                    // expected
                }
            }
        }
        println("REAL_PACKAGE_ADD_EXPORTED_REJECTED_OK")
    }
}

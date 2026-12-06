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
import java.io.File
import java.io.FileInputStream
import java.security.MessageDigest
import java.util.zip.CRC32
import java.util.zip.ZipEntry
import java.util.zip.ZipFile
import java.util.zip.ZipOutputStream

class BatchRepackTest {

    @get:Rule
    val tempFolder = TemporaryFolder()

    // ---- test APK / keystore lookup (same pattern as RepackTest) ----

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

    private fun findTestKeystore(): File? {
        val prop = System.getProperty("txmanager.keystore", "")
        if (prop.isNotEmpty()) {
            val f = File(prop)
            if (f.isFile) return f
        }
        val candidates = listOf(
            File("../../tools/test-signing.keystore"),
            File("../../../tools/test-signing.keystore"),
            File(
                (System.getenv("HOME") ?: System.getProperty("user.home")) +
                    "/workspace/manager-project/repo/tools/test-signing.keystore"
            )
        )
        return candidates.firstOrNull { it.isFile }
    }

    private fun loadTestKey(): RepackSigningKey? {
        val keystore = findTestKeystore() ?: return null
        return FileInputStream(keystore).use { input ->
            loadRepackSigningKey(input, "tuxunqr".toCharArray())
        }
    }

    // ---- synthetic APK ----

    private fun storedEntry(out: ZipOutputStream, name: String, bytes: ByteArray) {
        val entry = ZipEntry(name)
        entry.method = ZipEntry.STORED
        val crc = CRC32()
        crc.update(bytes)
        entry.size = bytes.size.toLong()
        entry.compressedSize = bytes.size.toLong()
        entry.crc = crc.value
        out.putNextEntry(entry)
        out.write(bytes)
        out.closeEntry()
    }

    /** A small APK-shaped zip: one old META-INF signature, arsc +
     *  manifest entries, one DEFLATED text file, one STORED .so.
     *  When [dexBytes] is given, a classes.dex entry is added too. */
    private fun buildSyntheticApk(file: File, dexBytes: ByteArray? = null) {
        ZipOutputStream(file.outputStream()).use { out ->
            val manifestMf = ZipEntry("META-INF/MANIFEST.MF")
            out.putNextEntry(manifestMf)
            out.write("Manifest-Version: 1.0\n".toByteArray())
            out.closeEntry()
            storedEntry(out, "resources.arsc", "ORIG-ARSC-CONTENT".toByteArray())
            val manifest = ZipEntry("AndroidManifest.xml")
            out.putNextEntry(manifest)
            out.write("ORIG-MANIFEST-CONTENT".toByteArray())
            out.closeEntry()
            val text = ZipEntry("assets/hello.txt")
            out.putNextEntry(text)
            out.write("hello world".toByteArray())
            out.closeEntry()
            if (dexBytes != null) {
                storedEntry(out, "classes.dex", dexBytes)
            }
            val so = ByteArray(1000) { (it % 251).toByte() }
            storedEntry(out, "lib/arm64-v8a/libx.so", so)
        }
    }

    private fun readEntryBytes(zipFile: File, name: String): ByteArray {
        ZipFile(zipFile).use { zip ->
            val entry = zip.getEntry(name)
                ?: throw AssertionError("missing entry $name")
            return zip.getInputStream(entry).readBytes()
        }
    }

    private fun sha256(file: File): ByteArray =
        MessageDigest.getInstance("SHA-256").digest(file.readBytes())

    /** Give a synthetic APK an edited arsc working copy + journal, as
     *  the arsc editor would leave them after a save. */
    private fun editSyntheticArsc(cacheDir: File, apk: File, newContent: String) {
        val copy = resolveArscWorkingCopy(cacheDir, apk)
        copy.writeBytes(newContent.toByteArray())
        recordRepackChange(
            arscChangesFile(copy),
            RepackChange(RepackFile.ARSC, "pool:0", "app_name", "ORIG-ARSC-CONTENT", newContent)
        )
    }

    /** Give a synthetic APK an edited dex working copy + journal, as
     *  the dex editor would leave them after a save. */
    private fun editSyntheticDex(cacheDir: File, apk: File, dexBytes: ByteArray) {
        val copy = dexWorkingCopyFile(cacheDir, apk, "classes.dex")
        copy.writeBytes(dexBytes)
        recordRepackChange(
            dexChangesFile(copy),
            RepackChange(RepackFile.DEX, "classes.dex:0", "池编号 0", "old", "new")
        )
    }

    // ---- loadBatchRepackItems ----

    @Test
    fun loadItemsKeepsEachApksChangesSeparate() {
        val cacheDir = tempFolder.newFolder("cache")
        val first = tempFolder.newFile("First.apk")
        first.writeBytes(ByteArray(10))
        val second = tempFolder.newFile("Second.apk")
        second.writeBytes(ByteArray(20))
        val third = tempFolder.newFile("Third.apk")
        third.writeBytes(ByteArray(30))
        // First APK: one arsc change and one manifest change.
        val firstArsc = arscWorkingCopyFile(cacheDir, first)
        firstArsc.writeBytes(ByteArray(4))
        recordRepackChange(
            arscChangesFile(firstArsc),
            RepackChange(RepackFile.ARSC, "pool:1", "app_name", "Old", "New")
        )
        val firstManifest = manifestWorkingCopyFile(cacheDir, first)
        firstManifest.writeBytes(ByteArray(4))
        recordRepackChange(
            manifestChangesFile(firstManifest),
            RepackChange(RepackFile.MANIFEST, "pool:2", "version", "1", "2")
        )
        // Second APK: a different change on the same item key — it
        // must not merge into the first APK's list.
        val secondArsc = arscWorkingCopyFile(cacheDir, second)
        secondArsc.writeBytes(ByteArray(4))
        recordRepackChange(
            arscChangesFile(secondArsc),
            RepackChange(RepackFile.ARSC, "pool:1", "app_name", "AAA", "BBB")
        )
        // Third APK: no journal at all.
        val items = loadBatchRepackItems(cacheDir, listOf(first, second, third))
        assertEquals(3, items.size)
        assertEquals(first, items[0].apkFile)
        assertEquals(2, items[0].changes.size)
        assertEquals("New", items[0].changes.first { it.file == RepackFile.ARSC }.newValue)
        assertEquals("2", items[0].changes.first { it.file == RepackFile.MANIFEST }.newValue)
        assertEquals(1, items[1].changes.size)
        assertEquals("BBB", items[1].changes[0].newValue)
        assertTrue(items[2].changes.isEmpty())
        assertEquals(listOf(first, second, third), items.map { it.apkFile })
    }

    // ---- batchRepack over synthetic APKs ----

    @Test
    fun loadItemsIncludeDexChanges() {
        val cacheDir = tempFolder.newFolder("cache")
        val apk = tempFolder.newFile("Dex.apk")
        buildSyntheticApk(apk, dexBytes = buildDex(listOf(TestClass("Lcom/test/Foo;"))))
        editSyntheticDex(cacheDir, apk, buildDex(listOf(TestClass("Lcom/test/Bar;"))))
        val items = loadBatchRepackItems(cacheDir, listOf(apk))
        assertEquals(1, items.size)
        assertEquals(1, items[0].changes.size)
        assertEquals(RepackFile.DEX, items[0].changes[0].file)
        assertEquals("classes.dex:0", items[0].changes[0].itemKey)
    }

    @Test
    fun batchRepacksSyntheticApkWithDexChange() {
        val key = loadTestKey()
        assumeTrue("test keystore not present", key != null)
        val cacheDir = tempFolder.newFolder("cache")
        val apk = tempFolder.newFile("Dex.apk")
        buildSyntheticApk(apk, dexBytes = buildDex(listOf(TestClass("Lcom/test/Foo;"))))
        val newDexBytes = buildDex(listOf(TestClass("Lcom/test/Bar;")))
        editSyntheticDex(cacheDir, apk, newDexBytes)
        val items = loadBatchRepackItems(cacheDir, listOf(apk))
        val results = batchRepack(items, cacheDir, key!!)
        assertEquals(1, results.size)
        assertTrue(results[0].succeeded)
        assertNull(results[0].error)
        verifyRepackApk(results[0].output!!)
        assertArrayEquals(newDexBytes, readEntryBytes(results[0].output!!, "classes.dex"))
        assertArrayEquals(
            "ORIG-ARSC-CONTENT".toByteArray(),
            readEntryBytes(results[0].output!!, "resources.arsc")
        )
    }

    @Test
    fun batchSkipsUnchangedApk() {
        val key = loadTestKey()
        assumeTrue("test keystore not present", key != null)
        val cacheDir = tempFolder.newFolder("cache")
        val apk = tempFolder.newFile("Plain.apk")
        buildSyntheticApk(apk)
        val items = loadBatchRepackItems(cacheDir, listOf(apk))
        assertEquals(1, items.size)
        assertTrue(items[0].changes.isEmpty())
        val results = batchRepack(items, cacheDir, key!!)
        assertEquals(1, results.size)
        assertTrue(results[0].skipped)
        assertFalse(results[0].succeeded)
        assertNull(results[0].output)
        assertNull(results[0].error)
        assertFalse(repackOutputFile(apk).exists())
        assertFalse(repackBackupFile(apk).exists())
    }

    @Test
    fun batchRepacksTwoSyntheticApks() {
        val key = loadTestKey()
        assumeTrue("test keystore not present", key != null)
        val cacheDir = tempFolder.newFolder("cache")
        val first = tempFolder.newFile("First.apk")
        buildSyntheticApk(first)
        val second = tempFolder.newFile("Second.apk")
        buildSyntheticApk(second)
        editSyntheticArsc(cacheDir, first, "EDITED-ARSC-FIRST")
        editSyntheticArsc(cacheDir, second, "EDITED-ARSC-SECOND")
        val firstBefore = sha256(first)
        val secondBefore = sha256(second)
        val steps = ArrayList<Pair<Int, RepackStep>>()
        val finished = ArrayList<Int>()
        val items = loadBatchRepackItems(cacheDir, listOf(first, second))
        val results = batchRepack(
            items, cacheDir, key!!,
            onItemStep = { index, step -> steps.add(index to step) },
            onItemFinished = { index, _ -> finished.add(index) }
        )
        assertEquals(2, results.size)
        assertTrue(results[0].succeeded)
        assertTrue(results[1].succeeded)
        assertNull(results[0].error)
        assertNull(results[1].error)
        assertEquals(listOf(0, 1), finished)
        assertTrue(steps.any { it.first == 0 && it.second == RepackStep.BACKUP })
        assertTrue(steps.any { it.first == 1 && it.second == RepackStep.VERIFY })
        for ((apk, before, edited) in listOf(
            Triple(first, firstBefore, "EDITED-ARSC-FIRST"),
            Triple(second, secondBefore, "EDITED-ARSC-SECOND")
        )) {
            val result = results.single { it.apkFile == apk }
            val output = result.output!!
            assertTrue(output.isFile)
            verifyRepackApk(output)
            assertArrayEquals(
                edited.toByteArray(),
                readEntryBytes(output, "resources.arsc")
            )
            // The original APK is untouched, and its backup holds the
            // same bytes.
            assertArrayEquals(before, sha256(apk))
            assertArrayEquals(before, sha256(result.backup!!))
            assertArrayEquals(
                "ORIG-MANIFEST-CONTENT".toByteArray(),
                readEntryBytes(output, "AndroidManifest.xml")
            )
        }
        // Keep a copy where the shell can run apksigner over it.
        val keep = File(System.getProperty("java.io.tmpdir"), "batch-first-test.apk")
        results[0].output!!.copyTo(keep, overwrite = true)
        println("BATCH_FIRST_TEST_APK=" + keep.absolutePath)
    }

    @Test
    fun batchContinuesAfterFailure() {
        val key = loadTestKey()
        assumeTrue("test keystore not present", key != null)
        val cacheDir = tempFolder.newFolder("cache")
        val broken = tempFolder.newFile("Broken.apk")
        buildSyntheticApk(broken)
        val good = tempFolder.newFile("Good.apk")
        buildSyntheticApk(good)
        editSyntheticArsc(cacheDir, broken, "EDITED-ARSC-BROKEN")
        editSyntheticArsc(cacheDir, good, "EDITED-ARSC-GOOD")
        val items = loadBatchRepackItems(cacheDir, listOf(broken, good))
        assertEquals(2, items.size)
        assertEquals(1, items[0].changes.size)
        assertEquals(1, items[1].changes.size)
        // The first original disappears after the batch was loaded:
        // its repack fails, but the second one must still come out.
        // (The journal key is the APK's path + size + mtime, so the
        // file has to be deleted after loading, not before.)
        assertTrue(broken.delete())
        val results = batchRepack(items, cacheDir, key!!)
        assertEquals(2, results.size)
        assertFalse(results[0].succeeded)
        assertNotNull(results[0].error)
        assertNull(results[0].output)
        assertTrue(results[1].succeeded)
        assertNull(results[1].error)
        verifyRepackApk(results[1].output!!)
        assertArrayEquals(
            "EDITED-ARSC-GOOD".toByteArray(),
            readEntryBytes(results[1].output!!, "resources.arsc")
        )
    }

    // ---- batchRepack over two real APKs ----

    /** End to end (v0.1.38): change one thing in each of two real
     *  APKs — the version name in the self APK's manifest, one
     *  application meta-data value in the topmeta.apk fixture — then
     *  pack both in one batch and confirm both verify, both carry
     *  their new value, and both originals are untouched. */
    @Test
    fun batchRepacksTwoRealApks() {
        val key = loadTestKey()
        assumeTrue("test keystore not present", key != null)
        val selfApk = findSelfApk()
        assumeTrue("self APK not present (local-only regression test)", selfApk != null)
        val topmetaBytes = javaClass.classLoader
            ?.getResourceAsStream("topmeta.apk")?.readBytes()
        assumeTrue("topmeta.apk fixture not present", topmetaBytes != null)
        val cacheDir = tempFolder.newFolder("cache")
        val first = File(tempFolder.root, "self.apk")
        selfApk!!.copyTo(first, overwrite = true)
        val second = File(tempFolder.root, "topmeta.apk")
        second.writeBytes(topmetaBytes!!)
        val firstBefore = sha256(first)
        val secondBefore = sha256(second)
        // First APK: version name "0.1.37" -> "0.1" in the manifest.
        val firstCopy = resolveManifestWorkingCopy(cacheDir, first)
        val firstParsed = ManifestFile.open(firstCopy)
        val versionPoolIndex = firstParsed.data.basic.versionNamePoolIndex
        assertNotNull("version name must be a pool string", versionPoolIndex)
        val firstOld = firstParsed.data.basic.versionName
        val firstNew = "0.1"
        backupManifestFile(firstCopy)
        ManifestFile.open(firstCopy).let { open ->
            editManifestPoolString(firstCopy, open.poolStringInfo(versionPoolIndex!!), firstNew)
        }
        assertEquals(
            firstNew,
            ManifestFile.open(firstCopy).data.basic.versionName
        )
        recordRepackChange(
            manifestChangesFile(firstCopy),
            RepackChange(
                RepackFile.MANIFEST, "pool:$versionPoolIndex", "version",
                firstOld, firstNew
            )
        )
        // Second APK: application meta-data "app-hello" -> "app-hi".
        val secondCopy = resolveManifestWorkingCopy(cacheDir, second)
        val secondParsed = ManifestFile.open(secondCopy)
        val meta = secondParsed.data.applicationMetaData
            .single { it.name == "com.example.APP_STR" }
        val metaPoolIndex = meta.valuePoolIndex
        assertNotNull("meta-data value must be a pool string", metaPoolIndex)
        backupManifestFile(secondCopy)
        ManifestFile.open(secondCopy).let { open ->
            editManifestPoolString(secondCopy, open.poolStringInfo(metaPoolIndex!!), "app-hi")
        }
        assertEquals(
            "app-hi",
            ManifestFile.open(secondCopy).data.applicationMetaData
                .single { it.name == "com.example.APP_STR" }.value
        )
        recordRepackChange(
            manifestChangesFile(secondCopy),
            RepackChange(
                RepackFile.MANIFEST, "pool:$metaPoolIndex", meta.name,
                "app-hello", "app-hi"
            )
        )
        val items = loadBatchRepackItems(cacheDir, listOf(first, second))
        assertEquals(2, items.size)
        assertEquals(1, items[0].changes.size)
        assertEquals(1, items[1].changes.size)
        val results = batchRepack(items, cacheDir, key!!)
        assertEquals(2, results.size)
        assertTrue(results[0].succeeded)
        assertTrue(results[1].succeeded)
        for ((apk, before, check) in listOf(
            Triple(first, firstBefore, { manifest: ManifestData ->
                assertEquals(firstNew, manifest.basic.versionName)
            }),
            Triple(second, secondBefore, { manifest: ManifestData ->
                assertEquals(
                    "app-hi",
                    manifest.applicationMetaData
                        .single { it.name == "com.example.APP_STR" }.value
                )
            })
        )) {
            val result = results.single { it.apkFile == apk }
            val output = result.output!!
            assertTrue(output.isFile)
            verifyRepackApk(output)
            val repackedManifest = tempFolder.newFile("repacked-${apk.nameWithoutExtension}.xml")
            ZipFile(output).use { zip ->
                val entry = zip.getEntry("AndroidManifest.xml")
                assertNotNull("repacked APK has no AndroidManifest.xml", entry)
                zip.getInputStream(entry).use { input ->
                    repackedManifest.outputStream().use { out -> input.copyTo(out) }
                }
            }
            check(ManifestFile.open(repackedManifest).data)
            assertArrayEquals(before, sha256(apk))
            assertArrayEquals(before, sha256(result.backup!!))
        }
        // Keep copies where the shell can run apksigner over them.
        val keepFirst = File(System.getProperty("java.io.tmpdir"), "batch-real-first.apk")
        val keepSecond = File(System.getProperty("java.io.tmpdir"), "batch-real-second.apk")
        results[0].output!!.copyTo(keepFirst, overwrite = true)
        results[1].output!!.copyTo(keepSecond, overwrite = true)
        println("BATCH_REAL_FIRST_APK=" + keepFirst.absolutePath)
        println("BATCH_REAL_SECOND_APK=" + keepSecond.absolutePath)
    }
}

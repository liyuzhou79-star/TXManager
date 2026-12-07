package com.tuxunmanager.android

import org.junit.Assert.assertArrayEquals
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
import java.io.File
import java.io.FileInputStream
import java.security.MessageDigest
import java.util.zip.CRC32
import java.util.zip.ZipEntry
import java.util.zip.ZipFile
import java.util.zip.ZipOutputStream

class RepackTest {

    @get:Rule
    val tempFolder = TemporaryFolder()

    // ---- test APK / keystore lookup (same pattern as ArscEditorTest) ----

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

    // ---- change journal ----

    @Test
    fun journalRecordReadCollapseClear() {
        val journal = tempFolder.newFile("changes.txt")
        recordRepackChange(
            journal,
            RepackChange(RepackFile.ARSC, "pool:12", "app_name", "TX管理器", "TX管理")
        )
        // Same item edited again: old stays the first one, new takes
        // the latest.
        recordRepackChange(
            journal,
            RepackChange(RepackFile.ARSC, "pool:12", "app_name", "TX管理", "TX")
        )
        recordRepackChange(
            journal,
            RepackChange(
                RepackFile.MANIFEST, "field:targetSdk", "目标 SDK", "35", "34"
            )
        )
        // Values with characters the escaping must survive.
        recordRepackChange(
            journal,
            RepackChange(
                RepackFile.ARSC, "pool:3", "key\twith\ttabs",
                "old\nline\\one", "new\rline\\two"
            )
        )
        val changes = readRepackChanges(journal)
        assertEquals(3, changes.size)
        val arsc = changes.first { it.itemKey == "pool:12" }
        assertEquals("TX管理器", arsc.oldValue)
        assertEquals("TX", arsc.newValue)
        assertEquals("app_name", arsc.label)
        val tricky = changes.first { it.itemKey == "pool:3" }
        assertEquals("key\twith\ttabs", tricky.label)
        assertEquals("old\nline\\one", tricky.oldValue)
        assertEquals("new\rline\\two", tricky.newValue)
        clearRepackChanges(journal)
        assertTrue(readRepackChanges(journal).isEmpty())
        assertTrue(readRepackChanges(tempFolder.newFile("missing.txt")).isEmpty())
    }

    @Test
    fun hasChangesFlag() {
        val cacheDir = tempFolder.newFolder("cache")
        val apk = tempFolder.newFile("Some.apk")
        apk.writeBytes(ByteArray(10))
        assertFalse(hasRepackChanges(cacheDir, apk))
        val copy = arscWorkingCopyFile(cacheDir, apk)
        copy.writeBytes(ByteArray(4))
        recordRepackChange(
            arscChangesFile(copy),
            RepackChange(RepackFile.ARSC, "pool:0", "k", "a", "b")
        )
        assertTrue(hasRepackChanges(cacheDir, apk))
        assertNotNull(repackModifiedArsc(cacheDir, apk))
        assertEquals(null, repackModifiedManifest(cacheDir, apk))
    }

    @Test
    fun outputAndBackupNames() {
        val apk = File("/sdcard/Download/Foo.apk")
        assertEquals("Foo-repacked.apk", repackOutputFile(apk).name)
        assertEquals("Foo.apk.txorig", repackBackupFile(apk).name)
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

    /** A small APK-shaped zip: old META-INF signatures, one STORED
     *  .so, one DEFLATED text file, arsc + manifest entries. When
     *  [dexBytes] is given, a classes.dex entry is added too. */
    private fun buildSyntheticApk(file: File, dexBytes: ByteArray? = null) {
        ZipOutputStream(file.outputStream()).use { out ->
            val manifestMf = ZipEntry("META-INF/MANIFEST.MF")
            out.putNextEntry(manifestMf)
            out.write("Manifest-Version: 1.0\n".toByteArray())
            out.closeEntry()
            val sf = ZipEntry("META-INF/CERT.SF")
            out.putNextEntry(sf)
            out.write("Signature-Version: 1.0\n".toByteArray())
            out.closeEntry()
            val rsa = ZipEntry("META-INF/CERT.RSA")
            out.putNextEntry(rsa)
            out.write(ByteArray(16) { it.toByte() })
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
            val so = ByteArray(100_000) { (it % 251).toByte() }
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

    @Test
    fun rebuildDropsOldSignaturesAndReplaces() {
        val original = tempFolder.newFile("orig.apk")
        buildSyntheticApk(original)
        val arsc = tempFolder.newFile("new.arsc")
        arsc.writeBytes("NEW-ARSC!!".toByteArray())
        val manifest = tempFolder.newFile("new.xml")
        manifest.writeBytes("NEW-MANIFEST!!".toByteArray())
        val unsigned = tempFolder.newFile("unsigned.apk")
        rebuildRepackZip(original, arsc, manifest, unsigned)
        ZipFile(unsigned).use { zip ->
            val names = zip.entries().toList().map { it.name }
            assertEquals(
                listOf(
                    "resources.arsc", "AndroidManifest.xml",
                    "assets/hello.txt", "lib/arm64-v8a/libx.so"
                ),
                names
            )
            assertEquals(null, zip.getEntry("META-INF/MANIFEST.MF"))
        }
        assertArrayEquals("NEW-ARSC!!".toByteArray(), readEntryBytes(unsigned, "resources.arsc"))
        assertArrayEquals(
            "NEW-MANIFEST!!".toByteArray(),
            readEntryBytes(unsigned, "AndroidManifest.xml")
        )
        assertArrayEquals("hello world".toByteArray(), readEntryBytes(unsigned, "assets/hello.txt"))
        val so = ByteArray(100_000) { (it % 251).toByte() }
        assertArrayEquals(so, readEntryBytes(unsigned, "lib/arm64-v8a/libx.so"))
    }

    @Test
    fun repackModifiedDexFilesFindsEditedDexEntries() {
        val cacheDir = tempFolder.newFolder("cache")
        val apk = tempFolder.newFile("app.apk")
        apk.writeBytes("fake-apk".toByteArray())
        assertTrue(repackModifiedDexFiles(cacheDir, apk).isEmpty())
        assertFalse(hasRepackChanges(cacheDir, apk))
        val copy = dexWorkingCopyFile(cacheDir, apk, "classes.dex")
        copy.writeBytes("dex-bytes".toByteArray())
        recordRepackChange(
            dexChangesFile(copy),
            RepackChange(RepackFile.DEX, "classes.dex:12", "池编号 12", "old", "new")
        )
        assertTrue(hasRepackChanges(cacheDir, apk))
        assertEquals(mapOf("classes.dex" to copy), repackModifiedDexFiles(cacheDir, apk))
        // A second entry keeps its own copy and journal.
        val copy2 = dexWorkingCopyFile(cacheDir, apk, "classes2.dex")
        copy2.writeBytes("dex2-bytes".toByteArray())
        recordRepackChange(
            dexChangesFile(copy2),
            RepackChange(RepackFile.DEX, "classes2.dex:3", "池编号 3", "a", "b")
        )
        assertEquals(
            mapOf("classes.dex" to copy, "classes2.dex" to copy2),
            repackModifiedDexFiles(cacheDir, apk)
        )
    }

    @Test
    fun rebuildRepackZipSwapsDexEntries() {
        val original = tempFolder.newFile("orig.apk")
        val oldDex = buildDex(listOf(TestClass("Lcom/test/Foo;")))
        buildSyntheticApk(original, dexBytes = oldDex)
        val newDexBytes = buildDex(listOf(TestClass("Lcom/test/Bar;")))
        val newDex = tempFolder.newFile("new.dex")
        newDex.writeBytes(newDexBytes)
        val unsigned = tempFolder.newFile("unsigned.apk")
        rebuildRepackZip(original, null, null, unsigned, mapOf("classes.dex" to newDex))
        assertArrayEquals(newDexBytes, readEntryBytes(unsigned, "classes.dex"))
        assertArrayEquals(
            "ORIG-ARSC-CONTENT".toByteArray(),
            readEntryBytes(unsigned, "resources.arsc")
        )
        assertArrayEquals("hello world".toByteArray(), readEntryBytes(unsigned, "assets/hello.txt"))
    }

    @Test
    fun signAndVerifyRoundTrip() {
        val key = loadTestKey()
        assumeTrue("test keystore not present", key != null)
        val original = tempFolder.newFile("orig.apk")
        buildSyntheticApk(original)
        val arsc = tempFolder.newFile("new.arsc")
        arsc.writeBytes("NEW-ARSC!!".toByteArray())
        val manifest = tempFolder.newFile("new.xml")
        manifest.writeBytes("NEW-MANIFEST!!".toByteArray())
        val unsigned = tempFolder.newFile("unsigned.apk")
        rebuildRepackZip(original, arsc, manifest, unsigned)
        val signed = tempFolder.newFile("signed.apk")
        signRepackApk(unsigned, signed, key!!)
        // No exception means: digest recomputed and matched, RSA
        // signature verified with the certificate's public key.
        verifyRepackApk(signed)
        assertArrayEquals("NEW-ARSC!!".toByteArray(), readEntryBytes(signed, "resources.arsc"))
        assertArrayEquals(
            "NEW-MANIFEST!!".toByteArray(),
            readEntryBytes(signed, "AndroidManifest.xml")
        )
        // Keep a copy where the shell can run apksigner over it.
        val keep = File(System.getProperty("java.io.tmpdir"), "repack-test-signed.apk")
        signed.copyTo(keep, overwrite = true)
        println("REPACK_TEST_SIGNED_APK=" + keep.absolutePath)
    }

    @Test
    fun repackLeavesOriginalUntouched() {
        val key = loadTestKey()
        assumeTrue("test keystore not present", key != null)
        val original = tempFolder.newFile("orig.apk")
        buildSyntheticApk(original)
        val beforeHash = MessageDigest.getInstance("SHA-256").digest(original.readBytes())
        val arsc = tempFolder.newFile("new.arsc")
        arsc.writeBytes("NEW-ARSC!!".toByteArray())
        val output = File(tempFolder.root, "orig-repacked.apk")
        val first = repackApkWithBackup(original, arsc, null, output, key!!)
        assertTrue(first.isFile)
        assertArrayEquals(beforeHash, MessageDigest.getInstance("SHA-256").digest(original.readBytes()))
        val backup = repackBackupFile(original)
        assertTrue(backup.isFile)
        assertArrayEquals(beforeHash, MessageDigest.getInstance("SHA-256").digest(backup.readBytes()))
        // Second repack must not overwrite the first backup.
        backup.writeBytes("SENTINEL".toByteArray())
        repackApkWithBackup(original, arsc, null, output, key)
        assertEquals("SENTINEL", backup.readText())
        assertArrayEquals(beforeHash, MessageDigest.getInstance("SHA-256").digest(original.readBytes()))
    }

    // ---- zipalign (v0.1.36) ----

    @Test
    fun zipAlignPaddingValues() {
        assertEquals(0, zipAlignPadding(0))
        assertEquals(3, zipAlignPadding(1))
        assertEquals(2, zipAlignPadding(2))
        assertEquals(1, zipAlignPadding(3))
        assertEquals(0, zipAlignPadding(4))
        assertEquals(3, zipAlignPadding(5))
        assertEquals(0, zipAlignPadding(100))
        assertEquals(3, zipAlignPadding(101))
        assertEquals(0, zipAlignPadding(3434008))
        // 16KB page alignment (v0.1.37): same rule, bigger boundary.
        assertEquals(0, zipAlignPadding(0, 16384))
        assertEquals(16383, zipAlignPadding(1, 16384))
        assertEquals(1, zipAlignPadding(16383, 16384))
        assertEquals(0, zipAlignPadding(16384, 16384))
        assertEquals(16383, zipAlignPadding(16385, 16384))
        assertEquals(0, zipAlignPadding(2801664, 16384))
        assertEquals(16383, zipAlignPadding(2801665, 16384))
    }

    @Test
    fun isSoPageAlignEntryValues() {
        // Only an uncompressed .so under lib/ gets page alignment.
        assertTrue(isSoPageAlignEntry("lib/arm64-v8a/libx.so", ZipEntry.STORED))
        assertTrue(isSoPageAlignEntry("lib/x86/libc++_shared.so", ZipEntry.STORED))
        // A compressed .so is not checked by zipalign -P 16.
        assertFalse(isSoPageAlignEntry("lib/arm64-v8a/libx.so", ZipEntry.DEFLATED))
        // Not under lib/, or not a .so: 4-byte alignment only.
        assertFalse(isSoPageAlignEntry("assets/libx.so", ZipEntry.STORED))
        assertFalse(isSoPageAlignEntry("lib/arm64-v8a/libx.txt", ZipEntry.STORED))
        assertFalse(isSoPageAlignEntry("lib/arm64-v8a/libx.so.txt", ZipEntry.STORED))
        assertFalse(isSoPageAlignEntry("lib/", ZipEntry.STORED))
    }

    /** The old ZipOutputStream rebuild left STORED entries unaligned
     *  (the synthetic .so came out BAD - 1 under zipalign -c); the
     *  new hand-written rebuild must land every STORED file entry's
     *  data on a 4-byte boundary, keep DEFLATED contents intact, and
     *  keep the entry order. */
    @Test
    fun rebuildAlignsStoredEntries() {
        val original = tempFolder.newFile("orig.apk")
        buildSyntheticApk(original)
        // The pre-rebuild zip itself is unaligned: the checker must
        // say so, or the test proves nothing.
        try {
            verifyRepackAlignment(original)
            throw AssertionError("synthetic APK should be unaligned before rebuild")
        } catch (e: RepackVerifyException) {
            // Expected: at least one STORED entry is off-alignment.
        }
        val arsc = tempFolder.newFile("new.arsc")
        arsc.writeBytes("NEW-ARSC!!".toByteArray())
        val manifest = tempFolder.newFile("new.xml")
        manifest.writeBytes("NEW-MANIFEST!!".toByteArray())
        val unsigned = tempFolder.newFile("unsigned.apk")
        rebuildRepackZip(original, arsc, manifest, unsigned)
        // No exception means every STORED file entry is 4-byte
        // aligned now.
        verifyRepackAlignment(unsigned)
        val offsets = zipEntryDataOffsets(unsigned)
        assertEquals(4, offsets.size)
        for (entry in offsets) {
            if (entry.method == ZipEntry.STORED) {
                assertEquals(0L, entry.dataOffset % 4)
            }
        }
        // Contents survived the hand-written rebuild.
        assertArrayEquals("NEW-ARSC!!".toByteArray(), readEntryBytes(unsigned, "resources.arsc"))
        assertArrayEquals(
            "NEW-MANIFEST!!".toByteArray(),
            readEntryBytes(unsigned, "AndroidManifest.xml")
        )
        assertArrayEquals("hello world".toByteArray(), readEntryBytes(unsigned, "assets/hello.txt"))
        val so = ByteArray(100_000) { (it % 251).toByte() }
        assertArrayEquals(so, readEntryBytes(unsigned, "lib/arm64-v8a/libx.so"))
        // A DEFLATED entry keeps its extra field untouched (the
        // synthetic one has none) and its content intact.
        ZipFile(unsigned).use { zip ->
            assertEquals(0, (zip.getEntry("assets/hello.txt").extra ?: ByteArray(0)).size)
        }
    }

    /** Page alignment (v0.1.37): the synthetic .so sits at offset
     *  236 before the rebuild (BAD under zipalign -P 16); the
     *  hand-written rebuild must land its data on a 16 KiB boundary
     *  while every other STORED entry stays 4-byte aligned and all
     *  contents survive. */
    @Test
    fun rebuildPageAlignsSoEntries() {
        val original = tempFolder.newFile("orig.apk")
        buildSyntheticApk(original)
        // The pre-rebuild zip fails the page check: the checker must
        // say so, or the test proves nothing.
        try {
            verifyRepackPageAlignment(original)
            throw AssertionError("synthetic APK should fail the page check before rebuild")
        } catch (e: RepackVerifyException) {
            // Expected: the .so is off its 16 KiB boundary.
        }
        val unsigned = tempFolder.newFile("unsigned.apk")
        rebuildRepackZip(original, null, null, unsigned)
        // No exception means every STORED .so under lib/ is 16 KiB aligned
        // now, and the 4-byte check still passes for the rest.
        verifyRepackAlignment(unsigned)
        verifyRepackPageAlignment(unsigned)
        val offsets = zipEntryDataOffsets(unsigned)
        val so = offsets.single { it.name == "lib/arm64-v8a/libx.so" }
        assertEquals(0L, so.dataOffset % 16384)
        for (entry in offsets) {
            if (entry.method == ZipEntry.STORED && !entry.name.endsWith("/")) {
                assertEquals(0L, entry.dataOffset % 4)
            }
        }
        // Contents survived the rebuild, including the 100KB .so.
        val soBytes = ByteArray(100_000) { (it % 251).toByte() }
        assertArrayEquals(soBytes, readEntryBytes(unsigned, "lib/arm64-v8a/libx.so"))
        assertArrayEquals("hello world".toByteArray(), readEntryBytes(unsigned, "assets/hello.txt"))
        // Keep a copy where the shell can run zipalign -P 16 over it.
        val keep = File(System.getProperty("java.io.tmpdir"), "repack-page-align-test.apk")
        unsigned.copyTo(keep, overwrite = true)
        println("REPACK_PAGE_ALIGN_TEST_APK=" + keep.absolutePath)
    }

    /** Alignment is checked inside repackApk too: a full
     *  rebuild + sign + verify of the synthetic APK must pass the
     *  in-process alignment check, or repackApk throws. */
    @Test
    fun repackAlignsSyntheticApk() {
        val key = loadTestKey()
        assumeTrue("test keystore not present", key != null)
        val original = tempFolder.newFile("orig.apk")
        buildSyntheticApk(original)
        val arsc = tempFolder.newFile("new.arsc")
        arsc.writeBytes("NEW-ARSC!!".toByteArray())
        val output = File(tempFolder.root, "orig-repacked.apk")
        repackApkWithBackup(original, arsc, null, output, key!!)
        verifyRepackApk(output)
        verifyRepackAlignment(output)
        // Keep a copy where the shell can run zipalign over it.
        val keep = File(System.getProperty("java.io.tmpdir"), "repack-align-test.apk")
        output.copyTo(keep, overwrite = true)
        println("REPACK_ALIGN_TEST_APK=" + keep.absolutePath)
    }

    /** End to end (v0.1.36, page alignment added in v0.1.37):
     *  rebuild + sign the self APK with no edits and confirm the
     *  repacked APK is 4-byte aligned and its .so entries are 16 KiB
     *  page aligned, still verifies, and keeps the .so local extra
     *  (the page-alignment padding) as a prefix — while the original
     *  APK is untouched. */
    @Test
    fun repackAlignsRealApk() {
        val key = loadTestKey()
        assumeTrue("test keystore not present", key != null)
        val apk = findSelfApk()
        assumeTrue("self APK not present (local-only regression test)", apk != null)
        // The release APK is already aligned (AGP zipaligns the
        // build); the checkers must accept it, or the test proves
        // nothing about the repack step.
        verifyRepackAlignment(apk!!)
        verifyRepackPageAlignment(apk)
        val original = File(tempFolder.root, "copy.apk")
        apk.copyTo(original, overwrite = true)
        val beforeHash = MessageDigest.getInstance("SHA-256").digest(original.readBytes())
        val output = File(tempFolder.root, "copy-repacked.apk")
        // repackApk runs verifyRepackAlignment and
        // verifyRepackPageAlignment inside its VERIFY step:
        // returning at all means the repacked APK passes both.
        repackApkWithBackup(original, null, null, output, key!!)
        assertTrue(output.isFile)
        verifyRepackApk(output)
        verifyRepackAlignment(output)
        verifyRepackPageAlignment(output)
        // The .so local extra (page-alignment padding) survived the
        // rebuild as a prefix — it may have grown by up to 16383
        // zero bytes so the data lands on a 16 KiB boundary — and
        // its data is 16 KiB aligned (which implies 4-byte aligned).
        val soName = "lib/arm64-v8a/libandroidx.graphics.path.so"
        val originalExtra = readZipLocalExtras(original)[soName]
        assertNotNull("original .so must carry a local extra", originalExtra)
        val repackedExtra = readZipLocalExtras(output)[soName]
        assertNotNull("repacked .so must carry a local extra", repackedExtra)
        assertTrue(
            "repacked .so extra must keep the original extra as a prefix",
            repackedExtra!!.size >= originalExtra!!.size &&
                repackedExtra.copyOfRange(0, originalExtra.size)
                    .contentEquals(originalExtra)
        )
        val soOffset = zipEntryDataOffsets(output).single { it.name == soName }
        assertEquals(0L, soOffset.dataOffset % 16384)
        // The original APK is untouched.
        assertArrayEquals(
            beforeHash,
            MessageDigest.getInstance("SHA-256").digest(original.readBytes())
        )
        // Keep a copy where the shell can run zipalign over it.
        val keep = File(System.getProperty("java.io.tmpdir"), "repack-align-real-test.apk")
        output.copyTo(keep, overwrite = true)
        println("REPACK_ALIGN_REAL_TEST_APK=" + keep.absolutePath)
    }

    /** End to end (v0.1.37): edit one meta-data string value in the
     *  self APK's manifest working copy — to a LONGER value, so the
     *  string pool is rebuilt and the manifest grows — record the
     *  change, repack and re-sign, and confirm the repacked APK
     *  verifies, carries the new value, and still has every .so on
     *  a 16 KiB boundary. The manifest sits after lib/ in this APK's
     *  entry order, so the padding must hold regardless of what the
     *  edit did to the file sizes. */
    @Test
    fun repackPageAlignsRealApkAfterManifestEdit() {
        val key = loadTestKey()
        assumeTrue("test keystore not present", key != null)
        val apk = findSelfApk()
        assumeTrue("self APK not present (local-only regression test)", apk != null)
        val original = File(tempFolder.root, "copy.apk")
        apk!!.copyTo(original, overwrite = true)
        val beforeHash = MessageDigest.getInstance("SHA-256").digest(original.readBytes())
        val cacheDir = tempFolder.newFolder("cache")
        val workingCopy = resolveManifestWorkingCopy(cacheDir, original)
        val parsed = ManifestFile.open(workingCopy)
        val startup = parsed.data.groups.flatMap { it.components }
            .single { it.name.endsWith("InitializationProvider") }
        val meta = startup.metaData.first { it.value == "androidx.startup" }
        val poolIndex = meta.valuePoolIndex
        assertNotNull("meta-data value must be a pool string", poolIndex)
        val newValue = "androidx.startup-v2"
        backupManifestFile(workingCopy)
        ManifestFile.open(workingCopy).let { open ->
            editManifestPoolString(workingCopy, open.poolStringInfo(poolIndex!!), newValue)
        }
        assertEquals(
            newValue,
            ManifestFile.open(workingCopy).data.groups
                .flatMap { it.components }
                .single { it.name.endsWith("InitializationProvider") }
                .metaData.first { it.name == meta.name }.value
        )
        recordRepackChange(
            manifestChangesFile(workingCopy),
            RepackChange(
                RepackFile.MANIFEST, "pool:$poolIndex", meta.name,
                "androidx.startup", newValue
            )
        )
        val output = File(tempFolder.root, "copy-repacked.apk")
        repackApkWithBackup(original, null, workingCopy, output, key!!)
        assertTrue(output.isFile)
        verifyRepackApk(output)
        verifyRepackAlignment(output)
        verifyRepackPageAlignment(output)
        // Every .so in the repacked APK, on a 16 KiB boundary.
        val soOffsets = zipEntryDataOffsets(output)
            .filter { isSoPageAlignEntry(it.name, it.method) }
        assertEquals(4, soOffsets.size)
        for (so in soOffsets) {
            assertEquals(0L, so.dataOffset % 16384)
        }
        // The repacked APK's manifest carries the edited value.
        val repackedManifest = tempFolder.newFile("repacked-manifest.xml")
        ZipFile(output).use { zip ->
            val entry = zip.getEntry("AndroidManifest.xml")
            assertNotNull("repacked APK has no AndroidManifest.xml", entry)
            zip.getInputStream(entry).use { input ->
                repackedManifest.outputStream().use { out -> input.copyTo(out) }
            }
        }
        val repackedStartup = ManifestFile.open(repackedManifest).data.groups
            .flatMap { it.components }
            .single { it.name.endsWith("InitializationProvider") }
        assertTrue(repackedStartup.metaData.any { it.value == newValue })
        // The original APK is untouched.
        assertArrayEquals(
            beforeHash,
            MessageDigest.getInstance("SHA-256").digest(original.readBytes())
        )
        // Keep a copy where the shell can run zipalign -P 16 over it.
        val keep = File(System.getProperty("java.io.tmpdir"), "repack-page-align-real-test.apk")
        output.copyTo(keep, overwrite = true)
        println("REPACK_PAGE_ALIGN_REAL_TEST_APK=" + keep.absolutePath)
    }

    // ---- real APK regression (same lookup as ArscEditorTest) ----

    @Test
    fun digestMatchesStoredInRealApk() {
        val apk = findSelfApk()
        assumeTrue("self APK not present (local-only regression test)", apk != null)
        val info = parseRepackV2Block(apk!!)
        val digest = computeRepackContentDigest(
            apk,
            beforeCdLength = info.cdOffset - info.blockSize,
            cdOffset = info.cdOffset,
            eocdOffset = info.eocdOffset,
            eocdCdOffset = info.cdOffset - info.blockSize
        )
        assertArrayEquals(info.storedDigest, digest)
    }

    @Test
    fun verifyRealApkSignature() {
        val apk = findSelfApk()
        assumeTrue("self APK not present (local-only regression test)", apk != null)
        // The release APK was signed by apksigner in CI: our digest
        // recomputation and RSA check must accept it.
        verifyRepackApk(apk!!)
    }

    /** End to end (v0.1.23): edit one meta-data string value in the
     *  self APK's manifest working copy, record the change, repack
     *  and re-sign, and confirm the repacked APK verifies and
     *  carries the new value — while the original APK is untouched. */
    @Test
    fun repackAfterMetaDataEdit() {
        val key = loadTestKey()
        assumeTrue("test keystore not present", key != null)
        val apk = findSelfApk()
        assumeTrue("self APK not present (local-only regression test)", apk != null)
        // Work on a copy: the original APK must stay byte-identical.
        val original = File(tempFolder.root, "copy.apk")
        apk!!.copyTo(original, overwrite = true)
        val beforeHash = MessageDigest.getInstance("SHA-256").digest(original.readBytes())
        val cacheDir = tempFolder.newFolder("cache")
        val workingCopy = resolveManifestWorkingCopy(cacheDir, original)
        val parsed = ManifestFile.open(workingCopy)
        val startup = parsed.data.groups.flatMap { it.components }
            .single { it.name.endsWith("InitializationProvider") }
        val meta = startup.metaData.first { it.value == "androidx.startup" }
        val poolIndex = meta.valuePoolIndex
        assertNotNull("meta-data value must be a pool string", poolIndex)
        val newValue = "androidx.startu"
        backupManifestFile(workingCopy)
        ManifestFile.open(workingCopy).let { open ->
            editManifestPoolString(workingCopy, open.poolStringInfo(poolIndex!!), newValue)
        }
        assertEquals(
            newValue,
            ManifestFile.open(workingCopy).data.groups
                .flatMap { it.components }
                .single { it.name.endsWith("InitializationProvider") }
                .metaData.first { it.name == meta.name }.value
        )
        recordRepackChange(
            manifestChangesFile(workingCopy),
            RepackChange(
                RepackFile.MANIFEST, "pool:$poolIndex", meta.name,
                "androidx.startup", newValue
            )
        )
        assertTrue(
            readRepackChanges(manifestChangesFile(workingCopy)).any {
                it.itemKey == "pool:$poolIndex" && it.newValue == newValue
            }
        )
        val output = File(tempFolder.root, "copy-repacked.apk")
        repackApkWithBackup(original, null, workingCopy, output, key!!)
        assertTrue(output.isFile)
        // In-process v2 verification: digest recomputed and matched,
        // RSA signature verified with the certificate's public key.
        verifyRepackApk(output)
        // The repacked APK's manifest carries the edited value.
        val repackedManifest = tempFolder.newFile("repacked-manifest.xml")
        ZipFile(output).use { zip ->
            val entry = zip.getEntry("AndroidManifest.xml")
            assertNotNull("repacked APK has no AndroidManifest.xml", entry)
            zip.getInputStream(entry).use { input ->
                repackedManifest.outputStream().use { out -> input.copyTo(out) }
            }
        }
        val repackedStartup = ManifestFile.open(repackedManifest).data.groups
            .flatMap { it.components }
            .single { it.name.endsWith("InitializationProvider") }
        assertTrue(repackedStartup.metaData.any { it.value == newValue })
        // The original APK and its backup are untouched.
        assertArrayEquals(
            beforeHash,
            MessageDigest.getInstance("SHA-256").digest(original.readBytes())
        )
        val backup = repackBackupFile(original)
        assertTrue(backup.isFile)
        assertArrayEquals(
            beforeHash,
            MessageDigest.getInstance("SHA-256").digest(backup.readBytes())
        )
        // Keep a copy where the shell can run apksigner over it.
        val keep = File(System.getProperty("java.io.tmpdir"), "repack-meta-test.apk")
        output.copyTo(keep, overwrite = true)
        println("REPACK_META_TEST_APK=" + keep.absolutePath)
    }

    /** End to end (v0.1.28): edit one top-level meta-data string
     *  value in the topmeta.apk fixture's manifest working copy,
     *  record the change, repack and re-sign, and confirm the
     *  repacked APK verifies and carries the new value — while the
     *  original fixture is untouched. */
    @Test
    fun repackAfterTopMetaDataEdit() {
        val key = loadTestKey()
        assumeTrue("test keystore not present", key != null)
        val bytes = javaClass.classLoader
            ?.getResourceAsStream("topmeta.apk")?.readBytes()
        assumeTrue("topmeta.apk fixture not present", bytes != null)
        val original = File(tempFolder.root, "topmeta.apk")
        original.writeBytes(bytes!!)
        val beforeHash = MessageDigest.getInstance("SHA-256").digest(original.readBytes())
        val cacheDir = tempFolder.newFolder("cache")
        val workingCopy = resolveManifestWorkingCopy(cacheDir, original)
        val parsed = ManifestFile.open(workingCopy)
        val meta = parsed.data.applicationMetaData
            .single { it.name == "com.example.APP_STR" }
        val poolIndex = meta.valuePoolIndex
        assertNotNull("meta-data value must be a pool string", poolIndex)
        val newValue = "app-hi"
        backupManifestFile(workingCopy)
        ManifestFile.open(workingCopy).let { open ->
            editManifestPoolString(workingCopy, open.poolStringInfo(poolIndex!!), newValue)
        }
        assertEquals(
            newValue,
            ManifestFile.open(workingCopy).data.applicationMetaData
                .single { it.name == "com.example.APP_STR" }.value
        )
        // The manifest layer's entry with the same kind of value
        // is untouched: the edit stayed in its own layer.
        assertEquals(
            "top-hello",
            ManifestFile.open(workingCopy).data.manifestMetaData
                .single { it.name == "com.example.MANIFEST_STR" }.value
        )
        recordRepackChange(
            manifestChangesFile(workingCopy),
            RepackChange(
                RepackFile.MANIFEST, "pool:$poolIndex", meta.name,
                "app-hello", newValue
            )
        )
        assertTrue(
            readRepackChanges(manifestChangesFile(workingCopy)).any {
                it.itemKey == "pool:$poolIndex" && it.newValue == newValue
            }
        )
        val output = File(tempFolder.root, "topmeta-repacked.apk")
        repackApkWithBackup(original, null, workingCopy, output, key!!)
        assertTrue(output.isFile)
        // In-process v2 verification: digest recomputed and matched,
        // RSA signature verified with the certificate's public key.
        verifyRepackApk(output)
        // The repacked APK's manifest carries the edited value.
        val repackedManifest = tempFolder.newFile("repacked-manifest.xml")
        ZipFile(output).use { zip ->
            val entry = zip.getEntry("AndroidManifest.xml")
            assertNotNull("repacked APK has no AndroidManifest.xml", entry)
            zip.getInputStream(entry).use { input ->
                repackedManifest.outputStream().use { out -> input.copyTo(out) }
            }
        }
        val repacked = ManifestFile.open(repackedManifest).data
        assertEquals(
            newValue,
            repacked.applicationMetaData
                .single { it.name == "com.example.APP_STR" }.value
        )
        assertEquals(
            "top-hello",
            repacked.manifestMetaData
                .single { it.name == "com.example.MANIFEST_STR" }.value
        )
        // The original fixture is untouched.
        assertArrayEquals(
            beforeHash,
            MessageDigest.getInstance("SHA-256").digest(original.readBytes())
        )
        val backup = repackBackupFile(original)
        assertTrue(backup.isFile)
        assertArrayEquals(
            beforeHash,
            MessageDigest.getInstance("SHA-256").digest(backup.readBytes())
        )
        // Keep a copy where the shell can run apksigner over it.
        val keep = File(System.getProperty("java.io.tmpdir"), "repack-topmeta-test.apk")
        output.copyTo(keep, overwrite = true)
        println("REPACK_TOPMETA_TEST_APK=" + keep.absolutePath)
    }

    /** End to end (v0.1.24): add an action to MainActivity's first
     *  intent-filter in the self APK's manifest working copy, record
     *  the change, repack and re-sign, and confirm the repacked APK
     *  verifies and carries the new action — while the original APK
     *  is untouched. */
    @Test
    fun repackAfterIntentFilterEdit() {
        val key = loadTestKey()
        assumeTrue("test keystore not present", key != null)
        val apk = findSelfApk()
        assumeTrue("self APK not present (local-only regression test)", apk != null)
        val original = File(tempFolder.root, "copy.apk")
        apk!!.copyTo(original, overwrite = true)
        val beforeHash = MessageDigest.getInstance("SHA-256").digest(original.readBytes())
        val cacheDir = tempFolder.newFolder("cache")
        val workingCopy = resolveManifestWorkingCopy(cacheDir, original)
        val parsed = ManifestFile.open(workingCopy)
        val group = parsed.data.groups.single {
            it.components.any { c -> c.name.endsWith("MainActivity") }
        }
        val activity = group.components.single { it.name.endsWith("MainActivity") }
        val target = ManifestFilterTarget(group.type, activity.name, 0)
        val newAction = "android.intent.action.VIEW"
        assertFalse(
            activity.intentFilters[0].actions.contains(newAction)
        )
        backupManifestFile(workingCopy)
        editManifestFilter(workingCopy, target, ManifestFilterOp.AddAction(newAction))
        assertTrue(
            ManifestFile.open(workingCopy).data.groups
                .flatMap { it.components }
                .single { it.name.endsWith("MainActivity") }
                .intentFilters[0].actions.contains(newAction)
        )
        recordRepackChange(
            manifestChangesFile(workingCopy),
            RepackChange(
                RepackFile.MANIFEST,
                "intentFilter:${activity.name}:0:action:$newAction",
                "MainActivity · intent-filter 1 · action",
                "(none)", newAction
            )
        )
        assertTrue(
            readRepackChanges(manifestChangesFile(workingCopy)).any {
                it.itemKey == "intentFilter:${activity.name}:0:action:$newAction" &&
                    it.newValue == newAction
            }
        )
        val output = File(tempFolder.root, "copy-repacked.apk")
        repackApkWithBackup(original, null, workingCopy, output, key!!)
        assertTrue(output.isFile)
        verifyRepackApk(output)
        val repackedManifest = tempFolder.newFile("repacked-manifest.xml")
        ZipFile(output).use { zip ->
            val entry = zip.getEntry("AndroidManifest.xml")
            assertNotNull("repacked APK has no AndroidManifest.xml", entry)
            zip.getInputStream(entry).use { input ->
                repackedManifest.outputStream().use { out -> input.copyTo(out) }
            }
        }
        assertTrue(
            ManifestFile.open(repackedManifest).data.groups
                .flatMap { it.components }
                .single { it.name.endsWith("MainActivity") }
                .intentFilters[0].actions.contains(newAction)
        )
        assertArrayEquals(
            beforeHash,
            MessageDigest.getInstance("SHA-256").digest(original.readBytes())
        )
        val keep = File(System.getProperty("java.io.tmpdir"), "repack-filter-test.apk")
        output.copyTo(keep, overwrite = true)
        println("REPACK_FILTER_TEST_APK=" + keep.absolutePath)
    }

    /** End to end (v0.1.25): add a whole new empty intent-filter to
     *  FileProvider (which has none), add a VIEW action into it,
     *  record the change, repack and re-sign, and confirm the
     *  repacked APK verifies and carries the new filter — while the
     *  original APK is untouched. */
    @Test
    fun repackAfterAddFilter() {
        val key = loadTestKey()
        assumeTrue("test keystore not present", key != null)
        val apk = findSelfApk()
        assumeTrue("self APK not present (local-only regression test)", apk != null)
        val original = File(tempFolder.root, "copy.apk")
        apk!!.copyTo(original, overwrite = true)
        val beforeHash = MessageDigest.getInstance("SHA-256").digest(original.readBytes())
        val cacheDir = tempFolder.newFolder("cache")
        val workingCopy = resolveManifestWorkingCopy(cacheDir, original)
        val parsed = ManifestFile.open(workingCopy)
        val group = parsed.data.groups.single {
            it.components.any { c -> c.name == "androidx.core.content.FileProvider" }
        }
        val provider = group.components.single {
            it.name == "androidx.core.content.FileProvider"
        }
        assertTrue(provider.intentFilters.isEmpty())
        backupManifestFile(workingCopy)
        editManifestAddFilter(
            workingCopy,
            ManifestComponentTarget(group.type, provider.name)
        )
        val newAction = "android.intent.action.VIEW"
        editManifestFilter(
            workingCopy,
            ManifestFilterTarget(group.type, provider.name, 0),
            ManifestFilterOp.AddAction(newAction)
        )
        assertTrue(
            ManifestFile.open(workingCopy).data.groups
                .flatMap { it.components }
                .single { it.name == "androidx.core.content.FileProvider" }
                .intentFilters[0].actions.contains(newAction)
        )
        recordRepackChange(
            manifestChangesFile(workingCopy),
            RepackChange(
                RepackFile.MANIFEST,
                "intentFilter:${provider.name}:0:intent-filter",
                "FileProvider · intent-filter",
                "(none)", "intent-filter"
            )
        )
        assertTrue(
            readRepackChanges(manifestChangesFile(workingCopy)).any {
                it.itemKey == "intentFilter:${provider.name}:0:intent-filter"
            }
        )
        val output = File(tempFolder.root, "copy-repacked.apk")
        repackApkWithBackup(original, null, workingCopy, output, key!!)
        assertTrue(output.isFile)
        verifyRepackApk(output)
        val repackedManifest = tempFolder.newFile("repacked-manifest.xml")
        ZipFile(output).use { zip ->
            val entry = zip.getEntry("AndroidManifest.xml")
            assertNotNull("repacked APK has no AndroidManifest.xml", entry)
            zip.getInputStream(entry).use { input ->
                repackedManifest.outputStream().use { out -> input.copyTo(out) }
            }
        }
        assertTrue(
            ManifestFile.open(repackedManifest).data.groups
                .flatMap { it.components }
                .single { it.name == "androidx.core.content.FileProvider" }
                .intentFilters[0].actions.contains(newAction)
        )
        assertArrayEquals(
            beforeHash,
            MessageDigest.getInstance("SHA-256").digest(original.readBytes())
        )
        val keep = File(System.getProperty("java.io.tmpdir"), "repack-add-filter-test.apk")
        output.copyTo(keep, overwrite = true)
        println("REPACK_ADD_FILTER_TEST_APK=" + keep.absolutePath)
    }

    /** End to end (v0.1.26): add a whole new empty intent-filter to
     *  FileProvider, add a VIEW action into it, then delete the
     *  whole filter again — record the delete, repack and re-sign,
     *  and confirm the repacked APK verifies and carries no filter
     *  on FileProvider (5 filters in total, as before) — while the
     *  original APK is untouched. */
    @Test
    fun repackAfterDeleteFilter() {
        val key = loadTestKey()
        assumeTrue("test keystore not present", key != null)
        val apk = findSelfApk()
        assumeTrue("self APK not present (local-only regression test)", apk != null)
        val original = File(tempFolder.root, "copy.apk")
        apk!!.copyTo(original, overwrite = true)
        val beforeHash = MessageDigest.getInstance("SHA-256").digest(original.readBytes())
        val cacheDir = tempFolder.newFolder("cache")
        val workingCopy = resolveManifestWorkingCopy(cacheDir, original)
        val parsed = ManifestFile.open(workingCopy)
        val group = parsed.data.groups.single {
            it.components.any { c -> c.name == "androidx.core.content.FileProvider" }
        }
        val provider = group.components.single {
            it.name == "androidx.core.content.FileProvider"
        }
        assertTrue(provider.intentFilters.isEmpty())
        backupManifestFile(workingCopy)
        editManifestAddFilter(
            workingCopy,
            ManifestComponentTarget(group.type, provider.name)
        )
        val newAction = "android.intent.action.VIEW"
        editManifestFilter(
            workingCopy,
            ManifestFilterTarget(group.type, provider.name, 0),
            ManifestFilterOp.AddAction(newAction)
        )
        assertTrue(
            ManifestFile.open(workingCopy).data.groups
                .flatMap { it.components }
                .single { it.name == "androidx.core.content.FileProvider" }
                .intentFilters[0].actions.contains(newAction)
        )
        editManifestDeleteFilter(
            workingCopy,
            ManifestFilterTarget(group.type, provider.name, 0)
        )
        assertTrue(
            ManifestFile.open(workingCopy).data.groups
                .flatMap { it.components }
                .single { it.name == "androidx.core.content.FileProvider" }
                .intentFilters.isEmpty()
        )
        recordRepackChange(
            manifestChangesFile(workingCopy),
            RepackChange(
                RepackFile.MANIFEST,
                "intentFilter:${provider.name}:0:intent-filter",
                "FileProvider · intent-filter",
                "intent-filter", "(deleted)"
            )
        )
        assertTrue(
            readRepackChanges(manifestChangesFile(workingCopy)).any {
                it.itemKey == "intentFilter:${provider.name}:0:intent-filter"
            }
        )
        val output = File(tempFolder.root, "copy-repacked.apk")
        repackApkWithBackup(original, null, workingCopy, output, key!!)
        assertTrue(output.isFile)
        verifyRepackApk(output)
        val repackedManifest = tempFolder.newFile("repacked-manifest.xml")
        ZipFile(output).use { zip ->
            val entry = zip.getEntry("AndroidManifest.xml")
            assertNotNull("repacked APK has no AndroidManifest.xml", entry)
            zip.getInputStream(entry).use { input ->
                repackedManifest.outputStream().use { out -> input.copyTo(out) }
            }
        }
        val repacked = ManifestFile.open(repackedManifest)
        assertTrue(
            repacked.data.groups
                .flatMap { it.components }
                .single { it.name == "androidx.core.content.FileProvider" }
                .intentFilters.isEmpty()
        )
        assertEquals(
            5,
            repacked.data.groups
                .flatMap { it.components }
                .sumOf { it.intentFilters.size }
        )
        assertArrayEquals(
            beforeHash,
            MessageDigest.getInstance("SHA-256").digest(original.readBytes())
        )
        val keep = File(System.getProperty("java.io.tmpdir"), "repack-delete-filter-test.apk")
        output.copyTo(keep, overwrite = true)
        println("REPACK_DELETE_FILTER_TEST_APK=" + keep.absolutePath)
    }

    /** End to end (v0.1.31): delete ProfileInstallReceiver — four
     *  intent-filters go with it — in the self APK's manifest
     *  working copy, record the change, repack and re-sign, and
     *  confirm the repacked APK verifies and no longer carries the
     *  receiver, while the other components are intact and the
     *  original APK is untouched. */
    @Test
    fun repackAfterDeleteComponent() {
        val key = loadTestKey()
        assumeTrue("test keystore not present", key != null)
        val apk = findSelfApk()
        assumeTrue("self APK not present (local-only regression test)", apk != null)
        val original = File(tempFolder.root, "copy.apk")
        apk!!.copyTo(original, overwrite = true)
        val beforeHash = MessageDigest.getInstance("SHA-256").digest(original.readBytes())
        val cacheDir = tempFolder.newFolder("cache")
        val workingCopy = resolveManifestWorkingCopy(cacheDir, original)
        val parsed = ManifestFile.open(workingCopy)
        val receiverName = "androidx.profileinstaller.ProfileInstallReceiver"
        val group = parsed.data.groups.single {
            it.components.any { c -> c.name == receiverName }
        }
        val receiver = group.components.single { it.name == receiverName }
        assertEquals(4, receiver.intentFilters.size)
        backupManifestFile(workingCopy)
        editManifestDeleteComponent(
            workingCopy,
            ManifestComponentTarget(group.type, receiverName)
        )
        val afterDelete = ManifestFile.open(workingCopy)
        assertTrue(
            afterDelete.data.groups.flatMap { it.components }
                .none { it.name == receiverName }
        )
        assertEquals(
            1,
            afterDelete.data.groups.flatMap { it.components }
                .single { it.name.endsWith("MainActivity") }
                .intentFilters.size
        )
        recordRepackChange(
            manifestChangesFile(workingCopy),
            RepackChange(
                RepackFile.MANIFEST,
                "component:$receiverName",
                "ProfileInstallReceiver",
                receiverName, "(deleted)"
            )
        )
        assertTrue(
            readRepackChanges(manifestChangesFile(workingCopy)).any {
                it.itemKey == "component:$receiverName"
            }
        )
        val output = File(tempFolder.root, "copy-repacked.apk")
        repackApkWithBackup(original, null, workingCopy, output, key!!)
        assertTrue(output.isFile)
        verifyRepackApk(output)
        val repackedManifest = tempFolder.newFile("repacked-manifest.xml")
        ZipFile(output).use { zip ->
            val entry = zip.getEntry("AndroidManifest.xml")
            assertNotNull("repacked APK has no AndroidManifest.xml", entry)
            zip.getInputStream(entry).use { input ->
                repackedManifest.outputStream().use { out -> input.copyTo(out) }
            }
        }
        val repacked = ManifestFile.open(repackedManifest)
        assertTrue(
            repacked.data.groups.flatMap { it.components }
                .none { it.name == receiverName }
        )
        assertEquals(
            1,
            repacked.data.groups
                .flatMap { it.components }
                .sumOf { it.intentFilters.size }
        )
        assertEquals(
            4,
            repacked.data.groups
                .flatMap { it.components }
                .sumOf { it.metaData.size }
        )
        assertArrayEquals(
            beforeHash,
            MessageDigest.getInstance("SHA-256").digest(original.readBytes())
        )
        val keep = File(System.getProperty("java.io.tmpdir"), "repack-delete-component-test.apk")
        output.copyTo(keep, overwrite = true)
        println("REPACK_DELETE_COMPONENT_TEST_APK=" + keep.absolutePath)
    }

    /** End to end (v0.1.32): add one Service to the self APK's
     *  manifest working copy (the self APK has no Service group,
     *  so the group is new), record the change, repack and
     *  re-sign, and confirm the repacked APK verifies and carries
     *  the new service — while the original APK is untouched. */
    @Test
    fun repackAfterAddComponent() {
        val key = loadTestKey()
        assumeTrue("test keystore not present", key != null)
        val apk = findSelfApk()
        assumeTrue("self APK not present (local-only regression test)", apk != null)
        val original = File(tempFolder.root, "copy.apk")
        apk!!.copyTo(original, overwrite = true)
        val beforeHash = MessageDigest.getInstance("SHA-256").digest(original.readBytes())
        val cacheDir = tempFolder.newFolder("cache")
        val workingCopy = resolveManifestWorkingCopy(cacheDir, original)
        val parsed = ManifestFile.open(workingCopy)
        assertNull(parsed.data.groups.find { it.type == "Service" })
        backupManifestFile(workingCopy)
        editManifestAddComponent(
            workingCopy, "service", "com.example.TestService", true
        )
        val afterAdd = ManifestFile.open(workingCopy)
        val service = afterAdd.data.groups.single { it.type == "Service" }
            .components.single()
        assertEquals("com.example.TestService", service.name)
        assertTrue(service.isEditable)
        recordRepackChange(
            manifestChangesFile(workingCopy),
            RepackChange(
                RepackFile.MANIFEST,
                "component:com.example.TestService",
                "TestService",
                "(none)", "com.example.TestService"
            )
        )
        assertTrue(
            readRepackChanges(manifestChangesFile(workingCopy)).any {
                it.itemKey == "component:com.example.TestService"
            }
        )
        val output = File(tempFolder.root, "copy-repacked.apk")
        repackApkWithBackup(original, null, workingCopy, output, key!!)
        assertTrue(output.isFile)
        verifyRepackApk(output)
        val repackedManifest = tempFolder.newFile("repacked-manifest.xml")
        ZipFile(output).use { zip ->
            val entry = zip.getEntry("AndroidManifest.xml")
            assertNotNull("repacked APK has no AndroidManifest.xml", entry)
            zip.getInputStream(entry).use { input ->
                repackedManifest.outputStream().use { out -> input.copyTo(out) }
            }
        }
        val repacked = ManifestFile.open(repackedManifest)
        val repackedService = repacked.data.groups
            .single { it.type == "Service" }.components.single()
        assertEquals("com.example.TestService", repackedService.name)
        assertEquals(
            1,
            repacked.data.groups
                .flatMap { it.components }
                .single { it.name.endsWith("MainActivity") }
                .intentFilters.size
        )
        assertEquals(
            5,
            repacked.data.groups
                .flatMap { it.components }
                .sumOf { it.intentFilters.size }
        )
        assertEquals(
            4,
            repacked.data.groups
                .flatMap { it.components }
                .sumOf { it.metaData.size }
        )
        assertArrayEquals(
            beforeHash,
            MessageDigest.getInstance("SHA-256").digest(original.readBytes())
        )
        val keep = File(System.getProperty("java.io.tmpdir"), "repack-add-component-test.apk")
        output.copyTo(keep, overwrite = true)
        println("REPACK_ADD_COMPONENT_TEST_APK=" + keep.absolutePath)
    }

    /** End to end (v0.1.33): flip MainActivity's exported switch
     *  true -> false in the self APK's manifest working copy,
     *  record the change with the componentExported key, repack
     *  and re-sign, and confirm the repacked APK verifies and
     *  carries exported=false — while the original APK is
     *  untouched. */
    @Test
    fun repackAfterExportedFlip() {
        val key = loadTestKey()
        assumeTrue("test keystore not present", key != null)
        val apk = findSelfApk()
        assumeTrue("self APK not present (local-only regression test)", apk != null)
        val original = File(tempFolder.root, "copy.apk")
        apk!!.copyTo(original, overwrite = true)
        val beforeHash = MessageDigest.getInstance("SHA-256").digest(original.readBytes())
        val cacheDir = tempFolder.newFolder("cache")
        val workingCopy = resolveManifestWorkingCopy(cacheDir, original)
        val parsed = ManifestFile.open(workingCopy)
        val mainActivity = parsed.data.groups
            .flatMap { it.components }
            .single { it.name.endsWith("MainActivity") }
        assertEquals(true, mainActivity.exported)
        assertNotNull(mainActivity.exportedDataPos)
        backupManifestFile(workingCopy)
        editManifestTypedInt(
            workingCopy, mainActivity.exportedDataPos!!, 0
        ) {
            exportedOfComponent(it, "com.tuxunmanager.android.MainActivity") == false
        }
        assertEquals(
            false,
            exportedOfComponent(
                ManifestFile.open(workingCopy).data,
                "com.tuxunmanager.android.MainActivity"
            )
        )
        recordRepackChange(
            manifestChangesFile(workingCopy),
            RepackChange(
                RepackFile.MANIFEST,
                "componentExported:com.tuxunmanager.android.MainActivity",
                "MainActivity · Exported",
                "Yes", "No"
            )
        )
        assertTrue(
            readRepackChanges(manifestChangesFile(workingCopy)).any {
                it.itemKey == "componentExported:com.tuxunmanager.android.MainActivity"
            }
        )
        val output = File(tempFolder.root, "copy-repacked.apk")
        repackApkWithBackup(original, null, workingCopy, output, key!!)
        assertTrue(output.isFile)
        verifyRepackApk(output)
        val repackedManifest = tempFolder.newFile("repacked-manifest.xml")
        ZipFile(output).use { zip ->
            val entry = zip.getEntry("AndroidManifest.xml")
            assertNotNull("repacked APK has no AndroidManifest.xml", entry)
            zip.getInputStream(entry).use { input ->
                repackedManifest.outputStream().use { out -> input.copyTo(out) }
            }
        }
        val repacked = ManifestFile.open(repackedManifest)
        assertEquals(
            false,
            exportedOfComponent(
                repacked.data, "com.tuxunmanager.android.MainActivity"
            )
        )
        // The other three components are untouched.
        assertEquals(
            false,
            exportedOfComponent(repacked.data, "androidx.core.content.FileProvider")
        )
        assertEquals(
            true,
            exportedOfComponent(
                repacked.data, "androidx.profileinstaller.ProfileInstallReceiver"
            )
        )
        assertArrayEquals(
            beforeHash,
            MessageDigest.getInstance("SHA-256").digest(original.readBytes())
        )
        val keep = File(System.getProperty("java.io.tmpdir"), "repack-exported-flip-test.apk")
        output.copyTo(keep, overwrite = true)
        println("REPACK_EXPORTED_FLIP_TEST_APK=" + keep.absolutePath)
    }

    /** End to end (v0.1.29): delete one top-level meta-data entry
     *  in the topmeta.apk fixture's manifest working copy, record
     *  the change, repack and re-sign, and confirm the repacked
     *  APK verifies and no longer carries the entry — while the
     *  original fixture is untouched. */
    @Test
    fun repackAfterMetaDataDelete() {
        val key = loadTestKey()
        assumeTrue("test keystore not present", key != null)
        val bytes = javaClass.classLoader
            ?.getResourceAsStream("topmeta.apk")?.readBytes()
        assumeTrue("topmeta.apk fixture not present", bytes != null)
        val original = File(tempFolder.root, "topmeta.apk")
        original.writeBytes(bytes!!)
        val beforeHash = MessageDigest.getInstance("SHA-256").digest(original.readBytes())
        val cacheDir = tempFolder.newFolder("cache")
        val workingCopy = resolveManifestWorkingCopy(cacheDir, original)
        val parsed = ManifestFile.open(workingCopy)
        assertEquals(3, parsed.data.applicationMetaData.size)
        backupManifestFile(workingCopy)
        editManifestDeleteMetaData(
            workingCopy, ManifestMetaDataTarget("application", index = 0)
        )
        val edited = ManifestFile.open(workingCopy).data
        assertEquals(2, edited.applicationMetaData.size)
        assertFalse(
            edited.applicationMetaData.any { it.name == "com.example.APP_STR" }
        )
        // The manifest layer is untouched: the delete stayed in
        // its own layer.
        assertEquals(4, edited.manifestMetaData.size)
        recordRepackChange(
            manifestChangesFile(workingCopy),
            RepackChange(
                RepackFile.MANIFEST, "metaData:application:com.example.APP_STR",
                "com.example.APP_STR", "app-hello", "(deleted)"
            )
        )
        assertTrue(
            readRepackChanges(manifestChangesFile(workingCopy)).any {
                it.itemKey == "metaData:application:com.example.APP_STR" &&
                    it.newValue == "(deleted)"
            }
        )
        val output = File(tempFolder.root, "topmeta-repacked.apk")
        repackApkWithBackup(original, null, workingCopy, output, key!!)
        assertTrue(output.isFile)
        // In-process v2 verification: digest recomputed and matched,
        // RSA signature verified with the certificate's public key.
        verifyRepackApk(output)
        // The repacked APK's manifest no longer carries the entry.
        val repackedManifest = tempFolder.newFile("repacked-manifest.xml")
        ZipFile(output).use { zip ->
            val entry = zip.getEntry("AndroidManifest.xml")
            assertNotNull("repacked APK has no AndroidManifest.xml", entry)
            zip.getInputStream(entry).use { input ->
                repackedManifest.outputStream().use { out -> input.copyTo(out) }
            }
        }
        val repacked = ManifestFile.open(repackedManifest).data
        assertEquals(2, repacked.applicationMetaData.size)
        assertFalse(
            repacked.applicationMetaData.any { it.name == "com.example.APP_STR" }
        )
        assertEquals(4, repacked.manifestMetaData.size)
        // The original fixture is untouched.
        assertArrayEquals(
            beforeHash,
            MessageDigest.getInstance("SHA-256").digest(original.readBytes())
        )
        // Keep a copy where the shell can run apksigner over it.
        val keep = File(System.getProperty("java.io.tmpdir"), "repack-meta-delete-test.apk")
        output.copyTo(keep, overwrite = true)
        println("REPACK_META_DELETE_TEST_APK=" + keep.absolutePath)
    }

    /** End to end (v0.1.69): move one meta-data entry down on
     *  each top layer in the topmeta.apk fixture's manifest
     *  working copy, record the changes, repack and re-sign, and
     *  confirm the repacked APK verifies and carries the moved
     *  order on both layers — while the original fixture is
     *  untouched. */
    @Test
    fun repackAfterTopMetaDataMove() {
        val key = loadTestKey()
        assumeTrue("test keystore not present", key != null)
        val bytes = javaClass.classLoader
            ?.getResourceAsStream("topmeta.apk")?.readBytes()
        assumeTrue("topmeta.apk fixture not present", bytes != null)
        val original = File(tempFolder.root, "topmeta.apk")
        original.writeBytes(bytes!!)
        val beforeHash = MessageDigest.getInstance("SHA-256").digest(original.readBytes())
        val cacheDir = tempFolder.newFolder("cache")
        val workingCopy = resolveManifestWorkingCopy(cacheDir, original)
        val parsed = ManifestFile.open(workingCopy)
        assertEquals(3, parsed.data.applicationMetaData.size)
        assertEquals(4, parsed.data.manifestMetaData.size)
        backupManifestFile(workingCopy)
        editManifestMoveMetaData(
            workingCopy, ManifestMetaDataTarget("application", index = 0), 0, false
        )
        editManifestMoveMetaData(
            workingCopy, ManifestMetaDataTarget("manifest", index = 0), 0, false
        )
        val edited = ManifestFile.open(workingCopy).data
        assertEquals(
            listOf(
                "com.example.APP_INT",
                "com.example.APP_STR",
                "com.example.APP_BOOL"
            ),
            edited.applicationMetaData.map { it.name }
        )
        assertEquals(
            listOf(
                "com.example.MANIFEST_INT",
                "com.example.MANIFEST_STR",
                "com.example.MANIFEST_BOOL",
                "com.example.MANIFEST_REF"
            ),
            edited.manifestMetaData.map { it.name }
        )
        recordRepackChange(
            manifestChangesFile(workingCopy),
            RepackChange(
                RepackFile.MANIFEST, "metaData:application:com.example.APP_STR",
                "com.example.APP_STR", "第 1 个", "第 2 个"
            )
        )
        recordRepackChange(
            manifestChangesFile(workingCopy),
            RepackChange(
                RepackFile.MANIFEST, "metaData:manifest:com.example.MANIFEST_STR",
                "com.example.MANIFEST_STR", "第 1 个", "第 2 个"
            )
        )
        assertTrue(
            readRepackChanges(manifestChangesFile(workingCopy)).any {
                it.itemKey == "metaData:application:com.example.APP_STR"
            }
        )
        assertTrue(
            readRepackChanges(manifestChangesFile(workingCopy)).any {
                it.itemKey == "metaData:manifest:com.example.MANIFEST_STR"
            }
        )
        val output = File(tempFolder.root, "topmeta-repacked.apk")
        repackApkWithBackup(original, null, workingCopy, output, key!!)
        assertTrue(output.isFile)
        // In-process v2 verification: digest recomputed and matched,
        // RSA signature verified with the certificate's public key.
        verifyRepackApk(output)
        // The repacked APK's manifest carries the moved order on
        // both layers.
        val repackedManifest = tempFolder.newFile("repacked-manifest.xml")
        ZipFile(output).use { zip ->
            val entry = zip.getEntry("AndroidManifest.xml")
            assertNotNull("repacked APK has no AndroidManifest.xml", entry)
            zip.getInputStream(entry).use { input ->
                repackedManifest.outputStream().use { out -> input.copyTo(out) }
            }
        }
        val repacked = ManifestFile.open(repackedManifest).data
        assertEquals(
            listOf(
                "com.example.APP_INT",
                "com.example.APP_STR",
                "com.example.APP_BOOL"
            ),
            repacked.applicationMetaData.map { it.name }
        )
        assertEquals(
            listOf(
                "com.example.MANIFEST_INT",
                "com.example.MANIFEST_STR",
                "com.example.MANIFEST_BOOL",
                "com.example.MANIFEST_REF"
            ),
            repacked.manifestMetaData.map { it.name }
        )
        // The original fixture is untouched.
        assertArrayEquals(
            beforeHash,
            MessageDigest.getInstance("SHA-256").digest(original.readBytes())
        )
        // Keep a copy where the shell can run apksigner over it.
        val keep = File(System.getProperty("java.io.tmpdir"), "repack-topmeta-move-test.apk")
        output.copyTo(keep, overwrite = true)
        println("REPACK_TOP_META_MOVE_TEST_APK=" + keep.absolutePath)
    }

    /** End to end (v0.1.30): add one meta-data entry to the
     *  application layer in the topmeta.apk fixture's manifest
     *  working copy, record the change, repack and re-sign, and
     *  confirm the repacked APK verifies and carries the new entry
     *  — while the original fixture is untouched. */
    @Test
    fun repackAfterMetaDataAdd() {
        val key = loadTestKey()
        assumeTrue("test keystore not present", key != null)
        val bytes = javaClass.classLoader
            ?.getResourceAsStream("topmeta.apk")?.readBytes()
        assumeTrue("topmeta.apk fixture not present", bytes != null)
        val original = File(tempFolder.root, "topmeta.apk")
        original.writeBytes(bytes!!)
        val beforeHash = MessageDigest.getInstance("SHA-256").digest(original.readBytes())
        val cacheDir = tempFolder.newFolder("cache")
        val workingCopy = resolveManifestWorkingCopy(cacheDir, original)
        val parsed = ManifestFile.open(workingCopy)
        assertEquals(3, parsed.data.applicationMetaData.size)
        backupManifestFile(workingCopy)
        editManifestAddMetaData(
            workingCopy, ManifestMetaDataParentTarget("application"),
            "com.example.APP_NEW", "string", "app-new"
        )
        val edited = ManifestFile.open(workingCopy).data
        assertEquals(4, edited.applicationMetaData.size)
        assertEquals("app-new", edited.applicationMetaData.last().value)
        // The manifest layer is untouched: the add stayed in its
        // own layer.
        assertEquals(4, edited.manifestMetaData.size)
        recordRepackChange(
            manifestChangesFile(workingCopy),
            RepackChange(
                RepackFile.MANIFEST, "metaData:application:com.example.APP_NEW",
                "com.example.APP_NEW", "(none)", "app-new"
            )
        )
        assertTrue(
            readRepackChanges(manifestChangesFile(workingCopy)).any {
                it.itemKey == "metaData:application:com.example.APP_NEW" &&
                    it.newValue == "app-new"
            }
        )
        val output = File(tempFolder.root, "topmeta-repacked.apk")
        repackApkWithBackup(original, null, workingCopy, output, key!!)
        assertTrue(output.isFile)
        // In-process v2 verification: digest recomputed and matched,
        // RSA signature verified with the certificate's public key.
        verifyRepackApk(output)
        // The repacked APK's manifest carries the new entry.
        val repackedManifest = tempFolder.newFile("repacked-manifest.xml")
        ZipFile(output).use { zip ->
            val entry = zip.getEntry("AndroidManifest.xml")
            assertNotNull("repacked APK has no AndroidManifest.xml", entry)
            zip.getInputStream(entry).use { input ->
                repackedManifest.outputStream().use { out -> input.copyTo(out) }
            }
        }
        val repacked = ManifestFile.open(repackedManifest).data
        assertEquals(4, repacked.applicationMetaData.size)
        assertEquals(
            "app-new",
            repacked.applicationMetaData
                .single { it.name == "com.example.APP_NEW" }.value
        )
        assertEquals(4, repacked.manifestMetaData.size)
        // The original fixture is untouched.
        assertArrayEquals(
            beforeHash,
            MessageDigest.getInstance("SHA-256").digest(original.readBytes())
        )
        // Keep a copy where the shell can run apksigner over it.
        val keep = File(System.getProperty("java.io.tmpdir"), "repack-meta-add-test.apk")
        output.copyTo(keep, overwrite = true)
        println("REPACK_META_ADD_TEST_APK=" + keep.absolutePath)
    }

    /** End to end (v0.1.34): add an exported attribute to the
     *  activity in the noexport.apk fixture's manifest working
     *  copy, record the change, repack and re-sign, and confirm
     *  the repacked APK verifies and carries the new attribute —
     *  while the original fixture is untouched. */
    @Test
    fun repackAfterAddExported() {
        val key = loadTestKey()
        assumeTrue("test keystore not present", key != null)
        val bytes = javaClass.classLoader
            ?.getResourceAsStream("noexport.apk")?.readBytes()
        assumeTrue("noexport.apk fixture not present", bytes != null)
        val original = File(tempFolder.root, "noexport.apk")
        original.writeBytes(bytes!!)
        val beforeHash = MessageDigest.getInstance("SHA-256").digest(original.readBytes())
        val cacheDir = tempFolder.newFolder("cache")
        val workingCopy = resolveManifestWorkingCopy(cacheDir, original)
        val parsed = ManifestFile.open(workingCopy)
        assertEquals("com.example.noexport", parsed.data.basic.packageName)
        assertTrue(
            parsed.data.groups.flatMap { it.components }.all { it.exported == null }
        )
        backupManifestFile(workingCopy)
        editManifestAddComponentExported(
            workingCopy,
            ManifestComponentTarget("Activity", ".MainActivity"),
            true
        )
        assertEquals(
            true,
            exportedOfComponent(
                ManifestFile.open(workingCopy).data, ".MainActivity"
            )
        )
        recordRepackChange(
            manifestChangesFile(workingCopy),
            RepackChange(
                RepackFile.MANIFEST,
                "componentExported:.MainActivity",
                "MainActivity · Exported",
                "(none)", "Yes"
            )
        )
        assertTrue(
            readRepackChanges(manifestChangesFile(workingCopy)).any {
                it.itemKey == "componentExported:.MainActivity"
            }
        )
        val output = File(tempFolder.root, "noexport-repacked.apk")
        repackApkWithBackup(original, null, workingCopy, output, key!!)
        assertTrue(output.isFile)
        // In-process v2 verification: digest recomputed and matched,
        // RSA signature verified with the certificate's public key.
        verifyRepackApk(output)
        // The repacked APK's manifest carries the new attribute.
        val repackedManifest = tempFolder.newFile("repacked-manifest.xml")
        ZipFile(output).use { zip ->
            val entry = zip.getEntry("AndroidManifest.xml")
            assertNotNull("repacked APK has no AndroidManifest.xml", entry)
            zip.getInputStream(entry).use { input ->
                repackedManifest.outputStream().use { out -> input.copyTo(out) }
            }
        }
        val repacked = ManifestFile.open(repackedManifest)
        assertEquals(
            true,
            exportedOfComponent(repacked.data, ".MainActivity")
        )
        assertNull(exportedOfComponent(repacked.data, ".SyncService"))
        assertNull(exportedOfComponent(repacked.data, ".BootReceiver"))
        // The original fixture is untouched.
        assertArrayEquals(
            beforeHash,
            MessageDigest.getInstance("SHA-256").digest(original.readBytes())
        )
        // Keep a copy where the shell can run apksigner over it.
        val keep = File(System.getProperty("java.io.tmpdir"), "repack-add-exported-test.apk")
        output.copyTo(keep, overwrite = true)
        println("REPACK_ADD_EXPORTED_TEST_APK=" + keep.absolutePath)
    }

    // v0.1.96: a v2 block with a corrupt length must fail as
    // RepackVerifyException, not as a raw IndexOutOfBoundsException
    // from the length-prefixed slicing.
    @Test
    fun verifyCorruptV2Block_throwsRepackVerifyException() {
        val key = loadTestKey()
        assumeTrue("test keystore not present", key != null)
        val original = tempFolder.newFile("orig.apk")
        buildSyntheticApk(original)
        val unsigned = tempFolder.newFile("unsigned.apk")
        rebuildRepackZip(original, null, null, unsigned)
        val signed = tempFolder.newFile("signed.apk")
        signRepackApk(unsigned, signed, key!!)
        verifyRepackApk(signed)
        // Inflate the signers-sequence length inside the v2 value.
        val layout = findApkZipLayout(signed)
        val bytes = signed.readBytes()
        val footerAt = layout.cdOffset.toInt() - 24
        var blockSize = 0L
        for (i in 0..7) {
            blockSize = blockSize or ((bytes[footerAt + i].toLong() and 0xFF) shl (8 * i))
        }
        val blockStart = (layout.cdOffset - (blockSize + 8)).toInt()
        val v2ValueAt = blockStart + 8 + 8 + 4
        val bad = bytes.copyOf()
        bad[v2ValueAt] = 0xFF.toByte()
        bad[v2ValueAt + 1] = 0xFF.toByte()
        bad[v2ValueAt + 2] = 0xFF.toByte()
        bad[v2ValueAt + 3] = 0x00.toByte()
        val badFile = tempFolder.newFile("signed-bad.apk")
        badFile.writeBytes(bad)
        assertThrows(RepackVerifyException::class.java) {
            verifyRepackApk(badFile)
        }
    }

}

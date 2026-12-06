package com.tuxunmanager.android

import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Assert.fail
import org.junit.Assume.assumeTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.File
import java.io.FileInputStream
import java.security.MessageDigest
import java.security.Signature
import java.util.Base64
import java.util.zip.CRC32
import java.util.zip.ZipEntry
import java.util.zip.ZipFile
import java.util.zip.ZipOutputStream

class JarSignerTest {

    @get:Rule
    val tempFolder = TemporaryFolder()

    private fun sha256(data: ByteArray): ByteArray =
        MessageDigest.getInstance("SHA-256").digest(data)

    private fun base64(data: ByteArray): String =
        Base64.getEncoder().encodeToString(data)

    private fun indexOf(haystack: ByteArray, needle: ByteArray): Int {
        if (needle.isEmpty() || needle.size > haystack.size) return -1
        for (start in 0..haystack.size - needle.size) {
            var match = true
            for (i in needle.indices) {
                if (haystack[start + i] != needle[i]) {
                    match = false
                    break
                }
            }
            if (match) return start
        }
        return -1
    }

    // ---- test key / self APK lookup (same pattern as RepackTest) ----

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

    // ---- DER encoding ----

    @Test
    fun derLengthValues() {
        assertArrayEquals(byteArrayOf(0), derLength(0))
        assertArrayEquals(byteArrayOf(0x7F), derLength(127))
        assertArrayEquals(byteArrayOf(0x81.toByte(), 0x80.toByte()), derLength(128))
        assertArrayEquals(
            byteArrayOf(0x82.toByte(), 0x01, 0x00),
            derLength(256)
        )
        assertArrayEquals(
            byteArrayOf(0x82.toByte(), 0x04, 0xBA.toByte()),
            derLength(1210)
        )
    }

    @Test
    fun derOidValues() {
        // sha256 2.16.840.1.101.3.4.2.1
        assertArrayEquals(
            byteArrayOf(
                0x06, 0x09, 0x60.toByte(), 0x86.toByte(), 0x48.toByte(),
                0x01, 0x65, 0x03, 0x04, 0x02, 0x01
            ),
            derOid(2, 16, 840, 1, 101, 3, 4, 2, 1)
        )
        // signedData 1.2.840.113549.1.7.2
        assertArrayEquals(
            byteArrayOf(
                0x06, 0x09, 0x2A.toByte(), 0x86.toByte(), 0x48.toByte(),
                0x86.toByte(), 0xF7.toByte(), 0x0D, 0x01, 0x07, 0x02
            ),
            derOid(1, 2, 840, 113549, 1, 7, 2)
        )
        // rsaEncryption 1.2.840.113549.1.1.1
        assertArrayEquals(
            byteArrayOf(
                0x06, 0x09, 0x2A.toByte(), 0x86.toByte(), 0x48.toByte(),
                0x86.toByte(), 0xF7.toByte(), 0x0D, 0x01, 0x01, 0x01
            ),
            derOid(1, 2, 840, 113549, 1, 1, 1)
        )
    }

    // ---- manifest text ----

    @Test
    fun wrapManifestLineValues() {
        val short = "Name: a.txt".toByteArray(Charsets.UTF_8)
        assertArrayEquals(short, wrapJarManifestLine(short))
        val exact72 = ByteArray(72) { 'x'.code.toByte() }
        assertArrayEquals(exact72, wrapJarManifestLine(exact72))
        val long = ByteArray(100) { 'y'.code.toByte() }
        val wrapped = wrapJarManifestLine(long)
        val expected = ByteArray(72) { 'y'.code.toByte() } +
            "\r\n ".toByteArray(Charsets.UTF_8) +
            ByteArray(28) { 'y'.code.toByte() }
        assertArrayEquals(expected, wrapped)
        // Every physical line is at most 72 bytes.
        for (line in String(wrapped, Charsets.UTF_8).split("\r\n")) {
            assertTrue(line.length <= 72)
        }
    }

    @Test
    fun buildManifestSortedWrappedAndDigested() {
        val longName = "res/" + "a".repeat(100) + ".txt"
        val manifest = buildJarManifest(
            listOf(
                JarManifestEntry("z.txt", sha256("z".toByteArray())),
                JarManifestEntry("a.txt", sha256("a".toByteArray())),
                JarManifestEntry(longName, sha256("L".toByteArray()))
            )
        )
        val text = String(manifest.bytes, Charsets.UTF_8)
        assertTrue(text.startsWith("Manifest-Version: 1.0\r\n\r\n"))
        assertTrue(text.endsWith("\r\n\r\n"))
        assertFalse(text.contains("\n\n"))
        // Sections sorted by name: a.txt, long name, z.txt.
        assertEquals(
            listOf("a.txt", longName, "z.txt"),
            manifest.sections.map { it.name }
        )
        // The long Name line is wrapped.
        assertTrue(text.contains("\r\n "))
        // Digests match the data.
        val aSection = String(manifest.sections[0].bytes, Charsets.UTF_8)
        assertTrue(aSection.contains("SHA-256-Digest: ${base64(sha256("a".toByteArray()))}"))
        // No physical line exceeds 72 bytes.
        for (line in text.split("\r\n")) {
            assertTrue(line.toByteArray(Charsets.UTF_8).size <= 72)
        }
    }

    @Test
    fun buildSignatureFileDigests() {
        val manifest = buildJarManifest(
            listOf(
                JarManifestEntry("b.txt", sha256("b".toByteArray())),
                JarManifestEntry("a.txt", sha256("a".toByteArray()))
            )
        )
        val sfBytes = buildJarSignatureFile(manifest)
        val text = String(sfBytes, Charsets.UTF_8)
        assertTrue(text.startsWith("Signature-Version: 1.0\r\nCreated-By: 1.0 (Android)\r\n"))
        assertTrue(text.contains("SHA-256-Digest-Manifest: ${base64(sha256(manifest.bytes))}"))
        assertTrue(text.contains("X-Android-APK-Signed: 2"))
        // apksigner does not write a main-attributes digest line.
        assertFalse(text.contains("Digest-Manifest-Main-Attributes"))
        // Per-section digests are over the manifest section bytes.
        for (section in manifest.sections) {
            val want = base64(sha256(section.bytes))
            assertTrue(text.contains("SHA-256-Digest: $want"))
        }
        // Same section order as the manifest.
        val sfSections = splitJarManifestSections(sfBytes).drop(1)
        assertEquals(
            manifest.sections.map { it.name },
            sfSections.map { parseJarManifestAttributes(it)["Name"] }
        )
    }

    // ---- signature block ----

    @Test
    fun buildSignatureBlockStructureAndVerifies() {
        val key = loadTestKey()
        assumeTrue(key != null)
        val sfBytes = "Signature-Version: 1.0\r\n\r\n".toByteArray(Charsets.UTF_8)
        val rsaBytes = buildJarSignatureBlock(sfBytes, key!!)
        // ContentInfo: OID signedData + [0] SignedData. The [0]
        // element is EXPLICIT, so its single child is the SignedData
        // SEQUENCE, whose children are the SignedData fields.
        val contentChildren = derChildRanges(rsaBytes, 0)
        assertEquals(2, contentChildren.size)
        val signedDataWrapperRange = contentChildren[1]
        val signedDataWrapperChildren = derChildRanges(rsaBytes, signedDataWrapperRange.first)
        assertEquals(1, signedDataWrapperChildren.size)
        val signedDataRange = signedDataWrapperChildren[0]
        val signedDataChildren = derChildRanges(rsaBytes, signedDataRange.first)
        assertEquals(5, signedDataChildren.size)
        // Version 1.
        val versionRange = signedDataChildren[0]
        assertArrayEquals(
            byteArrayOf(0x02, 0x01, 0x01),
            rsaBytes.copyOfRange(versionRange.first, versionRange.last + 1)
        )
        // Digest algorithms: one SET with sha256.
        val digestAlgosRange = signedDataChildren[1]
        val digestAlgosChildren = derChildRanges(rsaBytes, digestAlgosRange.first)
        assertEquals(1, digestAlgosChildren.size)
        // Certificates [0]: the certificate bytes, verbatim.
        val certsRange = signedDataChildren[3]
        val certsHeader = derReadHeader(rsaBytes, certsRange.first)
        val certStart = certsRange.first + certsHeader.headerLength
        val certHeader = derReadHeader(rsaBytes, certStart)
        val certBytes = rsaBytes.copyOfRange(certStart, certStart + certHeader.totalLength)
        assertArrayEquals(key.certificate.encoded, certBytes)
        // SignerInfos: one SignerInfo with 5 children (no
        // authenticated attributes: with them it would be 6).
        val signerInfosRange = signedDataChildren[4]
        val signerInfoRanges = derChildRanges(rsaBytes, signerInfosRange.first)
        assertEquals(1, signerInfoRanges.size)
        val signerInfoChildren = derChildRanges(rsaBytes, signerInfoRanges[0].first)
        assertEquals(5, signerInfoChildren.size)
        // The issuer and serial come verbatim out of the certificate.
        val (issuerTlv, serialTlv) = x509IssuerAndSerial(key.certificate.encoded)
        assertTrue(indexOf(key.certificate.encoded, issuerTlv) >= 0)
        assertTrue(indexOf(key.certificate.encoded, serialTlv) >= 0)
        // The RSA signature verifies over the .SF bytes.
        val signatureRange = signerInfoChildren[4]
        val signatureHeader = derReadHeader(rsaBytes, signatureRange.first)
        val signature = rsaBytes.copyOfRange(
            signatureRange.first + signatureHeader.headerLength,
            signatureRange.first + signatureHeader.totalLength
        )
        val verifier = Signature.getInstance("SHA256withRSA")
        verifier.initVerify(key.certificate)
        verifier.update(sfBytes)
        assertTrue(verifier.verify(signature))
        // parseJarSignatureBlock agrees.
        val (parsedCert, parsedSignature) = parseJarSignatureBlock(rsaBytes)
        assertArrayEquals(key.certificate.encoded, parsedCert.encoded)
        assertArrayEquals(signature, parsedSignature)
    }

    // ---- end to end on a synthetic APK ----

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

    private fun buildSyntheticApk(file: File) {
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
            val so = ByteArray(100_000) { (it % 251).toByte() }
            storedEntry(out, "lib/arm64-v8a/libx.so", so)
        }
    }

    private fun signSyntheticApk(): File {
        val key = loadTestKey()
        assumeTrue(key != null)
        val original = tempFolder.newFile("orig.apk")
        buildSyntheticApk(original)
        val unsigned = tempFolder.newFile("unsigned.apk")
        rebuildRepackZip(original, null, null, unsigned, emptyMap(), key)
        val signed = tempFolder.newFile("signed.apk")
        signRepackApk(unsigned, signed, key!!)
        return signed
    }

    @Test
    fun rebuildWithV1SignsAndVerifies() {
        val signed = signSyntheticApk()
        ZipFile(signed).use { zip ->
            val names = zip.entries().toList().map { it.name }
            // The v1 files are appended last, in .SF / .RSA /
            // MANIFEST.MF order, and the old signatures are gone.
            assertEquals(
                listOf(
                    "resources.arsc", "AndroidManifest.xml",
                    "assets/hello.txt", "lib/arm64-v8a/libx.so",
                    "META-INF/TUXUNTES.SF", "META-INF/TUXUNTES.RSA",
                    "META-INF/MANIFEST.MF"
                ),
                names
            )
            for (v1Name in listOf(
                "META-INF/MANIFEST.MF",
                "META-INF/TUXUNTES.SF",
                "META-INF/TUXUNTES.RSA"
            )) {
                val entry = zip.getEntry(v1Name)
                assertNotNull(entry)
                assertEquals(ZipEntry.DEFLATED, entry.method)
            }
            assertEquals(null, zip.getEntry("META-INF/CERT.SF"))
            assertEquals(null, zip.getEntry("META-INF/CERT.RSA"))
        }
        verifyRepackApk(signed)
        verifyRepackAlignment(signed)
        verifyRepackPageAlignment(signed)
        val v1Certificate = verifyJarSignature(signed)
        val v2Certificate = parseRepackV2Block(signed).certificate
        assertArrayEquals(v2Certificate.encoded, v1Certificate.encoded)
    }

    @Test
    fun verifyJarSignatureRejectsTamperedEntry() {
        val signed = signSyntheticApk()
        val tampered = tempFolder.newFile("tampered.apk")
        ZipFile(signed).use { zip ->
            ZipOutputStream(tampered.outputStream()).use { out ->
                for (entry in zip.entries()) {
                    val data = zip.getInputStream(entry).readBytes()
                    val bytes = if (entry.name == "assets/hello.txt") {
                        "hello worle".toByteArray(Charsets.UTF_8)
                    } else {
                        data
                    }
                    val copy = ZipEntry(entry.name)
                    copy.method = entry.method
                    if (entry.method == ZipEntry.STORED) {
                        val crc = CRC32()
                        crc.update(bytes)
                        copy.size = bytes.size.toLong()
                        copy.compressedSize = bytes.size.toLong()
                        copy.crc = crc.value
                    }
                    out.putNextEntry(copy)
                    out.write(bytes)
                    out.closeEntry()
                }
            }
        }
        try {
            verifyJarSignature(tampered)
            fail("tampered entry must fail v1 verification")
        } catch (e: RepackVerifyException) {
            assertTrue(e.message!!.contains("hello.txt"))
        }
    }

    @Test
    fun verifyJarSignatureRejectsTamperedManifest() {
        val signed = signSyntheticApk()
        val tampered = tempFolder.newFile("tampered-mf.apk")
        ZipFile(signed).use { zip ->
            ZipOutputStream(tampered.outputStream()).use { out ->
                for (entry in zip.entries()) {
                    val data = zip.getInputStream(entry).readBytes()
                    val bytes: ByteArray = if (entry.name == "META-INF/MANIFEST.MF") {
                        // Flip one digest character.
                        val text = String(data, Charsets.UTF_8)
                        val index = text.indexOf("SHA-256-Digest: ") + 16
                        val replacement = if (text[index] == 'A') 'B' else 'A'
                        (text.substring(0, index) + replacement +
                            text.substring(index + 1)).toByteArray(Charsets.UTF_8)
                    } else {
                        data
                    }
                    val copy = ZipEntry(entry.name)
                    copy.method = entry.method
                    if (entry.method == ZipEntry.STORED) {
                        val crc = CRC32()
                        crc.update(bytes)
                        copy.size = bytes.size.toLong()
                        copy.compressedSize = bytes.size.toLong()
                        copy.crc = crc.value
                    }
                    out.putNextEntry(copy)
                    out.write(bytes)
                    out.closeEntry()
                }
            }
        }
        try {
            verifyJarSignature(tampered)
            fail("tampered manifest must fail v1 verification")
        } catch (_: RepackVerifyException) {
            // Expected: the entry digest or the .SF manifest digest
            // no longer matches.
        }
    }

    // ---- end to end on the real APK ----

    @Test
    fun repackRealApkHasV1AndV2() {
        val selfApk = findSelfApk()
        assumeTrue(selfApk != null)
        val key = loadTestKey()
        assumeTrue(key != null)
        val workDir = tempFolder.newFolder("real-repack")
        val original = File(workDir, "app.apk")
        selfApk!!.copyTo(original, overwrite = true)
        val output = File(workDir, "app-repacked.apk")
        repackApkWithBackup(original, null, null, output, key!!, emptyMap())
        verifyRepackApk(output)
        verifyRepackAlignment(output)
        verifyRepackPageAlignment(output)
        val v1Certificate = verifyJarSignature(output)
        val v2Certificate = parseRepackV2Block(output).certificate
        assertArrayEquals(v2Certificate.encoded, v1Certificate.encoded)
        ZipFile(output).use { zip ->
            val names = zip.entries().toList().map { it.name }
            assertEquals(
                listOf(
                    "META-INF/TUXUNTES.SF", "META-INF/TUXUNTES.RSA",
                    "META-INF/MANIFEST.MF"
                ),
                names.takeLast(3)
            )
            for (v1Name in listOf(
                "META-INF/MANIFEST.MF",
                "META-INF/TUXUNTES.SF",
                "META-INF/TUXUNTES.RSA"
            )) {
                assertEquals(ZipEntry.DEFLATED, zip.getEntry(v1Name).method)
            }
        }
    }
}

package com.tuxunmanager.android

import java.io.ByteArrayOutputStream
import java.io.File
import java.security.MessageDigest
import java.security.Signature
import java.security.cert.CertificateFactory
import java.security.cert.X509Certificate
import java.util.Base64
import java.util.zip.ZipFile
import kotlin.math.min

// APK Signature Scheme v1 (JAR signing), v0.1.41: when a repack is
// signed, the rebuilt zip carries a v1 signature next to the v2
// signature block, so the package also installs on Android 6.0 and
// older, which only understand v1. Pure Kotlin, no third-party
// libraries; the file formats were verified field by field against
// the v1 signature apksigner 35.0.0 itself wrote for the v0.1.40
// release APK before this file was written.
//
// Ground truth (apksigner 35.0.0, same test key):
//  - Three files, appended at the end of the zip in this order:
//    META-INF/TUXUNTES.SF, META-INF/TUXUNTES.RSA,
//    META-INF/MANIFEST.MF. All DEFLATED, UTF-8 flag set, no extra
//    field, version 20. The signer name TUXUNTES is the keystore
//    alias "tuxuntest", first 8 letters, upper-cased (same as
//    jarsigner and apksigner).
//  - MANIFEST.MF: main attributes are just "Manifest-Version: 1.0";
//    one section per zip entry except the v1 signature files
//    themselves (MANIFEST.MF / *.SF / *.RSA / *.DSA / *.EC) and
//    except directory entries; META-INF/*.version and the other
//    META-INF files ARE listed. Sections are sorted by entry name
//    (UTF-8 byte order), each "Name: <name>" plus
//    "SHA-256-Digest: <base64>" of the entry's uncompressed data.
//    Lines end CRLF, sections are separated by a blank line, the
//    file ends with a blank line, and any physical line longer than
//    72 bytes is wrapped (break at 72 bytes, continuation lines
//    start with one space).
//  - <name>.SF: "Signature-Version: 1.0", "Created-By: 1.0
//    (Android)", "SHA-256-Digest-Manifest: <base64 of SHA-256 of
//    the whole MANIFEST.MF>", "X-Android-APK-Signed: 2" (present
//    only when v2 is also applied, which it always is here). There
//    is NO SHA-256-Digest-Manifest-Main-Attributes line: apksigner
//    does not write one. One section per manifest section, same
//    name and order, each digest is the SHA-256 of that section's
//    exact bytes in MANIFEST.MF (including its trailing blank
//    line).
//  - <name>.RSA: PKCS#7 SignedData, DER encoded. ContentInfo
//    { signedData OID, [0] SignedData { version 1, digest
//    algorithms { sha256 }, contentInfo { data OID }, certificates
//    [0] { the certificate bytes }, signerInfos { SignerInfo {
//    version 1, issuerAndSerialNumber, digestAlgorithm sha256,
//    signatureAlgorithm rsaEncryption, signature } } }. There are
//    NO authenticated attributes: the RSA PKCS1 v1.5 + SHA-256
//    signature is over the .SF file bytes directly. The issuer name
//    bytes are copied verbatim out of the certificate's
//    TBSCertificate (never re-encoded).
//  - apksigner verify only checks v1 when the APK's minSdkVersion
//    is below 24: with this app's minSdk 29, plain "apksigner
//    verify -v" reports v1 false even for a v1 signature apksigner
//    itself wrote. "apksigner verify -v --min-sdk-version 21" is
//    the check that really verifies v1.

const val JAR_SIGNER_NAME = "TUXUNTES"
const val JAR_MANIFEST_NAME = "META-INF/MANIFEST.MF"
const val JAR_SIGNATURE_FILE_NAME = "META-INF/TUXUNTES.SF"
const val JAR_SIGNATURE_BLOCK_NAME = "META-INF/TUXUNTES.RSA"

/** One entry listed in MANIFEST.MF: its name and the SHA-256 of its
 *  uncompressed data. */
data class JarManifestEntry(val name: String, val sha256: ByteArray)

/** One section of MANIFEST.MF: the entry name and the section's
 *  exact bytes (including the trailing blank line), which is what
 *  the .SF digests. */
data class JarManifestSection(val name: String, val bytes: ByteArray)

/** A built MANIFEST.MF: the whole file plus its named sections in
 *  file order. */
data class JarManifest(val bytes: ByteArray, val sections: List<JarManifestSection>)

private fun sha256Bytes(data: ByteArray): ByteArray =
    MessageDigest.getInstance("SHA-256").digest(data)

private fun base64Encode(data: ByteArray): String =
    Base64.getEncoder().encodeToString(data)

/** Whether this zip entry is one of the v1 signature files (never
 *  listed in MANIFEST.MF). Same rule rebuildRepackZip uses to drop
 *  old signatures. */
fun isJarSignatureEntry(name: String): Boolean {
    if (!name.startsWith("META-INF/")) return false
    val leaf = name.substringAfterLast('/')
    return leaf == "MANIFEST.MF" || leaf.endsWith(".SF") ||
        leaf.endsWith(".RSA") || leaf.endsWith(".DSA") || leaf.endsWith(".EC")
}

// ------------------------------------------------------------------
// Manifest text: CRLF lines, 72-byte wrap
// ------------------------------------------------------------------

/** One logical line (no CRLF) wrapped the way jar manifests do: the
 *  first physical line holds at most 72 bytes, every continuation
 *  line starts with one space and holds at most 71 more bytes. */
internal fun wrapJarManifestLine(line: ByteArray): ByteArray {
    val out = ByteArrayOutputStream()
    var offset = 0
    var first = true
    while (offset < line.size) {
        if (!first) out.write(' '.code)
        val limit = if (first) 72 else 71
        val take = min(limit, line.size - offset)
        out.write(line, offset, take)
        offset += take
        first = false
        if (offset < line.size) out.write("\r\n".toByteArray(Charsets.UTF_8))
    }
    return out.toByteArray()
}

private fun compareByteArrays(a: ByteArray, b: ByteArray): Int {
    val shared = min(a.size, b.size)
    for (i in 0 until shared) {
        val diff = (a[i].toInt() and 0xFF) - (b[i].toInt() and 0xFF)
        if (diff != 0) return diff
    }
    return a.size - b.size
}

/** Build MANIFEST.MF for [entries]: sections sorted by entry name
 *  in UTF-8 byte order, digests as given. */
fun buildJarManifest(entries: List<JarManifestEntry>): JarManifest {
    val sorted = entries.sortedWith { a, b ->
        compareByteArrays(
            a.name.toByteArray(Charsets.UTF_8),
            b.name.toByteArray(Charsets.UTF_8)
        )
    }
    val out = ByteArrayOutputStream()
    out.write("Manifest-Version: 1.0\r\n\r\n".toByteArray(Charsets.UTF_8))
    val sections = ArrayList<JarManifestSection>()
    for (entry in sorted) {
        val section = ByteArrayOutputStream()
        section.write(wrapJarManifestLine("Name: ${entry.name}".toByteArray(Charsets.UTF_8)))
        section.write("\r\n".toByteArray(Charsets.UTF_8))
        section.write(
            wrapJarManifestLine(
                "SHA-256-Digest: ${base64Encode(entry.sha256)}".toByteArray(Charsets.UTF_8)
            )
        )
        section.write("\r\n\r\n".toByteArray(Charsets.UTF_8))
        val sectionBytes = section.toByteArray()
        out.write(sectionBytes)
        sections.add(JarManifestSection(entry.name, sectionBytes))
    }
    return JarManifest(out.toByteArray(), sections)
}

/** Split manifest bytes into sections, each keeping its trailing
 *  blank line ("\r\n\r\n"). A trailing fragment without the blank
 *  line is kept as its own section (malformed input, not written
 *  by the builder above). */
internal fun splitJarManifestSections(bytes: ByteArray): List<ByteArray> {
    val out = ArrayList<ByteArray>()
    var start = 0
    var i = 0
    while (i + 3 < bytes.size) {
        if (bytes[i] == '\r'.code.toByte() && bytes[i + 1] == '\n'.code.toByte() &&
            bytes[i + 2] == '\r'.code.toByte() && bytes[i + 3] == '\n'.code.toByte()
        ) {
            out.add(bytes.copyOfRange(start, i + 4))
            start = i + 4
            i += 4
        } else {
            i++
        }
    }
    if (start < bytes.size) out.add(bytes.copyOfRange(start, bytes.size))
    return out
}

/** Parse one manifest section's attributes: lines are joined with
 *  their continuations (a line starting with one space continues
 *  the previous value), then split on the first ": ". */
internal fun parseJarManifestAttributes(section: ByteArray): Map<String, String> {
    val text = String(section, Charsets.UTF_8)
    val out = LinkedHashMap<String, String>()
    var currentKey: String? = null
    for (rawLine in text.split("\r\n")) {
        if (rawLine.isEmpty()) continue
        if (rawLine.startsWith(" ")) {
            val key = currentKey ?: continue
            out[key] = (out[key] ?: "") + rawLine.substring(1)
        } else {
            val colon = rawLine.indexOf(": ")
            if (colon < 0) continue
            val key = rawLine.substring(0, colon)
            out[key] = rawLine.substring(colon + 2)
            currentKey = key
        }
    }
    return out
}

/** Build the .SF signature file for [manifest]: whole-manifest
 *  digest plus one section per manifest section, in the same order.
 *  The per-section digest is over that section's exact bytes in
 *  MANIFEST.MF. */
fun buildJarSignatureFile(manifest: JarManifest): ByteArray {
    val out = ByteArrayOutputStream()
    out.write("Signature-Version: 1.0\r\n".toByteArray(Charsets.UTF_8))
    out.write("Created-By: 1.0 (Android)\r\n".toByteArray(Charsets.UTF_8))
    out.write(
        "SHA-256-Digest-Manifest: ${base64Encode(sha256Bytes(manifest.bytes))}\r\n"
            .toByteArray(Charsets.UTF_8)
    )
    out.write("X-Android-APK-Signed: 2\r\n\r\n".toByteArray(Charsets.UTF_8))
    for (section in manifest.sections) {
        out.write(wrapJarManifestLine("Name: ${section.name}".toByteArray(Charsets.UTF_8)))
        out.write("\r\n".toByteArray(Charsets.UTF_8))
        out.write(
            wrapJarManifestLine(
                "SHA-256-Digest: ${base64Encode(sha256Bytes(section.bytes))}"
                    .toByteArray(Charsets.UTF_8)
            )
        )
        out.write("\r\n\r\n".toByteArray(Charsets.UTF_8))
    }
    return out.toByteArray()
}

// ------------------------------------------------------------------
// DER encoding (for the PKCS#7 signature block)
// ------------------------------------------------------------------

/** DER length: short form below 128, long form above. */
internal fun derLength(length: Int): ByteArray {
    if (length < 0x80) return byteArrayOf(length.toByte())
    var value = length
    val bytes = ArrayList<Byte>()
    while (value > 0) {
        bytes.add(0, (value and 0xFF).toByte())
        value = value ushr 8
    }
    return byteArrayOf((0x80 or bytes.size).toByte()) + bytes.toByteArray()
}

/** One TLV: tag + length + content. */
internal fun derTlv(tag: Int, content: ByteArray): ByteArray =
    byteArrayOf(tag.toByte()) + derLength(content.size) + content

internal fun derSequence(vararg parts: ByteArray): ByteArray {
    val content = ByteArrayOutputStream()
    for (part in parts) content.write(part)
    return derTlv(0x30, content.toByteArray())
}

internal fun derSet(vararg parts: ByteArray): ByteArray {
    val content = ByteArrayOutputStream()
    for (part in parts) content.write(part)
    return derTlv(0x31, content.toByteArray())
}

/** [0] constructed (explicit in ContentInfo, implicit for the
 *  certificates: the content is already the certificate bytes). */
internal fun derContext0(content: ByteArray): ByteArray = derTlv(0xA0, content)

internal fun derNull(): ByteArray = byteArrayOf(0x05, 0x00)

/** INTEGER with the given two's-complement content bytes (already
 *  minimal: a leading 0x00 when the top bit is set). */
internal fun derInteger(content: ByteArray): ByteArray = derTlv(0x02, content)

internal fun derOctetString(content: ByteArray): ByteArray = derTlv(0x04, content)

/** OID value bytes: first byte 40*arc0+arc1, the rest base-128. */
internal fun derOid(first: Int, second: Int, vararg rest: Int): ByteArray {
    val content = ByteArrayOutputStream()
    content.write(40 * first + second)
    for (arc in rest) {
        var value = arc
        val bytes = ArrayList<Byte>()
        do {
            bytes.add(0, (value and 0x7F).toByte())
            value = value ushr 7
        } while (value > 0)
        for (i in bytes.indices) {
            val b = bytes[i].toInt() and 0xFF
            content.write(if (i < bytes.size - 1) b or 0x80 else b)
        }
    }
    return derTlv(0x06, content.toByteArray())
}

private val OID_SIGNED_DATA = derOid(1, 2, 840, 113549, 1, 7, 2)
private val OID_DATA = derOid(1, 2, 840, 113549, 1, 7, 1)
private val OID_SHA256 = derOid(2, 16, 840, 1, 101, 3, 4, 2, 1)
private val OID_RSA_ENCRYPTION = derOid(1, 2, 840, 113549, 1, 1, 1)

private fun sha256AlgorithmId(): ByteArray = derSequence(OID_SHA256, derNull())

private fun rsaAlgorithmId(): ByteArray = derSequence(OID_RSA_ENCRYPTION, derNull())

// ------------------------------------------------------------------
// DER reading (to pull the issuer name and serial out of a
// certificate verbatim, and to parse a signature block back)
// ------------------------------------------------------------------

internal data class DerHeader(
    val tag: Int,
    val headerLength: Int,
    val contentLength: Int,
    val totalLength: Int
)

internal fun derReadHeader(bytes: ByteArray, offset: Int): DerHeader {
    if (offset < 0 || offset >= bytes.size) {
        throw RepackVerifyException("truncated DER at $offset")
    }
    val tag = bytes[offset].toInt() and 0xFF
    var pos = offset + 1
    if (pos >= bytes.size) throw RepackVerifyException("truncated DER length")
    val firstLength = bytes[pos].toInt() and 0xFF
    pos++
    val contentLength: Int
    val headerLength: Int
    if (firstLength < 0x80) {
        contentLength = firstLength
        headerLength = pos - offset
    } else {
        val count = firstLength and 0x7F
        if (count == 0 || count > 4 || pos + count > bytes.size) {
            throw RepackVerifyException("bad DER length")
        }
        var value = 0
        for (i in 0 until count) {
            value = (value shl 8) or (bytes[pos + i].toInt() and 0xFF)
        }
        contentLength = value
        headerLength = pos + count - offset
    }
    val totalLength = headerLength + contentLength
    if (offset + totalLength > bytes.size) {
        throw RepackVerifyException("DER value runs past the end")
    }
    return DerHeader(tag, headerLength, contentLength, totalLength)
}

/** Child ranges of the constructed value at [offset], as
 *  [start, end) pairs. */
internal fun derChildRanges(bytes: ByteArray, offset: Int): List<IntRange> {
    val header = derReadHeader(bytes, offset)
    val out = ArrayList<IntRange>()
    var pos = offset + header.headerLength
    val end = pos + header.contentLength
    while (pos < end) {
        val child = derReadHeader(bytes, pos)
        out.add(pos until pos + child.totalLength)
        pos += child.totalLength
    }
    if (pos != end) throw RepackVerifyException("DER children do not fill the value")
    return out
}

/** The issuer name TLV and the serial number TLV out of a DER
 *  X.509 certificate, copied verbatim: the TBSCertificate is
 *  [optional version [0], serial INTEGER, signature algorithm,
 *  issuer Name, ...]. Re-encoding the name would risk a different
 *  string type or set order, and the verifier compares it against
 *  the certificate's own issuer field. */
internal fun x509IssuerAndSerial(certBytes: ByteArray): Pair<ByteArray, ByteArray> {
    val certChildren = derChildRanges(certBytes, 0)
    if (certChildren.isEmpty()) throw RepackVerifyException("empty certificate")
    val tbsRange = certChildren[0]
    val tbsChildren = derChildRanges(certBytes, tbsRange.first)
    if (tbsChildren.size < 4) throw RepackVerifyException("certificate too short")
    var index = 0
    val firstTag = certBytes[tbsChildren[0].first].toInt() and 0xFF
    if (firstTag == 0xA0) index = 1
    val serialRange = tbsChildren[index]
    val issuerRange = tbsChildren[index + 2]
    val serialTlv = certBytes.copyOfRange(serialRange.first, serialRange.last + 1)
    val issuerTlv = certBytes.copyOfRange(issuerRange.first, issuerRange.last + 1)
    return issuerTlv to serialTlv
}

// ------------------------------------------------------------------
// Build the .RSA signature block (PKCS#7 SignedData)
// ------------------------------------------------------------------

/** Build the PKCS#7 SignedData block signing [sfBytes] with [key]:
 *  RSA PKCS1 v1.5 + SHA-256 over the .SF bytes directly (no
 *  authenticated attributes, exactly like apksigner). */
fun buildJarSignatureBlock(sfBytes: ByteArray, key: RepackSigningKey): ByteArray {
    val certBytes = key.certificate.encoded
    val (issuerTlv, serialTlv) = x509IssuerAndSerial(certBytes)
    val signature = try {
        val signer = Signature.getInstance("SHA256withRSA")
        signer.initSign(key.privateKey)
        signer.update(sfBytes)
        signer.sign()
    } catch (e: Exception) {
        throw RepackSignException("v1 signing failed: ${e.message}")
    }
    val signerInfo = derSequence(
        derInteger(byteArrayOf(1)),
        derSequence(issuerTlv, serialTlv),
        sha256AlgorithmId(),
        rsaAlgorithmId(),
        derOctetString(signature)
    )
    val signedData = derSequence(
        derInteger(byteArrayOf(1)),
        derSet(sha256AlgorithmId()),
        derSequence(OID_DATA),
        derContext0(certBytes),
        derSet(signerInfo)
    )
    return derSequence(OID_SIGNED_DATA, derContext0(signedData))
}

// ------------------------------------------------------------------
// Verify a v1 signature in an APK (the repack self-check)
// ------------------------------------------------------------------

private data class ParsedJarSignatureFile(
    val manifestDigest: ByteArray,
    val sections: List<JarManifestSectionDigest>
)

private data class JarManifestSectionDigest(val name: String, val digest: ByteArray)

private fun parseJarSignatureFile(sfBytes: ByteArray): ParsedJarSignatureFile {
    val sections = splitJarManifestSections(sfBytes)
    if (sections.isEmpty()) throw RepackVerifyException("empty .SF file")
    val main = parseJarManifestAttributes(sections[0])
    val manifestDigestBase64 = main["SHA-256-Digest-Manifest"]
        ?: throw RepackVerifyException(".SF has no manifest digest")
    val manifestDigest = try {
        Base64.getDecoder().decode(manifestDigestBase64)
    } catch (e: IllegalArgumentException) {
        throw RepackVerifyException(".SF manifest digest is not base64")
    }
    val sectionDigests = ArrayList<JarManifestSectionDigest>()
    for (section in sections.drop(1)) {
        val attrs = parseJarManifestAttributes(section)
        val name = attrs["Name"] ?: continue
        val digestBase64 = attrs["SHA-256-Digest"] ?: continue
        val digest = try {
            Base64.getDecoder().decode(digestBase64)
        } catch (e: IllegalArgumentException) {
            throw RepackVerifyException(".SF section digest is not base64")
        }
        sectionDigests.add(JarManifestSectionDigest(name, digest))
    }
    return ParsedJarSignatureFile(manifestDigest, sectionDigests)
}

/** The certificate and the RSA signature out of a PKCS#7
 *  SignedData block. */
internal fun parseJarSignatureBlock(rsaBytes: ByteArray): Pair<X509Certificate, ByteArray> {
    val contentChildren = derChildRanges(rsaBytes, 0)
    if (contentChildren.size != 2) {
        throw RepackVerifyException("signature block is not a ContentInfo")
    }
    // The [0] element is EXPLICIT: its single child is the
    // SignedData SEQUENCE, whose children are the SignedData fields.
    val signedDataWrapperRange = contentChildren[1]
    val signedDataWrapperChildren = derChildRanges(rsaBytes, signedDataWrapperRange.first)
    if (signedDataWrapperChildren.size != 1) {
        throw RepackVerifyException("signature block has no SignedData")
    }
    val signedDataRange = signedDataWrapperChildren[0]
    val signedDataChildren = derChildRanges(rsaBytes, signedDataRange.first)
    if (signedDataChildren.size != 5) {
        throw RepackVerifyException("signature block has no SignedData")
    }
    // certificates [0]: its content is the certificate bytes.
    val certsRange = signedDataChildren[3]
    val certsHeader = derReadHeader(rsaBytes, certsRange.first)
    val certStart = certsRange.first + certsHeader.headerLength
    val certHeader = derReadHeader(rsaBytes, certStart)
    val certBytes = rsaBytes.copyOfRange(certStart, certStart + certHeader.totalLength)
    val certificate = try {
        CertificateFactory.getInstance("X.509")
            .generateCertificate(certBytes.inputStream()) as X509Certificate
    } catch (e: Exception) {
        throw RepackVerifyException("bad certificate in v1 signature block")
    }
    // signerInfos SET: first SignerInfo, fifth child is the signature.
    val signerInfosRange = signedDataChildren[4]
    val signerInfoRanges = derChildRanges(rsaBytes, signerInfosRange.first)
    if (signerInfoRanges.isEmpty()) {
        throw RepackVerifyException("signature block has no signer")
    }
    val signerInfoChildren = derChildRanges(rsaBytes, signerInfoRanges[0].first)
    if (signerInfoChildren.size != 5) {
        throw RepackVerifyException("signer info is not the expected shape")
    }
    val signatureRange = signerInfoChildren[4]
    val signatureHeader = derReadHeader(rsaBytes, signatureRange.first)
    val signature = rsaBytes.copyOfRange(
        signatureRange.first + signatureHeader.headerLength,
        signatureRange.first + signatureHeader.totalLength
    )
    return certificate to signature
}

/**
 * Verify the v1 (JAR) signature of [apkFile] end to end: every
 * non-signature file entry has a MANIFEST.MF section whose digest
 * matches its data, the .SF manifest digest and every per-section
 * digest match, and the RSA signature over the .SF bytes verifies
 * against the certificate in the .RSA block. Returns that
 * certificate (callers compare it with the v2 certificate).
 * Throws [RepackVerifyException] on any mismatch.
 */
fun verifyJarSignature(apkFile: File): X509Certificate {
    val zipFile: ZipFile = try {
        ZipFile(apkFile)
    } catch (e: Exception) {
        throw RepackVerifyException("could not open APK: ${e.message}")
    }
    try {
        val manifestEntry = zipFile.getEntry(JAR_MANIFEST_NAME)
            ?: throw RepackVerifyException("no MANIFEST.MF")
        val sfEntry = zipFile.getEntry(JAR_SIGNATURE_FILE_NAME)
            ?: throw RepackVerifyException("no .SF signature file")
        val rsaEntry = zipFile.getEntry(JAR_SIGNATURE_BLOCK_NAME)
            ?: throw RepackVerifyException("no .RSA signature block")
        val manifestBytes = zipFile.getInputStream(manifestEntry).readBytes()
        val sfBytes = zipFile.getInputStream(sfEntry).readBytes()
        val rsaBytes = zipFile.getInputStream(rsaEntry).readBytes()
        val sections = splitJarManifestSections(manifestBytes)
        if (sections.isEmpty()) throw RepackVerifyException("empty MANIFEST.MF")
        val main = parseJarManifestAttributes(sections[0])
        if (main["Manifest-Version"] != "1.0") {
            throw RepackVerifyException("MANIFEST.MF has no Manifest-Version: 1.0")
        }
        val manifestSections = ArrayList<JarManifestSection>()
        val manifestDigests = HashMap<String, ByteArray>()
        for (section in sections.drop(1)) {
            val attrs = parseJarManifestAttributes(section)
            val name = attrs["Name"]
                ?: throw RepackVerifyException("MANIFEST.MF section without a name")
            val digestBase64 = attrs["SHA-256-Digest"]
                ?: throw RepackVerifyException("MANIFEST.MF section without a digest")
            val digest = try {
                Base64.getDecoder().decode(digestBase64)
            } catch (e: IllegalArgumentException) {
                throw RepackVerifyException("MANIFEST.MF digest is not base64")
            }
            if (manifestDigests.put(name, digest) != null) {
                throw RepackVerifyException("duplicate MANIFEST.MF entry: $name")
            }
            manifestSections.add(JarManifestSection(name, section))
        }
        val zipNames = HashSet<String>()
        val entries = zipFile.entries().toList()
        for (entry in entries) {
            zipNames.add(entry.name)
            if (entry.isDirectory) continue
            if (isJarSignatureEntry(entry.name)) continue
            val data = zipFile.getInputStream(entry).readBytes()
            val digest = sha256Bytes(data)
            val listed = manifestDigests[entry.name]
                ?: throw RepackVerifyException("entry ${entry.name} is not in MANIFEST.MF")
            if (!digest.contentEquals(listed)) {
                throw RepackVerifyException("MANIFEST.MF digest mismatch for ${entry.name}")
            }
        }
        for (section in manifestSections) {
            if (section.name !in zipNames) {
                throw RepackVerifyException("MANIFEST.MF lists missing entry ${section.name}")
            }
        }
        val sf = parseJarSignatureFile(sfBytes)
        if (!sf.manifestDigest.contentEquals(sha256Bytes(manifestBytes))) {
            throw RepackVerifyException(".SF manifest digest does not match MANIFEST.MF")
        }
        val sfDigests = sf.sections.associateBy { it.name }
        for (section in manifestSections) {
            val listed = sfDigests[section.name]
                ?: throw RepackVerifyException(".SF has no section for ${section.name}")
            if (!listed.digest.contentEquals(sha256Bytes(section.bytes))) {
                throw RepackVerifyException(".SF digest mismatch for ${section.name}")
            }
        }
        val (certificate, signature) = parseJarSignatureBlock(rsaBytes)
        val verified = try {
            val verifier = Signature.getInstance("SHA256withRSA")
            verifier.initVerify(certificate)
            verifier.update(sfBytes)
            verifier.verify(signature)
        } catch (e: Exception) {
            throw RepackVerifyException("v1 signature check failed: ${e.message}")
        }
        if (!verified) throw RepackVerifyException("v1 RSA signature does not verify")
        return certificate
    } catch (e: RepackVerifyException) {
        throw e
    } catch (e: Exception) {
        throw RepackVerifyException("could not verify v1 signature: ${e.message}")
    } finally {
        zipFile.close()
    }
}

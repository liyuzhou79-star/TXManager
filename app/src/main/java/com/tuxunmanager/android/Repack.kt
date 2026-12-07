package com.tuxunmanager.android

import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream
import java.io.InputStream
import java.io.OutputStream
import java.io.RandomAccessFile
import java.security.KeyStore
import java.security.MessageDigest
import java.security.PrivateKey
import java.security.Signature
import java.security.cert.CertificateFactory
import java.security.cert.X509Certificate
import java.util.Calendar
import java.util.zip.CRC32
import java.util.zip.Deflater
import java.util.zip.DeflaterOutputStream
import java.util.zip.ZipEntry
import java.util.zip.ZipFile
import java.util.zip.ZipInputStream
import kotlin.math.min

// Repack + re-sign install (v0.1.11): take the edited working copies
// (resources.arsc / AndroidManifest.xml, v0.1.7-v0.1.10) and put them
// back into the APK, re-sign it with APK Signature Scheme v2, and hand
// the new APK to the system installer. Pure Kotlin, no third-party
// libraries; the v2 digest construction was verified byte-for-byte
// against the v2 digest apksigner stored in the v0.1.10 release APK
// before this file was written.

open class RepackException(message: String) : Exception(message)
class RepackReadException(message: String) : RepackException(message)
class RepackWriteException(message: String) : RepackException(message)
class RepackSignException(message: String) : RepackException(message)
class RepackVerifyException(message: String) : RepackException(message)

// ------------------------------------------------------------------
// Working copies and change journal
// ------------------------------------------------------------------

enum class RepackFile { ARSC, MANIFEST, DEX }

/** One recorded edit: which file, which item, old value -> new value.
 *  [itemKey] is stable across re-edits ("pool:<index>" for a pool
 *  string, "field:<name>" for a numeric attribute,
 *  "<dex entry>:<string index>" for a dex string); [label] is the
 *  human-readable name shown in the change list. */
data class RepackChange(
    val file: RepackFile,
    val itemKey: String,
    val label: String,
    val oldValue: String,
    val newValue: String
)

private fun workingCopyKey(apkFile: File): String {
    val key = (apkFile.absolutePath + "|" + apkFile.length() + "|" + apkFile.lastModified())
        .hashCode().toLong() and 0xFFFFFFFFL
    return "%08x".format(key)
}

/** Path of the extracted resources.arsc working copy for [apkFile].
 *  Same key scheme as the viewers have used since v0.1.7. */
fun arscWorkingCopyFile(cacheDir: File, apkFile: File): File {
    val dir = File(cacheDir, "arsc-view").apply { mkdirs() }
    return File(dir, "resources-${workingCopyKey(apkFile)}.arsc")
}

/** Path of the extracted AndroidManifest.xml working copy. */
fun manifestWorkingCopyFile(cacheDir: File, apkFile: File): File {
    val dir = File(cacheDir, "manifest-view").apply { mkdirs() }
    return File(dir, "AndroidManifest-${workingCopyKey(apkFile)}.xml")
}

/** Path of the extracted dex working copy for one entry of
 *  [apkFile] (v0.1.39). The entry name is part of the file name: a
 *  dex has several entries, and each keeps its own copy. This is a
 *  different file from the one DexViewer extracts on every open
 *  (that one is overwritten each time and would wipe edits). */
fun dexWorkingCopyFile(cacheDir: File, apkFile: File, entryName: String): File {
    val dir = File(cacheDir, "dex-view").apply { mkdirs() }
    val safe = entryName.replace('/', '_')
    return File(dir, "dex-${workingCopyKey(apkFile)}-$safe")
}

/** Extract one dex entry out of the APK into its working copy on
 *  first use; later calls reuse the copy so edits survive leaving
 *  the page. Throws DexParseException when the APK has no such
 *  entry. */
fun resolveDexWorkingCopy(cacheDir: File, apkFile: File, entryName: String): File {
    val out = dexWorkingCopyFile(cacheDir, apkFile, entryName)
    if (!out.exists()) {
        ZipFile(apkFile).use { zip ->
            val entry = zip.getEntry(entryName)
                ?: throw DexParseException("dex entry not found in archive")
            zip.getInputStream(entry).use { input ->
                out.outputStream().use { output -> input.copyTo(output) }
            }
        }
    }
    return out
}

/** Extract resources.arsc out of the APK into its working copy on
 *  first use; later calls reuse the copy so edits survive leaving
 *  the page. Throws ArscParseException when the APK has no arsc. */
fun resolveArscWorkingCopy(cacheDir: File, apkFile: File): File {
    val out = arscWorkingCopyFile(cacheDir, apkFile)
    if (!out.exists()) {
        ZipFile(apkFile).use { zip ->
            val entry = zip.getEntry("resources.arsc")
                ?: throw ArscParseException("resources.arsc not found in archive")
            zip.getInputStream(entry).use { input ->
                out.outputStream().use { output -> input.copyTo(output) }
            }
        }
    }
    return out
}

/** Extract AndroidManifest.xml out of the APK into its working copy
 *  on first use. Throws ManifestParseException when missing. */
fun resolveManifestWorkingCopy(cacheDir: File, apkFile: File): File {
    val out = manifestWorkingCopyFile(cacheDir, apkFile)
    if (!out.exists()) {
        ZipFile(apkFile).use { zip ->
            val entry = zip.getEntry("AndroidManifest.xml")
                ?: throw ManifestParseException("AndroidManifest.xml not found in archive")
            zip.getInputStream(entry).use { input ->
                out.outputStream().use { output -> input.copyTo(output) }
            }
        }
    }
    return out
}

/** The change journal next to a working copy. */
fun arscChangesFile(workingCopyFile: File): File =
    File(workingCopyFile.absolutePath + ".changes")

fun manifestChangesFile(workingCopyFile: File): File =
    File(workingCopyFile.absolutePath + ".changes")

fun dexChangesFile(workingCopyFile: File): File =
    File(workingCopyFile.absolutePath + ".changes")

/** All dex change journals for [apkFile]: one per dex entry that
 *  has been edited. The entry name lives in the journal itself
 *  (each itemKey starts with "<entry>:"), so no name decoding is
 *  needed here. */
fun dexChangesFiles(cacheDir: File, apkFile: File): List<File> {
    val dir = File(cacheDir, "dex-view")
    if (!dir.isDirectory) return emptyList()
    val prefix = "dex-${workingCopyKey(apkFile)}-"
    return dir.listFiles { f ->
        f.isFile && f.name.startsWith(prefix) && f.name.endsWith(".changes")
    }?.sortedBy { it.name } ?: emptyList()
}

private fun escapeRepackField(value: String): String {
    val sb = StringBuilder(value.length)
    for (ch in value) {
        when (ch) {
            '\\' -> sb.append("\\\\")
            '\t' -> sb.append("\\t")
            '\n' -> sb.append("\\n")
            '\r' -> sb.append("\\r")
            else -> sb.append(ch)
        }
    }
    return sb.toString()
}

private fun unescapeRepackField(value: String): String {
    val sb = StringBuilder(value.length)
    var i = 0
    while (i < value.length) {
        val ch = value[i]
        if (ch == '\\' && i + 1 < value.length) {
            when (value[i + 1]) {
                '\\' -> sb.append('\\')
                't' -> sb.append('\t')
                'n' -> sb.append('\n')
                'r' -> sb.append('\r')
                else -> {
                    sb.append(ch)
                    sb.append(value[i + 1])
                }
            }
            i += 2
        } else {
            sb.append(ch)
            i++
        }
    }
    return sb.toString()
}

/** Append one successful edit to the journal. A failure to record
 *  never fails the edit itself: callers swallow it. */
fun recordRepackChange(changesFile: File, change: RepackChange) {
    val line = listOf(
        change.file.name,
        escapeRepackField(change.itemKey),
        escapeRepackField(change.label),
        escapeRepackField(change.oldValue),
        escapeRepackField(change.newValue)
    ).joinToString("\t") + "\n"
    changesFile.parentFile?.mkdirs()
    changesFile.appendText(line, Charsets.UTF_8)
}

/** Read the journal, collapsing repeat edits of the same item into
 *  one entry: the old value of the first edit, the new value (and
 *  label) of the latest. Empty when there is no journal. */
fun readRepackChanges(changesFile: File): List<RepackChange> {
    if (!changesFile.exists()) return emptyList()
    val merged = LinkedHashMap<Pair<RepackFile, String>, RepackChange>()
    for (rawLine in changesFile.readLines(Charsets.UTF_8)) {
        val parts = rawLine.split("\t")
        if (parts.size != 5) continue
        val file = try {
            RepackFile.valueOf(parts[0])
        } catch (_: IllegalArgumentException) {
            continue
        }
        val key = file to unescapeRepackField(parts[1])
        val change = RepackChange(
            file = file,
            itemKey = unescapeRepackField(parts[1]),
            label = unescapeRepackField(parts[2]),
            oldValue = unescapeRepackField(parts[3]),
            newValue = unescapeRepackField(parts[4])
        )
        val previous = merged[key]
        merged[key] = if (previous == null) {
            change
        } else {
            previous.copy(label = change.label, newValue = change.newValue)
        }
    }
    return merged.values.toList()
}

/** Clear the journal (used when the working copy is restored: the
 *  restore undoes every edit, so there is nothing left to list). */
fun clearRepackChanges(changesFile: File) {
    if (changesFile.exists()) changesFile.delete()
}

/** Whether this APK has any recorded edits (arsc, manifest or dex). */
fun hasRepackChanges(cacheDir: File, apkFile: File): Boolean {
    val arsc = readRepackChanges(arscChangesFile(arscWorkingCopyFile(cacheDir, apkFile)))
    if (arsc.isNotEmpty()) return true
    val manifest = readRepackChanges(
        manifestChangesFile(manifestWorkingCopyFile(cacheDir, apkFile))
    )
    if (manifest.isNotEmpty()) return true
    return dexChangesFiles(cacheDir, apkFile).any { readRepackChanges(it).isNotEmpty() }
}

/** The working copies that actually changed, or null when that file
 *  has no recorded edits. */
fun repackModifiedArsc(cacheDir: File, apkFile: File): File? {
    val copy = arscWorkingCopyFile(cacheDir, apkFile)
    if (!copy.exists()) return null
    if (readRepackChanges(arscChangesFile(copy)).isEmpty()) return null
    return copy
}

fun repackModifiedManifest(cacheDir: File, apkFile: File): File? {
    val copy = manifestWorkingCopyFile(cacheDir, apkFile)
    if (!copy.exists()) return null
    if (readRepackChanges(manifestChangesFile(copy)).isEmpty()) return null
    return copy
}

/** The dex entries that actually changed, as entry name -> working
 *  copy. The entry name comes from the journal (each itemKey starts
 *  with "<entry>:"), so entries are found even when the working
 *  copy file name was sanitized. */
fun repackModifiedDexFiles(cacheDir: File, apkFile: File): Map<String, File> {
    val out = LinkedHashMap<String, File>()
    for (changesFile in dexChangesFiles(cacheDir, apkFile)) {
        val changes = readRepackChanges(changesFile)
        if (changes.isEmpty()) continue
        val workingCopy = File(changesFile.absolutePath.removeSuffix(".changes"))
        if (!workingCopy.exists()) continue
        val entryName = changes.first().itemKey.substringBefore(':')
        out[entryName] = workingCopy
    }
    return out
}

/** Output file for a repack: same folder, "<name>-repacked.apk". */
fun repackOutputFile(originalApk: File): File {
    val name = originalApk.name
    val base = if (name.endsWith(".apk", ignoreCase = true)) {
        name.dropLast(4)
    } else {
        name
    }
    return File(originalApk.parentFile, "$base-repacked.apk")
}

/** Backup of the original APK: same folder, "<name>.txorig". Only
 *  created the first time; later repacks keep the first backup. */
fun repackBackupFile(originalApk: File): File =
    File(originalApk.absolutePath + ".txorig")

// ------------------------------------------------------------------
// Little-endian helpers
// ------------------------------------------------------------------

private fun u32leBytes(value: Int): ByteArray {
    return byteArrayOf(
        (value and 0xFF).toByte(),
        ((value shr 8) and 0xFF).toByte(),
        ((value shr 16) and 0xFF).toByte(),
        ((value shr 24) and 0xFF).toByte()
    )
}

private fun u64leBytes(value: Long): ByteArray {
    val out = ByteArray(8)
    for (i in 0..7) out[i] = ((value shr (8 * i)) and 0xFF).toByte()
    return out
}

private fun u16le(bytes: ByteArray, offset: Int): Int {
    return (bytes[offset].toInt() and 0xFF) or
        ((bytes[offset + 1].toInt() and 0xFF) shl 8)
}

private fun u32le(bytes: ByteArray, offset: Int): Long {
    return (bytes[offset].toLong() and 0xFF) or
        ((bytes[offset + 1].toLong() and 0xFF) shl 8) or
        ((bytes[offset + 2].toLong() and 0xFF) shl 16) or
        ((bytes[offset + 3].toLong() and 0xFF) shl 24)
}

private fun u64le(bytes: ByteArray, offset: Int): Long {
    var value = 0L
    for (i in 0..7) {
        value = value or ((bytes[offset + i].toLong() and 0xFF) shl (8 * i))
    }
    return value
}

/** Length-prefixed field: uint32-LE length + bytes. */
private fun lengthPrefixed(bytes: ByteArray): ByteArray {
    return u32leBytes(bytes.size) + bytes
}

// ------------------------------------------------------------------
// APK Signature Scheme v2
// ------------------------------------------------------------------

/** Digest algorithm SHA-256 and signature algorithm RSA PKCS1 v1.5
 *  with SHA-256 both carry ID 0x0103 in their own namespaces; both
 *  read off the v2 block of a real apksigner-signed APK. */
const val REPACK_DIGEST_ALGO_ID = 0x0103
const val REPACK_SIGN_ALGO_ID = 0x0103
private const val REPACK_V2_BLOCK_ID = 0x7109871a
private const val REPACK_CHUNK_SIZE = 0x100000
private const val REPACK_SIGNING_MAGIC = "APK Sig Block 42"

data class RepackSigningKey(
    val privateKey: PrivateKey,
    val certificate: X509Certificate
)

/** Load the test signing key (the same keystore CI uses for this
 *  app: PKCS12, alias "tuxuntest"). The keystore is a committed
 *  throwaway test key, not a secret. */
fun loadRepackSigningKey(keystoreStream: InputStream, password: CharArray): RepackSigningKey {
    try {
        val ks = KeyStore.getInstance("PKCS12")
        ks.load(keystoreStream, password)
        val entry = ks.getEntry(
            "tuxuntest",
            KeyStore.PasswordProtection(password)
        ) as? KeyStore.PrivateKeyEntry
            ?: throw RepackSignException("test key not found in keystore")
        val cert = entry.certificate as? X509Certificate
            ?: throw RepackSignException("certificate is not X.509")
        return RepackSigningKey(entry.privateKey, cert)
    } catch (e: RepackSignException) {
        throw e
    } catch (e: Exception) {
        throw RepackSignException("could not load test key: ${e.message}")
    }
}

private fun sha256Digest(): MessageDigest = MessageDigest.getInstance("SHA-256")

private fun chunkDigest(md: MessageDigest, chunk: ByteArray, length: Int): ByteArray {
    md.reset()
    md.update(0xA5.toByte())
    md.update(u32leBytes(length))
    md.update(chunk, 0, length)
    return md.digest()
}

private fun digestsDigest(md: MessageDigest, digests: List<ByteArray>): ByteArray {
    md.reset()
    md.update(0x5A.toByte())
    md.update(u32leBytes(digests.size))
    for (digest in digests) md.update(digest)
    return md.digest()
}

private fun chunkDigestsOfBytes(data: ByteArray, md: MessageDigest): List<ByteArray> {
    val out = ArrayList<ByteArray>()
    var offset = 0
    while (offset < data.size) {
        val length = min(REPACK_CHUNK_SIZE, data.size - offset)
        val chunk = data.copyOfRange(offset, offset + length)
        out.add(chunkDigest(md, chunk, length))
        offset += length
    }
    // An empty section still contributes one chunk digest (of the
    // empty chunk): the digest construction always has at least one
    // chunk per section. A zero-length range produces no chunks
    // here; callers pass non-empty sections (EOCD is never empty).
    return out
}

private fun chunkDigestsOfRange(
    raf: RandomAccessFile,
    start: Long,
    length: Long,
    md: MessageDigest
): List<ByteArray> {
    val out = ArrayList<ByteArray>()
    val buffer = ByteArray(REPACK_CHUNK_SIZE)
    var remaining = length
    var position = start
    while (remaining > 0) {
        val toRead = min(REPACK_CHUNK_SIZE.toLong(), remaining).toInt()
        raf.seek(position)
        var read = 0
        while (read < toRead) {
            val n = raf.read(buffer, read, toRead - read)
            if (n < 0) break
            read += n
        }
        if (read == 0) break
        out.add(chunkDigest(md, buffer, read))
        position += read
        remaining -= read
    }
    return out
}

/**
 * Content digest over an APK file: the three sections (bytes before
 * the Central Directory, the Central Directory, the End of Central
 * Directory record) are each split into 1 MiB chunks; every chunk
 * digests as SHA-256(0xA5 || chunk length || chunk); all chunk
 * digests, in section order, are digested once more as
 * SHA-256(0x5A || chunk count || chunk digests). [eocdCdOffset] is
 * the Central Directory offset written into the EOCD for the
 * digest: the offset as if the signing block were not there, i.e.
 * the unsigned offset when signing, and the stored offset minus
 * the block size when verifying.
 */
fun computeRepackContentDigest(
    apkFile: File,
    beforeCdLength: Long,
    cdOffset: Long,
    eocdOffset: Long,
    eocdCdOffset: Long
): ByteArray {
    val md = sha256Digest()
    val all = ArrayList<ByteArray>()
    RandomAccessFile(apkFile, "r").use { raf ->
        all += chunkDigestsOfRange(raf, 0, beforeCdLength, md)
        all += chunkDigestsOfRange(raf, cdOffset, eocdOffset - cdOffset, md)
        val eocdLength = (apkFile.length() - eocdOffset).toInt()
        if (eocdLength < 22) throw RepackReadException("end of central directory too short")
        val eocd = ByteArray(eocdLength)
        raf.seek(eocdOffset)
        raf.readFully(eocd)
        val offset = eocdCdOffset.toInt()
        eocd[16] = (offset and 0xFF).toByte()
        eocd[17] = ((offset shr 8) and 0xFF).toByte()
        eocd[18] = ((offset shr 16) and 0xFF).toByte()
        eocd[19] = ((offset shr 24) and 0xFF).toByte()
        all += chunkDigestsOfBytes(eocd, md)
    }
    return digestsDigest(md, all)
}

/** Same construction over in-memory sections (tests). */
fun computeRepackContentDigest(sections: List<ByteArray>): ByteArray {
    val md = sha256Digest()
    val all = ArrayList<ByteArray>()
    for (section in sections) all += chunkDigestsOfBytes(section, md)
    return digestsDigest(md, all)
}

data class ApkZipLayout(
    val cdOffset: Long,
    val cdSize: Long,
    val eocdOffset: Long,
    val fileSize: Long
)

/** Find the End of Central Directory record and read the Central
 *  Directory offset/size out of it. */
fun findApkZipLayout(apkFile: File): ApkZipLayout {
    val size = apkFile.length()
    if (size < 22) throw RepackReadException("file too small to be an APK")
    RandomAccessFile(apkFile, "r").use { raf ->
        val tailLength = min(size, 65557L + 22).toInt()
        val tail = ByteArray(tailLength)
        raf.seek(size - tailLength)
        raf.readFully(tail)
        var i = tailLength - 22
        while (i >= 0) {
            if (tail[i] == 'P'.code.toByte() && tail[i + 1] == 'K'.code.toByte() &&
                tail[i + 2] == 5.toByte() && tail[i + 3] == 6.toByte()
            ) {
                val commentLength = u16le(tail, i + 20)
                if (i + 22 + commentLength == tailLength) {
                    val eocdOffset = size - tailLength + i
                    val cdSize = u32le(tail, i + 12)
                    val cdOffset = u32le(tail, i + 16)
                    return ApkZipLayout(cdOffset, cdSize, eocdOffset, size)
                }
            }
            i--
        }
    }
    throw RepackReadException("no end of central directory record")
}

/** signedData for one signer: digests, certificates, no additional
 *  attributes. */
fun buildRepackSignedData(digest: ByteArray, key: RepackSigningKey): ByteArray {
    val digestEntry = lengthPrefixed(
        u32leBytes(REPACK_DIGEST_ALGO_ID) + u32leBytes(digest.size) + digest
    )
    val digests = lengthPrefixed(digestEntry)
    val certBytes = key.certificate.encoded
    val certs = lengthPrefixed(lengthPrefixed(certBytes))
    val attributes = lengthPrefixed(ByteArray(0))
    return digests + certs + attributes
}

fun signRepackData(data: ByteArray, key: RepackSigningKey): ByteArray {
    return try {
        val signer = Signature.getInstance("SHA256withRSA")
        signer.initSign(key.privateKey)
        signer.update(data)
        signer.sign()
    } catch (e: Exception) {
        throw RepackSignException("signing failed: ${e.message}")
    }
}

/** The full APK Signing Block (with framing and magic) holding one
 *  v2 signer. [signature] must be the RSA signature over
 *  [signedData]; pass 256 zero bytes for the size-measuring pass. */
fun buildRepackSigningBlock(
    signedData: ByteArray,
    signature: ByteArray,
    key: RepackSigningKey
): ByteArray {
    val signatureEntry = lengthPrefixed(
        u32leBytes(REPACK_SIGN_ALGO_ID) + u32leBytes(signature.size) + signature
    )
    val signatures = lengthPrefixed(signatureEntry)
    val publicKey = lengthPrefixed(key.certificate.publicKey.encoded)
    // A signer is itself a length-prefixed field, and the signers
    // sequence wraps it in one more length prefix: two levels, not
    // one (a missing level here misaligns every field after it).
    val signer = lengthPrefixed(signedData) + signatures + publicKey
    val signerField = lengthPrefixed(signer)
    val signers = lengthPrefixed(signerField)
    val pairValue = signers
    val pairLength = 4L + pairValue.size
    val pair = u64leBytes(pairLength) + u32leBytes(REPACK_V2_BLOCK_ID) + pairValue
    val blockSize = pair.size.toLong() + 8 + 16
    val out = ByteArrayOutputStream()
    out.write(u64leBytes(blockSize))
    out.write(pair)
    out.write(u64leBytes(blockSize))
    out.write(REPACK_SIGNING_MAGIC.toByteArray(Charsets.UTF_8))
    return out.toByteArray()
}

private fun copyRange(
    raf: RandomAccessFile,
    start: Long,
    length: Long,
    out: FileOutputStream
) {
    val buffer = ByteArray(8192)
    var remaining = length
    var position = start
    raf.seek(position)
    while (remaining > 0) {
        val toRead = min(8192L, remaining).toInt()
        val read = raf.read(buffer, 0, toRead)
        if (read < 0) break
        out.write(buffer, 0, read)
        position += read
        remaining -= read
    }
}

/**
 * Sign an unsigned APK (a plain zip) with v2 and write the signed
 * APK to [outputFile]. The signing block is inserted before the
 * Central Directory and the EOCD's Central Directory offset is
 * adjusted by the block size.
 */
fun signRepackApk(unsignedApk: File, outputFile: File, key: RepackSigningKey) {
    val layout = findApkZipLayout(unsignedApk)
    // Size-measuring pass: digest and signature lengths are fixed
    // (32 and 256 bytes), so the block size does not depend on the
    // real values.
    val placeholderData = buildRepackSignedData(ByteArray(32), key)
    val placeholderBlock = buildRepackSigningBlock(
        placeholderData, ByteArray(256), key
    )
    val blockSize = placeholderBlock.size.toLong()
    // The EOCD in the digest carries the Central Directory offset
    // as if the signing block were not there: the unsigned offset.
    // (The verifier recomputes it as stored offset minus block
    // size, which lands on the same number.)
    val digest = computeRepackContentDigest(
        unsignedApk,
        beforeCdLength = layout.cdOffset,
        cdOffset = layout.cdOffset,
        eocdOffset = layout.eocdOffset,
        eocdCdOffset = layout.cdOffset
    )
    val signedData = buildRepackSignedData(digest, key)
    val signature = signRepackData(signedData, key)
    val block = buildRepackSigningBlock(signedData, signature, key)
    if (block.size.toLong() != blockSize) {
        throw RepackSignException("signing block size changed between passes")
    }
    try {
        RandomAccessFile(unsignedApk, "r").use { raf ->
            FileOutputStream(outputFile).use { out ->
                copyRange(raf, 0, layout.cdOffset, out)
                out.write(block)
                copyRange(raf, layout.cdOffset, layout.eocdOffset - layout.cdOffset, out)
                val eocdLength = (layout.fileSize - layout.eocdOffset).toInt()
                val eocd = ByteArray(eocdLength)
                raf.seek(layout.eocdOffset)
                raf.readFully(eocd)
                val newCdOffset = (layout.cdOffset + blockSize).toInt()
                eocd[16] = (newCdOffset and 0xFF).toByte()
                eocd[17] = ((newCdOffset shr 8) and 0xFF).toByte()
                eocd[18] = ((newCdOffset shr 16) and 0xFF).toByte()
                eocd[19] = ((newCdOffset shr 24) and 0xFF).toByte()
                out.write(eocd)
            }
        }
    } catch (e: RepackSignException) {
        throw e
    } catch (e: Exception) {
        throw RepackWriteException("could not write signed APK: ${e.message}")
    }
}

/** Parsed v2 signature block, exposed for tests and diagnostics. */
internal data class RepackV2Info(
    val signedData: ByteArray,
    val signature: ByteArray,
    val certificate: X509Certificate,
    val storedDigest: ByteArray,
    val blockSize: Long,
    val cdOffset: Long,
    val eocdOffset: Long
)

internal fun parseRepackV2Block(apkFile: File): RepackV2Info {
    val layout = findApkZipLayout(apkFile)
    RandomAccessFile(apkFile, "r").use { raf ->
        if (layout.cdOffset < 24) throw RepackVerifyException("no room for a signing block")
        val footer = ByteArray(24)
        raf.seek(layout.cdOffset - 24)
        raf.readFully(footer)
        val magic = String(footer, 8, 16, Charsets.UTF_8)
        if (magic != REPACK_SIGNING_MAGIC) {
            throw RepackVerifyException("no APK signing block found")
        }
        val blockSizeValue = u64le(footer, 0)
        val footprint = blockSizeValue + 8
        val blockStart = layout.cdOffset - footprint
        if (blockStart < 0) throw RepackVerifyException("signing block out of bounds")
        val pairsLength = (layout.cdOffset - 24 - (blockStart + 8)).toInt()
        val pairs = ByteArray(pairsLength)
        raf.seek(blockStart + 8)
        raf.readFully(pairs)
        var v2: ByteArray? = null
        var pos = 0
        while (pos + 8 <= pairs.size) {
            val pairLength = u64le(pairs, pos)
            if (pairLength < 4 || pos + 8 + pairLength > pairs.size) break
            val pairId = u32le(pairs, pos + 8).toInt()
            if (pairId == REPACK_V2_BLOCK_ID) {
                v2 = pairs.copyOfRange(pos + 12, (pos + 8 + pairLength).toInt())
            }
            pos += (8 + pairLength).toInt()
        }
        val v2value = v2 ?: throw RepackVerifyException("no v2 signature block found")
        // A malformed v2 value (bad length fields) must fail as a
        // verification failure, not as a raw index error (v0.1.96
        // probe): every structural failure here is a mismatch.
        try {
            // signers sequence -> first signer
            val signersLength = u32le(v2value, 0).toInt()
            val signers = v2value.copyOfRange(4, 4 + signersLength)
            val signerLength = u32le(signers, 0).toInt()
            val signer = signers.copyOfRange(4, 4 + signerLength)
            var offset = 0
            val signedDataLength = u32le(signer, offset).toInt()
            val signedData = signer.copyOfRange(offset + 4, offset + 4 + signedDataLength)
            offset += 4 + signedDataLength
            val signaturesLength = u32le(signer, offset).toInt()
            val signatures = signer.copyOfRange(offset + 4, offset + 4 + signaturesLength)
            // digests inside signedData
            val digestsLength = u32le(signedData, 0).toInt()
            val digests = signedData.copyOfRange(4, 4 + digestsLength)
            val digestEntryLength = u32le(digests, 0).toInt()
            val digestEntry = digests.copyOfRange(4, 4 + digestEntryLength)
            val digestAlgoId = u32le(digestEntry, 0).toInt()
            if (digestAlgoId != REPACK_DIGEST_ALGO_ID) {
                throw RepackVerifyException("unexpected digest algorithm 0x${digestAlgoId.toString(16)}")
            }
            val digestLength = u32le(digestEntry, 4).toInt()
            val storedDigest = digestEntry.copyOfRange(8, 8 + digestLength)
            // certificates inside signedData
            var certOffset = 4 + digestsLength
            val certsLength = u32le(signedData, certOffset).toInt()
            val certs = signedData.copyOfRange(certOffset + 4, certOffset + 4 + certsLength)
            val certLength = u32le(certs, 0).toInt()
            val certBytes = certs.copyOfRange(4, 4 + certLength)
            val certificate = try {
                CertificateFactory.getInstance("X.509")
                    .generateCertificate(ByteArrayInputStream(certBytes)) as X509Certificate
            } catch (e: Exception) {
                throw RepackVerifyException("bad certificate in signature block")
            }
            // signatures sequence -> first entry
            val sigEntryLength = u32le(signatures, 0).toInt()
            val sigEntry = signatures.copyOfRange(4, 4 + sigEntryLength)
            val sigAlgoId = u32le(sigEntry, 0).toInt()
            if (sigAlgoId != REPACK_SIGN_ALGO_ID) {
                throw RepackVerifyException("unexpected signature algorithm 0x${sigAlgoId.toString(16)}")
            }
            val sigLength = u32le(sigEntry, 4).toInt()
            val signature = sigEntry.copyOfRange(8, 8 + sigLength)
            return RepackV2Info(
                signedData, signature, certificate, storedDigest,
                footprint, layout.cdOffset, layout.eocdOffset
            )
        } catch (e: RepackVerifyException) {
            throw e
        } catch (e: IndexOutOfBoundsException) {
            throw RepackVerifyException("malformed v2 signature block")
        } catch (e: IllegalArgumentException) {
            throw RepackVerifyException("malformed v2 signature block")
        }
    }
}

/**
 * Verify a signed APK end to end: recompute the v2 content digest
 * and compare it with the stored one, then verify the RSA signature
 * over the signed data with the certificate's public key. Throws
 * [RepackVerifyException] on any mismatch.
 */
fun verifyRepackApk(apkFile: File) {
    val parsed = parseRepackV2Block(apkFile)
    val digest = computeRepackContentDigest(
        apkFile,
        beforeCdLength = parsed.cdOffset - parsed.blockSize,
        cdOffset = parsed.cdOffset,
        eocdOffset = parsed.eocdOffset,
        eocdCdOffset = parsed.cdOffset - parsed.blockSize
    )
    if (!digest.contentEquals(parsed.storedDigest)) {
        throw RepackVerifyException("content digest does not match the signature block")
    }
    val verifier = try {
        val signature = Signature.getInstance("SHA256withRSA")
        signature.initVerify(parsed.certificate)
        signature.update(parsed.signedData)
        signature.verify(parsed.signature)
    } catch (e: Exception) {
        throw RepackVerifyException("signature check failed: ${e.message}")
    }
    if (!verifier) throw RepackVerifyException("RSA signature does not verify")
}

// ------------------------------------------------------------------
// Rebuild the zip, then sign it
// ------------------------------------------------------------------

private fun isOldSignatureEntry(name: String): Boolean {
    if (!name.startsWith("META-INF/")) return false
    val leaf = name.substringAfterLast('/')
    return leaf == "MANIFEST.MF" || leaf.endsWith(".SF") ||
        leaf.endsWith(".RSA") || leaf.endsWith(".DSA") || leaf.endsWith(".EC")
}

// ------------------------------------------------------------------
// zipalign: 4-byte alignment of STORED entries (v0.1.36)
// ------------------------------------------------------------------

/** zipalign alignment: entry data starts on a 4-byte boundary. */
const val ZIP_ALIGN_BYTES = 4

/** zipalign page alignment (-P 16): a .so under lib/ starts its
 *  data on a 16 KiB boundary. */
const val ZIP_PAGE_ALIGN_BYTES = 16384

/** Zero bytes to append to a local header's extra field so the entry
 *  data starts on an [alignment]-byte boundary (4 by default).
 *  [dataOffset] is where the data would start without the padding:
 *  already aligned means 0, one short means alignment - 1. */
fun zipAlignPadding(dataOffset: Long, alignment: Int = ZIP_ALIGN_BYTES): Int {
    val remainder = (dataOffset % alignment).toInt()
    return if (remainder == 0) 0 else alignment - remainder
}

/** Whether this entry's data must be page-aligned (zipalign -P 16):
 *  an uncompressed (.so) under lib/. DEFLATED .so entries are not
 *  checked by zipalign, and neither are non-.so entries under lib/
 *  or .so files elsewhere — those stay 4-byte aligned. Directory
 *  entries end in "/" and never match. */
fun isSoPageAlignEntry(name: String, method: Int): Boolean {
    return method == ZipEntry.STORED &&
        name.startsWith("lib/") && name.endsWith(".so")
}

private fun dosTimeOf(millis: Long): Int {
    if (millis <= 0) return 0
    val cal = Calendar.getInstance()
    cal.timeInMillis = millis
    return (cal.get(Calendar.HOUR_OF_DAY) shl 11) or
        (cal.get(Calendar.MINUTE) shl 5) or
        (cal.get(Calendar.SECOND) / 2)
}

private fun dosDateOf(millis: Long): Int {
    // 1980-01-01 when there is no usable time.
    if (millis <= 0) return (1 shl 9) or (1 shl 5) or 1
    val cal = Calendar.getInstance()
    cal.timeInMillis = millis
    val year = (cal.get(Calendar.YEAR) - 1980).coerceIn(0, 127)
    return (year shl 9) or ((cal.get(Calendar.MONTH) + 1) shl 5) or
        cal.get(Calendar.DAY_OF_MONTH)
}

private fun writeLe16(out: OutputStream, value: Int) {
    out.write(value and 0xFF)
    out.write((value shr 8) and 0xFF)
}

private fun writeLe32(out: OutputStream, value: Long) {
    out.write((value and 0xFF).toInt())
    out.write(((value shr 8) and 0xFF).toInt())
    out.write(((value shr 16) and 0xFF).toInt())
    out.write(((value shr 24) and 0xFF).toInt())
}

/** One entry as written, for the central directory. The central
 *  extra is the original central extra, never the padded local one:
 *  zipalign does not mirror the padding into the central directory
 *  (a zipalign-aligned APK has 0 central extras out of 84). */
private data class WrittenZipEntry(
    val name: ByteArray,
    val flags: Int,
    val method: Int,
    val dosTime: Int,
    val dosDate: Int,
    val crc: Long,
    val compressedSize: Long,
    val size: Long,
    val centralExtra: ByteArray,
    val localHeaderOffset: Long
)

/** Local-header extra fields, read from the local headers (not the
 *  central directory: the two can differ — zipalign pads the local
 *  extra while the central one stays empty, and the .so page
 *  alignment padding lives in the local extra). Keyed by entry name;
 *  an entry missing from the map means "unreadable", and callers fall
 *  back to the central extra — which is what the old ZipOutputStream
 *  rebuild did. ZipInputStream parses local headers (and data
 *  descriptors) in file order, so this stays correct even for zips
 *  whose entries carry descriptors. */
internal fun readZipLocalExtras(apkFile: File): Map<String, ByteArray> {
    val out = LinkedHashMap<String, ByteArray>()
    try {
        FileInputStream(apkFile).use { raw ->
            ZipInputStream(raw).use { zin ->
                while (true) {
                    val entry = zin.getNextEntry() ?: break
                    if (!out.containsKey(entry.name)) {
                        out[entry.name] = entry.extra ?: ByteArray(0)
                    }
                    zin.closeEntry()
                }
            }
        }
    } catch (_: Exception) {
        return emptyMap()
    }
    return out
}

/** One entry's data offset, walked off the local headers. */
data class ZipEntryDataOffset(
    val name: String,
    val method: Int,
    val dataOffset: Long,
    val size: Long
)

/** Walk the local headers of [apkFile] and return every entry's data
 *  offset, in file order. The central directory supplies the
 *  compressed sizes (the local header's own size field is 0 when the
 *  entry carries a data descriptor). Throws RepackReadException when
 *  the local headers cannot be walked. */
fun zipEntryDataOffsets(apkFile: File): List<ZipEntryDataOffset> {
    val out = ArrayList<ZipEntryDataOffset>()
    val zipFile: ZipFile = try {
        ZipFile(apkFile)
    } catch (e: Exception) {
        throw RepackReadException("could not open APK: ${e.message}")
    }
    try {
        val cdEntries = zipFile.entries().toList()
        RandomAccessFile(apkFile, "r").use { raf ->
            val fileSize = apkFile.length()
            var pos = 0L
            for (cdEntry in cdEntries) {
                if (pos + 30 > fileSize) {
                    throw RepackReadException("truncated local header")
                }
                val header = ByteArray(30)
                raf.seek(pos)
                raf.readFully(header)
                if (!(header[0] == 'P'.code.toByte() &&
                        header[1] == 'K'.code.toByte() &&
                        header[2] == 3.toByte() && header[3] == 4.toByte())
                ) {
                    throw RepackReadException("bad local header signature")
                }
                val flags = u16le(header, 6)
                val method = u16le(header, 8)
                val localCsize = u32le(header, 18)
                val nameLen = u16le(header, 26)
                val extraLen = u16le(header, 28)
                if (pos + 30 + nameLen + extraLen > fileSize) {
                    throw RepackReadException("truncated local header")
                }
                val nameBytes = ByteArray(nameLen)
                raf.seek(pos + 30)
                raf.readFully(nameBytes)
                val name = String(nameBytes, Charsets.UTF_8)
                if (name != cdEntry.name) {
                    throw RepackReadException("local order does not match central directory")
                }
                val dataOffset = pos + 30 + nameLen + extraLen
                out.add(ZipEntryDataOffset(name, method, dataOffset, cdEntry.size))
                // Skip the data: the local size is 0 when a data
                // descriptor follows the data, so take the central
                // size then. A descriptor is 12 bytes without its
                // PK\x07\x08 signature, 16 with it.
                val hasDescriptor = (flags and 0x08) != 0
                val csize = if (hasDescriptor) cdEntry.compressedSize else localCsize
                pos = dataOffset + csize
                if (hasDescriptor) {
                    if (pos + 4 > fileSize) {
                        throw RepackReadException("truncated data descriptor")
                    }
                    val peek = ByteArray(4)
                    raf.seek(pos)
                    raf.readFully(peek)
                    pos += if (peek[0] == 'P'.code.toByte() &&
                        peek[1] == 'K'.code.toByte() &&
                        peek[2] == 7.toByte() && peek[3] == 8.toByte()
                    ) 16 else 12
                }
            }
        }
    } catch (e: RepackException) {
        throw e
    } catch (e: Exception) {
        throw RepackReadException("could not walk APK entries: ${e.message}")
    } finally {
        zipFile.close()
    }
    return out
}

/**
 * Check that every STORED file entry in [apkFile] starts its data on
 * a 4-byte boundary — the same check `zipalign -c -v 4` runs.
 * Directory entries carry no data and are skipped, as is every
 * DEFLATED entry (zipalign only aligns uncompressed data). Throws
 * [RepackVerifyException] on the first misaligned entry.
 */
fun verifyRepackAlignment(apkFile: File) {
    for (entry in zipEntryDataOffsets(apkFile)) {
        if (entry.method != ZipEntry.STORED) continue
        if (entry.name.endsWith("/")) continue
        if (entry.dataOffset % ZIP_ALIGN_BYTES != 0L) {
            throw RepackVerifyException(
                "entry ${entry.name} is not 4-byte aligned " +
                    "(data at ${entry.dataOffset})"
            )
        }
    }
}

/**
 * Check that every STORED .so entry under lib/ in [apkFile] starts its
 * data on a 16 KiB boundary — the same check
 * `zipalign -c -P 16 -v 4` runs on shared libraries. Other entries
 * are not this function's business (the 4-byte check above covers
 * them). Throws [RepackVerifyException] on the first misaligned
 * .so entry.
 */
fun verifyRepackPageAlignment(apkFile: File) {
    for (entry in zipEntryDataOffsets(apkFile)) {
        if (!isSoPageAlignEntry(entry.name, entry.method)) continue
        if (entry.dataOffset % ZIP_PAGE_ALIGN_BYTES != 0L) {
            throw RepackVerifyException(
                "entry ${entry.name} is not 16KB page aligned " +
                    "(data at ${entry.dataOffset})"
            )
        }
    }
}

/**
 * Rewrite [originalApk] into [unsignedOut]: same entry order, old
 * META-INF signatures dropped, resources.arsc / AndroidManifest.xml
 * replaced with the edited working copies when given. Compression
 * method, time and extra fields are kept per entry. STORED file
 * entries are aligned (zipalign): 4-byte boundaries, except .so
 * entries under lib/, whose data starts on a 16 KiB boundary (zipalign -P 16).
 * The local extra field keeps the original local extra and gains
 * zero bytes so the data starts on its boundary. The original APK is
 * only read, never written.
 *
 * When [signingKey] is given (v0.1.41), a v1 (JAR) signature is
 * written as well: MANIFEST.MF / TUXUNTES.SF / TUXUNTES.RSA,
 * appended at the end of the zip, DEFLATED, in that order — the
 * order apksigner writes them. The SHA-256 of every entry's
 * uncompressed data is collected while staging, so the manifest
 * needs no second pass over the files. The v1 files are DEFLATED,
 * so they need no alignment padding, and appending them last does
 * not move any STORED entry written before them.
 *
 * The zip is written by hand instead of ZipOutputStream: alignment
 * needs the running file offset before each entry's header is
 * written, and the compressed size of a DEFLATED entry is only known
 * once it has been compressed — so every file entry is staged to a
 * temp file first and its header is written with the real CRC and
 * sizes, with no data descriptors.
 */
fun rebuildRepackZip(
    originalApk: File,
    arscFile: File?,
    manifestFile: File?,
    unsignedOut: File,
    dexFiles: Map<String, File> = emptyMap(),
    signingKey: RepackSigningKey? = null
) {
    val replacements = HashMap<String, File?>()
    replacements["resources.arsc"] = arscFile
    replacements["AndroidManifest.xml"] = manifestFile
    replacements.putAll(dexFiles)
    val replaced = HashSet<String>()
    val zipFile: ZipFile = try {
        ZipFile(originalApk)
    } catch (e: Exception) {
        throw RepackReadException("could not open original APK: ${e.message}")
    }
    val localExtras = readZipLocalExtras(originalApk)
    val staged = ArrayList<File>()
    try {
        FileOutputStream(unsignedOut).use { out ->
            var offset = 0L
            val written = ArrayList<WrittenZipEntry>()
            // v1 manifest digests (v0.1.41): one SHA-256 per file
            // entry, over its uncompressed data, collected while
            // staging. Directory entries and dropped old signatures
            // never reach here, so they are never listed.
            val jarDigests = ArrayList<JarManifestEntry>()
            var firstDosTime: Int? = null
            var firstDosDate: Int? = null
            val entries = zipFile.entries().toList()
            for (entry in entries) {
                if (isOldSignatureEntry(entry.name)) continue
                val replacement = replacements[entry.name]
                if (replacement != null) {
                    replaced.add(entry.name)
                    if (!replacement.exists()) {
                        throw RepackReadException("edited file is gone: ${entry.name}")
                    }
                }
                val nameBytes = entry.name.toByteArray(Charsets.UTF_8)
                val utf8Flag = if (entry.name.any { it.code > 127 }) 0x0800 else 0
                val centralExtra = entry.extra ?: ByteArray(0)
                val dosTime = dosTimeOf(entry.time)
                val dosDate = dosDateOf(entry.time)
                if (firstDosTime == null) {
                    // The v1 signature files take the first entry's
                    // timestamp, the way apksigner does.
                    firstDosTime = dosTime
                    firstDosDate = dosDate
                }
                if (entry.isDirectory) {
                    // No data, nothing to align: zipalign reports
                    // directories as "(OK - directory)" and does not
                    // pad them either.
                    val headerStart = offset
                    val localExtra = localExtras[entry.name] ?: centralExtra
                    writeLe32(out, 0x04034b50L)
                    writeLe16(out, 10)
                    writeLe16(out, utf8Flag)
                    writeLe16(out, ZipEntry.STORED)
                    writeLe16(out, dosTime)
                    writeLe16(out, dosDate)
                    writeLe32(out, 0)
                    writeLe32(out, 0)
                    writeLe32(out, 0)
                    writeLe16(out, nameBytes.size)
                    writeLe16(out, localExtra.size)
                    out.write(nameBytes)
                    out.write(localExtra)
                    offset = headerStart + 30 + nameBytes.size + localExtra.size
                    written.add(
                        WrittenZipEntry(
                            nameBytes, utf8Flag, ZipEntry.STORED,
                            dosTime, dosDate, 0, 0, 0,
                            centralExtra, headerStart
                        )
                    )
                    continue
                }
                // Stage the content so CRC and sizes are known before
                // the header is written.
                val stagedFile = File.createTempFile("repack-entry", ".bin")
                staged.add(stagedFile)
                val crc = CRC32()
                val jarDigest = if (signingKey != null) {
                    MessageDigest.getInstance("SHA-256")
                } else {
                    null
                }
                var size = 0L
                var compressedSize: Long
                val source: InputStream = if (replacement != null) {
                    FileInputStream(replacement)
                } else {
                    zipFile.getInputStream(entry)
                }
                if (entry.method == ZipEntry.STORED) {
                    source.use { input ->
                        stagedFile.outputStream().use { stagedOut ->
                            val buffer = ByteArray(8192)
                            while (true) {
                                val read = input.read(buffer)
                                if (read < 0) break
                                crc.update(buffer, 0, read)
                                jarDigest?.update(buffer, 0, read)
                                stagedOut.write(buffer, 0, read)
                                size += read
                            }
                        }
                    }
                    compressedSize = size
                } else {
                    val deflater = Deflater(Deflater.DEFAULT_COMPRESSION, true)
                    try {
                        source.use { input ->
                            DeflaterOutputStream(stagedFile.outputStream(), deflater).use { defOut ->
                                val buffer = ByteArray(8192)
                                while (true) {
                                    val read = input.read(buffer)
                                    if (read < 0) break
                                    crc.update(buffer, 0, read)
                                    jarDigest?.update(buffer, 0, read)
                                    defOut.write(buffer, 0, read)
                                    size += read
                                }
                            }
                        }
                    } finally {
                        deflater.end()
                    }
                    compressedSize = stagedFile.length()
                }
                if (jarDigest != null) {
                    jarDigests.add(JarManifestEntry(entry.name, jarDigest.digest()))
                }
                val method = entry.method
                val localExtra: ByteArray = if (method == ZipEntry.STORED) {
                    // Keep the original local extra (the .so page
                    // alignment padding lives there) and append zero
                    // bytes so the data starts on its boundary: 16 KiB
                    // for a .so under lib/ (zipalign -P 16), 4 bytes for
                    // every other uncompressed entry. Zero bytes parse
                    // as empty extra fields, the same padding zipalign
                    // itself writes.
                    val originalExtra = localExtras[entry.name] ?: centralExtra
                    val alignment = if (isSoPageAlignEntry(entry.name, method)) {
                        ZIP_PAGE_ALIGN_BYTES
                    } else {
                        ZIP_ALIGN_BYTES
                    }
                    val dataOffsetWithoutPad =
                        offset + 30 + nameBytes.size + originalExtra.size
                    val pad = zipAlignPadding(dataOffsetWithoutPad, alignment)
                    val padded = originalExtra + ByteArray(pad)
                    // The extra length is a u16 field: a padded extra
                    // past 65535 would silently corrupt the header,
                    // so refuse instead of writing a broken zip.
                    if (padded.size > 0xFFFF) {
                        throw RepackWriteException(
                            "entry ${entry.name} extra field too large " +
                                "after alignment padding (${padded.size} bytes)"
                        )
                    }
                    padded
                } else {
                    localExtras[entry.name] ?: centralExtra
                }
                val headerStart = offset
                writeLe32(out, 0x04034b50L)
                writeLe16(out, if (method == ZipEntry.DEFLATED) 20 else 10)
                writeLe16(out, utf8Flag)
                writeLe16(out, method)
                writeLe16(out, dosTime)
                writeLe16(out, dosDate)
                writeLe32(out, crc.value)
                writeLe32(out, compressedSize)
                writeLe32(out, size)
                writeLe16(out, nameBytes.size)
                writeLe16(out, localExtra.size)
                out.write(nameBytes)
                out.write(localExtra)
                FileInputStream(stagedFile).use { input ->
                    input.copyTo(out)
                }
                offset = headerStart + 30 + nameBytes.size + localExtra.size + compressedSize
                written.add(
                    WrittenZipEntry(
                        nameBytes, utf8Flag, method,
                        dosTime, dosDate, crc.value, compressedSize, size,
                        centralExtra, headerStart
                    )
                )
            }
            // One DEFLATED entry straight from bytes (the v1
            // signature files below): stage it so CRC and sizes are
            // known before the header is written, then write it with
            // no extra field and the UTF-8 flag set, the way
            // apksigner writes its v1 files.
            fun appendDeflatedBytesEntry(name: String, bytes: ByteArray, dosTime: Int, dosDate: Int) {
                val entryNameBytes = name.toByteArray(Charsets.UTF_8)
                val stagedFile = File.createTempFile("repack-entry", ".bin")
                staged.add(stagedFile)
                val crc = CRC32()
                crc.update(bytes)
                val deflater = Deflater(Deflater.DEFAULT_COMPRESSION, true)
                try {
                    DeflaterOutputStream(stagedFile.outputStream(), deflater).use { defOut ->
                        defOut.write(bytes)
                    }
                } finally {
                    deflater.end()
                }
                val entryCompressedSize = stagedFile.length()
                val headerStart = offset
                writeLe32(out, 0x04034b50L)
                writeLe16(out, 20)
                writeLe16(out, 0x0800)
                writeLe16(out, ZipEntry.DEFLATED)
                writeLe16(out, dosTime)
                writeLe16(out, dosDate)
                writeLe32(out, crc.value)
                writeLe32(out, entryCompressedSize)
                writeLe32(out, bytes.size.toLong())
                writeLe16(out, entryNameBytes.size)
                writeLe16(out, 0)
                out.write(entryNameBytes)
                FileInputStream(stagedFile).use { input -> input.copyTo(out) }
                offset = headerStart + 30 + entryNameBytes.size + entryCompressedSize
                written.add(
                    WrittenZipEntry(
                        entryNameBytes, 0x0800, ZipEntry.DEFLATED,
                        dosTime, dosDate, crc.value, entryCompressedSize,
                        bytes.size.toLong(), ByteArray(0), headerStart
                    )
                )
            }
            // v1 (JAR) signature (v0.1.41): the three files go at
            // the end of the zip, in the order apksigner writes
            // them (.SF, .RSA, MANIFEST.MF). They are DEFLATED, so
            // they need no alignment padding, and appending them
            // here does not move any STORED entry written above.
            if (signingKey != null) {
                val manifest = buildJarManifest(jarDigests)
                val sfBytes = buildJarSignatureFile(manifest)
                val rsaBytes = buildJarSignatureBlock(sfBytes, signingKey)
                val v1DosTime = firstDosTime ?: dosTimeOf(0)
                val v1DosDate = firstDosDate ?: dosDateOf(0)
                for ((name, bytes) in listOf(
                    JAR_SIGNATURE_FILE_NAME to sfBytes,
                    JAR_SIGNATURE_BLOCK_NAME to rsaBytes,
                    JAR_MANIFEST_NAME to manifest.bytes
                )) {
                    appendDeflatedBytesEntry(name, bytes, v1DosTime, v1DosDate)
                }
            }
            // Central directory: the extra here is the original
            // central extra, never the padded local one.
            val cdStart = offset
            for (w in written) {
                writeLe32(out, 0x02014b50L)
                writeLe16(out, 20)
                writeLe16(out, if (w.method == ZipEntry.DEFLATED) 20 else 10)
                writeLe16(out, w.flags)
                writeLe16(out, w.method)
                writeLe16(out, w.dosTime)
                writeLe16(out, w.dosDate)
                writeLe32(out, w.crc)
                writeLe32(out, w.compressedSize)
                writeLe32(out, w.size)
                writeLe16(out, w.name.size)
                writeLe16(out, w.centralExtra.size)
                writeLe16(out, 0)
                writeLe16(out, 0)
                writeLe16(out, 0)
                writeLe32(out, 0)
                writeLe32(out, w.localHeaderOffset)
                out.write(w.name)
                out.write(w.centralExtra)
                offset += 46 + w.name.size + w.centralExtra.size
            }
            val cdSize = offset - cdStart
            writeLe32(out, 0x06054b50L)
            writeLe16(out, 0)
            writeLe16(out, 0)
            writeLe16(out, written.size)
            writeLe16(out, written.size)
            writeLe32(out, cdSize)
            writeLe32(out, cdStart)
            writeLe16(out, 0)
        }
    } catch (e: RepackException) {
        throw e
    } catch (e: Exception) {
        throw RepackWriteException("could not rebuild APK: ${e.message}")
    } finally {
        zipFile.close()
        for (stagedFile in staged) stagedFile.delete()
    }
    for ((name, file) in replacements) {
        if (file != null && name !in replaced) {
            throw RepackReadException("original APK has no entry: $name")
        }
    }
}

/** Packing stages, reported to the UI while a repack runs. */
enum class RepackStep { BACKUP, REBUILD, SIGN, VERIFY }

/**
 * Full repack: rebuild the zip, v1+v2-sign it, verify the result, and
 * return the signed output file. The original APK is never written.
 * Throws RepackException with the reason on any failure.
 */
fun repackApk(
    originalApk: File,
    arscFile: File?,
    manifestFile: File?,
    outputFile: File,
    key: RepackSigningKey,
    dexFiles: Map<String, File> = emptyMap(),
    onStep: (RepackStep) -> Unit = {}
): File {
    val unsigned = File.createTempFile("repack-unsigned", ".apk")
    try {
        onStep(RepackStep.REBUILD)
        rebuildRepackZip(originalApk, arscFile, manifestFile, unsigned, dexFiles, key)
        if (outputFile.exists()) outputFile.delete()
        onStep(RepackStep.SIGN)
        signRepackApk(unsigned, outputFile, key)
        onStep(RepackStep.VERIFY)
        verifyRepackApk(outputFile)
        verifyRepackAlignment(outputFile)
        verifyRepackPageAlignment(outputFile)
        val v1Certificate = verifyJarSignature(outputFile)
        val v2Certificate = parseRepackV2Block(outputFile).certificate
        if (!v1Certificate.encoded.contentEquals(v2Certificate.encoded)) {
            throw RepackVerifyException("v1 and v2 signatures use different certificates")
        }
        return outputFile
    } finally {
        unsigned.delete()
    }
}

/**
 * Repack with a backup first: copy the original APK to
 * "<name>.txorig" in the same folder, but only the first time, so
 * the backup always holds the pre-edit original.
 */
fun repackApkWithBackup(
    originalApk: File,
    arscFile: File?,
    manifestFile: File?,
    outputFile: File,
    key: RepackSigningKey,
    dexFiles: Map<String, File> = emptyMap(),
    onStep: (RepackStep) -> Unit = {}
): File {
    onStep(RepackStep.BACKUP)
    val backup = repackBackupFile(originalApk)
    if (!backup.exists()) {
        try {
            originalApk.copyTo(backup, overwrite = false)
        } catch (e: Exception) {
            throw RepackWriteException("could not back up original APK: ${e.message}")
        }
    }
    return repackApk(originalApk, arscFile, manifestFile, outputFile, key, dexFiles, onStep)
}

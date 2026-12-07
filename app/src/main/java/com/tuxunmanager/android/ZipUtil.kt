package com.tuxunmanager.android

import java.io.File
import java.util.zip.ZipFile

data class ZipEntryInfo(
    val name: String,
    val size: Long,
    val isDirectory: Boolean
)

/** List a zip's entries (top-level listing, no extraction). */
fun listZipEntries(zipFile: File): List<ZipEntryInfo> {
    ZipFile(zipFile).use { zip ->
        return zip.entries().toList().map { entry ->
            ZipEntryInfo(entry.name, entry.size, entry.isDirectory)
        }
    }
}

/** Zip several files/folders into one archive. Each source becomes a
 *  top-level entry named after itself; folders are walked recursively.
 *  Overwrites the destination when it already exists. [onProgress]
 *  fires after each source with (done, total) so batch compresses
 *  can show progress. A failure half-way (v0.1.92) deletes the
 *  half-written destination instead of leaving a broken zip behind
 *  — unless the destination already existed before we started. */
fun zipFiles(
    sources: List<File>,
    dest: File,
    onProgress: ((done: Int, total: Int) -> Unit)? = null
) {
    val existed = dest.exists()
    try {
        java.util.zip.ZipOutputStream(java.io.BufferedOutputStream(java.io.FileOutputStream(dest))).use { out ->
            sources.forEachIndexed { index, source ->
                addToZip(source, source.name, out)
                onProgress?.invoke(index + 1, sources.size)
            }
        }
    } catch (e: Exception) {
        if (!existed) dest.delete()
        throw e
    }
}

private fun addToZip(file: File, entryName: String, out: java.util.zip.ZipOutputStream) {
    if (file.isDirectory) {
        out.putNextEntry(java.util.zip.ZipEntry("$entryName/"))
        out.closeEntry()
        // A directory we cannot list is not an empty directory
        // (v0.1.92, same rule as copyRecursively): zipping it as
        // empty and reporting success silently drops its contents.
        val children = file.listFiles()
            ?: throw IllegalStateException("Cannot list " + file.path)
        children.sortedBy { it.name }.forEach { child ->
            addToZip(child, "$entryName/${child.name}", out)
        }
    } else {
        out.putNextEntry(java.util.zip.ZipEntry(entryName))
        file.inputStream().use { input -> input.copyTo(out) }
        out.closeEntry()
    }
}

/** Extract a zip into a directory. Entries that would escape the
 *  destination (zip-slip) are skipped, never written. When every
 *  entry is skipped (v0.1.92), the extraction throws instead of
 *  reporting success for an empty folder — an empty zip itself
 *  still counts as success. */
fun unzipTo(zipFile: File, destDir: File) {
    val destRoot = destDir.canonicalFile
    destRoot.mkdirs()
    var written = 0
    var skipped = 0
    ZipFile(zipFile).use { zip ->
        zip.entries().toList().forEach { entry ->
            val target = File(destRoot, entry.name).canonicalFile
            if (!target.path.startsWith(destRoot.path + File.separator) && target != destRoot) {
                skipped++
                return@forEach
            }
            if (entry.isDirectory) {
                target.mkdirs()
                written++
            } else {
                if (target == destRoot) {
                    skipped++
                    return@forEach
                }
                target.parentFile?.mkdirs()
                zip.getInputStream(entry).use { input ->
                    java.io.FileOutputStream(target).use { output -> input.copyTo(output) }
                }
                written++
            }
        }
    }
    if (written == 0 && skipped > 0) {
        throw IllegalStateException("All entries would escape " + destRoot.path)
    }
}
fun zipHasEntry(zipFile: File, entryName: String): Boolean {
    ZipFile(zipFile).use { zip ->
        return zip.getEntry(entryName) != null
    }
}

/** Names of dex files inside an apk/zip (classes.dex, classes2.dex, ...). */
fun listDexEntries(zipFile: File): List<String> {
    ZipFile(zipFile).use { zip ->
        return zip.entries().toList()
            .filter { !it.isDirectory && it.name.matches(Regex("classes\\d*\\.dex")) }
            .map { it.name }
    }
}

/** Read a small text entry from a zip. Null when it is not text or
 *  is too big to show. */
fun readZipTextEntry(zipFile: File, entryName: String, maxBytes: Long = 200_000L): String? {
    ZipFile(zipFile).use { zip ->
        val entry = zip.getEntry(entryName) ?: return null
        if (entry.isDirectory || entry.size > maxBytes || entry.size < 0) return null
        return zip.getInputStream(entry).bufferedReader(Charsets.UTF_8).readText()
    }
}

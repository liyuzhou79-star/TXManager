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

/** Whether a zip contains an entry with this exact name. */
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

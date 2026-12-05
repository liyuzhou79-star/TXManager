package com.tuxunmanager.android

import android.os.Environment
import android.os.StatFs
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

enum class FileType { FOLDER, APK, TEXT, IMAGE, VIDEO, AUDIO, ZIP, DEX, OTHER }

data class FileItem(
    val file: File,
    val type: FileType,
    val size: Long,
    val lastModified: Long
)

private val TEXT_EXTS = setOf(
    "txt", "md", "json", "xml", "html", "htm", "css", "js", "kt", "kts",
    "java", "py", "sh", "log", "ini", "cfg", "conf", "properties", "gradle", "csv"
)
private val IMAGE_EXTS = setOf("png", "jpg", "jpeg", "gif", "webp", "bmp", "heic")
private val VIDEO_EXTS = setOf("mp4", "mkv", "avi", "mov", "webm", "3gp")
private val AUDIO_EXTS = setOf("mp3", "wav", "flac", "aac", "ogg", "m4a")
private val ZIP_EXTS = setOf("zip", "rar", "7z", "tar", "gz")

fun fileTypeOf(file: File): FileType {
    if (file.isDirectory) return FileType.FOLDER
    return when (file.extension.lowercase(Locale.US)) {
        "apk" -> FileType.APK
        "dex" -> FileType.DEX
        in TEXT_EXTS -> FileType.TEXT
        in IMAGE_EXTS -> FileType.IMAGE
        in VIDEO_EXTS -> FileType.VIDEO
        in AUDIO_EXTS -> FileType.AUDIO
        in ZIP_EXTS -> FileType.ZIP
        else -> FileType.OTHER
    }
}

fun sortKeyOf(file: File, mode: String): Comparable<*> {
    return when (mode) {
        Prefs.SORT_DATE -> file.lastModified()
        Prefs.SORT_SIZE -> if (file.isDirectory) 0L else file.length()
        else -> file.name.lowercase(Locale.US)
    }
}

/** List one directory: folders first, then the chosen sort. Never throws. */
fun listDir(dir: File, sortMode: String, ascending: Boolean, query: String): List<FileItem> {
    val raw = try {
        dir.listFiles()?.toList() ?: emptyList()
    } catch (_: SecurityException) {
        emptyList()
    }
    val q = query.trim().lowercase(Locale.US)
    val filtered = if (q.isEmpty()) raw else raw.filter { it.name.lowercase(Locale.US).contains(q) }
    val sorted = filtered.sortedWith { a, b ->
        if (a.isDirectory != b.isDirectory) {
            if (a.isDirectory) -1 else 1
        } else {
            @Suppress("UNCHECKED_CAST")
            val ka = sortKeyOf(a, sortMode) as Comparable<Any>
            @Suppress("UNCHECKED_CAST")
            val kb = sortKeyOf(b, sortMode) as Comparable<Any>
            val cmp = ka.compareTo(kb)
            if (ascending) cmp else -cmp
        }
    }
    return sorted.map { f ->
        FileItem(f, fileTypeOf(f), if (f.isDirectory) 0L else f.length(), f.lastModified())
    }
}

fun formatSize(bytes: Long): String {
    if (bytes < 1024) return "$bytes B"
    val kb = bytes / 1024.0
    if (kb < 1024) return "%.1f KB".format(kb)
    val mb = kb / 1024.0
    if (mb < 1024) return "%.1f MB".format(mb)
    val gb = mb / 1024.0
    return "%.2f GB".format(gb)
}

fun formatDate(millis: Long): String {
    // A fresh formatter per call: SimpleDateFormat is not thread-safe
    // and listDir runs on IO threads for both panes at once.
    return try {
        SimpleDateFormat("yy-MM-dd HH:mm", Locale.US).format(Date(millis))
    } catch (_: Exception) {
        ""
    }
}

/** Total / available bytes of the shared storage, or null if unknown. */
fun storageStats(): Pair<Long, Long>? {
    return try {
        val stat = StatFs(Environment.getExternalStorageDirectory().path)
        val blockSize = stat.blockSizeLong
        Pair(stat.blockCountLong * blockSize, stat.availableBlocksLong * blockSize)
    } catch (_: Exception) {
        null
    }
}

fun externalRoot(): File = Environment.getExternalStorageDirectory()

fun isTextType(type: FileType): Boolean = type == FileType.TEXT

fun mimeFor(file: File): String {
    return when (fileTypeOf(file)) {
        FileType.APK -> "application/vnd.android.package-archive"
        FileType.TEXT -> "text/plain"
        FileType.IMAGE -> "image/*"
        FileType.VIDEO -> "video/*"
        FileType.AUDIO -> "audio/*"
        FileType.ZIP -> "application/zip"
        else -> "*/*"
    }
}

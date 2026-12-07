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
    val lastModified: Long,
    /** Where this entry points when it is a symbolic link, else null. */
    val linkTarget: String? = null
)

private val TEXT_EXTS = setOf(
    "txt", "md", "json", "xml", "html", "htm", "css", "js", "kt", "kts",
    "java", "py", "sh", "log", "ini", "cfg", "conf", "properties", "gradle", "csv"
)
private val IMAGE_EXTS = setOf("png", "jpg", "jpeg", "gif", "webp", "bmp", "heic")
private val VIDEO_EXTS = setOf("mp4", "mkv", "avi", "mov", "webm", "3gp")
private val AUDIO_EXTS = setOf("mp3", "wav", "flac", "aac", "ogg", "m4a")

fun fileTypeOf(file: File): FileType {
    if (file.isDirectory) return FileType.FOLDER
    return when (file.extension.lowercase(Locale.US)) {
        "apk" -> FileType.APK
        "dex" -> FileType.DEX
        // v0.1.93: only a real .zip is ZIP. rar/7z/tar/gz used to be
        // ZIP too, but the only zip reader in the app is
        // java.util.zip.ZipFile, so tapping one opened the zip viewer
        // and showed "this archive is empty" for a file that is not
        // empty at all — it just is not a zip. They are OTHER now
        // and open with an external app.
        "zip" -> FileType.ZIP
        in TEXT_EXTS -> FileType.TEXT
        in IMAGE_EXTS -> FileType.IMAGE
        in VIDEO_EXTS -> FileType.VIDEO
        in AUDIO_EXTS -> FileType.AUDIO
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

/** What listing a directory found. [readable] is false when the directory
 *  cannot be listed at all (listFiles() returned null, or a
 *  SecurityException): that is "cannot read", not "empty". A truly empty
 *  directory comes back readable with no items. */
data class DirList(val items: List<FileItem>, val readable: Boolean)

/** List one directory: folders first, then the chosen sort. Never throws. */
fun listDir(dir: File, sortMode: String, ascending: Boolean, query: String): DirList {
    val raw: List<File>? = try {
        dir.listFiles()?.toList()
    } catch (_: SecurityException) {
        return DirList(emptyList(), false)
    }
    if (raw == null) return DirList(emptyList(), false)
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
    return DirList(
        sorted.map { f ->
            FileItem(
                f, fileTypeOf(f), if (f.isDirectory) 0L else f.length(),
                f.lastModified(), symlinkTarget(f)
            )
        },
        true
    )
}

/** Where a symbolic link points, or null when this is not a link. */
fun symlinkTarget(file: File): String? {
    return try {
        val path = file.toPath()
        if (java.nio.file.Files.isSymbolicLink(path)) {
            java.nio.file.Files.readSymbolicLink(path).toString()
        } else {
            null
        }
    } catch (_: Exception) {
        null
    }
}

fun formatSize(bytes: Long): String {
    if (bytes < 1024) return "$bytes B"
    // v0.1.93: Locale.US — without it a comma-decimal locale
    // (de_DE, fr_FR) renders "1,5 KB".
    val kb = bytes / 1024.0
    if (kb < 1024) return "%.1f KB".format(Locale.US, kb)
    val mb = kb / 1024.0
    if (mb < 1024) return "%.1f MB".format(Locale.US, mb)
    val gb = mb / 1024.0
    return "%.2f GB".format(Locale.US, gb)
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

/** Total / available bytes of the volume holding this directory, or null if unknown. */
fun storageStatsFor(dir: File): Pair<Long, Long>? {
    return try {
        val stat = StatFs(dir.path)
        val blockSize = stat.blockSizeLong
        Pair(stat.blockCountLong * blockSize, stat.availableBlocksLong * blockSize)
    } catch (_: Exception) {
        null
    }
}

/** Total / available bytes of the shared storage, or null if unknown. */
fun storageStats(): Pair<Long, Long>? = storageStatsFor(Environment.getExternalStorageDirectory())

fun formatDateTime(millis: Long): String {
    // A fresh formatter per call: SimpleDateFormat is not thread-safe.
    return try {
        SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US).format(Date(millis))
    } catch (_: Exception) {
        ""
    }
}

/** Unix-style permission bits, e.g. "rwxr-xr-x". Falls back to the
 *  owner's three bits when the filesystem has no POSIX view. */
fun permissionString(file: File): String {
    try {
        val perms = java.nio.file.Files.getPosixFilePermissions(file.toPath())
        fun bit(read: String, write: String, exec: String): String {
            return (if (perms.contains(java.nio.file.attribute.PosixFilePermission.valueOf(read))) "r" else "-") +
                (if (perms.contains(java.nio.file.attribute.PosixFilePermission.valueOf(write))) "w" else "-") +
                (if (perms.contains(java.nio.file.attribute.PosixFilePermission.valueOf(exec))) "x" else "-")
        }
        return bit("OWNER_READ", "OWNER_WRITE", "OWNER_EXECUTE") +
            bit("GROUP_READ", "GROUP_WRITE", "GROUP_EXECUTE") +
            bit("OTHERS_READ", "OTHERS_WRITE", "OTHERS_EXECUTE")
    } catch (_: Exception) {
        val owner = (if (file.canRead()) "r" else "-") +
            (if (file.canWrite()) "w" else "-") +
            (if (file.canExecute()) "x" else "-")
        return owner + "------"
    }
}

/** Direct child count of a directory, or -1 when it cannot be listed. */
fun countChildren(dir: File): Int {
    return try {
        dir.listFiles()?.size ?: -1
    } catch (_: Exception) {
        -1
    }
}

fun externalRoot(): File = Environment.getExternalStorageDirectory()

/** Resolve a directory to its canonical path (symlinks resolved),
 *  falling back to the absolute path when canonicalization fails.
 *  Navigation always stores canonical dirs, so ".." walks the real
 *  directory chain: /sdcard is /storage/emulated/0, and its parent
 *  is /storage/emulated — not /. */
fun canonicalDir(dir: File): File {
    return try {
        dir.canonicalFile
    } catch (_: Exception) {
        dir.absoluteFile
    }
}

fun isTextType(type: FileType): Boolean = type == FileType.TEXT

fun mimeFor(file: File): String {
    // v0.1.93: archives first. Only .zip is a real zip for this app,
    // but rar/7z/tar/gz still have their own MIME type when opened
    // with an external app — sending them as application/zip makes
    // the chooser match zip apps that cannot open them. Values are
    // the Android MimeTypeMap / IANA common ones.
    when (file.extension.lowercase(Locale.US)) {
        "rar" -> return "application/x-rar-compressed"
        "7z" -> return "application/x-7z-compressed"
        "tar" -> return "application/x-tar"
        "gz" -> return "application/gzip"
    }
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

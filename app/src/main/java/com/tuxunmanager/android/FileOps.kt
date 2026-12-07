package com.tuxunmanager.android

import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream

/** File operations. All of them run on an IO dispatcher; none of them
 *  touches the UI. Results are plain: null means OK, otherwise the
 *  human-readable reason (already localised by the caller). */

/** True when [dir] is [parent] itself or lives inside it (canonical
 *  compare, so a symlinked spelling cannot slip past: /sdcard/x is
 *  /storage/emulated/0/x). Paste uses it to refuse a folder into
 *  its own subdir (v0.1.91) — copying there nests forever, moving
 *  there deletes the source along with the copy. */
fun isInsideDir(dir: File, parent: File): Boolean {
    val d = runCatching { dir.canonicalPath }.getOrDefault(dir.absolutePath)
    val p = runCatching { parent.canonicalPath }.getOrDefault(parent.absolutePath)
    return d == p || d.startsWith(p + "/")
}

fun copyRecursively(source: File, targetDir: File): File {
    val target = File(targetDir, source.name)
    if (source.isDirectory) {
        target.mkdirs()
        source.listFiles()?.forEach { child -> copyRecursively(child, target) }
    } else {
        FileInputStream(source).use { input ->
            FileOutputStream(target).use { output -> input.copyTo(output) }
        }
    }
    return target
}

fun moveRecursively(source: File, targetDir: File): File {
    val target = File(targetDir, source.name)
    if (source.renameTo(target)) return target
    val copied = copyRecursively(source, targetDir)
    deleteRecursively(source)
    return copied
}

fun deleteRecursively(file: File) {
    if (file.isDirectory) {
        file.listFiles()?.forEach { deleteRecursively(it) }
    }
    file.delete()
}

/** Move files to the trash dir (for Undo) and return the mapping
 *  original path -> trash path. [onProgress] fires after each file
 *  with (done, total) so batch deletes can show progress. */
fun trashFiles(
    files: List<File>,
    trashRoot: File,
    onProgress: ((done: Int, total: Int) -> Unit)? = null
): Map<String, String> {
    val mapping = LinkedHashMap<String, String>()
    val stamp = System.currentTimeMillis()
    val batchDir = File(trashRoot, stamp.toString()).apply { mkdirs() }
    files.forEachIndexed { index, file ->
        // Already gone (v0.1.91): skip it instead of crashing in the
        // cross-volume fallback — copyRecursively throws on a file
        // that does not exist, and nothing catches it up the chain.
        // Progress still fires once, so done/total stays aligned.
        if (!file.exists()) {
            onProgress?.invoke(index + 1, files.size)
            return@forEachIndexed
        }
        val dest = File(batchDir, file.name)
        if (file.renameTo(dest)) {
            mapping[file.absolutePath] = dest.absolutePath
        } else {
            // Cross-volume move: copy then delete.
            val copied = copyRecursively(file, batchDir)
            deleteRecursively(file)
            mapping[file.absolutePath] = copied.absolutePath
        }
        onProgress?.invoke(index + 1, files.size)
    }
    return mapping
}

fun restoreTrash(mapping: Map<String, String>) {
    mapping.forEach { (original, trashed) ->
        val trashFile = File(trashed)
        val dest = File(original)
        if (!trashFile.exists()) return@forEach
        dest.parentFile?.mkdirs()
        if (!trashFile.renameTo(dest)) {
            copyRecursively(trashFile, dest.parentFile ?: return@forEach)
            deleteRecursively(trashFile)
        }
    }
}

fun uniqueName(dir: File, baseName: String): File {
    var candidate = File(dir, baseName)
    var n = 2
    while (candidate.exists()) {
        val dot = baseName.lastIndexOf('.')
        candidate = if (dot > 0) {
            File(dir, baseName.substring(0, dot) + " ($n)" + baseName.substring(dot))
        } else {
            File(dir, "$baseName ($n)")
        }
        n++
    }
    return candidate
}

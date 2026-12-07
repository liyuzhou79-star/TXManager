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
    // The root is every absolute path's parent (v0.1.92): p + "/" is
    // "//" for p == "/", and no path starts with that.
    if (p == "/") return true
    return d == p || d.startsWith(p + "/")
}

/** Target for a copy/move into [targetDir]: the plain name, unless
 *  something already has it — then a " (2)" name, so a paste never
 *  silently overwrites an existing file (v0.1.92). Same rule the
 *  app already uses for compress/unzip destinations. */
private fun freshTarget(targetDir: File, name: String): File {
    val plain = File(targetDir, name)
    return if (plain.exists()) uniqueName(targetDir, name) else plain
}

fun copyRecursively(source: File, targetDir: File): File {
    val target = freshTarget(targetDir, source.name)
    if (source.isDirectory) {
        target.mkdirs()
        // A directory we cannot list is not an empty directory
        // (v0.1.92): copying it as empty and reporting success
        // silently drops its contents. Every caller turns a throw
        // here into a counted failure, never a crash.
        val children = source.listFiles()
            ?: throw IllegalStateException("Cannot list " + source.path)
        children.forEach { child -> copyRecursively(child, target) }
    } else {
        FileInputStream(source).use { input ->
            FileOutputStream(target).use { output -> input.copyTo(output) }
        }
    }
    return target
}

fun moveRecursively(source: File, targetDir: File): File {
    // Cutting and pasting in place (v0.1.92): the plain target IS
    // the source, so there is nothing to do — without this the
    // fresh-target rule below would duplicate it as " (2)".
    val plain = File(targetDir, source.name)
    val sourceCanon = runCatching { source.canonicalPath }.getOrDefault(source.absolutePath)
    val plainCanon = runCatching { plain.canonicalPath }.getOrDefault(plain.absolutePath)
    if (sourceCanon == plainCanon) return source
    val target = freshTarget(targetDir, source.name)
    if (source.renameTo(target)) return target
    val copied = copyRecursively(source, targetDir)
    deleteRecursively(source)
    return copied
}

fun deleteRecursively(file: File) {
    if (file.isDirectory) {
        // Same rule as copyRecursively (v0.1.92): an unreadable
        // directory is not an empty one — silently "deleting" it
        // would leave its contents behind while the caller
        // reports success.
        val children = file.listFiles()
            ?: throw IllegalStateException("Cannot list " + file.path)
        children.forEach { deleteRecursively(it) }
    }
    if (!file.delete() && file.exists()) {
        throw IllegalStateException("Cannot delete " + file.path)
    }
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
        // Two files with the same name (v0.1.92): the plain target
        // would let the second overwrite the first in the trash,
        // and Undo could only bring back the second one.
        // Unusable trash dir (v0.1.92): mkdirs() failing above
        // used to throw out of here and crash the delete — now a
        // failed file is skipped and stays where it was.
        try {
            val dest = uniqueName(batchDir, file.name)
            if (file.renameTo(dest)) {
                mapping[file.absolutePath] = dest.absolutePath
            } else {
                // Cross-volume move: copy then delete.
                val copied = copyRecursively(file, batchDir)
                deleteRecursively(file)
                mapping[file.absolutePath] = copied.absolutePath
            }
        } catch (_: Exception) {
            // Unusable trash dir, unreadable file, or a delete that
            // failed: leave the file where it was.
        }
        onProgress?.invoke(index + 1, files.size)
    }
    return mapping
}

fun restoreTrash(mapping: Map<String, String>) {
    mapping.forEach { (original, trashed) ->
        val trashFile = File(trashed)
        val dest0 = File(original)
        if (!trashFile.exists()) return@forEach
        val parent = dest0.parentFile ?: return@forEach
        parent.mkdirs()
        // Something new already sits at the original path (v0.1.92):
        // restoring over it would silently destroy the new file,
        // and restoring a file onto a directory crashed outright
        // (FileOutputStream on a directory). Restore next to it.
        val dest = if (dest0.exists()) uniqueName(parent, dest0.name) else dest0
        if (!trashFile.renameTo(dest)) {
            try {
                copyRecursively(trashFile, parent)
                deleteRecursively(trashFile)
            } catch (_: Exception) {
                // Copy or delete failed: leave the trashed copy
                // where it is instead of crashing the Undo tap.
            }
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

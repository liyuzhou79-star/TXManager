package com.tuxunmanager.android

/**
 * Batch-rename target name: prefix + base + suffix. For files the
 * suffix goes before the extension (a.txt -> prefix + a + suffix +
 * .txt); folders take prefix + name + suffix as-is. A name with no
 * extension, or a dotfile like ".nomedia" (dot at position 0),
 * is treated as having no extension.
 */
fun batchRenameTargetName(
    fileName: String,
    isDirectory: Boolean,
    prefix: String,
    suffix: String
): String {
    if (isDirectory) return prefix + fileName + suffix
    val dot = fileName.lastIndexOf('.')
    if (dot <= 0) return prefix + fileName + suffix
    return prefix + fileName.substring(0, dot) + suffix + fileName.substring(dot)
}

package com.tuxunmanager.android

import java.io.File

// Batch repack (v0.1.38): run the single-package repack flow
// (v0.1.11-v0.1.37: change journal, backup, rebuild, v2 sign,
// three self-checks) over several APKs at once. Each APK keeps its
// own change list; one APK failing never blocks the rest. Pure
// Kotlin, no third-party libraries; the UI lives in
// BatchRepackScreen.kt.

/** One APK in the batch, with its own recorded changes. */
data class BatchRepackItem(
    val apkFile: File,
    val changes: List<RepackChange>
)

/** What happened to one APK in the batch: repacked ([output] and
 *  [backup] set), skipped for having no changes ([changes] empty,
 *  everything else null), or failed ([error] set, [output] null). */
data class BatchRepackResult(
    val apkFile: File,
    val changes: List<RepackChange>,
    val output: File?,
    val backup: File?,
    val error: Exception?
) {
    val skipped: Boolean get() = changes.isEmpty()
    val succeeded: Boolean get() = output != null
}

/** Load the batch: each APK reads its own arsc + manifest + dex
 *  journals (the same journals the single-package page reads), in
 *  the order the APKs were given. A journal that cannot be read
 *  counts as no changes; it never fails the whole batch. */
fun loadBatchRepackItems(cacheDir: File, apkFiles: List<File>): List<BatchRepackItem> {
    return apkFiles.map { apkFile ->
        val changes = try {
            val arsc = readRepackChanges(
                arscChangesFile(arscWorkingCopyFile(cacheDir, apkFile))
            )
            val manifest = readRepackChanges(
                manifestChangesFile(manifestWorkingCopyFile(cacheDir, apkFile))
            )
            val dex = dexChangesFiles(cacheDir, apkFile)
                .flatMap { readRepackChanges(it) }
            arsc + manifest + dex
        } catch (_: Exception) {
            emptyList()
        }
        BatchRepackItem(apkFile, changes)
    }
}

/**
 * Repack every item in order, each through the existing
 * [repackApkWithBackup] (backup + rebuild + v2 sign + the three
 * self-checks, 4-byte alignment and 16KB page alignment included).
 * An APK with no changes is skipped without touching any file. An
 * APK that fails is recorded with its error and the next one still
 * runs. [onItemStep] fires on every step change of the APK being
 * packed; [onItemFinished] fires once per APK with its result.
 */
fun batchRepack(
    items: List<BatchRepackItem>,
    cacheDir: File,
    key: RepackSigningKey,
    onItemStep: (index: Int, step: RepackStep) -> Unit = { _, _ -> },
    onItemFinished: (index: Int, result: BatchRepackResult) -> Unit = { _, _ -> }
): List<BatchRepackResult> {
    val results = ArrayList<BatchRepackResult>(items.size)
    for ((index, item) in items.withIndex()) {
        if (item.changes.isEmpty()) {
            val skipped = BatchRepackResult(item.apkFile, item.changes, null, null, null)
            results.add(skipped)
            onItemFinished(index, skipped)
            continue
        }
        val result = try {
            val arsc = repackModifiedArsc(cacheDir, item.apkFile)
            val manifest = repackModifiedManifest(cacheDir, item.apkFile)
            val dex = repackModifiedDexFiles(cacheDir, item.apkFile)
            val output = repackOutputFile(item.apkFile)
            repackApkWithBackup(item.apkFile, arsc, manifest, output, key, dex) { step ->
                onItemStep(index, step)
            }
            BatchRepackResult(
                item.apkFile, item.changes, output,
                repackBackupFile(item.apkFile), null
            )
        } catch (e: Exception) {
            BatchRepackResult(item.apkFile, item.changes, null, null, e)
        }
        results.add(result)
        onItemFinished(index, result)
    }
    return results
}

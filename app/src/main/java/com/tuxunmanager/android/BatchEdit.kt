package com.tuxunmanager.android

import java.io.File

/** One arsc string in a batch edit: pool slot + label + old/new
 *  values. The label is the entry's key name, or "string pool #N"
 *  when the pool string has no key (built by the caller, which
 *  owns the string resources). */
data class ArscBatchEdit(
    val valueIndex: Int,
    val label: String,
    val oldValue: String,
    val newValue: String
)

/** What kind of value a manifest meta-data entry holds in a batch
 *  edit: a pool string, a decimal integer, or a boolean (a switch
 *  on the batch page, like the single numeric edit page). */
enum class ManifestBatchKind { STRING, INT, BOOL }

/** One manifest meta-data entry in a batch edit. [layer] is
 *  "application", "manifest" or "component"; [componentName] is
 *  null on the top two layers. [index] is the entry's position in
 *  its layer list — the write path re-locates by index, never by
 *  name, so same-named entries never mix. [valuePoolIndex] is only
 *  set for STRING entries: two entries can share one pool slot
 *  (the three "androidx.startup" entries in our own APK do). */
data class ManifestBatchEdit(
    val layer: String,
    val componentName: String?,
    val index: Int,
    val name: String,
    val kind: ManifestBatchKind,
    val oldValue: String,
    val newValue: String,
    val valuePoolIndex: Int? = null
)

/** Why one batch item cannot be saved. The whole batch is blocked
 *  when any item fails; the UI shows the reason under that row. */
enum class BatchValueError { EMPTY, TOO_LONG, NOT_INT, CONFLICT }

/** Validate one new pool-string value. Empty is rejected: a batch
 *  must not clear values by accident (the single-edit page still
 *  allows an empty value — this rule is batch-only). A UTF-8 pool
 *  string over 32767 chars / 32767 bytes cannot be expressed by
 *  the length fields (v0.1.14); a UTF-16 pool has no such limit. */
fun validatePoolStringValue(newValue: String, isUtf8: Boolean): BatchValueError? {
    if (newValue.isEmpty()) return BatchValueError.EMPTY
    if (isUtf8) {
        if (newValue.length > 0x7FFF || arscEncodeMutf8(newValue).size > 0x7FFF) {
            return BatchValueError.TOO_LONG
        }
    }
    return null
}

/**
 * Validate and write a batch of arsc pool strings, in order.
 * Returns an empty map when every changed item landed; otherwise
 * a map of item position -> why it cannot be saved, and the file
 * is left untouched (validation runs before any write). Items
 * whose new value equals the old one are skipped, not written.
 * The backup is taken once, before the first write, so restoring
 * undoes the whole batch at once (v0.1.7 / v0.1.8).
 *
 * Validation failures are returned; anything else (a missing pool
 * slot, a disk error) throws. Only a disk error mid-write can
 * strand a partial batch — validation guarantees no item fails
 * for a value reason once writing has started.
 */
fun saveArscBatch(file: File, items: List<ArscBatchEdit>): Map<Int, BatchValueError> {
    val changed = items.withIndex().filter { it.value.newValue != it.value.oldValue }
    if (changed.isEmpty()) return emptyMap()
    // Validate everything first: nothing is written when any item
    // fails.
    val errors = LinkedHashMap<Int, BatchValueError>()
    ArscFile.open(file).use { arsc ->
        for (entry in changed) {
            val info = arsc.poolStringInfo(entry.value.valueIndex)
            validatePoolStringValue(entry.value.newValue, info.isUtf8)?.let {
                errors[entry.index] = it
            }
        }
    }
    if (errors.isNotEmpty()) return errors
    backupArscFile(file)
    for (entry in changed) {
        val item = entry.value
        // Re-resolve the slot right before writing it: an earlier
        // item may have rebuilt the pool and moved every offset.
        val info = ArscFile.open(file).use { it.poolStringInfo(item.valueIndex) }
        editArscPoolString(file, info, item.newValue)
    }
    return emptyMap()
}

/** The meta-data entry a batch item points at, looked up by
 *  (layer, component, index) in freshly parsed data — by index,
 *  never by name, so same-named entries never mix. Null when the
 *  layer, the component or the index is not there. */
fun manifestBatchEntry(data: ManifestData, item: ManifestBatchEdit): ManifestMetaData? {
    val list = when (item.layer) {
        "application" -> data.applicationMetaData
        "manifest" -> data.manifestMetaData
        "component" -> data.groups.flatMap { it.components }
            .find { it.name == item.componentName }?.metaData ?: return null
        else -> return null
    }
    return list.getOrNull(item.index)
}

/**
 * Validate and write a batch of manifest meta-data values, in
 * order. Same contract as [saveArscBatch]: an empty map means every
 * changed item landed; a non-empty map means nothing was written;
 * anything else throws. Items whose new value equals the old one
 * are skipped.
 *
 * Two string items that share one pool slot must agree on the new
 * value — the slot holds one string, so two different new values
 * cannot both land. The later one is reported CONFLICT. Same new
 * value is fine: the slot is written twice with the same value
 * and the change journal merges by pool key into one entry.
 */
fun saveManifestBatch(file: File, items: List<ManifestBatchEdit>): Map<Int, BatchValueError> {
    val changed = items.withIndex().filter { it.value.newValue != it.value.oldValue }
    if (changed.isEmpty()) return emptyMap()
    val errors = LinkedHashMap<Int, BatchValueError>()
    ManifestFile.open(file).let { manifest ->
        val data = manifest.data
        // Locate every changed item once, up front.
        val located = changed.map { entry ->
            entry to (manifestBatchEntry(data, entry.value)
                ?: throw ManifestEditException(
                    "meta-data entry not found: ${entry.value.name}"
                ))
        }
        // String items sharing one pool slot must agree.
        val byPool = HashMap<Int, MutableList<IndexedValue<ManifestBatchEdit>>>()
        for ((entry, meta) in located) {
            val item = entry.value
            if (item.kind == ManifestBatchKind.STRING) {
                val poolIndex = meta.valuePoolIndex
                    ?: throw ManifestEditException(
                        "meta-data value is not a pool string: ${item.name}"
                    )
                byPool.getOrPut(poolIndex) { mutableListOf() }.add(entry)
            }
        }
        for ((_, same) in byPool) {
            if (same.size > 1) {
                val firstNew = same.first().value.newValue
                for (entry in same.drop(1)) {
                    if (entry.value.newValue != firstNew) {
                        errors[entry.index] = BatchValueError.CONFLICT
                    }
                }
            }
        }
        // Per-item value validation.
        for ((entry, meta) in located) {
            if (errors.containsKey(entry.index)) continue
            val item = entry.value
            when (item.kind) {
                ManifestBatchKind.STRING -> {
                    val info = manifest.poolStringInfo(meta.valuePoolIndex!!)
                    validatePoolStringValue(item.newValue, info.isUtf8)?.let {
                        errors[entry.index] = it
                    }
                }
                ManifestBatchKind.INT -> {
                    if (item.newValue.toIntOrNull() == null) {
                        errors[entry.index] = BatchValueError.NOT_INT
                    }
                }
                ManifestBatchKind.BOOL -> {
                    // A switch cannot hold an illegal value.
                }
            }
        }
    }
    if (errors.isNotEmpty()) return errors
    backupManifestFile(file)
    for (entry in changed) {
        val item = entry.value
        // Re-locate the entry in a freshly parsed file before every
        // write: an earlier item may have rebuilt the pool and moved
        // every offset after it.
        val manifest = ManifestFile.open(file)
        val data = manifest.data
        val meta = manifestBatchEntry(data, item)
            ?: throw ManifestEditException("meta-data entry not found: ${item.name}")
        when (item.kind) {
            ManifestBatchKind.STRING -> {
                val info = manifest.poolStringInfo(
                    meta.valuePoolIndex
                        ?: throw ManifestEditException(
                            "meta-data value is not a pool string: ${item.name}"
                        )
                )
                editManifestPoolString(file, info, item.newValue)
            }
            ManifestBatchKind.INT -> {
                val parsed = item.newValue.toIntOrNull()
                    ?: throw ManifestEditException("not an integer: ${item.newValue}")
                val dataPos = meta.valueDataPos
                    ?: throw ManifestEditException("no value position: ${item.name}")
                editManifestTypedInt(file, dataPos, parsed) { fresh ->
                    manifestBatchEntry(fresh, item)?.value == item.newValue
                }
            }
            ManifestBatchKind.BOOL -> {
                val parsed = if (item.newValue == "true") 0xFFFFFFFF.toInt() else 0
                val dataPos = meta.valueDataPos
                    ?: throw ManifestEditException("no value position: ${item.name}")
                editManifestTypedInt(file, dataPos, parsed) { fresh ->
                    manifestBatchEntry(fresh, item)?.value == item.newValue
                }
            }
        }
    }
    return emptyMap()
}

/** Build the batch items for a set of selected manifest meta-data
 *  rows (v0.1.70). [selected] holds (layer, component name, index)
 *  triples: "application" / "manifest" with a null component name
 *  for the two top layers, "component" with the component name for
 *  a component's own rows. A row whose value cannot be edited (a
 *  resource reference, a float, a hex value) is skipped — it never
 *  shows a selection circle, so it should never be in the set, but
 *  a stale set must not crash the batch page. Boolean old and new
 *  values are the canonical "true" / "false" strings. */
fun manifestBatchItems(
    data: ManifestData,
    selected: Set<Triple<String, String?, Int>>
): List<ManifestBatchEdit> {
    val out = ArrayList<ManifestBatchEdit>()
    for ((layer, componentName, index) in selected) {
        val meta = when (layer) {
            "application" -> data.applicationMetaData.getOrNull(index)
            "manifest" -> data.manifestMetaData.getOrNull(index)
            "component" -> data.groups.flatMap { it.components }
                .find { it.name == componentName }
                ?.metaData?.getOrNull(index)
            else -> null
        } ?: continue
        val kind = when {
            meta.isStringValue -> ManifestBatchKind.STRING
            meta.isNumericValue -> ManifestBatchKind.INT
            meta.isBooleanValue -> ManifestBatchKind.BOOL
            else -> continue
        }
        out.add(
            ManifestBatchEdit(
                layer, componentName, index, meta.name, kind,
                meta.value, meta.value, meta.valuePoolIndex
            )
        )
    }
    return out
}

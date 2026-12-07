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
 *  (the three "androidx.startup" entries in our own APK do).
 *
 *  Basic-info numeric rows (v0.1.71) reuse this type with
 *  [layer] "basic" and [field] set to the field name
 *  ("versionCode", "minSdk", "targetSdk", "compileSdk" or
 *  "debuggable"): [index] is unused (-1) and [name] is the
 *  display label, because the field name itself locates the row.
 *  Component-name rows (v0.1.71) use [layer] "componentName":
 *  [componentName] and [name] are both the component name, and
 *  [index] is unused (-1); the pool index locates the row.
 *  Permission rows (v0.1.72) use [layer] "permission": [name] is
 *  the permission name (names never repeat — the parser dedupes
 *  them, v0.1.10), [index] is unused (-1); the pool index locates
 *  the row, exactly like a component name.
 *  Basic-info string rows (v0.1.75) use [layer] "basicString":
 *  [name] is the display label ("package name" / "version name"
 *  / "app label"), [index] is unused (-1); the pool index
 *  locates the row, exactly like a component name — each of the
 *  three rows appears once, so the field name identifies it, but
 *  the write path never locates by name (an earlier item in the
 *  same batch may have renamed the value this item is looking
 *  for). */
data class ManifestBatchEdit(
    val layer: String,
    val componentName: String?,
    val index: Int,
    val name: String,
    val kind: ManifestBatchKind,
    val oldValue: String,
    val newValue: String,
    val valuePoolIndex: Int? = null,
    val field: String? = null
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

/** The 4-byte data field of one basic-info numeric field, or null
 *  when the field is missing or its value is not stored as that
 *  type (only INT_DEC versionCode / SDK values and INT_BOOLEAN
 *  debuggable have a writable field, v0.1.9). */
fun manifestBasicDataPos(basic: ManifestBasic, field: String): Long? = when (field) {
    "versionCode" -> basic.versionCodeDataPos
    "minSdk" -> basic.minSdkDataPos
    "targetSdk" -> basic.targetSdkDataPos
    "compileSdk" -> basic.compileSdkDataPos
    "debuggable" -> basic.debuggableDataPos
    else -> null
}

/** The current value of one basic-info numeric field, in the
 *  canonical batch spelling (an integer as decimal text, a switch
 *  as "true" / "false"). Null when the field is not there. A
 *  codename compile SDK ("UpsideDownCake") is returned as-is; the
 *  batch builder refuses it because it has no number to type. */
fun manifestBasicValue(basic: ManifestBasic, field: String): String? = when (field) {
    "versionCode" -> basic.versionCodeDataPos?.let { basic.versionCode.toString() }
    "minSdk" -> basic.minSdkVersion?.toString()
    "targetSdk" -> basic.targetSdkVersion?.toString()
    "compileSdk" -> basic.compileSdkVersion
    "debuggable" -> basic.debuggable?.let { if (it) "true" else "false" }
    else -> null
}

/** One batch item's write position in freshly parsed data: the pool
 *  slot for a string value, the 4-byte data field for a fixed-size
 *  typed value. Exactly one is set. */
private data class ManifestBatchSpot(val poolIndex: Int?, val dataPos: Long?)

/** Locate one batch item in freshly parsed [data]. A meta-data
 *  item is found by (layer, component, index); a basic-info item
 *  by its field name; a component-name, permission or basic-info
 *  string item carries its pool index already — it is never
 *  located by name, because an earlier item in the same batch
 *  may have renamed a component, a permission or a basic-info
 *  value to the name this item is looking for (the pool index
 *  does not move when a pool rebuild shifts offsets).
 *  Throws when the item is not there. */
private fun manifestBatchSpot(data: ManifestData, item: ManifestBatchEdit): ManifestBatchSpot {
    if (item.field != null) {
        val pos = manifestBasicDataPos(data.basic, item.field)
            ?: throw ManifestEditException("numeric field not found: ${item.field}")
        return ManifestBatchSpot(null, pos)
    }
    if (item.layer == "componentName" || item.layer == "permission" ||
        item.layer == "basicString"
    ) {
        val poolIndex = item.valuePoolIndex
            ?: throw ManifestEditException(
                "name is not a pool string: ${item.name}"
            )
        return ManifestBatchSpot(poolIndex, null)
    }
    val meta = manifestBatchEntry(data, item)
        ?: throw ManifestEditException("meta-data entry not found: ${item.name}")
    return when (item.kind) {
        ManifestBatchKind.STRING -> ManifestBatchSpot(
            meta.valuePoolIndex
                ?: throw ManifestEditException(
                    "meta-data value is not a pool string: ${item.name}"
                ),
            null
        )
        else -> ManifestBatchSpot(
            null,
            meta.valueDataPos
                ?: throw ManifestEditException("no value position: ${item.name}")
        )
    }
}

/** True when [fresh] shows [newValue] on the row [item] points
 *  at — the verify closure for a fixed-size typed write. A basic
 *  item reads its field; a meta-data item reads its entry. */
private fun manifestBatchVerify(
    fresh: ManifestData,
    item: ManifestBatchEdit,
    newValue: String
): Boolean {
    return if (item.field != null) {
        manifestBasicValue(fresh.basic, item.field) == newValue
    } else {
        manifestBatchEntry(fresh, item)?.value == newValue
    }
}

/**
 * Validate and write a batch of manifest values, in order. Same
 * contract as [saveArscBatch]: an empty map means every changed
 * item landed; a non-empty map means nothing was written;
 * anything else throws. Items whose new value equals the old one
 * are skipped. Meta-data items (v0.1.70), basic-info numeric items
 * and component-name items (v0.1.71), permission items (v0.1.72)
 * and basic-info string items (v0.1.75) all go through this one
 * function, so one batch page can mix them.
 *
 * Two string items that share one pool slot must agree on the new
 * value — the slot holds one string, so two different new values
 * cannot both land. The later one is reported CONFLICT. Same new
 * value is fine: the slot is written twice with the same value
 * and the change journal merges by pool key into one entry.
 * A basic-info integer is also range-checked
 * ([manifestNumericValid]: versionCode must not be negative, SDK
 * values must be at least 1); a bad range is reported NOT_INT,
 * the same red text the single numeric page shows.
 */
fun saveManifestBatch(file: File, items: List<ManifestBatchEdit>): Map<Int, BatchValueError> {
    val changed = items.withIndex().filter { it.value.newValue != it.value.oldValue }
    if (changed.isEmpty()) return emptyMap()
    val errors = LinkedHashMap<Int, BatchValueError>()
    ManifestFile.open(file).let { manifest ->
        val data = manifest.data
        // Locate every changed item once, up front.
        val located = changed.map { entry ->
            entry to manifestBatchSpot(data, entry.value)
        }
        // String items sharing one pool slot must agree.
        val byPool = HashMap<Int, MutableList<IndexedValue<ManifestBatchEdit>>>()
        for ((entry, spot) in located) {
            val item = entry.value
            if (item.kind == ManifestBatchKind.STRING) {
                byPool.getOrPut(spot.poolIndex!!) { mutableListOf() }.add(entry)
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
        for ((entry, spot) in located) {
            if (errors.containsKey(entry.index)) continue
            val item = entry.value
            when (item.kind) {
                ManifestBatchKind.STRING -> {
                    val info = manifest.poolStringInfo(spot.poolIndex!!)
                    validatePoolStringValue(item.newValue, info.isUtf8)?.let {
                        errors[entry.index] = it
                    }
                }
                ManifestBatchKind.INT -> {
                    val parsed = item.newValue.toIntOrNull()
                    if (parsed == null) {
                        errors[entry.index] = BatchValueError.NOT_INT
                    } else if (item.field != null &&
                        !manifestNumericValid(item.field, parsed)
                    ) {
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
        val spot = manifestBatchSpot(data, item)
        when (item.kind) {
            ManifestBatchKind.STRING -> {
                val info = manifest.poolStringInfo(spot.poolIndex!!)
                editManifestPoolString(file, info, item.newValue)
            }
            ManifestBatchKind.INT -> {
                val parsed = item.newValue.toIntOrNull()
                    ?: throw ManifestEditException("not an integer: ${item.newValue}")
                editManifestTypedInt(file, spot.dataPos!!, parsed) { fresh ->
                    manifestBatchVerify(fresh, item, item.newValue)
                }
            }
            ManifestBatchKind.BOOL -> {
                val parsed = if (item.newValue == "true") 0xFFFFFFFF.toInt() else 0
                editManifestTypedInt(file, spot.dataPos!!, parsed) { fresh ->
                    manifestBatchVerify(fresh, item, item.newValue)
                }
            }
        }
    }
    return emptyMap()
}

/** Build the batch items for a set of selected basic-info numeric
 *  rows (v0.1.71). [selected] holds field names ("versionCode",
 *  "minSdk", "targetSdk", "compileSdk", "debuggable"); [labels]
 *  maps each field to the display label the batch page shows.
 *  A row whose value cannot be edited (a codename compile SDK, a
 *  missing field) is skipped — it never shows a selection circle,
 *  so it should never be in the set, but a stale set must not
 *  crash the batch page. Boolean old and new values are the
 *  canonical "true" / "false" strings. */
fun manifestBasicBatchItems(
    data: ManifestData,
    selected: Set<String>,
    labels: Map<String, String>
): List<ManifestBatchEdit> {
    val out = ArrayList<ManifestBatchEdit>()
    for (field in selected) {
        val label = labels[field] ?: continue
        if (manifestBasicDataPos(data.basic, field) == null) continue
        val kindAndValue: Pair<ManifestBatchKind, String>? = when (field) {
            "debuggable" -> {
                val current = data.basic.debuggable ?: continue
                ManifestBatchKind.BOOL to if (current) "true" else "false"
            }
            "versionCode" -> ManifestBatchKind.INT to data.basic.versionCode.toString()
            "minSdk" -> {
                val current = data.basic.minSdkVersion ?: continue
                ManifestBatchKind.INT to current.toString()
            }
            "targetSdk" -> {
                val current = data.basic.targetSdkVersion ?: continue
                ManifestBatchKind.INT to current.toString()
            }
            "compileSdk" -> {
                val raw = data.basic.compileSdkVersion ?: continue
                if (raw.toIntOrNull() == null) continue
                ManifestBatchKind.INT to raw
            }
            else -> continue
        }
        val (kind, value) = kindAndValue ?: continue
        out.add(
            ManifestBatchEdit(
                layer = "basic", componentName = null, index = -1,
                name = label, kind = kind, oldValue = value, newValue = value,
                field = field
            )
        )
    }
    return out
}

/** Build the batch items for a set of selected basic-info string
 *  rows (v0.1.75). [selected] holds field names ("packageName",
 *  "versionName", "appLabel") — each of the three rows appears
 *  once, so the field name identifies the row. [labels] maps each
 *  field to the display label the batch page shows. A row whose
 *  value is not a pool string (an app label that is a resource
 *  reference, for example) has no selection circle and is
 *  skipped, like any stale selection. */
fun manifestBasicStringBatchItems(
    data: ManifestData,
    selected: Set<String>,
    labels: Map<String, String>
): List<ManifestBatchEdit> {
    val out = ArrayList<ManifestBatchEdit>()
    for (field in selected) {
        val label = labels[field] ?: continue
        val valueAndPool: Pair<String, Int?>? = when (field) {
            "packageName" -> data.basic.packageName to data.basic.packagePoolIndex
            "versionName" -> data.basic.versionName to data.basic.versionNamePoolIndex
            "appLabel" -> {
                val current = data.basic.appLabel ?: continue
                current to data.basic.appLabelPoolIndex
            }
            else -> continue
        }
        val (value, poolIndex) = valueAndPool ?: continue
        if (poolIndex == null) continue
        out.add(
            ManifestBatchEdit(
                layer = "basicString", componentName = null, index = -1,
                name = label, kind = ManifestBatchKind.STRING,
                oldValue = value, newValue = value,
                valuePoolIndex = poolIndex
            )
        )
    }
    return out
}

/** Build the batch items for a set of selected component rows
 *  (v0.1.71). [selected] holds component names — names never
 *  repeat in a manifest (v0.1.32), so the name identifies the
 *  component. A component whose name is not a pool string has no
 *  selection circle and is skipped, like any stale selection. */
fun manifestComponentBatchItems(
    data: ManifestData,
    selected: Set<String>
): List<ManifestBatchEdit> {
    val out = ArrayList<ManifestBatchEdit>()
    val components = data.groups.flatMap { it.components }
    for (name in selected) {
        val component = components.find { it.name == name } ?: continue
        val poolIndex = component.poolIndex ?: continue
        out.add(
            ManifestBatchEdit(
                layer = "componentName", componentName = name, index = -1,
                name = name, kind = ManifestBatchKind.STRING,
                oldValue = name, newValue = name,
                valuePoolIndex = poolIndex
            )
        )
    }
    return out
}

/** Build the batch items for a set of selected permission rows
 *  (v0.1.72). [selected] holds permission names — names never
 *  repeat in a manifest (the parser dedupes them, v0.1.10), so
 *  the name identifies the row. A permission whose name is not a
 *  pool string has no selection circle and is skipped, like any
 *  stale selection. */
fun manifestPermissionBatchItems(
    data: ManifestData,
    selected: Set<String>
): List<ManifestBatchEdit> {
    val out = ArrayList<ManifestBatchEdit>()
    for (name in selected) {
        val permission = data.permissions.find { it.name == name } ?: continue
        val poolIndex = permission.poolIndex ?: continue
        out.add(
            ManifestBatchEdit(
                layer = "permission", componentName = null, index = -1,
                name = name, kind = ManifestBatchKind.STRING,
                oldValue = name, newValue = name,
                valuePoolIndex = poolIndex
            )
        )
    }
    return out
}

/** One dex string in a batch edit: pool slot + label + old/new
 *  values. The label is "pool #N" (built by the caller, which
 *  owns the string resources). */
data class DexBatchEdit(
    val stringIndex: Int,
    val label: String,
    val oldValue: String,
    val newValue: String
)

/** Build the batch items for a set of selected dex string rows
 *  (v0.1.71). [selected] holds pool indices; [label] renders the
 *  row label for one index ("pool #N"). A stale index (past the
 *  end of the pool) is skipped, like any stale selection. */
fun dexBatchItems(
    dex: DexFile,
    selected: Set<Int>,
    label: (Int) -> String
): List<DexBatchEdit> {
    val out = ArrayList<DexBatchEdit>()
    for (index in selected) {
        if (index < 0 || index >= dex.stringCount) continue
        val value = dex.stringAt(index)
        out.add(DexBatchEdit(index, label(index), value, value))
    }
    return out
}

/**
 * Validate and write a batch of dex strings, in order. Same
 * contract as [saveArscBatch]: an empty map means every changed
 * item landed; a non-empty map means nothing was written;
 * anything else throws. Items whose new value equals the old one
 * are skipped.
 *
 * Two collision rules (v0.1.42: a duplicate pool value makes
 * dexdump reject the file with "Out-of-order string_ids"): a new
 * value equal to another changed item's new value, or equal to a
 * pool string this batch does not change away, is refused — the
 * later item is reported CONFLICT. A new value equal to another
 * changed item's OLD value is fine: that value leaves the pool,
 * so no duplicate remains.
 *
 * An earlier item's reorder moves every other string's index, so
 * the batch tracks each remaining item's current index and
 * re-computes it from [dexNewOrder] after every write; writing by
 * the stale original index would edit the wrong string (and a new
 * value that lands where another item's old value used to be
 * would silently swap which code reference gets which value).
 */
fun saveDexBatch(file: File, items: List<DexBatchEdit>): Map<Int, BatchValueError> {
    val changed = items.withIndex().filter { it.value.newValue != it.value.oldValue }
    if (changed.isEmpty()) return emptyMap()
    val errors = LinkedHashMap<Int, BatchValueError>()
    val poolValues = DexFile.open(file).use { it.allStrings() }
    val changedIndices = changed.map { it.value.stringIndex }.toSet()
    val seenNew = HashMap<String, Int>()
    for (entry in changed) {
        val item = entry.value
        if (item.newValue.isEmpty()) {
            errors[entry.index] = BatchValueError.EMPTY
            continue
        }
        val firstNew = seenNew.putIfAbsent(item.newValue, entry.index)
        if (firstNew != null) {
            errors[entry.index] = BatchValueError.CONFLICT
            continue
        }
        // A new value colliding with a pool string this batch does
        // not change away would land as a duplicate.
        for ((poolIndex, poolValue) in poolValues.withIndex()) {
            if (poolIndex !in changedIndices && poolValue == item.newValue) {
                errors[entry.index] = BatchValueError.CONFLICT
                break
            }
        }
    }
    if (errors.isNotEmpty()) return errors
    backupDexFile(file)
    // Current pool index of each not-yet-written item.
    val currentIndex = HashMap<Int, Int>()
    for (entry in changed) currentIndex[entry.index] = entry.value.stringIndex
    for (entry in changed) {
        val item = entry.value
        val idx = currentIndex[entry.index]
            ?: throw DexEditException("batch index lost: ${item.stringIndex}")
        // Recompute the reorder map against the file as it is now:
        // the pool may have moved since the batch started.
        val values = DexFile.open(file).use { it.allStrings() }
        val (_, oldToNew) = dexNewOrder(values, idx, item.newValue)
        editDexString(file, idx, item.newValue)
        // Every remaining item's index follows the reorder.
        for ((pos, oldIdx) in currentIndex) {
            if (pos == entry.index) continue
            currentIndex[pos] = oldToNew[oldIdx]
        }
    }
    return emptyMap()
}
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

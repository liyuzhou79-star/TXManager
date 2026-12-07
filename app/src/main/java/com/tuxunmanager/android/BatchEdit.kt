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
 *  on the batch page, like the single numeric edit page).
 *
 *  NAME (v0.1.77) is not a value at all: it renames the entry
 *  itself — a meta-data entry's android:name, or an
 *  intent-filter child's android:name. It renders like a STRING
 *  row (label + old value + text field) but writes by pointer:
 *  the attribute's data field is pointed at a new pool slot
 *  instead of rewriting the pool string in place.
 *
 *  DATA (v0.1.79) is a whole data element at once: all seven
 *  attributes (scheme / host / port / path / pathPrefix /
 *  pathPattern / mimeType) rewritten together. A data element has
 *  no android:name, so the rename primitive cannot touch it —
 *  the write path replays the single data rewrite
 *  ([ManifestFilterOp.RewriteData], v0.1.24) for each item. */
enum class ManifestBatchKind { STRING, INT, BOOL, NAME, DATA }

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
 *  for).
 *
 *  Name rows (v0.1.77) use [kind] NAME. A meta-data name row
 *  keeps the meta entry's own [layer] ("application", "manifest"
 *  or "component") and [index]; [name] / [oldValue] are the old
 *  name and [valuePoolIndex] is the name's pool slot — the write
 *  path re-points the name attribute at a new slot, it never
 *  rewrites the slot itself. A filter-child name row uses [layer]
 *  "filterChild": [componentName] is the component, [index] is
 *  the child's position in the filter's full children list,
 *  [groupType] / [filterIndex] / [childKind] locate the filter
 *  and the kind, and [recordLabel] is the journal label the
 *  single filter rename uses ("<short name> · intent-filter N ·
 *  action"), built by the caller because it knows the filter
 *  count.
 *
 *  Data rows (v0.1.79) use [kind] DATA and [layer] "filterData".
 *  [name] is the journal label ("<short name> · intent-filter N
 *  · data"), [oldValue] / [newValue] are the old / new display
 *  lines (the filled attributes in fixed order, e.g.
 *  "scheme=https, host=example.com"), and [dataAttrs] is the
 *  attribute list to write — the batch page replaces it with the
 *  edited list (same shape as the single data page builds) and
 *  [newValue] with the new display line, so [saveManifestBatch]
 *  can tell changed items apart by display line alone. */
data class ManifestBatchEdit(
    val layer: String,
    val componentName: String?,
    val index: Int,
    val name: String,
    val kind: ManifestBatchKind,
    val oldValue: String,
    val newValue: String,
    val valuePoolIndex: Int? = null,
    val field: String? = null,
    val groupType: String? = null,
    val filterIndex: Int = -1,
    val childKind: String? = null,
    val recordLabel: String? = null,
    val dataAttrs: List<ManifestDataEdit> = emptyList()
)

/** Why one batch item cannot be saved. The whole batch is blocked
 *  when any item fails; the UI shows the reason under that row.
 *  DUPLICATE (v0.1.77) is the name batch's own reason: the new
 *  name already exists in the same scope (a sibling, or another
 *  item in this batch). */
enum class BatchValueError { EMPTY, TOO_LONG, NOT_INT, CONFLICT, DUPLICATE }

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
    // A name item (v0.1.77) is located by its pool slot, never by
    // name: an earlier item in the same batch may have renamed a
    // name to the one this item is looking for. A filter child
    // carries its name slot already, like a component name; a
    // meta-data name is looked up by (layer, component, index)
    // and its name slot read off the entry.
    if (item.kind == ManifestBatchKind.NAME) {
        if (item.layer == "filterChild") {
            val poolIndex = item.valuePoolIndex
                ?: throw ManifestEditException(
                    "name is not a pool string: ${item.name}"
                )
            return ManifestBatchSpot(poolIndex, null)
        }
        val meta = manifestBatchEntry(data, item)
            ?: throw ManifestEditException("meta-data entry not found: ${item.name}")
        return ManifestBatchSpot(
            meta.namePoolIndex
                ?: throw ManifestEditException(
                    "meta-data name is not a pool string: ${item.name}"
                ),
            null
        )
    }
    // A data item (v0.1.79) is located by position, never by
    // value: an earlier item in the same batch may have rewritten
    // a data line to the one this item is looking for. The spot
    // carries neither a pool slot nor a data field — the write
    // path replays the whole-element rewrite, which re-locates
    // the child itself. Locating here still throws for a stale
    // selection, like every other branch.
    if (item.kind == ManifestBatchKind.DATA) {
        manifestFilterDataChild(data, item)
            ?: throw ManifestEditException("data element not found: ${item.name}")
        return ManifestBatchSpot(null, null)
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

/** The scope two name items share when their new names must not
 *  collide (v0.1.77): one filter + one kind for filter children,
 *  one meta-data parent list for meta-data names. */
private fun manifestBatchNameScope(item: ManifestBatchEdit): String {
    return if (item.layer == "filterChild") {
        "filter:${item.groupType}:${item.componentName}:${item.filterIndex}:${item.childKind}"
    } else {
        "meta:${item.layer}:${item.componentName}"
    }
}

/** The names already in [item]'s scope, not counting the item
 *  itself — a new name colliding with one of them cannot land
 *  (the single filter rename refuses it, and the meta-data rename
 *  primitive does the same). Null when the item cannot be located
 *  in fresh data (a stale selection; the write path throws for
 *  it, like any other missing item). */
private fun manifestBatchNameSiblings(
    data: ManifestData,
    item: ManifestBatchEdit
): List<String>? {
    if (item.layer == "filterChild") {
        val component = data.groups
            .find { it.type == item.groupType }
            ?.components?.find { it.name == item.componentName }
            ?: return null
        val filter = component.intentFilters.getOrNull(item.filterIndex)
            ?: return null
        val child = filter.children.getOrNull(item.index) ?: return null
        if (child.kind != item.childKind) return null
        return filter.children
            .filterIndexed { index, _ -> index != item.index }
            .filter { it.kind == item.childKind }
            .map { it.value }
    }
    val list = when (item.layer) {
        "application" -> data.applicationMetaData
        "manifest" -> data.manifestMetaData
        "component" -> data.groups.flatMap { it.components }
            .find { it.name == item.componentName }?.metaData ?: return null
        else -> return null
    }
    return list.filterIndexed { index, _ -> index != item.index }.map { it.name }
}

/**
 * Validate and write a batch of manifest values, in order. Same
 * contract as [saveArscBatch]: an empty map means every changed
 * item landed; a non-empty map means nothing was written;
 * anything else throws. Items whose new value equals the old one
 * are skipped. Meta-data items (v0.1.70), basic-info numeric items
 * and component-name items (v0.1.71), permission items (v0.1.72),
 * basic-info string items (v0.1.75) and name items — meta-data
 * names and intent-filter child names (v0.1.77) — all go through
 * this one function, so one batch page can mix them. Data items
 * (v0.1.79) go through it too: each one replays the single data
 * rewrite for its element, so one save rewrites several data
 * elements' whole attribute sets at once.
 *
 * Two string items that share one pool slot must agree on the new
 * value — the slot holds one string, so two different new values
 * cannot both land. The later one is reported CONFLICT. Same new
 * value is fine: the slot is written twice with the same value
 * and the change journal merges by pool key into one entry.
 * Name items (v0.1.77) follow the same grouping, but only among
 * themselves: renaming re-points an attribute at a new slot, it
 * never rewrites the slot, so a name item and a value item that
 * happen to share a slot do not conflict with each other — only
 * two name items sharing a slot must agree. A name item must
 * also not collide with a name already in its scope (a sibling,
 * or another name item in this batch): the later one is reported
 * DUPLICATE. Two items that already share one name slot are
 * exempt from that rule: they are the same name today, so taking
 * the same new name together creates no new duplicate — each
 * pointer is rewritten and the journal merges by pool key. The
 * write passes that approval down: when an earlier item in the
 * same batch already renamed a same-slot entry in the same
 * scope to the same new value, the rename is called with
 * allowExistingName=true, or the primitive's own sibling check
 * would trip on the batch's first write. A basic-info integer is also range-checked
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
        // Name items sharing one name pool slot must agree too
        // (v0.1.77) — same rule, separate grouping: a name item
        // re-points, it never rewrites the slot, so it is only
        // grouped with other name items.
        val nameByPool = HashMap<Int, MutableList<IndexedValue<ManifestBatchEdit>>>()
        for ((entry, spot) in located) {
            val item = entry.value
            if (item.kind == ManifestBatchKind.NAME) {
                nameByPool.getOrPut(spot.poolIndex!!) { mutableListOf() }.add(entry)
            }
        }
        for ((_, same) in nameByPool) {
            if (same.size > 1) {
                val firstNew = same.first().value.newValue
                for (entry in same.drop(1)) {
                    if (entry.value.newValue != firstNew) {
                        errors[entry.index] = BatchValueError.CONFLICT
                    }
                }
            }
        }
        // New names claimed by earlier name items in the same
        // scope, so a later item cannot take the same name twice.
        // The claim carries the pool index: two items that already
        // share one name slot (they are the same name today) may
        // take the same new name together — each pointer is
        // rewritten, and the journal merges by pool key into one
        // entry (v0.1.70 grouping). Only a different slot claiming
        // the same new name is a duplicate.
        val seenNameNew = HashMap<String, MutableMap<String, Int>>()
        // New display lines claimed by changed data items, keyed
        // by filter (v0.1.79): a later data item in the same
        // filter cannot take a line an earlier one already
        // claimed — the single data page refuses the same
        // duplicates, so the batch does too.
        val claimedDataLines = HashMap<String, MutableSet<String>>()
        // The pool's encoding is file-wide; slot 0 always exists
        // in a parsed manifest (element names live in the pool).
        val poolIsUtf8 by lazy { manifest.poolStringInfo(0).isUtf8 }
        // Per-item value validation.
        for ((entry, spot) in located) {
            if (errors.containsKey(entry.index)) continue
            val item = entry.value
            when (item.kind) {
                ManifestBatchKind.DATA -> {
                    val newAttrs = item.dataAttrs
                    if (newAttrs.isEmpty()) {
                        errors[entry.index] = BatchValueError.EMPTY
                        continue
                    }
                    val newLine = manifestDataDisplayLine(newAttrs)
                    for (attr in newAttrs) {
                        if (attr.name !in manifestFilterDataAttrNames) {
                            throw ManifestEditException(
                                "unknown data attribute: ${attr.name}"
                            )
                        }
                        when (attr.dataType) {
                            0x03 -> {
                                validatePoolStringValue(
                                    attr.value, poolIsUtf8
                                )?.let { errors[entry.index] = it }
                            }
                            0x10 -> {
                                if (attr.value.toIntOrNull() == null) {
                                    errors[entry.index] = BatchValueError.NOT_INT
                                }
                            }
                            0x12 -> {
                                if (attr.value != "true" && attr.value != "false") {
                                    errors[entry.index] = BatchValueError.NOT_INT
                                }
                            }
                            else -> {
                                // A type the editor cannot rewrite
                                // is copied verbatim (v0.1.24); the
                                // value text is never interpreted.
                            }
                        }
                        if (errors.containsKey(entry.index)) break
                    }
                    if (!errors.containsKey(entry.index)) {
                        // A new line must not match any other data
                        // line in the filter — judged against the
                        // siblings' CURRENT lines, not their new
                        // ones: the parser dedupes identical
                        // children on re-read
                        // (ManFilterBuilder.build keeps the first
                        // (kind, value)), so a transient duplicate
                        // would make the second item unlocatable
                        // when the write loop re-parses. A swap of
                        // two lines is refused the same way (each
                        // new line already exists in the filter),
                        // exactly like the name batch. A line an
                        // earlier item in this batch already
                        // claimed counts too.
                        val filterKey = "${item.groupType}:" +
                            "${item.componentName}:${item.filterIndex}"
                        val claimed = claimedDataLines
                            .getOrPut(filterKey) { mutableSetOf() }
                        val filter = data.groups
                            .find { it.type == item.groupType }
                            ?.components?.find { it.name == item.componentName }
                            ?.intentFilters?.getOrNull(item.filterIndex)
                        val siblingLines = filter?.children
                            ?.filterIndexed { index, _ -> index != item.index }
                            ?.filter { it.kind == "data" }
                            ?.map { it.value } ?: emptyList()
                        if (newLine in claimed || newLine in siblingLines) {
                            errors[entry.index] = BatchValueError.DUPLICATE
                        } else {
                            claimed += newLine
                        }
                    }
                }
                ManifestBatchKind.STRING -> {
                    val info = manifest.poolStringInfo(spot.poolIndex!!)
                    validatePoolStringValue(item.newValue, info.isUtf8)?.let {
                        errors[entry.index] = it
                    }
                }
                ManifestBatchKind.NAME -> {
                    // manifestBatchSpot throws for a name item
                    // without a pool slot, so this is non-null.
                    val poolIndex = spot.poolIndex!!
                    val info = manifest.poolStringInfo(poolIndex)
                    if (item.newValue.isBlank()) {
                        errors[entry.index] = BatchValueError.EMPTY
                    } else {
                        validatePoolStringValue(item.newValue, info.isUtf8)?.let {
                            errors[entry.index] = it
                        }
                    }
                    if (!errors.containsKey(entry.index)) {
                        val scope = manifestBatchNameScope(item)
                        val claimed = seenNameNew.getOrPut(scope) { mutableMapOf() }
                        val claimedPool = claimed[item.newValue]
                        val siblings = manifestBatchNameSiblings(data, item)
                        if ((claimedPool != null && claimedPool != poolIndex) ||
                            (siblings != null && item.newValue in siblings)
                        ) {
                            errors[entry.index] = BatchValueError.DUPLICATE
                        } else {
                            claimed[item.newValue] = poolIndex
                        }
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
    for ((changedIndex, entry) in changed.withIndex()) {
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
            ManifestBatchKind.NAME -> {
                // A shared-slot same-value follow-up (v0.1.77):
                // an earlier item in this batch already renamed a
                // same-slot meta-data entry in the same scope to
                // this same new name, so the meta rename
                // primitive's sibling check would trip on the
                // batch's own earlier write. The batch validation
                // already approved the pair, so the primitive is
                // told to skip its check for this one write. A
                // first item never needs it: no sibling holds the
                // new name yet, and a pre-existing one would have
                // failed validation. (Filter children cannot hit
                // this: the parser dedupes repeated children, so
                // two same-slot children never reach the batch.)
                val allowExistingName = changed.take(changedIndex).any { earlier ->
                    val other = earlier.value
                    other.kind == ManifestBatchKind.NAME &&
                        manifestBatchNameScope(other) ==
                        manifestBatchNameScope(item) &&
                        other.newValue == item.newValue &&
                        other.valuePoolIndex == item.valuePoolIndex
                }
                if (item.layer == "filterChild") {
                    // The kind and the ordinal are re-computed from
                    // the freshly parsed filter: renaming never
                    // reorders children, so the child's position
                    // is stable, but recomputing is the safest
                    // read.
                    val component = data.groups
                        .find { it.type == item.groupType }
                        ?.components?.find { it.name == item.componentName }
                        ?: throw ManifestEditException(
                            "component not found: ${item.componentName}"
                        )
                    val filter = component.intentFilters
                        .getOrNull(item.filterIndex)
                        ?: throw ManifestEditException("filter not found")
                    val child = filter.children.getOrNull(item.index)
                        ?: throw ManifestEditException("filter child not found")
                    if (child.kind != item.childKind) {
                        throw ManifestEditException("filter child moved")
                    }
                    val ordinal = filter.children
                        .take(item.index)
                        .count { it.kind == item.childKind }
                    editManifestFilter(
                        file,
                        ManifestFilterTarget(
                            item.groupType!!, item.componentName!!, item.filterIndex
                        ),
                        ManifestFilterOp.Rename(
                            item.childKind!!, ordinal, item.newValue
                        )
                    )
                } else {
                    editManifestMetaDataName(
                        file,
                        ManifestMetaDataTarget(
                            item.layer, item.groupType,
                            item.componentName, item.index
                        ),
                        item.newValue, allowExistingName
                    )
                }
            }
            ManifestBatchKind.DATA -> {
                // A whole-element rewrite (v0.1.79): re-locate the
                // child in the freshly parsed file, recompute its
                // data ordinal (rewriting never reorders children,
                // but recomputing is the safest read), and take
                // each attribute's type and raw data from the
                // fresh child — a newly added attribute has
                // neither, so it goes in as a string. The rewrite
                // itself appends pool strings, re-parses and
                // verifies, like the single data edit.
                val child = manifestFilterDataChild(data, item)
                    ?: throw ManifestEditException(
                        "data element not found: ${item.name}"
                    )
                val filter = data.groups
                    .find { it.type == item.groupType }
                    ?.components?.find { it.name == item.componentName }
                    ?.intentFilters?.getOrNull(item.filterIndex)
                    ?: throw ManifestEditException("filter not found")
                val ordinal = manifestFilterDataOrdinal(filter, item.index)
                val edits = item.dataAttrs.map { attr ->
                    val fresh = child.dataAttrs.find { it.name == attr.name }
                    ManifestDataEdit(
                        attr.name, attr.value,
                        fresh?.dataType ?: 0x03, fresh?.data ?: -1
                    )
                }
                editManifestFilter(
                    file,
                    ManifestFilterTarget(
                        item.groupType!!, item.componentName!!, item.filterIndex
                    ),
                    ManifestFilterOp.RewriteData(ordinal, edits)
                )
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

/** Build the batch items for a set of selected meta-data rows,
 *  renaming the entries themselves (v0.1.77). [selected] holds
 *  the same (layer, component, index) triples the value batch
 *  uses — one circle selects the row, the bottom bar's two
 *  buttons decide whether the batch edits values or names. A
 *  row whose name is not a pool string has no name circle and is
 *  skipped, like any stale selection. The layer stays the
 *  entry's own layer ("application", "manifest" or "component");
 *  the NAME kind says the item renames the name. */
fun manifestMetaDataNameBatchItems(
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
        val poolIndex = meta.namePoolIndex ?: continue
        val groupType = if (layer == "component") {
            data.groups
                .find { group ->
                    group.components.any { it.name == componentName }
                }?.type
        } else {
            null
        }
        out.add(
            ManifestBatchEdit(
                layer = layer, componentName = componentName, index = index,
                name = meta.name, kind = ManifestBatchKind.NAME,
                oldValue = meta.name, newValue = meta.name,
                valuePoolIndex = poolIndex, groupType = groupType
            )
        )
    }
    return out
}

/** Build the batch items for a set of selected intent-filter
 *  child rows, renaming the children (v0.1.77). [selected] holds
 *  (filter target, child index) pairs; the child index is the
 *  position in the filter's full children list, kinds mixed.
 *  Only action and category children can be renamed — a data
 *  child has no android:name, so it never shows a circle and is
 *  skipped here, like any stale selection. The journal label is
 *  built here, where the filter count is known: a lone filter
 *  is "intent-filter", several are numbered, exactly like the
 *  single rename records it. */
fun manifestFilterChildBatchItems(
    data: ManifestData,
    selected: Set<Pair<ManifestFilterTarget, Int>>
): List<ManifestBatchEdit> {
    val out = ArrayList<ManifestBatchEdit>()
    for ((target, childIndex) in selected) {
        val component = data.groups
            .find { it.type == target.groupType }
            ?.components?.find { it.name == target.componentName }
            ?: continue
        val filter = component.intentFilters.getOrNull(target.filterIndex)
            ?: continue
        val child = filter.children.getOrNull(childIndex) ?: continue
        if (child.kind != "action" && child.kind != "category") continue
        val poolIndex = child.namePoolIndex ?: continue
        val header = if (component.intentFilters.size == 1) {
            "intent-filter"
        } else {
            "intent-filter ${target.filterIndex + 1}"
        }
        val shortName = component.name.substringAfterLast('.')
        out.add(
            ManifestBatchEdit(
                layer = "filterChild", componentName = target.componentName,
                index = childIndex, name = child.value,
                kind = ManifestBatchKind.NAME,
                oldValue = child.value, newValue = child.value,
                valuePoolIndex = poolIndex,
                groupType = target.groupType,
                filterIndex = target.filterIndex,
                childKind = child.kind,
                recordLabel = "$shortName · $header · ${child.kind}"
            )
        )
    }
    return out
}

/** One data element's display line (v0.1.79): the filled
 *  attributes in the fixed [manifestFilterDataAttrNames] order,
 *  "scheme=https, host=example.com" — the same spelling the
 *  single data page shows, and the same spelling the parser
 *  produces for [ManifestFilterChild.value]. Empty values are
 *  not written (an empty field means the element does not carry
 *  that attribute). */
fun manifestDataDisplayLine(attrs: List<ManifestDataEdit>): String {
    return manifestFilterDataAttrNames.mapNotNull { name ->
        attrs.find { it.name == name }
            ?.takeIf { it.value.isNotEmpty() }
            ?.let { "$name=${it.value}" }
    }.joinToString(", ")
}

/** The same display line, from the batch page's per-attribute
 *  values (v0.1.79). The page keeps one text per attribute name;
 *  empty means absent, exactly like the single data page. */
fun manifestDataValuesDisplayLine(values: Map<String, String>): String {
    return manifestFilterDataAttrNames.mapNotNull { name ->
        values[name]?.takeIf { it.isNotEmpty() }?.let { "$name=$it" }
    }.joinToString(", ")
}

/** One parsed data attribute as a rewrite edit (v0.1.79): the
 *  typed-value type and raw data ride along, so a rewrite keeps
 *  an attribute's original type (aapt2 writes them all as
 *  strings, but a hand-built manifest may hold an integer port
 *  or a boolean) instead of forcing everything to strings. */
fun manifestDataAttrToEdit(attr: ManifestDataAttr): ManifestDataEdit {
    return ManifestDataEdit(attr.name, attr.value, attr.dataType, attr.data)
}

/** The data child one batch item points at, looked up by
 *  (group type, component, filter index, child index) in freshly
 *  parsed data — by position, never by name or value, so two
 *  identical data elements never mix. Null when the component,
 *  the filter or the child is not there, or the child is not a
 *  data element. */
fun manifestFilterDataChild(
    data: ManifestData,
    item: ManifestBatchEdit
): ManifestFilterChild? {
    val component = data.groups
        .find { it.type == item.groupType }
        ?.components?.find { it.name == item.componentName }
        ?: return null
    val filter = component.intentFilters.getOrNull(item.filterIndex)
        ?: return null
    val child = filter.children.getOrNull(item.index) ?: return null
    if (child.kind != "data") return null
    return child
}

/** The data child's ordinal among the filter's data children
 *  (v0.1.79): how many data children come before [childIndex] in
 *  the filter's full children list. Rewriting never reorders
 *  children, but the ordinal is recomputed from the freshly
 *  parsed filter before every write, never stored — the same
 *  rule the name batch uses for its ordinals. */
fun manifestFilterDataOrdinal(filter: ManifestIntentFilter, childIndex: Int): Int {
    return filter.children.take(childIndex).count { it.kind == "data" }
}

/** Build the batch items for a set of selected intent-filter
 *  data rows (v0.1.79). [selected] holds the same (filter
 *  target, child index) pairs the name batch uses — one circle
 *  selects the row, the bottom bar's three buttons decide
 *  whether the batch edits values, names or data. Only data
 *  children build an item here; an action / category child is
 *  skipped, like any stale selection. The item's [name] is the
 *  journal label, its old and new values are the display line,
 *  and [dataAttrs] is the current attribute snapshot the batch
 *  page edits from. */
fun manifestFilterDataBatchItems(
    data: ManifestData,
    selected: Set<Pair<ManifestFilterTarget, Int>>
): List<ManifestBatchEdit> {
    val out = ArrayList<ManifestBatchEdit>()
    for ((target, childIndex) in selected) {
        val component = data.groups
            .find { it.type == target.groupType }
            ?.components?.find { it.name == target.componentName }
            ?: continue
        val filter = component.intentFilters.getOrNull(target.filterIndex)
            ?: continue
        val child = filter.children.getOrNull(childIndex) ?: continue
        if (child.kind != "data") continue
        val header = if (component.intentFilters.size == 1) {
            "intent-filter"
        } else {
            "intent-filter ${target.filterIndex + 1}"
        }
        val shortName = component.name.substringAfterLast('.')
        val label = "$shortName · $header · data"
        val edits = child.dataAttrs.map { manifestDataAttrToEdit(it) }
        val line = manifestDataDisplayLine(edits)
        out.add(
            ManifestBatchEdit(
                layer = "filterData", componentName = target.componentName,
                index = childIndex, name = label,
                kind = ManifestBatchKind.DATA,
                oldValue = line, newValue = line,
                groupType = target.groupType,
                filterIndex = target.filterIndex,
                childKind = "data",
                recordLabel = label,
                dataAttrs = edits
            )
        )
    }
    return out
}

/** The filters a batch add of one data element goes to (v0.1.80).
 *  [selected] holds the filter targets whose group-header circle
 *  is on. A target that is no longer in the parsed data (a stale
 *  selection) is skipped, like any stale selection. The result
 *  follows the manifest's own order — groups, then components,
 *  then filter index — not the selection set's order, so the
 *  batch-add page lists its targets in list order. */
fun manifestFilterAddDataTargets(
    data: ManifestData,
    selected: Set<ManifestFilterTarget>
): List<ManifestFilterTarget> {
    val out = ArrayList<ManifestFilterTarget>()
    for (group in data.groups) {
        for (component in group.components) {
            for (filterIndex in component.intentFilters.indices) {
                val target = ManifestFilterTarget(
                    group.type, component.name, filterIndex
                )
                if (target in selected) out.add(target)
            }
        }
    }
    return out
}

/**
 * Validate and add one new data element to each of [targets],
 * all carrying the same attributes (v0.1.80). Returns an empty
 * map when every target got its new element; otherwise a map of
 * target position -> why it cannot be saved, and the file is
 * left untouched (validation runs before any write).
 *
 * The attributes are the filled ones only — empty means absent,
 * exactly like the single data page. A new element is all
 * strings (aapt2 writes data attributes as strings, port
 * included); there is no "original type" to keep, so unlike a
 * rewrite there is nothing typed to validate beyond the pool
 * length. A target whose filter already holds this display line
 * is a duplicate; two targets taking the same line is fine —
 * they are different filters, each with its own element.
 *
 * A target that is no longer in the file throws (the same rule
 * as the other batch writers: validation failures are returned,
 * anything else throws). Only a disk error mid-write can strand
 * a partial batch — validation guarantees no target fails for a
 * value reason once writing has started. The backup is taken
 * once, before the first write, so restoring undoes the whole
 * batch at once (v0.1.7 / v0.1.8).
 */
fun saveManifestBatchAddData(
    file: File,
    targets: List<ManifestFilterTarget>,
    attrs: List<Pair<String, String>>
): Map<Int, BatchValueError> {
    val errors = LinkedHashMap<Int, BatchValueError>()
    if (attrs.isEmpty()) {
        for (index in targets.indices) {
            errors[index] = BatchValueError.EMPTY
        }
        return errors
    }
    val manifest = ManifestFile.open(file)
    val data = manifest.data
    // The pool's encoding is file-wide; slot 0 always exists in
    // a parsed manifest (element names live in the pool).
    val poolIsUtf8 by lazy { manifest.poolStringInfo(0).isUtf8 }
    val newLine = manifestDataValuesDisplayLine(attrs.toMap())
    for ((index, target) in targets.withIndex()) {
        val filter = data.groups
            .find { it.type == target.groupType }
            ?.components?.find { it.name == target.componentName }
            ?.intentFilters?.getOrNull(target.filterIndex)
            ?: throw ManifestEditException(
                "filter not found: ${target.componentName}"
            )
        for ((_, value) in attrs) {
            validatePoolStringValue(value, poolIsUtf8)?.let {
                errors[index] = it
            }
            if (errors.containsKey(index)) break
        }
        if (!errors.containsKey(index)) {
            val siblingLines = filter.children
                .filter { it.kind == "data" }
                .map { it.value }
            if (newLine in siblingLines) {
                errors[index] = BatchValueError.DUPLICATE
            }
        }
    }
    if (errors.isNotEmpty()) return errors
    backupManifestFile(file)
    for (target in targets) {
        editManifestFilter(
            file, target, ManifestFilterOp.AddData(attrs)
        )
    }
    return emptyMap()
}

/**
 * Delete every data element in [items] at once (v0.1.80).
 * [items] are the batch items the data batch builder makes
 * (v0.1.79) — they already carry the (group, component, filter,
 * child index) position and the display line. Every item is
 * resolved against a freshly parsed file first: any item that no
 * longer points at a data element aborts the whole batch before
 * anything is written and before the backup is taken (an expired
 * selection never writes). Then the backup is taken once, and
 * each filter's deletions run from the highest data ordinal
 * down, so deleting one never moves the ordinal of the next —
 * each [editManifestFilter] call re-reads the file anyway. The
 * backup is taken once, so restoring undoes the whole batch at
 * once (v0.1.7 / v0.1.8). A disk error mid-write can strand a
 * partial batch; the caller records only the deletions that
 * landed.
 */
fun deleteManifestBatchData(file: File, items: List<ManifestBatchEdit>) {
    val manifest = ManifestFile.open(file)
    val data = manifest.data
    // Resolve every item up front, before the backup and before
    // any write — a stale item aborts the batch, it never writes
    // half of it.
    val resolved = items.map { item ->
        manifestFilterDataChild(data, item)
            ?: throw ManifestEditException(
                "data element not found: ${item.name}"
            )
        val filter = data.groups
            .find { it.type == item.groupType }
            ?.components?.find { it.name == item.componentName }
            ?.intentFilters?.getOrNull(item.filterIndex)
            ?: throw ManifestEditException("filter not found")
        val ordinal = manifestFilterDataOrdinal(filter, item.index)
        Triple(
            item,
            ManifestFilterTarget(
                item.groupType!!, item.componentName!!, item.filterIndex
            ),
            ordinal
        )
    }
    backupManifestFile(file)
    val byFilter = resolved.groupBy { it.second }
    for ((target, group) in byFilter) {
        for ((_, _, ordinal) in group.sortedByDescending { it.third }) {
            editManifestFilter(
                file, target, ManifestFilterOp.Delete("data", ordinal)
            )
        }
    }
}

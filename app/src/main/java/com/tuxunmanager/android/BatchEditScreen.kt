package com.tuxunmanager.android

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File

/** One row on a batch edit page (v0.1.70): the entry name, its
 *  original value, and the input for the new value. A boolean row
 *  shows a switch instead of a text box. [errorRes] is the string
 *  shown in red under the row, or null when the row is fine. */
@Composable
private fun BatchEditRow(
    label: String,
    oldValue: String,
    newValue: String,
    onNewValue: (String) -> Unit,
    errorRes: Int?,
    isNumber: Boolean = false,
    isBoolean: Boolean = false
) {
    Text(text = label, fontSize = 15.sp)
    Text(
        text = stringResource(R.string.batch_edit_original_value, oldValue),
        fontSize = 12.sp,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier.padding(top = 2.dp)
    )
    if (isBoolean) {
        Row(
            Modifier
                .fillMaxWidth()
                .padding(top = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = stringResource(
                    if (newValue == "true") R.string.manifest_yes
                    else R.string.manifest_no
                ),
                fontSize = 14.sp,
                modifier = Modifier.weight(1f)
            )
            Switch(
                checked = newValue == "true",
                onCheckedChange = { onNewValue(if (it) "true" else "false") }
            )
        }
    } else {
        TextField(
            value = newValue,
            onValueChange = onNewValue,
            placeholder = { Text(stringResource(R.string.arsc_edit_new_value)) },
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.Transparent,
                unfocusedContainerColor = Color.Transparent,
                focusedIndicatorColor = MtBlue,
                unfocusedIndicatorColor = MtBlue
            ),
            singleLine = true,
            keyboardOptions = if (isNumber) {
                KeyboardOptions(keyboardType = KeyboardType.Number)
            } else {
                KeyboardOptions.Default
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 4.dp)
        )
    }
    val error = errorRes
    if (error != null) {
        Text(
            text = stringResource(error),
            fontSize = 14.sp,
            color = MaterialTheme.colorScheme.error,
            modifier = Modifier.padding(top = 4.dp)
        )
    }
}

/** One data element on a batch edit page (v0.1.79): the
 *  journal label, its original display line, and one text field
 *  per data attribute (seven, in fixed order) — the same fields
 *  the single data page shows. An empty field means the element
 *  does not carry that attribute. [errorRes] is the string shown
 *  in red under the row, or null when the row is fine. */
@Composable
private fun BatchDataEditRow(
    label: String,
    oldValue: String,
    values: Map<String, String>,
    onValue: (String, String) -> Unit,
    errorRes: Int?
) {
    Text(text = label, fontSize = 15.sp)
    Text(
        text = stringResource(R.string.batch_edit_original_value, oldValue),
        fontSize = 12.sp,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier.padding(top = 2.dp)
    )
    for (attrName in manifestFilterDataAttrNames) {
        Text(
            text = attrName,
            fontSize = 13.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(top = 12.dp)
        )
        TextField(
            value = values[attrName] ?: "",
            onValueChange = { onValue(attrName, it) },
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.Transparent,
                unfocusedContainerColor = Color.Transparent,
                focusedIndicatorColor = MtBlue,
                unfocusedIndicatorColor = MtBlue
            ),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
    }
    val error = errorRes
    if (error != null) {
        Text(
            text = stringResource(error),
            fontSize = 14.sp,
            color = MaterialTheme.colorScheme.error,
            modifier = Modifier.padding(top = 4.dp)
        )
    }
}

/** Batch-edit several arsc strings at once (v0.1.70). Every row is
 *  one pool string; one save writes them all back together (one
 *  backup, one error map — a bad value anywhere saves nothing).
 *  On success each changed row is recorded in the repack change
 *  list under the same key a single edit uses
 *  ("pool:<pool index>"), and the caller reloads its list when
 *  [onSaved] fires. */
@Composable
fun ArscBatchEditScreen(
    arscFile: File,
    items: List<ArscBatchEdit>,
    onBack: () -> Unit,
    onSaved: () -> Unit
) {
    var newValues by remember { mutableStateOf(items.map { it.newValue }) }
    var errors by remember { mutableStateOf<Map<Int, BatchValueError>>(emptyMap()) }
    var saving by remember { mutableStateOf(false) }
    var saveError by remember { mutableStateOf<Int?>(null) }
    var showDiscard by remember { mutableStateOf(false) }
    val saveScope = rememberCoroutineScope()

    val edited = items.mapIndexed { index, item ->
        item.copy(newValue = newValues[index])
    }
    val changed = edited.any { it.newValue != it.oldValue }

    fun tryLeave() {
        if (saving) return
        if (changed) showDiscard = true else onBack()
    }
    // System back must not skip the discard check or the edit page.
    BackHandler(enabled = true) { tryLeave() }

    fun doSave() {
        saving = true
        saveError = null
        errors = emptyMap()
        saveScope.launch(Dispatchers.IO) {
            try {
                val found = saveArscBatch(arscFile, edited)
                withContext(Dispatchers.Main) {
                    saving = false
                    if (found.isEmpty()) {
                        // Record each changed row for the repack
                        // change list (v0.1.11). Recording must
                        // never fail the save itself.
                        try {
                            for (item in edited) {
                                if (item.newValue == item.oldValue) continue
                                recordRepackChange(
                                    arscChangesFile(arscFile),
                                    RepackChange(
                                        RepackFile.ARSC,
                                        "pool:${item.valueIndex}",
                                        item.label,
                                        item.oldValue,
                                        item.newValue
                                    )
                                )
                            }
                        } catch (_: Exception) {
                        }
                        onSaved()
                    } else {
                        errors = found
                    }
                }
            } catch (_: Exception) {
                withContext(Dispatchers.Main) {
                    saving = false
                    saveError = R.string.arsc_edit_failed
                }
            }
        }
    }

    Column(Modifier.fillMaxSize()) {
        MtTopBarOneLine(
            title = stringResource(R.string.batch_edit_title, items.size),
            onBack = { tryLeave() },
            actions = {
                IconButton(
                    onClick = { doSave() },
                    enabled = changed && !saving
                ) {
                    Icon(
                        Icons.Filled.Save, stringResource(R.string.save),
                        // v0.1.84: dim when disabled, like
                        // EditorBarIcon — a fixed white tint stays
                        // white when the button is disabled, so it
                        // looked tappable with nothing changed.
                        tint = if (changed && !saving) {
                            Color.White
                        } else {
                            Color.White.copy(alpha = 0.38f)
                        }
                    )
                }
            }
        )
        val scroll = rememberScrollState()
        Column(
            Modifier
                .fillMaxSize()
                .verticalScroll(scroll)
                .padding(12.dp)
        ) {
            Text(
                text = stringResource(R.string.batch_edit_hint),
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(Modifier.height(12.dp))
            for ((index, item) in edited.withIndex()) {
                if (index > 0) Spacer(Modifier.height(16.dp))
                BatchEditRow(
                    label = item.label,
                    oldValue = item.oldValue,
                    newValue = newValues[index],
                    onNewValue = { value ->
                        newValues = newValues.toMutableList().also { it[index] = value }
                        // A row the user just edited is no longer
                        // necessarily wrong; the next save re-checks.
                        if (errors.containsKey(index)) {
                            errors = errors - index
                        }
                    },
                    errorRes = when (errors[index]) {
                        BatchValueError.EMPTY -> R.string.batch_edit_empty
                        BatchValueError.TOO_LONG -> R.string.arsc_edit_too_long
                        else -> null
                    }
                )
            }
            val failed = saveError
            if (failed != null) {
                Text(
                    text = stringResource(failed),
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
            if (saving) {
                MtSquareProgress(null, Modifier.padding(top = 16.dp))
            }
        }
    }

    if (showDiscard) {
        MtDialog(
            onDismiss = { showDiscard = false },
            title = stringResource(R.string.arsc_edit_discard_title),
            leftButton = {
                MtTextButton(stringResource(R.string.cancel)) { showDiscard = false }
            },
            rightButtons = {
                MtTextButton(stringResource(R.string.arsc_edit_discard)) {
                    if (!saving) { showDiscard = false; onBack() }
                }
            }
        ) {
            Text(
                text = stringResource(R.string.arsc_edit_discard_text),
                fontSize = 14.sp
            )
        }
    }
}

/** Batch-edit several manifest meta-data entries at once (v0.1.70).
 *  Same shape as the arsc page: one save writes them all back
 *  together, a bad value anywhere saves nothing, and each changed
 *  row is recorded under the same key a single edit uses — a
 *  string row under "pool:<pool index>", an integer or boolean
 *  row under "field:metaData:<layer or component>:<name>". */
@Composable
fun ManifestBatchEditScreen(
    manifestFile: File,
    items: List<ManifestBatchEdit>,
    onBack: () -> Unit,
    onSaved: () -> Unit
) {
    var newValues by remember { mutableStateOf(items.map { it.newValue }) }
    // One text per data attribute, for DATA rows (v0.1.79): the
    // batch page edits seven fields per data element, not one
    // value. The display line in newValues stays the source for
    // "changed" — it is recomputed from this map below.
    var newDataValues by remember {
        mutableStateOf(items.map { item ->
            item.dataAttrs.associate { it.name to it.value }
        })
    }
    var errors by remember { mutableStateOf<Map<Int, BatchValueError>>(emptyMap()) }
    var saving by remember { mutableStateOf(false) }
    var saveError by remember { mutableStateOf<Int?>(null) }
    var showDiscard by remember { mutableStateOf(false) }
    val context = LocalContext.current
    val saveScope = rememberCoroutineScope()

    val edited = items.mapIndexed { index, item ->
        if (item.kind == ManifestBatchKind.DATA) {
            val values = newDataValues[index]
            val edits = manifestFilterDataAttrNames.mapNotNull { name ->
                values[name]?.takeIf { it.isNotEmpty() }?.let { value ->
                    val original = item.dataAttrs.find { it.name == name }
                    ManifestDataEdit(
                        name, value,
                        original?.dataType ?: 0x03, original?.data ?: -1
                    )
                }
            }
            item.copy(
                newValue = manifestDataValuesDisplayLine(values),
                dataAttrs = edits
            )
        } else {
            item.copy(newValue = newValues[index])
        }
    }
    val changed = edited.any { it.newValue != it.oldValue }

    fun tryLeave() {
        if (saving) return
        if (changed) showDiscard = true else onBack()
    }
    // System back must not skip the discard check or the edit page.
    BackHandler(enabled = true) { tryLeave() }

    fun doSave() {
        saving = true
        saveError = null
        errors = emptyMap()
        saveScope.launch(Dispatchers.IO) {
            try {
                val found = saveManifestBatch(manifestFile, edited)
                withContext(Dispatchers.Main) {
                    saving = false
                    if (found.isEmpty()) {
                        // Record each changed row for the repack
                        // change list (v0.1.11). Recording must
                        // never fail the save itself.
                        try {
                            for (item in edited) {
                                if (item.newValue == item.oldValue) continue
                                val scope = item.componentName ?: item.layer
                                // The journal key is the same one a
                                // single edit uses: a basic-info
                                // numeric row is "field:<field>", a
                                // component-name row is
                                // "pool:<pool index>" (the STRING
                                // branch below), a meta-data row is
                                // "field:metaData:<scope>:<name>".
                                val itemKey = when {
                                    item.field != null -> "field:${item.field}"
                                    // A filter-child rename is
                                    // recorded under the same key
                                    // the single rename uses
                                    // (v0.1.24), not a pool key.
                                    item.kind == ManifestBatchKind.NAME &&
                                        item.layer == "filterChild" ->
                                        "intentFilter:${item.componentName}:${item.filterIndex}:${item.childKind}:${item.oldValue}"
                                    // A data rewrite is recorded
                                    // under the same key the single
                                    // data edit uses (v0.1.24), not
                                    // a pool key.
                                    item.kind == ManifestBatchKind.DATA ->
                                        "intentFilter:${item.componentName}:${item.filterIndex}:data:${item.oldValue}"
                                    item.kind == ManifestBatchKind.STRING ||
                                        item.kind == ManifestBatchKind.NAME ->
                                        "pool:${item.valuePoolIndex}"
                                    else ->
                                        "field:metaData:$scope:${item.name}"
                                }
                                // A component-name row is labelled
                                // "component name" in the journal,
                                // a permission row "permission name"
                                // (v0.1.72), like their single edits;
                                // a meta-data name row "meta-data
                                // name" (v0.1.77); a filter-child
                                // rename carries the label the
                                // single rename uses; a data rewrite
                                // carries the label the single data
                                // edit uses (v0.1.79); every other
                                // row is labelled by its own name.
                                val itemLabel = when {
                                    item.kind == ManifestBatchKind.DATA ->
                                        item.recordLabel ?: item.name
                                    item.kind == ManifestBatchKind.NAME &&
                                        item.layer == "filterChild" ->
                                        item.recordLabel ?: item.name
                                    item.kind == ManifestBatchKind.NAME ->
                                        context.getString(
                                            R.string.manifest_meta_data_name_label
                                        )
                                    item.layer == "componentName" -> context.getString(
                                        R.string.manifest_component_name
                                    )
                                    item.layer == "permission" -> context.getString(
                                        R.string.manifest_permission_name
                                    )
                                    else -> item.name
                                }
                                val displayOld = if (item.kind == ManifestBatchKind.BOOL) {
                                    context.getString(
                                        if (item.oldValue == "true") {
                                            R.string.manifest_yes
                                        } else {
                                            R.string.manifest_no
                                        }
                                    )
                                } else {
                                    item.oldValue
                                }
                                val displayNew = if (item.kind == ManifestBatchKind.BOOL) {
                                    context.getString(
                                        if (item.newValue == "true") {
                                            R.string.manifest_yes
                                        } else {
                                            R.string.manifest_no
                                        }
                                    )
                                } else {
                                    item.newValue
                                }
                                recordRepackChange(
                                    manifestChangesFile(manifestFile),
                                    RepackChange(
                                        RepackFile.MANIFEST,
                                        itemKey,
                                        itemLabel,
                                        displayOld,
                                        displayNew
                                    )
                                )
                            }
                        } catch (_: Exception) {
                        }
                        onSaved()
                    } else {
                        errors = found
                    }
                }
            } catch (_: Exception) {
                withContext(Dispatchers.Main) {
                    saving = false
                    saveError = R.string.manifest_edit_failed
                }
            }
        }
    }

    Column(Modifier.fillMaxSize()) {
        MtTopBarOneLine(
            title = stringResource(R.string.batch_edit_title, items.size),
            onBack = { tryLeave() },
            actions = {
                IconButton(
                    onClick = { doSave() },
                    enabled = changed && !saving
                ) {
                    Icon(
                        Icons.Filled.Save, stringResource(R.string.save),
                        // v0.1.84: dim when disabled, like
                        // EditorBarIcon — a fixed white tint stays
                        // white when the button is disabled, so it
                        // looked tappable with nothing changed.
                        tint = if (changed && !saving) {
                            Color.White
                        } else {
                            Color.White.copy(alpha = 0.38f)
                        }
                    )
                }
            }
        )
        val scroll = rememberScrollState()
        Column(
            Modifier
                .fillMaxSize()
                .verticalScroll(scroll)
                .padding(12.dp)
        ) {
            Text(
                text = stringResource(R.string.batch_edit_hint),
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(Modifier.height(12.dp))
            for ((index, item) in edited.withIndex()) {
                if (index > 0) Spacer(Modifier.height(16.dp))
                if (item.kind == ManifestBatchKind.DATA) {
                    BatchDataEditRow(
                        label = item.name,
                        oldValue = item.oldValue,
                        values = newDataValues[index],
                        onValue = { attrName, value ->
                            newDataValues = newDataValues.toMutableList().also {
                                it[index] = it[index] + (attrName to value)
                            }
                            // A row the user just edited is no
                            // longer necessarily wrong; the next
                            // save re-checks.
                            if (errors.containsKey(index)) {
                                errors = errors - index
                            }
                        },
                        errorRes = when (errors[index]) {
                            BatchValueError.EMPTY ->
                                R.string.manifest_filter_data_empty
                            BatchValueError.TOO_LONG ->
                                R.string.manifest_edit_too_long
                            BatchValueError.NOT_INT ->
                                R.string.manifest_numeric_edit_invalid
                            BatchValueError.DUPLICATE ->
                                R.string.batch_edit_data_duplicate
                            else -> null
                        }
                    )
                } else {
                    BatchEditRow(
                        label = item.name,
                        oldValue = if (item.kind == ManifestBatchKind.BOOL) {
                            stringResource(
                                if (item.oldValue == "true") R.string.manifest_yes
                                else R.string.manifest_no
                            )
                        } else {
                            item.oldValue
                        },
                        newValue = newValues[index],
                        onNewValue = { value ->
                            newValues = newValues.toMutableList().also { it[index] = value }
                            // A row the user just edited is no longer
                            // necessarily wrong; the next save re-checks.
                            if (errors.containsKey(index)) {
                                errors = errors - index
                            }
                        },
                        errorRes = when (errors[index]) {
                            BatchValueError.EMPTY -> R.string.batch_edit_empty
                            BatchValueError.TOO_LONG -> R.string.manifest_edit_too_long
                            BatchValueError.NOT_INT ->
                                R.string.manifest_numeric_edit_invalid
                            BatchValueError.CONFLICT -> R.string.batch_edit_conflict
                            BatchValueError.DUPLICATE -> R.string.batch_edit_duplicate
                            else -> null
                        },
                        isNumber = item.kind == ManifestBatchKind.INT,
                        isBoolean = item.kind == ManifestBatchKind.BOOL
                    )
                }
            }
            val failed = saveError
            if (failed != null) {
                Text(
                    text = stringResource(failed),
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
            if (saving) {
                MtSquareProgress(null, Modifier.padding(top = 16.dp))
            }
        }
    }

    if (showDiscard) {
        MtDialog(
            onDismiss = { showDiscard = false },
            title = stringResource(R.string.manifest_edit_discard_title),
            leftButton = {
                MtTextButton(stringResource(R.string.cancel)) { showDiscard = false }
            },
            rightButtons = {
                MtTextButton(stringResource(R.string.manifest_edit_discard)) {
                    if (!saving) { showDiscard = false; onBack() }
                }
            }
        ) {
            Text(
                text = stringResource(R.string.manifest_edit_discard_text),
                fontSize = 14.sp
            )
        }
    }
}

/** Batch-add one data element to several intent-filters at once
 *  (v0.1.80). One set of seven fields is filled in once and the
 *  same new element is added to every target filter — the batch
 *  add, not one form per filter. A bad value anywhere (or a
 *  filter that already holds this line) saves nothing. On success
 *  each target is recorded in the repack change list under the
 *  same key a single add uses
 *  ("intentFilter:<component>:<filter>:data:(none)"), and the
 *  caller reloads its list when [onSaved] fires. [labels] is the
 *  journal label per target, in the same order as [targets]. */
@Composable
fun ManifestBatchAddDataScreen(
    manifestFile: File,
    targets: List<ManifestFilterTarget>,
    labels: List<String>,
    onBack: () -> Unit,
    onSaved: () -> Unit
) {
    var values by remember {
        mutableStateOf(manifestFilterDataAttrNames.associateWith { "" })
    }
    var errors by remember { mutableStateOf<Map<Int, BatchValueError>>(emptyMap()) }
    var saving by remember { mutableStateOf(false) }
    var saveError by remember { mutableStateOf<Int?>(null) }
    var showDiscard by remember { mutableStateOf(false) }
    val context = LocalContext.current
    val saveScope = rememberCoroutineScope()

    // The data lines each target filter already holds, for the
    // live duplicate check (v0.1.24 single page does the same
    // against its own filter). Loaded once; the file does not
    // change while this page is open.
    val existingLines by produceState(
        initialValue = targets.map { emptySet<String>() },
        key1 = manifestFile
    ) {
        value = withContext(Dispatchers.IO) {
            try {
                val data = ManifestFile.open(manifestFile).data
                targets.map { target ->
                    data.groups
                        .find { it.type == target.groupType }
                        ?.components?.find { it.name == target.componentName }
                        ?.intentFilters?.getOrNull(target.filterIndex)
                        ?.children?.filter { it.kind == "data" }
                        ?.map { it.value }?.toSet()
                        ?: emptySet()
                }
            } catch (_: Exception) {
                targets.map { emptySet() }
            }
        }
    }

    val filled = values.filter { it.value.isNotEmpty() }
    val displayLine = manifestDataValuesDisplayLine(values)
    val duplicateIndices = targets.indices.filter { index ->
        displayLine.isNotEmpty() && displayLine in existingLines[index]
    }.toSet()
    val changed = filled.isNotEmpty()
    val canSave = changed && duplicateIndices.isEmpty() && !saving

    fun tryLeave() {
        if (saving) return
        if (changed) showDiscard = true else onBack()
    }
    // System back must not skip the discard check or the edit page.
    BackHandler(enabled = true) { tryLeave() }

    fun doSave() {
        saving = true
        saveError = null
        errors = emptyMap()
        saveScope.launch(Dispatchers.IO) {
            try {
                val pairs = filled.map { it.key to it.value }
                val found = saveManifestBatchAddData(manifestFile, targets, pairs)
                withContext(Dispatchers.Main) {
                    saving = false
                    if (found.isEmpty()) {
                        // Record one entry per target filter, under
                        // the same key a single add uses
                        // (v0.1.24). Recording must never fail the
                        // save itself.
                        try {
                            val none = context.getString(
                                R.string.manifest_change_none
                            )
                            for ((index, target) in targets.withIndex()) {
                                recordRepackChange(
                                    manifestChangesFile(manifestFile),
                                    RepackChange(
                                        RepackFile.MANIFEST,
                                        "intentFilter:${target.componentName}:${target.filterIndex}:data:$none",
                                        "${labels[index]} · data",
                                        none,
                                        displayLine
                                    )
                                )
                            }
                        } catch (_: Exception) {
                        }
                        onSaved()
                    } else {
                        errors = found
                    }
                }
            } catch (_: Exception) {
                withContext(Dispatchers.Main) {
                    saving = false
                    saveError = R.string.manifest_edit_failed
                }
            }
        }
    }

    Column(Modifier.fillMaxSize()) {
        MtTopBarOneLine(
            title = stringResource(R.string.batch_add_data),
            onBack = { tryLeave() },
            actions = {
                IconButton(
                    onClick = { doSave() },
                    enabled = canSave
                ) {
                    Icon(
                        Icons.Filled.Save, stringResource(R.string.save),
                        // v0.1.84: dim when disabled, like
                        // EditorBarIcon — a fixed white tint stays
                        // white when the button is disabled, so it
                        // looked tappable with nothing filled in.
                        tint = if (canSave) {
                            Color.White
                        } else {
                            Color.White.copy(alpha = 0.38f)
                        }
                    )
                }
            }
        )
        val scroll = rememberScrollState()
        Column(
            Modifier
                .fillMaxSize()
                .verticalScroll(scroll)
                .padding(12.dp)
        ) {
            for ((index, label) in labels.withIndex()) {
                Text(
                    text = label,
                    fontSize = 14.sp,
                    modifier = Modifier.padding(top = if (index == 0) 0.dp else 8.dp)
                )
                if (errors[index] == BatchValueError.DUPLICATE ||
                    index in duplicateIndices
                ) {
                    Text(
                        text = stringResource(R.string.batch_edit_data_duplicate),
                        fontSize = 14.sp,
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
            }
            Spacer(Modifier.height(12.dp))
            for (attrName in manifestFilterDataAttrNames) {
                Text(
                    text = attrName,
                    fontSize = 13.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 12.dp)
                )
                TextField(
                    value = values[attrName] ?: "",
                    onValueChange = { value ->
                        values = values + (attrName to value)
                        // The text just changed, so a stale error
                        // no longer applies; the next save re-checks.
                        if (errors.isNotEmpty()) errors = emptyMap()
                    },
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.Transparent,
                        unfocusedContainerColor = Color.Transparent,
                        focusedIndicatorColor = MtBlue,
                        unfocusedIndicatorColor = MtBlue
                    ),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            }
            if (filled.isEmpty() ||
                errors.values.any { it == BatchValueError.EMPTY }
            ) {
                Text(
                    text = stringResource(R.string.manifest_filter_data_empty),
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
            if (errors.values.any { it == BatchValueError.TOO_LONG }) {
                Text(
                    text = stringResource(R.string.manifest_edit_too_long),
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
            val failed = saveError
            if (failed != null) {
                Text(
                    text = stringResource(failed),
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
            if (saving) {
                MtSquareProgress(null, Modifier.padding(top = 16.dp))
            }
        }
    }

    if (showDiscard) {
        MtDialog(
            onDismiss = { showDiscard = false },
            title = stringResource(R.string.manifest_edit_discard_title),
            leftButton = {
                MtTextButton(stringResource(R.string.cancel)) { showDiscard = false }
            },
            rightButtons = {
                MtTextButton(stringResource(R.string.manifest_edit_discard)) {
                    if (!saving) { showDiscard = false; onBack() }
                }
            }
        ) {
            Text(
                text = stringResource(R.string.manifest_edit_discard_text),
                fontSize = 14.sp
            )
        }
    }
}

/** Batch-edit several dex strings at once (v0.1.71). Same shape as
 *  the arsc page: one save writes them all back together (one
 *  backup, one error map — a bad value anywhere saves nothing).
 *  On success each changed row is recorded in the repack change
 *  list under the same key a single edit uses
 *  ("<entry name>:<pool index>"), and the caller reloads its list
 *  when [onSaved] fires. */
@Composable
fun DexBatchEditScreen(
    dexFile: File,
    entryName: String,
    items: List<DexBatchEdit>,
    onBack: () -> Unit,
    onSaved: () -> Unit
) {
    var newValues by remember { mutableStateOf(items.map { it.newValue }) }
    var errors by remember { mutableStateOf<Map<Int, BatchValueError>>(emptyMap()) }
    var saving by remember { mutableStateOf(false) }
    var saveError by remember { mutableStateOf<Int?>(null) }
    var showDiscard by remember { mutableStateOf(false) }
    val context = LocalContext.current
    val saveScope = rememberCoroutineScope()

    val edited = items.mapIndexed { index, item ->
        item.copy(newValue = newValues[index])
    }
    val changed = edited.any { it.newValue != it.oldValue }

    fun tryLeave() {
        if (saving) return
        if (changed) showDiscard = true else onBack()
    }
    // System back must not skip the discard check or the edit page.
    BackHandler(enabled = true) { tryLeave() }

    fun doSave() {
        saving = true
        saveError = null
        errors = emptyMap()
        saveScope.launch(Dispatchers.IO) {
            try {
                val found = saveDexBatch(dexFile, edited)
                withContext(Dispatchers.Main) {
                    saving = false
                    if (found.isEmpty()) {
                        // Record each changed row for the repack
                        // change list (v0.1.39). Recording must
                        // never fail the save itself.
                        try {
                            for (item in edited) {
                                if (item.newValue == item.oldValue) continue
                                recordRepackChange(
                                    dexChangesFile(dexFile),
                                    RepackChange(
                                        RepackFile.DEX,
                                        "$entryName:${item.stringIndex}",
                                        context.getString(
                                            R.string.dex_string_index,
                                            item.stringIndex
                                        ),
                                        item.oldValue,
                                        item.newValue
                                    )
                                )
                            }
                        } catch (_: Exception) {
                        }
                        onSaved()
                    } else {
                        errors = found
                    }
                }
            } catch (_: Exception) {
                withContext(Dispatchers.Main) {
                    saving = false
                    saveError = R.string.arsc_edit_failed
                }
            }
        }
    }

    Column(Modifier.fillMaxSize()) {
        MtTopBarOneLine(
            title = stringResource(R.string.batch_edit_title, items.size),
            onBack = { tryLeave() },
            actions = {
                IconButton(
                    onClick = { doSave() },
                    enabled = changed && !saving
                ) {
                    Icon(
                        Icons.Filled.Save, stringResource(R.string.save),
                        // v0.1.84: dim when disabled, like
                        // EditorBarIcon — a fixed white tint stays
                        // white when the button is disabled, so it
                        // looked tappable with nothing changed.
                        tint = if (changed && !saving) {
                            Color.White
                        } else {
                            Color.White.copy(alpha = 0.38f)
                        }
                    )
                }
            }
        )
        val scroll = rememberScrollState()
        Column(
            Modifier
                .fillMaxSize()
                .verticalScroll(scroll)
                .padding(12.dp)
        ) {
            Text(
                text = stringResource(R.string.batch_edit_hint),
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(Modifier.height(12.dp))
            for ((index, item) in edited.withIndex()) {
                if (index > 0) Spacer(Modifier.height(16.dp))
                BatchEditRow(
                    label = item.label,
                    oldValue = item.oldValue,
                    newValue = newValues[index],
                    onNewValue = { value ->
                        newValues = newValues.toMutableList().also { it[index] = value }
                        // A row the user just edited is no longer
                        // necessarily wrong; the next save re-checks.
                        if (errors.containsKey(index)) {
                            errors = errors - index
                        }
                    },
                    errorRes = when (errors[index]) {
                        BatchValueError.EMPTY -> R.string.batch_edit_empty
                        BatchValueError.CONFLICT -> R.string.dex_batch_conflict
                        else -> null
                    }
                )
            }
            val failed = saveError
            if (failed != null) {
                Text(
                    text = stringResource(failed),
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
            if (saving) {
                MtSquareProgress(null, Modifier.padding(top = 16.dp))
            }
        }
    }

    if (showDiscard) {
        MtDialog(
            onDismiss = { showDiscard = false },
            title = stringResource(R.string.arsc_edit_discard_title),
            leftButton = {
                MtTextButton(stringResource(R.string.cancel)) { showDiscard = false }
            },
            rightButtons = {
                MtTextButton(stringResource(R.string.arsc_edit_discard)) {
                    if (!saving) { showDiscard = false; onBack() }
                }
            }
        ) {
            Text(
                text = stringResource(R.string.arsc_edit_discard_text),
                fontSize = 14.sp
            )
        }
    }
}

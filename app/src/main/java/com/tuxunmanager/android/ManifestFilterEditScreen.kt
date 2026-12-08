package com.tuxunmanager.android

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File

/**
 * Edit one intent-filter action / category name, or add a new one
 * (v0.1.24). [ordinal] is null when adding. This page does NOT
 * edit the pool string itself (that is ManifestEditScreen, and
 * would move every other user of a shared pool string): it changes
 * which pool string this one attribute points at, or inserts a
 * new element. Deleting is offered here too, in rename mode.
 */
@Composable
fun ManifestFilterNameEditScreen(
    manifestFile: File,
    target: ManifestFilterTarget,
    kind: String,
    ordinal: Int?,
    currentValue: String?,
    existingValues: List<String>,
    componentLabel: String,
    onBack: () -> Unit,
    onSaved: () -> Unit,
    onDeleted: () -> Unit
) {
    val isAdd = ordinal == null
    var text by remember { mutableStateOf(currentValue ?: "") }
    var saving by remember { mutableStateOf(false) }
    var deleting by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<Int?>(null) }
    var showDiscard by remember { mutableStateOf(false) }
    var showDelete by remember { mutableStateOf(false) }
    val context = LocalContext.current
    val saveScope = rememberCoroutineScope()
    val changed = text != (currentValue ?: "")
    val duplicate = text.isNotEmpty() && text in existingValues
    val canSave = changed && text.isNotBlank() && !duplicate && !saving && !deleting

    fun tryLeave() {
        if (saving || deleting) return
        if (changed) showDiscard = true else onBack()
    }
    BackHandler(enabled = true) { tryLeave() }

    fun doSave() {
        val newValue = text
        saving = true
        errorMessage = null
        saveScope.launch(Dispatchers.IO) {
            try {
                backupManifestFile(manifestFile)
                val op: ManifestFilterOp = if (isAdd) {
                    if (kind == "action") ManifestFilterOp.AddAction(newValue)
                    else ManifestFilterOp.AddCategory(newValue)
                } else {
                    ManifestFilterOp.Rename(kind, ordinal!!, newValue)
                }
                editManifestFilter(manifestFile, target, op)
                try {
                    val label = "$componentLabel · $kind"
                    val itemKey = if (isAdd) {
                        "intentFilter:${target.componentName}:${target.filterIndex}:$kind:$newValue"
                    } else {
                        "intentFilter:${target.componentName}:${target.filterIndex}:$kind:$currentValue"
                    }
                    recordRepackChange(
                        manifestChangesFile(manifestFile),
                        RepackChange(
                            RepackFile.MANIFEST,
                            itemKey,
                            label,
                            if (isAdd) context.getString(R.string.manifest_change_none)
                            else currentValue ?: "",
                            newValue
                        )
                    )
                } catch (_: Exception) {
                }
                withContext(Dispatchers.Main) { onSaved() }
            } catch (_: Exception) {
                withContext(Dispatchers.Main) {
                    errorMessage = R.string.manifest_edit_failed
                    saving = false
                }
            }
        }
    }

    fun doDelete() {
        showDelete = false
        deleting = true
        errorMessage = null
        saveScope.launch(Dispatchers.IO) {
            try {
                backupManifestFile(manifestFile)
                editManifestFilter(
                    manifestFile, target,
                    ManifestFilterOp.Delete(kind, ordinal!!)
                )
                try {
                    recordRepackChange(
                        manifestChangesFile(manifestFile),
                        RepackChange(
                            RepackFile.MANIFEST,
                            "intentFilter:${target.componentName}:${target.filterIndex}:$kind:$currentValue",
                            "$componentLabel · $kind",
                            currentValue ?: "",
                            context.getString(R.string.manifest_change_deleted)
                        )
                    )
                } catch (_: Exception) {
                }
                withContext(Dispatchers.Main) { onDeleted() }
            } catch (_: Exception) {
                withContext(Dispatchers.Main) {
                    errorMessage = R.string.manifest_edit_failed
                    deleting = false
                }
            }
        }
    }

    Column(Modifier.fillMaxSize()) {
        MtTopBarOneLine(
            title = stringResource(R.string.manifest_edit_title),
            onBack = { tryLeave() },
            actions = {
                IconButton(
                    onClick = { doSave() },
                    enabled = canSave
                ) {
                    Icon(
                        Icons.Filled.Save, stringResource(R.string.save),
                        // v0.1.85: dim when disabled, like
                        // EditorBarIcon — a fixed white tint stays
                        // white when the button is disabled, so it
                        // looked tappable with nothing changed.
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
            Text(
                text = componentLabel,
                fontSize = 15.sp
            )
            Text(
                text = kind,
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(top = 2.dp)
            )
            if (!isAdd) {
                Spacer(Modifier.height(16.dp))
                Text(
                    text = stringResource(R.string.manifest_edit_original),
                    fontSize = 13.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = currentValue ?: "",
                    fontSize = 14.sp,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }
            Spacer(Modifier.height(16.dp))
            TextField(
                value = text,
                onValueChange = { text = it },
                placeholder = { Text(stringResource(R.string.manifest_edit_new_value)) },
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    focusedIndicatorColor = MtBlue,
                    unfocusedIndicatorColor = MtBlue
                ),
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            if (duplicate) {
                Text(
                    text = stringResource(R.string.manifest_filter_duplicate),
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
            val error = errorMessage
            if (error != null) {
                Text(
                    text = stringResource(error),
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
            if (saving || deleting) {
                MtSquareProgress(null, Modifier.padding(top = 16.dp))
            }
            if (!isAdd) {
                Spacer(Modifier.height(24.dp))
                MtTextButton(
                    text = stringResource(R.string.manifest_filter_delete),
                    enabled = !saving && !deleting
                ) { showDelete = true }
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
                    if (!saving && !deleting) { showDiscard = false; onBack() }
                }
            }
        ) {
            Text(
                text = stringResource(R.string.manifest_edit_discard_text),
                fontSize = 14.sp
            )
        }
    }

    if (showDelete) {
        MtDialog(
            onDismiss = { showDelete = false },
            title = stringResource(R.string.manifest_filter_delete_title, kind),
            leftButton = {
                MtTextButton(stringResource(R.string.cancel)) { showDelete = false }
            },
            rightButtons = {
                MtTextButton(stringResource(R.string.manifest_filter_delete)) {
                    doDelete()
                }
            }
        ) {
            Text(
                text = stringResource(R.string.manifest_filter_delete_text),
                fontSize = 14.sp
            )
        }
    }
}

/**
 * Edit one intent-filter data element, or add a new one (v0.1.24).
 * Seven fields, one per data attribute; an empty field means the
 * element does not carry that attribute. [ordinal] is null when
 * adding. Attributes the element did not have keep their original
 * typed-value type when they are filled in (aapt2 writes them all
 * as strings, so this is almost always just a string).
 */
@Composable
fun ManifestFilterDataEditScreen(
    manifestFile: File,
    target: ManifestFilterTarget,
    ordinal: Int?,
    currentAttrs: List<ManifestDataAttr>,
    existingLines: List<String>,
    componentLabel: String,
    onBack: () -> Unit,
    onSaved: () -> Unit,
    onDeleted: () -> Unit
) {
    val isAdd = ordinal == null
    val initial = remember {
        manifestFilterDataAttrNames.associateWith { name ->
            currentAttrs.find { it.name == name }?.value ?: ""
        }
    }
    var values by remember { mutableStateOf(initial) }
    var saving by remember { mutableStateOf(false) }
    var deleting by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<Int?>(null) }
    var showDiscard by remember { mutableStateOf(false) }
    var showDelete by remember { mutableStateOf(false) }
    val context = LocalContext.current
    val saveScope = rememberCoroutineScope()
    val changed = values != initial
    val filled = values.filter { it.value.isNotEmpty() }
    val displayLine = manifestFilterDataAttrNames.mapNotNull { name ->
        values[name]?.takeIf { it.isNotEmpty() }?.let { "$name=$it" }
    }.joinToString(", ")
    val duplicate = displayLine.isNotEmpty() && displayLine in existingLines
    val canSave = changed && filled.isNotEmpty() && !duplicate && !saving && !deleting

    fun tryLeave() {
        if (saving || deleting) return
        if (changed) showDiscard = true else onBack()
    }
    BackHandler(enabled = true) { tryLeave() }

    fun doSave() {
        saving = true
        errorMessage = null
        saveScope.launch(Dispatchers.IO) {
            try {
                backupManifestFile(manifestFile)
                val op: ManifestFilterOp
                val oldValue: String
                val newValue: String
                if (isAdd) {
                    val pairs = filled.map { it.key to it.value }
                    op = ManifestFilterOp.AddData(pairs)
                    oldValue = context.getString(R.string.manifest_change_none)
                    newValue = displayLine
                } else {
                    val edits = filled.map { (attrName, attrValue) ->
                        val original = currentAttrs.find { it.name == attrName }
                        ManifestDataEdit(
                            attrName, attrValue,
                            original?.dataType ?: 0x03,
                            original?.data ?: -1
                        )
                    }
                    op = ManifestFilterOp.RewriteData(ordinal!!, edits)
                    oldValue = currentAttrs.joinToString(", ") {
                        "${it.name}=${it.value}"
                    }
                    newValue = displayLine
                }
                editManifestFilter(manifestFile, target, op)
                try {
                    recordRepackChange(
                        manifestChangesFile(manifestFile),
                        RepackChange(
                            RepackFile.MANIFEST,
                            "intentFilter:${target.componentName}:${target.filterIndex}:data:$oldValue",
                            "$componentLabel · data",
                            oldValue,
                            newValue
                        )
                    )
                } catch (_: Exception) {
                }
                withContext(Dispatchers.Main) { onSaved() }
            } catch (_: Exception) {
                withContext(Dispatchers.Main) {
                    errorMessage = R.string.manifest_edit_failed
                    saving = false
                }
            }
        }
    }

    fun doDelete() {
        showDelete = false
        deleting = true
        errorMessage = null
        saveScope.launch(Dispatchers.IO) {
            try {
                backupManifestFile(manifestFile)
                editManifestFilter(
                    manifestFile, target,
                    ManifestFilterOp.Delete("data", ordinal!!)
                )
                try {
                    val oldValue = currentAttrs.joinToString(", ") {
                        "${it.name}=${it.value}"
                    }
                    recordRepackChange(
                        manifestChangesFile(manifestFile),
                        RepackChange(
                            RepackFile.MANIFEST,
                            "intentFilter:${target.componentName}:${target.filterIndex}:data:$oldValue",
                            "$componentLabel · data",
                            oldValue,
                            context.getString(R.string.manifest_change_deleted)
                        )
                    )
                } catch (_: Exception) {
                }
                withContext(Dispatchers.Main) { onDeleted() }
            } catch (_: Exception) {
                withContext(Dispatchers.Main) {
                    errorMessage = R.string.manifest_edit_failed
                    deleting = false
                }
            }
        }
    }

    Column(Modifier.fillMaxSize()) {
        MtTopBarOneLine(
            title = stringResource(R.string.manifest_edit_title),
            onBack = { tryLeave() },
            actions = {
                IconButton(
                    onClick = { doSave() },
                    enabled = canSave
                ) {
                    Icon(
                        Icons.Filled.Save, stringResource(R.string.save),
                        // v0.1.85: dim when disabled, like
                        // EditorBarIcon — a fixed white tint stays
                        // white when the button is disabled, so it
                        // looked tappable with nothing changed.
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
            Text(
                text = componentLabel,
                fontSize = 15.sp
            )
            Text(
                text = stringResource(R.string.manifest_filter_data),
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(top = 2.dp)
            )
            Spacer(Modifier.height(8.dp))
            for (attrName in manifestFilterDataAttrNames) {
                Text(
                    text = attrName,
                    fontSize = 13.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 12.dp)
                )
                TextField(
                    value = values[attrName] ?: "",
                    onValueChange = { values = values + (attrName to it) },
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.Transparent,
                        unfocusedContainerColor = Color.Transparent,
                        focusedIndicatorColor = MtBlue,
                        unfocusedIndicatorColor = MtBlue
                    ),
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
            }
            if (filled.isEmpty()) {
                Text(
                    text = stringResource(R.string.manifest_filter_data_empty),
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
            if (duplicate) {
                Text(
                    text = stringResource(R.string.manifest_filter_duplicate),
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
            val error = errorMessage
            if (error != null) {
                Text(
                    text = stringResource(error),
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
            if (saving || deleting) {
                MtSquareProgress(null, Modifier.padding(top = 16.dp))
            }
            if (!isAdd) {
                Spacer(Modifier.height(24.dp))
                MtTextButton(
                    text = stringResource(R.string.manifest_filter_delete),
                    enabled = !saving && !deleting
                ) { showDelete = true }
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
                    if (!saving && !deleting) { showDiscard = false; onBack() }
                }
            }
        ) {
            Text(
                text = stringResource(R.string.manifest_edit_discard_text),
                fontSize = 14.sp
            )
        }
    }

    if (showDelete) {
        MtDialog(
            onDismiss = { showDelete = false },
            title = stringResource(R.string.manifest_filter_delete_title, "data"),
            leftButton = {
                MtTextButton(stringResource(R.string.cancel)) { showDelete = false }
            },
            rightButtons = {
                MtTextButton(stringResource(R.string.manifest_filter_delete)) {
                    doDelete()
                }
            }
        ) {
            Text(
                text = stringResource(R.string.manifest_filter_delete_text),
                fontSize = 14.sp
            )
        }
    }
}

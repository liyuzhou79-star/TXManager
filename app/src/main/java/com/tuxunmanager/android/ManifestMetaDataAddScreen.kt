package com.tuxunmanager.android

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.clickable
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
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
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

/**
 * Add one new meta-data entry to a component, the application
 * element or the manifest element (v0.1.30). [parent] is where
 * the entry goes; [parentLabel] is the parent's display name
 * ("FileProvider · meta-data", "application 的 meta-data",
 * "manifest 的 meta-data"). The entry is a name plus a value in
 * one of three kinds — a string, an integer, or a boolean —
 * chosen with the three radio rows. The save writes the new
 * element into the manifest working copy (backup first, change
 * journal entry, caller reloads its list when [onSaved] fires).
 * This page does NOT edit a pool string (that is
 * ManifestEditScreen): it inserts a whole new element, the
 * same shape as adding an action or a data element to a filter
 * (ManifestFilterEditScreen.kt).
 */
@Composable
fun ManifestMetaDataAddScreen(
    manifestFile: File,
    parent: ManifestMetaDataParentTarget,
    parentLabel: String,
    onBack: () -> Unit,
    onSaved: () -> Unit
) {
    var name by remember { mutableStateOf("") }
    var kind by remember { mutableStateOf("string") }
    var stringValue by remember { mutableStateOf("") }
    var intText by remember { mutableStateOf("") }
    var boolValue by remember { mutableStateOf(false) }
    var saving by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<Int?>(null) }
    var showDiscard by remember { mutableStateOf(false) }
    val context = LocalContext.current
    val saveScope = rememberCoroutineScope()

    val nameValid = name.isNotBlank()
    val intValue = intText.toIntOrNull()
    val valueValid = when (kind) {
        "string" -> stringValue.isNotEmpty()
        "int" -> intValue != null
        else -> true
    }
    // Show the red hint only once something has been typed; an
    // empty box is not an error yet, it just cannot be saved.
    val showInvalid = kind == "int" && intText.isNotEmpty() && intValue == null
    val changed = name.isNotEmpty() || kind != "string" ||
        stringValue.isNotEmpty() || intText.isNotEmpty() || boolValue
    val canSave = nameValid && valueValid && !saving

    fun tryLeave() {
        if (saving) return
        if (changed) showDiscard = true else onBack()
    }
    BackHandler(enabled = true) { tryLeave() }

    fun doSave() {
        val newName = name
        val newKind = kind
        val newValue = when (newKind) {
            "string" -> stringValue
            "int" -> intValue?.toString() ?: return
            else -> if (boolValue) "true" else "false"
        }
        saving = true
        errorMessage = null
        saveScope.launch(Dispatchers.IO) {
            try {
                backupManifestFile(manifestFile)
                editManifestAddMetaData(
                    manifestFile, parent, newName, newKind, newValue
                )
                try {
                    val scope = parent.componentName ?: parent.layer
                    val label = if (parent.layer == "component") {
                        "${parent.componentName?.substringAfterLast('.')} · $newName"
                    } else {
                        newName
                    }
                    recordRepackChange(
                        manifestChangesFile(manifestFile),
                        RepackChange(
                            RepackFile.MANIFEST,
                            "metaData:$scope:$newName",
                            label,
                            context.getString(R.string.manifest_change_none),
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

    Column(Modifier.fillMaxSize()) {
        MtTopBarOneLine(
            title = stringResource(R.string.manifest_meta_data_add),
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
            Text(
                text = parentLabel,
                fontSize = 15.sp
            )
            Spacer(Modifier.height(16.dp))
            Text(
                text = stringResource(R.string.manifest_meta_data_name),
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            TextField(
                value = name,
                onValueChange = { name = it },
                placeholder = { Text(stringResource(R.string.manifest_meta_data_name)) },
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    focusedIndicatorColor = MtBlue,
                    unfocusedIndicatorColor = MtBlue
                ),
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            Spacer(Modifier.height(16.dp))
            Text(
                text = stringResource(R.string.manifest_meta_data_value_type),
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            for ((value, labelRes) in listOf(
                "string" to R.string.manifest_meta_data_type_string,
                "int" to R.string.manifest_meta_data_type_int,
                "bool" to R.string.manifest_meta_data_type_bool
            )) {
                Row(
                    Modifier
                        .fillMaxWidth()
                        .clickable { kind = value },
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(
                        selected = kind == value,
                        onClick = { kind = value }
                    )
                    Text(
                        text = stringResource(labelRes),
                        fontSize = 14.sp
                    )
                }
            }
            Spacer(Modifier.height(16.dp))
            Text(
                text = stringResource(R.string.manifest_meta_data_value),
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            when (kind) {
                "string" -> {
                    TextField(
                        value = stringValue,
                        onValueChange = { stringValue = it },
                        placeholder = {
                            Text(stringResource(R.string.manifest_meta_data_value))
                        },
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
                "int" -> {
                    TextField(
                        value = intText,
                        onValueChange = { intText = it },
                        placeholder = {
                            Text(stringResource(R.string.manifest_meta_data_value))
                        },
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Number
                        ),
                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = Color.Transparent,
                            unfocusedContainerColor = Color.Transparent,
                            focusedIndicatorColor = MtBlue,
                            unfocusedIndicatorColor = MtBlue
                        ),
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )
                    Text(
                        text = stringResource(
                            R.string.manifest_numeric_edit_range_meta_data
                        ),
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                    if (showInvalid) {
                        Text(
                            text = stringResource(
                                R.string.manifest_numeric_edit_invalid
                            ),
                            fontSize = 14.sp,
                            color = MaterialTheme.colorScheme.error,
                            modifier = Modifier.padding(top = 8.dp)
                        )
                    }
                }
                else -> {
                    Row(
                        Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            // The literal value that will be
                            // written; "true"/"false" need no
                            // translation, they are the value.
                            text = if (boolValue) "true" else "false",
                            fontSize = 14.sp,
                            modifier = Modifier.weight(1f)
                        )
                        Switch(
                            checked = boolValue,
                            onCheckedChange = { boolValue = it }
                        )
                    }
                }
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

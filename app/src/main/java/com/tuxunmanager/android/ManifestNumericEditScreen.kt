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
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File

/** Edit one fixed-size typed attribute value inside an extracted
 *  AndroidManifest.xml working copy. [field] is "versionCode",
 *  "minSdk", "targetSdk" or "compileSdk" (integer, typed in) or
 *  "debuggable" (a switch). [dataPos] is the absolute file offset of
 *  the attribute's 4-byte data field; the edit is written in place,
 *  verified by re-reading, and the caller reloads its list when
 *  [onSaved] fires. Same shape as the string edit screen
 *  (ManifestEditScreen.kt). */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ManifestNumericEditScreen(
    manifestFile: File,
    labelRes: Int,
    field: String,
    dataPos: Long,
    originalValue: Int,
    onBack: () -> Unit,
    onSaved: () -> Unit
) {
    val isBoolean = field == "debuggable"
    var text by remember { mutableStateOf(originalValue.toString()) }
    var switched by remember { mutableStateOf(originalValue != 0) }
    var saving by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<Int?>(null) }
    var showDiscard by remember { mutableStateOf(false) }
    val context = LocalContext.current
    val saveScope = rememberCoroutineScope()

    val parsedValue = text.toIntOrNull()
    val valid = if (isBoolean) {
        true
    } else {
        parsedValue != null && manifestNumericValid(field, parsedValue)
    }
    val changed = if (isBoolean) {
        switched != (originalValue != 0)
    } else {
        parsedValue != originalValue
    }
    // Show the red hint only once something has been typed; an
    // empty box is not an error yet, it just cannot be saved.
    val showInvalid = !isBoolean && text.isNotEmpty() && !valid

    fun tryLeave() {
        if (changed) showDiscard = true else onBack()
    }
    // System back must not skip the discard check or the edit page.
    BackHandler(enabled = true) { tryLeave() }

    fun doSave() {
        val newValue = if (isBoolean) {
            if (switched) 1 else 0
        } else {
            parsedValue ?: return
        }
        saving = true
        errorMessage = null
        saveScope.launch(Dispatchers.IO) {
            try {
                backupManifestFile(manifestFile)
                editManifestTypedInt(manifestFile, dataPos, newValue) { data ->
                    when (field) {
                        "versionCode" -> data.basic.versionCode == newValue
                        "minSdk" -> data.basic.minSdkVersion == newValue
                        "targetSdk" -> data.basic.targetSdkVersion == newValue
                        "compileSdk" ->
                            data.basic.compileSdkVersion?.toIntOrNull() == newValue
                        "debuggable" -> data.basic.debuggable == (newValue != 0)
                        else -> false
                    }
                }
                // Record the edit for the repack change list
                // (v0.1.11). Recording must never fail the save
                // itself.
                try {
                    val displayOld = if (isBoolean) {
                        context.getString(
                            if (originalValue != 0) R.string.manifest_yes
                            else R.string.manifest_no
                        )
                    } else {
                        originalValue.toString()
                    }
                    val displayNew = if (isBoolean) {
                        context.getString(
                            if (newValue != 0) R.string.manifest_yes
                            else R.string.manifest_no
                        )
                    } else {
                        newValue.toString()
                    }
                    recordRepackChange(
                        manifestChangesFile(manifestFile),
                        RepackChange(
                            RepackFile.MANIFEST,
                            "field:$field",
                            context.getString(labelRes),
                            displayOld,
                            displayNew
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

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.manifest_edit_title)) },
                navigationIcon = {
                    IconButton(onClick = { tryLeave() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, stringResource(R.string.back_history))
                    }
                },
                actions = {
                    IconButton(
                        onClick = { doSave() },
                        enabled = changed && valid && !saving
                    ) {
                        Icon(Icons.Filled.Save, stringResource(R.string.save))
                    }
                }
            )
        }
    ) { padding ->
        val scroll = rememberScrollState()
        Column(
            Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(scroll)
                .padding(16.dp)
        ) {
            Text(
                text = stringResource(labelRes),
                style = MaterialTheme.typography.titleLarge
            )
            Spacer(Modifier.height(16.dp))
            Text(
                text = stringResource(R.string.manifest_edit_original),
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = if (isBoolean) {
                    stringResource(
                        if (originalValue != 0) R.string.manifest_yes
                        else R.string.manifest_no
                    )
                } else {
                    originalValue.toString()
                },
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.padding(top = 4.dp)
            )
            Spacer(Modifier.height(16.dp))
            if (isBoolean) {
                Row(
                    Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = stringResource(labelRes),
                        style = MaterialTheme.typography.bodyLarge,
                        modifier = Modifier.weight(1f)
                    )
                    Text(
                        text = stringResource(
                            if (switched) R.string.manifest_yes
                            else R.string.manifest_no
                        ),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(end = 12.dp)
                    )
                    Switch(
                        checked = switched,
                        onCheckedChange = { switched = it }
                    )
                }
            } else {
                OutlinedTextField(
                    value = text,
                    onValueChange = { text = it },
                    label = { Text(stringResource(R.string.manifest_edit_new_value)) },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.fillMaxWidth()
                )
                Text(
                    text = stringResource(
                        if (field == "versionCode") {
                            R.string.manifest_numeric_edit_range_version_code
                        } else {
                            R.string.manifest_numeric_edit_range_sdk
                        }
                    ),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 8.dp)
                )
                if (showInvalid) {
                    Text(
                        text = stringResource(R.string.manifest_numeric_edit_invalid),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }
            }
            val error = errorMessage
            if (error != null) {
                Text(
                    text = stringResource(error),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
            if (saving) {
                CircularProgressIndicator(modifier = Modifier.padding(top = 16.dp))
            }
        }
    }

    if (showDiscard) {
        AlertDialog(
            onDismissRequest = { showDiscard = false },
            title = { Text(stringResource(R.string.manifest_edit_discard_title)) },
            text = { Text(stringResource(R.string.manifest_edit_discard_text)) },
            confirmButton = {
                TextButton(onClick = { showDiscard = false; onBack() }) {
                    Text(stringResource(R.string.manifest_edit_discard))
                }
            },
            dismissButton = {
                TextButton(onClick = { showDiscard = false }) {
                    Text(stringResource(R.string.cancel))
                }
            }
        )
    }
}

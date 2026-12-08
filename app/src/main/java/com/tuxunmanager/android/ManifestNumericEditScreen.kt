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
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.sp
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
 *  (ManifestEditScreen.kt).
 *
 *  Meta-data values (v0.1.23) reuse this page: [field] is
 *  "metaData" (integer, any value) or "metaDataBoolean" (a switch,
 *  [isBooleanValue] true). [labelText] is the meta-data name shown
 *  on the page and in the change journal; [verifyValue] is the
 *  caller's check that the new value landed on the right entry
 *  (component name + meta-data name), used instead of the built-in
 *  basic-info check; [itemKey] is the journal key for the entry.
 *  All four default to the basic-info behaviour, so old callers
 *  do not change. */
@Composable
fun ManifestNumericEditScreen(
    manifestFile: File,
    labelRes: Int,
    field: String,
    dataPos: Long,
    originalValue: Int,
    onBack: () -> Unit,
    onSaved: () -> Unit,
    labelText: String? = null,
    isBooleanValue: Boolean = false,
    verifyValue: ((Int, ManifestData) -> Boolean)? = null,
    itemKey: String? = null
) {
    val isBoolean = field == "debuggable" || isBooleanValue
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
        if (saving) return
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
                    val customVerify = verifyValue
                    if (customVerify != null) {
                        customVerify(newValue, data)
                    } else {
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
                            itemKey ?: "field:$field",
                            labelText ?: context.getString(labelRes),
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

    Column(Modifier.fillMaxSize()) {
        MtTopBarOneLine(
            title = stringResource(R.string.manifest_edit_title),
            onBack = { tryLeave() },
            actions = {
                IconButton(
                    onClick = { doSave() },
                    enabled = changed && valid && !saving
                ) {
                    Icon(
                        Icons.Filled.Save, stringResource(R.string.save),
                        // v0.1.85: dim when disabled, like
                        // EditorBarIcon — a fixed white tint stays
                        // white when the button is disabled, so it
                        // looked tappable with nothing changed.
                        tint = if (changed && valid && !saving) {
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
                text = labelText ?: stringResource(labelRes),
                fontSize = 15.sp
            )
            Spacer(Modifier.height(16.dp))
            Text(
                text = stringResource(R.string.manifest_edit_original),
                fontSize = 13.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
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
                fontSize = 14.sp,
                modifier = Modifier.padding(top = 4.dp)
            )
            Spacer(Modifier.height(16.dp))
            if (isBoolean) {
                Row(
                    Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = labelText ?: stringResource(labelRes),
                        fontSize = 15.sp,
                        modifier = Modifier.weight(1f)
                    )
                    Text(
                        text = stringResource(
                            if (switched) R.string.manifest_yes
                            else R.string.manifest_no
                        ),
                        fontSize = 13.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(end = 12.dp)
                    )
                    Switch(
                        checked = switched,
                        onCheckedChange = { switched = it }
                    )
                }
            } else {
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
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.fillMaxWidth()
                )
                Text(
                    text = stringResource(
                        when (field) {
                            "versionCode" -> {
                                R.string.manifest_numeric_edit_range_version_code
                            }
                            "metaData" -> {
                                R.string.manifest_numeric_edit_range_meta_data
                            }
                            else -> {
                                R.string.manifest_numeric_edit_range_sdk
                            }
                        }
                    ),
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 8.dp)
                )
                if (showInvalid) {
                    Text(
                        text = stringResource(R.string.manifest_numeric_edit_invalid),
                        fontSize = 14.sp,
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier.padding(top = 8.dp)
                    )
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

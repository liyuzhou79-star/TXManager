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
 * Rename one meta-data entry (v0.1.78). [target] points at the
 * entry in its parent list, [existingNames] holds the sibling
 * names in that list (the entry itself excluded) for the
 * duplicate pre-check, [parentLabel] is the parent's display
 * name, [poolIndex] the pool slot the name points at.
 *
 * This page changes which pool string the name attribute points
 * at (editManifestMetaDataName, a pointer rewrite) — it never
 * edits the pool string itself, so other users of a shared pool
 * string do not move. The change journal records it under the
 * same key the batch rename uses ("pool:<pool index>") with the
 * "meta-data name" label.
 */
@Composable
fun ManifestMetaDataNameEditScreen(
    manifestFile: File,
    target: ManifestMetaDataTarget,
    currentName: String,
    existingNames: List<String>,
    parentLabel: String,
    poolIndex: Int,
    onBack: () -> Unit,
    onSaved: () -> Unit
) {
    var text by remember { mutableStateOf(currentName) }
    var saving by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<Int?>(null) }
    var showDiscard by remember { mutableStateOf(false) }
    val context = LocalContext.current
    val saveScope = rememberCoroutineScope()
    val changed = text != currentName
    val duplicate = text.isNotEmpty() && text in existingNames
    val canSave = changed && text.isNotBlank() && !duplicate && !saving

    fun tryLeave() {
        if (saving) return
        if (changed) showDiscard = true else onBack()
    }
    BackHandler(enabled = true) { tryLeave() }

    fun doSave() {
        val newName = text
        saving = true
        errorMessage = null
        saveScope.launch(Dispatchers.IO) {
            try {
                backupManifestFile(manifestFile)
                editManifestMetaDataName(manifestFile, target, newName)
                try {
                    recordRepackChange(
                        manifestChangesFile(manifestFile),
                        RepackChange(
                            RepackFile.MANIFEST,
                            "pool:$poolIndex",
                            context.getString(
                                R.string.manifest_meta_data_name_label
                            ),
                            currentName,
                            newName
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
                text = parentLabel,
                fontSize = 15.sp
            )
            Text(
                text = stringResource(R.string.manifest_meta_data_name_label),
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(top = 2.dp)
            )
            Text(
                text = stringResource(R.string.manifest_edit_pool_index, poolIndex),
                fontSize = 11.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(top = 2.dp)
            )
            Spacer(Modifier.height(16.dp))
            Text(
                text = stringResource(R.string.manifest_edit_original),
                fontSize = 13.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = currentName,
                fontSize = 14.sp,
                modifier = Modifier.padding(top = 4.dp)
            )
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
                    text = stringResource(R.string.batch_edit_duplicate),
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

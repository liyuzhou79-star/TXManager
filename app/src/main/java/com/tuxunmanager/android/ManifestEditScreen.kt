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
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File

/** Edit one string attribute value inside an extracted
 *  AndroidManifest.xml working copy. [poolIndex] is the string-pool
 *  entry the attribute's value points at; the edit is written in
 *  place into the file, verified by re-reading, and the caller
 *  reloads its list when [onSaved] fires. Same shape as the arsc
 *  edit screen (ArscEditScreen.kt).
 *
 *  [labelText] (v0.1.23) is the display name shown on the page and
 *  recorded in the change journal instead of [labelRes]: meta-data
 *  entries carry their own name, which no string resource can
 *  express. Null means "use [labelRes]". */
@Composable
fun ManifestEditScreen(
    manifestFile: File,
    labelRes: Int,
    poolIndex: Int,
    originalValue: String,
    onBack: () -> Unit,
    onSaved: () -> Unit,
    labelText: String? = null
) {
    var text by remember { mutableStateOf(originalValue) }
    var saving by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<Int?>(null) }
    var showDiscard by remember { mutableStateOf(false) }
    val context = LocalContext.current
    val saveScope = rememberCoroutineScope()
    val changed = text != originalValue

    val info by produceState<ManifestPoolStringInfo?>(
        initialValue = null,
        key1 = manifestFile,
        key2 = poolIndex
    ) {
        value = withContext(Dispatchers.IO) {
            try {
                ManifestFile.open(manifestFile).poolStringInfo(poolIndex)
            } catch (_: Exception) {
                null
            }
        }
    }

    fun tryLeave() {
        if (saving) return
        if (changed) showDiscard = true else onBack()
    }
    // System back must not skip the discard check or the edit page.
    BackHandler(enabled = true) { tryLeave() }

    Column(Modifier.fillMaxSize()) {
        MtTopBarOneLine(
            title = stringResource(R.string.manifest_edit_title),
            onBack = { tryLeave() },
            actions = {
                IconButton(
                    onClick = {
                            val currentInfo = info ?: return@IconButton
                            val newValue = text
                            saving = true
                            errorMessage = null
                            saveScope.launch(Dispatchers.IO) {
                                try {
                                    backupManifestFile(manifestFile)
                                    editManifestPoolString(manifestFile, currentInfo, newValue)
                                    // Record the edit for the repack
                                    // change list (v0.1.11). Recording
                                    // must never fail the save itself.
                                    try {
                                        recordRepackChange(
                                            manifestChangesFile(manifestFile),
                                            RepackChange(
                                                RepackFile.MANIFEST,
                                                "pool:$poolIndex",
                                                labelText ?: context.getString(labelRes),
                                                originalValue,
                                                newValue
                                            )
                                        )
                                    } catch (_: Exception) {
                                    }
                                    withContext(Dispatchers.Main) { onSaved() }
                                } catch (e: ManifestEditTooLongException) {
                                    withContext(Dispatchers.Main) {
                                        errorMessage = R.string.manifest_edit_too_long
                                        saving = false
                                    }
                                } catch (_: Exception) {
                                    withContext(Dispatchers.Main) {
                                        errorMessage = R.string.manifest_edit_failed
                                        saving = false
                                    }
                                }
                            }
                        },
                        enabled = changed && info != null && !saving
                    ) {
                        Icon(
                            Icons.Filled.Save, stringResource(R.string.save),
                            // v0.1.85: dim when disabled, like
                            // EditorBarIcon — a fixed white tint stays
                            // white when the button is disabled, so it
                            // looked tappable with nothing changed.
                            tint = if (changed && info != null && !saving) {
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
                text = originalValue,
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
                minLines = 3
            )
            val loadedInfo = info
            if (loadedInfo != null) {
                Text(
                    text = stringResource(
                        R.string.manifest_edit_lengths,
                        loadedInfo.oldCharLength,
                        loadedInfo.oldByteLength,
                        text.length,
                        arscEncodedByteLength(text, loadedInfo.isUtf8)
                    ),
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 8.dp)
                )
                // A longer value rebuilds the whole pool on save
                // (v0.1.14) instead of being rejected: say so before
                // the user presses save.
                if (arscEncodedByteLength(text, loadedInfo.isUtf8) > loadedInfo.oldByteLength) {
                    Text(
                        text = stringResource(R.string.pool_rebuild_note),
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(top = 4.dp)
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

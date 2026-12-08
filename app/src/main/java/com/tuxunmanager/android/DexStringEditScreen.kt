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

/** Edit one string constant inside an extracted dex working copy.
 *  [stringIndex] is the pool index; the edit is written into the
 *  file (in place when it fits, whole-pool rebuild when it does
 *  not), verified by re-reading, and the caller reloads its list
 *  when [onSaved] fires. */
@Composable
fun DexStringEditScreen(
    dexFile: File,
    entryName: String,
    stringIndex: Int,
    originalValue: String,
    onBack: () -> Unit,
    onSaved: () -> Unit
) {
    var text by remember { mutableStateOf(originalValue) }
    var saving by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<Int?>(null) }
    var showDiscard by remember { mutableStateOf(false) }
    val context = LocalContext.current
    val saveScope = rememberCoroutineScope()
    val changed = text != originalValue

    val info by produceState<DexStringInfo?>(
        initialValue = null,
        key1 = dexFile,
        key2 = stringIndex
    ) {
        value = withContext(Dispatchers.IO) {
            try {
                dexPoolStringInfo(dexFile, stringIndex)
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
            title = stringResource(R.string.dex_string_edit_title),
            onBack = { tryLeave() },
            actions = {
                IconButton(
                    onClick = {
                        if (info == null) return@IconButton
                        val newValue = text
                        saving = true
                        errorMessage = null
                        saveScope.launch(Dispatchers.IO) {
                            try {
                                backupDexFile(dexFile)
                                editDexString(dexFile, stringIndex, newValue)
                                // Record the edit for the repack
                                // change list (v0.1.39). Recording
                                // must never fail the save itself.
                                try {
                                    recordRepackChange(
                                        dexChangesFile(dexFile),
                                        RepackChange(
                                            RepackFile.DEX,
                                            "$entryName:$stringIndex",
                                            context.getString(
                                                R.string.dex_string_index,
                                                stringIndex
                                            ),
                                            originalValue,
                                            newValue
                                        )
                                    )
                                } catch (_: Exception) {
                                }
                                withContext(Dispatchers.Main) { onSaved() }
                            } catch (_: Exception) {
                                withContext(Dispatchers.Main) {
                                    errorMessage = R.string.arsc_edit_failed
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
                text = stringResource(R.string.dex_string_index, stringIndex),
                fontSize = 15.sp
            )
            Spacer(Modifier.height(16.dp))
            Text(
                text = stringResource(R.string.dex_string_original),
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
                placeholder = { Text(stringResource(R.string.dex_string_new_value)) },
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
                        R.string.dex_string_lengths,
                        loadedInfo.oldCharLength,
                        loadedInfo.oldByteLength,
                        text.length,
                        arscEncodedByteLength(text, true)
                    ),
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 8.dp)
                )
                // v0.1.40: the pool is rebuilt on save when the new
                // value's total size differs from the old item, or
                // when it leaves its slot (sorts before its previous
                // neighbour or after its next one) and the pool is
                // re-sorted. A value equal to a neighbour keeps its
                // slot (stable sort), so no rebuild note for that.
                val wouldReorder =
                    (loadedInfo.prevValue != null && text < loadedInfo.prevValue) ||
                        (loadedInfo.nextValue != null && text > loadedInfo.nextValue)
                if (dexNewStringTotalBytes(text) != loadedInfo.oldSpan || wouldReorder) {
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

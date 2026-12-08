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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File

/** One rename target: which kind of name, which pool string, the
 *  old value, and a context line shown under it (a method's full
 *  signature, a field's modifiers + type + name; empty for a
 *  class). The string index is the pool index of the name string,
 *  resolved by the caller through DexFile. */
data class DexRenameTarget(
    val kind: DexRenameKind,
    val stringIndex: Int,
    val oldValue: String,
    val context: String = ""
)

/** What the rename page loads about its target: the string info
 *  (lengths and pool neighbours, for the rebuild note), the whole
 *  pool value set (for the duplicate check), and how many methods
 *  and fields share the name (for the sharing note). */
private data class DexRenameInfo(
    val stringInfo: DexStringInfo?,
    val poolValues: Set<String>?,
    val methodShares: Int,
    val fieldShares: Int
)

/** Rename one class, method or field name inside an extracted dex
 *  working copy (v0.1.42). A rename is a rename of the name's
 *  string value, so the save path is the v0.1.39/40 editDexString
 *  machinery (in place when it fits, whole-pool rebuild when it
 *  does not, re-sort + remap when it leaves its slot), verified by
 *  re-reading; the caller reloads its list when [onSaved] fires.
 *  An illegal or duplicate new name is refused before anything is
 *  written, and the save button stays disabled until the name is
 *  valid. */
@Composable
fun DexRenameScreen(
    dexFile: File,
    entryName: String,
    target: DexRenameTarget,
    onBack: () -> Unit,
    onSaved: () -> Unit
) {
    var text by remember { mutableStateOf(target.oldValue) }
    var saving by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<Int?>(null) }
    var showDiscard by remember { mutableStateOf(false) }
    val context = LocalContext.current
    val saveScope = rememberCoroutineScope()
    val changed = text != target.oldValue

    val info by produceState<DexRenameInfo?>(
        initialValue = null,
        key1 = dexFile,
        key2 = target.stringIndex
    ) {
        value = withContext(Dispatchers.IO) {
            try {
                val stringInfo = dexPoolStringInfo(dexFile, target.stringIndex)
                DexFile.open(dexFile).use { dex ->
                    DexRenameInfo(
                        stringInfo,
                        dex.allStrings().toSet(),
                        dex.methodNameShareCount(target.stringIndex),
                        dex.fieldNameShareCount(target.stringIndex)
                    )
                }
            } catch (_: Exception) {
                null
            }
        }
    }

    // Live validation: the pool set is null until it loads, and the
    // save button stays disabled until then, so a duplicate can
    // never slip through before the check is ready.
    val loaded = info
    val problem = loaded?.poolValues?.let {
        validateDexRename(target.kind, target.oldValue, text, it)
    }
    val problemRes = when (problem) {
        DexRenameProblem.EMPTY -> R.string.dex_rename_error_empty
        DexRenameProblem.INVALID_FORMAT -> if (target.kind == DexRenameKind.CLASS) {
            R.string.dex_rename_error_invalid_class
        } else {
            R.string.dex_rename_error_invalid_member
        }
        DexRenameProblem.DUPLICATE -> R.string.dex_rename_error_duplicate
        DexRenameProblem.CONSTRUCTOR -> R.string.dex_rename_error_constructor
        null -> null
    }

    fun tryLeave() {
        if (saving) return
        if (changed) showDiscard = true else onBack()
    }
    // System back must not skip the discard check or the edit page.
    BackHandler(enabled = true) { tryLeave() }

    val titleRes = when (target.kind) {
        DexRenameKind.CLASS -> R.string.dex_rename_title_class
        DexRenameKind.METHOD -> R.string.dex_rename_title_method
        DexRenameKind.FIELD -> R.string.dex_rename_title_field
    }
    Column(Modifier.fillMaxSize()) {
        MtTopBarOneLine(
            title = stringResource(titleRes),
            onBack = { tryLeave() },
            actions = {
                IconButton(
                    onClick = {
                        val newValue = text
                        saving = true
                        errorMessage = null
                        saveScope.launch(Dispatchers.IO) {
                            try {
                                backupDexFile(dexFile)
                                // renameDexName re-validates before
                                // writing, so a stale check in the
                                // UI can never write a bad name.
                                renameDexName(
                                    dexFile,
                                    target.stringIndex,
                                    target.kind,
                                    target.oldValue,
                                    newValue
                                )
                                // Record the rename for the repack
                                // change list (v0.1.39). Recording
                                // must never fail the save itself.
                                try {
                                    recordRepackChange(
                                        dexChangesFile(dexFile),
                                        RepackChange(
                                            RepackFile.DEX,
                                            "$entryName:${target.stringIndex}",
                                            context.getString(titleRes),
                                            target.oldValue,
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
                    enabled = changed && loaded != null && problem == null && !saving
                ) {
                    Icon(
                        Icons.Filled.Save, stringResource(R.string.save),
                        // v0.1.85: dim when disabled, like
                        // EditorBarIcon — a fixed white tint stays
                        // white when the button is disabled, so it
                        // looked tappable with nothing changed.
                        tint = if (changed && loaded != null && problem == null && !saving) {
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
                text = stringResource(R.string.dex_string_original),
                fontSize = 13.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = target.oldValue,
                fontSize = 14.sp,
                modifier = Modifier.padding(top = 4.dp)
            )
            if (target.context.isNotEmpty()) {
                Text(
                    text = target.context,
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }
            Spacer(Modifier.height(16.dp))
            TextField(
                value = text,
                onValueChange = { text = it },
                placeholder = { Text(stringResource(R.string.dex_rename_new_value)) },
                singleLine = true,
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    focusedIndicatorColor = MtBlue,
                    unfocusedIndicatorColor = MtBlue
                ),
                modifier = Modifier.fillMaxWidth()
            )
            // A shared name renames everywhere at once: say how
            // many places use it before the user saves. A class
            // descriptor is used by exactly one type; what follows
            // it is references, which the class note covers.
            if (loaded != null && target.kind != DexRenameKind.CLASS) {
                val total = loaded.methodShares + loaded.fieldShares
                if (total > 1) {
                    Text(
                        text = stringResource(
                            R.string.dex_rename_shared,
                            total,
                            loaded.methodShares,
                            loaded.fieldShares
                        ),
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }
            }
            if (target.kind == DexRenameKind.CLASS) {
                Text(
                    text = stringResource(R.string.dex_rename_class_note),
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
            val stringInfo = loaded?.stringInfo
            if (stringInfo != null) {
                Text(
                    text = stringResource(
                        R.string.dex_string_lengths,
                        stringInfo.oldCharLength,
                        stringInfo.oldByteLength,
                        text.length,
                        arscEncodedByteLength(text, true)
                    ),
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 8.dp)
                )
                // Same rebuild note as the string edit page: the
                // pool is rebuilt on save when the new value's
                // total size differs from the old item, or when it
                // leaves its slot and the pool is re-sorted.
                val wouldReorder =
                    (stringInfo.prevValue != null && text < stringInfo.prevValue) ||
                        (stringInfo.nextValue != null && text > stringInfo.nextValue)
                if (dexNewStringTotalBytes(text) != stringInfo.oldSpan || wouldReorder) {
                    Text(
                        text = stringResource(R.string.pool_rebuild_note),
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
            }
            val problemText = problemRes
            if (problemText != null) {
                Text(
                    text = stringResource(problemText),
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

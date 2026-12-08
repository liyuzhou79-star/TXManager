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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File

/**
 * Add one whole component to the application element (v0.1.32).
 * The component is a kind (Activity, Service, Receiver or
 * Provider), a name, and an exported switch. [existingNames] is
 * every component name already in the manifest: a name that is
 * already taken cannot be saved, because deletes and edits
 * locate a component by name and a duplicate would be edited or
 * deleted by mistake. The save writes the new element into the
 * manifest working copy (backup first, change journal entry,
 * caller reloads its list when [onSaved] fires). This page does
 * NOT edit a pool string (that is ManifestEditScreen) and does
 * NOT add an intent-filter or meta-data to the new component —
 * those are added from the component's detail block afterwards
 * (v0.1.25 / v0.1.30). The new component has no code behind it:
 * it is one more row in the manifest, nothing more.
 */
@Composable
fun ManifestComponentAddScreen(
    manifestFile: File,
    existingNames: Set<String>,
    onBack: () -> Unit,
    onSaved: () -> Unit
) {
    var elementName by remember { mutableStateOf("activity") }
    var name by remember { mutableStateOf("") }
    var exported by remember { mutableStateOf(false) }
    var saving by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<Int?>(null) }
    var showDiscard by remember { mutableStateOf(false) }
    val context = LocalContext.current
    val saveScope = rememberCoroutineScope()

    val nameTaken = name.isNotBlank() && existingNames.contains(name)
    val nameValid = name.isNotBlank() && !nameTaken
    val changed = elementName != "activity" || name.isNotEmpty() || exported
    val canSave = nameValid && !saving

    fun tryLeave() {
        if (saving) return
        if (changed) showDiscard = true else onBack()
    }
    BackHandler(enabled = true) { tryLeave() }

    fun doSave() {
        val newElementName = elementName
        val newName = name
        val newExported = exported
        saving = true
        errorMessage = null
        saveScope.launch(Dispatchers.IO) {
            try {
                backupManifestFile(manifestFile)
                editManifestAddComponent(
                    manifestFile, newElementName, newName, newExported
                )
                try {
                    recordRepackChange(
                        manifestChangesFile(manifestFile),
                        RepackChange(
                            RepackFile.MANIFEST,
                            "component:$newName",
                            newName.substringAfterLast('.'),
                            context.getString(R.string.manifest_change_none),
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
            title = stringResource(R.string.manifest_component_add),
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
                text = stringResource(R.string.manifest_app_components),
                fontSize = 15.sp
            )
            Spacer(Modifier.height(16.dp))
            Text(
                text = stringResource(R.string.manifest_component_type),
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            // The four kinds are proper nouns, one spelling in
            // both languages — the same words the manifest page's
            // group headers already show.
            for ((value, label) in listOf(
                "activity" to "Activity",
                "service" to "Service",
                "receiver" to "Receiver",
                "provider" to "Provider"
            )) {
                Row(
                    Modifier
                        .fillMaxWidth()
                        .clickable { elementName = value },
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(
                        selected = elementName == value,
                        onClick = { elementName = value }
                    )
                    Text(
                        text = label,
                        fontSize = 14.sp
                    )
                }
            }
            Spacer(Modifier.height(16.dp))
            Text(
                text = stringResource(R.string.manifest_component_name),
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            TextField(
                value = name,
                onValueChange = { name = it },
                placeholder = {
                    Text(stringResource(R.string.manifest_component_name))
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
            if (nameTaken) {
                Text(
                    text = stringResource(
                        R.string.manifest_component_name_exists
                    ),
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
            Spacer(Modifier.height(16.dp))
            Text(
                text = stringResource(R.string.manifest_component_exported),
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Row(
                Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = stringResource(
                        if (exported) R.string.manifest_yes
                        else R.string.manifest_no
                    ),
                    fontSize = 14.sp,
                    modifier = Modifier.weight(1f)
                )
                Switch(
                    checked = exported,
                    onCheckedChange = { exported = it }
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

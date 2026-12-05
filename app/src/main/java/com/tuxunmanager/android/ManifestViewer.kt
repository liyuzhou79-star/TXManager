package com.tuxunmanager.android

import android.content.Context
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Restore
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import java.util.zip.ZipFile

private const val PAGE_SIZE = 100
private const val SEARCH_LIMIT = 200

private sealed interface ManifestLoadState {
    data object Loading : ManifestLoadState
    data class Ready(
        val manifest: ManifestFile,
        val file: File,
        val hasBackup: Boolean
    ) : ManifestLoadState
    data object Failed : ManifestLoadState
}

/** One editable basic-info row: which field, which pool entry, and
 *  the value to edit (for the version row this is just the version
 *  name, not the "name (code)" display text). */
private data class ManifestEditTarget(
    val labelRes: Int,
    val poolIndex: Int,
    val value: String
)

/** One editable fixed-size typed row (v0.1.9): which field
 *  ("versionCode", "minSdk", "targetSdk", "compileSdk" or
 *  "debuggable"), the current integer value (0/1 for the switch),
 *  and the absolute file offset of its 4-byte data field. */
private data class ManifestNumericEditTarget(
    val labelRes: Int,
    val field: String,
    val value: Int,
    val dataPos: Long
)

/** Pull AndroidManifest.xml out of the APK into the cache and open it.
 *  The extracted copy is the working copy: once extracted it is kept
 *  per APK (path + size + mtime), so edits made in v0.1.8 survive
 *  leaving the page and coming back instead of being overwritten by
 *  a fresh extract. A different APK gets its own copy. */
private fun resolveManifestFile(context: Context, apkFile: File): File {
    val dir = File(context.cacheDir, "manifest-view").apply { mkdirs() }
    val key = (apkFile.absolutePath + "|" + apkFile.length() + "|" + apkFile.lastModified())
        .hashCode().toLong() and 0xFFFFFFFFL
    val out = File(dir, "AndroidManifest-%08x.xml".format(key))
    if (!out.exists()) {
        ZipFile(apkFile).use { zip ->
            val entry = zip.getEntry("AndroidManifest.xml")
                ?: throw ManifestParseException("AndroidManifest.xml not found in archive")
            zip.getInputStream(entry).use { input ->
                out.outputStream().use { output -> input.copyTo(output) }
            }
        }
    }
    return out
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ManifestViewer(apkFile: File, onBack: () -> Unit) {
    val context = LocalContext.current
    // Bumped after a save or a restore so the list re-opens the file
    // and shows the new values.
    var reloadToken by remember { mutableStateOf(0) }
    var editTarget by remember { mutableStateOf<ManifestEditTarget?>(null) }
    var numericEditTarget by remember { mutableStateOf<ManifestNumericEditTarget?>(null) }
    var showRestore by remember { mutableStateOf(false) }
    var notice by remember { mutableStateOf<Int?>(null) }
    val snackbarHostState = remember { SnackbarHostState() }
    val noticeScope = rememberCoroutineScope()
    val loadState by produceState<ManifestLoadState>(
        initialValue = ManifestLoadState.Loading,
        key1 = apkFile,
        key2 = reloadToken
    ) {
        value = withContext(Dispatchers.IO) {
            try {
                val file = resolveManifestFile(context, apkFile)
                ManifestLoadState.Ready(
                    ManifestFile.open(file), file, manifestBackupFile(file).exists()
                )
            } catch (_: Exception) {
                ManifestLoadState.Failed
            }
        }
    }
    val state = loadState
    val editing = editTarget
    if (editing != null && state is ManifestLoadState.Ready) {
        ManifestEditScreen(
            manifestFile = state.file,
            labelRes = editing.labelRes,
            poolIndex = editing.poolIndex,
            originalValue = editing.value,
            onBack = { editTarget = null },
            onSaved = {
                editTarget = null
                reloadToken += 1
                notice = R.string.saved
            }
        )
        return
    }
    val numericEditing = numericEditTarget
    if (numericEditing != null && state is ManifestLoadState.Ready) {
        ManifestNumericEditScreen(
            manifestFile = state.file,
            labelRes = numericEditing.labelRes,
            field = numericEditing.field,
            dataPos = numericEditing.dataPos,
            originalValue = numericEditing.value,
            onBack = { numericEditTarget = null },
            onSaved = {
                numericEditTarget = null
                reloadToken += 1
                notice = R.string.saved
            }
        )
        return
    }
    val noticeRes = notice
    if (noticeRes != null) {
        LaunchedEffect(noticeRes, reloadToken) {
            snackbarHostState.showSnackbar(context.getString(noticeRes))
            notice = null
        }
    }
    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.manifest_title)) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, stringResource(R.string.back_history))
                    }
                },
                actions = {
                    if (state is ManifestLoadState.Ready && state.hasBackup) {
                        IconButton(onClick = { showRestore = true }) {
                            Icon(Icons.Filled.Restore, stringResource(R.string.manifest_edit_restore))
                        }
                    }
                }
            )
        }
    ) { padding ->
        when (val readyState = loadState) {
            ManifestLoadState.Loading -> Box(
                Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
            ManifestLoadState.Failed -> Box(
                Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = stringResource(R.string.manifest_parse_failed),
                    style = MaterialTheme.typography.bodyLarge
                )
            }
            is ManifestLoadState.Ready -> ManifestContent(
                manifest = readyState.manifest,
                modifier = Modifier.padding(padding),
                onEdit = { editTarget = it },
                onNumericEdit = { numericEditTarget = it }
            )
        }
    }
    if (showRestore && state is ManifestLoadState.Ready) {
        val ready = state
        AlertDialog(
            onDismissRequest = { showRestore = false },
            title = { Text(stringResource(R.string.manifest_edit_restore)) },
            text = { Text(stringResource(R.string.manifest_edit_restore_confirm)) },
            confirmButton = {
                TextButton(onClick = {
                    showRestore = false
                    noticeScope.launch(Dispatchers.IO) {
                        val ok = try {
                            restoreManifestBackup(ready.file)
                        } catch (_: Exception) {
                            false
                        }
                        withContext(Dispatchers.Main) {
                            if (ok) {
                                reloadToken += 1
                                notice = R.string.manifest_edit_restored
                            } else {
                                notice = R.string.manifest_edit_restore_failed
                            }
                        }
                    }
                }) {
                    Text(stringResource(R.string.confirm))
                }
            },
            dismissButton = {
                TextButton(onClick = { showRestore = false }) {
                    Text(stringResource(R.string.cancel))
                }
            }
        )
    }
}

@Composable
private fun ManifestContent(
    manifest: ManifestFile,
    modifier: Modifier = Modifier,
    onEdit: (ManifestEditTarget) -> Unit,
    onNumericEdit: (ManifestNumericEditTarget) -> Unit
) {
    var query by remember { mutableStateOf("") }
    val expandedGroups = remember { mutableStateMapOf<String, Boolean>() }
    val shownCounts = remember { mutableStateMapOf<String, Int>() }
    val data = remember(manifest) { manifest.data }
    val groups = remember(manifest) { manifest.groups() }
    // Hoisted out of the branch below on purpose: a remember call must
    // run in the same order on every recomposition, and the search
    // branch comes and goes as the query is typed or cleared.
    val searchResults = remember(query, manifest) {
        if (query.isBlank()) emptyList()
        else manifest.searchEntries(query.trim(), SEARCH_LIMIT)
    }
    val componentCount = groups.sumOf { it.components.size }
    val debuggableText = data.basic.debuggable?.let {
        stringResource(if (it) R.string.manifest_yes else R.string.manifest_no)
    }
    val basicRows = remember(data.basic, debuggableText) {
        manifestBasicRows(data.basic, debuggableText)
    }
    val isEmpty = data.permissions.isEmpty() && groups.isEmpty() &&
        data.basic.packageName.isEmpty() && data.basic.versionName.isEmpty()
    Column(modifier.fillMaxSize()) {
        OutlinedTextField(
            value = query,
            onValueChange = { query = it },
            label = { Text(stringResource(R.string.manifest_search_hint)) },
            leadingIcon = { Icon(Icons.Filled.Search, null) },
            singleLine = true,
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 4.dp)
        )
        Text(
            text = stringResource(
                R.string.manifest_summary,
                data.permissions.size, componentCount
            ),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
        )
        Text(
            text = stringResource(R.string.manifest_edit_hint),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 2.dp)
        )
        if (isEmpty) {
            Box(
                Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = stringResource(R.string.manifest_empty),
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        } else if (query.isBlank()) {
            LazyColumn(Modifier.fillMaxSize()) {
                item {
                    Text(
                        text = stringResource(R.string.manifest_basic),
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier.padding(
                            start = 16.dp, end = 16.dp, top = 8.dp, bottom = 4.dp
                        )
                    )
                }
                for (row in basicRows) {
                    item {
                        ManifestBasicRow(
                            row = row, onEdit = onEdit,
                            onNumericEdit = onNumericEdit
                        )
                    }
                }
                item {
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = stringResource(R.string.apk_permissions),
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
                    )
                }
                if (data.permissions.isEmpty()) {
                    item {
                        Text(
                            text = stringResource(R.string.apk_no_permissions),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
                        )
                    }
                } else {
                    items(data.permissions, key = { it.name }) { permission ->
                        ManifestPermissionRow(
                            permission = permission,
                            onEdit = onEdit
                        )
                    }
                }
                item {
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = stringResource(R.string.manifest_components),
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
                    )
                }
                items(groups, key = { "component:${it.type}" }) { group ->
                    ManifestGroupRow(
                        manifest = manifest,
                        group = group,
                        expandedGroups = expandedGroups,
                        shownCounts = shownCounts,
                        onEdit = onEdit
                    )
                }
            }
        } else {
            val results = searchResults
            LazyColumn(Modifier.fillMaxSize()) {
                items(results.size, key = { it }) { index ->
                    ManifestSearchRowView(
                        row = results[index], onEdit = onEdit,
                        onNumericEdit = onNumericEdit
                    )
                }
                if (results.isEmpty()) {
                    item {
                        Text(
                            text = stringResource(R.string.search_empty),
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(16.dp)
                        )
                    }
                } else if (results.size >= SEARCH_LIMIT) {
                    item {
                        Text(
                            text = stringResource(R.string.dex_too_many),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(16.dp)
                        )
                    }
                }
            }
        }
    }
}

/** One basic-info row. [editValue] is the value the edit page
 *  starts from (for the version row, just the version name) and
 *  [poolIndex] is null when the row cannot be edited. [numericField]
 *  / [numericValue] / [numericDataPos] describe the v0.1.9 numeric
 *  edit target instead: a row has either a pool index or a data
 *  position, never both. Plain data on purpose: it is built inside
 *  a LazyColumn content block, which is not a composable context,
 *  so it must not call stringResource itself. */
private data class ManifestBasicRowData(
    val labelRes: Int,
    val display: String,
    val editValue: String?,
    val poolIndex: Int?,
    val numericField: String? = null,
    val numericValue: Int? = null,
    val numericDataPos: Long? = null
)

private fun manifestBasicRows(
    basic: ManifestBasic,
    debuggableText: String?
): List<ManifestBasicRowData> {
    val rows = ArrayList<ManifestBasicRowData>()
    if (basic.packageName.isNotEmpty()) {
        rows.add(
            ManifestBasicRowData(
                R.string.apk_package, basic.packageName,
                basic.packageName, basic.packagePoolIndex
            )
        )
    }
    if (basic.versionName.isNotEmpty() || basic.versionCode != 0) {
        val version = if (basic.versionName.isNotEmpty()) {
            basic.versionName + " (" + basic.versionCode + ")"
        } else {
            basic.versionCode.toString()
        }
        rows.add(
            ManifestBasicRowData(
                R.string.apk_version, version,
                if (basic.versionName.isNotEmpty()) basic.versionName else null,
                basic.versionNamePoolIndex
            )
        )
    }
    // The version code gets its own row (v0.1.9): the version row
    // above edits the version name, this one edits the number.
    basic.versionCodeDataPos?.let { dataPos ->
        rows.add(
            ManifestBasicRowData(
                R.string.manifest_version_code, basic.versionCode.toString(),
                null, null,
                numericField = "versionCode",
                numericValue = basic.versionCode,
                numericDataPos = dataPos
            )
        )
    }
    basic.minSdkVersion?.let {
        rows.add(
            ManifestBasicRowData(
                R.string.manifest_min_sdk, it.toString(), null, null,
                numericField = "minSdk",
                numericValue = it,
                numericDataPos = basic.minSdkDataPos
            )
        )
    }
    basic.targetSdkVersion?.let {
        rows.add(
            ManifestBasicRowData(
                R.string.manifest_target_sdk, it.toString(), null, null,
                numericField = "targetSdk",
                numericValue = it,
                numericDataPos = basic.targetSdkDataPos
            )
        )
    }
    basic.compileSdkVersion?.let {
        rows.add(
            ManifestBasicRowData(
                R.string.manifest_compile_sdk, it, null, null,
                numericField = "compileSdk",
                // Only an integer compile SDK can be edited; a
                // codename string has no number to type in.
                numericValue = it.toIntOrNull(),
                numericDataPos = basic.compileSdkDataPos
            )
        )
    }
    basic.appLabel?.let {
        rows.add(
            ManifestBasicRowData(R.string.apk_label, it, it, basic.appLabelPoolIndex)
        )
    }
    debuggableText?.let {
        rows.add(
            ManifestBasicRowData(
                R.string.manifest_debuggable, it, null, null,
                numericField = "debuggable",
                numericValue = if (basic.debuggable == true) 1 else 0,
                numericDataPos = basic.debuggableDataPos
            )
        )
    }
    return rows
}

@Composable
private fun ManifestBasicRow(
    row: ManifestBasicRowData,
    onEdit: (ManifestEditTarget) -> Unit,
    onNumericEdit: (ManifestNumericEditTarget) -> Unit
) {
    val poolIndex = row.poolIndex
    val editValue = row.editValue
    val rowModifier = Modifier
        .fillMaxWidth()
        .padding(start = 16.dp, end = 16.dp, top = 4.dp, bottom = 4.dp)
    // A row is clickable when it has an edit target: a pool string
    // (v0.1.8) or a fixed-size typed value with a recorded file
    // position (v0.1.9). Rows without either stay plain text.
    val clickableModifier = if (poolIndex != null && editValue != null) {
        rowModifier.clickable {
            onEdit(ManifestEditTarget(row.labelRes, poolIndex, editValue))
        }
    } else if (row.numericField != null && row.numericValue != null &&
        row.numericDataPos != null
    ) {
        rowModifier.clickable {
            onNumericEdit(
                ManifestNumericEditTarget(
                    row.labelRes, row.numericField, row.numericValue,
                    row.numericDataPos
                )
            )
        }
    } else {
        rowModifier
    }
    Row(clickableModifier) {
        Text(
            text = stringResource(row.labelRes),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(end = 8.dp)
        )
        Text(
            text = row.display,
            style = MaterialTheme.typography.bodyMedium
        )
    }
}

@Composable
private fun ManifestPermissionRow(
    permission: ManifestPermission,
    onEdit: (ManifestEditTarget) -> Unit
) {
    val poolIndex = permission.poolIndex
    val rowModifier = Modifier
        .fillMaxWidth()
        .padding(start = 16.dp, end = 16.dp, top = 2.dp, bottom = 2.dp)
    // A permission row is clickable when its name is a pool string
    // (v0.1.10); otherwise it stays plain text.
    val clickableModifier = if (poolIndex != null) {
        rowModifier.clickable {
            onEdit(
                ManifestEditTarget(
                    R.string.manifest_permission_name, poolIndex,
                    permission.name
                )
            )
        }
    } else {
        rowModifier
    }
    Text(
        text = permission.name,
        style = MaterialTheme.typography.bodySmall,
        modifier = clickableModifier
    )
}

@Composable
private fun ManifestGroupRow(
    manifest: ManifestFile,
    group: ManifestGroup,
    expandedGroups: MutableMap<String, Boolean>,
    shownCounts: MutableMap<String, Int>,
    onEdit: (ManifestEditTarget) -> Unit
) {
    val key = "component:${group.type}"
    val expanded = expandedGroups[key] == true
    Row(
        Modifier
            .fillMaxWidth()
            .clickable { expandedGroups[key] = !expanded }
            .padding(horizontal = 16.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            if (expanded) Icons.Filled.KeyboardArrowDown
            else Icons.Filled.KeyboardArrowRight,
            null
        )
        Text(
            text = group.type,
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(start = 4.dp)
        )
        Spacer(Modifier.weight(1f))
        Text(
            text = stringResource(R.string.manifest_entry_count, group.components.size),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
    if (expanded) {
        val shown = shownCounts[key] ?: PAGE_SIZE
        for (component in manifest.componentsInGroup(group, 0, shown)) {
            ManifestComponentRow(component = component, onEdit = onEdit)
        }
        if (group.components.size > shown) {
            Box(
                Modifier
                    .fillMaxWidth()
                    .clickable {
                        shownCounts[key] = (shownCounts[key] ?: PAGE_SIZE) + PAGE_SIZE
                    }
                    .padding(vertical = 12.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = stringResource(R.string.dex_load_more),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}

@Composable
private fun ManifestComponentRow(
    component: ManifestComponent,
    onEdit: (ManifestEditTarget) -> Unit
) {
    val poolIndex = component.poolIndex
    val rowModifier = Modifier
        .fillMaxWidth()
        .padding(start = 32.dp, end = 16.dp, top = 8.dp, bottom = 8.dp)
    // A component row is clickable when its name is a pool string
    // (v0.1.10); otherwise it stays plain text.
    val clickableModifier = if (poolIndex != null) {
        rowModifier.clickable {
            onEdit(
                ManifestEditTarget(
                    R.string.manifest_component_name, poolIndex,
                    component.name
                )
            )
        }
    } else {
        rowModifier
    }
    Row(
        clickableModifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = component.name,
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.weight(1f)
        )
        if (component.isLauncher) {
            Text(
                text = stringResource(R.string.manifest_launcher),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(start = 8.dp)
            )
        }
    }
}

@Composable
private fun ManifestSearchRowView(
    row: ManifestSearchRow,
    onEdit: (ManifestEditTarget) -> Unit,
    onNumericEdit: (ManifestNumericEditTarget) -> Unit
) {
    // Basic rows that point at a pool string are editable; the edit
    // page needs the field label, so map the detail back to it.
    // The version row edits just the version name, which is the
    // search row's text; the version-code row has no pool index.
    // Permission and component rows (v0.1.10) open the same edit
    // page with a generic label: "Permission name" / "Component name".
    val editTarget = if (row.poolIndex != null) {
        val labelRes = when (row.kind) {
            "basic" -> when (row.detail) {
                "package" -> R.string.apk_package
                "version" -> R.string.apk_version
                "label" -> R.string.apk_label
                else -> null
            }
            "permission" -> R.string.manifest_permission_name
            "component" -> R.string.manifest_component_name
            else -> null
        }
        if (labelRes != null) {
            ManifestEditTarget(labelRes, row.poolIndex, row.text)
        } else {
            null
        }
    } else {
        null
    }
    // Basic rows that point at a fixed-size typed value (v0.1.9)
    // open the numeric edit page instead. The current value comes
    // from the row text: a plain number, or true/false for the
    // debuggable switch.
    val numericEditTarget = if (row.kind == "basic" && editTarget == null &&
        row.dataPos != null
    ) {
        val labelRes = when (row.detail) {
            "versionCode" -> R.string.manifest_version_code
            "minSdk" -> R.string.manifest_min_sdk
            "targetSdk" -> R.string.manifest_target_sdk
            "compileSdk" -> R.string.manifest_compile_sdk
            "debuggable" -> R.string.manifest_debuggable
            else -> null
        }
        val currentValue = if (row.detail == "debuggable") {
            if (row.text == "true") 1 else 0
        } else {
            row.text.toIntOrNull()
        }
        if (labelRes != null && currentValue != null) {
            ManifestNumericEditTarget(labelRes, row.detail, currentValue, row.dataPos)
        } else {
            null
        }
    } else {
        null
    }
    val columnModifier = Modifier
        .fillMaxWidth()
        .padding(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 8.dp)
    val clickableModifier = if (editTarget != null) {
        columnModifier.clickable { onEdit(editTarget) }
    } else if (numericEditTarget != null) {
        columnModifier.clickable { onNumericEdit(numericEditTarget) }
    } else {
        columnModifier
    }
    Column(clickableModifier) {
        Text(
            text = row.text,
            style = MaterialTheme.typography.bodyLarge
        )
        val detail = when (row.kind) {
            "basic" -> when (row.detail) {
                "package" -> stringResource(R.string.apk_package)
                "version" -> stringResource(R.string.apk_version)
                "versionCode" -> stringResource(R.string.apk_version)
                "minSdk" -> stringResource(R.string.manifest_min_sdk)
                "targetSdk" -> stringResource(R.string.manifest_target_sdk)
                "compileSdk" -> stringResource(R.string.manifest_compile_sdk)
                "label" -> stringResource(R.string.apk_label)
                "debuggable" -> stringResource(R.string.manifest_debuggable)
                else -> row.detail
            }
            "permission" -> stringResource(R.string.apk_permissions)
            else -> row.detail + if (row.isLauncher) {
                " · " + stringResource(R.string.manifest_launcher)
            } else {
                ""
            }
        }
        Text(
            text = detail,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(top = 2.dp)
        )
    }
}

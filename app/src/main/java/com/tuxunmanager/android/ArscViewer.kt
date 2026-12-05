package com.tuxunmanager.android

import android.content.Context
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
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

private sealed interface ArscLoadState {
    data object Loading : ArscLoadState
    data class Ready(val arsc: ArscFile, val file: File, val hasBackup: Boolean) : ArscLoadState
    data object Failed : ArscLoadState
}

/** Pull resources.arsc out of the APK into the cache and open it.
 *  The extracted copy is the working copy: once extracted it is kept
 *  per APK (path + size + mtime), so edits made in v0.1.7 survive
 *  leaving the page and coming back instead of being overwritten by
 *  a fresh extract. A different APK gets its own copy. */
private fun resolveArscFile(context: Context, apkFile: File): File {
    val dir = File(context.cacheDir, "arsc-view").apply { mkdirs() }
    val key = (apkFile.absolutePath + "|" + apkFile.length() + "|" + apkFile.lastModified())
        .hashCode().toLong() and 0xFFFFFFFFL
    val out = File(dir, "resources-%08x.arsc".format(key))
    if (!out.exists()) {
        ZipFile(apkFile).use { zip ->
            val entry = zip.getEntry("resources.arsc")
                ?: throw ArscParseException("resources.arsc not found in archive")
            zip.getInputStream(entry).use { input ->
                out.outputStream().use { output -> input.copyTo(output) }
            }
        }
    }
    return out
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ArscViewer(apkFile: File, onBack: () -> Unit) {
    val context = LocalContext.current
    // Bumped after a save or a restore so the list re-opens the file
    // and shows the new values.
    var reloadToken by remember { mutableStateOf(0) }
    var editRow by remember { mutableStateOf<ArscStringRow?>(null) }
    var showRestore by remember { mutableStateOf(false) }
    var notice by remember { mutableStateOf<Int?>(null) }
    val snackbarHostState = remember { SnackbarHostState() }
    val noticeScope = rememberCoroutineScope()
    val loadState by produceState<ArscLoadState>(
        initialValue = ArscLoadState.Loading,
        key1 = apkFile,
        key2 = reloadToken
    ) {
        var opened: ArscFile? = null
        value = withContext(Dispatchers.IO) {
            try {
                val file = resolveArscFile(context, apkFile)
                opened = ArscFile.open(file)
                ArscLoadState.Ready(opened!!, file, arscBackupFile(file).exists())
            } catch (_: Exception) {
                ArscLoadState.Failed
            }
        }
        awaitDispose { opened?.close() }
    }
    val state = loadState
    val editing = editRow
    if (editing != null && state is ArscLoadState.Ready) {
        ArscEditScreen(
            arscFile = state.file,
            row = editing,
            onBack = { editRow = null },
            onSaved = {
                editRow = null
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
                title = { Text(stringResource(R.string.arsc_resources)) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, stringResource(R.string.back_history))
                    }
                },
                actions = {
                    if (state is ArscLoadState.Ready && state.hasBackup) {
                        IconButton(onClick = { showRestore = true }) {
                            Icon(Icons.Filled.Restore, stringResource(R.string.arsc_edit_restore))
                        }
                    }
                }
            )
        }
    ) { padding ->
        when (state) {
            ArscLoadState.Loading -> Box(
                Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
            ArscLoadState.Failed -> Box(
                Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = stringResource(R.string.arsc_parse_failed),
                    style = MaterialTheme.typography.bodyLarge
                )
            }
            is ArscLoadState.Ready -> ArscStringList(
                arsc = state.arsc,
                modifier = Modifier.padding(padding),
                onEdit = { editRow = it }
            )
        }
    }
    if (showRestore && state is ArscLoadState.Ready) {
        val ready = state
        AlertDialog(
            onDismissRequest = { showRestore = false },
            title = { Text(stringResource(R.string.arsc_edit_restore)) },
            text = { Text(stringResource(R.string.arsc_edit_restore_confirm)) },
            confirmButton = {
                TextButton(onClick = {
                    showRestore = false
                    noticeScope.launch(Dispatchers.IO) {
                        val ok = try {
                            restoreArscBackup(ready.file)
                        } catch (_: Exception) {
                            false
                        }
                        withContext(Dispatchers.Main) {
                            if (ok) {
                                reloadToken += 1
                                notice = R.string.arsc_edit_restored
                            } else {
                                notice = R.string.arsc_edit_restore_failed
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
private fun ArscStringList(
    arsc: ArscFile,
    modifier: Modifier = Modifier,
    onEdit: (ArscStringRow) -> Unit
) {
    var query by remember { mutableStateOf("") }
    val expandedGroups = remember { mutableStateMapOf<String, Boolean>() }
    val shownCounts = remember { mutableStateMapOf<String, Int>() }
    val groups = remember(arsc) { arsc.groups() }
    // Hoisted out of the branch below on purpose: a remember call must
    // run in the same order on every recomposition, and the search
    // branch comes and goes as the query is typed or cleared.
    val searchResults = remember(query, arsc) {
        if (query.isBlank()) emptyList()
        else arsc.searchEntries(query.trim(), SEARCH_LIMIT)
    }
    // A group is keyed by its position: type names are unique, and
    // the unreferenced group is always the last one.
    fun groupKey(group: ArscGroup): String {
        return if (group.isOther) "other" else "type:${group.name}"
    }
    Column(modifier.fillMaxSize()) {
        OutlinedTextField(
            value = query,
            onValueChange = { query = it },
            label = { Text(stringResource(R.string.arsc_search_hint)) },
            leadingIcon = { Icon(Icons.Filled.Search, null) },
            singleLine = true,
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 4.dp)
        )
        Text(
            text = stringResource(
                R.string.arsc_summary,
                arsc.stringPoolCount, arsc.stringEntryCount
            ),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
        )
        Text(
            text = stringResource(R.string.arsc_edit_hint),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 2.dp)
        )
        if (arsc.stringPoolCount == 0) {
            Box(
                Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = stringResource(R.string.arsc_empty),
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        } else if (query.isBlank()) {
            ArscGroupList(
                arsc = arsc,
                groups = groups,
                expandedGroups = expandedGroups,
                shownCounts = shownCounts,
                groupKey = ::groupKey,
                onEdit = onEdit
            )
        } else {
            val results = searchResults
            LazyColumn(Modifier.fillMaxSize()) {
                items(results.size, key = { it }) { index ->
                    ArscEntryRow(row = results[index], onClick = { onEdit(results[index]) })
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

@Composable
private fun ArscGroupList(
    arsc: ArscFile,
    groups: List<ArscGroup>,
    expandedGroups: MutableMap<String, Boolean>,
    shownCounts: MutableMap<String, Int>,
    groupKey: (ArscGroup) -> String,
    onEdit: (ArscStringRow) -> Unit
) {
    LazyColumn(Modifier.fillMaxSize()) {
        items(groups, key = { groupKey(it) }) { group ->
            val key = groupKey(group)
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
                    text = if (group.isOther) {
                        stringResource(R.string.arsc_other_strings)
                    } else {
                        group.name
                    },
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(start = 4.dp)
                )
                Spacer(Modifier.weight(1f))
                Text(
                    text = stringResource(R.string.arsc_entry_count, group.entries.size),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            if (expanded) {
                val shown = shownCounts[key] ?: PAGE_SIZE
                for (row in arsc.entriesInGroup(group, 0, shown)) {
                    ArscEntryRow(row = row, onClick = { onEdit(row) })
                }
                if (group.entries.size > shown) {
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
    }
}

@Composable
private fun ArscEntryRow(row: ArscStringRow, onClick: (() -> Unit)? = null) {
    val rowModifier = Modifier
        .fillMaxWidth()
        .padding(start = 32.dp, end = 16.dp, top = 8.dp, bottom = 8.dp)
    val clickableModifier = if (onClick != null) {
        rowModifier.clickable(onClick = onClick)
    } else {
        rowModifier
    }
    Column(clickableModifier) {
        val key = row.key
        if (key != null) {
            Text(
                text = key,
                style = MaterialTheme.typography.bodyLarge
            )
        }
        Text(
            text = row.value,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(top = 2.dp)
        )
    }
}

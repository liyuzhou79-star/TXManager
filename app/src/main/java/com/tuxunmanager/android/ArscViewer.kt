package com.tuxunmanager.android

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Restore
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File

private const val PAGE_SIZE = 100
private const val SEARCH_LIMIT = 200

private sealed interface ArscLoadState {
    data object Loading : ArscLoadState
    data class Ready(val arsc: ArscFile, val file: File, val hasBackup: Boolean) : ArscLoadState
    data object Failed : ArscLoadState
}

@Composable
fun ArscViewer(apkFile: File, onBack: () -> Unit) {
    val context = LocalContext.current
    // Bumped after a save or a restore so the list re-opens the file
    // and shows the new values.
    var reloadToken by remember { mutableStateOf(0) }
    var editRow by remember { mutableStateOf<ArscStringRow?>(null) }
    var showRestore by remember { mutableStateOf(false) }
    var notice by remember { mutableStateOf<Int?>(null) }
    var snack by remember { mutableStateOf<MtSnack?>(null) }
    val noticeScope = rememberCoroutineScope()
    LaunchedEffect(snack) {
        val current = snack ?: return@LaunchedEffect
        delay(current.durationMs)
        snack = null
    }
    val loadState by produceState<ArscLoadState>(
        initialValue = ArscLoadState.Loading,
        key1 = apkFile,
        key2 = reloadToken
    ) {
        var opened: ArscFile? = null
        value = withContext(Dispatchers.IO) {
            try {
                val file = resolveArscWorkingCopy(context.cacheDir, apkFile)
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
            snack = MtSnack(context.getString(noticeRes))
            notice = null
        }
    }
    Column(Modifier.fillMaxSize()) {
        when (state) {
            ArscLoadState.Loading -> {
                MtTopBarOneLine(
                    title = stringResource(R.string.arsc_resources),
                    onBack = onBack
                )
                Box(
                    Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }
            ArscLoadState.Failed -> {
                MtTopBarOneLine(
                    title = stringResource(R.string.arsc_resources),
                    onBack = onBack
                )
                Box(
                    Modifier
                        .fillMaxSize()
                        .padding(12.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = stringResource(R.string.arsc_parse_failed),
                        fontSize = 14.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            is ArscLoadState.Ready -> {
                MtTopBarTwoLine(
                    title = stringResource(R.string.arsc_resources),
                    subtitle = stringResource(
                        R.string.arsc_summary,
                        state.arsc.stringPoolCount, state.arsc.stringEntryCount
                    ),
                    onBack = onBack,
                    actions = {
                        if (state.hasBackup) {
                            IconButton(onClick = { showRestore = true }) {
                                Icon(
                                    Icons.Filled.Restore,
                                    stringResource(R.string.arsc_edit_restore),
                                    tint = Color.White
                                )
                            }
                        }
                    }
                )
                ArscStringList(
                    arsc = state.arsc,
                    modifier = Modifier.weight(1f),
                    onEdit = { editRow = it }
                )
                MtSnackbar(snack = snack, onDismiss = { snack = null })
            }
        }
    }
    if (showRestore && state is ArscLoadState.Ready) {
        val ready = state
        MtDialog(
            onDismiss = { showRestore = false },
            title = stringResource(R.string.arsc_edit_restore),
            leftButton = {
                MtTextButton(stringResource(R.string.cancel)) { showRestore = false }
            },
            rightButtons = {
                MtTextButton(stringResource(R.string.confirm)) {
                    showRestore = false
                    noticeScope.launch(Dispatchers.IO) {
                        val ok = try {
                            val restored = restoreArscBackup(ready.file)
                            if (restored) {
                                // Restore undoes every edit, so the
                                // change journal for this file goes
                                // too (v0.1.11).
                                clearRepackChanges(arscChangesFile(ready.file))
                            }
                            restored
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
                }
            }
        ) {
            Text(
                text = stringResource(R.string.arsc_edit_restore_confirm),
                fontSize = 14.sp
            )
        }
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
        MtSearchField(
            value = query,
            onValueChange = { query = it },
            hint = stringResource(R.string.arsc_search_hint),
            modifier = Modifier.fillMaxWidth()
        )
        MtSummaryLine(
            text = stringResource(R.string.arsc_edit_hint)
        )
        if (arsc.stringPoolCount == 0) {
            Box(
                Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = stringResource(R.string.arsc_empty),
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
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
                            fontSize = 14.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(12.dp)
                        )
                    }
                } else if (results.size >= SEARCH_LIMIT) {
                    item {
                        Text(
                            text = stringResource(R.string.dex_too_many),
                            fontSize = 11.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(12.dp)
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
            MtGroupHeader(
                title = if (group.isOther) {
                    stringResource(R.string.arsc_other_strings)
                } else {
                    group.name
                },
                countText = stringResource(
                    R.string.arsc_entry_count, group.entries.size
                ),
                expanded = expanded,
                onClick = { expandedGroups[key] = !expanded }
            )
            if (expanded) {
                val shown = shownCounts[key] ?: PAGE_SIZE
                for (row in arsc.entriesInGroup(group, 0, shown)) {
                    ArscEntryRow(row = row, onClick = { onEdit(row) })
                }
                if (group.entries.size > shown) {
                    MtLoadMore(
                        text = stringResource(R.string.dex_load_more),
                        onClick = {
                            shownCounts[key] =
                                (shownCounts[key] ?: PAGE_SIZE) + PAGE_SIZE
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun ArscEntryRow(row: ArscStringRow, onClick: (() -> Unit)? = null) {
    val rowModifier = Modifier
        .fillMaxWidth()
        .padding(start = 24.dp, end = 12.dp, top = 8.dp, bottom = 8.dp)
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
                fontSize = 14.sp
            )
        }
        Text(
            text = row.value,
            fontSize = 12.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(top = 2.dp)
        )
    }
}

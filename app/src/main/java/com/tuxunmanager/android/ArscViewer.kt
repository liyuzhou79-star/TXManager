package com.tuxunmanager.android

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Restore
import androidx.compose.material.icons.outlined.RadioButtonUnchecked
import androidx.compose.material3.Divider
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
    // Batch edit (v0.1.70): pool indices of the selected rows. The
    // selection lives only on this page: a save, a restore, or
    // leaving the page clears it, and it is never written to disk.
    var selected by remember { mutableStateOf<Set<Int>>(emptySet()) }
    var batchItems by remember { mutableStateOf<List<ArscBatchEdit>?>(null) }
    var showRestore by remember { mutableStateOf(false) }
    var notice by remember { mutableStateOf<Int?>(null) }
    var snack by remember { mutableStateOf<MtSnack?>(null) }
    // v0.1.111: whether a restore is being written — while it is,
    // leaving the page and starting another restore are both
    // blocked (same shape as DexViewer v0.1.109/v0.1.110).
    var restoreBusy by remember { mutableStateOf(false) }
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
    val batching = batchItems
    if (batching != null && state is ArscLoadState.Ready) {
        ArscBatchEditScreen(
            arscFile = state.file,
            items = batching,
            onBack = { batchItems = null },
            onSaved = {
                batchItems = null
                selected = emptySet()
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
                MtSquareProgress(null, Modifier.padding(top = 8.dp))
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
                // v0.1.111: swallow the system back key while a
                // restore is being written (same shape as DexViewer
                // v0.1.109 — registered here, after MainActivity's
                // viewer-pop handler, so it wins while busy).
                BackHandler(enabled = restoreBusy) { }
                MtTopBarTwoLine(
                    title = stringResource(R.string.arsc_resources),
                    subtitle = stringResource(
                        R.string.arsc_summary,
                        state.arsc.stringPoolCount, state.arsc.stringEntryCount
                    ),
                    onBack = { if (!restoreBusy) onBack() },
                    actions = {
                        if (state.hasBackup) {
                            IconButton(
                                onClick = { showRestore = true },
                                enabled = !restoreBusy
                            ) {
                                Icon(
                                    Icons.Filled.Restore,
                                    stringResource(R.string.arsc_edit_restore),
                                    // v0.1.111: dim while restoring,
                                    // like DexViewer v0.1.110 — a
                                    // fixed white tint stays white
                                    // when the button is disabled,
                                    // so it looked tappable mid-write.
                                    tint = if (restoreBusy) {
                                        Color.White.copy(alpha = 0.38f)
                                    } else {
                                        Color.White
                                    }
                                )
                            }
                        }
                    }
                )
                ArscStringList(
                    arsc = state.arsc,
                    modifier = Modifier.weight(1f),
                    // v0.1.112: while a restore is being written,
                    // row taps that open the edit page are greyed
                    // out (same shape as the restore button above).
                    busy = restoreBusy,
                    selected = selected,
                    onToggleSelect = { row ->
                        selected = if (row.valueIndex in selected) {
                            selected - row.valueIndex
                        } else {
                            selected + row.valueIndex
                        }
                    },
                    onEdit = { editRow = it }
                )
                // Batch bar (v0.1.70): appears once at least one row
                // is selected. Plain white bar with a 1dp divider
                // on top, two plain blue text buttons on the right.
                if (selected.isNotEmpty()) {
                    Column(
                        Modifier
                            .fillMaxWidth()
                            .background(Color.White)
                    ) {
                        Divider(
                            modifier = Modifier.fillMaxWidth(),
                            thickness = 1.dp,
                            color = MaterialTheme.colorScheme.outlineVariant
                        )
                        Row(
                            Modifier
                                .fillMaxWidth()
                                .padding(
                                    start = 12.dp, end = 4.dp,
                                    top = 4.dp, bottom = 4.dp
                                ),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = stringResource(
                                    R.string.batch_edit_selected, selected.size
                                ),
                                fontSize = 14.sp
                            )
                            Spacer(Modifier.weight(1f))
                            MtTextButton(
                                stringResource(R.string.batch_edit),
                                enabled = !restoreBusy
                            ) {
                                // Snapshot the selected rows: key
                                // names come from the group refs (no
                                // value decoding), values are decoded
                                // one by one for the selected slots
                                // only.
                                val keyByIndex = HashMap<Int, String?>()
                                for (group in state.arsc.groups()) {
                                    for (ref in group.entries) {
                                        keyByIndex.putIfAbsent(
                                            ref.valueIndex, ref.keyName
                                        )
                                    }
                                }
                                val items = selected.sorted().mapNotNull { index ->
                                    val value = try {
                                        state.arsc.poolString(index)
                                    } catch (_: Exception) {
                                        null
                                    } ?: return@mapNotNull null
                                    val key = keyByIndex[index]
                                    ArscBatchEdit(
                                        index,
                                        key ?: context.getString(
                                            R.string.arsc_edit_pool_index, index
                                        ),
                                        value, value
                                    )
                                }
                                if (items.isNotEmpty()) batchItems = items
                            }
                            MtTextButton(stringResource(R.string.cancel)) {
                                selected = emptySet()
                            }
                        }
                    }
                }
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
                    restoreBusy = true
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
                            restoreBusy = false
                            if (ok) {
                                reloadToken += 1
                                selected = emptySet()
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
    /** v0.1.112: whether a restore is being written — while it
     *  is, row taps that open the edit page are greyed out.
     *  Kept last so the call sites' positional arguments
     *  still bind. */
    busy: Boolean = false,
    selected: Set<Int> = emptySet(),
    onToggleSelect: (ArscStringRow) -> Unit = {},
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
                busy = busy,
                selected = selected,
                onToggleSelect = onToggleSelect,
                onEdit = onEdit
            )
        } else {
            val results = searchResults
            LazyColumn(Modifier.fillMaxSize()) {
                items(results.size, key = { it }) { index ->
                    // Search rows are the same row component, so
                    // they select exactly like group rows (v0.1.70).
                    val row = results[index]
                    ArscEntryRow(
                        row = row,
                        busy = busy,
                        selectMode = selected.isNotEmpty(),
                        onClick = {
                            if (selected.isNotEmpty()) onToggleSelect(row)
                            else onEdit(row)
                        },
                        selected = row.valueIndex in selected,
                        onToggleSelect = { onToggleSelect(row) }
                    )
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
    /** v0.1.112: whether a restore is being written — passed
     *  through to the rows below. Kept after groupKey so the
     *  call site's positional arguments still bind. */
    busy: Boolean = false,
    selected: Set<Int> = emptySet(),
    onToggleSelect: (ArscStringRow) -> Unit = {},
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
                    ArscEntryRow(
                        row = row,
                        busy = busy,
                        selectMode = selected.isNotEmpty(),
                        onClick = {
                            if (selected.isNotEmpty()) onToggleSelect(row)
                            else onEdit(row)
                        },
                        selected = row.valueIndex in selected,
                        onToggleSelect = { onToggleSelect(row) }
                    )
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

/** One string row. Every arsc row can be edited, so every row
 *  carries a selection circle at its head (v0.1.70): an empty grey
 *  circle when unselected, a blue circle with a white tick when
 *  selected. Tapping the circle always toggles; tapping the text
 *  toggles once anything is selected, otherwise it opens the
 *  single-row edit page. */
@Composable
private fun ArscEntryRow(
    row: ArscStringRow,
    /** v0.1.112: whether a restore is being written — while it
     *  is, the row tap that opens the edit page is greyed out.
     *  In select mode the tap only toggles selection (no write),
     *  so it stays live. Kept last so the call sites' positional
     *  arguments still bind. */
    busy: Boolean = false,
    selectMode: Boolean = false,
    onClick: (() -> Unit)? = null,
    selected: Boolean = false,
    onToggleSelect: (() -> Unit)? = null
) {
    val rowModifier = Modifier
        .fillMaxWidth()
        .padding(start = 12.dp, end = 12.dp, top = 8.dp, bottom = 8.dp)
    val clickableModifier = if (onClick != null) {
        // v0.1.112: a disabled clickable shows no ripple, so a
        // row mid-restore looks as dead as it is.
        rowModifier.clickable(enabled = !busy || selectMode, onClick = onClick)
    } else {
        rowModifier
    }
    Row(clickableModifier, verticalAlignment = Alignment.CenterVertically) {
        val toggle = onToggleSelect
        if (toggle != null) {
            Icon(
                imageVector = if (selected) {
                    Icons.Filled.CheckCircle
                } else {
                    Icons.Outlined.RadioButtonUnchecked
                },
                contentDescription = null,
                tint = if (selected) {
                    MtBlue
                } else {
                    MaterialTheme.colorScheme.onSurfaceVariant
                },
                // v0.1.81: padding BEFORE clickable, so the whole
                // 24dp (20dp glyph + 2dp ring) takes taps — before,
                // the 2dp ring around the glyph was dead (same fix
                // as BatchSelectCircle in MtUi.kt).
                modifier = Modifier
                    .padding(2.dp)
                    .size(20.dp)
                    .clickable(onClick = toggle)
            )
            Spacer(Modifier.width(8.dp))
        }
        Column(Modifier.weight(1f)) {
            val key = row.key
            if (key != null) {
                Text(
                    text = key,
                    fontSize = 14.sp,
                    // v0.1.112: dim while a restore is running
                    // (and the row tap is dead) — in select mode
                    // the tap still toggles, so it stays black.
                    color = if (busy && !selectMode) {
                        MaterialTheme.colorScheme.onSurfaceVariant
                    } else {
                        MaterialTheme.colorScheme.onSurface
                    }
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
}

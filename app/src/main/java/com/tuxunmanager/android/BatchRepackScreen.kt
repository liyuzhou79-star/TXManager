package com.tuxunmanager.android

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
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
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File

private sealed interface BatchRepackPhase {
    data object Loading : BatchRepackPhase
    data class Review(val items: List<BatchRepackItem>) : BatchRepackPhase
    data class Packing(
        val items: List<BatchRepackItem>,
        val currentIndex: Int,
        val stepRes: Int
    ) : BatchRepackPhase
    data class Done(val results: List<BatchRepackResult>) : BatchRepackPhase
}

/** Batch repack page: one group per APK with its own change list,
 *  packed one after another, results listed one by one. An APK that
 *  fails never blocks the rest; the original APKs are never written.
 *  Visual language follows the single-package page (dark top bar,
 *  square corners, small text, plain blue text buttons, no
 *  animation). */
@Composable
fun BatchRepackScreen(apkFiles: List<File>, onBack: () -> Unit) {
    val context = LocalContext.current
    val packScope = rememberCoroutineScope()
    var phase by remember { mutableStateOf<BatchRepackPhase>(BatchRepackPhase.Loading) }
    var finished by remember {
        mutableStateOf<Map<Int, BatchRepackResult>>(emptyMap())
    }

    val loadedItems by produceState<List<BatchRepackItem>?>(
        initialValue = null,
        key1 = apkFiles
    ) {
        value = withContext(Dispatchers.IO) {
            loadBatchRepackItems(context.cacheDir, apkFiles)
        }
    }
    val items = loadedItems
    LaunchedEffect(items) {
        if (items != null && phase is BatchRepackPhase.Loading) {
            phase = BatchRepackPhase.Review(items)
        }
    }
    val packing = phase is BatchRepackPhase.Packing
    // Packing runs on; leaving mid-pack would strand the output.
    BackHandler(enabled = packing) { }

    fun runBatch(
        batchItems: List<BatchRepackItem>,
        merge: (List<BatchRepackResult>) -> List<BatchRepackResult>
    ) {
        finished = emptyMap()
        phase = BatchRepackPhase.Packing(batchItems, 0, R.string.repack_packing_backup)
        packScope.launch(Dispatchers.IO) {
            try {
                val key = context.assets.open("test-signing.keystore").use { input ->
                    loadRepackSigningKey(input, "tuxunqr".toCharArray())
                }
                val results = batchRepack(
                    batchItems, context.cacheDir, key,
                    onItemStep = { index, step ->
                        val stepRes = stepStringRes(step)
                        packScope.launch(Dispatchers.Main) {
                            val current = phase
                            if (current is BatchRepackPhase.Packing) {
                                phase = current.copy(
                                    currentIndex = index, stepRes = stepRes
                                )
                            }
                        }
                    },
                    onItemFinished = { index, result ->
                        packScope.launch(Dispatchers.Main) {
                            finished = finished + (index to result)
                        }
                    }
                )
                withContext(Dispatchers.Main) {
                    phase = BatchRepackPhase.Done(merge(results))
                }
            } catch (e: Exception) {
                // batchRepack swallows per-item failures; only the
                // key load can throw here. Every packable item fails
                // with the same cause; skipped items stay skipped.
                withContext(Dispatchers.Main) {
                    phase = BatchRepackPhase.Done(merge(batchItems.map { item ->
                        if (item.changes.isEmpty()) {
                            BatchRepackResult(item.apkFile, item.changes, null, null, null)
                        } else {
                            BatchRepackResult(item.apkFile, item.changes, null, null, e)
                        }
                    }))
                }
            }
        }
    }

    fun retryFailed() {
        val done = phase as? BatchRepackPhase.Done ?: return
        val failed = done.results.filter { it.error != null }
        if (failed.isEmpty()) return
        val previous = done.results
        val retryItems = failed.map { BatchRepackItem(it.apkFile, it.changes) }
        runBatch(retryItems) { newResults ->
            previous.map { old ->
                newResults.firstOrNull { it.apkFile == old.apkFile } ?: old
            }
        }
    }

    Column(Modifier.fillMaxSize()) {
        MtTopBarTwoLine(
            title = stringResource(R.string.repack_title),
            subtitle = stringResource(R.string.batch_repack_count, apkFiles.size),
            // Packing runs on; leaving mid-pack would strand the
            // output — the system back key is blocked the same way
            // below, and the top bar must not let the user out
            // through the other door.
            onBack = { if (!packing) onBack() }
        )
        when (val current = phase) {
            BatchRepackPhase.Loading -> MtSquareProgress(
                null,
                Modifier.padding(top = 8.dp)
            )
            is BatchRepackPhase.Review -> {
                val list = current.items
                val anyChanges = list.any { it.changes.isNotEmpty() }
                LazyColumn(
                    Modifier
                        .fillMaxSize()
                        .padding(horizontal = 12.dp)
                ) {
                    items(list, key = { it.apkFile.absolutePath }) { item ->
                        Text(
                            text = item.apkFile.name,
                            fontSize = 15.sp,
                            modifier = Modifier.padding(top = 12.dp)
                        )
                        if (item.changes.isEmpty()) {
                            Text(
                                text = stringResource(R.string.batch_repack_no_changes),
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(top = 2.dp)
                            )
                        } else {
                            Text(
                                text = stringResource(
                                    R.string.batch_repack_changes_count,
                                    item.changes.size
                                ),
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(top = 2.dp)
                            )
                            val arscChanges =
                                item.changes.filter { it.file == RepackFile.ARSC }
                            val manifestChanges =
                                item.changes.filter { it.file == RepackFile.MANIFEST }
                            if (arscChanges.isNotEmpty()) {
                                Text(
                                    text = "resources.arsc",
                                    fontSize = 13.sp,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.padding(top = 8.dp)
                                )
                                for (change in arscChanges) {
                                    RepackChangeRow(change)
                                }
                            }
                            if (manifestChanges.isNotEmpty()) {
                                Text(
                                    text = "AndroidManifest.xml",
                                    fontSize = 13.sp,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.padding(top = 8.dp)
                                )
                                for (change in manifestChanges) {
                                    RepackChangeRow(change)
                                }
                            }
                            val dexChanges =
                                item.changes.filter { it.file == RepackFile.DEX }
                            if (dexChanges.isNotEmpty()) {
                                // One group per dex entry, in first-seen
                                // order; the entry name is the itemKey
                                // prefix before the colon (single repack
                                // page, same grouping).
                                val grouped =
                                    LinkedHashMap<String, MutableList<RepackChange>>()
                                for (change in dexChanges) {
                                    val entry = change.itemKey.substringBefore(':')
                                    grouped.getOrPut(entry) { ArrayList() }.add(change)
                                }
                                for ((entry, changes) in grouped) {
                                    Text(
                                        text = entry,
                                        fontSize = 13.sp,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        modifier = Modifier.padding(top = 8.dp)
                                    )
                                    for (change in changes) {
                                        RepackChangeRow(change)
                                    }
                                }
                            }
                        }
                    }
                    item {
                        Spacer(Modifier.height(16.dp))
                        Text(
                            text = stringResource(R.string.repack_note_backup),
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(Modifier.height(8.dp))
                        Text(
                            text = stringResource(R.string.repack_note_output),
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(Modifier.height(8.dp))
                        Text(
                            text = stringResource(R.string.repack_note_signature),
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(Modifier.height(8.dp))
                        Text(
                            text = stringResource(R.string.repack_note_align),
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(Modifier.height(8.dp))
                        Text(
                            text = stringResource(R.string.repack_old_edits_note),
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        if (!anyChanges) {
                            Spacer(Modifier.height(8.dp))
                            Text(
                                text = stringResource(R.string.batch_repack_nothing_to_pack),
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Spacer(Modifier.height(16.dp))
                        Row(
                            Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            MtTextButton(stringResource(R.string.back_history)) { onBack() }
                            MtTextButton(
                                stringResource(R.string.repack_start),
                                enabled = anyChanges
                            ) { runBatch(list) { it } }
                        }
                    }
                }
            }
            is BatchRepackPhase.Packing -> {
                val packingPhase = current
                LazyColumn(
                    Modifier
                        .fillMaxSize()
                        .padding(horizontal = 12.dp)
                ) {
                    item {
                        Text(
                            text = stringResource(
                                R.string.batch_repack_packing,
                                packingPhase.currentIndex + 1,
                                packingPhase.items.size
                            ),
                            fontSize = 14.sp,
                            modifier = Modifier.padding(top = 12.dp)
                        )
                        Text(
                            text = packingPhase.items[packingPhase.currentIndex].apkFile.name,
                            fontSize = 14.sp,
                            modifier = Modifier.padding(top = 4.dp)
                        )
                        Spacer(Modifier.height(16.dp))
                        MtSquareProgress(null)
                        Spacer(Modifier.height(16.dp))
                        Text(
                            text = stringResource(packingPhase.stepRes),
                            fontSize = 14.sp
                        )
                        Spacer(Modifier.height(16.dp))
                    }
                    items(
                        packingPhase.items.withIndex().toList(),
                        key = { it.value.apkFile.absolutePath }
                    ) { (index, item) ->
                        BatchRepackStatusRow(
                            fileName = item.apkFile.name,
                            result = finished[index],
                            isCurrent = index == packingPhase.currentIndex,
                            stepRes = packingPhase.stepRes
                        )
                    }
                }
            }
            is BatchRepackPhase.Done -> {
                val done = current
                LazyColumn(
                    Modifier
                        .fillMaxSize()
                        .padding(horizontal = 12.dp)
                ) {
                    item {
                        Text(
                            text = stringResource(R.string.batch_repack_done),
                            fontSize = 18.sp,
                            modifier = Modifier.padding(top = 12.dp)
                        )
                        Spacer(Modifier.height(16.dp))
                    }
                    items(done.results, key = { it.apkFile.absolutePath }) { result ->
                        Text(
                            text = result.apkFile.name,
                            fontSize = 15.sp,
                            modifier = Modifier.padding(top = 8.dp)
                        )
                        val output = result.output
                        val error = result.error
                        when {
                            output != null -> {
                                Text(
                                    text = stringResource(R.string.repack_done),
                                    fontSize = 12.sp,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.padding(top = 2.dp)
                                )
                                Text(
                                    text = output.absolutePath,
                                    fontSize = 14.sp,
                                    modifier = Modifier.padding(top = 2.dp)
                                )
                                Row(
                                    Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.End,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    MtTextButton(stringResource(R.string.repack_install)) {
                                        launchApkInstall(context, output)
                                    }
                                }
                            }
                            result.skipped -> {
                                Text(
                                    text = stringResource(R.string.batch_repack_no_changes),
                                    fontSize = 12.sp,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.padding(top = 2.dp)
                                )
                            }
                            error != null -> {
                                Text(
                                    text = stringResource(errorStringRes(error)),
                                    fontSize = 14.sp,
                                    color = MaterialTheme.colorScheme.error,
                                    modifier = Modifier.padding(top = 2.dp)
                                )
                            }
                        }
                    }
                    item {
                        Spacer(Modifier.height(16.dp))
                        Row(
                            Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            MtTextButton(stringResource(R.string.repack_finish)) { onBack() }
                            if (done.results.any { it.error != null }) {
                                MtTextButton(stringResource(R.string.batch_repack_retry_failed)) {
                                    retryFailed()
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

/** One row in the packing list: waiting, in progress, done, skipped,
 *  or failed with the reason. */
@Composable
private fun BatchRepackStatusRow(
    fileName: String,
    result: BatchRepackResult?,
    isCurrent: Boolean,
    stepRes: Int
) {
    Column(
        Modifier
            .fillMaxWidth()
            .padding(top = 4.dp, bottom = 4.dp)
    ) {
        Text(
            text = fileName,
            fontSize = 14.sp
        )
        val output = result?.output
        val error = result?.error
        when {
            output != null -> {
                Text(
                    text = stringResource(R.string.repack_done),
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 2.dp)
                )
            }
            result != null && result.skipped -> {
                Text(
                    text = stringResource(R.string.batch_repack_no_changes),
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 2.dp)
                )
            }
            error != null -> {
                Text(
                    text = stringResource(errorStringRes(error)),
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(top = 2.dp)
                )
            }
            isCurrent -> {
                Text(
                    text = stringResource(stepRes),
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 2.dp)
                )
            }
            else -> {
                Text(
                    text = stringResource(R.string.batch_repack_waiting),
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 2.dp)
                )
            }
        }
    }
}

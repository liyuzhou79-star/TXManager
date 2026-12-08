package com.tuxunmanager.android

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File

private sealed interface RepackPhase {
    data object Loading : RepackPhase
    data class Review(val changes: List<RepackChange>) : RepackPhase
    data class Packing(val stepRes: Int) : RepackPhase
    data class Done(val output: File, val backup: File) : RepackPhase
    data class Failed(val errorRes: Int) : RepackPhase
}

internal fun stepStringRes(step: RepackStep): Int {
    return when (step) {
        RepackStep.BACKUP -> R.string.repack_packing_backup
        RepackStep.REBUILD -> R.string.repack_packing_zip
        RepackStep.SIGN -> R.string.repack_packing_sign
        RepackStep.VERIFY -> R.string.repack_packing_verify
    }
}

internal fun errorStringRes(error: Exception): Int {
    return when (error) {
        is RepackReadException -> R.string.repack_error_read
        is RepackWriteException -> R.string.repack_error_write
        is RepackSignException -> R.string.repack_error_sign
        is RepackVerifyException -> R.string.repack_error_verify
        else -> R.string.repack_error_unknown
    }
}

/** Repack confirmation page: list what changed, pack the edited
 *  files back into the APK, re-sign it with the test key, and offer
 *  to install the new package with the system installer. The
 *  original APK is never written; any failure leaves it untouched. */
@Composable
fun RepackScreen(apkFile: File, onBack: () -> Unit) {
    val context = LocalContext.current
    val packScope = rememberCoroutineScope()
    var phase by remember { mutableStateOf<RepackPhase>(RepackPhase.Loading) }

    val loadedChanges by produceState<List<RepackChange>?>(
        initialValue = null,
        key1 = apkFile
    ) {
        value = withContext(Dispatchers.IO) {
            try {
                val arsc = readRepackChanges(
                    arscChangesFile(arscWorkingCopyFile(context.cacheDir, apkFile))
                )
                val manifest = readRepackChanges(
                    manifestChangesFile(manifestWorkingCopyFile(context.cacheDir, apkFile))
                )
                val dex = dexChangesFiles(context.cacheDir, apkFile)
                    .flatMap { readRepackChanges(it) }
                arsc + manifest + dex
            } catch (_: Exception) {
                emptyList()
            }
        }
    }
    val changes = loadedChanges
    LaunchedEffect(changes) {
        if (changes != null && phase is RepackPhase.Loading) {
            phase = RepackPhase.Review(changes)
        }
    }
    val packing = phase is RepackPhase.Packing
    // Packing runs on; leaving mid-pack would strand the output.
    BackHandler(enabled = packing) { }

    fun startPacking() {
        phase = RepackPhase.Packing(R.string.repack_packing_backup)
        packScope.launch(Dispatchers.IO) {
            try {
                val key = context.assets.open("test-signing.keystore").use { input ->
                    loadRepackSigningKey(input, "tuxunqr".toCharArray())
                }
                val arsc = repackModifiedArsc(context.cacheDir, apkFile)
                val manifest = repackModifiedManifest(context.cacheDir, apkFile)
                val dex = repackModifiedDexFiles(context.cacheDir, apkFile)
                val output = repackOutputFile(apkFile)
                repackApkWithBackup(apkFile, arsc, manifest, output, key, dex) { step ->
                    val stepRes = stepStringRes(step)
                    packScope.launch(Dispatchers.Main) {
                        if (phase is RepackPhase.Packing) {
                            phase = RepackPhase.Packing(stepRes)
                        }
                    }
                }
                withContext(Dispatchers.Main) {
                    phase = RepackPhase.Done(output, repackBackupFile(apkFile))
                }
            } catch (e: Exception) {
                val errorRes = errorStringRes(e)
                withContext(Dispatchers.Main) {
                    phase = RepackPhase.Failed(errorRes)
                }
            }
        }
    }

    Column(Modifier.fillMaxSize()) {
        MtTopBarTwoLine(
            title = stringResource(R.string.repack_title),
            subtitle = apkFile.name,
            // Same guard as the system back key above: while packing
            // runs, the arrow must not leave the page either.
            onBack = { if (!packing) onBack() }
        )
        when (val current = phase) {
            RepackPhase.Loading -> MtSquareProgress(
                null,
                Modifier.padding(top = 8.dp)
            )
            is RepackPhase.Review -> {
                val list = current.changes
                LazyColumn(
                    Modifier
                        .fillMaxSize()
                        .padding(horizontal = 12.dp)
                ) {
                    if (list.isEmpty()) {
                        item {
                            Text(
                                text = stringResource(R.string.repack_no_changes),
                                fontSize = 14.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(vertical = 12.dp)
                            )
                        }
                    } else {
                        item {
                            Text(
                                text = stringResource(R.string.repack_changes),
                                fontSize = 13.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(top = 12.dp, bottom = 4.dp)
                            )
                        }
                        val arscChanges = list.filter { it.file == RepackFile.ARSC }
                        val manifestChanges = list.filter { it.file == RepackFile.MANIFEST }
                        if (arscChanges.isNotEmpty()) {
                            item {
                                Text(
                                    text = "resources.arsc",
                                    fontSize = 13.sp,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.padding(top = 8.dp)
                                )
                            }
                            items(arscChanges, key = { "arsc:${it.itemKey}" }) { change ->
                                RepackChangeRow(change)
                            }
                        }
                        if (manifestChanges.isNotEmpty()) {
                            item {
                                Spacer(Modifier.height(12.dp))
                                Text(
                                    text = "AndroidManifest.xml",
                                    fontSize = 13.sp,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                            items(manifestChanges, key = { "manifest:${it.itemKey}" }) { change ->
                                RepackChangeRow(change)
                            }
                        }
                        val dexChanges = list.filter { it.file == RepackFile.DEX }
                        if (dexChanges.isNotEmpty()) {
                            // One group per dex entry, in first-seen
                            // order; the entry name is the itemKey
                            // prefix before the colon.
                            val grouped = LinkedHashMap<String, MutableList<RepackChange>>()
                            for (change in dexChanges) {
                                val entry = change.itemKey.substringBefore(':')
                                grouped.getOrPut(entry) { ArrayList() }.add(change)
                            }
                            for ((entry, changes) in grouped) {
                                item {
                                    Spacer(Modifier.height(12.dp))
                                    Text(
                                        text = entry,
                                        fontSize = 13.sp,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                                items(changes, key = { "dex:${it.itemKey}" }) { change ->
                                    RepackChangeRow(change)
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
                            Spacer(Modifier.height(16.dp))
                            Row(
                                Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                MtTextButton(stringResource(R.string.back_history)) { onBack() }
                                MtTextButton(stringResource(R.string.repack_start)) { startPacking() }
                            }
                        }
                    }
                }
            }
            is RepackPhase.Packing -> Column(
                Modifier
                    .fillMaxSize()
                    .padding(top = 8.dp, start = 12.dp, end = 12.dp)
            ) {
                MtSquareProgress(null)
                Spacer(Modifier.height(16.dp))
                Text(
                    text = stringResource(current.stepRes),
                    fontSize = 14.sp
                )
            }
            is RepackPhase.Done -> {
                val done = current
                LazyColumn(
                    Modifier
                        .fillMaxSize()
                        .padding(horizontal = 12.dp)
                ) {
                    item {
                        Text(
                            text = stringResource(R.string.repack_done),
                            fontSize = 18.sp,
                            modifier = Modifier.padding(top = 12.dp)
                        )
                        Spacer(Modifier.height(16.dp))
                        Text(
                            text = stringResource(R.string.repack_output),
                            fontSize = 13.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = done.output.absolutePath,
                            fontSize = 14.sp
                        )
                        Spacer(Modifier.height(12.dp))
                        Text(
                            text = stringResource(R.string.repack_backup),
                            fontSize = 13.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = done.backup.absolutePath,
                            fontSize = 14.sp
                        )
                        Spacer(Modifier.height(16.dp))
                        Text(
                            text = stringResource(R.string.repack_note_signature),
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(Modifier.height(16.dp))
                        Row(
                            Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            MtTextButton(stringResource(R.string.repack_finish)) { onBack() }
                            MtTextButton(stringResource(R.string.repack_install)) {
                                launchApkInstall(context, done.output)
                            }
                        }
                    }
                }
            }
            is RepackPhase.Failed -> Box(
                Modifier
                    .fillMaxSize()
                    .padding(12.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = stringResource(R.string.repack_failed),
                        fontSize = 18.sp
                    )
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = stringResource(current.errorRes),
                        fontSize = 14.sp,
                        color = MaterialTheme.colorScheme.error
                    )
                    Spacer(Modifier.height(16.dp))
                    Row(
                        Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        MtTextButton(stringResource(R.string.back_history)) { onBack() }
                        MtTextButton(stringResource(R.string.repack_retry)) {
                            phase = RepackPhase.Review(loadedChanges ?: emptyList())
                        }
                    }
                }
            }
        }
    }
}

@Composable
internal fun RepackChangeRow(change: RepackChange) {
    Column(
        Modifier
            .fillMaxWidth()
            .padding(start = 12.dp, end = 12.dp, top = 8.dp, bottom = 8.dp)
    ) {
        Text(
            text = change.label,
            fontSize = 14.sp
        )
        Text(
            text = change.oldValue + " → " + change.newValue,
            fontSize = 12.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(top = 2.dp)
        )
    }
}

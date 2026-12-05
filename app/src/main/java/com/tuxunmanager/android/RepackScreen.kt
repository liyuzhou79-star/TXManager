package com.tuxunmanager.android

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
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

private fun stepStringRes(step: RepackStep): Int {
    return when (step) {
        RepackStep.BACKUP -> R.string.repack_packing_backup
        RepackStep.REBUILD -> R.string.repack_packing_zip
        RepackStep.SIGN -> R.string.repack_packing_sign
        RepackStep.VERIFY -> R.string.repack_packing_verify
    }
}

private fun errorStringRes(error: Exception): Int {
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
@OptIn(ExperimentalMaterial3Api::class)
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
                arsc + manifest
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
                val output = repackOutputFile(apkFile)
                repackApkWithBackup(apkFile, arsc, manifest, output, key) { step ->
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

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.repack_title)) },
                navigationIcon = {
                    IconButton(onClick = onBack, enabled = !packing) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, stringResource(R.string.back_history))
                    }
                }
            )
        }
    ) { padding ->
        when (val current = phase) {
            RepackPhase.Loading -> Box(
                Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
            is RepackPhase.Review -> {
                val list = current.changes
                LazyColumn(
                    Modifier
                        .fillMaxSize()
                        .padding(padding)
                        .padding(16.dp)
                ) {
                    if (list.isEmpty()) {
                        item {
                            Text(
                                text = stringResource(R.string.repack_no_changes),
                                style = MaterialTheme.typography.bodyLarge
                            )
                        }
                    } else {
                        item {
                            Text(
                                text = stringResource(R.string.repack_changes),
                                style = MaterialTheme.typography.titleMedium
                            )
                            Spacer(Modifier.height(8.dp))
                        }
                        val arscChanges = list.filter { it.file == RepackFile.ARSC }
                        val manifestChanges = list.filter { it.file == RepackFile.MANIFEST }
                        if (arscChanges.isNotEmpty()) {
                            item {
                                Text(
                                    text = "resources.arsc",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.primary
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
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                            items(manifestChanges, key = { "manifest:${it.itemKey}" }) { change ->
                                RepackChangeRow(change)
                            }
                        }
                        item {
                            Spacer(Modifier.height(16.dp))
                            Text(
                                text = stringResource(R.string.repack_note_backup),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(Modifier.height(8.dp))
                            Text(
                                text = stringResource(R.string.repack_note_output),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(Modifier.height(8.dp))
                            Text(
                                text = stringResource(R.string.repack_note_signature),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(Modifier.height(8.dp))
                            Text(
                                text = stringResource(R.string.repack_old_edits_note),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(Modifier.height(16.dp))
                            Button(
                                onClick = { startPacking() },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(stringResource(R.string.repack_start))
                            }
                        }
                    }
                }
            }
            is RepackPhase.Packing -> Box(
                Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    CircularProgressIndicator()
                    Spacer(Modifier.height(16.dp))
                    Text(
                        text = stringResource(current.stepRes),
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
            }
            is RepackPhase.Done -> {
                val done = current
                LazyColumn(
                    Modifier
                        .fillMaxSize()
                        .padding(padding)
                        .padding(16.dp)
                ) {
                    item {
                        Text(
                            text = stringResource(R.string.repack_done),
                            style = MaterialTheme.typography.headlineSmall
                        )
                        Spacer(Modifier.height(16.dp))
                        Text(
                            text = stringResource(R.string.repack_output),
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text(
                            text = done.output.absolutePath,
                            style = MaterialTheme.typography.bodyMedium
                        )
                        Spacer(Modifier.height(12.dp))
                        Text(
                            text = stringResource(R.string.repack_backup),
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text(
                            text = done.backup.absolutePath,
                            style = MaterialTheme.typography.bodyMedium
                        )
                        Spacer(Modifier.height(16.dp))
                        Text(
                            text = stringResource(R.string.repack_note_signature),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(Modifier.height(16.dp))
                        Button(
                            onClick = { launchApkInstall(context, done.output) },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(stringResource(R.string.repack_install))
                        }
                        Spacer(Modifier.height(8.dp))
                        OutlinedButton(
                            onClick = onBack,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(stringResource(R.string.repack_finish))
                        }
                    }
                }
            }
            is RepackPhase.Failed -> Box(
                Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = stringResource(R.string.repack_failed),
                        style = MaterialTheme.typography.headlineSmall
                    )
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = stringResource(current.errorRes),
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.error
                    )
                    Spacer(Modifier.height(16.dp))
                    Button(onClick = {
                        phase = RepackPhase.Review(loadedChanges ?: emptyList())
                    }) {
                        Text(stringResource(R.string.repack_retry))
                    }
                    Spacer(Modifier.height(8.dp))
                    OutlinedButton(onClick = onBack) {
                        Text(stringResource(R.string.back_history))
                    }
                }
            }
        }
    }
}

@Composable
private fun RepackChangeRow(change: RepackChange) {
    Column(
        Modifier
            .fillMaxWidth()
            .padding(start = 8.dp, end = 8.dp, top = 8.dp, bottom = 8.dp)
    ) {
        Text(
            text = change.label,
            style = MaterialTheme.typography.bodyLarge
        )
        Text(
            text = change.oldValue + " → " + change.newValue,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(top = 2.dp)
        )
    }
}

package com.tuxunmanager.android

import android.content.Intent
import android.graphics.BitmapFactory
import android.net.Uri
import android.provider.Settings
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.core.content.FileProvider
import androidx.core.graphics.drawable.toBitmap
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File

sealed class DexSource {
    // Fully qualified: a nested class named File would shadow
    // java.io.File inside this class body and break the types.
    data class File(val file: java.io.File) : DexSource()
    data class ZipEntry(val zipFile: java.io.File, val entryName: String) : DexSource()
}

sealed class ViewerTarget {
    data class Text(val file: File) : ViewerTarget()
    data class Image(val file: File) : ViewerTarget()
    data class Apk(val file: File) : ViewerTarget()
    data class Zip(val file: File) : ViewerTarget()
    data class Dex(val source: DexSource) : ViewerTarget()
    data class Hex(val file: File) : ViewerTarget()
    data class Arsc(val file: File) : ViewerTarget()
    data class Manifest(val file: File) : ViewerTarget()
    data class Repack(val file: File) : ViewerTarget()
    data class FileDetails(val file: File) : ViewerTarget()
}

/** Hand an APK to the system installer: without the
 *  install-unknown-apps permission, open the settings page for it
 *  first; the user confirms the install themselves, the app never
 *  installs silently. */
fun launchApkInstall(context: android.content.Context, file: File) {
    if (!context.packageManager.canRequestPackageInstalls()) {
        val intent = Intent(
            Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES,
            Uri.parse("package:" + context.packageName)
        )
        context.startActivity(intent)
    } else {
        val uri = FileProvider.getUriForFile(
            context, context.packageName + ".fileprovider", file
        )
        val intent = Intent(Intent.ACTION_VIEW).apply {
            setDataAndType(uri, "application/vnd.android.package-archive")
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        context.startActivity(intent)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ViewerScreen(target: ViewerTarget, onBack: () -> Unit) {
    // A dex opened from inside the APK / zip viewer is a sub-page:
    // back returns to the APK / zip page, not to the file browser.
    var dexTarget by remember { mutableStateOf<ViewerTarget.Dex?>(null) }
    var arscTarget by remember { mutableStateOf<ViewerTarget.Arsc?>(null) }
    var manifestTarget by remember { mutableStateOf<ViewerTarget.Manifest?>(null) }
    var repackTarget by remember { mutableStateOf<ViewerTarget.Repack?>(null) }
    val subDex = dexTarget
    val subArsc = arscTarget
    val subManifest = manifestTarget
    val subRepack = repackTarget
    if (subDex != null) {
        DexViewer(source = subDex.source, onBack = { dexTarget = null })
    } else if (subArsc != null) {
        ArscViewer(apkFile = subArsc.file, onBack = { arscTarget = null })
    } else if (subManifest != null) {
        ManifestViewer(apkFile = subManifest.file, onBack = { manifestTarget = null })
    } else if (subRepack != null) {
        RepackScreen(apkFile = subRepack.file, onBack = { repackTarget = null })
    } else {
        when (target) {
            is ViewerTarget.Text -> TextViewer(target.file, onBack)
            is ViewerTarget.Image -> ImageViewer(target.file, onBack)
            is ViewerTarget.Apk -> ApkViewer(
                target.file, onBack,
                onOpenDex = { dexTarget = it },
                onOpenArsc = { arscTarget = it },
                onOpenManifest = { manifestTarget = it },
                onOpenRepack = { repackTarget = it }
            )
            is ViewerTarget.Zip -> ZipViewer(
                target.file, onBack,
                onOpenDex = { dexTarget = it }
            )
            is ViewerTarget.Dex -> DexViewer(source = target.source, onBack = onBack)
            is ViewerTarget.Hex -> HexViewer(file = target.file, onBack = onBack)
            is ViewerTarget.Arsc -> ArscViewer(apkFile = target.file, onBack = onBack)
            is ViewerTarget.Manifest -> ManifestViewer(apkFile = target.file, onBack = onBack)
            is ViewerTarget.Repack -> RepackScreen(apkFile = target.file, onBack = onBack)
            is ViewerTarget.FileDetails -> FileDetailsScreen(file = target.file, onBack = onBack)
        }
    }
}

private const val MAX_TEXT_BYTES = 1_000_000L

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun TextViewer(file: File, onBack: () -> Unit) {
    val saveScope = rememberCoroutineScope()
    var loaded by remember { mutableStateOf<String?>(null) }
    var truncated by remember { mutableStateOf(false) }
    var text by remember { mutableStateOf("") }
    var savedMessage by remember { mutableStateOf<Int?>(null) }

    LaunchedEffect(file) {
        withContext(Dispatchers.IO) {
            try {
                val bytes = file.readBytes()
                truncated = bytes.size > MAX_TEXT_BYTES
                val shown = if (truncated) bytes.copyOf(MAX_TEXT_BYTES.toInt()) else bytes
                loaded = String(shown, Charsets.UTF_8)
            } catch (_: Exception) {
                loaded = ""
            }
        }
    }
    LaunchedEffect(loaded) {
        if (loaded != null) text = loaded!!
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(file.name) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, stringResource(R.string.back_history))
                    }
                },
                actions = {
                    IconButton(
                        onClick = {
                            val toSave = text
                            saveScope.launch(Dispatchers.IO) {
                                try {
                                    file.writeText(toSave, Charsets.UTF_8)
                                    savedMessage = R.string.saved
                                } catch (_: Exception) {
                                    savedMessage = null
                                }
                            }
                        },
                        enabled = loaded != null && text != loaded
                    ) {
                        Icon(Icons.Filled.Save, stringResource(R.string.save))
                    }
                }
            )
        }
    ) { padding ->
        Column(
            Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(12.dp)
        ) {
            if (loaded == null) {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            } else {
                if (truncated) {
                    Text(
                        text = stringResource(R.string.text_too_big),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.error
                    )
                    Spacer(Modifier.height(8.dp))
                }
                if (savedMessage != null) {
                    Text(
                        text = stringResource(savedMessage!!),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(Modifier.height(8.dp))
                }
                val scroll = rememberScrollState()
                BasicTextField(
                    value = text,
                    onValueChange = { text = it },
                    textStyle = MaterialTheme.typography.bodyLarge.copy(
                        color = MaterialTheme.colorScheme.onSurface
                    ),
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(scroll)
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ImageViewer(file: File, onBack: () -> Unit) {
    // Downsample to at most 2048px on the long side: a full-resolution
    // phone photo would otherwise blow the heap (NDPlayer lesson).
    val bitmap by produceState<android.graphics.Bitmap?>(initialValue = null, key1 = file) {
        value = withContext(Dispatchers.IO) {
            try {
                val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
                BitmapFactory.decodeFile(file.absolutePath, bounds)
                var sample = 1
                val longest = maxOf(bounds.outWidth, bounds.outHeight)
                while (longest / sample > 2048) sample *= 2
                val opts = BitmapFactory.Options().apply { inSampleSize = sample }
                BitmapFactory.decodeFile(file.absolutePath, opts)
            } catch (_: Exception) {
                null
            }
        }
    }
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(file.name) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, stringResource(R.string.back_history))
                    }
                }
            )
        }
    ) { padding ->
        val scroll = rememberScrollState()
        Box(
            Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(scroll),
            contentAlignment = Alignment.TopCenter
        ) {
            if (bitmap == null) {
                CircularProgressIndicator(Modifier.padding(32.dp))
            } else {
                Image(
                    bitmap = bitmap!!.asImageBitmap(),
                    contentDescription = file.name,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ApkViewer(
    file: File,
    onBack: () -> Unit,
    onOpenDex: (ViewerTarget.Dex) -> Unit,
    onOpenArsc: (ViewerTarget.Arsc) -> Unit,
    onOpenManifest: (ViewerTarget.Manifest) -> Unit,
    onOpenRepack: (ViewerTarget.Repack) -> Unit
) {
    val context = LocalContext.current
    val info by produceState<ApkInfo?>(initialValue = null, key1 = file) {
        value = withContext(Dispatchers.IO) {
            loadApkInfo(context.packageManager, file)
        }
    }
    val dexEntries by produceState<List<String>>(initialValue = emptyList(), key1 = file) {
        value = withContext(Dispatchers.IO) {
            try {
                listDexEntries(file)
            } catch (_: Exception) {
                emptyList()
            }
        }
    }
    val hasArsc by produceState(initialValue = false, key1 = file) {
        value = withContext(Dispatchers.IO) {
            try {
                zipHasEntry(file, "resources.arsc")
            } catch (_: Exception) {
                false
            }
        }
    }
    val hasManifest by produceState(initialValue = false, key1 = file) {
        value = withContext(Dispatchers.IO) {
            try {
                zipHasEntry(file, "AndroidManifest.xml")
            } catch (_: Exception) {
                false
            }
        }
    }
    // Re-read on every return to this page: the repack entry only
    // shows once an edit has been recorded (v0.1.11).
    val showRepack by produceState(initialValue = false, key1 = file) {
        value = withContext(Dispatchers.IO) {
            try {
                hasRepackChanges(context.cacheDir, file)
            } catch (_: Exception) {
                false
            }
        }
    }
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(file.name) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, stringResource(R.string.back_history))
                    }
                }
            )
        }
    ) { padding ->
        val apk = info
        if (apk == null) {
            Box(
                Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = Alignment.Center
            ) {
                Text(stringResource(R.string.apk_parse_failed))
            }
            return@Scaffold
        }
        LazyColumn(
            Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            item {
                val iconBitmap = remember(apk) {
                    try {
                        apk.icon?.toBitmap(96, 96)
                    } catch (_: Exception) {
                        null
                    }
                }
                if (iconBitmap != null) {
                    Image(
                        bitmap = iconBitmap.asImageBitmap(),
                        contentDescription = null,
                        modifier = Modifier.size(96.dp)
                    )
                    Spacer(Modifier.height(12.dp))
                }
                Text(apk.label, style = MaterialTheme.typography.headlineSmall)
                Spacer(Modifier.height(8.dp))
                Text(stringResource(R.string.apk_package) + ": " + apk.packageName)
                Text(
                    stringResource(R.string.apk_version) + ": " + apk.versionName +
                        " (" + apk.versionCode + ")"
                )
                Text(stringResource(R.string.file_size) + ": " + formatSize(apk.fileSize))
                Spacer(Modifier.height(16.dp))
                OutlinedButton(onClick = { launchApkInstall(context, file) }) {
                    Text(stringResource(R.string.apk_install))
                }
                Text(
                    text = stringResource(R.string.apk_install_hint),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.height(16.dp))
                Text(
                    text = stringResource(R.string.apk_permissions),
                    style = MaterialTheme.typography.titleMedium
                )
            }
            if (apk.permissions.isEmpty()) {
                item {
                    Text(
                        text = stringResource(R.string.apk_no_permissions),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            } else {
                items(apk.permissions) { permission ->
                    Text(
                        text = permission,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(vertical = 2.dp)
                    )
                }
            }
            if (dexEntries.isNotEmpty()) {
                item {
                    Spacer(Modifier.height(16.dp))
                    Text(
                        text = stringResource(R.string.dex_files),
                        style = MaterialTheme.typography.titleMedium
                    )
                }
                items(dexEntries) { entryName ->
                    Text(
                        text = entryName,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                onOpenDex(
                                    ViewerTarget.Dex(
                                        DexSource.ZipEntry(file, entryName)
                                    )
                                )
                            }
                            .padding(vertical = 8.dp)
                    )
                }
            }
            if (hasArsc) {
                item {
                    Spacer(Modifier.height(16.dp))
                    Text(
                        text = stringResource(R.string.arsc_resources),
                        style = MaterialTheme.typography.titleMedium
                    )
                }
                item {
                    Text(
                        text = "resources.arsc",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onOpenArsc(ViewerTarget.Arsc(file)) }
                            .padding(vertical = 8.dp)
                    )
                }
            }
            if (hasManifest) {
                item {
                    Spacer(Modifier.height(16.dp))
                    Text(
                        text = stringResource(R.string.manifest_title),
                        style = MaterialTheme.typography.titleMedium
                    )
                }
                item {
                    Text(
                        text = "AndroidManifest.xml",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onOpenManifest(ViewerTarget.Manifest(file)) }
                            .padding(vertical = 8.dp)
                    )
                }
            }
            if (showRepack) {
                item {
                    Spacer(Modifier.height(16.dp))
                    Text(
                        text = stringResource(R.string.repack_title),
                        style = MaterialTheme.typography.titleMedium
                    )
                }
                item {
                    Text(
                        text = stringResource(R.string.repack_entry_hint),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(top = 4.dp, bottom = 8.dp)
                    )
                    OutlinedButton(onClick = { onOpenRepack(ViewerTarget.Repack(file)) }) {
                        Text(stringResource(R.string.repack_title))
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ZipViewer(
    file: File,
    onBack: () -> Unit,
    onOpenDex: (ViewerTarget.Dex) -> Unit
) {
    val entries by produceState<List<ZipEntryInfo>>(initialValue = emptyList(), key1 = file) {
        value = withContext(Dispatchers.IO) {
            try {
                listZipEntries(file)
            } catch (_: Exception) {
                emptyList()
            }
        }
    }
    var openEntry by remember { mutableStateOf<ZipEntryInfo?>(null) }
    var entryText by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(openEntry) {
        val entry = openEntry
        entryText = null
        // Only try to read it as text when the name looks like text;
        // binary entries would only show mojibake.
        if (entry != null && !entry.isDirectory &&
            fileTypeOf(File(entry.name)) == FileType.TEXT
        ) {
            entryText = withContext(Dispatchers.IO) {
                try {
                    readZipTextEntry(file, entry.name)
                } catch (_: Exception) {
                    null
                }
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(file.name) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, stringResource(R.string.back_history))
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            item {
                Text(
                    text = stringResource(R.string.zip_entries, entries.size),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(16.dp)
                )
            }
            items(entries, key = { it.name }) { entry ->
                Column(
                    Modifier
                        .fillMaxWidth()
                        .clickable {
                            if (entry.name.lowercase().endsWith(".dex")) {
                                onOpenDex(
                                    ViewerTarget.Dex(
                                        DexSource.ZipEntry(file, entry.name)
                                    )
                                )
                            } else {
                                openEntry = entry
                            }
                        }
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                ) {
                    Text(
                        text = entry.name,
                        style = MaterialTheme.typography.bodyLarge,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Text(
                        text = formatSize(entry.size),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }

    if (openEntry != null) {
        val entry = openEntry!!
        AlertDialog(
            onDismissRequest = { openEntry = null },
            title = { Text(entry.name) },
            text = {
                val scroll = rememberScrollState()
                Column(Modifier.verticalScroll(scroll)) {
                    Text(stringResource(R.string.file_size) + ": " + formatSize(entry.size))
                    val content = entryText
                    if (content != null) {
                        Spacer(Modifier.height(8.dp))
                        Text(content, style = MaterialTheme.typography.bodySmall)
                    } else if (!entry.isDirectory) {
                        Spacer(Modifier.height(8.dp))
                        Text(stringResource(R.string.zip_entry_text))
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { openEntry = null }) {
                    Text(stringResource(R.string.confirm))
                }
            }
        )
    }
}

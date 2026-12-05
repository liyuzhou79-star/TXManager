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
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.util.zip.ZipFile

private const val PAGE_SIZE = 100
private const val SEARCH_LIMIT = 200

private sealed interface ManifestLoadState {
    data object Loading : ManifestLoadState
    data class Ready(val manifest: ManifestFile) : ManifestLoadState
    data object Failed : ManifestLoadState
}

/** Pull AndroidManifest.xml out of the APK into the cache and open it. */
private fun resolveManifestFile(context: Context, apkFile: File): File {
    val dir = File(context.cacheDir, "manifest-view").apply { mkdirs() }
    val out = File(dir, "AndroidManifest.xml")
    ZipFile(apkFile).use { zip ->
        val entry = zip.getEntry("AndroidManifest.xml")
            ?: throw ManifestParseException("AndroidManifest.xml not found in archive")
        zip.getInputStream(entry).use { input ->
            out.outputStream().use { output -> input.copyTo(output) }
        }
    }
    return out
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ManifestViewer(apkFile: File, onBack: () -> Unit) {
    val context = LocalContext.current
    val loadState by produceState<ManifestLoadState>(
        initialValue = ManifestLoadState.Loading,
        key1 = apkFile
    ) {
        value = withContext(Dispatchers.IO) {
            try {
                val file = resolveManifestFile(context, apkFile)
                ManifestLoadState.Ready(ManifestFile.open(file))
            } catch (_: Exception) {
                ManifestLoadState.Failed
            }
        }
    }
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.manifest_title)) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, stringResource(R.string.back_history))
                    }
                }
            )
        }
    ) { padding ->
        when (val state = loadState) {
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
                manifest = state.manifest,
                modifier = Modifier.padding(padding)
            )
        }
    }
}

@Composable
private fun ManifestContent(manifest: ManifestFile, modifier: Modifier = Modifier) {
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
                for ((label, value) in basicRows) {
                    item {
                        ManifestBasicRow(label = label, value = value)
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
                    items(data.permissions, key = { it }) { permission ->
                        Text(
                            text = permission,
                            style = MaterialTheme.typography.bodySmall,
                            modifier = Modifier.padding(
                                start = 16.dp, end = 16.dp, top = 2.dp, bottom = 2.dp
                            )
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
                        shownCounts = shownCounts
                    )
                }
            }
        } else {
            val results = searchResults
            LazyColumn(Modifier.fillMaxSize()) {
                items(results.size, key = { it }) { index ->
                    ManifestSearchRowView(row = results[index])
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

/** The basic-info rows to show, as (label resource, value) pairs.
 *  Only fields that actually have a value are shown. Plain function
 *  on purpose: it is called from inside a LazyColumn content block,
 *  which is not a composable context, so it must not call
 *  stringResource itself. */
private fun manifestBasicRows(
    basic: ManifestBasic,
    debuggableText: String?
): List<Pair<Int, String>> {
    val rows = ArrayList<Pair<Int, String>>()
    if (basic.packageName.isNotEmpty()) {
        rows.add(R.string.apk_package to basic.packageName)
    }
    if (basic.versionName.isNotEmpty() || basic.versionCode != 0) {
        val version = if (basic.versionName.isNotEmpty()) {
            basic.versionName + " (" + basic.versionCode + ")"
        } else {
            basic.versionCode.toString()
        }
        rows.add(R.string.apk_version to version)
    }
    basic.minSdkVersion?.let { rows.add(R.string.manifest_min_sdk to it.toString()) }
    basic.targetSdkVersion?.let { rows.add(R.string.manifest_target_sdk to it.toString()) }
    basic.compileSdkVersion?.let { rows.add(R.string.manifest_compile_sdk to it) }
    basic.appLabel?.let { rows.add(R.string.apk_label to it) }
    debuggableText?.let { rows.add(R.string.manifest_debuggable to it) }
    return rows
}

@Composable
private fun ManifestBasicRow(label: Int, value: String) {
    Row(
        Modifier
            .fillMaxWidth()
            .padding(start = 16.dp, end = 16.dp, top = 4.dp, bottom = 4.dp)
    ) {
        Text(
            text = stringResource(label),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(end = 8.dp)
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium
        )
    }
}

@Composable
private fun ManifestGroupRow(
    manifest: ManifestFile,
    group: ManifestGroup,
    expandedGroups: MutableMap<String, Boolean>,
    shownCounts: MutableMap<String, Int>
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
            ManifestComponentRow(component = component)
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
private fun ManifestComponentRow(component: ManifestComponent) {
    Row(
        Modifier
            .fillMaxWidth()
            .padding(start = 32.dp, end = 16.dp, top = 8.dp, bottom = 8.dp),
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
private fun ManifestSearchRowView(row: ManifestSearchRow) {
    Column(
        Modifier
            .fillMaxWidth()
            .padding(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 8.dp)
    ) {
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

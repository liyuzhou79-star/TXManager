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
import androidx.compose.foundation.layout.size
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
private const val METHOD_LIMIT = 200

private sealed interface DexLoadState {
    data object Loading : DexLoadState
    data class Ready(val dex: DexFile) : DexLoadState
    data object Failed : DexLoadState
}

private sealed interface DexRow {
    fun key(): String
    data class PackageHeader(val pkg: DexPackage) : DexRow {
        override fun key() = "pkg:${pkg.name}"
    }
    data class ClassRow(val descriptor: String) : DexRow {
        override fun key() = "cls:$descriptor"
    }
    data class LoadMore(val pkg: DexPackage) : DexRow {
        override fun key() = "more:${pkg.name}"
    }
}

/** "Lcom/example/Foo$Bar;" -> "Foo$Bar". */
private fun shortClassName(descriptor: String): String {
    val body = descriptor.removePrefix("L").removeSuffix(";")
    return body.substringAfterLast('/')
}

/** Turn a dex source into a real file: a zip entry is extracted to the cache first. */
private fun resolveDexFile(context: Context, source: DexSource): File {
    return when (source) {
        is DexSource.File -> source.file
        is DexSource.ZipEntry -> {
            val dir = File(context.cacheDir, "dex-view").apply { mkdirs() }
            val out = File(dir, source.entryName.substringAfterLast('/'))
            ZipFile(source.zipFile).use { zip ->
                val entry = zip.getEntry(source.entryName)
                    ?: throw DexParseException("dex entry not found in archive")
                zip.getInputStream(entry).use { input ->
                    out.outputStream().use { output -> input.copyTo(output) }
                }
            }
            out
        }
    }
}

private fun buildRows(
    dex: DexFile,
    packages: List<DexPackage>,
    expanded: Map<String, Boolean>,
    shownCounts: Map<String, Int>
): List<DexRow> {
    val rows = ArrayList<DexRow>()
    for (pkg in packages) {
        rows.add(DexRow.PackageHeader(pkg))
        if (expanded[pkg.name] == true) {
            val shown = shownCounts[pkg.name] ?: PAGE_SIZE
            for (descriptor in dex.classesInPackage(pkg, 0, shown)) {
                rows.add(DexRow.ClassRow(descriptor))
            }
            if (pkg.classes.size > shown) rows.add(DexRow.LoadMore(pkg))
        }
    }
    return rows
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DexViewer(source: DexSource, onBack: () -> Unit) {
    val context = LocalContext.current
    val title = when (source) {
        is DexSource.File -> source.file.name
        is DexSource.ZipEntry -> source.entryName.substringAfterLast('/')
    }
    val loadState by produceState<DexLoadState>(
        initialValue = DexLoadState.Loading,
        key1 = source
    ) {
        var opened: DexFile? = null
        value = withContext(Dispatchers.IO) {
            try {
                val file = resolveDexFile(context, source)
                opened = DexFile.open(file)
                DexLoadState.Ready(opened!!)
            } catch (_: Exception) {
                DexLoadState.Failed
            }
        }
        awaitDispose { opened?.close() }
    }
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(title) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, stringResource(R.string.back_history))
                    }
                }
            )
        }
    ) { padding ->
        when (val state = loadState) {
            DexLoadState.Loading -> Box(
                Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
            DexLoadState.Failed -> Box(
                Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = stringResource(R.string.dex_parse_failed),
                    style = MaterialTheme.typography.bodyLarge
                )
            }
            is DexLoadState.Ready -> {
                var smaliMethod by remember { mutableStateOf<DexMethodEntry?>(null) }
                val method = smaliMethod
                if (method != null) {
                    SmaliViewer(
                        dex = state.dex,
                        method = method,
                        onBack = { smaliMethod = null }
                    )
                } else {
                    DexClassList(
                        dex = state.dex,
                        modifier = Modifier.padding(padding),
                        onOpenSmali = { smaliMethod = it }
                    )
                }
            }
        }
    }
}

@Composable
private fun DexClassList(
    dex: DexFile,
    modifier: Modifier = Modifier,
    onOpenSmali: (DexMethodEntry) -> Unit
) {
    var query by remember { mutableStateOf("") }
    var expandedClass by remember { mutableStateOf<String?>(null) }
    val expandedPackages = remember { mutableStateMapOf<String, Boolean>() }
    val shownCounts = remember { mutableStateMapOf<String, Int>() }
    val packages = remember(dex) { dex.packages() }
    // Hoisted out of the branch below on purpose: a remember call must
    // run in the same order on every recomposition, and the search
    // branch comes and goes as the query is typed or cleared.
    val searchResults = remember(query, dex) {
        if (query.isBlank()) emptyList()
        else dex.searchClasses(query.trim(), SEARCH_LIMIT)
    }
    Column(modifier.fillMaxSize()) {
        OutlinedTextField(
            value = query,
            onValueChange = {
                query = it
                expandedClass = null
            },
            label = { Text(stringResource(R.string.dex_search_hint)) },
            leadingIcon = { Icon(Icons.Filled.Search, null) },
            singleLine = true,
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 4.dp)
        )
        Text(
            text = stringResource(R.string.dex_classes_methods, dex.classCount, dex.methodCount),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
        )
        if (dex.classCount == 0) {
            Box(
                Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = stringResource(R.string.dex_empty),
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        } else if (query.isBlank()) {
            val rows = buildRows(dex, packages, expandedPackages, shownCounts)
            LazyColumn(Modifier.fillMaxSize()) {
                items(rows, key = { it.key() }) { row ->
                    when (row) {
                        is DexRow.PackageHeader -> {
                            val pkg = row.pkg
                            val expanded = expandedPackages[pkg.name] == true
                            Row(
                                Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        expandedPackages[pkg.name] = !expanded
                                    }
                                    .padding(horizontal = 16.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    if (expanded) Icons.Filled.KeyboardArrowDown
                                    else Icons.Filled.KeyboardArrowRight,
                                    null
                                )
                                Text(
                                    text = if (pkg.name.isEmpty()) {
                                        stringResource(R.string.dex_package_default)
                                    } else {
                                        pkg.name
                                    },
                                    style = MaterialTheme.typography.titleMedium,
                                    modifier = Modifier.padding(start = 4.dp)
                                )
                                Spacer(Modifier.weight(1f))
                                Text(
                                    text = stringResource(
                                        R.string.dex_class_count,
                                        pkg.classes.size
                                    ),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        is DexRow.ClassRow -> ClassRow(
                            descriptor = row.descriptor,
                            dex = dex,
                            expanded = expandedClass == row.descriptor,
                            onToggle = {
                                expandedClass =
                                    if (expandedClass == row.descriptor) null else row.descriptor
                            },
                            onOpenSmali = onOpenSmali
                        )
                        is DexRow.LoadMore -> {
                            val pkg = row.pkg
                            Box(
                                Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        shownCounts[pkg.name] =
                                            (shownCounts[pkg.name] ?: PAGE_SIZE) + PAGE_SIZE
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
        } else {
            val results = searchResults
            LazyColumn(Modifier.fillMaxSize()) {
                items(results, key = { it }) { descriptor ->
                    ClassRow(
                        descriptor = descriptor,
                        dex = dex,
                        expanded = expandedClass == descriptor,
                        onToggle = {
                            expandedClass =
                                if (expandedClass == descriptor) null else descriptor
                        },
                        onOpenSmali = onOpenSmali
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

@Composable
private fun ClassRow(
    descriptor: String,
    dex: DexFile,
    expanded: Boolean,
    onToggle: () -> Unit,
    onOpenSmali: (DexMethodEntry) -> Unit
) {
    val shortName = remember(descriptor) { shortClassName(descriptor) }
    var expandedField by remember { mutableStateOf<Int?>(null) }
    val detail by produceState<DexClassDetail?>(
        initialValue = null,
        key1 = descriptor,
        key2 = expanded
    ) {
        value = if (!expanded) {
            null
        } else {
            withContext(Dispatchers.IO) {
                runCatching {
                    DexClassDetail(
                        fields = dex.fieldsOfClass(descriptor),
                        methods = dex.methodsWithCode(descriptor)
                    )
                }.getOrNull()
            }
        }
    }
    Column(
        Modifier
            .fillMaxWidth()
            .clickable { onToggle() }
            .padding(start = 32.dp, end = 16.dp, top = 8.dp, bottom = 8.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                if (expanded) Icons.Filled.KeyboardArrowDown
                else Icons.Filled.KeyboardArrowRight,
                null,
                modifier = Modifier.size(20.dp)
            )
            Text(
                text = shortName,
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.padding(start = 4.dp)
            )
        }
        if (expanded) {
            val loaded = detail
            if (loaded == null) {
                CircularProgressIndicator(
                    Modifier
                        .padding(start = 40.dp, top = 8.dp)
                        .size(20.dp)
                )
            } else {
                val fields = loaded.fields
                if (fields.isNotEmpty()) {
                    Text(
                        text = stringResource(R.string.dex_fields_title, fields.size),
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(start = 40.dp, top = 8.dp)
                    )
                    for ((index, field) in fields.withIndex()) {
                        val open = expandedField == index
                        Column(
                            Modifier
                                .fillMaxWidth()
                                .clickable { expandedField = if (open) null else index }
                                .padding(start = 40.dp, top = 2.dp, bottom = 2.dp)
                        ) {
                            Text(
                                text = field.render(),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            if (open) {
                                Text(
                                    text = stringResource(
                                        R.string.dex_field_descriptor,
                                        field.descriptor
                                    ),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.padding(start = 8.dp, top = 2.dp)
                                )
                                Text(
                                    text = stringResource(R.string.dex_field_annotations_pending),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.padding(start = 8.dp)
                                )
                            }
                        }
                    }
                }
                val list = loaded.methods
                Text(
                    text = stringResource(R.string.dex_methods_title, list.size),
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(start = 40.dp, top = 8.dp)
                )
                if (list.isEmpty()) {
                    Text(
                        text = stringResource(R.string.dex_no_methods),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(start = 40.dp, top = 4.dp)
                    )
                } else {
                    for (method in list.take(METHOD_LIMIT)) {
                        val hasCode = method.codeOff != 0L
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable(enabled = hasCode) { onOpenSmali(method) }
                                .padding(start = 40.dp, top = 2.dp, bottom = 2.dp)
                        ) {
                            Text(
                                text = method.sig.render(),
                                style = MaterialTheme.typography.bodySmall,
                                color = if (hasCode) {
                                    MaterialTheme.colorScheme.onSurface
                                } else {
                                    MaterialTheme.colorScheme.onSurfaceVariant
                                },
                                modifier = Modifier.weight(1f)
                            )
                            if (!hasCode) {
                                Text(
                                    text = stringResource(R.string.smali_no_code),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.padding(start = 8.dp)
                                )
                            }
                        }
                    }
                    if (list.size > METHOD_LIMIT) {
                        Text(
                            text = stringResource(R.string.dex_too_many),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(start = 40.dp, top = 4.dp)
                        )
                    }
                }
            }
        }
    }
}

/** One class's fields and methods, loaded together when it expands. */
private data class DexClassDetail(
    val fields: List<DexFieldEntry>,
    val methods: List<DexMethodEntry>
)

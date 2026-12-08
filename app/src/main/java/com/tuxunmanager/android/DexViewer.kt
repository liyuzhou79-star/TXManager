@file:OptIn(ExperimentalFoundationApi::class)

package com.tuxunmanager.android

import android.content.Context
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Restore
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
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import java.util.zip.ZipFile

private const val PAGE_SIZE = 100
private const val SEARCH_LIMIT = 200
private const val METHOD_LIMIT = 200

/** The jump highlight yellow, the same one the smali page uses
 *  for a search match / jumped-to instruction (v0.1.52). */
private val dexJumpYellow = Color(0xFFFFF9C4)

private sealed interface DexLoadState {
    data object Loading : DexLoadState
    data class Ready(
        val dex: DexFile,
        val file: File,
        val editable: Boolean,
        val entryName: String?,
        val hasBackup: Boolean,
        // v0.1.47: manifest components (as type descriptors)
        // that must not be deleted, and how many dex files the
        // APK holds (a multi-dex note is shown when it is more
        // than 1 — the ref counts cover only this dex).
        val protectedDescriptors: Set<String> = emptySet(),
        val dexCount: Int = 1
    ) : DexLoadState
    data object Failed : DexLoadState
}

/** One expanded class's detail: Loading is distinct from Failed, so
 *  a failed load shows an error instead of spinning forever. */
private sealed interface DexDetailState {
    data object Loading : DexDetailState
    data class Ready(val detail: DexClassDetail) : DexDetailState
    data object Failed : DexDetailState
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

/** Whether a zip is an APK (it holds AndroidManifest.xml). Only a
 *  dex from an APK can be edited: a standalone .dex file and a dex
 *  inside a plain zip are view-only. */
private fun isApkZip(zipFile: File): Boolean {
    return try {
        ZipFile(zipFile).use { zip ->
            zip.getEntry("AndroidManifest.xml") != null
        }
    } catch (_: Exception) {
        false
    }
}

/** Manifest components as type descriptors (v0.1.47): the classes
 *  a dex delete must refuse. Empty when the manifest cannot be
 *  read (a missing or broken manifest protects nothing — the
 *  delete dialog then treats every class as deletable). */
private fun loadManifestProtection(zipFile: File): Set<String> {
    return try {
        ZipFile(zipFile).use { zip ->
            val entry = zip.getEntry("AndroidManifest.xml") ?: return emptySet()
            val bytes = zip.getInputStream(entry).readBytes()
            val manifest = ManifestFile.parse(bytes)
            val pkg = manifest.data.basic.packageName
            manifest.groups().flatMap { group ->
                group.components.map { dexManifestDescriptor(pkg, it.name) }
            }.toSet()
        }
    } catch (_: Exception) {
        emptySet()
    }
}

/** How many classes*.dex entries the archive holds (v0.1.47):
 *  more than one means the ref counts cover only this dex. */
private fun countDexEntries(zipFile: File): Int {
    return try {
        ZipFile(zipFile).use { zip ->
            var count = 0
            val entries = zip.entries()
            while (entries.hasMoreElements()) {
                val name = entries.nextElement().name
                if (name.matches(Regex("^classes\\d*\\.dex$"))) count++
            }
            maxOf(count, 1)
        }
    } catch (_: Exception) {
        1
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

@Composable
fun DexViewer(source: DexSource, onBack: () -> Unit) {
    val context = LocalContext.current
    val title = when (source) {
        is DexSource.File -> source.file.name
        is DexSource.ZipEntry -> source.entryName.substringAfterLast('/')
    }
    // Bumped after a save or a restore so the list re-opens the file
    // and shows the new values.
    var reloadToken by remember { mutableStateOf(0) }
    var editStringIndex by remember { mutableStateOf<Int?>(null) }
    var renameTarget by remember { mutableStateOf<DexRenameTarget?>(null) }
    var signatureTarget by remember { mutableStateOf<DexSignatureTarget?>(null) }
    var showRestore by remember { mutableStateOf(false) }
    // v0.1.44: true while a dead-proto cleanup is running.
    var cleaning by remember { mutableStateOf(false) }
    // v0.1.109: true while a class / method / field delete is
    // running (named deleteBusy, not deleting: the delete
    // dialog target below is a local val called deleting and
    // would shadow it).
    var deleteBusy by remember { mutableStateOf(false) }
    // v0.1.109: true while a backup restore is running.
    var restoreBusy by remember { mutableStateOf(false) }
    // v0.1.47: the delete dialog target (null = no dialog), and
    // the expanded class — hoisted from DexClassList so a class
    // delete can collapse it.
    var deleteTarget by remember { mutableStateOf<DexDeleteTarget?>(null) }
    // v0.1.48: the refs page target (null = no refs page).
    var refsTarget by remember { mutableStateOf<DexRefsTarget?>(null) }
    // v0.1.52: the dex-viewer landing spot of a refs-page jump
    // (null = no jump in progress).
    var jumpTarget by remember { mutableStateOf<DexJumpTarget?>(null) }
    var expandedClass by remember { mutableStateOf<String?>(null) }
    // Batch string edit (v0.1.71): pool indices of the selected
    // strings, and the items open on the batch page (null = the
    // page is closed).
    var selectedStrings by remember { mutableStateOf<Set<Int>>(emptySet()) }
    var batchDexItems by remember { mutableStateOf<List<DexBatchEdit>?>(null) }
    var notice by remember { mutableStateOf<Int?>(null) }
    var snack by remember { mutableStateOf<MtSnack?>(null) }
    val noticeScope = rememberCoroutineScope()
    LaunchedEffect(snack) {
        val current = snack ?: return@LaunchedEffect
        delay(current.durationMs)
        snack = null
    }
    val loadState by produceState<DexLoadState>(
        initialValue = DexLoadState.Loading,
        key1 = source,
        key2 = reloadToken
    ) {
        var opened: DexFile? = null
        value = withContext(Dispatchers.IO) {
            try {
                // A dex from an APK is edited through its working
                // copy (v0.1.39): resolveDexFile re-extracts the
                // entry on every open and would wipe edits.
                val editable = source is DexSource.ZipEntry && isApkZip(source.zipFile)
                val file = if (editable) {
                    resolveDexWorkingCopy(context.cacheDir, source.zipFile, source.entryName)
                } else {
                    resolveDexFile(context, source)
                }
                opened = DexFile.open(file)
                // v0.1.47: manifest components are protected from
                // deletion; a multi-dex APK counts its dex files
                // (the ref counts cover only this dex). Both read
                // from the original archive, never the working copy.
                val protected = if (source is DexSource.ZipEntry && isApkZip(source.zipFile)) {
                    loadManifestProtection(source.zipFile)
                } else {
                    emptySet()
                }
                val dexCount = if (source is DexSource.ZipEntry) {
                    countDexEntries(source.zipFile)
                } else {
                    1
                }
                DexLoadState.Ready(
                    opened!!,
                    file,
                    editable,
                    if (source is DexSource.ZipEntry) source.entryName else null,
                    if (editable) dexBackupFile(file).exists() else false,
                    protected,
                    dexCount
                )
            } catch (_: Exception) {
                DexLoadState.Failed
            }
        }
        awaitDispose { opened?.close() }
    }
    val state = loadState
    val editing = editStringIndex
    if (editing != null && state is DexLoadState.Ready) {
        DexStringEditScreen(
            dexFile = state.file,
            entryName = state.entryName ?: "",
            stringIndex = editing,
            originalValue = state.dex.stringAt(editing),
            onBack = { editStringIndex = null },
            onSaved = {
                editStringIndex = null
                reloadToken += 1
                // v0.1.102: a string edit rewrites the pool
                // (reorder), so pool indices may have moved —
                // drop the batch selection instead of letting it
                // point at other strings.
                selectedStrings = emptySet()
                notice = R.string.saved
            }
        )
        return
    }
    val renaming = renameTarget
    if (renaming != null && state is DexLoadState.Ready) {
        DexRenameScreen(
            dexFile = state.file,
            entryName = state.entryName ?: "",
            target = renaming,
            onBack = { renameTarget = null },
            onSaved = {
                renameTarget = null
                reloadToken += 1
                // v0.1.102: a rename rewrites the pool (reorder),
                // so pool indices may have moved — drop the batch
                // selection instead of letting it point at other
                // strings.
                selectedStrings = emptySet()
                notice = R.string.saved
            }
        )
        return
    }
    val signing = signatureTarget
    if (signing != null && state is DexLoadState.Ready) {
        DexSignatureScreen(
            dexFile = state.file,
            entryName = state.entryName ?: "",
            target = signing,
            onBack = { signatureTarget = null },
            onSaved = {
                signatureTarget = null
                reloadToken += 1
                // v0.1.102: a signature edit inserts new types /
                // strings (sorted insert), so pool indices may
                // have moved — drop the batch selection instead
                // of letting it point at other strings.
                selectedStrings = emptySet()
                notice = R.string.saved
            }
        )
        return
    }
    val batchDex = batchDexItems
    if (batchDex != null && state is DexLoadState.Ready) {
        DexBatchEditScreen(
            dexFile = state.file,
            entryName = state.entryName ?: "",
            items = batchDex,
            onBack = { batchDexItems = null },
            onSaved = {
                batchDexItems = null
                selectedStrings = emptySet()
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
        when (val current = state) {
            DexLoadState.Loading -> {
                MtTopBarOneLine(title = title, onBack = onBack)
                MtSquareProgress(null, Modifier.padding(top = 8.dp))
            }
            DexLoadState.Failed -> {
                MtTopBarOneLine(title = title, onBack = onBack)
                Box(
                    Modifier
                        .fillMaxSize()
                        .padding(12.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = stringResource(R.string.dex_parse_failed),
                        fontSize = 14.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            is DexLoadState.Ready -> {
                var smaliMethod by remember { mutableStateOf<DexMethodEntry?>(null) }
                // v0.1.48: the instruction pc a refs jump highlights
                // (-1 = open at the top, as before).
                var smaliHighlightPc by remember { mutableStateOf(-1) }
                var smaliAnnotations by remember {
                    mutableStateOf<List<DexAnnotation>>(emptyList())
                }
                var smaliParamAnnotations by remember {
                    mutableStateOf<Map<Int, List<DexAnnotation>>>(emptyMap())
                }
                val method = smaliMethod
                val refs = refsTarget
                // v0.1.90: system back from the smali page steps back
                // to the method list, and from the refs page back to
                // the class list — the same as the top-bar arrow.
                // (Smali opened from a refs row keeps refsTarget set,
                // so going back lands on the refs page, not the list.)
                BackHandler(enabled = method != null || refs != null) {
                    if (method != null) {
                        smaliMethod = null
                        smaliHighlightPc = -1
                    } else {
                        refsTarget = null
                    }
                }
                if (method != null) {
                    SmaliViewer(
                        dex = current.dex,
                        method = method,
                        annotations = smaliAnnotations,
                        paramAnnotations = smaliParamAnnotations,
                        highlightPc = smaliHighlightPc,
                        onBack = {
                            smaliMethod = null
                            smaliHighlightPc = -1
                        }
                    )
                } else if (refs != null) {
                    // v0.1.48: the refs page. A smali jump from a
                    // row opens SmaliViewer above; going back
                    // returns here (refsTarget is still set).
                    DexRefsScreen(
                        dex = current.dex,
                        dexFile = current.file,
                        target = refs,
                        dexCount = current.dexCount,
                        onBack = { refsTarget = null },
                        onOpenSmali = { entry, pc ->
                            smaliMethod = entry
                            smaliHighlightPc = pc
                        },
                        // v0.1.52: an annotation row jumps back to
                        // the dex viewer — the refs page closes and
                        // the jump target lands the class list.
                        onOpenDex = { target ->
                            refsTarget = null
                            jumpTarget = target
                        }
                    )
                } else {
                    // v0.1.109: leaving mid-write cancels the
                    // scope and strands the reload / snackbar —
                    // and the write itself keeps running in the
                    // background, so coming back can read a torn
                    // file or start a second write on the same
                    // file. Block both exits while any of the
                    // three writes is running (same shape as the
                    // packing guard in RepackScreen). This handler
                    // is only composed on the main list, so it
                    // never interferes with the smali / refs
                    // back above; when it is enabled it outranks
                    // MainActivity's viewer handler, which was
                    // registered first.
                    val busy = cleaning || deleteBusy || restoreBusy
                    BackHandler(enabled = busy) { }
                    MtTopBarTwoLine(
                        title = title,
                        subtitle = stringResource(
                            R.string.dex_classes_methods,
                            current.dex.classCount, current.dex.methodCount
                        ),
                        onBack = { if (!busy) onBack() },
                        actions = {
                            // v0.1.44: clean up dead protos, only
                            // when the dex is editable (from an
                            // APK). v0.1.45: the same button also
                            // cleans up dead types, types first
                            // then protos (the other order would
                            // let a just-orphaned proto parameter
                            // list rescue types that should die).
                            // Runs on the IO thread, then reloads
                            // the list; the Snackbar reports how
                            // many of each were removed.
                            if (current.editable) {
                                IconButton(
                                    onClick = {
                                        cleaning = true
                                        noticeScope.launch(Dispatchers.IO) {
                                            // Record the change for
                                            // the repack change
                                            // list. Recording must
                                            // never fail the cleanup
                                            // itself. Both steps
                                            // record under the same
                                            // key, so the journal
                                            // reader merges them
                                            // into one entry.
                                            fun recordCleanup() {
                                                try {
                                                    recordRepackChange(
                                                        dexChangesFile(current.file),
                                                        RepackChange(
                                                            RepackFile.DEX,
                                                            "${current.entryName ?: ""}:cleanup",
                                                            context.getString(
                                                                R.string.dex_cleanup_title
                                                            ),
                                                            "",
                                                            ""
                                                        )
                                                    )
                                                } catch (_: Exception) {
                                                }
                                            }
                                            // (dead types, dead
                                            // protos); -1 means
                                            // that step failed.
                                            // A backup failure
                                            // fails the whole
                                            // cleanup (null).
                                            val result: Pair<Int, Int>? = try {
                                                // Backup first if
                                                // there is no .bak
                                                // yet (v0.1.39
                                                // rule).
                                                backupDexFile(current.file)
                                                val types = try {
                                                    dexDeleteDeadTypes(current.file)
                                                } catch (_: Exception) {
                                                    -1
                                                }
                                                if (types > 0) recordCleanup()
                                                val protos = try {
                                                    dexDeleteDeadProtos(current.file)
                                                } catch (_: Exception) {
                                                    -1
                                                }
                                                if (protos > 0) recordCleanup()
                                                types to protos
                                            } catch (_: Exception) {
                                                null
                                            }
                                            withContext(Dispatchers.Main) {
                                                cleaning = false
                                                val counts = result
                                                if (counts == null) {
                                                    notice =
                                                        R.string.arsc_edit_failed
                                                } else {
                                                    val (types, protos) = counts
                                                    if (types > 0 || protos > 0) {
                                                        reloadToken += 1
                                                    }
                                                    if (types < 0 || protos < 0) {
                                                        notice =
                                                            R.string.arsc_edit_failed
                                                    } else {
                                                        snack = MtSnack(
                                                            when {
                                                                types > 0 && protos > 0 ->
                                                                    context.getString(
                                                                        R.string.dex_cleanup_both_done,
                                                                        protos, types
                                                                    )
                                                                protos > 0 ->
                                                                    context.getString(
                                                                        R.string.dex_cleanup_done,
                                                                        protos
                                                                    )
                                                                types > 0 ->
                                                                    context.getString(
                                                                        R.string.dex_cleanup_types_done,
                                                                        types
                                                                    )
                                                                else ->
                                                                    context.getString(
                                                                        R.string.dex_cleanup_none
                                                                    )
                                                            }
                                                        )
                                                    }
                                                }
                                            }
                                        }
                                    },
                                    enabled = !busy
                                ) {
                                    Icon(
                                        Icons.Filled.Delete,
                                        stringResource(R.string.dex_cleanup_title),
                                        // v0.1.84: dim while cleaning,
                                        // like EditorBarIcon — a fixed
                                        // white tint stays white when
                                        // the button is disabled, so
                                        // it looked tappable mid-clean.
                                        // v0.1.110: the button is also
                                        // disabled while a delete or
                                        // a restore is running, so the
                                        // dim follows busy, not just
                                        // cleaning.
                                        tint = if (busy) {
                                            Color.White.copy(alpha = 0.38f)
                                        } else {
                                            Color.White
                                        }
                                    )
                                }
                            }
                            if (current.hasBackup) {
                                // v0.1.110: a restore is a write too
                                // — starting a second one while one
                                // is running would race it, so the
                                // button is greyed out while busy
                                // (same 38% dim as the cleanup
                                // button above).
                                IconButton(
                                    onClick = { showRestore = true },
                                    enabled = !busy
                                ) {
                                    Icon(
                                        Icons.Filled.Restore,
                                        stringResource(R.string.dex_edit_restore),
                                        tint = if (busy) {
                                            Color.White.copy(alpha = 0.38f)
                                        } else {
                                            Color.White
                                        }
                                    )
                                }
                            }
                        }
                    )
                    DexClassList(
                        dex = current.dex,
                        // weight(1f) leaves room for the batch bar
                        // below (v0.1.71); without it the list
                        // fills the whole column and the bar is
                        // pushed off-screen.
                        modifier = Modifier.weight(1f),
                        editable = current.editable,
                        // v0.1.110: while a cleanup / delete /
                        // restore write is running, the delete
                        // buttons on the rows are greyed out —
                        // the delete dialog closes on confirm, so
                        // without this the rows could start a
                        // second write on the same file.
                        busy = busy,
                        expandedClass = expandedClass,
                        onExpandClass = { expandedClass = it },
                        onDelete = { deleteTarget = it },
                        onRefs = { refsTarget = it },
                        onEditString = { editStringIndex = it },
                        selectedStrings = selectedStrings,
                        onToggleStringSelect = { index ->
                            selectedStrings = if (index in selectedStrings) {
                                selectedStrings - index
                            } else {
                                selectedStrings + index
                            }
                        },
                        onRename = { renameTarget = it },
                        onSignature = { signatureTarget = it },
                        jumpTarget = jumpTarget,
                        onClearJump = { jumpTarget = null },
                        // v0.1.54: a method search hit sets the
                        // jump target — the list effect below lands
                        // it on the class and the method row.
                        onJump = { jumpTarget = it },
                        onOpenSmali = { entry, annotations, paramAnnotations ->
                            smaliMethod = entry
                            smaliAnnotations = annotations
                            smaliParamAnnotations = paramAnnotations
                        }
                    )
                    // Batch bar (v0.1.71): same shape as the
                    // manifest / arsc pages' bar — plain white, 1dp
                    // divider on top, two plain blue text buttons
                    // on the right.
                    if (selectedStrings.isNotEmpty()) {
                        // Labels for the batch page, read here
                        // (composable context), not inside the click
                        // callback below (that lambda is plain
                        // code). context.getString needs no
                        // composable context at all.
                        val dexLabels = HashMap<Int, String>()
                        for (index in selectedStrings) {
                            dexLabels[index] = context.getString(
                                R.string.dex_string_index, index
                            )
                        }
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
                                        R.string.batch_edit_selected,
                                        selectedStrings.size
                                    ),
                                    fontSize = 14.sp
                                )
                                Spacer(Modifier.weight(1f))
                                // v0.1.112: greyed out while a
                                // cleanup / delete / restore write is
                                // running — the batch page saves back
                                // to the same file.
                                MtTextButton(
                                    stringResource(R.string.batch_edit),
                                    enabled = !busy
                                ) {
                                    val items = dexBatchItems(
                                        current.dex, selectedStrings
                                    ) { index -> dexLabels[index] ?: "" }
                                    if (items.isNotEmpty()) batchDexItems = items
                                }
                                MtTextButton(stringResource(R.string.cancel)) {
                                    selectedStrings = emptySet()
                                }
                            }
                        }
                    }
                    MtSnackbar(snack = snack, onDismiss = { snack = null })
                    // v0.1.47: the delete dialog (class / method /
                    // field). Counting runs on IO inside the dialog;
                    // the actual delete runs here, on IO, following
                    // the cleanup pattern (backup, delete, journal,
                    // reload, snackbar).
                    val deleting = deleteTarget
                    if (deleting != null) {
                        DexDeleteDialog(
                            target = deleting,
                            dexFile = current.file,
                            protectedDescriptors = current.protectedDescriptors,
                            dexCount = current.dexCount,
                            onDismiss = { deleteTarget = null },
                            onConfirm = { target ->
                                deleteTarget = null
                                // v0.1.109: leaving mid-delete
                                // cancels the scope and strands the
                                // reload / snackbar — and the write
                                // itself keeps running in the
                                // background, so coming back can read
                                // a torn file or start a second write
                                // on the same file. The main-list
                                // back guard below watches this flag.
                                deleteBusy = true
                                noticeScope.launch(Dispatchers.IO) {
                                    val ok = try {
                                        backupDexFile(current.file)
                                        val (kind, name, label) = when (target) {
                                            is DexDeleteTarget.Class -> Triple(
                                                "class",
                                                target.descriptor,
                                                context.getString(
                                                    R.string.dex_delete_journal_class,
                                                    target.descriptor
                                                )
                                            )
                                            is DexDeleteTarget.Method -> Triple(
                                                "method",
                                                target.sig,
                                                context.getString(
                                                    R.string.dex_delete_journal_method,
                                                    target.sig
                                                )
                                            )
                                            is DexDeleteTarget.Field -> Triple(
                                                "field",
                                                target.render,
                                                context.getString(
                                                    R.string.dex_delete_journal_field,
                                                    target.render
                                                )
                                            )
                                        }
                                        // The editor re-counts
                                        // refs first and refuses
                                        // (false) when something
                                        // is still in use — the
                                        // file is untouched then,
                                        // so a refusal must show
                                        // the failure snackbar, not
                                        // "deleted".
                                        val deleted = when (target) {
                                            is DexDeleteTarget.Class -> dexDeleteClass(
                                                current.file,
                                                target.descriptor,
                                                current.protectedDescriptors
                                            )
                                            is DexDeleteTarget.Method -> dexDeleteMethod(
                                                current.file,
                                                target.classDescriptor,
                                                target.methodIndex
                                            )
                                            is DexDeleteTarget.Field -> dexDeleteField(
                                                current.file,
                                                target.classDescriptor,
                                                target.fieldIndex
                                            )
                                        }
                                        check(deleted) { "delete refused" }
                                        try {
                                            recordRepackChange(
                                                dexChangesFile(current.file),
                                                RepackChange(
                                                    RepackFile.DEX,
                                                    "${current.entryName ?: ""}:delete-$kind-$name",
                                                    label,
                                                    "",
                                                    ""
                                                )
                                            )
                                        } catch (_: Exception) {
                                        }
                                        true
                                    } catch (_: Exception) {
                                        false
                                    }
                                    withContext(Dispatchers.Main) {
                                        deleteBusy = false
                                        if (ok) {
                                            if (target is DexDeleteTarget.Class) {
                                                expandedClass = null
                                            }
                                            reloadToken += 1
                                            snack = MtSnack(
                                                context.getString(R.string.dex_delete_done)
                                            )
                                        } else {
                                            snack = MtSnack(
                                                context.getString(R.string.dex_delete_failed)
                                            )
                                        }
                                    }
                                }
                            }
                        )
                    }
                }
            }
        }
    }
    if (showRestore && state is DexLoadState.Ready) {
        val ready = state
        MtDialog(
            onDismiss = { showRestore = false },
            title = stringResource(R.string.dex_edit_restore),
            leftButton = {
                MtTextButton(stringResource(R.string.cancel)) { showRestore = false }
            },
            rightButtons = {
                MtTextButton(stringResource(R.string.confirm)) {
                    showRestore = false
                    // v0.1.109: same shape as the delete above —
                    // leaving mid-restore cancels the scope and
                    // strands the reload / notice, while the copy
                    // itself keeps running in the background. The
                    // main-list back guard below watches this flag.
                    restoreBusy = true
                    noticeScope.launch(Dispatchers.IO) {
                        val ok = try {
                            val restored = restoreDexBackup(ready.file)
                            if (restored) {
                                // Restore undoes every edit, so the
                                // change journal for this file goes
                                // too (v0.1.39).
                                clearRepackChanges(dexChangesFile(ready.file))
                            }
                            restored
                        } catch (_: Exception) {
                            false
                        }
                        withContext(Dispatchers.Main) {
                            restoreBusy = false
                            if (ok) {
                                reloadToken += 1
                                selectedStrings = emptySet()
                                notice = R.string.dex_edit_restored
                            } else {
                                notice = R.string.dex_edit_restore_failed
                            }
                        }
                    }
                }
            }
        ) {
            Text(
                text = stringResource(R.string.dex_edit_restore_confirm),
                fontSize = 14.sp
            )
        }
    }
}

@Composable
private fun DexClassList(
    dex: DexFile,
    modifier: Modifier = Modifier,
    editable: Boolean,
    // v0.1.110: true while a cleanup / delete / restore write
    // is running — the delete buttons on the rows are greyed
    // out, so no second write can start on the same file.
    busy: Boolean = false,
    // v0.1.47: hoisted to DexViewer so a class delete can
    // collapse the expanded class.
    expandedClass: String?,
    onExpandClass: (String?) -> Unit,
    onDelete: (DexDeleteTarget) -> Unit,
    onRefs: (DexRefsTarget) -> Unit,
    onEditString: (Int) -> Unit,
    // Batch string edit (v0.1.71): pool indices of the selected
    // strings, and the toggle for one index.
    selectedStrings: Set<Int> = emptySet(),
    onToggleStringSelect: (Int) -> Unit = {},
    onRename: (DexRenameTarget) -> Unit,
    onSignature: (DexSignatureTarget) -> Unit,
    // v0.1.52: the refs-page jump landing spot (null = no jump),
    // and a clear for it when the user taps a class row.
    jumpTarget: DexJumpTarget? = null,
    onClearJump: () -> Unit = {},
    // v0.1.54: a method search hit jumps to its class — the
    // caller owns the jumpTarget state, so this sets it.
    onJump: (DexJumpTarget) -> Unit = {},
    onOpenSmali: (DexMethodEntry, List<DexAnnotation>, Map<Int, List<DexAnnotation>>) -> Unit
) {
    var query by remember { mutableStateOf("") }
    // v0.1.61: dex search history — the last 10 terms, newest
    // first, stored in SharedPreferences (Prefs) as one
    // newline-joined string. Read once when the list enters
    // composition; recordSearch / clearSearchHistory keep the
    // state and the stored copy in step.
    val context = LocalContext.current
    val prefs = remember { Prefs(context) }
    var searchHistory by remember {
        mutableStateOf(decodePaths(prefs.dexSearchHistoryRaw))
    }
    var searchFocused by remember { mutableStateOf(false) }
    // v0.1.62: the strings-group small search box keeps its own
    // history — same encoding and cap as the main search
    // history, a separate key, so the two lists never mix.
    var stringSearchHistory by remember {
        mutableStateOf(decodePaths(prefs.dexStringSearchHistoryRaw))
    }
    var stringSearchFocused by remember { mutableStateOf(false) }
    val expandedPackages = remember { mutableStateMapOf<String, Boolean>() }
    val shownCounts = remember { mutableStateMapOf<String, Int>() }
    var stringsExpanded by remember { mutableStateOf(false) }
    // v0.1.53: the call_site group, below the strings group.
    var callSitesExpanded by remember { mutableStateOf(false) }
    var stringQuery by remember { mutableStateOf("") }
    var shownStringCount by remember { mutableStateOf(PAGE_SIZE) }
    // Any selection puts every string row into select mode
    // (v0.1.71): tapping a row's text toggles it instead of
    // opening its single edit page.
    val anyStringSelected = selectedStrings.isNotEmpty()
    val packages = remember(dex) { dex.packages() }
    // v0.1.59: a "ClassName.member" query scopes the method
    // and field groups to that class (or those classes, when
    // the short name is shared) — parsed once here, so the
    // four search remembers below all see the same answer.
    val qualifiedQuery = remember(query, dex) {
        if (query.isBlank()) null
        else dex.parseQualifiedQuery(query.trim())
    }
    // Hoisted out of the branch below on purpose: a remember call must
    // run in the same order on every recomposition, and the search
    // branch comes and goes as the query is typed or cleared.
    val searchResults = remember(query, dex) {
        if (query.isBlank() || qualifiedQuery != null) emptyList()
        else dex.searchClasses(query.trim(), SEARCH_LIMIT)
    }
    // v0.1.54: the same query also searches method names — the
    // search branch shows both groups, classes first.
    // v0.1.59: a qualified query searches only the named
    // class's methods instead.
    val methodSearchResults = remember(query, dex) {
        if (query.isBlank()) emptyList()
        else {
            val qualified = qualifiedQuery
            if (qualified != null) {
                dex.searchMethodsQualified(
                    qualified.first, qualified.second, SEARCH_LIMIT
                )
            } else {
                dex.searchMethods(query.trim(), SEARCH_LIMIT)
            }
        }
    }
    // v0.1.55: the same query also searches field names — the
    // search branch shows three groups, fields last.
    // v0.1.59: a qualified query searches only the named
    // class's fields instead.
    val fieldSearchResults = remember(query, dex) {
        if (query.isBlank()) emptyList()
        else {
            val qualified = qualifiedQuery
            if (qualified != null) {
                dex.searchFieldsQualified(
                    qualified.first, qualified.second, SEARCH_LIMIT
                )
            } else {
                dex.searchFields(query.trim(), SEARCH_LIMIT)
            }
        }
    }
    // v0.1.58: the same query also searches annotation type
    // names — the search branch shows four groups, annotations
    // last. v0.1.60: a qualified query searches only the
    // named class's annotations instead ("ClassName.Annotation"
    // finds the members of that class carrying an annotation
    // of that type).
    val annotationSearchResults = remember(query, dex) {
        if (query.isBlank()) emptyList()
        else {
            val qualified = qualifiedQuery
            if (qualified != null) {
                dex.searchAnnotationsQualified(
                    qualified.first, qualified.second, SEARCH_LIMIT
                )
            } else {
                dex.searchAnnotations(query.trim(), SEARCH_LIMIT)
            }
        }
    }
    val stringSearchResults = remember(stringQuery, dex) {
        if (stringQuery.isBlank()) emptyList()
        else dex.searchStrings(stringQuery.trim(), SEARCH_LIMIT)
    }
    // v0.1.61: record the current query as a searched term —
    // called on keyboard search and on any search-result tap.
    // Typing alone records nothing, so half-typed words never
    // land in history. Declared here, before the Column below,
    // because a local function must be declared before any
    // lambda that calls it.
    fun recordSearch() {
        val next = addSearchHistory(searchHistory, query)
        if (next != searchHistory) {
            searchHistory = next
            prefs.dexSearchHistoryRaw = encodePaths(next)
        }
    }

    fun clearSearchHistory() {
        searchHistory = emptyList()
        prefs.dexSearchHistoryRaw = ""
    }

    // v0.1.62: the strings-group history — same recording rule
    // as the main search (keyboard search, or a tap on a search
    // result row), its own list and key. And single-row delete
    // for both lists: long-press a row drops just that term.
    // All four are declared here, before the Column below,
    // because a local function must be declared before any
    // lambda that calls it.
    fun recordStringSearch() {
        val next = addSearchHistory(stringSearchHistory, stringQuery)
        if (next != stringSearchHistory) {
            stringSearchHistory = next
            prefs.dexStringSearchHistoryRaw = encodePaths(next)
        }
    }

    fun clearStringSearchHistory() {
        stringSearchHistory = emptyList()
        prefs.dexStringSearchHistoryRaw = ""
    }

    fun removeOneSearchHistory(term: String) {
        val next = removeSearchHistory(searchHistory, term)
        if (next != searchHistory) {
            searchHistory = next
            prefs.dexSearchHistoryRaw = encodePaths(next)
        }
    }

    fun removeOneStringSearchHistory(term: String) {
        val next = removeSearchHistory(stringSearchHistory, term)
        if (next != stringSearchHistory) {
            stringSearchHistory = next
            prefs.dexStringSearchHistoryRaw = encodePaths(next)
        }
    }
    // v0.1.52: the refs-page jump lands here. The refs page
    // replaces this list in composition, so every remember above
    // is fresh when the jump arrives — the effect rebuilds what
    // the landing needs instead of trusting leftover state: no
    // search, the strings group shut, the target class's package
    // open, enough classes shown to include it, the class open.
    // v0.1.53: a call-site jump lands on the call_site group
    // instead — no class to expand, just open that group.
    // v0.1.54: a method-search jump (METHOD) takes the class
    // path below, like a class annotation jump — the class
    // opens and the method row is highlighted by ClassRow.
    // v0.1.102: whether this jump has already landed. The jump
    // target stays set until the user taps the class row, but the
    // scroll must run at most once per jump — without this, typing
    // a query and clearing it (or opening and closing the strings
    // group) recomputes a valid jump row index and the list scrolls
    // itself back to the old landing spot.
    var jumpLanded by remember { mutableStateOf(false) }
    val listState = rememberLazyListState()
    LaunchedEffect(jumpTarget) {
        val target = jumpTarget ?: return@LaunchedEffect
        // v0.1.102: a new jump has not landed yet.
        jumpLanded = false
        query = ""
        stringsExpanded = false
        if (target.kind == DexJumpKind.CALL_SITE) {
            callSitesExpanded = true
            return@LaunchedEffect
        }
        callSitesExpanded = false
        val pkgName = dexPackageOf(target.classDescriptor)
        expandedPackages[pkgName] = true
        val pkg = packages.firstOrNull { it.name == pkgName }
        if (pkg != null) {
            val index = pkg.classes.indexOf(target.classDescriptor)
            if (index >= 0) {
                val shown = shownCounts[pkgName] ?: PAGE_SIZE
                if (shown <= index) shownCounts[pkgName] = index + 1
            }
        }
        onExpandClass(target.classDescriptor)
    }
    // The package rows, hoisted so the scroll effect below can
    // find the target class row in the same list the LazyColumn
    // shows.
    val rows = buildRows(dex, packages, expandedPackages, shownCounts)
    // The landing row's position in the LazyColumn: the strings
    // group header is item 0 and the call_site group header is
    // item 1, the package rows follow (both groups are shut by
    // the jump effect above for a class jump, so no string or
    // call-site rows sit in between — a class row is at pos + 2).
    // A call-site row is at index + 2, with the call_site group
    // open instead. -1 until everything the landing needs is in
    // place — and -1 once the jump has landed (v0.1.102: an old
    // jump must not scroll the list again when the query is
    // cleared or a group is toggled).
    val jumpRowIndex = if (jumpTarget != null && !jumpLanded && query.isBlank() && !stringsExpanded) {
        if (jumpTarget.kind == DexJumpKind.CALL_SITE) {
            if (!callSitesExpanded) {
                -1
            } else {
                val index = jumpTarget.callSiteIndex
                if (index in 0 until dex.callSiteCount) index + 2 else -1
            }
        } else {
            val pos = rows.indexOfFirst {
                it is DexRow.ClassRow && it.descriptor == jumpTarget.classDescriptor
            }
            if (pos < 0) -1 else pos + 2
        }
    } else {
        -1
    }
    LaunchedEffect(jumpRowIndex) {
        if (jumpRowIndex >= 0) {
            listState.scrollToItem(jumpRowIndex)
            // v0.1.102: landed — do not scroll again for this jump.
            jumpLanded = true
        }
    }
    Column(modifier.fillMaxSize()) {
        MtSearchField(
            value = query,
            onValueChange = {
                query = it
                onExpandClass(null)
            },
            hint = stringResource(R.string.dex_search_hint),
            modifier = Modifier.fillMaxWidth()
                .onFocusChanged { searchFocused = it.hasFocus },
            onSearch = { recordSearch() }
        )
        // v0.1.61: search history — only while the search field
        // has focus and the query is empty, so it never covers
        // search results or squeezes the class list.
        if (query.isBlank() && searchFocused) {
            DexSearchHistoryBlock(
                history = searchHistory,
                onPick = {
                    query = it
                    onExpandClass(null)
                    recordSearch()
                },
                onClear = { clearSearchHistory() },
                onDeleteOne = { removeOneSearchHistory(it) }
            )
        }
        if (dex.classCount == 0 && dex.stringCount == 0) {
            Box(
                Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = stringResource(R.string.dex_empty),
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        } else if (query.isBlank()) {
            LazyColumn(state = listState, modifier = Modifier.fillMaxSize()) {
                item {
                    MtGroupHeader(
                        title = stringResource(R.string.dex_strings_title),
                        countText = dex.stringCount.toString(),
                        expanded = stringsExpanded,
                        onClick = { stringsExpanded = !stringsExpanded }
                    )
                }
                if (stringsExpanded) {
                    item {
                        MtSearchField(
                            value = stringQuery,
                            onValueChange = { stringQuery = it },
                            hint = stringResource(R.string.dex_string_search_hint),
                            modifier = Modifier.fillMaxWidth()
                                .onFocusChanged { stringSearchFocused = it.hasFocus },
                            onSearch = { recordStringSearch() }
                        )
                    }
                    // v0.1.62: strings-group search history —
                    // only while the small search field has focus
                    // and its query is empty. No inner scroll
                    // here: the group already lives in the outer
                    // LazyColumn, so the rows lay out flat and
                    // scroll with the page.
                    if (stringQuery.isBlank() && stringSearchFocused) {
                        item {
                            DexSearchHistoryBlock(
                                history = stringSearchHistory,
                                onPick = {
                                    stringQuery = it
                                    recordStringSearch()
                                },
                                onClear = { clearStringSearchHistory() },
                                onDeleteOne = { removeOneStringSearchHistory(it) },
                                scrollable = false
                            )
                        }
                    }
                    if (editable) {
                        item {
                            Text(
                                text = stringResource(R.string.dex_string_batch_hint),
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(
                                    start = 12.dp, end = 12.dp, top = 4.dp, bottom = 4.dp
                                )
                            )
                        }
                    }
                    if (!editable) {
                        item {
                            Text(
                                text = stringResource(R.string.dex_string_read_only),
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(
                                    start = 12.dp, end = 12.dp, top = 4.dp, bottom = 4.dp
                                )
                            )
                        }
                    }
                    if (dex.stringCount == 0) {
                        item {
                            Text(
                                text = stringResource(R.string.dex_string_empty),
                                fontSize = 14.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(12.dp)
                            )
                        }
                    } else if (stringQuery.isBlank()) {
                        val shown = minOf(shownStringCount, dex.stringCount)
                        items((0 until shown).toList(), key = { "str:$it" }) { index ->
                            DexStringRow(
                                dex = dex,
                                index = index,
                                editable = editable,
                                onEdit = onEditString,
                                onRefs = onRefs,
                                selected = index in selectedStrings,
                                selectMode = anyStringSelected,
                                onToggleSelect = { onToggleStringSelect(index) },
                                busy = busy
                            )
                        }
                        if (dex.stringCount > shown) {
                            item {
                                MtLoadMore(
                                    text = stringResource(R.string.dex_load_more),
                                    onClick = { shownStringCount += PAGE_SIZE }
                                )
                            }
                        }
                    } else {
                        val results = stringSearchResults
                        items(results, key = { "str:$it" }) { index ->
                            DexStringRow(
                                dex = dex,
                                index = index,
                                editable = editable,
                                // v0.1.62: a tap on a string
                                // search hit counts as a real
                                // search — record the term first.
                                // A selection toggle is not a
                                // search, so it records nothing
                                // (v0.1.71).
                                onEdit = { recordStringSearch(); onEditString(it) },
                                onRefs = { recordStringSearch(); onRefs(it) },
                                selected = index in selectedStrings,
                                selectMode = anyStringSelected,
                                onToggleSelect = { onToggleStringSelect(index) },
                                busy = busy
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
                // v0.1.53: the call_site group, right below the
                // strings group. A real dex almost never has one
                // (the call_site table is empty unless the dex
                // uses invokedynamic), so the empty state is the
                // normal case, not an error.
                item {
                    MtGroupHeader(
                        title = stringResource(R.string.dex_call_sites_title),
                        countText = dex.callSiteCount.toString(),
                        expanded = callSitesExpanded,
                        onClick = { callSitesExpanded = !callSitesExpanded }
                    )
                }
                if (callSitesExpanded) {
                    if (dex.callSiteCount == 0) {
                        item {
                            Text(
                                text = stringResource(R.string.dex_call_sites_empty),
                                fontSize = 14.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(12.dp)
                            )
                        }
                    } else {
                        items(
                            (0 until dex.callSiteCount).toList(),
                            key = { "cs:$it" }
                        ) { index ->
                            val jump = jumpTarget
                            DexCallSiteRow(
                                dex = dex,
                                index = index,
                                highlighted = jump != null &&
                                    jump.kind == DexJumpKind.CALL_SITE &&
                                    jump.callSiteIndex == index
                            )
                        }
                    }
                }
                items(rows, key = { it.key() }) { row ->
                    when (row) {
                        is DexRow.PackageHeader -> {
                            val pkg = row.pkg
                            val expanded = expandedPackages[pkg.name] == true
                            MtGroupHeader(
                                title = if (pkg.name.isEmpty()) {
                                    stringResource(R.string.dex_package_default)
                                } else {
                                    pkg.name
                                },
                                countText = stringResource(
                                    R.string.dex_class_count,
                                    pkg.classes.size
                                ),
                                expanded = expanded,
                                onClick = {
                                    expandedPackages[pkg.name] = !expanded
                                }
                            )
                        }
                        is DexRow.ClassRow -> ClassRow(
                            descriptor = row.descriptor,
                            dex = dex,
                            expanded = expandedClass == row.descriptor,
                            editable = editable,
                            busy = busy,
                            jumpTarget = jumpTarget?.takeIf {
                                it.classDescriptor == row.descriptor
                            },
                            onToggle = {
                                onClearJump()
                                onExpandClass(
                                    if (expandedClass == row.descriptor) null
                                    else row.descriptor
                                )
                            },
                            onDelete = onDelete,
                            onRefs = onRefs,
                            onRename = onRename,
                            onSignature = onSignature,
                            onOpenSmali = onOpenSmali
                        )
                        is DexRow.LoadMore -> {
                            val pkg = row.pkg
                            MtLoadMore(
                                text = stringResource(R.string.dex_load_more),
                                onClick = {
                                    shownCounts[pkg.name] =
                                        (shownCounts[pkg.name] ?: PAGE_SIZE) + PAGE_SIZE
                                }
                            )
                        }
                    }
                }
            }
        } else {
            // v0.1.54: the same query searches class names and
            // method names, shown as two groups — classes first,
            // methods below. Each group caps at 200 with its own
            // too-many note; only when both are empty does the
            // nothing-found line appear.
            // v0.1.55: the same query also searches field names —
            // a third group below the methods, same rules.
            // v0.1.58: the same query also searches annotation
            // type names — a fourth group below the fields,
            // same rules.
            // v0.1.59: a "ClassName.member" query shows only the
            // method and field groups, scoped to the named
            // class — the class and annotation groups stay
            // empty for it.
            val classResults = searchResults
            val methodResults = methodSearchResults
            val fieldResults = fieldSearchResults
            val annotationResults = annotationSearchResults
            LazyColumn(state = listState, modifier = Modifier.fillMaxSize()) {
                if (classResults.isNotEmpty()) {
                    item {
                        Text(
                            text = stringResource(
                                R.string.dex_search_classes_title,
                                classResults.size
                            ),
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(start = 12.dp, top = 8.dp)
                        )
                    }
                    items(classResults, key = { it }) { descriptor ->
                        ClassRow(
                            descriptor = descriptor,
                            dex = dex,
                            expanded = expandedClass == descriptor,
                            editable = editable,
                            busy = busy,
                            onToggle = {
                                // v0.1.61: tapping a class hit
                                // counts as searching this query.
                                recordSearch()
                                onClearJump()
                                onExpandClass(
                                    if (expandedClass == descriptor) null else descriptor
                                )
                            },
                            onDelete = onDelete,
                            onRefs = onRefs,
                            onRename = onRename,
                            onSignature = onSignature,
                            onOpenSmali = onOpenSmali
                        )
                    }
                    if (classResults.size >= SEARCH_LIMIT) {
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
                if (methodResults.isNotEmpty()) {
                    item {
                        Text(
                            text = stringResource(
                                R.string.dex_methods_title,
                                methodResults.size
                            ),
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(start = 12.dp, top = 8.dp)
                        )
                    }
                    items(
                        methodResults,
                        key = { "${it.classDescriptor}#${it.methodIndex}" }
                    ) { result ->
                        DexMethodSearchRow(
                            dex = dex,
                            result = result,
                            // v0.1.61: tapping a method hit counts
                            // as searching this query.
                            onJump = { recordSearch(); onJump(it) }
                        )
                    }
                    if (methodResults.size >= SEARCH_LIMIT) {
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
                if (fieldResults.isNotEmpty()) {
                    item {
                        Text(
                            text = stringResource(
                                R.string.dex_fields_title,
                                fieldResults.size
                            ),
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(start = 12.dp, top = 8.dp)
                        )
                    }
                    items(
                        fieldResults,
                        key = { "${it.classDescriptor}#${it.fieldIndex}" }
                    ) { result ->
                        DexFieldSearchRow(
                            dex = dex,
                            result = result,
                            // v0.1.61: tapping a field hit counts
                            // as searching this query.
                            onJump = { recordSearch(); onJump(it) }
                        )
                    }
                    if (fieldResults.size >= SEARCH_LIMIT) {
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
                if (annotationResults.isNotEmpty()) {
                    item {
                        Text(
                            text = stringResource(
                                R.string.dex_annotations_title,
                                annotationResults.size
                            ),
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(start = 12.dp, top = 8.dp)
                        )
                    }
                    items(
                        annotationResults,
                        key = {
                            "${it.classDescriptor}#${it.ownerKind}" +
                                "#${it.fieldIndex}#${it.methodIndex}" +
                                "#${it.paramIndex}#${it.annotationType}"
                        }
                    ) { result ->
                        DexAnnotationSearchRow(
                            dex = dex,
                            result = result,
                            // v0.1.61: tapping an annotation hit
                            // counts as searching this query.
                            onJump = { recordSearch(); onJump(it) }
                        )
                    }
                    if (annotationResults.size >= SEARCH_LIMIT) {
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
                if (classResults.isEmpty() && methodResults.isEmpty() &&
                    fieldResults.isEmpty() && annotationResults.isEmpty()
                ) {
                    item {
                        Text(
                            text = stringResource(R.string.search_empty),
                            fontSize = 14.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(12.dp)
                        )
                    }
                }
            }
        }
    }
}

/** One string-pool row: the value in monospace plus the pool index
 *  in small grey text. Long values are cut at 120 chars in the list;
 *  the edit page shows the full value. Rows are only clickable when
 *  the dex is editable (an APK dex); otherwise they are greyed out. */
@Composable
private fun DexStringRow(
    dex: DexFile,
    index: Int,
    editable: Boolean,
    onEdit: (Int) -> Unit,
    onRefs: (DexRefsTarget) -> Unit,
    selected: Boolean = false,
    selectMode: Boolean = false,
    onToggleSelect: (() -> Unit)? = null,
    /** v0.1.112: whether a cleanup / delete / restore write is
     *  running — while it is, the row tap that opens the string
     *  edit page is greyed out. In select mode the tap only
     *  toggles selection (no write), so it stays live. Kept last
     *  so the call sites' positional arguments still bind. */
    busy: Boolean = false
) {
    val value = dex.stringAt(index)
    val display = if (value.length > 120) value.take(120) + "…" else value
    // A toggle records no search history.
    val toggle = onToggleSelect
    Row(
        Modifier
            .fillMaxWidth()
            .padding(start = 24.dp, end = 12.dp, top = 6.dp, bottom = 6.dp)
            // v0.1.84: the click lives on the outer row (padding
            // BEFORE clickable), so the whole row takes taps — the
            // v0.1.64 note here used to claim this, but the
            // clickable only ever sat on the inner column, so the
            // 6dp strips above and below (plus the 24dp start
            // strip with no circle, and the 8dp gap by the
            // circle) stayed dead until now. In select mode the
            // same tap toggles instead. The circle and the
            // "refs" word keep their own inner tap targets: an
            // inner clickable eats the tap first.
            // v0.1.112: a disabled clickable shows no ripple, so
            // a row mid-write looks as dead as it is.
            .clickable(enabled = editable && (!busy || selectMode)) {
                if (selectMode && toggle != null) toggle() else onEdit(index)
            },
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Selection circle (v0.1.71): only on an editable row —
        // a read-only dex has no circle and cannot be selected.
        if (toggle != null && editable) {
            BatchSelectCircle(selected = selected, onToggle = toggle)
            Spacer(Modifier.width(8.dp))
        }
        Column(
            Modifier
                .weight(1f)
        ) {
            Text(
                text = display,
                fontFamily = FontFamily.Monospace,
                fontSize = 13.sp,
                // v0.1.112: dim while a write is running (and the
                // row tap is dead) — in select mode the tap still
                // toggles, so it stays black.
                color = if (editable && !(busy && !selectMode)) {
                    MaterialTheme.colorScheme.onSurface
                } else {
                    MaterialTheme.colorScheme.onSurfaceVariant
                }
            )
            Text(
                text = stringResource(R.string.dex_string_index, index),
                fontSize = 11.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(top = 2.dp)
            )
            // Refs entry (v0.1.50): read-only, offered for any dex,
            // the blue word under the string, like the class / field /
            // method rows.
            Row {
                MtTextButton(
                    text = stringResource(R.string.dex_refs_title),
                    onClick = { onRefs(DexRefsTarget.StringRef(index, value)) }
                )
            }
        }
    }
}

/** One call_site row (v0.1.53): the entry number, then the
 *  decoded encoded array — bootstrap handle, name, proto, and
 *  any extra arguments. Read-only, not tappable; a refs-page
 *  jump highlights the matching row in the same yellow the
 *  annotation jumps use. A corrupt entry shows the unreadable
 *  line instead of taking the whole page down. */
@Composable
private fun DexCallSiteRow(
    dex: DexFile,
    index: Int,
    highlighted: Boolean
) {
    // The array is tiny (a handle, a name, a proto); reading it
    // here is the same cost as DexStringRow reading one string.
    val text = remember(dex, index) {
        runCatching { dex.callSiteAt(index) }.getOrNull()
    }
    Column(
        Modifier
            .fillMaxWidth()
            .background(
                if (highlighted) dexJumpYellow else Color.Transparent
            )
            .padding(start = 24.dp, end = 12.dp, top = 6.dp, bottom = 6.dp)
    ) {
        Text(
            text = "#$index",
            fontFamily = FontFamily.Monospace,
            fontSize = 13.sp,
            color = MaterialTheme.colorScheme.onSurface
        )
        Text(
            text = text ?: stringResource(R.string.dex_call_site_unreadable),
            fontFamily = FontFamily.Monospace,
            fontSize = 12.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(top = 2.dp)
        )
    }
}

/** Search history dropdown (v0.1.61): the last 10 searched
 *  terms, newest first; tap one to search it again, tap the
 *  clear text to drop them all at once. Shown only while the
 *  search field has focus and the query is empty.
 *  v0.1.62: long-press a row deletes just that term
 *  ([onDeleteOne]); [scrollable] is false for the
 *  strings-group copy, which already lives inside the outer
 *  LazyColumn — its rows lay out flat and scroll with the
 *  page instead of nesting a second scroller. */
@Composable
private fun DexSearchHistoryBlock(
    history: List<String>,
    onPick: (String) -> Unit,
    onClear: () -> Unit,
    onDeleteOne: (String) -> Unit,
    scrollable: Boolean = true
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 12.dp, end = 12.dp, top = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = stringResource(R.string.dex_search_history_title),
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.weight(1f)
            )
            if (history.isNotEmpty()) {
                Text(
                    text = stringResource(R.string.history_clear),
                    fontSize = 14.sp,
                    color = MtBlue,
                    modifier = Modifier.clickable { onClear() }
                )
            }
        }
        if (history.isEmpty()) {
            Text(
                text = stringResource(R.string.dex_search_history_empty),
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(12.dp)
            )
        } else if (scrollable) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(max = 240.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                DexSearchHistoryRows(
                    history = history,
                    onPick = onPick,
                    onDeleteOne = onDeleteOne
                )
            }
        } else {
            DexSearchHistoryRows(
                history = history,
                onPick = onPick,
                onDeleteOne = onDeleteOne
            )
        }
    }
}

/** The history rows (v0.1.62): tap a term to search it again,
 *  long-press it to delete just that term. Shared by the main
 *  search history and the strings-group history. */
@Composable
private fun DexSearchHistoryRows(
    history: List<String>,
    onPick: (String) -> Unit,
    onDeleteOne: (String) -> Unit
) {
    history.forEach { term ->
        Text(
            text = term,
            // v0.1.63: one line, cut with an ellipsis — a long
            // pasted term used to wrap and push the rows below
            // down. And the padding goes BEFORE the
            // combinedClickable, so the whole row (not just the
            // text line) takes taps and long-presses: before,
            // the 8dp strips above and below the text were dead
            // zones and a long-press landing there deleted
            // nothing.
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            fontSize = 14.sp,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    start = 12.dp, end = 12.dp,
                    top = 8.dp, bottom = 8.dp
                )
                .combinedClickable(
                    onClick = { onPick(term) },
                    onLongClick = { onDeleteOne(term) }
                )
        )
    }
}

/** One method search hit (v0.1.54): the method signature on top,
 *  the owning class's short name underneath in grey. Tapping it
 *  jumps to that class — the class opens and the method row is
 *  highlighted yellow. The signature comes from methodSigAt, a
 *  table lookup, not a class_data walk, so a full page of hits
 *  stays cheap. */
@Composable
private fun DexMethodSearchRow(
    dex: DexFile,
    result: DexMethodSearchResult,
    onJump: (DexJumpTarget) -> Unit
) {
    val sig = remember(dex, result) { dex.methodSigAt(result.methodIndex) }
    val className = remember(result) { shortClassName(result.classDescriptor) }
    Column(
        Modifier
            .fillMaxWidth()
            // v0.1.64: padding BEFORE clickable, so the whole row
            // jumps on tap — before, the 6dp strips above and
            // below were dead zones.
            .padding(start = 24.dp, end = 12.dp, top = 6.dp, bottom = 6.dp)
            .clickable {
                onJump(
                    DexJumpTarget(
                        result.classDescriptor,
                        DexJumpKind.METHOD,
                        methodIndex = result.methodIndex
                    )
                )
            }
    ) {
        Text(
            text = sig.render(),
            fontFamily = FontFamily.Monospace,
            fontSize = 13.sp,
            color = MaterialTheme.colorScheme.onSurface
        )
        Text(
            text = className,
            fontSize = 11.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(top = 2.dp)
        )
    }
}

/** One field search hit (v0.1.55): the field type and name on
 *  top, the owning class's short name underneath in grey.
 *  Tapping it jumps to that class — the class opens and the
 *  field row is highlighted yellow. The type and name come
 *  from fieldTypeAt / fieldNameAt, table lookups, not a
 *  class_data walk, so a full page of hits stays cheap. */
@Composable
private fun DexFieldSearchRow(
    dex: DexFile,
    result: DexFieldSearchResult,
    onJump: (DexJumpTarget) -> Unit
) {
    val typeAndName = remember(dex, result) {
        "${dex.fieldTypeAt(result.fieldIndex)} ${dex.fieldNameAt(result.fieldIndex)}"
    }
    val className = remember(result) { shortClassName(result.classDescriptor) }
    Column(
        Modifier
            .fillMaxWidth()
            // v0.1.64: padding BEFORE clickable, so the whole row
            // jumps on tap — before, the 6dp strips above and
            // below were dead zones.
            .padding(start = 24.dp, end = 12.dp, top = 6.dp, bottom = 6.dp)
            .clickable {
                onJump(
                    DexJumpTarget(
                        result.classDescriptor,
                        DexJumpKind.FIELD,
                        fieldIndex = result.fieldIndex
                    )
                )
            }
    ) {
        Text(
            text = typeAndName,
            fontFamily = FontFamily.Monospace,
            fontSize = 13.sp,
            color = MaterialTheme.colorScheme.onSurface
        )
        Text(
            text = className,
            fontSize = 11.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(top = 2.dp)
        )
    }
}

/** One annotation search hit (v0.1.58): the annotation type on
 *  top, the annotated member and its class underneath in grey.
 *  Tapping it jumps to that class — a class annotation lands on
 *  its annotation row, a field annotation on its field's
 *  annotation row, a method or parameter annotation on its
 *  method row, each highlighted yellow. The type name and the
 *  member text come from table lookups, not a class_data walk,
 *  so a full page of hits stays cheap. */
@Composable
private fun DexAnnotationSearchRow(
    dex: DexFile,
    result: DexAnnotationSearchResult,
    onJump: (DexJumpTarget) -> Unit
) {
    val typeName = remember(result) { descriptorToJava(result.annotationType) }
    val paramTitle = stringResource(R.string.dex_param_title, result.paramIndex)
    val memberText = remember(dex, result, paramTitle) {
        when (result.ownerKind) {
            DexAnnotationOwnerKind.CLASS ->
                shortClassName(result.classDescriptor)
            DexAnnotationOwnerKind.FIELD ->
                "${dex.fieldTypeAt(result.fieldIndex)} " +
                    "${dex.fieldNameAt(result.fieldIndex)} · " +
                    shortClassName(result.classDescriptor)
            DexAnnotationOwnerKind.METHOD ->
                "${dex.methodSigAt(result.methodIndex).render()} · " +
                    shortClassName(result.classDescriptor)
            DexAnnotationOwnerKind.PARAM ->
                "$paramTitle · " +
                    "${dex.methodSigAt(result.methodIndex).render()} · " +
                    shortClassName(result.classDescriptor)
        }
    }
    Column(
        Modifier
            .fillMaxWidth()
            // v0.1.64: padding BEFORE clickable, so the whole row
            // jumps on tap — before, the 6dp strips above and
            // below were dead zones.
            .padding(start = 24.dp, end = 12.dp, top = 6.dp, bottom = 6.dp)
            .clickable {
                onJump(
                    when (result.ownerKind) {
                        DexAnnotationOwnerKind.CLASS -> DexJumpTarget(
                            result.classDescriptor,
                            DexJumpKind.CLASS_ANNOTATION,
                            annotationType = result.annotationType
                        )
                        DexAnnotationOwnerKind.FIELD -> DexJumpTarget(
                            result.classDescriptor,
                            DexJumpKind.FIELD_ANNOTATION,
                            annotationType = result.annotationType,
                            fieldIndex = result.fieldIndex
                        )
                        DexAnnotationOwnerKind.METHOD,
                        DexAnnotationOwnerKind.PARAM -> DexJumpTarget(
                            result.classDescriptor,
                            DexJumpKind.METHOD,
                            methodIndex = result.methodIndex
                        )
                    }
                )
            }
    ) {
        Text(
            text = typeName,
            fontFamily = FontFamily.Monospace,
            fontSize = 13.sp,
            color = MaterialTheme.colorScheme.onSurface
        )
        Text(
            text = memberText,
            fontSize = 11.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(top = 2.dp)
        )
    }
}

@Composable
private fun ClassRow(
    descriptor: String,
    dex: DexFile,
    expanded: Boolean,
    editable: Boolean,
    // v0.1.110: true while a cleanup / delete / restore write
    // is running — the delete buttons on this row are greyed
    // out, so no second write can start on the same file.
    busy: Boolean = false,
    // v0.1.52: the refs-page jump landing on this class (null
    // unless this row is the jump target).
    jumpTarget: DexJumpTarget? = null,
    onToggle: () -> Unit,
    onDelete: (DexDeleteTarget) -> Unit,
    onRefs: (DexRefsTarget) -> Unit,
    onRename: (DexRenameTarget) -> Unit,
    onSignature: (DexSignatureTarget) -> Unit,
    onOpenSmali: (DexMethodEntry, List<DexAnnotation>, Map<Int, List<DexAnnotation>>) -> Unit
) {
    val shortName = remember(descriptor) { shortClassName(descriptor) }
    var expandedField by remember { mutableStateOf<Int?>(null) }
    val detail by produceState<DexDetailState>(
        initialValue = DexDetailState.Loading,
        key1 = descriptor,
        key2 = expanded
    ) {
        value = if (!expanded) {
            DexDetailState.Loading
        } else {
            withContext(Dispatchers.IO) {
                runCatching {
                    DexClassDetail(
                        fields = dex.fieldsOfClass(descriptor),
                        methods = dex.methodsWithCode(descriptor),
                        annotations = dex.annotationsOfClass(descriptor),
                        staticValues = dex.staticValuesOfClass(descriptor)
                    )
                }.fold(
                    onSuccess = { DexDetailState.Ready(it) },
                    onFailure = { DexDetailState.Failed }
                )
            }
        }
    }
    // v0.1.52: a field annotation jump expands the field that
    // holds the annotation once its detail has loaded.
    LaunchedEffect(detail, jumpTarget) {
        val target = jumpTarget
        val loaded = detail
        if (target != null &&
            target.kind == DexJumpKind.FIELD_ANNOTATION &&
            loaded is DexDetailState.Ready
        ) {
            val pos = loaded.detail.fields.indexOfFirst {
                it.fieldIndex == target.fieldIndex
            }
            if (pos >= 0) expandedField = pos
        }
    }
    Column(
        Modifier
            .fillMaxWidth()
            // v0.1.64: padding BEFORE clickable, so the whole row
            // (not just the class name) expands / collapses —
            // before, the 8dp strips above and below were dead
            // zones. This row is shared by the browse branch and
            // the search branch, so both get the fix.
            .padding(start = 24.dp, end = 12.dp, top = 8.dp, bottom = 8.dp)
            .clickable { onToggle() }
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
                fontSize = 14.sp,
                modifier = Modifier.padding(start = 4.dp)
            )
        }
        if (expanded) {
            when (val loaded = detail) {
                DexDetailState.Loading -> {
                    MtSquareProgress(
                        null,
                        Modifier.padding(start = 40.dp, top = 8.dp)
                    )
                }
                DexDetailState.Failed -> {
                    Text(
                        text = stringResource(R.string.cannot_open),
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(start = 40.dp, top = 8.dp)
                    )
                }
                is DexDetailState.Ready -> {
                    val detail = loaded.detail
                    val fields = detail.fields
                    // Rename entry (v0.1.42): only for an APK dex.
                    // The pool index is looked up on tap (in-memory
                    // table reads, no disk IO at this point).
                    // Refs entry (v0.1.48): read-only, so it is
                    // offered for any dex, next to Delete.
                    Row {
                        if (editable) {
                            // v0.1.112: greyed out while a cleanup /
                            // delete / restore write is running —
                            // the rename page saves back to the same
                            // file.
                            MtTextButton(
                                text = stringResource(R.string.dex_rename_button),
                                enabled = !busy,
                                onClick = {
                                    runCatching { dex.stringIndexOfClass(descriptor) }
                                        .onSuccess { index ->
                                            onRename(
                                                DexRenameTarget(
                                                    DexRenameKind.CLASS,
                                                    index,
                                                    descriptor
                                                )
                                            )
                                        }
                                }
                            )
                            // Delete entry (v0.1.47): the blue word
                            // next to Rename. v0.1.110: greyed out
                            // while a write is running, so the row
                            // cannot start a second write.
                            MtTextButton(
                                text = stringResource(R.string.dex_delete_button),
                                enabled = !busy,
                                onClick = { onDelete(DexDeleteTarget.Class(descriptor)) }
                            )
                        }
                        MtTextButton(
                            text = stringResource(R.string.dex_refs_title),
                            onClick = { onRefs(DexRefsTarget.Class(descriptor)) }
                        )
                    }
                    val classAnnotations = detail.annotations.classAnnotations
                    if (classAnnotations.isNotEmpty()) {
                        Text(
                            text = stringResource(
                                R.string.dex_annotations_title,
                                classAnnotations.size
                            ),
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(start = 32.dp, top = 8.dp)
                        )
                        for (annotation in classAnnotations) {
                            // v0.1.52: the jumped-to annotation
                            // (same type) is highlighted yellow.
                            val target = jumpTarget
                            val highlighted = target != null &&
                                target.kind == DexJumpKind.CLASS_ANNOTATION &&
                                dexAnnotationTypeOf(annotation.text) ==
                                target.annotationType
                            Row(
                                Modifier
                                    .fillMaxWidth()
                                    .background(
                                        if (highlighted) dexJumpYellow
                                        else Color.Transparent
                                    )
                                    .padding(
                                        start = 32.dp, top = 2.dp, bottom = 2.dp
                                    )
                            ) {
                                Text(
                                    text = annotation.render(),
                                    fontFamily = FontFamily.Monospace,
                                    fontSize = 12.sp,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                    if (fields.isNotEmpty()) {
                        Text(
                            text = stringResource(R.string.dex_fields_title, fields.size),
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(start = 32.dp, top = 8.dp)
                        )
                        for ((index, field) in fields.withIndex()) {
                            val open = expandedField == index
                            // v0.1.55: the jumped-to field (this
                            // field, from a field-name search hit)
                            // is highlighted yellow.
                            val target = jumpTarget
                            val highlighted = target != null &&
                                target.kind == DexJumpKind.FIELD &&
                                target.fieldIndex == field.fieldIndex
                            Column(
                                Modifier
                                    .fillMaxWidth()
                                    .background(
                                        if (highlighted) dexJumpYellow
                                        else Color.Transparent
                                    )
                                    // v0.1.65: padding BEFORE clickable, so the whole row
                                    // (not just the field name) expands / collapses —
                                    // before, the 2dp strips above and below were dead
                                    // zones. Last two rows of this kind on the dex
                                    // viewer page; history / search / class / string
                                    // rows were fixed in v0.1.63 / v0.1.64.
                                    .padding(start = 32.dp, top = 2.dp, bottom = 2.dp)
                                    .clickable { expandedField = if (open) null else index }
                            ) {
                                Text(
                                    text = field.render(),
                                    fontFamily = FontFamily.Monospace,
                                    fontSize = 13.sp,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                if (open) {
                                    Text(
                                        text = stringResource(
                                            R.string.dex_field_descriptor,
                                            field.descriptor
                                        ),
                                        fontSize = 12.sp,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier.padding(start = 8.dp, top = 2.dp)
                                    )
                                    // Refs entry (v0.1.48): read-only,
                                    // offered for any dex, next to Delete.
                                    Row {
                                        if (editable) {
                                            // v0.1.112: greyed out
                                            // while a write is
                                            // running (same shape as
                                            // the class rename above).
                                            MtTextButton(
                                                text = stringResource(R.string.dex_rename_button),
                                                enabled = !busy,
                                                onClick = {
                                                    runCatching {
                                                        dex.stringIndexOfField(field.fieldIndex)
                                                    }.onSuccess { index ->
                                                        onRename(
                                                            DexRenameTarget(
                                                                DexRenameKind.FIELD,
                                                                index,
                                                                field.name,
                                                                field.render()
                                                            )
                                                        )
                                                    }
                                                }
                                            )
                                            // Delete entry (v0.1.47):
                                            // the blue word next to
                                            // Rename. v0.1.110: greyed
                                            // out while a write is
                                            // running.
                                            MtTextButton(
                                                text = stringResource(R.string.dex_delete_button),
                                                enabled = !busy,
                                                onClick = {
                                                    onDelete(
                                                        DexDeleteTarget.Field(
                                                            descriptor,
                                                            field.fieldIndex,
                                                            field.name,
                                                            field.render()
                                                        )
                                                    )
                                                }
                                            )
                                        }
                                        MtTextButton(
                                            text = stringResource(R.string.dex_refs_title),
                                            onClick = {
                                                onRefs(
                                                    DexRefsTarget.Field(
                                                        descriptor,
                                                        field.fieldIndex,
                                                        field.name,
                                                        field.render()
                                                    )
                                                )
                                            }
                                        )
                                    }
                                    val fieldAnnotations =
                                        detail.annotations.fieldAnnotations[field.fieldIndex]
                                            ?: emptyList()
                                    if (fieldAnnotations.isEmpty()) {
                                        Text(
                                            text = stringResource(R.string.dex_no_annotations),
                                            fontSize = 12.sp,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            modifier = Modifier.padding(start = 8.dp)
                                        )
                                    } else {
                                        for (annotation in fieldAnnotations) {
                                            // v0.1.52: the jumped-to
                                            // annotation (this field,
                                            // same type) is
                                            // highlighted yellow.
                                            val target = jumpTarget
                                            val highlighted = target != null &&
                                                target.kind ==
                                                DexJumpKind.FIELD_ANNOTATION &&
                                                target.fieldIndex ==
                                                field.fieldIndex &&
                                                dexAnnotationTypeOf(annotation.text) ==
                                                target.annotationType
                                            Row(
                                                Modifier
                                                    .fillMaxWidth()
                                                    .background(
                                                        if (highlighted) dexJumpYellow
                                                        else Color.Transparent
                                                    )
                                                    .padding(
                                                        start = 8.dp, top = 2.dp
                                                    )
                                            ) {
                                                Text(
                                                    text = annotation.render(),
                                                    fontFamily = FontFamily.Monospace,
                                                    fontSize = 12.sp,
                                                    color = MaterialTheme.colorScheme.onSurface
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    // v0.1.52: the class's static field initial
                    // values, only when it has any. A static-values
                    // jump from the refs page highlights this block.
                    val staticValues = detail.staticValues
                    if (staticValues.isNotEmpty()) {
                        val target = jumpTarget
                        val highlightedStatic = target != null &&
                            target.kind == DexJumpKind.STATIC_VALUES
                        Column(
                            Modifier
                                .fillMaxWidth()
                                .background(
                                    if (highlightedStatic) dexJumpYellow
                                    else Color.Transparent
                                )
                        ) {
                            Text(
                                text = stringResource(
                                    R.string.dex_static_values_title,
                                    staticValues.size
                                ),
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(start = 32.dp, top = 8.dp)
                            )
                            for (staticValue in staticValues) {
                                Text(
                                    text = "${staticValue.fieldName} = ${staticValue.value}",
                                    fontFamily = FontFamily.Monospace,
                                    fontSize = 12.sp,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.padding(
                                        start = 32.dp, top = 2.dp, bottom = 2.dp
                                    )
                                )
                            }
                        }
                    }
                    val list = detail.methods
                    Text(
                        text = stringResource(R.string.dex_methods_title, list.size),
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(start = 32.dp, top = 8.dp)
                    )
                    if (list.isEmpty()) {
                        Text(
                            text = stringResource(R.string.dex_no_methods),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(start = 32.dp, top = 4.dp)
                        )
                    } else {
                        // v0.1.54: a method-search jump highlights
                        // one method row. When the target sits past
                        // the 200-row cap, show rows up to it so
                        // the highlight is actually visible; below
                        // the cap nothing changes.
                        val jump = jumpTarget
                        val shownMethods = if (
                            jump != null && jump.kind == DexJumpKind.METHOD
                        ) {
                            val pos = list.indexOfFirst {
                                it.methodIndex == jump.methodIndex
                            }
                            if (pos >= METHOD_LIMIT) list.take(pos + 1)
                            else list.take(METHOD_LIMIT)
                        } else {
                            list.take(METHOD_LIMIT)
                        }
                        for (method in shownMethods) {
                            val hasCode = method.codeOff != 0L
                            // v0.1.54: the jumped-to method row.
                            val highlightedMethod = jump != null &&
                                jump.kind == DexJumpKind.METHOD &&
                                jump.methodIndex == method.methodIndex
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(
                                        if (highlightedMethod) dexJumpYellow
                                        else Color.Transparent
                                    )
                                    // v0.1.65: padding BEFORE clickable, so the whole row
                                    // (not just the signature) opens smali — before, the
                                    // 2dp strips above and below were dead zones.
                                    // enabled = hasCode is unchanged: a no-code method
                                    // row still cannot open smali, by design.
                                    .padding(start = 32.dp, top = 2.dp, bottom = 2.dp)
                                    .clickable(enabled = hasCode) {
                                        onOpenSmali(
                                            method,
                                            detail.annotations.methodAnnotations[method.methodIndex]
                                                ?: emptyList(),
                                            detail.annotations.paramAnnotations[method.methodIndex]
                                                ?: emptyMap()
                                        )
                                    }
                            ) {
                                Text(
                                    text = method.sig.render(),
                                    fontFamily = FontFamily.Monospace,
                                    fontSize = 13.sp,
                                    color = if (hasCode) {
                                        MaterialTheme.colorScheme.onSurface
                                    } else {
                                        MaterialTheme.colorScheme.onSurfaceVariant
                                    },
                                    modifier = Modifier.weight(1f)
                                )
                                // Rename entry (v0.1.42): the blue
                                // word at the row end opens the
                                // rename page; tapping the rest of
                                // the row still opens smali, and a
                                // no-code method row still offers
                                // the rename even though it cannot
                                // open smali.
                                if (editable) {
                                    // v0.1.112: a plain Text with a
                                    // clickable has no enabled flag
                                    // of its own, so the click is
                                    // disabled here and the word
                                    // turns grey while a write is
                                    // running (same shape as the
                                    // delete word below, v0.1.110).
                                    Text(
                                        text = stringResource(R.string.dex_rename_button),
                                        fontSize = 13.sp,
                                        color = if (busy) {
                                            MaterialTheme.colorScheme.onSurfaceVariant
                                        } else {
                                            MtBlue
                                        },
                                        modifier = Modifier
                                            .padding(start = 8.dp)
                                            .clickable(enabled = !busy) {
                                                runCatching {
                                                    dex.stringIndexOfMethod(method.methodIndex)
                                                }.onSuccess { index ->
                                                    onRename(
                                                        DexRenameTarget(
                                                            DexRenameKind.METHOD,
                                                            index,
                                                            method.sig.name,
                                                            method.sig.render()
                                                        )
                                                    )
                                                }
                                            }
                                    )
                                    // Signature entry (v0.1.43):
                                    // the blue word next to the
                                    // rename, same rule — offered
                                    // even for a no-code method.
                                    Text(
                                        text = stringResource(R.string.dex_signature_button),
                                        fontSize = 13.sp,
                                        color = if (busy) {
                                            MaterialTheme.colorScheme.onSurfaceVariant
                                        } else {
                                            MtBlue
                                        },
                                        modifier = Modifier
                                            .padding(start = 8.dp)
                                            .clickable(enabled = !busy) {
                                                runCatching {
                                                    val protoIndex = dex.methodProtoIndex(
                                                        method.methodIndex
                                                    )
                                                    DexSignatureTarget(
                                                        methodIndex = method.methodIndex,
                                                        methodName = method.sig.name,
                                                        classDescriptor =
                                                            dex.methodClassDescriptor(
                                                                method.methodIndex
                                                            ),
                                                        oldReturnType = dex.protoReturnType(
                                                            protoIndex
                                                        ),
                                                        oldParamTypes =
                                                            dex.protoParamDescriptors(protoIndex)
                                                    )
                                                }.onSuccess { onSignature(it) }
                                            }
                                    )
                                    // Delete entry (v0.1.47): the
                                    // blue word next to the
                                    // signature, same rule.
                                    // v0.1.110: a plain Text with a
                                    // clickable has no enabled flag
                                    // of its own, so the click is
                                    // disabled here and the word
                                    // turns grey while a write is
                                    // running.
                                    Text(
                                        text = stringResource(R.string.dex_delete_button),
                                        fontSize = 13.sp,
                                        color = if (busy) {
                                            MaterialTheme.colorScheme.onSurfaceVariant
                                        } else {
                                            MtBlue
                                        },
                                        modifier = Modifier
                                            .padding(start = 8.dp)
                                            .clickable(enabled = !busy) {
                                                onDelete(
                                                    DexDeleteTarget.Method(
                                                        descriptor,
                                                        method.methodIndex,
                                                        method.sig.name,
                                                        method.sig.render()
                                                    )
                                                )
                                            }
                                    )
                                }
                                // Refs entry (v0.1.48): the blue word
                                // next to Delete. Read-only, so it is
                                // offered even for a no-code method.
                                Text(
                                    text = stringResource(R.string.dex_refs_title),
                                    fontSize = 13.sp,
                                    color = MtBlue,
                                    modifier = Modifier
                                        .padding(start = 8.dp)
                                        .clickable {
                                            onRefs(
                                                DexRefsTarget.Method(
                                                    descriptor,
                                                    method.methodIndex,
                                                    method.sig.name,
                                                    method.sig.render()
                                                )
                                            )
                                        }
                                )
                                if (!hasCode) {
                                    Text(
                                        text = stringResource(R.string.smali_no_code),
                                        fontSize = 12.sp,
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
                                modifier = Modifier.padding(start = 32.dp, top = 4.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

/** One class's fields, methods, annotations and static values,
 *  loaded together when it expands. */
private data class DexClassDetail(
    val fields: List<DexFieldEntry>,
    val methods: List<DexMethodEntry>,
    val annotations: DexClassAnnotations,
    val staticValues: List<DexStaticValue> = emptyList()
)

/** What the delete dialog is about (v0.1.47). */
private sealed interface DexDeleteTarget {
    data class Class(val descriptor: String) : DexDeleteTarget
    data class Method(
        val classDescriptor: String,
        val methodIndex: Int,
        val name: String,
        val sig: String
    ) : DexDeleteTarget
    data class Field(
        val classDescriptor: String,
        val fieldIndex: Int,
        val name: String,
        val render: String
    ) : DexDeleteTarget
}

/** The ref counts for one delete target, loaded on IO (v0.1.47). */
private sealed interface DexDeleteCounts {
    data object Loading : DexDeleteCounts
    data class Ready(
        val total: Int,
        val code: Int,
        val handles: Int,
        val annotations: Int
    ) : DexDeleteCounts
    data object Failed : DexDeleteCounts
}

/** The delete dialog (v0.1.47): counts refs on IO, then shows one
 *  of three kinds — blocked (reason only, no confirm button),
 *  warning-confirm (lifecycle method, "still delete"), or confirm.
 *  The actual delete runs in the caller's onConfirm, on IO. */
@Composable
private fun DexDeleteDialog(
    target: DexDeleteTarget,
    dexFile: File,
    protectedDescriptors: Set<String>,
    dexCount: Int,
    onDismiss: () -> Unit,
    onConfirm: (DexDeleteTarget) -> Unit
) {
    val title = when (target) {
        is DexDeleteTarget.Class -> stringResource(R.string.dex_delete_title_class)
        is DexDeleteTarget.Method -> stringResource(R.string.dex_delete_title_method)
        is DexDeleteTarget.Field -> stringResource(R.string.dex_delete_title_field)
    }
    val counts by produceState<DexDeleteCounts>(
        initialValue = DexDeleteCounts.Loading,
        key1 = target
    ) {
        value = withContext(Dispatchers.IO) {
            runCatching {
                when (target) {
                    is DexDeleteTarget.Class -> {
                        val total = dexCountClassRefs(dexFile, target.descriptor)
                        DexDeleteCounts.Ready(total, 0, 0, 0)
                    }
                    is DexDeleteTarget.Method -> {
                        val refs = dexCountMethodRefs(dexFile, target.methodIndex)
                        DexDeleteCounts.Ready(
                            refs.total, refs.code, refs.handles, refs.annotations
                        )
                    }
                    is DexDeleteTarget.Field -> {
                        val refs = dexCountFieldRefs(dexFile, target.fieldIndex)
                        DexDeleteCounts.Ready(
                            refs.total, refs.code, refs.handles, refs.annotations
                        )
                    }
                }
            }.getOrElse { DexDeleteCounts.Failed }
        }
    }
    // The dialog kind: blocked (no confirm), warning (confirm says
    // "still delete"), confirm, or still counting / count failed.
    val body: String
    val confirmLabel: String?
    when (val c = counts) {
        DexDeleteCounts.Loading -> {
            body = stringResource(R.string.dex_delete_counting)
            confirmLabel = null
        }
        DexDeleteCounts.Failed -> {
            body = stringResource(R.string.dex_delete_failed)
            confirmLabel = null
        }
        is DexDeleteCounts.Ready -> when (target) {
            is DexDeleteTarget.Class -> {
                if (target.descriptor in protectedDescriptors) {
                    body = stringResource(R.string.dex_delete_blocked_component)
                    confirmLabel = null
                } else if (c.total > 0) {
                    body = stringResource(R.string.dex_delete_class_confirm, c.total)
                    confirmLabel = stringResource(R.string.dex_delete_button)
                } else {
                    body = stringResource(R.string.dex_delete_class_confirm_no_refs)
                    confirmLabel = stringResource(R.string.dex_delete_button)
                }
            }
            is DexDeleteTarget.Method -> {
                when {
                    target.name == "<init>" -> {
                        body = stringResource(R.string.dex_delete_blocked_init)
                        confirmLabel = null
                    }
                    target.name == "<clinit>" -> {
                        body = stringResource(R.string.dex_delete_blocked_clinit)
                        confirmLabel = null
                    }
                    c.total > 0 -> {
                        body = stringResource(
                            R.string.dex_delete_blocked_refs,
                            c.total, c.code, c.handles, c.annotations
                        )
                        confirmLabel = null
                    }
                    target.classDescriptor in protectedDescriptors &&
                        dexIsLifecycleMethod(target.name) -> {
                        body = stringResource(
                            R.string.dex_delete_blocked_lifecycle, target.name
                        )
                        confirmLabel = null
                    }
                    dexIsLifecycleMethod(target.name) -> {
                        body = stringResource(
                            R.string.dex_delete_warn_lifecycle, target.name
                        )
                        confirmLabel = stringResource(R.string.dex_delete_still_delete)
                    }
                    else -> {
                        body = stringResource(R.string.dex_delete_method_confirm, target.sig)
                        confirmLabel = stringResource(R.string.dex_delete_button)
                    }
                }
            }
            is DexDeleteTarget.Field -> {
                if (c.total > 0) {
                    body = stringResource(
                        R.string.dex_delete_blocked_refs,
                        c.total, c.code, c.handles, c.annotations
                    )
                    confirmLabel = null
                } else {
                    body = stringResource(R.string.dex_delete_field_confirm, target.render)
                    confirmLabel = stringResource(R.string.dex_delete_button)
                }
            }
        }
    }
    // A multi-dex package may use the item from another dex — say
    // so on every confirm body, not only when the count is zero.
    val fullBody = if (confirmLabel != null && dexCount > 1) {
        body + "\n" + stringResource(R.string.dex_delete_multidex_note)
    } else {
        body
    }
    MtDialog(
        onDismiss = onDismiss,
        title = title,
        leftButton = {
            if (confirmLabel != null) {
                MtTextButton(
                    text = stringResource(R.string.cancel),
                    onClick = onDismiss
                )
            }
        },
        rightButtons = {
            if (confirmLabel != null) {
                MtTextButton(
                    text = confirmLabel,
                    onClick = { onConfirm(target) }
                )
            } else {
                MtTextButton(
                    text = stringResource(R.string.confirm),
                    onClick = onDismiss
                )
            }
        }
    ) {
        Text(
            text = fullBody,
            fontSize = 14.sp,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

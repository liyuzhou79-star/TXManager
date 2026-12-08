package com.tuxunmanager.android

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.text.ClickableText
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Restore
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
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
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File

private const val PAGE_SIZE = 100
private const val SEARCH_LIMIT = 200

private sealed interface ManifestLoadState {
    data object Loading : ManifestLoadState
    data class Ready(
        val manifest: ManifestFile,
        val file: File,
        val hasBackup: Boolean,
        /** Resolved reference values (v0.1.35): resource id ->
         *  the string it points at in resources.arsc. Empty when
         *  the APK has no arsc or nothing resolved; the page then
         *  shows the raw "@0x..." exactly like before. */
        val resolved: Map<Int, String> = emptyMap()
    ) : ManifestLoadState
    data object Failed : ManifestLoadState
}

/** One editable basic-info row: which field, which pool entry, and
 *  the value to edit (for the version row this is just the version
 *  name, not the "name (code)" display text). [labelText] (v0.1.23)
 *  is the display name shown on the edit page and in the change
 *  journal instead of [labelRes]: meta-data entries carry their own
 *  name. Null means "use [labelRes]". */
private data class ManifestEditTarget(
    val labelRes: Int,
    val poolIndex: Int,
    val value: String,
    val labelText: String? = null
)

/** One editable fixed-size typed row (v0.1.9): which field
 *  ("versionCode", "minSdk", "targetSdk", "compileSdk" or
 *  "debuggable"), the current integer value (0/1 for the switch),
 *  and the absolute file offset of its 4-byte data field.
 *  Meta-data values (v0.1.23) reuse this target: [field] is
 *  "metaData" (integer) or "metaDataBoolean" (a switch, [isBoolean]
 *  true), [verifyValue] checks the new value landed on the right
 *  entry, and [itemKey] is the journal key for the entry. */
private data class ManifestNumericEditTarget(
    val labelRes: Int,
    val field: String,
    val value: Int,
    val dataPos: Long,
    val labelText: String? = null,
    val isBoolean: Boolean = false,
    val verifyValue: ((Int, ManifestData) -> Boolean)? = null,
    val itemKey: String? = null
)

/** One intent-filter edit in progress (v0.1.24): which filter,
 *  which kind of child, and which one ([ordinal] is null when
 *  adding). [currentName] is the value being renamed, [currentDataAttrs]
 *  the attributes being rewritten; [existingValues] holds the
 *  same-kind values (or data lines) already in the filter, for the
 *  duplicate check — the edited entry itself is excluded. */
private data class ManifestFilterEditTarget(
    val target: ManifestFilterTarget,
    val kind: String,
    val ordinal: Int?,
    val currentName: String?,
    val currentDataAttrs: List<ManifestDataAttr>?,
    val existingValues: List<String>,
    val componentLabel: String
)

/** One meta-data name rename in progress (v0.1.78): which entry,
 *  its current name, the sibling names in the same parent list
 *  (the entry itself excluded) for the duplicate pre-check, the
 *  parent's display name, and the pool slot the name points at. */
private data class ManifestMetaDataNameEditTarget(
    val target: ManifestMetaDataTarget,
    val currentName: String,
    val existingNames: List<String>,
    val parentLabel: String,
    val poolIndex: Int
)

/** One meta-data add in progress (v0.1.30): where the entry goes
 *  and the parent's display name for the add page. */
private data class ManifestMetaDataAddTarget(
    val parent: ManifestMetaDataParentTarget,
    val parentLabel: String
)

@Composable
fun ManifestViewer(apkFile: File, onBack: () -> Unit) {
    val context = LocalContext.current
    // Bumped after a save or a restore so the list re-opens the file
    // and shows the new values.
    var reloadToken by remember { mutableStateOf(0) }
    var editTarget by remember { mutableStateOf<ManifestEditTarget?>(null) }
    var numericEditTarget by remember { mutableStateOf<ManifestNumericEditTarget?>(null) }
    var filterEditTarget by remember { mutableStateOf<ManifestFilterEditTarget?>(null) }
    var metaDataNameEditTarget by remember { mutableStateOf<ManifestMetaDataNameEditTarget?>(null) }
    var metaDataAddTarget by remember { mutableStateOf<ManifestMetaDataAddTarget?>(null) }
    var componentAdding by remember { mutableStateOf(false) }
    // Batch edit (v0.1.70): (layer, component name, index) of the
    // selected meta-data rows. Top layers carry a null component
    // name. Page-local only: a save, a restore, or leaving the page
    // clears it, and it is never written to disk.
    var selectedMeta by remember {
        mutableStateOf<Set<Triple<String, String?, Int>>>(emptySet())
    }
    // Batch edit (v0.1.71): field names of the selected basic-info
    // numeric rows ("versionCode", "minSdk", ...) and names of the
    // selected component rows. Same page-local lifetime as
    // selectedMeta; the three sets share one bottom bar.
    var selectedBasic by remember {
        mutableStateOf<Set<String>>(emptySet())
    }
    var selectedComponents by remember {
        mutableStateOf<Set<String>>(emptySet())
    }
    // Batch edit (v0.1.72): names of the selected permission
    // rows. Permission names never repeat (the parser dedupes
    // them), so the name identifies the row, like a component
    // name. Same page-local lifetime as the other three sets;
    // all four share one bottom bar.
    var selectedPermissions by remember {
        mutableStateOf<Set<String>>(emptySet())
    }
    // Batch edit (v0.1.75): field names of the selected
    // basic-info string rows ("packageName", "versionName",
    // "appLabel"). Each of the three rows appears once, so the
    // field name identifies the row. Same page-local lifetime
    // as the other four sets; all five share one bottom bar.
    var selectedBasicStrings by remember {
        mutableStateOf<Set<String>>(emptySet())
    }
    // Batch rename (v0.1.77): (filter target, child index) of the
    // selected intent-filter child rows. The child index is the
    // position in the filter's full children list, kinds mixed;
    // renaming never reorders children, so it stays put. Same
    // page-local lifetime as the other five sets; all six share
    // one bottom bar, and the bar's two buttons decide whether
    // the batch edits values or names.
    var selectedFilterChildren by remember {
        mutableStateOf<Set<Pair<ManifestFilterTarget, Int>>>(emptySet())
    }
    // Batch add data (v0.1.80): the intent-filters whose
    // group-header circle is on — one new data element is added
    // to each of them at once. A filter with no data child at all
    // has no row to circle, so the child selection above cannot
    // express it; this seventh set is the add's own selection.
    // Same page-local lifetime as the other six sets; all seven
    // share one bottom bar.
    var selectedFilters by remember {
        mutableStateOf<Set<ManifestFilterTarget>>(emptySet())
    }
    var batchMetaItems by remember { mutableStateOf<List<ManifestBatchEdit>?>(null) }
    // Batch add data (v0.1.80): the filters the batch-add page is
    // open for, or null when it is not open.
    var batchAddDataTargets by remember {
        mutableStateOf<List<ManifestFilterTarget>?>(null)
    }
    // Batch delete data (v0.1.80): whether the delete confirm
    // dialog is open. The dialog lives next to the bottom bar,
    // where the data items are in scope.
    var showBatchDeleteData by remember { mutableStateOf(false) }
    var showRestore by remember { mutableStateOf(false) }
    var notice by remember { mutableStateOf<Int?>(null) }
    var snack by remember { mutableStateOf<MtSnack?>(null) }
    // v0.1.111: whether one of the eleven direct writes below is
    // being written — while it is, leaving the page and starting
    // another write are both blocked (same shape as DexViewer
    // v0.1.109/v0.1.110).
    var writeBusy by remember { mutableStateOf(false) }
    val noticeScope = rememberCoroutineScope()
    LaunchedEffect(snack) {
        val current = snack ?: return@LaunchedEffect
        delay(current.durationMs)
        snack = null
    }
    val loadState by produceState<ManifestLoadState>(
        initialValue = ManifestLoadState.Loading,
        key1 = apkFile,
        key2 = reloadToken
    ) {
        value = withContext(Dispatchers.IO) {
            try {
                val file = resolveManifestWorkingCopy(context.cacheDir, apkFile)
                val manifest = ManifestFile.open(file)
                // Resolve the "@0x..." references against the
                // APK's own resources.arsc (v0.1.35): only the ids
                // the manifest actually shows are looked up, and
                // the arsc working copy is the same one the
                // resources page edits, so an edited string shows
                // up edited here too. Any failure (no arsc, bad
                // table) leaves the map empty and the page shows
                // the raw references, exactly like before.
                val resolved = try {
                    val ids = manifestReferenceIds(manifest.data)
                    if (ids.isEmpty()) {
                        emptyMap()
                    } else {
                        val arscFile =
                            resolveArscWorkingCopy(context.cacheDir, apkFile)
                        ArscFile.open(arscFile).use { arsc ->
                            ids.mapNotNull { id ->
                                arsc.resolveReference(id)?.let { id to it }
                            }.toMap()
                        }
                    }
                } catch (_: Exception) {
                    emptyMap<Int, String>()
                }
                ManifestLoadState.Ready(
                    manifest, file, manifestBackupFile(file).exists(), resolved
                )
            } catch (_: Exception) {
                ManifestLoadState.Failed
            }
        }
    }
    val state = loadState
    val editing = editTarget
    if (editing != null && state is ManifestLoadState.Ready) {
        ManifestEditScreen(
            manifestFile = state.file,
            labelRes = editing.labelRes,
            poolIndex = editing.poolIndex,
            originalValue = editing.value,
            onBack = { editTarget = null },
            onSaved = {
                editTarget = null
                reloadToken += 1
                notice = R.string.saved
            },
            labelText = editing.labelText
        )
        return
    }
    val numericEditing = numericEditTarget
    if (numericEditing != null && state is ManifestLoadState.Ready) {
        ManifestNumericEditScreen(
            manifestFile = state.file,
            labelRes = numericEditing.labelRes,
            field = numericEditing.field,
            dataPos = numericEditing.dataPos,
            originalValue = numericEditing.value,
            onBack = { numericEditTarget = null },
            onSaved = {
                numericEditTarget = null
                reloadToken += 1
                notice = R.string.saved
            },
            labelText = numericEditing.labelText,
            isBooleanValue = numericEditing.isBoolean,
            verifyValue = numericEditing.verifyValue,
            itemKey = numericEditing.itemKey
        )
        return
    }
    val filterEditing = filterEditTarget
    if (filterEditing != null && state is ManifestLoadState.Ready) {
        if (filterEditing.kind == "data") {
            ManifestFilterDataEditScreen(
                manifestFile = state.file,
                target = filterEditing.target,
                ordinal = filterEditing.ordinal,
                currentAttrs = filterEditing.currentDataAttrs ?: emptyList(),
                existingLines = filterEditing.existingValues,
                componentLabel = filterEditing.componentLabel,
                onBack = { filterEditTarget = null },
                onSaved = {
                    filterEditTarget = null
                    reloadToken += 1
                    notice = R.string.saved
                },
                onDeleted = {
                    filterEditTarget = null
                    reloadToken += 1
                    notice = R.string.manifest_filter_deleted
                }
            )
        } else {
            ManifestFilterNameEditScreen(
                manifestFile = state.file,
                target = filterEditing.target,
                kind = filterEditing.kind,
                ordinal = filterEditing.ordinal,
                currentValue = filterEditing.currentName,
                existingValues = filterEditing.existingValues,
                componentLabel = filterEditing.componentLabel,
                onBack = { filterEditTarget = null },
                onSaved = {
                    filterEditTarget = null
                    reloadToken += 1
                    notice = R.string.saved
                },
                onDeleted = {
                    filterEditTarget = null
                    reloadToken += 1
                    notice = R.string.manifest_filter_deleted
                }
            )
        }
        return
    }
    val metaDataNameEditing = metaDataNameEditTarget
    if (metaDataNameEditing != null && state is ManifestLoadState.Ready) {
        ManifestMetaDataNameEditScreen(
            manifestFile = state.file,
            target = metaDataNameEditing.target,
            currentName = metaDataNameEditing.currentName,
            existingNames = metaDataNameEditing.existingNames,
            parentLabel = metaDataNameEditing.parentLabel,
            poolIndex = metaDataNameEditing.poolIndex,
            onBack = { metaDataNameEditTarget = null },
            onSaved = {
                metaDataNameEditTarget = null
                reloadToken += 1
                notice = R.string.saved
            }
        )
        return
    }
    val metaDataAdding = metaDataAddTarget
    if (metaDataAdding != null && state is ManifestLoadState.Ready) {
        ManifestMetaDataAddScreen(
            manifestFile = state.file,
            parent = metaDataAdding.parent,
            parentLabel = metaDataAdding.parentLabel,
            onBack = { metaDataAddTarget = null },
            onSaved = {
                metaDataAddTarget = null
                reloadToken += 1
                notice = R.string.manifest_filter_added
            }
        )
        return
    }
    val batchingMeta = batchMetaItems
    if (batchingMeta != null && state is ManifestLoadState.Ready) {
        ManifestBatchEditScreen(
            manifestFile = state.file,
            items = batchingMeta,
            onBack = { batchMetaItems = null },
            onSaved = {
                batchMetaItems = null
                selectedMeta = emptySet()
                selectedBasic = emptySet()
                selectedComponents = emptySet()
                selectedPermissions = emptySet()
                selectedBasicStrings = emptySet()
                selectedFilterChildren = emptySet()
                selectedFilters = emptySet()
                reloadToken += 1
                notice = R.string.saved
            }
        )
        return
    }
    val batchAddingData = batchAddDataTargets
    if (batchAddingData != null && state is ManifestLoadState.Ready) {
        // The journal label per target: "<short name> ·
        // intent-filter [N]", the same label the single data page
        // uses as its component label (v0.1.24).
        val addDataLabels = batchAddingData.map { target ->
            val component = state.manifest.data.groups
                .find { it.type == target.groupType }
                ?.components?.find { it.name == target.componentName }
            val shortName = component?.name?.substringAfterLast('.')
                ?: target.componentName
            val header = if ((component?.intentFilters?.size ?: 1) == 1) {
                stringResource(R.string.manifest_intent_filter)
            } else {
                stringResource(
                    R.string.manifest_intent_filter_numbered,
                    target.filterIndex + 1
                )
            }
            "$shortName · $header"
        }
        ManifestBatchAddDataScreen(
            manifestFile = state.file,
            targets = batchAddingData,
            labels = addDataLabels,
            onBack = { batchAddDataTargets = null },
            onSaved = {
                batchAddDataTargets = null
                selectedFilters = emptySet()
                reloadToken += 1
                notice = R.string.saved
            }
        )
        return
    }
    if (componentAdding && state is ManifestLoadState.Ready) {
        ManifestComponentAddScreen(
            manifestFile = state.file,
            existingNames = state.manifest.data.groups
                .flatMap { it.components }.map { it.name }.toSet(),
            onBack = { componentAdding = false },
            onSaved = {
                componentAdding = false
                reloadToken += 1
                notice = R.string.manifest_filter_added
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
        when (val readyState = loadState) {
            ManifestLoadState.Loading -> {
                MtTopBarOneLine(
                    title = stringResource(R.string.manifest_title),
                    onBack = onBack
                )
                MtSquareProgress(null, Modifier.padding(top = 8.dp))
            }
            ManifestLoadState.Failed -> {
                MtTopBarOneLine(
                    title = stringResource(R.string.manifest_title),
                    onBack = onBack
                )
                Box(
                    Modifier
                        .fillMaxSize()
                        .padding(12.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = stringResource(R.string.manifest_parse_failed),
                        fontSize = 14.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            is ManifestLoadState.Ready -> {
                // v0.1.111: swallow the system back key while a
                // write is running (same shape as DexViewer
                // v0.1.109 — registered here, after MainActivity's
                // viewer-pop handler, so it wins while busy).
                BackHandler(enabled = writeBusy) { }
                MtTopBarTwoLine(
                    title = stringResource(R.string.manifest_title),
                    subtitle = stringResource(
                        R.string.manifest_summary,
                        readyState.manifest.data.permissions.size,
                        readyState.manifest.groups().sumOf { it.components.size }
                    ),
                    onBack = { if (!writeBusy) onBack() },
                    actions = {
                        if (readyState.hasBackup) {
                            IconButton(
                                onClick = { showRestore = true },
                                enabled = !writeBusy
                            ) {
                                Icon(
                                    Icons.Filled.Restore,
                                    stringResource(R.string.manifest_edit_restore),
                                    // v0.1.111: dim while writing,
                                    // like DexViewer v0.1.110 — a
                                    // fixed white tint stays white
                                    // when the button is disabled,
                                    // so it looked tappable mid-write.
                                    tint = if (writeBusy) {
                                        Color.White.copy(alpha = 0.38f)
                                    } else {
                                        Color.White
                                    }
                                )
                            }
                        }
                    }
                )
                ManifestContent(
                    manifest = readyState.manifest,
                    modifier = Modifier.weight(1f),
                    resolved = readyState.resolved,
                    busy = writeBusy,
                    selectedMeta = selectedMeta,
                    onToggleMetaSelect = { key ->
                        selectedMeta = if (key in selectedMeta) {
                            selectedMeta - key
                        } else {
                            selectedMeta + key
                        }
                    },
                    selectedBasic = selectedBasic,
                    onToggleBasicSelect = { field ->
                        selectedBasic = if (field in selectedBasic) {
                            selectedBasic - field
                        } else {
                            selectedBasic + field
                        }
                    },
                    selectedComponents = selectedComponents,
                    onToggleComponentSelect = { name ->
                        selectedComponents = if (name in selectedComponents) {
                            selectedComponents - name
                        } else {
                            selectedComponents + name
                        }
                    },
                    selectedPermissions = selectedPermissions,
                    onTogglePermissionSelect = { name ->
                        selectedPermissions = if (name in selectedPermissions) {
                            selectedPermissions - name
                        } else {
                            selectedPermissions + name
                        }
                    },
                    selectedBasicStrings = selectedBasicStrings,
                    onToggleBasicStringSelect = { field ->
                        selectedBasicStrings = if (field in selectedBasicStrings) {
                            selectedBasicStrings - field
                        } else {
                            selectedBasicStrings + field
                        }
                    },
                    selectedFilterChildren = selectedFilterChildren,
                    onToggleFilterChildSelect = { key ->
                        selectedFilterChildren = if (key in selectedFilterChildren) {
                            selectedFilterChildren - key
                        } else {
                            selectedFilterChildren + key
                        }
                    },
                    selectedFilters = selectedFilters,
                    onToggleFilterSelect = { target ->
                        selectedFilters = if (target in selectedFilters) {
                            selectedFilters - target
                        } else {
                            selectedFilters + target
                        }
                    },
                    onEdit = { editTarget = it },
                    onNumericEdit = { numericEditTarget = it },
                    onFilterEdit = { filterEditTarget = it },
                    onRenameMetaDataName = { metaDataNameEditTarget = it },
                    onAddFilter = { target, componentLabel, newFilterIndex ->
                        // Adding a filter needs no input (an empty
                        // filter), so it happens right here instead
                        // of opening an edit page (v0.1.25).
                        writeBusy = true
                        noticeScope.launch(Dispatchers.IO) {
                            try {
                                val file = readyState.file
                                backupManifestFile(file)
                                editManifestAddFilter(file, target)
                                try {
                                    recordRepackChange(
                                        manifestChangesFile(file),
                                        RepackChange(
                                            RepackFile.MANIFEST,
                                            "intentFilter:${target.componentName}:$newFilterIndex:intent-filter",
                                            componentLabel,
                                            context.getString(R.string.manifest_change_none),
                                            context.getString(R.string.manifest_intent_filter)
                                        )
                                    )
                                } catch (_: Exception) {
                                }
                                withContext(Dispatchers.Main) {
                                    writeBusy = false
                                    reloadToken += 1
                                    notice = R.string.manifest_filter_added
                                }
                            } catch (_: Exception) {
                                withContext(Dispatchers.Main) {
                                    writeBusy = false
                                    notice = R.string.manifest_edit_failed
                                }
                            }
                        }
                    },
                    onDeleteFilter = { target, componentLabel, filterIndex ->
                        // Deleting a whole filter needs no input
                        // either, only the confirm dialog (v0.1.26):
                        // the dialog lives in the detail block, the
                        // write happens here like the add above.
                        writeBusy = true
                        noticeScope.launch(Dispatchers.IO) {
                            try {
                                val file = readyState.file
                                backupManifestFile(file)
                                editManifestDeleteFilter(file, target)
                                try {
                                    recordRepackChange(
                                        manifestChangesFile(file),
                                        RepackChange(
                                            RepackFile.MANIFEST,
                                            "intentFilter:${target.componentName}:$filterIndex:intent-filter",
                                            componentLabel,
                                            context.getString(R.string.manifest_intent_filter),
                                            context.getString(R.string.manifest_change_deleted)
                                        )
                                    )
                                } catch (_: Exception) {
                                }
                                withContext(Dispatchers.Main) {
                                    writeBusy = false
                                    reloadToken += 1
                                    notice = R.string.manifest_filter_deleted
                                }
                            } catch (_: Exception) {
                                withContext(Dispatchers.Main) {
                                    writeBusy = false
                                    notice = R.string.manifest_edit_failed
                                }
                            }
                        }
                    },
                    onMoveFilterChild = { target, componentLabel, childIndex, moveUp, kind, value ->
                        // Moving a filter child needs no input
                        // either (v0.1.66): the write happens here
                        // like the filter add/delete above.
                        writeBusy = true
                        noticeScope.launch(Dispatchers.IO) {
                            try {
                                val file = readyState.file
                                backupManifestFile(file)
                                editManifestMoveFilterChild(
                                    file, target, childIndex, moveUp
                                )
                                try {
                                    recordRepackChange(
                                        manifestChangesFile(file),
                                        RepackChange(
                                            RepackFile.MANIFEST,
                                            "intentFilter:${target.componentName}:${target.filterIndex}:$kind:$value",
                                            "$componentLabel · $kind",
                                            context.getString(
                                                R.string.manifest_filter_position,
                                                childIndex + 1
                                            ),
                                            context.getString(
                                                R.string.manifest_filter_position,
                                                childIndex + if (moveUp) 0 else 2
                                            )
                                        )
                                    )
                                } catch (_: Exception) {
                                }
                                withContext(Dispatchers.Main) {
                                    writeBusy = false
                                    reloadToken += 1
                                    notice = R.string.manifest_filter_moved
                                }
                            } catch (_: Exception) {
                                withContext(Dispatchers.Main) {
                                    writeBusy = false
                                    notice = R.string.manifest_edit_failed
                                }
                            }
                        }
                    },
                    onMoveFilter = { target, componentLabel, filterIndex, moveUp, firstAction ->
                        // Moving a whole filter needs no input
                        // either (v0.1.68): the write happens here
                        // like the filter-child move above. The
                        // filter has no name of its own: its first
                        // action travels with it, so that is the
                        // item key (v0.1.66's kind:value rule, one
                        // level up).
                        writeBusy = true
                        noticeScope.launch(Dispatchers.IO) {
                            try {
                                val file = readyState.file
                                backupManifestFile(file)
                                editManifestMoveFilter(
                                    file, target, filterIndex, moveUp
                                )
                                try {
                                    recordRepackChange(
                                        manifestChangesFile(file),
                                        RepackChange(
                                            RepackFile.MANIFEST,
                                            "intentFilterMove:${target.componentName}:$firstAction",
                                            componentLabel,
                                            context.getString(
                                                R.string.manifest_filter_position,
                                                filterIndex + 1
                                            ),
                                            context.getString(
                                                R.string.manifest_filter_position,
                                                filterIndex + if (moveUp) 0 else 2
                                            )
                                        )
                                    )
                                } catch (_: Exception) {
                                }
                                withContext(Dispatchers.Main) {
                                    writeBusy = false
                                    reloadToken += 1
                                    notice = R.string.manifest_filter_moved
                                }
                            } catch (_: Exception) {
                                withContext(Dispatchers.Main) {
                                    writeBusy = false
                                    notice = R.string.manifest_edit_failed
                                }
                            }
                        }
                    },
                    onMoveMetaData = { target, componentLabel, metaIndex, moveUp, metaName ->
                        // Moving a meta-data entry needs no input
                        // either (v0.1.67): the write happens here
                        // like the filter-child move above.
                        writeBusy = true
                        noticeScope.launch(Dispatchers.IO) {
                            try {
                                val file = readyState.file
                                backupManifestFile(file)
                                editManifestMoveMetaData(
                                    file, target, metaIndex, moveUp
                                )
                                try {
                                    // v0.1.69: the item key scopes by
                                    // component name on the component
                                    // layer and by the layer name on
                                    // the top two layers — the old
                                    // "metaData:<componentName>:<name>"
                                    // wrote "metaData:null:<name>" for
                                    // a top-level entry. The component
                                    // layer computes the same key and
                                    // label as before.
                                    val scope = target.componentName ?: target.layer
                                    val label = if (target.layer == "component") {
                                        "$componentLabel · $metaName"
                                    } else {
                                        metaName
                                    }
                                    recordRepackChange(
                                        manifestChangesFile(file),
                                        RepackChange(
                                            RepackFile.MANIFEST,
                                            "metaData:$scope:$metaName",
                                            label,
                                            context.getString(
                                                R.string.manifest_filter_position,
                                                metaIndex + 1
                                            ),
                                            context.getString(
                                                R.string.manifest_filter_position,
                                                metaIndex + if (moveUp) 0 else 2
                                            )
                                        )
                                    )
                                } catch (_: Exception) {
                                }
                                withContext(Dispatchers.Main) {
                                    writeBusy = false
                                    reloadToken += 1
                                    notice = R.string.manifest_filter_moved
                                }
                            } catch (_: Exception) {
                                withContext(Dispatchers.Main) {
                                    writeBusy = false
                                    notice = R.string.manifest_edit_failed
                                }
                            }
                        }
                    },
                    onDeleteComponent = { target, componentLabel ->
                        // Deleting a whole component needs no input
                        // either, only the confirm dialog (v0.1.31):
                        // the dialog lives in the detail block, the
                        // write happens here like the filter delete.
                        writeBusy = true
                        noticeScope.launch(Dispatchers.IO) {
                            try {
                                val file = readyState.file
                                backupManifestFile(file)
                                editManifestDeleteComponent(file, target)
                                try {
                                    recordRepackChange(
                                        manifestChangesFile(file),
                                        RepackChange(
                                            RepackFile.MANIFEST,
                                            "component:${target.componentName}",
                                            componentLabel,
                                            target.componentName,
                                            context.getString(R.string.manifest_change_deleted)
                                        )
                                    )
                                } catch (_: Exception) {
                                }
                                withContext(Dispatchers.Main) {
                                    writeBusy = false
                                    reloadToken += 1
                                    notice = R.string.manifest_filter_deleted
                                }
                            } catch (_: Exception) {
                                withContext(Dispatchers.Main) {
                                    writeBusy = false
                                    notice = R.string.manifest_edit_failed
                                }
                            }
                        }
                    },
                    onExportedChange = { target, recordLabel, newValue, onDone ->
                        // Flipping a component's exported switch
                        // (v0.1.33): the same in-place 4-byte write
                        // as the debuggable switch (v0.1.9) — true
                        // is 0xFFFFFFFF, false is 0 — done right
                        // here like the filter add/delete above.
                        // The switch stays disabled until onDone
                        // runs, on success and on failure alike.
                        writeBusy = true
                        noticeScope.launch(Dispatchers.IO) {
                            try {
                                val file = readyState.file
                                val data = readyState.manifest.data
                                val oldValue =
                                    exportedOfComponent(data, target.componentName)
                                val dataPos = data.groups
                                    .flatMap { it.components }
                                    .firstOrNull { it.name == target.componentName }
                                    ?.exportedDataPos
                                    ?: throw ManifestEditException("no exported position")
                                backupManifestFile(file)
                                editManifestTypedInt(
                                    file, dataPos,
                                    if (newValue) 0xFFFFFFFF.toInt() else 0
                                ) { fresh ->
                                    exportedOfComponent(fresh, target.componentName) == newValue
                                }
                                try {
                                    recordRepackChange(
                                        manifestChangesFile(file),
                                        RepackChange(
                                            RepackFile.MANIFEST,
                                            "componentExported:${target.componentName}",
                                            recordLabel,
                                            context.getString(
                                                if (oldValue == true) R.string.manifest_yes
                                                else R.string.manifest_no
                                            ),
                                            context.getString(
                                                if (newValue) R.string.manifest_yes
                                                else R.string.manifest_no
                                            )
                                        )
                                    )
                                } catch (_: Exception) {
                                }
                                withContext(Dispatchers.Main) {
                                    writeBusy = false
                                    reloadToken += 1
                                    notice = R.string.saved
                                    onDone()
                                }
                            } catch (_: Exception) {
                                withContext(Dispatchers.Main) {
                                    writeBusy = false
                                    notice = R.string.manifest_edit_failed
                                    onDone()
                                }
                            }
                        }
                    },
                    onAddExported = { target, recordLabel, newValue, onDone ->
                        // Adding an exported attribute to a
                        // component that does not declare one
                        // (v0.1.34): a structural edit — the pool
                        // gains the attribute name when it is not
                        // there yet, and the component's start
                        // chunk is rebuilt with one more
                        // attribute. The choice (on / off) comes
                        // from the dialog in the detail block.
                        // The row stays disabled until onDone
                        // runs, on success and on failure alike.
                        writeBusy = true
                        noticeScope.launch(Dispatchers.IO) {
                            try {
                                val file = readyState.file
                                backupManifestFile(file)
                                editManifestAddComponentExported(
                                    file, target, newValue
                                )
                                try {
                                    recordRepackChange(
                                        manifestChangesFile(file),
                                        RepackChange(
                                            RepackFile.MANIFEST,
                                            "componentExported:${target.componentName}",
                                            recordLabel,
                                            context.getString(R.string.manifest_change_none),
                                            context.getString(
                                                if (newValue) R.string.manifest_yes
                                                else R.string.manifest_no
                                            )
                                        )
                                    )
                                } catch (_: Exception) {
                                }
                                withContext(Dispatchers.Main) {
                                    writeBusy = false
                                    reloadToken += 1
                                    notice = R.string.manifest_filter_added
                                    onDone()
                                }
                            } catch (_: Exception) {
                                withContext(Dispatchers.Main) {
                                    writeBusy = false
                                    notice = R.string.manifest_edit_failed
                                    onDone()
                                }
                            }
                        }
                    },
                    onDeleteMetaData = { target, metaName, metaValue ->
                        // Deleting a meta-data entry needs no input
                        // either, only the confirm dialog (v0.1.29):
                        // the dialog lives in the row, the write
                        // happens here like the filter delete.
                        writeBusy = true
                        noticeScope.launch(Dispatchers.IO) {
                            try {
                                val file = readyState.file
                                backupManifestFile(file)
                                editManifestDeleteMetaData(file, target)
                                try {
                                    val scope = target.componentName ?: target.layer
                                    val label = if (target.layer == "component") {
                                        "${target.componentName?.substringAfterLast('.')} · $metaName"
                                    } else {
                                        metaName
                                    }
                                    recordRepackChange(
                                        manifestChangesFile(file),
                                        RepackChange(
                                            RepackFile.MANIFEST,
                                            "metaData:$scope:$metaName",
                                            label,
                                            metaValue,
                                            context.getString(R.string.manifest_change_deleted)
                                        )
                                    )
                                } catch (_: Exception) {
                                }
                                withContext(Dispatchers.Main) {
                                    writeBusy = false
                                    reloadToken += 1
                                    notice = R.string.manifest_filter_deleted
                                }
                            } catch (_: Exception) {
                                withContext(Dispatchers.Main) {
                                    writeBusy = false
                                    notice = R.string.manifest_edit_failed
                                }
                            }
                        }
                    },
                    onAddMetaData = { parent, parentLabel ->
                        metaDataAddTarget =
                            ManifestMetaDataAddTarget(parent, parentLabel)
                    },
                    onAddComponent = { componentAdding = true }
                )
                // Batch bar (v0.1.70, extended v0.1.71, v0.1.72,
                // v0.1.75, v0.1.77, v0.1.79, v0.1.80): same shape as the arsc page's
                // bar — plain white, 1dp divider on top, plain blue
                // text buttons on the right. One bar for all seven
                // selections (meta-data, basic numeric, component
                // names, permission names, basic-info strings,
                // intent-filter children, intent-filters); the count is the total.
                // "Batch edit" edits values, "batch rename" edits
                // names (v0.1.77), "batch edit data" rewrites whole
                // data elements (v0.1.79), "batch add data" adds one
                // new data element to each selected filter and
                // "batch delete data" deletes the selected data
                // elements (v0.1.80) — each button only shows when
                // the current selection builds at least one item
                // for it, so no button is ever a dead tap
                // (v0.1.20: a button that does nothing gets
                // removed, not left in place).
                val selectedTotal = selectedMeta.size +
                    selectedBasic.size + selectedComponents.size +
                    selectedPermissions.size + selectedBasicStrings.size +
                    selectedFilterChildren.size + selectedFilters.size
                if (selectedTotal > 0) {
                    // Labels for the basic-info numeric rows, read
                    // here (composable context), not inside the
                    // click callback below (that lambda is plain
                    // code).
                    val basicLabels = mapOf(
                        "versionCode" to stringResource(R.string.manifest_version_code),
                        "minSdk" to stringResource(R.string.manifest_min_sdk),
                        "targetSdk" to stringResource(R.string.manifest_target_sdk),
                        "compileSdk" to stringResource(R.string.manifest_compile_sdk),
                        "debuggable" to stringResource(R.string.manifest_debuggable)
                    )
                    // Labels for the basic-info string rows
                    // (v0.1.75): same place, same reason.
                    val basicStringLabels = mapOf(
                        "packageName" to stringResource(R.string.apk_package),
                        "versionName" to stringResource(R.string.apk_version),
                        "appLabel" to stringResource(R.string.apk_label)
                    )
                    // Both batches are built here, not inside the
                    // click callbacks, so the bar can hide a button
                    // whose batch would come out empty.
                    val barData = readyState.manifest.data
                    val valueItems = manifestBasicBatchItems(
                        barData, selectedBasic, basicLabels
                    ) + manifestBasicStringBatchItems(
                        barData, selectedBasicStrings, basicStringLabels
                    ) + manifestBatchItems(
                        barData, selectedMeta
                    ) + manifestComponentBatchItems(
                        barData, selectedComponents
                    ) + manifestPermissionBatchItems(
                        barData, selectedPermissions
                    )
                    val nameItems = manifestMetaDataNameBatchItems(
                        barData, selectedMeta
                    ) + manifestFilterChildBatchItems(
                        barData, selectedFilterChildren
                    )
                    val dataItems = manifestFilterDataBatchItems(
                        barData, selectedFilterChildren
                    )
                    // Batch add data (v0.1.80): the filters whose
                    // group-header circle is on, in manifest
                    // order; an empty list hides the button.
                    val addDataTargets = manifestFilterAddDataTargets(
                        barData, selectedFilters
                    )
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
                                    R.string.batch_edit_selected, selectedTotal
                                ),
                                fontSize = 14.sp
                            )
                            Spacer(Modifier.weight(1f))
                            if (valueItems.isNotEmpty()) {
                                // v0.1.112: greyed out while a
                                // write is running — the batch page
                                // saves back to the same file.
                                MtTextButton(
                                    stringResource(R.string.batch_edit),
                                    enabled = !writeBusy
                                ) {
                                    batchMetaItems = valueItems
                                }
                            }
                            if (nameItems.isNotEmpty()) {
                                MtTextButton(
                                    stringResource(R.string.batch_edit_names),
                                    enabled = !writeBusy
                                ) {
                                    batchMetaItems = nameItems
                                }
                            }
                            if (dataItems.isNotEmpty()) {
                                MtTextButton(
                                    stringResource(R.string.batch_edit_data),
                                    enabled = !writeBusy
                                ) {
                                    batchMetaItems = dataItems
                                }
                                MtTextButton(
                                    stringResource(R.string.batch_delete_data),
                                    enabled = !writeBusy
                                ) {
                                    showBatchDeleteData = true
                                }
                            }
                            if (addDataTargets.isNotEmpty()) {
                                MtTextButton(
                                    stringResource(R.string.batch_add_data),
                                    enabled = !writeBusy
                                ) {
                                    batchAddDataTargets = addDataTargets
                                }
                            }
                            MtTextButton(stringResource(R.string.cancel)) {
                                selectedMeta = emptySet()
                                selectedBasic = emptySet()
                                selectedComponents = emptySet()
                                selectedPermissions = emptySet()
                                selectedBasicStrings = emptySet()
                                selectedFilterChildren = emptySet()
                                selectedFilters = emptySet()
                            }
                        }
                    }
                    // Batch delete data (v0.1.80): the confirm
                    // dialog for the bottom bar's "batch delete
                    // data" button. It lives here, inside the bar
                    // block, so the data items are in scope. One
                    // tap deletes every selected data element; the
                    // journal records each one under the same key a
                    // single delete uses (v0.1.24), and restoring
                    // undoes the whole batch at once.
                    if (showBatchDeleteData) {
                        MtDialog(
                            onDismiss = { showBatchDeleteData = false },
                            title = stringResource(
                                R.string.batch_delete_data_title,
                                dataItems.size
                            ),
                            leftButton = {
                                MtTextButton(stringResource(R.string.cancel)) {
                                    showBatchDeleteData = false
                                }
                            },
                            rightButtons = {
                                MtTextButton(
                                    stringResource(R.string.manifest_filter_delete)
                                ) {
                                    showBatchDeleteData = false
                                    writeBusy = true
                                    noticeScope.launch(Dispatchers.IO) {
                                        try {
                                            val file = readyState.file
                                            deleteManifestBatchData(file, dataItems)
                                            try {
                                                val deleted = context.getString(
                                                    R.string.manifest_change_deleted
                                                )
                                                for (item in dataItems) {
                                                    recordRepackChange(
                                                        manifestChangesFile(file),
                                                        RepackChange(
                                                            RepackFile.MANIFEST,
                                                            "intentFilter:${item.componentName}:${item.filterIndex}:data:${item.oldValue}",
                                                            item.recordLabel ?: item.name,
                                                            item.oldValue,
                                                            deleted
                                                        )
                                                    )
                                                }
                                            } catch (_: Exception) {
                                            }
                                            withContext(Dispatchers.Main) {
                                                writeBusy = false
                                                reloadToken += 1
                                                selectedFilterChildren = emptySet()
                                                notice = R.string.manifest_filter_deleted
                                            }
                                        } catch (_: Exception) {
                                            withContext(Dispatchers.Main) {
                                                writeBusy = false
                                                notice = R.string.manifest_edit_failed
                                            }
                                        }
                                    }
                                }
                            }
                        ) {
                            Text(
                                text = stringResource(
                                    R.string.manifest_filter_delete_text
                                ),
                                fontSize = 14.sp
                            )
                        }
                    }
                }
                MtSnackbar(snack = snack, onDismiss = { snack = null })
            }
        }
    }
    if (showRestore && state is ManifestLoadState.Ready) {
        val ready = state
        MtDialog(
            onDismiss = { showRestore = false },
            title = stringResource(R.string.manifest_edit_restore),
            leftButton = {
                MtTextButton(stringResource(R.string.cancel)) { showRestore = false }
            },
            rightButtons = {
                MtTextButton(stringResource(R.string.confirm)) {
                    showRestore = false
                    writeBusy = true
                    noticeScope.launch(Dispatchers.IO) {
                        val ok = try {
                            val restored = restoreManifestBackup(ready.file)
                            if (restored) {
                                // Restore undoes every edit, so the
                                // change journal for this file goes
                                // too (v0.1.11).
                                clearRepackChanges(manifestChangesFile(ready.file))
                            }
                            restored
                        } catch (_: Exception) {
                            false
                        }
                        withContext(Dispatchers.Main) {
                            writeBusy = false
                            if (ok) {
                                reloadToken += 1
                                selectedMeta = emptySet()
                                selectedBasic = emptySet()
                                selectedComponents = emptySet()
                                selectedPermissions = emptySet()
                                selectedBasicStrings = emptySet()
                                selectedFilterChildren = emptySet()
                                selectedFilters = emptySet()
                                notice = R.string.manifest_edit_restored
                            } else {
                                notice = R.string.manifest_edit_restore_failed
                            }
                        }
                    }
                }
            }
        ) {
            Text(
                text = stringResource(R.string.manifest_edit_restore_confirm),
                fontSize = 14.sp
            )
        }
    }
}

@Composable
private fun ManifestContent(
    manifest: ManifestFile,
    modifier: Modifier = Modifier,
    /** v0.1.111: whether a direct write is running — while it is,
     *  every row button that starts a write is greyed out (same
     *  shape as DexViewer v0.1.110's busy pass-through). */
    busy: Boolean = false,
    /** Resolved reference values (v0.1.35): resource id -> the
     *  string it points at in resources.arsc. Rows look their
     *  "@0x..." up here; an empty map means "show the raw
     *  reference", exactly like before. */
    resolved: Map<Int, String> = emptyMap(),
    /** Batch selection (v0.1.70): (layer, component name, index) of
     *  the selected meta-data rows. Search results do not take
     *  part — only the rows in the list do. */
    selectedMeta: Set<Triple<String, String?, Int>> = emptySet(),
    onToggleMetaSelect: (Triple<String, String?, Int>) -> Unit = {},
    /** Batch selection (v0.1.71): field names of the selected
     *  basic-info numeric rows, and names of the selected
     *  component rows. Search results do not take part either. */
    selectedBasic: Set<String> = emptySet(),
    onToggleBasicSelect: (String) -> Unit = {},
    selectedComponents: Set<String> = emptySet(),
    onToggleComponentSelect: (String) -> Unit = {},
    /** Batch selection (v0.1.72): names of the selected
     *  permission rows. Search results do not take part either. */
    selectedPermissions: Set<String> = emptySet(),
    onTogglePermissionSelect: (String) -> Unit = {},
    /** Batch selection (v0.1.75): field names of the selected
     *  basic-info string rows ("packageName", "versionName",
     *  "appLabel"). Search results do not take part either. */
    selectedBasicStrings: Set<String> = emptySet(),
    onToggleBasicStringSelect: (String) -> Unit = {},
    /** Batch rename (v0.1.77): (filter target, child index) of the
     *  selected intent-filter child rows. Search results do not
     *  take part either. */
    selectedFilterChildren: Set<Pair<ManifestFilterTarget, Int>> = emptySet(),
    onToggleFilterChildSelect: (Pair<ManifestFilterTarget, Int>) -> Unit = {},
    /** Batch add data (v0.1.80): the intent-filters whose
     *  group-header circle is on. Search results do not take part
     *  either. */
    selectedFilters: Set<ManifestFilterTarget> = emptySet(),
    onToggleFilterSelect: (ManifestFilterTarget) -> Unit = {},
    onEdit: (ManifestEditTarget) -> Unit,
    onNumericEdit: (ManifestNumericEditTarget) -> Unit,
    onFilterEdit: (ManifestFilterEditTarget) -> Unit,
    /** Single meta-data name rename (v0.1.78): tapping a
     *  meta-data row's name opens the rename page. Search
     *  results do not take part either. */
    onRenameMetaDataName: (ManifestMetaDataNameEditTarget) -> Unit = {},
    onAddFilter: (ManifestComponentTarget, String, Int) -> Unit,
    onDeleteFilter: (ManifestFilterTarget, String, Int) -> Unit,
    onMoveFilterChild: (ManifestFilterTarget, String, Int, Boolean, String, String) -> Unit,
    onMoveFilter: (ManifestFilterTarget, String, Int, Boolean, String) -> Unit,
    onMoveMetaData: (ManifestMetaDataTarget, String, Int, Boolean, String) -> Unit,
    onDeleteComponent: (ManifestComponentTarget, String) -> Unit,
    onExportedChange: (ManifestComponentTarget, String, Boolean, () -> Unit) -> Unit,
    onAddExported: (ManifestComponentTarget, String, Boolean, () -> Unit) -> Unit,
    onDeleteMetaData: (ManifestMetaDataTarget, String, String) -> Unit,
    onAddMetaData: (ManifestMetaDataParentTarget, String) -> Unit,
    onAddComponent: () -> Unit
) {
    var query by remember { mutableStateOf("") }
    val expandedGroups = remember { mutableStateMapOf<String, Boolean>() }
    val shownCounts = remember { mutableStateMapOf<String, Int>() }
    // Which components have their intent-filter / meta-data detail
    // block open (v0.1.22). Page-local only: leaving the manifest
    // page clears it, nothing is saved to disk.
    val detailExpanded = remember { mutableStateMapOf<String, Boolean>() }
    val data = remember(manifest) { manifest.data }
    val groups = remember(manifest) { manifest.groups() }
    // Hoisted out of the branch below on purpose: a remember call must
    // run in the same order on every recomposition, and the search
    // branch comes and goes as the query is typed or cleared.
    // The resolver (v0.1.35) is just a map lookup: a row's "@0x..."
    // turns into its arsc value, an unknown id into null.
    val resolve: (Int) -> String? = { resolved[it] }
    val searchResults = remember(query, manifest, resolved) {
        if (query.isBlank()) emptyList()
        else manifest.searchEntries(query.trim(), SEARCH_LIMIT, resolve)
    }
    val debuggableText = data.basic.debuggable?.let {
        stringResource(if (it) R.string.manifest_yes else R.string.manifest_no)
    }
    val basicRows = remember(data.basic, debuggableText, resolved) {
        manifestBasicRows(data.basic, debuggableText, resolve)
    }
    val isEmpty = data.permissions.isEmpty() && groups.isEmpty() &&
        data.basic.packageName.isEmpty() && data.basic.versionName.isEmpty() &&
        data.applicationMetaData.isEmpty() && data.manifestMetaData.isEmpty()
    // Any selection anywhere puts every selectable row into select
    // mode (v0.1.71, extended v0.1.72, v0.1.75, v0.1.77, v0.1.80): tapping a
    // row's text toggles it instead of opening its single edit page.
    val anySelected = selectedMeta.isNotEmpty() ||
        selectedBasic.isNotEmpty() || selectedComponents.isNotEmpty() ||
        selectedPermissions.isNotEmpty() || selectedBasicStrings.isNotEmpty() ||
        selectedFilterChildren.isNotEmpty() || selectedFilters.isNotEmpty()
    Column(modifier.fillMaxSize()) {
        MtSearchField(
            value = query,
            onValueChange = { query = it },
            hint = stringResource(R.string.manifest_search_hint),
            modifier = Modifier.fillMaxWidth()
        )
        MtSummaryLine(
            text = stringResource(R.string.manifest_edit_hint)
        )
        if (isEmpty) {
            Box(
                Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = stringResource(R.string.manifest_empty),
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        } else if (query.isBlank()) {
            LazyColumn(Modifier.fillMaxSize()) {
                item {
                    Text(
                        text = stringResource(R.string.manifest_basic),
                        fontSize = 13.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(
                            start = 12.dp, end = 12.dp, top = 8.dp, bottom = 4.dp
                        )
                    )
                }
                for (row in basicRows) {
                    item {
                        ManifestBasicRow(
                            row = row, onEdit = onEdit,
                            onNumericEdit = onNumericEdit,
                            busy = busy,
                            // A numeric row is batch-selectable
                            // (v0.1.71); a string row is too
                            // (v0.1.75) — its field name is the
                            // selection key. A row with neither a
                            // numeric target nor a string target
                            // (a resource reference, a codename)
                            // has no circle and keeps opening its
                            // single edit page.
                            selected = (row.stringField != null &&
                                row.stringField in selectedBasicStrings) ||
                                (row.numericField != null &&
                                row.numericField in selectedBasic),
                            selectMode = anySelected,
                            onToggleSelect = row.stringField?.let { field ->
                                { onToggleBasicStringSelect(field) }
                            } ?: row.numericField?.let { field ->
                                { onToggleBasicSelect(field) }
                            }
                        )
                    }
                }
                // Top-level meta-data (v0.1.27): the application and
                // manifest elements' own entries, right below basic
                // info and above permissions, in manifest order.
                // The rows are clickable when the value can be
                // edited in place (v0.1.28), same as the meta-data
                // rows inside a component detail block; the name
                // is clickable too when it is a pool string
                // (v0.1.78), and opens the single rename page.
                item {
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = stringResource(R.string.manifest_app_meta_data),
                        fontSize = 13.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                    )
                }
                if (data.applicationMetaData.isEmpty()) {
                    item {
                        Text(
                            text = stringResource(R.string.manifest_no_meta_data),
                            fontSize = 13.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                        )
                    }
                } else {
                    items(data.applicationMetaData.size, key = { it }) { index ->
                        ManifestTopMetaDataRow(
                            data.applicationMetaData[index], "application",
                            index, onEdit, onNumericEdit, onDeleteMetaData,
                            busy = busy,
                            onRenameMetaDataName = onRenameMetaDataName,
                            siblingNames = data.applicationMetaData.map { it.name },
                            parentLabel = stringResource(R.string.manifest_app_meta_data),
                            resolve = resolve,
                            selected = Triple("application", null, index) in selectedMeta,
                            selectMode = anySelected,
                            onToggleSelect = {
                                onToggleMetaSelect(Triple("application", null, index))
                            },
                            // Move this entry one slot up or down
                            // (v0.1.69): shown whenever the row is
                            // shown — the top layers have no
                            // component gate, moving only needs the
                            // chunk positions — and greyed out at
                            // the ends, or next to an entry without
                            // recorded positions.
                            onMoveUp = {
                                onMoveMetaData(
                                    ManifestMetaDataTarget(
                                        "application", index = index
                                    ),
                                    "application", index, true,
                                    data.applicationMetaData[index].name
                                )
                            },
                            onMoveDown = {
                                onMoveMetaData(
                                    ManifestMetaDataTarget(
                                        "application", index = index
                                    ),
                                    "application", index, false,
                                    data.applicationMetaData[index].name
                                )
                            },
                            canMoveUp = index > 0 &&
                                data.applicationMetaData[index].isEditable &&
                                data.applicationMetaData[index - 1].isEditable,
                            canMoveDown = index < data.applicationMetaData.size - 1 &&
                                data.applicationMetaData[index].isEditable &&
                                data.applicationMetaData[index + 1].isEditable
                        )
                    }
                }
                // Add a meta-data entry (v0.1.30): one blue row
                // under the list (or under the "no meta-data" line),
                // only when the application element's end chunk was
                // seen; a truncated file leaves the row off.
                if (data.isMetaDataAddable("application")) {
                    item {
                        // stringResource is a @Composable call: it
                        // must run here, not inside the click
                        // callback below (that lambda is plain code).
                        val parentLabel =
                            stringResource(R.string.manifest_app_meta_data)
                        MtTextButton(
                            text = stringResource(R.string.manifest_meta_data_add),
                            // v0.1.112: greyed out while a write is
                            // running — the add page saves back to
                            // the same file. (busy, not writeBusy:
                            // this row lives in ManifestContent.)
                            enabled = !busy
                        ) {
                            onAddMetaData(
                                ManifestMetaDataParentTarget("application"),
                                parentLabel
                            )
                        }
                    }
                }
                item {
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = stringResource(R.string.manifest_manifest_meta_data),
                        fontSize = 13.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                    )
                }
                if (data.manifestMetaData.isEmpty()) {
                    item {
                        Text(
                            text = stringResource(R.string.manifest_no_meta_data),
                            fontSize = 13.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                        )
                    }
                } else {
                    items(data.manifestMetaData.size, key = { it }) { index ->
                        ManifestTopMetaDataRow(
                            data.manifestMetaData[index], "manifest",
                            index, onEdit, onNumericEdit, onDeleteMetaData,
                            busy = busy,
                            onRenameMetaDataName = onRenameMetaDataName,
                            siblingNames = data.manifestMetaData.map { it.name },
                            parentLabel = stringResource(R.string.manifest_manifest_meta_data),
                            resolve = resolve,
                            selected = Triple("manifest", null, index) in selectedMeta,
                            selectMode = anySelected,
                            onToggleSelect = {
                                onToggleMetaSelect(Triple("manifest", null, index))
                            },
                            // Move this entry one slot up or down
                            // (v0.1.69): same as the application
                            // group above.
                            onMoveUp = {
                                onMoveMetaData(
                                    ManifestMetaDataTarget(
                                        "manifest", index = index
                                    ),
                                    "manifest", index, true,
                                    data.manifestMetaData[index].name
                                )
                            },
                            onMoveDown = {
                                onMoveMetaData(
                                    ManifestMetaDataTarget(
                                        "manifest", index = index
                                    ),
                                    "manifest", index, false,
                                    data.manifestMetaData[index].name
                                )
                            },
                            canMoveUp = index > 0 &&
                                data.manifestMetaData[index].isEditable &&
                                data.manifestMetaData[index - 1].isEditable,
                            canMoveDown = index < data.manifestMetaData.size - 1 &&
                                data.manifestMetaData[index].isEditable &&
                                data.manifestMetaData[index + 1].isEditable
                        )
                    }
                }
                // Add a meta-data entry (v0.1.30): same row as the
                // application group above, for the manifest layer.
                if (data.isMetaDataAddable("manifest")) {
                    item {
                        // stringResource is a @Composable call: it
                        // must run here, not inside the click
                        // callback below (that lambda is plain code).
                        val parentLabel =
                            stringResource(R.string.manifest_manifest_meta_data)
                        MtTextButton(
                            text = stringResource(R.string.manifest_meta_data_add),
                            enabled = !busy
                        ) {
                            onAddMetaData(
                                ManifestMetaDataParentTarget("manifest"),
                                parentLabel
                            )
                        }
                    }
                }
                item {
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = stringResource(R.string.apk_permissions),
                        fontSize = 13.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                    )
                }
                if (data.permissions.isEmpty()) {
                    item {
                        Text(
                            text = stringResource(R.string.apk_no_permissions),
                            fontSize = 13.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                        )
                    }
                } else {
                    items(data.permissions, key = { it.name }) { permission ->
                        ManifestPermissionRow(
                            permission = permission,
                            onEdit = onEdit,
                            busy = busy,
                            selected = permission.name in selectedPermissions,
                            selectMode = anySelected,
                            onToggleSelect = {
                                onTogglePermissionSelect(permission.name)
                            }
                        )
                    }
                }
                item {
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = stringResource(R.string.manifest_components),
                        fontSize = 13.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                    )
                }
                items(groups, key = { "component:${it.type}" }) { group ->
                    ManifestGroupRow(
                        manifest = manifest,
                        group = group,
                        expandedGroups = expandedGroups,
                        shownCounts = shownCounts,
                        detailExpanded = detailExpanded,
                        busy = busy,
                        resolve = resolve,
                        selectedMeta = selectedMeta,
                        onToggleMetaSelect = onToggleMetaSelect,
                        selectedComponents = selectedComponents,
                        selectMode = anySelected,
                        onToggleComponentSelect = onToggleComponentSelect,
                        selectedFilterChildren = selectedFilterChildren,
                        onToggleFilterChildSelect = onToggleFilterChildSelect,
                        selectedFilters = selectedFilters,
                        onToggleFilterSelect = onToggleFilterSelect,
                        onEdit = onEdit,
                        onNumericEdit = onNumericEdit,
                        onFilterEdit = onFilterEdit,
                        onRenameMetaDataName = onRenameMetaDataName,
                        onAddFilter = onAddFilter,
                        onDeleteFilter = onDeleteFilter,
                        onMoveFilterChild = onMoveFilterChild,
                        onMoveFilter = onMoveFilter,
                        onMoveMetaData = onMoveMetaData,
                        onDeleteComponent = onDeleteComponent,
                        onExportedChange = onExportedChange,
                        onAddExported = onAddExported,
                        onDeleteMetaData = onDeleteMetaData,
                        onAddMetaData = onAddMetaData
                    )
                }
                // Add a whole new component (v0.1.32): one blue row
                // under the component groups, only when the
                // application element's end chunk was seen; a
                // truncated file leaves the row off.
                if (data.isComponentAddable()) {
                    item {
                        MtTextButton(
                            text = stringResource(R.string.manifest_component_add),
                            // v0.1.112: greyed out while a write is
                            // running — the add page saves back to
                            // the same file. (busy, not writeBusy:
                            // this row lives in ManifestContent.)
                            enabled = !busy
                        ) {
                            onAddComponent()
                        }
                    }
                }
            }
        } else {
            val results = searchResults
            LazyColumn(Modifier.fillMaxSize()) {
                items(results.size, key = { it }) { index ->
                    ManifestSearchRowView(
                        row = results[index], onEdit = onEdit,
                        onNumericEdit = onNumericEdit,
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
    }
}

/** One basic-info row. [editValue] is the value the edit page
 *  starts from (for the version row, just the version name) and
 *  [poolIndex] is null when the row cannot be edited. [numericField]
 *  / [numericValue] / [numericDataPos] describe the v0.1.9 numeric
 *  edit target instead: a row has either a pool index or a data
 *  position, never both. Plain data on purpose: it is built inside
 *  a LazyColumn content block, which is not a composable context,
 *  so it must not call stringResource itself. */
private data class ManifestBasicRowData(
    val labelRes: Int,
    val display: String,
    val editValue: String?,
    val poolIndex: Int?,
    val numericField: String? = null,
    val numericValue: Int? = null,
    val numericDataPos: Long? = null,
    /** The arsc value behind [display] (v0.1.35): non-null only
     *  when [display] is a "@0x..." reference that resolves. The
     *  row shows this as the main text and [display] underneath
     *  in small grey type, so the reference stays visible. */
    val resolved: String? = null,
    /** The batch-selection key of a string row (v0.1.75):
     *  "packageName", "versionName" or "appLabel". Null on a
     *  numeric row and on a string row that has no selectable
     *  value — the row data alone does not know whether the
     *  value is a pool string, so ManifestBasicRow checks the
     *  pool index and the edit value too. */
    val stringField: String? = null
)

private fun manifestBasicRows(
    basic: ManifestBasic,
    debuggableText: String?,
    resolve: (Int) -> String? = { null }
): List<ManifestBasicRowData> {
    val rows = ArrayList<ManifestBasicRowData>()
    if (basic.packageName.isNotEmpty()) {
        rows.add(
            ManifestBasicRowData(
                R.string.apk_package, basic.packageName,
                basic.packageName, basic.packagePoolIndex,
                stringField = "packageName"
            )
        )
    }
    if (basic.versionName.isNotEmpty() || basic.versionCode != 0) {
        val version = if (basic.versionName.isNotEmpty()) {
            basic.versionName + " (" + basic.versionCode + ")"
        } else {
            basic.versionCode.toString()
        }
        rows.add(
            ManifestBasicRowData(
                R.string.apk_version, version,
                if (basic.versionName.isNotEmpty()) basic.versionName else null,
                basic.versionNamePoolIndex,
                stringField = "versionName"
            )
        )
    }
    // The version code gets its own row (v0.1.9): the version row
    // above edits the version name, this one edits the number.
    basic.versionCodeDataPos?.let { dataPos ->
        rows.add(
            ManifestBasicRowData(
                R.string.manifest_version_code, basic.versionCode.toString(),
                null, null,
                numericField = "versionCode",
                numericValue = basic.versionCode,
                numericDataPos = dataPos
            )
        )
    }
    basic.minSdkVersion?.let {
        rows.add(
            ManifestBasicRowData(
                R.string.manifest_min_sdk, it.toString(), null, null,
                numericField = "minSdk",
                numericValue = it,
                numericDataPos = basic.minSdkDataPos
            )
        )
    }
    basic.targetSdkVersion?.let {
        rows.add(
            ManifestBasicRowData(
                R.string.manifest_target_sdk, it.toString(), null, null,
                numericField = "targetSdk",
                numericValue = it,
                numericDataPos = basic.targetSdkDataPos
            )
        )
    }
    basic.compileSdkVersion?.let {
        rows.add(
            ManifestBasicRowData(
                R.string.manifest_compile_sdk, it, null, null,
                numericField = "compileSdk",
                // Only an integer compile SDK can be edited; a
                // codename string has no number to type in.
                numericValue = it.toIntOrNull(),
                numericDataPos = basic.compileSdkDataPos
            )
        )
    }
    basic.appLabel?.let {
        rows.add(
            ManifestBasicRowData(
                R.string.apk_label, it, it, basic.appLabelPoolIndex,
                stringField = "appLabel"
            )
        )
    }
    debuggableText?.let {
        rows.add(
            ManifestBasicRowData(
                R.string.manifest_debuggable, it, null, null,
                numericField = "debuggable",
                numericValue = if (basic.debuggable == true) 1 else 0,
                numericDataPos = basic.debuggableDataPos
            )
        )
    }
    // A row whose display text is a resource reference shows its
    // arsc value as the main text (v0.1.35); the raw "@0x..." stays
    // as the small line underneath (ManifestBasicRow below).
    return rows.map { row ->
        row.copy(resolved = resolveReferenceText(row.display, resolve))
    }
}

@Composable
private fun ManifestBasicRow(
    row: ManifestBasicRowData,
    onEdit: (ManifestEditTarget) -> Unit,
    onNumericEdit: (ManifestNumericEditTarget) -> Unit,
    selected: Boolean = false,
    selectMode: Boolean = false,
    onToggleSelect: (() -> Unit)? = null,
    /** v0.1.112: whether a direct write is running — while it
     *  is, the row tap that opens the edit page is greyed out.
     *  In select mode the tap only toggles selection (no write),
     *  so it stays live. Kept last so the call site's positional
     *  arguments still bind. */
    busy: Boolean = false
) {
    val poolIndex = row.poolIndex
    val editValue = row.editValue
    // A numeric row is batch-selectable (v0.1.71); a string row
    // (package / version name / label) is too (v0.1.75) — but
    // only when its value really is a pool string: a label that
    // is a resource reference has a pool index of null and no
    // circle, exactly like the single edit page.
    val numericTarget = if (row.numericField != null && row.numericValue != null &&
        row.numericDataPos != null
    ) {
        ManifestNumericEditTarget(
            row.labelRes, row.numericField, row.numericValue,
            row.numericDataPos
        )
    } else {
        null
    }
    val stringTarget = row.stringField != null && poolIndex != null &&
        editValue != null
    val toggle = onToggleSelect
    // v0.1.81: the click lives on the outer row (padding BEFORE
    // clickable), so the whole row takes taps — before, the
    // clickable sat on the inner text and the 4dp strips above
    // and below plus the 12dp side margins were dead. The
    // selection circle stays its own inner tap target: an inner
    // clickable eats the tap first, the outer one never fires.
    // A row is clickable when it has an edit target: a pool string
    // (v0.1.8) or a fixed-size typed value with a recorded file
    // position (v0.1.9). Rows without either stay plain text.
    // In select mode a selectable row's text toggles instead of
    // opening its single edit page.
    // A when returning lambdas does not compile here (the
    // branches mix a bare function value with lambda literals
    // and the when infers Any?), so the click is picked with
    // plain if/else assignments instead — each assignment has
    // the declared (() -> Unit)? type to infer against.
    var rowClick: (() -> Unit)? = null
    if (selectMode && toggle != null &&
        (numericTarget != null || stringTarget)
    ) {
        rowClick = toggle
    } else if (!busy && poolIndex != null && editValue != null) {
        rowClick = { onEdit(ManifestEditTarget(row.labelRes, poolIndex, editValue)) }
    } else if (!busy && numericTarget != null) {
        rowClick = { onNumericEdit(numericTarget) }
    }
    val rowModifier = if (rowClick != null) {
        Modifier
            .fillMaxWidth()
            .padding(start = 12.dp, end = 12.dp, top = 4.dp, bottom = 4.dp)
            .clickable { rowClick() }
    } else {
        Modifier
            .fillMaxWidth()
            .padding(start = 12.dp, end = 12.dp, top = 4.dp, bottom = 4.dp)
    }
    Row(
        rowModifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (toggle != null && (numericTarget != null || stringTarget)) {
            BatchSelectCircle(selected = selected, onToggle = toggle)
            Spacer(Modifier.width(8.dp))
        }
        Row(Modifier.weight(1f)) {
            Text(
                text = stringResource(row.labelRes),
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(end = 8.dp)
            )
            // A resolved reference (v0.1.35): the real value is the
            // main text, the raw "@0x..." stays underneath in small
            // grey type. Anything else shows exactly like before.
            val resolved = row.resolved
            if (resolved != null) {
                Column {
                    Text(
                        text = resolved,
                        fontSize = 14.sp,
                        // v0.1.112: dim while a write is running
                        // (and the row tap is dead) — in select
                        // mode the tap still toggles, so it stays
                        // black.
                        color = if (busy && !selectMode) {
                            MaterialTheme.colorScheme.onSurfaceVariant
                        } else {
                            MaterialTheme.colorScheme.onSurface
                        }
                    )
                    Text(
                        text = row.display,
                        fontSize = 11.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            } else {
                Text(
                    text = row.display,
                    fontSize = 14.sp,
                    color = if (busy && !selectMode) {
                        MaterialTheme.colorScheme.onSurfaceVariant
                    } else {
                        MaterialTheme.colorScheme.onSurface
                    }
                )
            }
        }
    }
}

@Composable
private fun ManifestPermissionRow(
    permission: ManifestPermission,
    onEdit: (ManifestEditTarget) -> Unit,
    selected: Boolean = false,
    selectMode: Boolean = false,
    onToggleSelect: (() -> Unit)? = null,
    /** v0.1.112: whether a direct write is running — while it
     *  is, the row tap that opens the edit page is greyed out.
     *  In select mode the tap only toggles selection (no write),
     *  so it stays live. Kept last so the call site's positional
     *  arguments still bind. */
    busy: Boolean = false
) {
    val poolIndex = permission.poolIndex
    val toggle = onToggleSelect
    // v0.1.81: the click lives on the outer row (padding BEFORE
    // clickable), so the whole row takes taps — before, the
    // clickable sat on the inner text and the 2dp strips above
    // and below plus the 12dp side margins were dead. The
    // selection circle stays its own inner tap target.
    // A permission row is clickable when its name is a pool
    // string (v0.1.10); otherwise it stays plain text.
    // A when returning lambdas does not compile here (see the
    // basic-info row above), so the click is picked with plain
    // if assignments instead.
    var rowClick: (() -> Unit)? = null
    if (poolIndex != null) {
        if (selectMode && toggle != null) {
            rowClick = toggle
        } else if (!busy) {
            rowClick = {
                onEdit(
                    ManifestEditTarget(
                        R.string.manifest_permission_name, poolIndex,
                        permission.name
                    )
                )
            }
        }
    }
    val rowModifier = if (rowClick != null) {
        Modifier
            .fillMaxWidth()
            .padding(start = 12.dp, end = 12.dp, top = 2.dp, bottom = 2.dp)
            .clickable { rowClick() }
    } else {
        Modifier
            .fillMaxWidth()
            .padding(start = 12.dp, end = 12.dp, top = 2.dp, bottom = 2.dp)
    }
    Row(
        rowModifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Selection circle (v0.1.72): only on a row whose name
        // can be edited — a name that is not a pool string has
        // no circle and cannot be selected. Once anything is
        // selected, tapping the name toggles instead of opening
        // the single-row edit page.
        if (toggle != null && poolIndex != null) {
            BatchSelectCircle(selected = selected, onToggle = toggle)
            Spacer(Modifier.width(8.dp))
        }
        Text(
            text = permission.name,
            fontSize = 13.sp,
            // v0.1.112: dim while a write is running (and the row
            // tap is dead) — in select mode the tap still toggles,
            // so it stays black.
            color = if (busy && !selectMode) {
                MaterialTheme.colorScheme.onSurfaceVariant
            } else {
                MaterialTheme.colorScheme.onSurface
            },
            modifier = Modifier.weight(1f)
        )
    }
}

/** One top-level meta-data row (v0.1.27): "name = value", the
 *  same wording as the meta-data rows inside a component detail
 *  block. The row is clickable when its value can be edited in
 *  place (v0.1.28): a pool string opens the string edit page, a
 *  decimal integer or a boolean opens the numeric edit page; a
 *  resource reference, a float or a hex value stays plain text.
 *  [layer] is "application" or "manifest": the verify closure
 *  looks the entry up in that layer, so two layers with the same
 *  name never mix. The blue "删除" on the right (v0.1.29) deletes
 *  the whole entry after the same confirm dialog as deleting an
 *  intent-filter; it only shows when the entry has recorded
 *  positions. */
/** The selection circle at the head of a selectable meta-data row
 *  (v0.1.70): an empty grey circle when unselected, a blue circle
 *  with a white tick when selected. Tapping it always toggles the
 *  row. */
@Composable
private fun ManifestTopMetaDataRow(
    meta: ManifestMetaData,
    layer: String,
    index: Int,
    onEdit: (ManifestEditTarget) -> Unit,
    onNumericEdit: (ManifestNumericEditTarget) -> Unit,
    onDeleteMetaData: (ManifestMetaDataTarget, String, String) -> Unit,
    /** Single name rename (v0.1.78): tapping the name opens
     *  the rename page. [siblingNames] holds every name in
     *  this parent list (the row itself included — the row
     *  filters itself out); [parentLabel] is the parent's
     *  display name for the rename page. */
    onRenameMetaDataName: (ManifestMetaDataNameEditTarget) -> Unit = {},
    siblingNames: List<String> = emptyList(),
    parentLabel: String = "",
    resolve: (Int) -> String? = { null },
    selected: Boolean = false,
    selectMode: Boolean = false,
    onToggleSelect: (() -> Unit)? = null,
    onMoveUp: (() -> Unit)? = null,
    onMoveDown: (() -> Unit)? = null,
    canMoveUp: Boolean = false,
    canMoveDown: Boolean = false,
    /** v0.1.111: whether a direct write is running — while it is,
     *  the move and delete buttons below are greyed out. Kept last
     *  so the two call sites' positional arguments still bind. */
    busy: Boolean = false
) {
    var showDelete by remember { mutableStateOf(false) }
    val stringTarget = topMetaDataStringTarget(meta)
    val numericTarget = topMetaDataNumericTarget(meta, layer)
    // A resolved reference (v0.1.35): "name = real value" on the
    // main line, the raw "@0x..." underneath in small grey type.
    // Unresolved, the row shows exactly like before.
    val resolved = resolveReferenceText(meta.value, resolve)
    val toggle = onToggleSelect
    val selectable = stringTarget != null || numericTarget != null ||
        meta.namePoolIndex != null
    // The value edit (v0.1.84): the row's main action, used by the
    // value span, by taps on unannotated text, and by the outer
    // row click below.
    var valueClick: (() -> Unit)? = null
    // v0.1.112: while a write is running the value / name taps
    // that open an edit page stay shut — the inner ClickableText
    // spans and the outer row click share these two callbacks,
    // so guarding them here closes both layers at once. In
    // select mode the row tap only toggles (the spans are not
    // rendered), so nothing here needs a select-mode carve-out.
    if (!busy && stringTarget != null) {
        valueClick = { onEdit(stringTarget) }
    } else if (!busy && numericTarget != null) {
        valueClick = { onNumericEdit(numericTarget) }
    }
    // The name rename (v0.1.78, factored out in v0.1.84 so the
    // name span and the outer row click share it): the target is
    // built exactly as the ClickableText used to build it inline.
    var renameClick: (() -> Unit)? = null
    val namePool = meta.namePoolIndex
    if (!busy && namePool != null) {
        renameClick = {
            onRenameMetaDataName(
                ManifestMetaDataNameEditTarget(
                    ManifestMetaDataTarget(layer, index = index),
                    meta.name,
                    siblingNames.filterIndexed { i, _ -> i != index },
                    parentLabel,
                    namePool
                )
            )
        }
    }
    // v0.1.84: the click lives on the outer row (padding BEFORE
    // clickable), so the whole row takes taps — before, only the
    // name/value spans inside the ClickableText did, and the 2dp
    // strips above and below plus the 12dp side margins were dead.
    // The two entries stay separate: a tap on a span is eaten by
    // the inner ClickableText first and opens its own page; only
    // taps outside the spans fall through to this row click, which
    // runs the row's main action (value edit, or rename when the
    // value cannot be edited). In select mode it toggles instead.
    // A when returning lambdas does not compile here (the branches
    // mix a bare function value with lambda literals — see the
    // basic-info row above), so the click is picked with plain
    // if/else assignments instead.
    var rowClick: (() -> Unit)? = null
    if (selectMode && toggle != null && selectable) {
        rowClick = toggle
    } else if (valueClick != null) {
        rowClick = valueClick
    } else if (renameClick != null) {
        rowClick = renameClick
    }
    val rowModifier = if (rowClick != null) {
        Modifier
            .fillMaxWidth()
            .padding(start = 12.dp, end = 12.dp, top = 2.dp, bottom = 2.dp)
            .clickable { rowClick() }
    } else {
        Modifier
            .fillMaxWidth()
            .padding(start = 12.dp, end = 12.dp, top = 2.dp, bottom = 2.dp)
    }
    Row(
        rowModifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Selection circle (v0.1.70, extended v0.1.77): on a row
        // whose value can be edited, or whose name can be renamed
        // — a resource reference, a float or a hex value has no
        // value circle, but its name can still be batch-renamed
        // (v0.1.77). Once anything is selected, tapping the text
        // toggles instead of opening the single-row edit page.
        if (toggle != null && selectable) {
            BatchSelectCircle(selected = selected, onToggle = toggle)
            Spacer(Modifier.width(8.dp))
        }
        // Modifier.weight only resolves inside the Row's scope, so
        // the text modifier is built here, not before the Row.
        val textModifier = when {
            selectMode && toggle != null && selectable -> Modifier
                .weight(1f)
                .clickable { toggle() }
            else -> Modifier.weight(1f)
        }
        Column(modifier = textModifier) {
            if (selectMode && toggle != null && selectable) {
                Text(
                    text = meta.name + " = " + (resolved ?: meta.value),
                    fontSize = 13.sp
                )
            } else {
                // The name and the value are separate tap targets
                // (v0.1.78): tapping the name opens the single
                // rename page, tapping "= value" opens the value
                // edit page — the text itself stays one flow, so
                // long names and values wrap exactly like before.
                val annotated = buildAnnotatedString {
                    val poolIndex = meta.namePoolIndex
                    if (poolIndex != null) {
                        pushStringAnnotation("name", "name")
                    }
                    append(meta.name)
                    if (poolIndex != null) {
                        pop()
                    }
                    append(" = ")
                    if (stringTarget != null || numericTarget != null) {
                        pushStringAnnotation("value", "value")
                    }
                    append(resolved ?: meta.value)
                    if (stringTarget != null || numericTarget != null) {
                        pop()
                    }
                }
                ClickableText(
                    text = annotated,
                    style = TextStyle(
                        fontSize = 13.sp,
                        // v0.1.112: dim while a write is running
                        // (and the name / value taps are dead).
                        color = if (busy) {
                            MaterialTheme.colorScheme.onSurfaceVariant
                        } else {
                            MaterialTheme.colorScheme.onSurface
                        }
                    ),
                    onClick = { offset ->
                        val tag = annotated.getStringAnnotations(
                            offset, offset
                        ).firstOrNull()?.tag
                        if (tag == "name") {
                            renameClick?.invoke()
                        } else if (tag == "value") {
                            valueClick?.invoke()
                        } else {
                            // v0.1.84: taps on the " = " and on a
                            // name that cannot be renamed land here —
                            // the row's main action, editing the
                            // value. The two entries stay separate:
                            // the name span still renames.
                            valueClick?.invoke()
                        }
                    }
                )
            }
            if (resolved != null) {
                Text(
                    text = meta.value,
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        // Move this entry up or down (v0.1.69): two small blue
        // buttons at the end of the row, greyed out at the ends
        // of the list. They are their own click targets — a tap
        // on one moves the row instead of opening the edit page
        // — and they show even when the row itself is not
        // clickable (moving needs only chunk positions).
        if (onMoveUp != null && onMoveDown != null) {
            MtTextButton(
                text = stringResource(R.string.manifest_filter_move_up),
                enabled = canMoveUp && !busy
            ) { onMoveUp() }
            MtTextButton(
                text = stringResource(R.string.manifest_filter_move_down),
                enabled = canMoveDown && !busy
            ) { onMoveDown() }
        }
        if (meta.isEditable) {
            MtTextButton(
                text = stringResource(R.string.delete),
                enabled = !busy
            ) {
                showDelete = true
            }
        }
    }
    if (showDelete) {
        ManifestMetaDataDeleteDialog(
            onDismiss = { showDelete = false },
            onConfirm = {
                showDelete = false
                onDeleteMetaData(
                    ManifestMetaDataTarget(layer, index = index),
                    meta.name, meta.value
                )
            }
        )
    }
}

/** The confirm dialog for deleting one meta-data entry (v0.1.29):
 *  the same wording and buttons as deleting one action or a whole
 *  intent-filter — the dialog lives in the row, the write happens
 *  in the caller. */
@Composable
private fun ManifestMetaDataDeleteDialog(
    onDismiss: () -> Unit,
    onConfirm: () -> Unit
) {
    MtDialog(
        onDismiss = onDismiss,
        title = stringResource(
            R.string.manifest_filter_delete_title,
            stringResource(R.string.manifest_meta_data)
        ),
        leftButton = {
            MtTextButton(stringResource(R.string.cancel)) { onDismiss() }
        },
        rightButtons = {
            MtTextButton(stringResource(R.string.manifest_filter_delete)) {
                onConfirm()
            }
        }
    ) {
        Text(
            text = stringResource(R.string.manifest_filter_delete_text),
            fontSize = 14.sp
        )
    }
}

@Composable
private fun ManifestGroupRow(
    manifest: ManifestFile,
    group: ManifestGroup,
    expandedGroups: MutableMap<String, Boolean>,
    shownCounts: MutableMap<String, Int>,
    detailExpanded: MutableMap<String, Boolean>,
    /** v0.1.111: whether a direct write is running — passed
     *  through to the component rows below. */
    busy: Boolean = false,
    resolve: (Int) -> String? = { null },
    selectedMeta: Set<Triple<String, String?, Int>> = emptySet(),
    onToggleMetaSelect: (Triple<String, String?, Int>) -> Unit = {},
    /** Batch selection (v0.1.71): names of the selected component
     *  rows, and whether any selection anywhere is active. */
    selectedComponents: Set<String> = emptySet(),
    selectMode: Boolean = false,
    onToggleComponentSelect: (String) -> Unit = {},
    /** Batch rename (v0.1.77): (filter target, child index) of the
     *  selected intent-filter child rows. */
    selectedFilterChildren: Set<Pair<ManifestFilterTarget, Int>> = emptySet(),
    onToggleFilterChildSelect: (Pair<ManifestFilterTarget, Int>) -> Unit = {},
    /** Batch add data (v0.1.80): the intent-filters whose
     *  group-header circle is on. */
    selectedFilters: Set<ManifestFilterTarget> = emptySet(),
    onToggleFilterSelect: (ManifestFilterTarget) -> Unit = {},
    onEdit: (ManifestEditTarget) -> Unit,
    onNumericEdit: (ManifestNumericEditTarget) -> Unit,
    onFilterEdit: (ManifestFilterEditTarget) -> Unit,
    /** Single meta-data name rename (v0.1.78): tapping a
     *  meta-data row's name opens the rename page. */
    onRenameMetaDataName: (ManifestMetaDataNameEditTarget) -> Unit = {},
    onAddFilter: (ManifestComponentTarget, String, Int) -> Unit,
    onDeleteFilter: (ManifestFilterTarget, String, Int) -> Unit,
    onMoveFilterChild: (ManifestFilterTarget, String, Int, Boolean, String, String) -> Unit,
    onMoveFilter: (ManifestFilterTarget, String, Int, Boolean, String) -> Unit,
    onMoveMetaData: (ManifestMetaDataTarget, String, Int, Boolean, String) -> Unit,
    onDeleteComponent: (ManifestComponentTarget, String) -> Unit,
    onExportedChange: (ManifestComponentTarget, String, Boolean, () -> Unit) -> Unit,
    onAddExported: (ManifestComponentTarget, String, Boolean, () -> Unit) -> Unit,
    onDeleteMetaData: (ManifestMetaDataTarget, String, String) -> Unit,
    onAddMetaData: (ManifestMetaDataParentTarget, String) -> Unit
) {
    val key = "component:${group.type}"
    val expanded = expandedGroups[key] == true
    MtGroupHeader(
        title = group.type,
        countText = stringResource(
            R.string.manifest_entry_count, group.components.size
        ),
        expanded = expanded,
        onClick = { expandedGroups[key] = !expanded }
    )
    if (expanded) {
        val shown = shownCounts[key] ?: PAGE_SIZE
        for (component in manifest.componentsInGroup(group, 0, shown)) {
            val detailKey = "$key:${component.name}"
            ManifestComponentRow(
                component = component,
                groupType = group.type,
                detailOpen = detailExpanded[detailKey] == true,
                onToggleDetail = {
                    detailExpanded[detailKey] = detailExpanded[detailKey] != true
                },
                resolve = resolve,
                busy = busy,
                selectedMeta = selectedMeta,
                onToggleMetaSelect = onToggleMetaSelect,
                selected = component.name in selectedComponents,
                selectMode = selectMode,
                onToggleSelect = { onToggleComponentSelect(component.name) },
                selectedFilterChildren = selectedFilterChildren,
                onToggleFilterChildSelect = onToggleFilterChildSelect,
                selectedFilters = selectedFilters,
                onToggleFilterSelect = onToggleFilterSelect,
                onEdit = onEdit,
                onNumericEdit = onNumericEdit,
                onFilterEdit = onFilterEdit,
                onRenameMetaDataName = onRenameMetaDataName,
                onAddFilter = onAddFilter,
                onDeleteFilter = onDeleteFilter,
                onMoveFilterChild = onMoveFilterChild,
                onMoveFilter = onMoveFilter,
                onMoveMetaData = onMoveMetaData,
                onDeleteComponent = onDeleteComponent,
                onExportedChange = onExportedChange,
                onAddExported = onAddExported,
                onDeleteMetaData = onDeleteMetaData,
                onAddMetaData = onAddMetaData
            )
        }
        if (group.components.size > shown) {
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

@Composable
private fun ManifestComponentRow(
    component: ManifestComponent,
    groupType: String,
    detailOpen: Boolean,
    onToggleDetail: () -> Unit,
    /** v0.1.111: whether a direct write is running — passed
     *  through to the detail block below. */
    busy: Boolean = false,
    resolve: (Int) -> String? = { null },
    selectedMeta: Set<Triple<String, String?, Int>> = emptySet(),
    onToggleMetaSelect: (Triple<String, String?, Int>) -> Unit = {},
    /** Batch selection (v0.1.71): this component row's selected
     *  state, whether any selection anywhere is active, and the
     *  toggle for it. Only a row with a pool index can be
     *  selected (v0.1.10). */
    selected: Boolean = false,
    selectMode: Boolean = false,
    onToggleSelect: (() -> Unit)? = null,
    /** Batch rename (v0.1.77): (filter target, child index) of the
     *  selected intent-filter child rows of this component. */
    selectedFilterChildren: Set<Pair<ManifestFilterTarget, Int>> = emptySet(),
    onToggleFilterChildSelect: (Pair<ManifestFilterTarget, Int>) -> Unit = {},
    /** Batch add data (v0.1.80): the intent-filters whose
     *  group-header circle is on. */
    selectedFilters: Set<ManifestFilterTarget> = emptySet(),
    onToggleFilterSelect: (ManifestFilterTarget) -> Unit = {},
    onEdit: (ManifestEditTarget) -> Unit,
    onNumericEdit: (ManifestNumericEditTarget) -> Unit,
    onFilterEdit: (ManifestFilterEditTarget) -> Unit,
    /** Single meta-data name rename (v0.1.78): tapping a
     *  meta-data row's name opens the rename page. */
    onRenameMetaDataName: (ManifestMetaDataNameEditTarget) -> Unit = {},
    onAddFilter: (ManifestComponentTarget, String, Int) -> Unit,
    onDeleteFilter: (ManifestFilterTarget, String, Int) -> Unit,
    onMoveFilterChild: (ManifestFilterTarget, String, Int, Boolean, String, String) -> Unit,
    onMoveFilter: (ManifestFilterTarget, String, Int, Boolean, String) -> Unit,
    onMoveMetaData: (ManifestMetaDataTarget, String, Int, Boolean, String) -> Unit,
    onDeleteComponent: (ManifestComponentTarget, String) -> Unit,
    onExportedChange: (ManifestComponentTarget, String, Boolean, () -> Unit) -> Unit,
    onAddExported: (ManifestComponentTarget, String, Boolean, () -> Unit) -> Unit,
    onDeleteMetaData: (ManifestMetaDataTarget, String, String) -> Unit,
    onAddMetaData: (ManifestMetaDataParentTarget, String) -> Unit
) {
    val poolIndex = component.poolIndex
    // Every component row shows the expand arrow (v0.1.25): the
    // detail block is the only place a new intent-filter can be
    // added, and a component with no filter and no meta-data
    // previously had no arrow at all. A component with nothing in
    // it opens a detail block holding just the add row.
    Column(Modifier.fillMaxWidth()) {
        val toggle = onToggleSelect
        // v0.1.81: the click lives on the outer row (padding
        // BEFORE clickable), so the whole row takes taps — before,
        // the clickable sat on the name text alone and the 8dp
        // strips above and below were dead. The arrow on the
        // right still opens the detail block and the circle still
        // toggles selection: inner tap targets eat the tap first,
        // so the clicks never fight each other. The "入口" mark
        // used to be plain text; it is now inside the clickable
        // row and opens the same rename page as the name.
        // A when returning lambdas does not compile here (see the
        // basic-info row above), so the click is picked with plain
        // if assignments instead.
        var nameClick: (() -> Unit)? = null
        if (poolIndex != null) {
            if (selectMode && toggle != null) {
                nameClick = toggle
            } else if (!busy) {
                nameClick = {
                    onEdit(
                        ManifestEditTarget(
                            R.string.manifest_component_name, poolIndex,
                            component.name
                        )
                    )
                }
            }
        }
        val rowModifier = if (nameClick != null) {
            Modifier
                .fillMaxWidth()
                .padding(start = 24.dp, end = 12.dp, top = 8.dp, bottom = 8.dp)
                .clickable { nameClick() }
        } else {
            Modifier
                .fillMaxWidth()
                .padding(start = 24.dp, end = 12.dp, top = 8.dp, bottom = 8.dp)
        }
        Row(
            rowModifier,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Selection circle (v0.1.71): only on a row whose name
            // can be edited — a name that is not a pool string has
            // no circle and cannot be selected. Once anything is
            // selected, tapping the name toggles instead of opening
            // the single-row edit page.
            if (toggle != null && poolIndex != null) {
                BatchSelectCircle(selected = selected, onToggle = toggle)
                Spacer(Modifier.width(8.dp))
            }
            Text(
                text = component.name,
                fontSize = 14.sp,
                // v0.1.112: dim while a write is running (and the
                // name tap is dead) — in select mode the tap still
                // toggles, so it stays black.
                color = if (busy && !selectMode) {
                    MaterialTheme.colorScheme.onSurfaceVariant
                } else {
                    MaterialTheme.colorScheme.onSurface
                },
                modifier = Modifier.weight(1f)
            )
            if (component.isLauncher) {
                Text(
                    text = stringResource(R.string.manifest_launcher),
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(start = 8.dp)
                )
            }
            IconButton(
                onClick = onToggleDetail,
                modifier = Modifier.size(32.dp)
            ) {
                Icon(
                    if (detailOpen) Icons.Filled.KeyboardArrowDown
                    else Icons.Filled.KeyboardArrowRight,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        if (detailOpen) {
            ManifestComponentDetail(
                component = component,
                groupType = groupType,
                resolve = resolve,
                busy = busy,
                selectedMeta = selectedMeta,
                onToggleMetaSelect = onToggleMetaSelect,
                selectMode = selectMode,
                selectedFilterChildren = selectedFilterChildren,
                onToggleFilterChildSelect = onToggleFilterChildSelect,
                selectedFilters = selectedFilters,
                onToggleFilterSelect = onToggleFilterSelect,
                onEdit = onEdit,
                onNumericEdit = onNumericEdit,
                onFilterEdit = onFilterEdit,
                onRenameMetaDataName = onRenameMetaDataName,
                onAddFilter = onAddFilter,
                onDeleteFilter = onDeleteFilter,
                onMoveFilterChild = onMoveFilterChild,
                onMoveFilter = onMoveFilter,
                onMoveMetaData = onMoveMetaData,
                onDeleteComponent = onDeleteComponent,
                onExportedChange = onExportedChange,
                onAddExported = onAddExported,
                onDeleteMetaData = onDeleteMetaData,
                onAddMetaData = onAddMetaData
            )
        }
    }
}

/** The intent-filter / meta-data block under one component
 *  (v0.1.22): filters first, then meta-data, then one "add
 *  intent-filter" row (v0.1.25). A meta-data row is clickable
 *  when its value can be edited in place (v0.1.23): a pool string
 *  opens the string edit page, a decimal integer or a boolean
 *  opens the numeric edit page; a resource reference, a float or
 *  a hex value stays plain text. Its name is clickable too when
 *  the name is a pool string (v0.1.78): tapping the name opens
 *  the single rename page. An intent-filter row is
 *  clickable when its element can be edited structurally
 *  (v0.1.24): an action / category opens the name edit page, a
 *  data element opens the data edit page; each filter also gets
 *  three "add" rows underneath. */
@Composable
private fun ManifestComponentDetail(
    component: ManifestComponent,
    groupType: String,
    resolve: (Int) -> String? = { null },
    /** v0.1.111: whether a direct write is running — while it is,
     *  every button below that starts a write is greyed out. */
    busy: Boolean = false,
    selectedMeta: Set<Triple<String, String?, Int>> = emptySet(),
    onToggleMetaSelect: (Triple<String, String?, Int>) -> Unit = {},
    /** Whether any selection anywhere is active (v0.1.71): in
     *  select mode a meta-data row's text toggles it instead of
     *  opening its single edit page. */
    selectMode: Boolean = false,
    /** Batch rename (v0.1.77): (filter target, child index) of the
     *  selected intent-filter child rows of this component. */
    selectedFilterChildren: Set<Pair<ManifestFilterTarget, Int>> = emptySet(),
    onToggleFilterChildSelect: (Pair<ManifestFilterTarget, Int>) -> Unit = {},
    /** Batch add data (v0.1.80): the intent-filters whose
     *  group-header circle is on. */
    selectedFilters: Set<ManifestFilterTarget> = emptySet(),
    onToggleFilterSelect: (ManifestFilterTarget) -> Unit = {},
    onEdit: (ManifestEditTarget) -> Unit,
    onNumericEdit: (ManifestNumericEditTarget) -> Unit,
    onFilterEdit: (ManifestFilterEditTarget) -> Unit,
    /** Single meta-data name rename (v0.1.78): tapping a
     *  meta-data row's name opens the rename page. */
    onRenameMetaDataName: (ManifestMetaDataNameEditTarget) -> Unit = {},
    onAddFilter: (ManifestComponentTarget, String, Int) -> Unit,
    onDeleteFilter: (ManifestFilterTarget, String, Int) -> Unit,
    onMoveFilterChild: (ManifestFilterTarget, String, Int, Boolean, String, String) -> Unit,
    onMoveFilter: (ManifestFilterTarget, String, Int, Boolean, String) -> Unit,
    onMoveMetaData: (ManifestMetaDataTarget, String, Int, Boolean, String) -> Unit,
    onDeleteComponent: (ManifestComponentTarget, String) -> Unit,
    onExportedChange: (ManifestComponentTarget, String, Boolean, () -> Unit) -> Unit,
    onAddExported: (ManifestComponentTarget, String, Boolean, () -> Unit) -> Unit,
    onDeleteMetaData: (ManifestMetaDataTarget, String, String) -> Unit,
    onAddMetaData: (ManifestMetaDataParentTarget, String) -> Unit
) {
    // Which filter's delete dialog is open, if any (v0.1.26).
    var deleteFilterIndex by remember { mutableStateOf<Int?>(null) }
    // Whether this whole component's delete dialog is open (v0.1.31).
    var showDeleteComponent by remember { mutableStateOf(false) }
    // Whether an exported flip is being written (v0.1.33): the
    // switch stays disabled until the write finishes, on success
    // and on failure alike.
    var exportedSaving by remember { mutableStateOf(false) }
    // Whether the add-exported dialog is open (v0.1.34).
    var showAddExported by remember { mutableStateOf(false) }
    Column(
        Modifier
            .fillMaxWidth()
            .padding(start = 24.dp, end = 12.dp, bottom = 8.dp)
    ) {
        // The exported switch (v0.1.33): the first row in the
        // detail block, only when the component declares exported
        // as a boolean with a recorded file position. Flipping it
        // writes in place right away (no edit page, no confirm —
        // the switch itself is the edit). A component without the
        // attribute shows the add-exported row below instead.
        if (component.isExportedEditable) {
            // stringResource is a @Composable call: it must run
            // here, not inside the callback below (that lambda is
            // plain code).
            val recordLabel = "${component.name.substringAfterLast('.')} · " +
                stringResource(R.string.manifest_component_exported)
            Row(
                Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = stringResource(R.string.manifest_component_exported),
                    fontSize = 15.sp,
                    modifier = Modifier.weight(1f)
                )
                Text(
                    text = stringResource(
                        if (component.exported == true) R.string.manifest_yes
                        else R.string.manifest_no
                    ),
                    fontSize = 13.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(end = 12.dp)
                )
                Switch(
                    checked = component.exported == true,
                    onCheckedChange = { newValue ->
                        if (!exportedSaving) {
                            exportedSaving = true
                            onExportedChange(
                                ManifestComponentTarget(groupType, component.name),
                                recordLabel,
                                newValue
                            ) { exportedSaving = false }
                        }
                    },
                    enabled = !exportedSaving && !busy
                )
            }
        }
        // Add an exported attribute (v0.1.34): a component that
        // does not declare exported shows no switch (v0.1.33),
        // only this blue row. Tapping it opens a dialog to pick
        // on or off; the write happens in the caller like the
        // switch flip above. A truncated file leaves the row off.
        // The two rows never appear together.
        if (component.exported == null && component.isEditable) {
            // stringResource is a @Composable call: it must run
            // here, not inside the callback below (that lambda is
            // plain code).
            val recordLabel = "${component.name.substringAfterLast('.')} · " +
                stringResource(R.string.manifest_component_exported)
            MtTextButton(
                text = stringResource(R.string.manifest_component_add_exported),
                enabled = !exportedSaving && !busy
            ) { showAddExported = true }
            if (showAddExported) {
                MtDialog(
                    onDismiss = { showAddExported = false },
                    title = stringResource(R.string.manifest_component_add_exported),
                    leftButton = {
                        MtTextButton(stringResource(R.string.cancel)) {
                            showAddExported = false
                        }
                    },
                    rightButtons = {
                        MtTextButton(stringResource(R.string.manifest_exported_on)) {
                            showAddExported = false
                            exportedSaving = true
                            onAddExported(
                                ManifestComponentTarget(groupType, component.name),
                                recordLabel,
                                true
                            ) { exportedSaving = false }
                        }
                        MtTextButton(stringResource(R.string.manifest_exported_off)) {
                            showAddExported = false
                            exportedSaving = true
                            onAddExported(
                                ManifestComponentTarget(groupType, component.name),
                                recordLabel,
                                false
                            ) { exportedSaving = false }
                        }
                    }
                ) {
                    Text(
                        text = stringResource(
                            R.string.manifest_component_add_exported_text
                        ),
                        fontSize = 14.sp
                    )
                }
            }
        }
        component.intentFilters.forEachIndexed { index, filter ->
            val header = if (component.intentFilters.size == 1) {
                stringResource(R.string.manifest_intent_filter)
            } else {
                stringResource(
                    R.string.manifest_intent_filter_numbered, index + 1
                )
            }
            val shortName = component.name.substringAfterLast('.')
            val componentLabel = "$shortName · $header"
            // Group header on the left, "move this filter up /
            // down" and "delete this intent-filter" in blue on
            // the right (v0.1.26 for the delete, v0.1.68 for the
            // move). Only when the filter is editable (a
            // truncated file leaves the row off); a component
            // with a single filter shows both move buttons
            // greyed out.
            Row(
                Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Selection circle for the batch add (v0.1.80):
                // on a filter that can take a new data element.
                // The circle selects the filter itself, not its
                // children; the bottom bar's "batch add data"
                // button adds one new data element to each
                // selected filter. A filter that is not editable
                // gets no circle.
                if (filter.isEditable) {
                    val filterTarget = ManifestFilterTarget(
                        groupType, component.name, index
                    )
                    BatchSelectCircle(
                        selected = filterTarget in selectedFilters,
                        onToggle = { onToggleFilterSelect(filterTarget) }
                    )
                    Spacer(Modifier.width(8.dp))
                }
                Text(
                    text = header,
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier
                        .weight(1f)
                        .padding(top = 4.dp)
                )
                if (filter.isEditable) {
                    MtTextButton(
                        text = stringResource(R.string.manifest_filter_move_up),
                        enabled = component.intentFilters.size > 1 && index > 0 &&
                            !busy
                    ) {
                        onMoveFilter(
                            ManifestFilterTarget(
                                groupType, component.name, index
                            ),
                            componentLabel, index, true,
                            filter.children.firstOrNull()?.value ?: ""
                        )
                    }
                    MtTextButton(
                        text = stringResource(R.string.manifest_filter_move_down),
                        enabled = component.intentFilters.size > 1 &&
                            index < component.intentFilters.size - 1 && !busy
                    ) {
                        onMoveFilter(
                            ManifestFilterTarget(
                                groupType, component.name, index
                            ),
                            componentLabel, index, false,
                            filter.children.firstOrNull()?.value ?: ""
                        )
                    }
                    MtTextButton(
                        text = stringResource(R.string.manifest_filter_delete_filter),
                        enabled = !busy
                    ) { deleteFilterIndex = index }
                }
            }
            // Children in manifest order, not grouped: the order
            // in the file is the order on screen.
            var actionOrdinal = 0
            var categoryOrdinal = 0
            var dataOrdinal = 0
            filter.children.forEachIndexed { childIndex, child ->
                val labelRes = when (child.kind) {
                    "action" -> R.string.manifest_filter_action
                    "category" -> R.string.manifest_filter_category
                    else -> R.string.manifest_filter_data
                }
                val ordinal = when (child.kind) {
                    "action" -> actionOrdinal++
                    "category" -> categoryOrdinal++
                    else -> dataOrdinal++
                }
                // A row is clickable when the filter and the child
                // both have recorded chunk positions; an action /
                // category also needs its name to be a pool string
                // (a reference-typed name cannot be renamed).
                val editable = filter.isEditable &&
                    child.startPos >= 0 && child.endPos >= 0 &&
                    (child.kind == "data" ||
                        (child.namePoolIndex != null && child.nameDataPos != null))
                // Selection circle (v0.1.77, extended v0.1.79):
                // on an action / category row whose name can be
                // renamed, and on a data row — a data row has no
                // name to rename, so its circle selects the whole
                // attribute set for a batch data rewrite instead.
                // Once anything is selected, tapping the row
                // toggles it instead of opening its single edit
                // page.
                val childKey = ManifestFilterTarget(
                    groupType, component.name, index
                ) to childIndex
                val nameSelectable = child.kind != "data" &&
                    child.namePoolIndex != null && child.nameDataPos != null
                val dataSelectable = child.kind == "data"
                ManifestFilterLine(
                    labelRes = labelRes, value = child.value,
                    busy = busy,
                    selected = childKey in selectedFilterChildren,
                    selectMode = selectMode,
                    onToggleSelect = if (nameSelectable || dataSelectable) {
                        { onToggleFilterChildSelect(childKey) }
                    } else {
                        null
                    },
                    onClick = if (editable) {
                        {
                            val target = ManifestFilterTarget(
                                groupType, component.name, index
                            )
                            if (child.kind == "data") {
                                onFilterEdit(
                                    ManifestFilterEditTarget(
                                        target, "data", ordinal, null,
                                        child.dataAttrs,
                                        filter.data.filterIndexed { i, _ ->
                                            i != ordinal
                                        },
                                        componentLabel
                                    )
                                )
                            } else {
                                val siblings = when (child.kind) {
                                    "action" -> filter.actions.filterIndexed { i, _ ->
                                        i != ordinal
                                    }
                                    else -> filter.categories.filterIndexed { i, _ ->
                                        i != ordinal
                                    }
                                }
                                onFilterEdit(
                                    ManifestFilterEditTarget(
                                        target, child.kind, ordinal, child.value,
                                        null, siblings, componentLabel
                                    )
                                )
                            }
                        }
                    } else {
                        null
                    },
                    // Move this child one slot up or down (v0.1.66):
                    // shown whenever the filter itself is editable
                    // — moving only needs the chunk positions, not
                    // an editable name — and greyed out at the ends.
                    onMoveUp = if (filter.isEditable) {
                        {
                            onMoveFilterChild(
                                ManifestFilterTarget(
                                    groupType, component.name, index
                                ),
                                componentLabel, childIndex, true,
                                child.kind, child.value
                            )
                        }
                    } else {
                        null
                    },
                    onMoveDown = if (filter.isEditable) {
                        {
                            onMoveFilterChild(
                                ManifestFilterTarget(
                                    groupType, component.name, index
                                ),
                                componentLabel, childIndex, false,
                                child.kind, child.value
                            )
                        }
                    } else {
                        null
                    },
                    canMoveUp = childIndex > 0,
                    canMoveDown = childIndex < filter.children.size - 1
                )
            }
            if (filter.isEditable) {
                val target = ManifestFilterTarget(
                    groupType, component.name, index
                )
                Row(Modifier.fillMaxWidth()) {
                    MtTextButton(
                        text = stringResource(R.string.manifest_filter_add_action)
                    ) {
                        onFilterEdit(
                            ManifestFilterEditTarget(
                                target, "action", null, null, null,
                                filter.actions, componentLabel
                            )
                        )
                    }
                    MtTextButton(
                        text = stringResource(R.string.manifest_filter_add_category)
                    ) {
                        onFilterEdit(
                            ManifestFilterEditTarget(
                                target, "category", null, null, null,
                                filter.categories, componentLabel
                            )
                        )
                    }
                    MtTextButton(
                        text = stringResource(R.string.manifest_filter_add_data)
                    ) {
                        onFilterEdit(
                            ManifestFilterEditTarget(
                                target, "data", null, null, emptyList(),
                                filter.data, componentLabel
                            )
                        )
                    }
                }
            }
        }
        if (component.metaData.isNotEmpty()) {
            Text(
                text = stringResource(R.string.manifest_meta_data),
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(top = 4.dp)
            )
            component.metaData.forEachIndexed { index, meta ->
                ManifestComponentMetaDataRow(
                    meta = meta,
                    groupType = groupType,
                    componentName = component.name,
                    index = index,
                    busy = busy,
                    onEdit = onEdit,
                    onNumericEdit = onNumericEdit,
                    onDeleteMetaData = onDeleteMetaData,
                    onRenameMetaDataName = onRenameMetaDataName,
                    siblingNames = component.metaData.map { it.name },
                    parentLabel = component.name.substringAfterLast('.'),
                    resolve = resolve,
                    selected = Triple("component", component.name, index) in selectedMeta,
                    selectMode = selectMode,
                    onToggleSelect = {
                        onToggleMetaSelect(
                            Triple("component", component.name, index)
                        )
                    },
                    // Move this entry one slot up or down (v0.1.67):
                    // shown whenever the component itself is
                    // editable — moving only needs the chunk
                    // positions, not an editable value — and
                    // greyed out at the ends, or next to an
                    // entry without recorded positions.
                    onMoveUp = if (component.isEditable) {
                        {
                            onMoveMetaData(
                                ManifestMetaDataTarget(
                                    "component", groupType, component.name, index
                                ),
                                component.name.substringAfterLast('.'),
                                index, true, meta.name
                            )
                        }
                    } else {
                        null
                    },
                    onMoveDown = if (component.isEditable) {
                        {
                            onMoveMetaData(
                                ManifestMetaDataTarget(
                                    "component", groupType, component.name, index
                                ),
                                component.name.substringAfterLast('.'),
                                index, false, meta.name
                            )
                        }
                    } else {
                        null
                    },
                    canMoveUp = index > 0 && meta.isEditable &&
                        component.metaData[index - 1].isEditable,
                    canMoveDown = index < component.metaData.size - 1 &&
                        meta.isEditable &&
                        component.metaData[index + 1].isEditable
                )
            }
        }
        // Add a meta-data entry (v0.1.30): one blue row under the
        // meta-data group, shown whenever the component's own
        // chunks were recorded — even when it has no meta-data
        // yet, this row is the only way in.
        if (component.isEditable) {
            // stringResource is a @Composable call: it must run
            // here, not inside the click callback below (that
            // lambda is plain code).
            val parentLabel = "${component.name.substringAfterLast('.')} · " +
                stringResource(R.string.manifest_meta_data)
            MtTextButton(
                text = stringResource(R.string.manifest_meta_data_add),
                enabled = !busy
            ) {
                onAddMetaData(
                    ManifestMetaDataParentTarget(
                        "component", groupType, component.name
                    ),
                    parentLabel
                )
            }
        }
        // Add a whole new intent-filter (v0.1.25): an empty filter
        // needs no input, so the row adds it directly. Only when
        // the component's own chunks were recorded; a truncated
        // file leaves the row off.
        if (component.isEditable) {
            val shortName = component.name.substringAfterLast('.')
            val newIndex = component.intentFilters.size
            val header = if (newIndex + 1 == 1) {
                stringResource(R.string.manifest_intent_filter)
            } else {
                stringResource(
                    R.string.manifest_intent_filter_numbered, newIndex + 1
                )
            }
            MtTextButton(
                text = stringResource(R.string.manifest_filter_add_filter),
                enabled = !busy
            ) {
                onAddFilter(
                    ManifestComponentTarget(groupType, component.name),
                    "$shortName · $header",
                    newIndex
                )
            }
        }
        // Delete a whole intent-filter (v0.1.26): same wording and
        // buttons as deleting one action (v0.1.24) — the dialog
        // lives here, the write happens in the caller.
        val deleteIndex = deleteFilterIndex
        if (deleteIndex != null && deleteIndex < component.intentFilters.size) {
            val deleteHeader = if (component.intentFilters.size == 1) {
                stringResource(R.string.manifest_intent_filter)
            } else {
                stringResource(
                    R.string.manifest_intent_filter_numbered, deleteIndex + 1
                )
            }
            val deleteLabel =
                "${component.name.substringAfterLast('.')} · $deleteHeader"
            MtDialog(
                onDismiss = { deleteFilterIndex = null },
                title = stringResource(
                    R.string.manifest_filter_delete_title,
                    stringResource(R.string.manifest_intent_filter)
                ),
                leftButton = {
                    MtTextButton(stringResource(R.string.cancel)) {
                        deleteFilterIndex = null
                    }
                },
                rightButtons = {
                    MtTextButton(stringResource(R.string.manifest_filter_delete)) {
                        deleteFilterIndex = null
                        onDeleteFilter(
                            ManifestFilterTarget(
                                groupType, component.name, deleteIndex
                            ),
                            deleteLabel,
                            deleteIndex
                        )
                    }
                }
            ) {
                Text(
                    text = stringResource(R.string.manifest_filter_delete_text),
                    fontSize = 14.sp
                )
            }
        }
        // Delete the whole component (v0.1.31): the row lives here,
        // the dialog lives here, the write happens in the caller.
        // Only when the component's own chunks were recorded; a
        // truncated file leaves the row off.
        if (component.isEditable) {
            MtTextButton(
                text = stringResource(R.string.manifest_component_delete),
                enabled = !busy
            ) { showDeleteComponent = true }
        }
        if (showDeleteComponent) {
            // stringResource is a @Composable call: it must run
            // here, not inside the click callback below (that
            // lambda is plain code).
            val componentLabel = component.name.substringAfterLast('.')
            MtDialog(
                onDismiss = { showDeleteComponent = false },
                title = stringResource(
                    R.string.manifest_filter_delete_title,
                    stringResource(R.string.manifest_component)
                ),
                leftButton = {
                    MtTextButton(stringResource(R.string.cancel)) {
                        showDeleteComponent = false
                    }
                },
                rightButtons = {
                    MtTextButton(stringResource(R.string.manifest_filter_delete)) {
                        showDeleteComponent = false
                        onDeleteComponent(
                            ManifestComponentTarget(groupType, component.name),
                            componentLabel
                        )
                    }
                }
            ) {
                Text(
                    text = stringResource(R.string.manifest_filter_delete_text),
                    fontSize = 14.sp
                )
            }
        }
    }
}

/** One meta-data row inside a component detail block (v0.1.22):
 *  "name = value". The text is clickable when its value can be
 *  edited in place (v0.1.23): a pool string opens the string edit
 *  page, a decimal integer or a boolean opens the numeric edit
 *  page; a resource reference, a float or a hex value stays plain
 *  text. The verify closure finds the same component (by name) and
 *  the same meta-data entry (by name) in the freshly parsed
 *  manifest and compares its value. The blue "删除" on the right
 *  (v0.1.29) deletes the whole entry after the same confirm dialog
 *  as the top-level rows; it only shows when the entry has
 *  recorded positions. */
@Composable
private fun ManifestComponentMetaDataRow(
    meta: ManifestMetaData,
    groupType: String,
    componentName: String,
    index: Int,
    /** v0.1.111: whether a direct write is running — while it is,
     *  the move and delete buttons below are greyed out. */
    busy: Boolean = false,
    onEdit: (ManifestEditTarget) -> Unit,
    onNumericEdit: (ManifestNumericEditTarget) -> Unit,
    onDeleteMetaData: (ManifestMetaDataTarget, String, String) -> Unit,
    /** Single name rename (v0.1.78): tapping the name opens
     *  the rename page. [siblingNames] holds every name in
     *  this component's meta-data list (the row itself
     *  included — the row filters itself out); [parentLabel]
     *  is the component's short name for the rename page. */
    onRenameMetaDataName: (ManifestMetaDataNameEditTarget) -> Unit = {},
    siblingNames: List<String> = emptyList(),
    parentLabel: String = "",
    resolve: (Int) -> String? = { null },
    selected: Boolean = false,
    selectMode: Boolean = false,
    onToggleSelect: (() -> Unit)? = null,
    onMoveUp: (() -> Unit)? = null,
    onMoveDown: (() -> Unit)? = null,
    canMoveUp: Boolean = false,
    canMoveDown: Boolean = false
) {
    var showDelete by remember { mutableStateOf(false) }
    // Which edit page the text opens, if any.
    val onTextClick: (() -> Unit)? = when {
        meta.valuePoolIndex != null -> {
            {
                onEdit(
                    ManifestEditTarget(
                        R.string.manifest_meta_data_value,
                        meta.valuePoolIndex!!, meta.value,
                        labelText = meta.name
                    )
                )
            }
        }
        meta.isNumericValue -> {
            {
                onNumericEdit(
                    ManifestNumericEditTarget(
                        R.string.manifest_meta_data_value,
                        "metaData",
                        meta.value.toIntOrNull() ?: 0,
                        meta.valueDataPos!!,
                        labelText = meta.name,
                        itemKey = "field:metaData:$componentName:${meta.name}",
                        verifyValue = { newValue, data ->
                            metaDataValueIn(
                                data, componentName, meta.name
                            ) == newValue.toString()
                        }
                    )
                )
            }
        }
        meta.isBooleanValue -> {
            {
                onNumericEdit(
                    ManifestNumericEditTarget(
                        R.string.manifest_meta_data_value,
                        "metaDataBoolean",
                        if (meta.value == "true") 1 else 0,
                        meta.valueDataPos!!,
                        labelText = meta.name,
                        isBoolean = true,
                        itemKey = "field:metaData:$componentName:${meta.name}",
                        verifyValue = { newValue, data ->
                            metaDataValueIn(
                                data, componentName, meta.name
                            ) == if (newValue != 0) "true" else "false"
                        }
                    )
                )
            }
        }
        else -> null
    }
    // v0.1.112: while a write is running the text tap that opens
    // the edit page stays shut — the inner ClickableText spans
    // and the outer row click share this callback, so nulling it
    // here closes both layers at once.
    val textClick = if (busy) null else onTextClick
    // A resolved reference (v0.1.35): "name = real value" on the
    // main line, the raw "@0x..." underneath in small grey type.
    // Unresolved, the row shows exactly like before.
    val resolved = resolveReferenceText(meta.value, resolve)
    val toggle = onToggleSelect
    val nameSelectable = meta.namePoolIndex != null
    // The name rename (v0.1.78, factored out in v0.1.84 so the
    // name span and the outer row click share it): the target is
    // built exactly as the ClickableText used to build it inline.
    var renameClick: (() -> Unit)? = null
    val namePool = meta.namePoolIndex
    if (!busy && namePool != null) {
        renameClick = {
            onRenameMetaDataName(
                ManifestMetaDataNameEditTarget(
                    ManifestMetaDataTarget(
                        "component", groupType, componentName, index
                    ),
                    meta.name,
                    siblingNames.filterIndexed { i, _ -> i != index },
                    parentLabel,
                    namePool
                )
            )
        }
    }
    // v0.1.84: the click lives on the outer row (padding BEFORE
    // clickable), so the whole row takes taps — before, only the
    // name/value spans inside the ClickableText did, and the 2dp
    // strip above the row was dead. The two entries stay separate:
    // a tap on a span is eaten by the inner ClickableText first
    // and opens its own page; only taps outside the spans fall
    // through to this row click, which runs the row's main action
    // (value edit, or rename when the value cannot be edited).
    // In select mode it toggles instead. A when returning lambdas
    // does not compile here (the branches mix a bare function
    // value with lambda literals — see the basic-info row above),
    // so the click is picked with plain if/else assignments.
    var rowClick: (() -> Unit)? = null
    if (selectMode && toggle != null &&
        (textClick != null || nameSelectable)
    ) {
        rowClick = toggle
    } else if (textClick != null) {
        rowClick = textClick
    } else if (renameClick != null) {
        rowClick = renameClick
    }
    val rowModifier = if (rowClick != null) {
        Modifier
            .fillMaxWidth()
            .padding(top = 2.dp)
            .clickable { rowClick() }
    } else {
        Modifier
            .fillMaxWidth()
            .padding(top = 2.dp)
    }
    Row(
        rowModifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Selection circle (v0.1.70, extended v0.1.77): on a row
        // whose value can be edited, or whose name can be renamed
        // — a resource reference value has no value circle, but
        // its name can still be batch-renamed. Once anything is
        // selected, tapping the text toggles instead of opening
        // the single-row edit page.
        if (toggle != null && (textClick != null || nameSelectable)) {
            BatchSelectCircle(selected = selected, onToggle = toggle)
            Spacer(Modifier.width(8.dp))
        }
        // Modifier.weight only resolves inside the Row's scope, so
        // the text modifier is built here, not before the Row.
        val textModifier = when {
            selectMode && toggle != null && (textClick != null || nameSelectable) ->
                Modifier.weight(1f).clickable { toggle() }
            else -> Modifier.weight(1f)
        }
        Column(modifier = textModifier) {
            if (selectMode && toggle != null && (textClick != null || nameSelectable)) {
                Text(
                    text = meta.name + " = " + (resolved ?: meta.value),
                    fontSize = 13.sp
                )
            } else {
                // The name and the value are separate tap targets
                // (v0.1.78): tapping the name opens the single
                // rename page, tapping "= value" opens the value
                // edit page — the text itself stays one flow, so
                // long names and values wrap exactly like before.
                val annotated = buildAnnotatedString {
                    val poolIndex = meta.namePoolIndex
                    if (poolIndex != null) {
                        pushStringAnnotation("name", "name")
                    }
                    append(meta.name)
                    if (poolIndex != null) {
                        pop()
                    }
                    append(" = ")
                    if (textClick != null) {
                        pushStringAnnotation("value", "value")
                    }
                    append(resolved ?: meta.value)
                    if (textClick != null) {
                        pop()
                    }
                }
                ClickableText(
                    text = annotated,
                    style = TextStyle(
                        fontSize = 13.sp,
                        // v0.1.112: dim while a write is running
                        // (and the name / value taps are dead).
                        color = if (busy) {
                            MaterialTheme.colorScheme.onSurfaceVariant
                        } else {
                            MaterialTheme.colorScheme.onSurface
                        }
                    ),
                    onClick = { offset ->
                        val tag = annotated.getStringAnnotations(
                            offset, offset
                        ).firstOrNull()?.tag
                        if (tag == "name") {
                            renameClick?.invoke()
                        } else if (tag == "value") {
                            textClick?.invoke()
                        } else {
                            // v0.1.84: taps on the " = " and on a
                            // name that cannot be renamed land here —
                            // the row's main action, editing the
                            // value. The two entries stay separate:
                            // the name span still renames.
                            textClick?.invoke()
                        }
                    }
                )
            }
            if (resolved != null) {
                Text(
                    text = meta.value,
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        // Move this entry up or down (v0.1.67): two small blue
        // buttons at the end of the row, greyed out at the ends
        // of the list. They are their own click targets — a tap
        // on one moves the row instead of opening the edit page
        // — and they show even when the row itself is not
        // clickable (moving needs only chunk positions).
        if (onMoveUp != null && onMoveDown != null) {
            MtTextButton(
                text = stringResource(R.string.manifest_filter_move_up),
                enabled = canMoveUp && !busy
            ) { onMoveUp() }
            MtTextButton(
                text = stringResource(R.string.manifest_filter_move_down),
                enabled = canMoveDown && !busy
            ) { onMoveDown() }
        }
        if (meta.isEditable) {
            MtTextButton(
                text = stringResource(R.string.delete),
                enabled = !busy
            ) {
                showDelete = true
            }
        }
    }
    if (showDelete) {
        ManifestMetaDataDeleteDialog(
            onDismiss = { showDelete = false },
            onConfirm = {
                showDelete = false
                onDeleteMetaData(
                    ManifestMetaDataTarget(
                        "component", groupType, componentName, index
                    ),
                    meta.name, meta.value
                )
            }
        )
    }
}

/** The current value of one meta-data entry, or null when the
 *  component or the entry is not there. */
private fun metaDataValueIn(
    data: ManifestData,
    componentName: String,
    metaName: String
): String? {
    return data.groups.flatMap { it.components }
        .find { it.name == componentName }
        ?.metaData?.find { it.name == metaName }
        ?.value
}

/** The current value of one top-level meta-data entry, or null
 *  when the layer or the entry is not there (v0.1.28). [layer] is
 *  "application" or "manifest": the lookup stays inside that
 *  layer, so two layers with the same name never mix. */
private fun topMetaDataValueIn(
    data: ManifestData,
    layer: String,
    metaName: String
): String? {
    val list = when (layer) {
        "application" -> data.applicationMetaData
        "manifest" -> data.manifestMetaData
        else -> return null
    }
    return list.find { it.name == metaName }?.value
}

/** The string edit target for one top-level meta-data entry
 *  (v0.1.28), or null when its value is not a pool string. The
 *  edit page shows the entry's own name (labelText) and the
 *  change journal records it the same way. */
private fun topMetaDataStringTarget(meta: ManifestMetaData): ManifestEditTarget? {
    val poolIndex = meta.valuePoolIndex ?: return null
    return ManifestEditTarget(
        R.string.manifest_meta_data_value, poolIndex, meta.value,
        labelText = meta.name
    )
}

/** The numeric edit target for one top-level meta-data entry
 *  (v0.1.28), or null when its value is not an integer or a
 *  boolean. The journal key carries the layer
 *  ("field:metaData:application:<name>" /
 *  "field:metaData:manifest:<name>"), so each entry is recorded
 *  on its own; the verify closure looks the entry up in the same
 *  layer after the write. */
private fun topMetaDataNumericTarget(
    meta: ManifestMetaData,
    layer: String
): ManifestNumericEditTarget? {
    return when {
        meta.isNumericValue -> ManifestNumericEditTarget(
            R.string.manifest_meta_data_value, "metaData",
            meta.value.toIntOrNull() ?: 0, meta.valueDataPos!!,
            labelText = meta.name,
            itemKey = "field:metaData:$layer:${meta.name}",
            verifyValue = { newValue, data ->
                topMetaDataValueIn(data, layer, meta.name) == newValue.toString()
            }
        )
        meta.isBooleanValue -> ManifestNumericEditTarget(
            R.string.manifest_meta_data_value, "metaDataBoolean",
            if (meta.value == "true") 1 else 0, meta.valueDataPos!!,
            labelText = meta.name,
            isBoolean = true,
            itemKey = "field:metaData:$layer:${meta.name}",
            verifyValue = { newValue, data ->
                topMetaDataValueIn(data, layer, meta.name) ==
                    if (newValue != 0) "true" else "false"
            }
        )
        else -> null
    }
}

/** One "label: value" line inside a filter block. The value wraps;
 *  the label stays on the first line. [onClick] opens the edit
 *  page when the row is editable (v0.1.24); null leaves it plain. */
@Composable
private fun ManifestFilterLine(
    labelRes: Int,
    value: String,
    /** v0.1.111: whether a direct write is running — while it is,
     *  the two move buttons below are greyed out. */
    busy: Boolean = false,
    onClick: (() -> Unit)? = null,
    onMoveUp: (() -> Unit)? = null,
    onMoveDown: (() -> Unit)? = null,
    canMoveUp: Boolean = false,
    canMoveDown: Boolean = false,
    /** Batch rename (v0.1.77) and batch data rewrite (v0.1.79):
     *  this row's selected state, whether any selection anywhere
     *  is active, and the toggle for it. An action / category row
     *  with a renamable name gets a circle, and so does a data
     *  row (its circle selects the whole attribute set) — a data
     *  row has no name to rename, so it never joins the rename
     *  batch, only the data batch. */
    selected: Boolean = false,
    selectMode: Boolean = false,
    onToggleSelect: (() -> Unit)? = null
) {
    val rowModifier = Modifier
        .fillMaxWidth()
        .padding(top = 2.dp)
    // In select mode a selectable row toggles instead of opening
    // its single edit page (v0.1.71, same rule as every other
    // batch row); a row without a toggle keeps its click.
    // v0.1.112: while a write is running the click that opens the
    // filter edit page stays shut (the toggle still works).
    val clickableModifier = when {
        selectMode && onToggleSelect != null ->
            rowModifier.clickable { onToggleSelect() }
        onClick != null && !busy -> rowModifier.clickable { onClick() }
        else -> rowModifier
    }
    Row(
        clickableModifier,
        verticalAlignment = Alignment.Top
    ) {
        val toggle = onToggleSelect
        if (toggle != null) {
            BatchSelectCircle(selected = selected, onToggle = toggle)
            Spacer(Modifier.width(8.dp))
        }
        Text(
            text = stringResource(labelRes),
            fontSize = 12.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(end = 4.dp)
        )
        Text(
            text = value,
            fontSize = 13.sp,
            // v0.1.112: dim while a write is running (and the row
            // tap is dead) — in select mode the tap still toggles,
            // so it stays black.
            color = if (busy && !(selectMode && onToggleSelect != null)) {
                MaterialTheme.colorScheme.onSurfaceVariant
            } else {
                MaterialTheme.colorScheme.onSurface
            },
            modifier = Modifier.weight(1f)
        )
        // Move this child up or down (v0.1.66): two small blue
        // buttons at the end of the row, greyed out at the ends
        // of the filter. They are their own click targets — a
        // tap on one moves the row instead of opening the edit
        // page — and they show even when the row itself is not
        // clickable (moving needs only chunk positions).
        if (onMoveUp != null && onMoveDown != null) {
            MtTextButton(
                text = stringResource(R.string.manifest_filter_move_up),
                enabled = canMoveUp && !busy
            ) { onMoveUp() }
            MtTextButton(
                text = stringResource(R.string.manifest_filter_move_down),
                enabled = canMoveDown && !busy
            ) { onMoveDown() }
        }
    }
}

@Composable
private fun ManifestSearchRowView(
    row: ManifestSearchRow,
    onEdit: (ManifestEditTarget) -> Unit,
    onNumericEdit: (ManifestNumericEditTarget) -> Unit,
    /** v0.1.112: whether a direct write is running — while it
     *  is, the row tap that opens the edit page is greyed out.
     *  Search results never take part in selection, so there is
     *  no select-mode carve-out. Kept last so the call site's
     *  positional arguments still bind. */
    busy: Boolean = false
) {
    // Basic rows that point at a pool string are editable; the edit
    // page needs the field label, so map the detail back to it.
    // The version row edits just the version name, which is the
    // search row's text; the version-code row has no pool index.
    // Permission and component rows (v0.1.10) open the same edit
    // page with a generic label: "Permission name" / "Component name".
    val editTarget = if (row.poolIndex != null) {
        val labelRes = when (row.kind) {
            "basic" -> when (row.detail) {
                "package" -> R.string.apk_package
                "version" -> R.string.apk_version
                "label" -> R.string.apk_label
                else -> null
            }
            "permission" -> R.string.manifest_permission_name
            "component" -> R.string.manifest_component_name
            else -> null
        }
        if (labelRes != null) {
            ManifestEditTarget(labelRes, row.poolIndex, row.text)
        } else {
            null
        }
    } else {
        null
    }
    // Basic rows that point at a fixed-size typed value (v0.1.9)
    // open the numeric edit page instead. The current value comes
    // from the row text: a plain number, or true/false for the
    // debuggable switch.
    val numericEditTarget = if (row.kind == "basic" && editTarget == null &&
        row.dataPos != null
    ) {
        val labelRes = when (row.detail) {
            "versionCode" -> R.string.manifest_version_code
            "minSdk" -> R.string.manifest_min_sdk
            "targetSdk" -> R.string.manifest_target_sdk
            "compileSdk" -> R.string.manifest_compile_sdk
            "debuggable" -> R.string.manifest_debuggable
            else -> null
        }
        val currentValue = if (row.detail == "debuggable") {
            if (row.text == "true") 1 else 0
        } else {
            row.text.toIntOrNull()
        }
        if (labelRes != null && currentValue != null) {
            ManifestNumericEditTarget(labelRes, row.detail, currentValue, row.dataPos)
        } else {
            null
        }
    } else {
        null
    }
    // Top-level meta-data rows (v0.1.28): the row IS the entry, so
    // it opens the same edit pages as the list rows. The entry and
    // its layer ride on the row (ManifestSearchRow.metaEntry /
    // metaLayer); a resource reference or a float has no target
    // and stays plain text, like in the list.
    val topMetaEntry = row.metaEntry
    val topMetaLayer = row.metaLayer
    val topMetaEditTarget = topMetaEntry?.let { topMetaDataStringTarget(it) }
    val topMetaNumericEditTarget =
        if (topMetaEntry != null && topMetaLayer != null) {
            topMetaDataNumericTarget(topMetaEntry, topMetaLayer)
        } else {
            null
        }
    val columnModifier = Modifier
        .fillMaxWidth()
        .padding(start = 12.dp, end = 12.dp, top = 8.dp, bottom = 8.dp)
    // v0.1.112: while a write is running the row tap that opens
    // the edit page stays shut.
    val clickableModifier = if (!busy && editTarget != null) {
        columnModifier.clickable { onEdit(editTarget) }
    } else if (!busy && numericEditTarget != null) {
        columnModifier.clickable { onNumericEdit(numericEditTarget) }
    } else if (!busy && topMetaEditTarget != null) {
        columnModifier.clickable { onEdit(topMetaEditTarget) }
    } else if (!busy && topMetaNumericEditTarget != null) {
        columnModifier.clickable { onNumericEdit(topMetaNumericEditTarget) }
    } else {
        columnModifier
    }
    Column(clickableModifier) {
        // A resolved reference (v0.1.35): the main line shows the
        // real value, the raw "@0x..." is appended to the detail
        // line below, so the reference stays visible. Anything
        // else shows exactly like before.
        Text(
            text = row.resolvedText ?: row.text,
            fontSize = 14.sp,
            color = if (busy) {
                MaterialTheme.colorScheme.onSurfaceVariant
            } else {
                MaterialTheme.colorScheme.onSurface
            }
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
            "appMetaData" -> stringResource(R.string.manifest_app_meta_data)
            "manifestMetaData" -> stringResource(R.string.manifest_manifest_meta_data)
            else -> row.detail + if (row.isLauncher) {
                " · " + stringResource(R.string.manifest_launcher)
            } else {
                ""
            }
        }
        // The raw reference behind a resolved row: the basic row's
        // own text is the reference; a top-level meta-data row
        // carries it on its entry.
        val refText = if (row.resolvedText != null) {
            when (row.kind) {
                "basic" -> row.text
                "appMetaData", "manifestMetaData" -> row.metaEntry?.value
                else -> null
            }
        } else {
            null
        }
        Text(
            text = detail + (refText?.let { " · $it" } ?: ""),
            fontSize = 12.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(top = 2.dp)
        )
    }
}

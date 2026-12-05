@file:OptIn(ExperimentalFoundationApi::class)

package com.tuxunmanager.android

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material.icons.filled.Audiotrack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.DriveFileMove
import androidx.compose.material.icons.filled.DriveFileRenameOutline
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.InsertDriveFile
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.SwapHoriz
import androidx.compose.material.icons.filled.Videocam
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.Divider
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.core.content.FileProvider
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File

/** Open a file with another app through FileProvider. */
fun openFileExternally(context: Context, file: File): Boolean {
    return try {
        val uri: Uri = FileProvider.getUriForFile(
            context, context.packageName + ".fileprovider", file
        )
        val intent = Intent(Intent.ACTION_VIEW).apply {
            setDataAndType(uri, mimeFor(file))
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        context.startActivity(Intent.createChooser(intent, null))
        true
    } catch (_: ActivityNotFoundException) {
        false
    } catch (_: Exception) {
        false
    }
}

@Composable
private fun FileTypeIcon(type: FileType, modifier: Modifier = Modifier) {
    when (type) {
        FileType.FOLDER -> Icon(
            painter = painterResource(R.drawable.ic_folder),
            contentDescription = null,
            tint = Color.Unspecified,
            modifier = modifier.size(40.dp)
        )
        FileType.ZIP -> Icon(
            painter = painterResource(R.drawable.ic_zip),
            contentDescription = null,
            tint = Color.Unspecified,
            modifier = modifier.size(40.dp)
        )
        FileType.TEXT -> Icon(
            painter = painterResource(R.drawable.ic_text),
            contentDescription = null,
            tint = Color.Unspecified,
            modifier = modifier.size(40.dp)
        )
        FileType.APK -> Icon(
            painter = painterResource(R.drawable.ic_apk),
            contentDescription = null,
            tint = Color.Unspecified,
            modifier = modifier.size(40.dp)
        )
        FileType.DEX -> Icon(
            Icons.Filled.Code, null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = modifier.size(40.dp)
        )
        FileType.IMAGE -> Icon(
            Icons.Filled.Image, null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = modifier.size(40.dp)
        )
        FileType.VIDEO -> Icon(
            Icons.Filled.Videocam, null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = modifier.size(40.dp)
        )
        FileType.AUDIO -> Icon(
            Icons.Filled.Audiotrack, null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = modifier.size(40.dp)
        )
        FileType.OTHER -> Icon(
            Icons.Filled.InsertDriveFile, null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = modifier.size(40.dp)
        )
    }
}

@Composable
private fun FileRow(
    item: FileItem,
    selected: Boolean,
    onClick: () -> Unit,
    onLongClick: () -> Unit
) {
    val background = if (selected) {
        MaterialTheme.colorScheme.primaryContainer
    } else {
        Color.Transparent
    }
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(background)
            .combinedClickable(onClick = onClick, onLongClick = onLongClick)
            .padding(horizontal = 12.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (selected) {
            Icon(
                Icons.Filled.Check, null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(24.dp)
            )
            Spacer(Modifier.width(8.dp))
        }
        FileTypeIcon(item.type)
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text(
                text = item.file.name,
                style = MaterialTheme.typography.bodyLarge,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = formatDate(item.lastModified),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        if (item.type != FileType.FOLDER) {
            Text(
                text = formatSize(item.size),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun PaneColumn(
    pane: PaneState,
    isActive: Boolean,
    items: List<FileItem>,
    onActivate: () -> Unit,
    onNavigate: (File) -> Unit,
    onOpenFile: (FileItem) -> Unit,
    onToggleSelect: (String) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxHeight()
            .clickable(onClick = onActivate)
    ) {
        val headerColor = if (isActive) {
            MaterialTheme.colorScheme.primaryContainer
        } else {
            MaterialTheme.colorScheme.surfaceContainerHigh
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(headerColor)
                .padding(horizontal = 8.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = pane.current.name.ifEmpty { "/" },
                style = MaterialTheme.typography.titleSmall,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f)
            )
            Text(
                text = items.size.toString(),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        if (items.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = stringResource(R.string.empty_folder),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        } else {
            LazyColumn(Modifier.fillMaxSize()) {
                items(items, key = { it.file.absolutePath }) { item ->
                    val selected = pane.selected.contains(item.file.absolutePath)
                    FileRow(
                        item = item,
                        selected = selected,
                        onClick = {
                            onActivate()
                            if (pane.selected.isNotEmpty()) {
                                onToggleSelect(item.file.absolutePath)
                            } else if (item.type == FileType.FOLDER) {
                                onNavigate(item.file)
                            } else {
                                onOpenFile(item)
                            }
                        },
                        onLongClick = {
                            onActivate()
                            onToggleSelect(item.file.absolutePath)
                        }
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BrowserScreen(
    vm: BrowserViewModel,
    hasAccess: Boolean,
    onRequestPermission: () -> Unit,
    onOpenViewer: (ViewerTarget) -> Unit,
    onOpenSettings: () -> Unit,
    onOpenAbout: () -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val snackbarHostState = remember { SnackbarHostState() }

    val left by vm.left.collectAsState()
    val right by vm.right.collectAsState()
    val activePane by vm.activePane.collectAsState()
    val clipboard by vm.clipboard.collectAsState()
    val busy by vm.busy.collectAsState()
    val sortMode by vm.sortMode.collectAsState()
    val sortAscending by vm.sortAscending.collectAsState()
    val refreshTick by vm.refreshTick.collectAsState()

    val active = if (activePane == 0) left else right
    val selecting = active.selected.isNotEmpty()

    var searching by remember { mutableStateOf(false) }
    var sortMenuOpen by remember { mutableStateOf(false) }
    var newMenuOpen by remember { mutableStateOf(false) }
    var newDialog by remember { mutableStateOf<String?>(null) }
    var newName by remember { mutableStateOf("") }
    var renameTarget by remember { mutableStateOf<File?>(null) }
    var renameName by remember { mutableStateOf("") }
    var deleteConfirm by remember { mutableStateOf(false) }
    var detailsFile by remember { mutableStateOf<File?>(null) }
    var prevAccess by remember { mutableStateOf(hasAccess) }

    // User just granted all-files access in system settings and came
    // back: point both panes at the real storage root.
    LaunchedEffect(hasAccess) {
        if (hasAccess && !prevAccess) {
            vm.resetRoots(externalRoot())
        }
        prevAccess = hasAccess
    }

    LaunchedEffect(Unit) {
        vm.events.collect { event ->
            when (event) {
                is BrowserEvent.Message -> {
                    val text = if (event.arg != null) {
                        context.getString(event.resId, event.arg)
                    } else {
                        context.getString(event.resId)
                    }
                    snackbarHostState.showSnackbar(text)
                }
                is BrowserEvent.Deleted -> {
                    val result = snackbarHostState.showSnackbar(
                        message = context.getString(R.string.deleted),
                        actionLabel = context.getString(R.string.undo),
                        duration = SnackbarDuration.Long
                    )
                    if (result == SnackbarResult.ActionPerformed) {
                        vm.restoreTrash(event.mapping)
                        snackbarHostState.showSnackbar(context.getString(R.string.restored))
                    }
                }
                is BrowserEvent.ClipboardReady -> {
                    snackbarHostState.showSnackbar(context.getString(R.string.copied_to_clipboard))
                }
            }
        }
    }

    val leftItems by produceState<List<FileItem>>(
        initialValue = emptyList(),
        // produceState only has overloads up to 3 keys: pack them in one list.
        key1 = listOf(left.current, sortMode, sortAscending, left.query, refreshTick)
    ) {
        value = withContext(Dispatchers.IO) {
            listDir(left.current, sortMode, sortAscending, left.query)
        }
    }
    val rightItems by produceState<List<FileItem>>(
        initialValue = emptyList(),
        key1 = listOf(right.current, sortMode, sortAscending, right.query, refreshTick)
    ) {
        value = withContext(Dispatchers.IO) {
            listDir(right.current, sortMode, sortAscending, right.query)
        }
    }

    val activeItems = if (activePane == 0) leftItems else rightItems
    val folderCount = activeItems.count { it.type == FileType.FOLDER }
    val fileCount = activeItems.size - folderCount
    val stats = storageStats()
    // MT shows used / total; used = total - available.
    val storageText = if (stats != null) {
        stringResource(R.string.storage, formatSize(stats.first - stats.second), formatSize(stats.first))
    } else {
        stringResource(R.string.storage_unknown)
    }

    fun openFile(item: FileItem) {
        when (item.type) {
            FileType.TEXT -> onOpenViewer(ViewerTarget.Text(item.file))
            FileType.IMAGE -> onOpenViewer(ViewerTarget.Image(item.file))
            FileType.APK -> onOpenViewer(ViewerTarget.Apk(item.file))
            FileType.ZIP -> onOpenViewer(ViewerTarget.Zip(item.file))
            FileType.DEX -> onOpenViewer(ViewerTarget.Dex(DexSource.File(item.file)))
            else -> {
                if (!openFileExternally(context, item.file)) {
                    scope.launch {
                        snackbarHostState.showSnackbar(context.getString(R.string.no_app_to_open))
                    }
                }
            }
        }
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                Text(
                    text = stringResource(R.string.app_name),
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier.padding(16.dp)
                )
                NavigationDrawerItem(
                    label = { Text(stringResource(R.string.home)) },
                    selected = true,
                    onClick = { scope.launch { drawerState.close() } },
                    icon = { Icon(Icons.Filled.Home, null) }
                )
                NavigationDrawerItem(
                    label = { Text(stringResource(R.string.settings)) },
                    selected = false,
                    onClick = {
                        scope.launch { drawerState.close() }
                        onOpenSettings()
                    },
                    icon = { Icon(Icons.Filled.Settings, null) }
                )
                NavigationDrawerItem(
                    label = { Text(stringResource(R.string.about)) },
                    selected = false,
                    onClick = {
                        scope.launch { drawerState.close() }
                        onOpenAbout()
                    },
                    icon = { Icon(Icons.Filled.Info, null) }
                )
            }
        }
    ) {
        Scaffold(
            topBar = {
                if (selecting) {
                    TopAppBar(
                        title = {
                            Text(stringResource(R.string.selected_count, active.selected.size))
                        },
                        navigationIcon = {
                            IconButton(onClick = { vm.clearSelection(activePane) }) {
                                Icon(Icons.Filled.Close, stringResource(R.string.cancel))
                            }
                        },
                        actions = {
                            IconButton(onClick = { vm.copySelection(activePane, false) }) {
                                Icon(Icons.Filled.ContentCopy, stringResource(R.string.copy))
                            }
                            IconButton(onClick = { vm.copySelection(activePane, true) }) {
                                Icon(Icons.Filled.DriveFileMove, stringResource(R.string.move))
                            }
                            if (active.selected.size == 1) {
                                IconButton(onClick = {
                                    onOpenViewer(
                                        ViewerTarget.Hex(File(active.selected.first()))
                                    )
                                }) {
                                    Icon(Icons.Filled.Code, stringResource(R.string.hex_view))
                                }
                                IconButton(onClick = {
                                    val target = File(active.selected.first())
                                    renameTarget = target
                                    renameName = target.name
                                }) {
                                    Icon(Icons.Filled.DriveFileRenameOutline, stringResource(R.string.rename))
                                }
                                IconButton(onClick = {
                                    detailsFile = File(active.selected.first())
                                }) {
                                    Icon(Icons.Filled.Info, stringResource(R.string.details))
                                }
                            }
                            IconButton(onClick = { deleteConfirm = true }) {
                                Icon(Icons.Filled.Delete, stringResource(R.string.delete))
                            }
                        }
                    )
                } else {
                    TopAppBar(
                        title = {
                            Column {
                                Text(
                                    text = active.current.absolutePath,
                                    style = MaterialTheme.typography.titleMedium,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = stringResource(
                                        R.string.folders_files, folderCount, fileCount
                                    ) + "  " + storageText,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        },
                        navigationIcon = {
                            IconButton(onClick = { scope.launch { drawerState.open() } }) {
                                Icon(Icons.Filled.Menu, stringResource(R.string.menu))
                            }
                        },
                        actions = {
                            IconButton(onClick = { searching = !searching }) {
                                Icon(Icons.Filled.Search, stringResource(R.string.search))
                            }
                            IconButton(onClick = { sortMenuOpen = true }) {
                                Icon(Icons.Filled.MoreVert, stringResource(R.string.more))
                            }
                            DropdownMenu(
                                expanded = sortMenuOpen,
                                onDismissRequest = { sortMenuOpen = false }
                            ) {
                                DropdownMenuItem(
                                    text = { Text(stringResource(R.string.sort_name)) },
                                    onClick = {
                                        vm.setSortMode(Prefs.SORT_NAME)
                                        sortMenuOpen = false
                                    },
                                    trailingIcon = if (sortMode == Prefs.SORT_NAME) {
                                        { Icon(Icons.Filled.Check, null) }
                                    } else null
                                )
                                DropdownMenuItem(
                                    text = { Text(stringResource(R.string.sort_date)) },
                                    onClick = {
                                        vm.setSortMode(Prefs.SORT_DATE)
                                        sortMenuOpen = false
                                    },
                                    trailingIcon = if (sortMode == Prefs.SORT_DATE) {
                                        { Icon(Icons.Filled.Check, null) }
                                    } else null
                                )
                                DropdownMenuItem(
                                    text = { Text(stringResource(R.string.sort_size)) },
                                    onClick = {
                                        vm.setSortMode(Prefs.SORT_SIZE)
                                        sortMenuOpen = false
                                    },
                                    trailingIcon = if (sortMode == Prefs.SORT_SIZE) {
                                        { Icon(Icons.Filled.Check, null) }
                                    } else null
                                )
                                DropdownMenuItem(
                                    text = {
                                        Text(
                                            if (sortAscending) stringResource(R.string.sort_desc)
                                            else stringResource(R.string.sort_asc)
                                        )
                                    },
                                    onClick = {
                                        vm.toggleSortDirection()
                                        sortMenuOpen = false
                                    }
                                )
                                DropdownMenuItem(
                                    text = { Text(stringResource(R.string.settings)) },
                                    onClick = {
                                        sortMenuOpen = false
                                        onOpenSettings()
                                    }
                                )
                                DropdownMenuItem(
                                    text = { Text(stringResource(R.string.about)) },
                                    onClick = {
                                        sortMenuOpen = false
                                        onOpenAbout()
                                    }
                                )
                            }
                        }
                    )
                }
            },
            bottomBar = {
                Column {
                    if (clipboard != null) {
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 12.dp, vertical = 4.dp)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(8.dp),
                                horizontalArrangement = Arrangement.End,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                TextButton(onClick = { vm.cancelClipboard() }) {
                                    Text(stringResource(R.string.cancel_paste))
                                }
                                Spacer(Modifier.width(8.dp))
                                OutlinedButton(onClick = { vm.pasteInto(activePane) }) {
                                    Text(stringResource(R.string.paste_here))
                                }
                            }
                        }
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(
                            onClick = { vm.goBack(activePane) },
                            enabled = active.back.isNotEmpty()
                        ) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, stringResource(R.string.back_history))
                        }
                        IconButton(
                            onClick = { vm.goForward(activePane) },
                            enabled = active.forward.isNotEmpty()
                        ) {
                            Icon(Icons.Filled.ArrowForward, stringResource(R.string.forward_history))
                        }
                        IconButton(onClick = { newMenuOpen = true }) {
                            Icon(Icons.Filled.Add, stringResource(R.string.new_item))
                        }
                        DropdownMenu(
                            expanded = newMenuOpen,
                            onDismissRequest = { newMenuOpen = false }
                        ) {
                            DropdownMenuItem(
                                text = { Text(stringResource(R.string.new_folder)) },
                                onClick = {
                                    newMenuOpen = false
                                    newDialog = "folder"
                                    newName = ""
                                }
                            )
                            DropdownMenuItem(
                                text = { Text(stringResource(R.string.new_file)) },
                                onClick = {
                                    newMenuOpen = false
                                    newDialog = "file"
                                    newName = ""
                                }
                            )
                        }
                        IconButton(onClick = { vm.swapPanes() }) {
                            Icon(Icons.Filled.SwapHoriz, stringResource(R.string.swap_panes))
                        }
                        IconButton(
                            onClick = { vm.goUp(activePane) },
                            enabled = active.current.parentFile != null
                        ) {
                            Icon(Icons.Filled.ArrowUpward, stringResource(R.string.go_up))
                        }
                    }
                }
            },
            snackbarHost = { SnackbarHost(snackbarHostState) }
        ) { padding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
            ) {
                if (busy != null) {
                    LinearProgressIndicator(Modifier.fillMaxWidth())
                    Text(
                        text = stringResource(busy!!),
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
                    )
                }
                if (searching) {
                    OutlinedTextField(
                        value = active.query,
                        onValueChange = { vm.setQuery(activePane, it) },
                        placeholder = { Text(stringResource(R.string.search_hint)) },
                        singleLine = true,
                        leadingIcon = { Icon(Icons.Filled.Search, null) },
                        trailingIcon = {
                            IconButton(onClick = {
                                vm.setQuery(activePane, "")
                                searching = false
                            }) {
                                Icon(Icons.Filled.Close, stringResource(R.string.cancel))
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp, vertical = 6.dp)
                    )
                }
                if (!hasAccess) {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp, vertical = 6.dp)
                    ) {
                        Column(Modifier.padding(12.dp)) {
                            Text(
                                text = stringResource(R.string.no_permission_title),
                                style = MaterialTheme.typography.titleMedium
                            )
                            Spacer(Modifier.height(4.dp))
                            Text(
                                text = stringResource(R.string.no_permission_body),
                                style = MaterialTheme.typography.bodyMedium
                            )
                            Spacer(Modifier.height(8.dp))
                            OutlinedButton(onClick = onRequestPermission) {
                                Text(stringResource(R.string.go_to_settings))
                            }
                        }
                    }
                }
                Row(Modifier.weight(1f)) {
                    Box(Modifier.weight(1f)) {
                        PaneColumn(
                            pane = left,
                            isActive = activePane == 0,
                            items = leftItems,
                            onActivate = { vm.setActive(0) },
                            onNavigate = { vm.navigate(0, it) },
                            onOpenFile = { openFile(it) },
                            onToggleSelect = { vm.toggleSelect(0, it) }
                        )
                    }
                    Divider(
                        modifier = Modifier
                            .fillMaxHeight()
                            .width(1.dp)
                    )
                    Box(Modifier.weight(1f)) {
                        PaneColumn(
                            pane = right,
                            isActive = activePane == 1,
                            items = rightItems,
                            onActivate = { vm.setActive(1) },
                            onNavigate = { vm.navigate(1, it) },
                            onOpenFile = { openFile(it) },
                            onToggleSelect = { vm.toggleSelect(1, it) }
                        )
                    }
                }
            }
        }
    }

    if (newDialog != null) {
        val isFolder = newDialog == "folder"
        AlertDialog(
            onDismissRequest = { newDialog = null },
            title = {
                Text(
                    if (isFolder) stringResource(R.string.new_folder)
                    else stringResource(R.string.new_file)
                )
            },
            text = {
                OutlinedTextField(
                    value = newName,
                    onValueChange = { newName = it },
                    placeholder = { Text(stringResource(R.string.name_hint)) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            },
            confirmButton = {
                TextButton(onClick = {
                    val name = newName.trim()
                    if (name.isEmpty()) return@TextButton
                    val ok = if (isFolder) {
                        vm.newFolder(active.current, name)
                    } else {
                        vm.newTextFile(active.current, if (name.contains(".")) name else "$name.txt")
                    }
                    if (!ok) {
                        scope.launch {
                            snackbarHostState.showSnackbar(
                                context.getString(R.string.name_exists)
                            )
                        }
                    }
                    newDialog = null
                }) {
                    Text(stringResource(R.string.confirm))
                }
            },
            dismissButton = {
                TextButton(onClick = { newDialog = null }) {
                    Text(stringResource(R.string.cancel))
                }
            }
        )
    }

    if (renameTarget != null) {
        val target = renameTarget!!
        AlertDialog(
            onDismissRequest = { renameTarget = null },
            title = { Text(stringResource(R.string.rename)) },
            text = {
                OutlinedTextField(
                    value = renameName,
                    onValueChange = { renameName = it },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            },
            confirmButton = {
                TextButton(onClick = {
                    val name = renameName.trim()
                    if (name.isNotEmpty() && name != target.name) {
                        if (!vm.renameFile(target, name)) {
                            scope.launch {
                                snackbarHostState.showSnackbar(
                                    context.getString(R.string.name_exists)
                                )
                            }
                        }
                    }
                    vm.clearSelection(activePane)
                    renameTarget = null
                }) {
                    Text(stringResource(R.string.confirm))
                }
            },
            dismissButton = {
                TextButton(onClick = { renameTarget = null }) {
                    Text(stringResource(R.string.cancel))
                }
            }
        )
    }

    if (deleteConfirm) {
        AlertDialog(
            onDismissRequest = { deleteConfirm = false },
            title = { Text(stringResource(R.string.delete_title, active.selected.size)) },
            text = { Text(stringResource(R.string.delete_body)) },
            confirmButton = {
                TextButton(onClick = {
                    deleteConfirm = false
                    vm.deleteSelection(activePane)
                }) {
                    Text(stringResource(R.string.delete))
                }
            },
            dismissButton = {
                TextButton(onClick = { deleteConfirm = false }) {
                    Text(stringResource(R.string.cancel))
                }
            }
        )
    }

    if (detailsFile != null) {
        val file = detailsFile!!
        val type = fileTypeOf(file)
        AlertDialog(
            onDismissRequest = { detailsFile = null },
            title = { Text(file.name) },
            text = {
                Column {
                    Text(stringResource(if (type == FileType.FOLDER) R.string.is_folder else R.string.is_file))
                    Text(stringResource(R.string.file_path) + ": " + file.absolutePath)
                    if (type != FileType.FOLDER) {
                        Text(stringResource(R.string.file_size) + ": " + formatSize(file.length()))
                    }
                    Text(stringResource(R.string.file_date) + ": " + formatDate(file.lastModified()))
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    detailsFile = null
                    vm.clearSelection(activePane)
                    if (type != FileType.FOLDER) {
                        if (!openFileExternally(context, file)) {
                            scope.launch {
                                snackbarHostState.showSnackbar(
                                    context.getString(R.string.no_app_to_open)
                                )
                            }
                        }
                    }
                }) {
                    Text(stringResource(R.string.open_with))
                }
            },
            dismissButton = {
                TextButton(onClick = {
                    detailsFile = null
                    vm.clearSelection(activePane)
                }) {
                    Text(stringResource(R.string.cancel))
                }
            }
        )
    }
}

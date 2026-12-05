@file:OptIn(ExperimentalFoundationApi::class)

package com.tuxunmanager.android

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Archive
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material.icons.filled.Audiotrack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.DriveFileMove
import androidx.compose.material.icons.filled.DriveFileRenameOutline
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.InsertDriveFile
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.PhoneAndroid
import androidx.compose.material.icons.filled.SdStorage
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.SwapHoriz
import androidx.compose.material.icons.filled.Unarchive
import androidx.compose.material.icons.filled.Videocam
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.core.content.FileProvider
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File

/** MT's plain blue text, used for every dialog / bar button instead
 *  of the big rounded capsule buttons. */
private val MtBlue = Color(0xFF1E88E5)

/** MT's dark top bar colour. */
private val MtTopBar = Color(0xFF212121)
private val MtTopBarSub = Color(0xFFBDBDBD)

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

/** Share one or more files with another app through FileProvider. */
fun shareFiles(context: Context, files: List<File>): Boolean {
    return try {
        val uris = files.map { file ->
            FileProvider.getUriForFile(
                context, context.packageName + ".fileprovider", file
            )
        }
        val intent = if (uris.size == 1) {
            Intent(Intent.ACTION_SEND).apply {
                putExtra(Intent.EXTRA_STREAM, uris[0])
            }
        } else {
            Intent(Intent.ACTION_SEND_MULTIPLE).apply {
                putParcelableArrayListExtra(Intent.EXTRA_STREAM, ArrayList(uris))
            }
        }.apply {
            type = "*/*"
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        context.startActivity(Intent.createChooser(intent, null))
        true
    } catch (_: Exception) {
        false
    }
}

@Composable
internal fun FileTypeIcon(type: FileType, modifier: Modifier = Modifier) {
    when (type) {
        FileType.FOLDER -> Icon(
            painter = painterResource(R.drawable.ic_folder),
            contentDescription = null,
            tint = Color.Unspecified,
            modifier = modifier.size(30.dp)
        )
        FileType.ZIP -> Icon(
            painter = painterResource(R.drawable.ic_zip),
            contentDescription = null,
            tint = Color.Unspecified,
            modifier = modifier.size(30.dp)
        )
        FileType.TEXT -> Icon(
            painter = painterResource(R.drawable.ic_text),
            contentDescription = null,
            tint = Color.Unspecified,
            modifier = modifier.size(30.dp)
        )
        FileType.APK -> Icon(
            painter = painterResource(R.drawable.ic_apk),
            contentDescription = null,
            tint = Color.Unspecified,
            modifier = modifier.size(30.dp)
        )
        FileType.DEX -> Icon(
            Icons.Filled.Code, null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = modifier.size(30.dp)
        )
        FileType.IMAGE -> Icon(
            Icons.Filled.Image, null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = modifier.size(30.dp)
        )
        FileType.VIDEO -> Icon(
            Icons.Filled.Videocam, null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = modifier.size(30.dp)
        )
        FileType.AUDIO -> Icon(
            Icons.Filled.Audiotrack, null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = modifier.size(30.dp)
        )
        FileType.OTHER -> Icon(
            Icons.Filled.InsertDriveFile, null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = modifier.size(30.dp)
        )
    }
}

/** One file row, MT-sized: 30dp icon, 15sp name, ~49dp tall. */
@Composable
private fun FileRow(
    item: FileItem,
    selected: Boolean,
    selecting: Boolean,
    onClick: () -> Unit,
    onLongClick: () -> Unit,
    onIconClick: () -> Unit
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
            .padding(horizontal = 12.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Tapping the leading icon toggles selection (MT); in
        // selection mode the icon becomes a check circle.
        Box(
            modifier = Modifier.combinedClickable(
                onClick = onIconClick, onLongClick = onLongClick
            ),
            contentAlignment = Alignment.Center
        ) {
            if (selecting) {
                if (selected) {
                    Icon(
                        Icons.Filled.Check, null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(24.dp)
                    )
                } else {
                    Box(
                        Modifier
                            .size(24.dp)
                            .border(
                                1.5.dp,
                                MaterialTheme.colorScheme.onSurfaceVariant,
                                CircleShape
                            )
                    )
                }
            } else {
                FileTypeIcon(item.type)
            }
        }
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text(
                text = item.file.name,
                style = MaterialTheme.typography.bodyLarge.copy(fontSize = 15.sp),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = formatDate(item.lastModified),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        if (item.linkTarget != null) {
            Text(
                text = "->",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(Modifier.width(8.dp))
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

/** The ".." row at the top of every directory (MT): back to parent. */
@Composable
private fun ParentRow(onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 12.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        FileTypeIcon(FileType.FOLDER)
        Spacer(Modifier.width(12.dp))
        Text(
            text = "..",
            style = MaterialTheme.typography.bodyLarge.copy(fontSize = 15.sp)
        )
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
    onToggleSelect: (String) -> Unit,
    onLongPress: (FileItem) -> Unit,
    onGoUp: () -> Unit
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
        LazyColumn(Modifier.fillMaxSize()) {
            // No ".." at the filesystem root: there is no parent.
            // Hidden while searching: the list is filtered then.
            if (pane.current.parentFile != null && pane.query.isEmpty()) {
                item(key = "..") {
                    ParentRow(onClick = {
                        onActivate()
                        onGoUp()
                    })
                }
            }
            if (items.isEmpty()) {
                item(key = "empty") {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(32.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = stringResource(R.string.empty_folder),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            } else {
                items(items, key = { it.file.absolutePath }) { item ->
                    val selected = pane.selected.contains(item.file.absolutePath)
                    val selecting = pane.selected.isNotEmpty()
                    FileRow(
                        item = item,
                        selected = selected,
                        selecting = selecting,
                        onClick = {
                            onActivate()
                            if (selecting) {
                                onToggleSelect(item.file.absolutePath)
                            } else if (item.type == FileType.FOLDER) {
                                onNavigate(item.file)
                            } else {
                                onOpenFile(item)
                            }
                        },
                        onLongClick = { onLongPress(item) },
                        onIconClick = {
                            onActivate()
                            onToggleSelect(item.file.absolutePath)
                        }
                    )
                }
            }
        }
    }
}

/** MT-style plain blue text button: no background, no border,
 *  no capsule. */
@Composable
private fun MtTextButton(text: String, onClick: () -> Unit) {
    TextButton(
        onClick = onClick,
        colors = ButtonDefaults.textButtonColors(contentColor = MtBlue),
        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp)
    ) {
        Text(text)
    }
}

/** MT-style dialog: white card, small 4dp corners, blue-underline
 *  input, plain blue text buttons (cancel on the left, actions
 *  on the right). */
@Composable
private fun MtDialog(
    onDismiss: () -> Unit,
    title: String,
    leftButton: @Composable RowScope.() -> Unit,
    rightButtons: @Composable RowScope.() -> Unit,
    content: @Composable () -> Unit
) {
    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(4.dp),
            color = MaterialTheme.colorScheme.surface
        ) {
            Column(Modifier.padding(20.dp)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium
                )
                Spacer(Modifier.height(12.dp))
                content()
                Spacer(Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row { leftButton() }
                    Row { rightButtons() }
                }
            }
        }
    }
}

/** One cell of the long-press popup menu: icon + text. */
@Composable
private fun MenuCell(icon: ImageVector, label: String, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .clickable(onClick = onClick)
            .padding(horizontal = 12.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, null, modifier = Modifier.size(24.dp))
        Spacer(Modifier.width(8.dp))
        Text(
            text = label,
            fontSize = 15.sp,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
private fun DrawerSectionLabel(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier.padding(start = 16.dp, top = 16.dp, bottom = 4.dp)
    )
}

/** One "Local" row in the drawer: icon, name, used/free + usage bar.
 *  Tap to go there, long-press to copy the path. */
@Composable
private fun DrawerLocalRow(
    title: String,
    path: String,
    icon: ImageVector,
    stats: Pair<Long, Long>?,
    onClick: () -> Unit,
    onLongClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .combinedClickable(onClick = onClick, onLongClick = onLongClick)
            .padding(horizontal = 16.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            icon, null,
            modifier = Modifier.size(24.dp),
            tint = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(Modifier.width(16.dp))
        Column(Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyLarge.copy(fontSize = 15.sp)
            )
            if (stats != null) {
                val used = stats.first - stats.second
                Text(
                    text = stringResource(
                        R.string.drawer_used_free,
                        formatSize(used), formatSize(stats.second)
                    ),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.height(4.dp))
                LinearProgressIndicator(
                    progress = if (stats.first > 0) {
                        used.toFloat() / stats.first.toFloat()
                    } else {
                        0f
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(4.dp)
                )
            } else {
                Text(
                    text = path,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun DrawerToolRow(title: String, icon: ImageVector, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            icon, null,
            modifier = Modifier.size(24.dp),
            tint = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(Modifier.width(16.dp))
        Text(
            text = title,
            style = MaterialTheme.typography.bodyLarge.copy(fontSize = 15.sp)
        )
    }
}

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
    val clipboardManager = LocalClipboardManager.current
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
    var newDialog by remember { mutableStateOf(false) }
    var newName by remember { mutableStateOf("") }
    var gotoDialog by remember { mutableStateOf(false) }
    var gotoText by remember { mutableStateOf(TextFieldValue("")) }
    var menuTarget by remember { mutableStateOf<File?>(null) }
    var renameTarget by remember { mutableStateOf<File?>(null) }
    var renameName by remember { mutableStateOf("") }
    var deleteConfirm by remember { mutableStateOf(false) }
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
    val rootStats by produceState<Pair<Long, Long>?>(
        initialValue = null, key1 = refreshTick
    ) {
        value = withContext(Dispatchers.IO) { storageStatsFor(File("/")) }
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

    fun showSnackbar(resId: Int) {
        scope.launch {
            snackbarHostState.showSnackbar(context.getString(resId))
        }
    }

    fun createNew(isFolder: Boolean) {
        val name = newName.trim()
        if (name.isEmpty()) {
            showSnackbar(R.string.name_empty)
            return
        }
        val ok = if (isFolder) {
            vm.newFolder(active.current, name)
        } else {
            vm.newTextFile(active.current, if (name.contains(".")) name else "$name.txt")
        }
        if (!ok) {
            showSnackbar(R.string.name_exists)
            return
        }
        newDialog = false
    }

    fun copyLocalPath(path: String) {
        clipboardManager.setText(AnnotatedString(path))
        Toast.makeText(
            context, context.getString(R.string.copied_path), Toast.LENGTH_SHORT
        ).show()
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                Column(
                    modifier = Modifier.verticalScroll(rememberScrollState())
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.ic_launcher_foreground),
                            contentDescription = null,
                            tint = Color.Unspecified,
                            modifier = Modifier.size(40.dp)
                        )
                        Spacer(Modifier.width(12.dp))
                        Column {
                            Text(
                                text = stringResource(R.string.app_name),
                                style = MaterialTheme.typography.titleMedium
                            )
                            Text(
                                text = stringResource(R.string.version) +
                                    " " + BuildConfig.VERSION_NAME,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                    DrawerSectionLabel(stringResource(R.string.drawer_local))
                    DrawerLocalRow(
                        title = stringResource(R.string.drawer_root),
                        path = "/",
                        icon = Icons.Filled.PhoneAndroid,
                        stats = rootStats,
                        onClick = {
                            scope.launch { drawerState.close() }
                            vm.navigate(activePane, File("/"))
                        },
                        onLongClick = { copyLocalPath("/") }
                    )
                    DrawerLocalRow(
                        title = stringResource(R.string.drawer_internal),
                        path = externalRoot().absolutePath,
                        icon = Icons.Filled.SdStorage,
                        stats = stats,
                        onClick = {
                            scope.launch { drawerState.close() }
                            vm.navigate(activePane, externalRoot())
                        },
                        onLongClick = { copyLocalPath(externalRoot().absolutePath) }
                    )
                    DrawerSectionLabel(stringResource(R.string.drawer_tools))
                    DrawerToolRow(
                        title = stringResource(R.string.settings),
                        icon = Icons.Filled.Settings,
                        onClick = {
                            scope.launch { drawerState.close() }
                            onOpenSettings()
                        }
                    )
                    DrawerToolRow(
                        title = stringResource(R.string.about),
                        icon = Icons.Filled.Info,
                        onClick = {
                            scope.launch { drawerState.close() }
                            onOpenAbout()
                        }
                    )
                }
            }
        }
    ) {
        Scaffold(
            topBar = {
                // MT's dark top bar, 48dp: hamburger, path + counts,
                // search + more. No M3 large top bar.
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(MtTopBar)
                        .statusBarsPadding()
                        .height(48.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (selecting) {
                        IconButton(onClick = { vm.clearSelection(activePane) }) {
                            Icon(
                                Icons.Filled.Close, stringResource(R.string.cancel),
                                tint = Color.White
                            )
                        }
                        Text(
                            text = stringResource(
                                R.string.selected_count, active.selected.size
                            ),
                            color = Color.White,
                            fontSize = 16.sp,
                            modifier = Modifier.weight(1f)
                        )
                        if (active.selected.size == 1) {
                            IconButton(onClick = {
                                onOpenViewer(
                                    ViewerTarget.Hex(File(active.selected.first()))
                                )
                            }) {
                                Icon(
                                    Icons.Filled.Code, stringResource(R.string.hex_view),
                                    tint = Color.White
                                )
                            }
                        }
                    } else {
                        IconButton(onClick = { scope.launch { drawerState.open() } }) {
                            Icon(
                                Icons.Filled.Menu, stringResource(R.string.menu),
                                tint = Color.White
                            )
                        }
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .clickable {
                                    val path = active.current.absolutePath
                                    gotoText = TextFieldValue(
                                        path, TextRange(0, path.length)
                                    )
                                    gotoDialog = true
                                }
                        ) {
                            Text(
                                text = active.current.absolutePath,
                                color = Color.White,
                                fontSize = 18.sp,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = stringResource(
                                    R.string.folders_files, folderCount, fileCount
                                ) + "  " + storageText,
                                color = MtTopBarSub,
                                fontSize = 12.sp,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        IconButton(onClick = { searching = !searching }) {
                            Icon(
                                Icons.Filled.Search, stringResource(R.string.search),
                                tint = Color.White
                            )
                        }
                        Box {
                            IconButton(onClick = { sortMenuOpen = true }) {
                                Icon(
                                    Icons.Filled.MoreVert, stringResource(R.string.more),
                                    tint = Color.White
                                )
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
                    }
                }
            },
            bottomBar = {
                Column(Modifier.navigationBarsPadding()) {
                    // Plain blue text buttons, no card, no capsule.
                    if (clipboard != null) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 12.dp, vertical = 4.dp),
                            horizontalArrangement = Arrangement.End,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            MtTextButton(stringResource(R.string.cancel_paste)) {
                                vm.cancelClipboard()
                            }
                            Spacer(Modifier.width(8.dp))
                            MtTextButton(stringResource(R.string.paste_here)) {
                                vm.pasteInto(activePane)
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
                        IconButton(onClick = {
                            newName = ""
                            newDialog = true
                        }) {
                            Icon(Icons.Filled.Add, stringResource(R.string.new_item))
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
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp, vertical = 6.dp)
                    ) {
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
                        MtTextButton(stringResource(R.string.go_to_settings)) {
                            onRequestPermission()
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
                            onToggleSelect = { vm.toggleSelect(0, it) },
                            onLongPress = { item ->
                                vm.setActive(0)
                                if (!left.selected.contains(item.file.absolutePath)) {
                                    vm.selectOnly(0, item.file.absolutePath)
                                }
                                menuTarget = item.file
                            },
                            onGoUp = { vm.goUp(0) }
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
                            onToggleSelect = { vm.toggleSelect(1, it) },
                            onLongPress = { item ->
                                vm.setActive(1)
                                if (!right.selected.contains(item.file.absolutePath)) {
                                    vm.selectOnly(1, item.file.absolutePath)
                                }
                                menuTarget = item.file
                            },
                            onGoUp = { vm.goUp(1) }
                        )
                    }
                }
            }
        }
    }

    // Long-press popup menu (MT): floating two-column card, only the
    // actions this app already has.
    if (menuTarget != null) {
        val single = active.selected.size == 1
        val singleFile = if (single) File(active.selected.first()) else null
        val isZip = singleFile != null && fileTypeOf(singleFile) == FileType.ZIP
        Dialog(onDismissRequest = { menuTarget = null }) {
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = MaterialTheme.colorScheme.surface,
                tonalElevation = 8.dp
            ) {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    modifier = Modifier.padding(8.dp)
                ) {
                    item {
                        MenuCell(Icons.Filled.ContentCopy, stringResource(R.string.copy)) {
                            menuTarget = null
                            vm.copySelection(activePane, false)
                        }
                    }
                    item {
                        MenuCell(Icons.Filled.DriveFileMove, stringResource(R.string.move)) {
                            menuTarget = null
                            vm.copySelection(activePane, true)
                        }
                    }
                    item {
                        MenuCell(Icons.Filled.Delete, stringResource(R.string.delete)) {
                            menuTarget = null
                            deleteConfirm = true
                        }
                    }
                    if (single && singleFile != null) {
                        item {
                            MenuCell(Icons.Filled.DriveFileRenameOutline, stringResource(R.string.rename)) {
                                menuTarget = null
                                renameTarget = singleFile
                                renameName = singleFile.name
                            }
                        }
                    }
                    item {
                        MenuCell(Icons.Filled.Archive, stringResource(R.string.menu_compress)) {
                            menuTarget = null
                            vm.compressSelection(activePane)
                        }
                    }
                    if (single && singleFile != null) {
                        item {
                            MenuCell(Icons.Filled.Info, stringResource(R.string.details_title)) {
                                menuTarget = null
                                onOpenViewer(ViewerTarget.FileDetails(singleFile))
                            }
                        }
                    }
                    item {
                        MenuCell(Icons.Filled.Share, stringResource(R.string.menu_share)) {
                            menuTarget = null
                            if (!shareFiles(context, active.selected.map { File(it) })) {
                                showSnackbar(R.string.no_app_to_open)
                            }
                        }
                    }
                    if (isZip) {
                        item {
                            MenuCell(Icons.Filled.Unarchive, stringResource(R.string.menu_unzip)) {
                                menuTarget = null
                                vm.unzipSelection(activePane)
                            }
                        }
                    }
                }
            }
        }
    }

    // New file / folder (MT): one dialog, name field, cancel on the
    // left, file / folder on the right.
    if (newDialog) {
        MtDialog(
            onDismiss = { newDialog = false },
            title = stringResource(R.string.new_dialog_title),
            leftButton = {
                MtTextButton(stringResource(R.string.cancel)) { newDialog = false }
            },
            rightButtons = {
                MtTextButton(stringResource(R.string.new_file_btn)) { createNew(false) }
                MtTextButton(stringResource(R.string.new_folder_btn)) { createNew(true) }
            }
        ) {
            TextField(
                value = newName,
                onValueChange = { newName = it },
                placeholder = { Text(stringResource(R.string.name_hint)) },
                singleLine = true,
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    focusedIndicatorColor = MtBlue,
                    unfocusedIndicatorColor = MtBlue
                ),
                modifier = Modifier.fillMaxWidth()
            )
        }
    }

    // Go to path (MT): tap the path in the top bar.
    if (gotoDialog) {
        MtDialog(
            onDismiss = { gotoDialog = false },
            title = stringResource(R.string.goto_title),
            leftButton = {
                MtTextButton(stringResource(R.string.goto_paste)) {
                    val clip = clipboardManager.getText()?.text
                    if (clip != null) {
                        gotoText = TextFieldValue(clip, TextRange(0, clip.length))
                    }
                }
            },
            rightButtons = {
                MtTextButton(stringResource(R.string.cancel)) { gotoDialog = false }
                MtTextButton(stringResource(R.string.confirm)) {
                    if (vm.navigateToPath(activePane, gotoText.text)) {
                        gotoDialog = false
                    } else {
                        showSnackbar(R.string.goto_not_found)
                    }
                }
            }
        ) {
            TextField(
                value = gotoText,
                onValueChange = { gotoText = it },
                singleLine = true,
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    focusedIndicatorColor = MtBlue,
                    unfocusedIndicatorColor = MtBlue
                ),
                modifier = Modifier.fillMaxWidth()
            )
        }
    }

    if (renameTarget != null) {
        val target = renameTarget!!
        MtDialog(
            onDismiss = { renameTarget = null },
            title = stringResource(R.string.rename),
            leftButton = {
                MtTextButton(stringResource(R.string.cancel)) { renameTarget = null }
            },
            rightButtons = {
                MtTextButton(stringResource(R.string.confirm)) {
                    val name = renameName.trim()
                    if (name.isNotEmpty() && name != target.name) {
                        if (!vm.renameFile(target, name)) {
                            showSnackbar(R.string.name_exists)
                            return@MtTextButton
                        }
                    }
                    vm.clearSelection(activePane)
                    renameTarget = null
                }
            }
        ) {
            TextField(
                value = renameName,
                onValueChange = { renameName = it },
                singleLine = true,
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    focusedIndicatorColor = MtBlue,
                    unfocusedIndicatorColor = MtBlue
                ),
                modifier = Modifier.fillMaxWidth()
            )
        }
    }

    if (deleteConfirm) {
        MtDialog(
            onDismiss = { deleteConfirm = false },
            title = stringResource(R.string.delete_title, active.selected.size),
            leftButton = {
                MtTextButton(stringResource(R.string.cancel)) { deleteConfirm = false }
            },
            rightButtons = {
                MtTextButton(stringResource(R.string.delete)) {
                    deleteConfirm = false
                    vm.deleteSelection(activePane)
                }
            }
        ) {
            Text(stringResource(R.string.delete_body))
        }
    }
}

@file:OptIn(ExperimentalFoundationApi::class)

package com.tuxunmanager.android

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.gestures.awaitHorizontalTouchSlopOrCancellation
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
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
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Archive
import androidx.compose.material.icons.filled.Build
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
import androidx.compose.foundation.BorderStroke
import androidx.compose.material3.Divider
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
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
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.input.pointer.positionChange
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.Popup
import androidx.compose.ui.window.PopupProperties
import androidx.core.content.FileProvider
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeoutOrNull
import java.io.File

/**
 * Swipe-to-select gesture (MT): a horizontal swipe on a row selects it.
 * Only consumes the gesture once horizontal touch slop is passed, so
 * taps, long-presses and vertical scrolling pass through untouched.
 * [onSwipe] fires when the swipe starts; [onSwipeHold] fires when the
 * finger stays down without moving for ~400ms after the swipe (the
 * range-select hold).
 */
private fun Modifier.swipeSelect(
    onSwipe: () -> Unit,
    onSwipeHold: () -> Unit
): Modifier = pointerInput(onSwipe, onSwipeHold) {
    awaitPointerEventScope {
        while (true) {
            val down = awaitFirstDown()
            val slop = awaitHorizontalTouchSlopOrCancellation(down.id) { change, _ ->
                change.consume()
            } ?: continue
            slop.consume()
            onSwipe()
            var holdFired = false
            var done = false
            while (!done && !holdFired) {
                val event = withTimeoutOrNull(400) { awaitPointerEvent() }
                if (event == null) {
                    onSwipeHold()
                    holdFired = true
                    break
                }
                val change = event.changes.firstOrNull { it.id == down.id }
                if (change == null || !change.pressed) {
                    done = true
                    break
                }
                if (change.positionChange() != Offset.Zero) change.consume()
            }
            // Hold fired: keep consuming until the finger lifts, so the
            // list does not start scrolling under it.
            if (holdFired) {
                while (true) {
                    val event = awaitPointerEvent()
                    val change = event.changes.firstOrNull { it.id == down.id }
                    if (change == null || !change.pressed) break
                    change.consume()
                }
            }
        }
    }
}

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
internal fun FileTypeIcon(
    type: FileType,
    modifier: Modifier = Modifier,
    iconSize: Dp = 27.dp
) {
    when (type) {
        FileType.FOLDER -> Icon(
            painter = painterResource(R.drawable.ic_folder),
            contentDescription = null,
            tint = Color.Unspecified,
            modifier = modifier.size(iconSize)
        )
        FileType.ZIP -> Icon(
            painter = painterResource(R.drawable.ic_zip),
            contentDescription = null,
            tint = Color.Unspecified,
            modifier = modifier.size(iconSize)
        )
        FileType.TEXT -> Icon(
            painter = painterResource(R.drawable.ic_text),
            contentDescription = null,
            tint = Color.Unspecified,
            modifier = modifier.size(iconSize)
        )
        FileType.APK -> Icon(
            painter = painterResource(R.drawable.ic_apk),
            contentDescription = null,
            tint = Color.Unspecified,
            modifier = modifier.size(iconSize)
        )
        FileType.DEX -> Icon(
            Icons.Filled.Code, null,
            tint = MaterialTheme.colorScheme.onSurface,
            modifier = modifier.size(iconSize)
        )
        FileType.IMAGE -> Icon(
            Icons.Filled.Image, null,
            tint = MaterialTheme.colorScheme.onSurface,
            modifier = modifier.size(iconSize)
        )
        FileType.VIDEO -> Icon(
            Icons.Filled.Videocam, null,
            tint = MaterialTheme.colorScheme.onSurface,
            modifier = modifier.size(iconSize)
        )
        FileType.AUDIO -> Icon(
            Icons.Filled.Audiotrack, null,
            tint = MaterialTheme.colorScheme.onSurface,
            modifier = modifier.size(iconSize)
        )
        FileType.OTHER -> Icon(
            Icons.Filled.InsertDriveFile, null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = modifier.size(iconSize)
        )
    }
}

/** One file row, MT-sized: 27dp icon, 14sp name, 11sp date, ~44dp tall.
 *  Selected rows get MT's light-blue background. Multi-select only comes
 *  from swiping (see [swipeSelect]); tapping the icon is the same as
 *  tapping the row. */
@Composable
private fun FileRow(
    item: FileItem,
    selected: Boolean,
    onClick: () -> Unit,
    onLongClick: () -> Unit,
    onSwipe: () -> Unit,
    onSwipeHold: () -> Unit
) {
    val background = if (selected) MtSelected else Color.Transparent
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(background)
            // v0.1.83: padding BEFORE swipeSelect/combinedClickable, so
            // the whole row (not just the text line) takes taps — before,
            // the 5dp strips above and below the row were dead.
            .padding(horizontal = 12.dp, vertical = 5.dp)
            .swipeSelect(onSwipe = onSwipe, onSwipeHold = onSwipeHold)
            .combinedClickable(onClick = onClick, onLongClick = onLongClick),
        verticalAlignment = Alignment.CenterVertically
    ) {
        FileTypeIcon(item.type)
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text(
                text = item.file.name,
                fontSize = 14.sp,
                lineHeight = 20.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                // MT: date and size share the second line; folders
                // show the date only.
                text = if (item.type == FileType.FOLDER) {
                    formatDate(item.lastModified)
                } else {
                    formatDate(item.lastModified) + "  " + formatSize(item.size)
                },
                fontSize = 11.sp,
                lineHeight = 14.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        if (item.linkTarget != null) {
            Text(
                text = "->",
                fontSize = 11.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(Modifier.width(8.dp))
        }
    }
}

/** The ".." row at the top of every directory (MT): back to parent. */
@Composable
private fun ParentRow(onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 5.dp)
            .clickable(onClick = onClick),
        verticalAlignment = Alignment.CenterVertically
    ) {
        FileTypeIcon(FileType.FOLDER)
        Spacer(Modifier.width(12.dp))
        Text(
            text = "..",
            fontSize = 14.sp,
            lineHeight = 20.sp
        )
    }
}

@Composable
private fun PaneColumn(
    pane: PaneState,
    listing: DirList?,
    listState: LazyListState,
    onActivate: () -> Unit,
    onNavigate: (File) -> Unit,
    onOpenFile: (FileItem) -> Unit,
    onToggleSelect: (String) -> Unit,
    onLongPress: (FileItem) -> Unit,
    onSwipeSelect: (Int, Boolean) -> Unit,
    onGoUp: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxHeight()
            .clickable(onClick = onActivate)
    ) {
        // MT has no header strip above the panes: the dark top bar
        // already shows the active pane's path and counts.
        LazyColumn(state = listState, modifier = Modifier.fillMaxSize()) {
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
            val items = listing?.items
            if (listing == null) {
                // Still loading: show nothing rather than a wrong
                // "empty" flash.
            } else if (!listing.readable) {
                // Cannot read this directory at all: say so plainly,
                // never pretend it is empty. ".." above still leads out.
                item(key = "unreadable") {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(32.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = stringResource(R.string.dir_unreadable_title),
                            style = MaterialTheme.typography.titleMedium
                        )
                        Spacer(Modifier.height(8.dp))
                        Text(
                            text = stringResource(R.string.dir_unreadable_hint),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(Modifier.height(12.dp))
                        MtTextButton(stringResource(R.string.go_up)) {
                            onActivate()
                            onGoUp()
                        }
                    }
                }
            } else if (items.isNullOrEmpty()) {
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
                itemsIndexed(items, key = { _, it -> it.file.absolutePath }) { index, item ->
                    val selected = pane.selected.contains(item.file.absolutePath)
                    val selecting = pane.selected.isNotEmpty()
                    FileRow(
                        item = item,
                        selected = selected,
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
                        onSwipe = {
                            onActivate()
                            onSwipeSelect(index, false)
                        },
                        onSwipeHold = {
                            onActivate()
                            onSwipeSelect(index, true)
                        }
                    )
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
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 12.dp)
            .clickable(onClick = onClick),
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

/** Same cell, but with a self-drawn vector drawable instead of a
 *  Material icon (star / history are drawn in res/drawable). */
@Composable
private fun MenuCellPainter(painterRes: Int, label: String, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 12.dp)
            .clickable(onClick = onClick),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painter = painterResource(painterRes), null,
            modifier = Modifier.size(24.dp)
        )
        Spacer(Modifier.width(8.dp))
        Text(
            text = label,
            fontSize = 15.sp,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

/** One row of the instant (no-animation) popup menu: text + check. */
@Composable
private fun PopupMenuRow(text: String, checked: Boolean, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp)
            .clickable(onClick = onClick),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = text,
            fontSize = 15.sp,
            modifier = Modifier.weight(1f)
        )
        if (checked) {
            Icon(Icons.Filled.Check, null, modifier = Modifier.size(20.dp))
        }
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
            // v0.1.83: padding BEFORE combinedClickable, so the whole
            // row takes taps — before, the 10dp strips above and below
            // the row were dead.
            .padding(horizontal = 16.dp, vertical = 10.dp)
            .combinedClickable(onClick = onClick, onLongClick = onLongClick),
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
                MtSquareProgress(
                    fraction = if (stats.first > 0) {
                        used.toFloat() / stats.first.toFloat()
                    } else {
                        0f
                    }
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
            // v0.1.83: padding BEFORE clickable, so the whole row takes
            // taps — before, the 12dp strips above and below were dead.
            .padding(horizontal = 16.dp, vertical = 12.dp)
            .clickable(onClick = onClick),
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

/** One favorites / history row in the drawer: icon, directory name,
 *  full path underneath. Tap to go there, long-press to remove.
 *  Since v0.1.74 a row can also be a file: then [fileType] is set,
 *  the row shows that type's icon instead of [painterRes], and the
 *  tap opens the file instead of navigating. */
@Composable
private fun DrawerSavedRow(
    name: String,
    path: String,
    painterRes: Int,
    fileType: FileType? = null,
    onClick: () -> Unit,
    onLongClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            // v0.1.83: padding BEFORE combinedClickable, so the whole
            // row takes taps — before, the 10dp strips above and below
            // the row were dead.
            .padding(horizontal = 16.dp, vertical = 10.dp)
            .combinedClickable(onClick = onClick, onLongClick = onLongClick),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (fileType != null) {
            FileTypeIcon(fileType, iconSize = 24.dp)
        } else {
            Icon(
                painter = painterResource(painterRes), null,
                modifier = Modifier.size(24.dp),
                tint = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Spacer(Modifier.width(16.dp))
        Column(Modifier.weight(1f)) {
            Text(
                text = name,
                style = MaterialTheme.typography.bodyLarge.copy(fontSize = 15.sp),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = path,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

/** Grey one-line hint under an empty drawer section. */
@Composable
private fun DrawerEmptyHint(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier.padding(start = 16.dp, top = 4.dp, bottom = 8.dp)
    )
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
    val haptic = LocalHapticFeedback.current
    val density = LocalDensity.current
    val scope = rememberCoroutineScope()
    val drawerState = rememberDrawerState(DrawerValue.Closed)
    var snack by remember { mutableStateOf<MtSnack?>(null) }

    // A prompt bar clears itself: plain messages after 3s, one with
    // an action ("撤销") after 5s.
    LaunchedEffect(snack) {
        val current = snack ?: return@LaunchedEffect
        delay(current.durationMs)
        snack = null
    }

    val left by vm.left.collectAsState()
    val right by vm.right.collectAsState()
    val activePane by vm.activePane.collectAsState()
    val clipboard by vm.clipboard.collectAsState()
    val busy by vm.busy.collectAsState()
    val busyProgress by vm.busyProgress.collectAsState()
    val favorites by vm.favorites.collectAsState()
    val history by vm.history.collectAsState()
    val sortMode by vm.sortMode.collectAsState()
    val sortAscending by vm.sortAscending.collectAsState()
    val refreshTick by vm.refreshTick.collectAsState()

    // One list state per pane: scrolling a pane makes it the active pane,
    // and the ⇄ button reads the active pane's position from here.
    val leftListState = rememberLazyListState()
    val rightListState = rememberLazyListState()

    val active = if (activePane == 0) left else right
    val selecting = active.selected.isNotEmpty()

    var searching by remember { mutableStateOf(false) }
    var sortMenuOpen by remember { mutableStateOf(false) }
    var newDialog by remember { mutableStateOf(false) }
    var newName by remember { mutableStateOf("") }
    var gotoDialog by remember { mutableStateOf(false) }
    var gotoText by remember { mutableStateOf(TextFieldValue("")) }
    // Long-press menu targets (absolute paths): the pressed item when it
    // is not selected, the whole selection when it is. Long-press never
    // changes the selection.
    var menuTargets by remember { mutableStateOf<List<String>>(emptyList()) }
    var renameTarget by remember { mutableStateOf<File?>(null) }
    var renameName by remember { mutableStateOf("") }
    // Batch-rename targets + prefix/suffix (multi-select menu).
    var renameBatchTargets by remember { mutableStateOf<List<String>>(emptyList()) }
    var renamePrefix by remember { mutableStateOf("") }
    var renameSuffix by remember { mutableStateOf("") }
    var clearHistoryConfirm by remember { mutableStateOf(false) }
    var deleteConfirm by remember { mutableStateOf(false) }
    // Paths the delete confirmation is about (saved when the menu's
    // Delete is tapped, because the menu targets are cleared then).
    var deleteTargets by remember { mutableStateOf<List<String>>(emptyList()) }
    var prevAccess by remember { mutableStateOf(hasAccess) }

    fun swipeHaptic() {
        haptic.performHapticFeedback(HapticFeedbackType.LongPress)
    }

    // Scrolling a pane makes it the active pane (MT: the pane the
    // finger is on is the one that moves).
    LaunchedEffect(leftListState) {
        snapshotFlow { leftListState.isScrollInProgress }.collect { scrolling ->
            if (scrolling) vm.setActive(0)
        }
    }
    LaunchedEffect(rightListState) {
        snapshotFlow { rightListState.isScrollInProgress }.collect { scrolling ->
            if (scrolling) vm.setActive(1)
        }
    }

    // User just granted all-files access in system settings and came
    // back: point both panes at the real storage root.
    LaunchedEffect(hasAccess) {
        if (hasAccess && !prevAccess) {
            vm.resetRoots(externalRoot())
        }
        prevAccess = hasAccess
    }

    // The drawer just opened: drop saved entries that no
    // longer exist, so stale favorites / history rows never linger.
    LaunchedEffect(drawerState) {
        snapshotFlow { drawerState.currentValue }.collect { value ->
            if (value == DrawerValue.Open) vm.pruneDeadSaved()
        }
    }

    LaunchedEffect(Unit) {
        vm.events.collect { event ->
            when (event) {
                is BrowserEvent.Message -> {
                    val text = when {
                        event.arg != null && event.arg2 != null ->
                            context.getString(event.resId, event.arg, event.arg2)
                        event.arg != null ->
                            context.getString(event.resId, event.arg)
                        else -> context.getString(event.resId)
                    }
                    snack = MtSnack(text)
                }
                is BrowserEvent.Deleted -> {
                    snack = MtSnack(
                        text = context.getString(R.string.deleted),
                        actionText = context.getString(R.string.undo),
                        durationMs = 5000L,
                        onAction = {
                            vm.restoreTrash(event.mapping)
                            snack = MtSnack(context.getString(R.string.restored))
                        }
                    )
                }
                is BrowserEvent.ClipboardReady -> {
                    snack = MtSnack(context.getString(R.string.copied_to_clipboard))
                }
            }
        }
    }

    val leftItems by produceState<DirList?>(
        initialValue = null,
        // produceState only has overloads up to 3 keys: pack them in one list.
        key1 = listOf(left.current, sortMode, sortAscending, left.query, refreshTick)
    ) {
        value = withContext(Dispatchers.IO) {
            listDir(left.current, sortMode, sortAscending, left.query)
        }
    }
    val rightItems by produceState<DirList?>(
        initialValue = null,
        key1 = listOf(right.current, sortMode, sortAscending, right.query, refreshTick)
    ) {
        value = withContext(Dispatchers.IO) {
            listDir(right.current, sortMode, sortAscending, right.query)
        }
    }

    // The ⇄ button put a scroll target on the other pane: once its list
    // has loaded for the new directory, jump to the same place and clear it.
    LaunchedEffect(left.scrollTarget, leftItems) {
        val target = left.scrollTarget ?: return@LaunchedEffect
        val listing = leftItems ?: return@LaunchedEffect
        if (listing.items.isNotEmpty()) {
            val hasParentRow = left.current.parentFile != null && left.query.isEmpty()
            val maxListIndex = listing.items.size - 1 + if (hasParentRow) 1 else 0
            leftListState.scrollToItem(target.index.coerceIn(0, maxListIndex), target.offset)
        }
        vm.consumeScrollTarget(0)
    }
    LaunchedEffect(right.scrollTarget, rightItems) {
        val target = right.scrollTarget ?: return@LaunchedEffect
        val listing = rightItems ?: return@LaunchedEffect
        if (listing.items.isNotEmpty()) {
            val hasParentRow = right.current.parentFile != null && right.query.isEmpty()
            val maxListIndex = listing.items.size - 1 + if (hasParentRow) 1 else 0
            rightListState.scrollToItem(target.index.coerceIn(0, maxListIndex), target.offset)
        }
        vm.consumeScrollTarget(1)
    }

    val activeListing = if (activePane == 0) leftItems else rightItems
    val activeItems = activeListing?.items ?: emptyList()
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

    fun showSnackbar(resId: Int) {
        snack = MtSnack(context.getString(resId))
    }

    fun openFile(item: FileItem) {
        // v0.1.74: opening a file records it in history, same list
        // the visited directories live in — newest first, one entry
        // per path. Recorded before opening, so even a file the
        // external app cannot open still shows up as "tried".
        vm.recordFileHistory(item.file)
        when (item.type) {
            FileType.TEXT -> onOpenViewer(ViewerTarget.Text(item.file))
            FileType.IMAGE -> onOpenViewer(ViewerTarget.Image(item.file))
            FileType.APK -> onOpenViewer(ViewerTarget.Apk(item.file))
            FileType.ZIP -> onOpenViewer(ViewerTarget.Zip(item.file))
            FileType.DEX -> onOpenViewer(ViewerTarget.Dex(DexSource.File(item.file)))
            else -> {
                if (!openFileExternally(context, item.file)) {
                    showSnackbar(R.string.no_app_to_open)
                }
            }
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

    /** Jump the active pane to a saved directory (favorites/history).
     *  The drawer already pruned dead entries on open; a directory
     *  deleted since then just gets a plain "not found" toast. */
    fun goToSavedDir(path: String) {
        val dir = File(path)
        scope.launch { drawerState.snapTo(DrawerValue.Closed) }
        if (dir.exists()) {
            vm.navigate(activePane, dir)
        } else {
            showSnackbar(R.string.goto_not_found)
        }
    }

    /** Open a saved entry (favorites/history, v0.1.74): a directory
     *  navigates the active pane there, a file opens in its viewer
     *  — the same openFile the file list uses, so the open is
     *  recorded in history again and the row moves to the front.
     *  A path deleted since the drawer pruned just gets a plain
     *  "not found" toast. Declared here, before the drawer lambda
     *  below that calls it. */
    fun openSavedFile(path: String) {
        val file = File(path)
        scope.launch { drawerState.snapTo(DrawerValue.Closed) }
        if (!file.exists()) {
            showSnackbar(R.string.saved_not_found)
        } else if (file.isDirectory) {
            vm.navigate(activePane, file)
        } else {
            openFile(
                FileItem(file, fileTypeOf(file), file.length(), file.lastModified())
            )
        }
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet(drawerShape = RectangleShape) {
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
                                    ": " + BuildConfig.VERSION_NAME,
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
                            scope.launch { drawerState.snapTo(DrawerValue.Closed) }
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
                            scope.launch { drawerState.snapTo(DrawerValue.Closed) }
                            vm.navigate(activePane, externalRoot())
                        },
                        onLongClick = { copyLocalPath(externalRoot().absolutePath) }
                    )
                    DrawerSectionLabel(stringResource(R.string.drawer_favorites))
                    if (favorites.isEmpty()) {
                        DrawerEmptyHint(stringResource(R.string.fav_empty))
                    } else {
                        favorites.forEach { path ->
                            val saved = File(path)
                            // v0.1.74: a saved file shows its file icon and
                            // opens in its viewer; a directory keeps the
                            // star and navigates the active pane there.
                            val isDir = saved.isDirectory
                            DrawerSavedRow(
                                name = saved.name.ifEmpty { "/" },
                                path = path,
                                painterRes = R.drawable.ic_star,
                                fileType = if (isDir) null else fileTypeOf(saved),
                                onClick = {
                                    if (isDir) goToSavedDir(path) else openSavedFile(path)
                                },
                                onLongClick = {
                                    vm.removeFavorite(path)
                                    Toast.makeText(
                                        context,
                                        context.getString(R.string.fav_removed),
                                        Toast.LENGTH_SHORT
                                    ).show()
                                }
                            )
                        }
                    }
                    DrawerSectionLabel(stringResource(R.string.drawer_history))
                    if (history.isEmpty()) {
                        DrawerEmptyHint(stringResource(R.string.history_empty))
                    } else {
                        history.forEach { path ->
                            val saved = File(path)
                            // v0.1.74: an opened file shows its file icon
                            // and re-opens in its viewer; a visited
                            // directory keeps the history icon and
                            // navigates the active pane there.
                            val isDir = saved.isDirectory
                            DrawerSavedRow(
                                name = saved.name.ifEmpty { "/" },
                                path = path,
                                painterRes = R.drawable.ic_history,
                                fileType = if (isDir) null else fileTypeOf(saved),
                                onClick = {
                                    if (isDir) goToSavedDir(path) else openSavedFile(path)
                                },
                                onLongClick = {
                                    vm.removeHistory(path)
                                    Toast.makeText(
                                        context,
                                        context.getString(R.string.history_removed),
                                        Toast.LENGTH_SHORT
                                    ).show()
                                }
                            )
                        }
                        DrawerToolRow(
                            title = stringResource(R.string.history_clear),
                            icon = Icons.Filled.Delete,
                            onClick = { clearHistoryConfirm = true }
                        )
                    }
                    DrawerSectionLabel(stringResource(R.string.drawer_tools))
                    DrawerToolRow(
                        title = stringResource(R.string.settings),
                        icon = Icons.Filled.Settings,
                        onClick = {
                            scope.launch { drawerState.snapTo(DrawerValue.Closed) }
                            onOpenSettings()
                        }
                    )
                    DrawerToolRow(
                        title = stringResource(R.string.about),
                        icon = Icons.Filled.Info,
                        onClick = {
                            scope.launch { drawerState.snapTo(DrawerValue.Closed) }
                            onOpenAbout()
                        }
                    )
                }
            }
        }
    ) {
        Scaffold(
            topBar = {
                // MT's dark top bar, 84dp: path + counts. No M3 large top bar.
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(MtTopBar)
                        .statusBarsPadding()
                        .height(84.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // MT keeps the path + counts visible in multi-select
                    // and only adds "Selected: N" to the counts line.
                    if (selecting) {
                        IconButton(onClick = { vm.clearSelection(activePane) }) {
                            Icon(
                                Icons.Filled.Close, stringResource(R.string.cancel),
                                tint = Color.White
                            )
                        }
                    } else {
                        IconButton(onClick = { scope.launch { drawerState.snapTo(DrawerValue.Open) } }) {
                            Icon(
                                Icons.Filled.Menu, stringResource(R.string.menu),
                                tint = Color.White
                            )
                        }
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
                            fontSize = 17.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = if (selecting) {
                                stringResource(
                                    R.string.folders_files_selected,
                                    folderCount, fileCount, active.selected.size
                                ) + "  " + storageText
                            } else {
                                stringResource(
                                    R.string.folders_files, folderCount, fileCount
                                ) + "  " + storageText
                            },
                            color = MtTopBarSub,
                            fontSize = 11.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    // Hex view only makes sense for a file: opening it
                    // on a folder showed a misleading "empty file" page.
                    if (selecting && active.selected.size == 1 &&
                        File(active.selected.first()).isFile
                    ) {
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
                    IconButton(onClick = { searching = !searching }) {
                        Icon(
                            Icons.Filled.Search, stringResource(R.string.search),
                            tint = Color.White
                        )
                    }
                    // Sort / settings menu: a plain Popup, no M3 dropdown
                    // expand animation — it appears instantly.
                    Box {
                        IconButton(onClick = { sortMenuOpen = true }) {
                            Icon(
                                Icons.Filled.MoreVert, stringResource(R.string.more),
                                tint = Color.White
                            )
                        }
                        if (sortMenuOpen) {
                            Popup(
                                alignment = Alignment.TopEnd,
                                offset = with(density) {
                                    IntOffset(0, 52.dp.roundToPx())
                                },
                                onDismissRequest = { sortMenuOpen = false },
                                properties = PopupProperties(focusable = true)
                            ) {
                                Surface(
                                    shape = RectangleShape,
                                    border = BorderStroke(
                                        1.dp,
                                        MaterialTheme.colorScheme.outlineVariant
                                    ),
                                    color = MaterialTheme.colorScheme.surface
                                ) {
                                    Column(Modifier.padding(vertical = 4.dp)) {
                                        PopupMenuRow(
                                            text = stringResource(R.string.sort_name),
                                            checked = sortMode == Prefs.SORT_NAME,
                                            onClick = {
                                                vm.setSortMode(Prefs.SORT_NAME)
                                                sortMenuOpen = false
                                            }
                                        )
                                        PopupMenuRow(
                                            text = stringResource(R.string.sort_date),
                                            checked = sortMode == Prefs.SORT_DATE,
                                            onClick = {
                                                vm.setSortMode(Prefs.SORT_DATE)
                                                sortMenuOpen = false
                                            }
                                        )
                                        PopupMenuRow(
                                            text = stringResource(R.string.sort_size),
                                            checked = sortMode == Prefs.SORT_SIZE,
                                            onClick = {
                                                vm.setSortMode(Prefs.SORT_SIZE)
                                                sortMenuOpen = false
                                            }
                                        )
                                        PopupMenuRow(
                                            text = if (sortAscending) {
                                                stringResource(R.string.sort_desc)
                                            } else {
                                                stringResource(R.string.sort_asc)
                                            },
                                            checked = false,
                                            onClick = {
                                                vm.toggleSortDirection()
                                                sortMenuOpen = false
                                            }
                                        )
                                        PopupMenuRow(
                                            text = stringResource(R.string.fav_current),
                                            checked = false,
                                            onClick = {
                                                sortMenuOpen = false
                                                if (vm.addFavorite(active.current.absolutePath)) {
                                                    showSnackbar(R.string.fav_added)
                                                } else {
                                                    showSnackbar(R.string.fav_already)
                                                }
                                            }
                                        )
                                        PopupMenuRow(
                                            text = stringResource(R.string.settings),
                                            checked = false,
                                            onClick = {
                                                sortMenuOpen = false
                                                onOpenSettings()
                                            }
                                        )
                                        PopupMenuRow(
                                            text = stringResource(R.string.about),
                                            checked = false,
                                            onClick = {
                                                sortMenuOpen = false
                                                onOpenAbout()
                                            }
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            },
            bottomBar = {
                Column(Modifier.navigationBarsPadding()) {
                    Divider(
                        modifier = Modifier.fillMaxWidth(),
                        thickness = 1.dp,
                        color = MaterialTheme.colorScheme.outlineVariant
                    )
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
                        if (selecting) {
                            // Multi-select toolbar (MT): select all / copy /
                            // cancel / cut / more. Plain icons, no background.
                            IconButton(onClick = { vm.selectAllIn(activePane, activeItems) }) {
                                Icon(
                                    painter = painterResource(R.drawable.ic_select_all),
                                    contentDescription = stringResource(R.string.select_all)
                                )
                            }
                            IconButton(onClick = { vm.copySelection(activePane, false) }) {
                                Icon(
                                    painter = painterResource(R.drawable.ic_copy_dashed),
                                    contentDescription = stringResource(R.string.copy)
                                )
                            }
                            IconButton(onClick = { vm.clearSelection(activePane) }) {
                                Icon(Icons.Filled.Close, stringResource(R.string.cancel))
                            }
                            IconButton(onClick = { vm.copySelection(activePane, true) }) {
                                Icon(
                                    painter = painterResource(R.drawable.ic_cut_dashed),
                                    contentDescription = stringResource(R.string.cut)
                                )
                            }
                            IconButton(onClick = {
                                menuTargets = active.selected.toList()
                            }) {
                                Icon(
                                    painter = painterResource(R.drawable.ic_more_list),
                                    contentDescription = stringResource(R.string.more)
                                )
                            }
                        } else {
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
                            IconButton(onClick = {
                                // ⇄ copies the ACTIVE pane's directory to
                                // the other pane, scroll position included.
                                val activeListState = if (activePane == 0) {
                                    leftListState
                                } else {
                                    rightListState
                                }
                                vm.copyActiveToOther(
                                    activeListState.firstVisibleItemIndex,
                                    activeListState.firstVisibleItemScrollOffset
                                )
                            }) {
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
                }
            },
        ) { padding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
            ) {
                if (busy != null) {
                    val progress = busyProgress
                    MtSquareProgress(
                        fraction = if (progress != null && progress.second > 0) {
                            progress.first.toFloat() / progress.second.toFloat()
                        } else {
                            null
                        }
                    )
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = stringResource(busy!!),
                            fontSize = 12.sp,
                            modifier = Modifier.weight(1f)
                        )
                        if (busyProgress != null) {
                            Text(
                                text = stringResource(
                                    R.string.batch_progress,
                                    busyProgress!!.first, busyProgress!!.second
                                ),
                                fontSize = 11.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
                if (searching) {
                    MtSearchField(
                        value = active.query,
                        onValueChange = { vm.setQuery(activePane, it) },
                        hint = stringResource(R.string.search_hint),
                        modifier = Modifier.fillMaxWidth()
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
                            fontSize = 15.sp
                        )
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = stringResource(R.string.no_permission_body),
                            fontSize = 13.sp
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
                            listing = leftItems,
                            listState = leftListState,
                            onActivate = { vm.setActive(0) },
                            onNavigate = { vm.navigate(0, it) },
                            onOpenFile = { openFile(it) },
                            onToggleSelect = { vm.toggleSelect(0, it) },
                            onLongPress = { item ->
                                vm.setActive(0)
                                swipeHaptic()
                                // Long-press only pops the menu, never
                                // selects: the pressed item when it is not
                                // selected, the whole selection when it is.
                                val path = item.file.absolutePath
                                menuTargets = if (left.selected.contains(path)) {
                                    left.selected.toList()
                                } else {
                                    listOf(path)
                                }
                            },
                            onSwipeSelect = { index, hold ->
                                swipeHaptic()
                                val items = leftItems?.items ?: emptyList()
                                vm.swipeSelect(0, index, items, hold)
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
                            listing = rightItems,
                            listState = rightListState,
                            onActivate = { vm.setActive(1) },
                            onNavigate = { vm.navigate(1, it) },
                            onOpenFile = { openFile(it) },
                            onToggleSelect = { vm.toggleSelect(1, it) },
                            onLongPress = { item ->
                                vm.setActive(1)
                                swipeHaptic()
                                val path = item.file.absolutePath
                                menuTargets = if (right.selected.contains(path)) {
                                    right.selected.toList()
                                } else {
                                    listOf(path)
                                }
                            },
                            onSwipeSelect = { index, hold ->
                                swipeHaptic()
                                val items = rightItems?.items ?: emptyList()
                                vm.swipeSelect(1, index, items, hold)
                            },
                            onGoUp = { vm.goUp(1) }
                        )
                    }
                }
                MtSnackbar(snack = snack, onDismiss = { snack = null })
            }
        }
    }

    // Long-press popup menu (MT): floating two-column card, only the
    // actions this app already has. It works on the long-pressed targets
    // (the whole selection when the pressed item is selected, just the
    // pressed item otherwise) — never on the pane's selection directly.
    if (menuTargets.isNotEmpty()) {
        val single = menuTargets.size == 1
        val singleFile = if (single) File(menuTargets.first()) else null
        val anyZip = menuTargets.any { fileTypeOf(File(it)) == FileType.ZIP }
        val anyApk = menuTargets.any { fileTypeOf(File(it)) == FileType.APK }
        Dialog(onDismissRequest = { menuTargets = emptyList() }) {
            Surface(
                shape = RectangleShape,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                color = MaterialTheme.colorScheme.surface
            ) {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    modifier = Modifier.padding(8.dp)
                ) {
                    item {
                        MenuCell(Icons.Filled.ContentCopy, stringResource(R.string.copy)) {
                            val targets = menuTargets
                            menuTargets = emptyList()
                            vm.copyPaths(targets, false)
                        }
                    }
                    item {
                        MenuCell(Icons.Filled.DriveFileMove, stringResource(R.string.move)) {
                            val targets = menuTargets
                            menuTargets = emptyList()
                            vm.copyPaths(targets, true)
                        }
                    }
                    item {
                        MenuCell(Icons.Filled.Delete, stringResource(R.string.delete)) {
                            deleteTargets = menuTargets
                            menuTargets = emptyList()
                            deleteConfirm = true
                        }
                    }
                    if (single && singleFile != null) {
                        item {
                            MenuCell(Icons.Filled.DriveFileRenameOutline, stringResource(R.string.rename)) {
                                menuTargets = emptyList()
                                renameTarget = singleFile
                                renameName = singleFile.name
                            }
                        }
                    } else {
                        item {
                            MenuCell(Icons.Filled.DriveFileRenameOutline, stringResource(R.string.batch_rename)) {
                                renameBatchTargets = menuTargets
                                menuTargets = emptyList()
                                renamePrefix = ""
                                renameSuffix = ""
                            }
                        }
                    }
                    // v0.1.74: favorite works on a single file too,
                    // not just a single folder (multi-select still
                    // gets no favorite entry).
                    if (single && singleFile != null) {
                        item {
                            MenuCellPainter(R.drawable.ic_star, stringResource(R.string.fav_add)) {
                                val targets = menuTargets
                                menuTargets = emptyList()
                                if (vm.addFavorite(targets.first())) {
                                    showSnackbar(R.string.fav_added)
                                } else {
                                    showSnackbar(R.string.fav_already)
                                }
                            }
                        }
                    }
                    item {
                        MenuCell(Icons.Filled.Archive, stringResource(R.string.menu_compress)) {
                            val targets = menuTargets
                            menuTargets = emptyList()
                            vm.compressPaths(activePane, targets)
                        }
                    }
                    if (single && singleFile != null) {
                        item {
                            MenuCell(Icons.Filled.Info, stringResource(R.string.details_title)) {
                                menuTargets = emptyList()
                                onOpenViewer(ViewerTarget.FileDetails(singleFile))
                            }
                        }
                    }
                    item {
                        MenuCell(Icons.Filled.Share, stringResource(R.string.menu_share)) {
                            val targets = menuTargets
                            menuTargets = emptyList()
                            if (!shareFiles(context, targets.map { File(it) })) {
                                showSnackbar(R.string.no_app_to_open)
                            }
                        }
                    }
                    if (anyApk) {
                        item {
                            MenuCell(Icons.Filled.Build, stringResource(R.string.repack_title)) {
                                val targets = menuTargets
                                    .map { File(it) }
                                    .filter { fileTypeOf(it) == FileType.APK }
                                menuTargets = emptyList()
                                onOpenViewer(ViewerTarget.BatchRepack(targets))
                            }
                        }
                    }
                    if (anyZip) {
                        item {
                            MenuCell(Icons.Filled.Unarchive, stringResource(R.string.menu_unzip)) {
                                val targets = menuTargets
                                menuTargets = emptyList()
                                vm.unzipPaths(activePane, targets)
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

    if (renameBatchTargets.isNotEmpty()) {
        val first = File(renameBatchTargets.first())
        val preview = batchRenameTargetName(
            first.name, first.isDirectory, renamePrefix, renameSuffix
        )
        val canConfirm = renamePrefix.isNotEmpty() || renameSuffix.isNotEmpty()
        MtDialog(
            onDismiss = { renameBatchTargets = emptyList() },
            title = stringResource(R.string.batch_rename_title, renameBatchTargets.size),
            leftButton = {
                MtTextButton(stringResource(R.string.cancel)) {
                    renameBatchTargets = emptyList()
                }
            },
            rightButtons = {
                MtTextButton(stringResource(R.string.confirm), enabled = canConfirm) {
                    val targets = renameBatchTargets
                    renameBatchTargets = emptyList()
                    vm.renameBatch(activePane, targets, renamePrefix, renameSuffix)
                }
            }
        ) {
            TextField(
                value = renamePrefix,
                onValueChange = { renamePrefix = it },
                placeholder = { Text(stringResource(R.string.rename_prefix)) },
                singleLine = true,
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    focusedIndicatorColor = MtBlue,
                    unfocusedIndicatorColor = MtBlue
                ),
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(8.dp))
            TextField(
                value = renameSuffix,
                onValueChange = { renameSuffix = it },
                placeholder = { Text(stringResource(R.string.rename_suffix)) },
                singleLine = true,
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    focusedIndicatorColor = MtBlue,
                    unfocusedIndicatorColor = MtBlue
                ),
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = stringResource(R.string.rename_preview, preview),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }

    if (clearHistoryConfirm) {
        MtDialog(
            onDismiss = { clearHistoryConfirm = false },
            title = stringResource(R.string.history_clear),
            leftButton = {
                MtTextButton(stringResource(R.string.cancel)) {
                    clearHistoryConfirm = false
                }
            },
            rightButtons = {
                MtTextButton(stringResource(R.string.history_clear)) {
                    clearHistoryConfirm = false
                    vm.clearHistory()
                    showSnackbar(R.string.history_cleared)
                }
            }
        ) {
            Text(stringResource(R.string.history_clear_body))
        }
    }

    if (deleteConfirm) {
        MtDialog(
            onDismiss = { deleteConfirm = false },
            title = stringResource(R.string.delete_title, deleteTargets.size),
            leftButton = {
                MtTextButton(stringResource(R.string.cancel)) { deleteConfirm = false }
            },
            rightButtons = {
                MtTextButton(stringResource(R.string.delete)) {
                    deleteConfirm = false
                    vm.deletePaths(deleteTargets)
                }
            }
        ) {
            Text(stringResource(R.string.delete_body))
        }
    }
}

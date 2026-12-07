package com.tuxunmanager.android

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import java.io.File

data class ClipboardState(val paths: List<String>, val move: Boolean)

sealed interface BrowserEvent {
    data class Message(val resId: Int, val arg: String? = null, val arg2: String? = null) : BrowserEvent
    data class Deleted(val count: Int, val mapping: Map<String, String>) : BrowserEvent
    data class ClipboardReady(val move: Boolean) : BrowserEvent
}

class BrowserViewModel(startDir: File, private val trashRoot: File, private val prefs: Prefs) : ViewModel() {

    private val _left = MutableStateFlow(PaneState(startDir))
    val left = _left.asStateFlow()

    private val _right = MutableStateFlow(PaneState(startDir))
    val right = _right.asStateFlow()

    private val _activePane = MutableStateFlow(0)
    val activePane = _activePane.asStateFlow()

    private val _clipboard = MutableStateFlow<ClipboardState?>(null)
    val clipboard = _clipboard.asStateFlow()

    private val _busy = MutableStateFlow<Int?>(null)
    val busy = _busy.asStateFlow()

    /** Batch progress for the current busy job: (done, total).
     *  Null when the job has no per-item progress. */
    private val _busyProgress = MutableStateFlow<Pair<Int, Int>?>(null)
    val busyProgress = _busyProgress.asStateFlow()

    private val _favorites = MutableStateFlow(decodePaths(prefs.favoritesRaw))
    val favorites = _favorites.asStateFlow()

    private val _history = MutableStateFlow(decodePaths(prefs.historyRaw))
    val history = _history.asStateFlow()

    private fun setBusy(resId: Int?, progress: Pair<Int, Int>? = null) {
        _busy.value = resId
        _busyProgress.value = progress
    }

    private fun clearBusy() {
        _busy.value = null
        _busyProgress.value = null
    }

    /** Record a visited directory in history (most recent first,
     *  capped). Only for directories that exist — every caller
     *  passes one that just passed the exists() gate. */
    private fun recordHistory(dir: File) {
        val next = addHistory(_history.value, dir.absolutePath)
        if (next != _history.value) {
            _history.value = next
            prefs.historyRaw = encodePaths(next)
        }
    }

    /** Record an opened file in history (v0.1.74): most recent
     *  first, one entry per path, capped — the same list the
     *  visited directories live in, so a file row and a
     *  directory row share the history group. */
    fun recordFileHistory(file: File) {
        val next = addHistory(_history.value, file.absolutePath)
        if (next != _history.value) {
            _history.value = next
            prefs.historyRaw = encodePaths(next)
        }
    }

    /** Add a file or directory to favorites. False when it is
     *  already there. */
    fun addFavorite(path: String): Boolean {
        if (_favorites.value.contains(path)) return false
        val next = addFavorite(_favorites.value, path)
        _favorites.value = next
        prefs.favoritesRaw = encodePaths(next)
        return true
    }

    fun removeFavorite(path: String) {
        val next = removePath(_favorites.value, path)
        if (next != _favorites.value) {
            _favorites.value = next
            prefs.favoritesRaw = encodePaths(next)
        }
    }

    fun removeHistory(path: String) {
        val next = removePath(_history.value, path)
        if (next != _history.value) {
            _history.value = next
            prefs.historyRaw = encodePaths(next)
        }
    }

    fun clearHistory() {
        if (_history.value.isEmpty()) return
        _history.value = emptyList()
        prefs.historyRaw = ""
    }

    /** Drop saved entries that no longer exist (called when the
     *  drawer opens, so stale rows never linger). Directories
     *  and files share the two lists since v0.1.74, and the
     *  filter is just exists() either way. */
    fun pruneDeadSaved() {
        val liveFavs = _favorites.value.filter { File(it).exists() }
        if (liveFavs != _favorites.value) {
            _favorites.value = liveFavs
            prefs.favoritesRaw = encodePaths(liveFavs)
        }
        val liveHistory = _history.value.filter { File(it).exists() }
        if (liveHistory != _history.value) {
            _history.value = liveHistory
            prefs.historyRaw = encodePaths(liveHistory)
        }
    }

    private val _refreshTick = MutableStateFlow(0)
    val refreshTick = _refreshTick.asStateFlow()

    private val _sortMode = MutableStateFlow(prefs.sortMode)
    val sortMode = _sortMode.asStateFlow()

    private val _sortAscending = MutableStateFlow(prefs.sortAscending)
    val sortAscending = _sortAscending.asStateFlow()

    private val _events = MutableSharedFlow<BrowserEvent>()
    val events = _events.asSharedFlow()

    /** Serializes the busy jobs (v0.1.91): the busy bar does not block
     *  input, so a second job could start while one was running and
     *  whichever finished first cleared the bar for both. Queued
     *  jobs run in tap order, each with its own busy label. */
    private val jobMutex = Mutex()

    fun setSortMode(mode: String) {
        prefs.sortMode = mode
        _sortMode.value = mode
    }

    fun toggleSortDirection() {
        prefs.sortAscending = !_sortAscending.value
        _sortAscending.value = !_sortAscending.value
    }

    /** Permission state flipped (user just granted access in system
     *  settings): point both panes at the new root. */
    fun resetRoots(dir: File) {
        val root = canonicalDir(dir)
        _left.value = PaneState(root)
        _right.value = PaneState(root)
        _clipboard.value = null
        refresh()
    }

    private fun paneFlow(index: Int) = if (index == 0) _left else _right

    fun setActive(index: Int) {
        _activePane.value = index
    }

    fun refresh() {
        _refreshTick.update { it + 1 }
    }

    fun navigate(index: Int, dir: File) {
        // exists() is the real gate, not isDirectory(): a directory we
        // cannot stat (no permission) may report isDirectory == false,
        // and entering it is still fine — listDir then reports it as
        // unreadable and ".." leads back out.
        if (!dir.exists()) return
        val target = canonicalDir(dir)
        recordHistory(target)
        paneFlow(index).update { it.navigateTo(target) }
        setActive(index)
    }

    fun goBack(index: Int) {
        val prev = paneFlow(index).value.back.lastOrNull()
        if (prev != null) recordHistory(prev)
        paneFlow(index).update { it.stepBack() }
        setActive(index)
    }

    fun goForward(index: Int) {
        val next = paneFlow(index).value.forward.firstOrNull()
        if (next != null) recordHistory(next)
        paneFlow(index).update { it.stepForward() }
        setActive(index)
    }

    /** Jump to a typed path (the "go to" dialog). False when the path
     *  does not exist; nothing moves in that case. */
    fun navigateToPath(index: Int, path: String): Boolean {
        val dir = File(path.trim())
        if (!dir.exists()) return false
        navigate(index, dir)
        return true
    }

    /** Zip the given paths into the current folder. */
    fun compressPaths(index: Int, paths: List<String>) {
        val state = paneFlow(index).value
        if (paths.isEmpty()) return
        viewModelScope.launch {
            jobMutex.withLock {
                val sources = paths.map { File(it) }.filter { it.exists() }
                setBusy(R.string.compressing, 0 to sources.size)
                val result = withContext(Dispatchers.IO) {
                    runCatching {
                        if (sources.isEmpty()) return@runCatching false
                        val base = sources.first().nameWithoutExtension.ifEmpty { "archive" } + ".zip"
                        val dest = uniqueName(state.current, base)
                        zipFiles(sources, dest) { done, total ->
                            _busyProgress.value = done to total
                        }
                        true
                    }
                }
                clearBusy()
                result.onSuccess { ok ->
                    if (ok) {
                        refresh()
                        _events.emit(BrowserEvent.Message(R.string.op_done))
                    } else {
                        _events.emit(BrowserEvent.Message(R.string.compress_failed))
                    }
                }.onFailure { error ->
                    _events.emit(BrowserEvent.Message(R.string.op_failed, error.message))
                }
            }
        }
    }

    /** Zip the current selection into the current folder. */
    fun compressSelection(index: Int) {
        compressPaths(index, paneFlow(index).value.selected.toList())
    }

    /** Extract the given zips, each into a folder of the same name.
     *  Non-zips in [paths] are skipped. */
    fun unzipPaths(index: Int, paths: List<String>) {
        val state = paneFlow(index).value
        val zips = paths.map { File(it) }.filter { it.isFile && fileTypeOf(it) == FileType.ZIP }
        if (zips.isEmpty()) return
        viewModelScope.launch {
            jobMutex.withLock {
                setBusy(R.string.extracting, 0 to zips.size)
                var failed = 0
                withContext(Dispatchers.IO) {
                    zips.forEachIndexed { i, zip ->
                        runCatching {
                            val dest = uniqueName(state.current, zip.nameWithoutExtension.ifEmpty { "extracted" })
                            unzipTo(zip, dest)
                        }.onFailure { failed++ }
                        _busyProgress.value = (i + 1) to zips.size
                    }
                }
                clearBusy()
                refresh()
                if (failed == 0) {
                    _events.emit(BrowserEvent.Message(R.string.op_done))
                } else {
                    _events.emit(
                        BrowserEvent.Message(
                            R.string.batch_partial,
                            (zips.size - failed).toString(), failed.toString()
                        )
                    )
                }
            }
        }
    }

    /** Extract one zip into a folder of the same name, next to the zip. */
    fun unzipPath(index: Int, path: String) {
        unzipPaths(index, listOf(path))
    }

    /** Extract the single selected zip into a folder of the same name,
     *  next to the zip. */
    fun unzipSelection(index: Int) {
        val state = paneFlow(index).value
        if (state.selected.size != 1) return
        unzipPath(index, state.selected.first())
    }

    fun goUp(index: Int) {
        val parent = paneFlow(index).value.parentDir() ?: return
        navigate(index, parent)
    }

    /**
     * The ⇄ button (MT): copy the ACTIVE pane's directory into the OTHER
     * pane, and scroll the other pane to the same place ([scrollIndex] /
     * [scrollOffset] are the active pane's raw LazyColumn values, captured
     * at tap time). The active pane itself does not move, and stays active.
     */
    fun copyActiveToOther(scrollIndex: Int, scrollOffset: Int) {
        val active = paneFlow(_activePane.value).value
        val other = if (_activePane.value == 0) 1 else 0
        recordHistory(active.current)
        paneFlow(other).update { it.copyDirFrom(active, PaneScroll(scrollIndex, scrollOffset)) }
    }

    /** The other pane has jumped to its scroll target; clear it. */
    fun consumeScrollTarget(index: Int) {
        paneFlow(index).update { it.consumeScrollTarget() }
    }

    /**
     * One swipe on the item at [itemIndex] of the pane's currently
     * displayed [items]. [hold] is true when the finger stayed down
     * ~400ms after the swipe (range-select). Pure state machine lives
     * in SwipeSelect.kt; this only wires it into the pane state.
     */
    fun swipeSelect(index: Int, itemIndex: Int, items: List<FileItem>, hold: Boolean) {
        paneFlow(index).update { state ->
            val next = applySwipeSelect(
                SwipeSelection(state.selected, state.anchor),
                items.map { it.file.absolutePath },
                itemIndex,
                hold
            )
            state.copy(selected = next.selected, anchor = next.anchor)
        }
        setActive(index)
    }

    fun setQuery(index: Int, query: String) {
        paneFlow(index).update { it.copy(query = query) }
    }

    fun toggleSelect(index: Int, path: String) {
        paneFlow(index).update { state ->
            val next = swipeTapToggle(SwipeSelection(state.selected, state.anchor), path)
            state.copy(selected = next.selected, anchor = next.anchor)
        }
        setActive(index)
    }

    fun clearSelection(index: Int) {
        paneFlow(index).update { it.copy(selected = emptySet(), anchor = null) }
    }

    fun selectAllIn(index: Int, items: List<FileItem>) {
        paneFlow(index).update { state ->
            state.copy(selected = items.map { it.file.absolutePath }.toSet())
        }
    }

    /** Put the given paths on the clipboard (copy, or cut when [move]). */
    fun copyPaths(paths: List<String>, move: Boolean) {
        if (paths.isEmpty()) return
        _clipboard.value = ClipboardState(paths, move)
        viewModelScope.launch { _events.emit(BrowserEvent.ClipboardReady(move)) }
    }

    fun copySelection(index: Int, move: Boolean) {
        copyPaths(paneFlow(index).value.selected.toList(), move)
    }

    fun cancelClipboard() {
        _clipboard.value = null
    }

    fun pasteInto(index: Int) {
        val targetDir = paneFlow(index).value.current
        viewModelScope.launch {
            jobMutex.withLock {
                // Read the clipboard inside the lock (v0.1.91): a
                // second quick tap would otherwise paste the same
                // files again over the first paste.
                val clip = _clipboard.value ?: return@withLock
                val total = clip.paths.size
                setBusy(if (clip.move) R.string.moving else R.string.copying, 0 to total)
                var failed = 0
                withContext(Dispatchers.IO) {
                    clip.paths.forEachIndexed { i, path ->
                        val source = File(path)
                        if (!source.exists() ||
                            (source.isDirectory && isInsideDir(targetDir, source))
                        ) {
                            // Gone, or a folder pasted into itself /
                            // its own subdir (v0.1.91): copying there
                            // nests forever, moving there deletes the
                            // source along with the copy.
                            failed++
                        } else {
                            runCatching {
                                if (clip.move) {
                                    moveRecursively(source, targetDir)
                                } else {
                                    copyRecursively(source, targetDir)
                                }
                            }.onFailure { failed++ }
                        }
                        _busyProgress.value = (i + 1) to total
                    }
                }
                clearBusy()
                _clipboard.value = null
                refresh()
                if (failed == 0) {
                    _events.emit(BrowserEvent.Message(R.string.op_done))
                } else {
                    _events.emit(
                        BrowserEvent.Message(
                            R.string.batch_partial,
                            (total - failed).toString(), failed.toString()
                        )
                    )
                }
            }
        }
    }

    /** Move the given paths to the trash (undoable via the snackbar). */
    fun deletePaths(paths: List<String>) {
        if (paths.isEmpty()) return
        viewModelScope.launch {
            jobMutex.withLock {
                setBusy(R.string.deleting, 0 to paths.size)
                val mapping = withContext(Dispatchers.IO) {
                    trashFiles(paths.map { File(it) }, trashRoot) { done, total ->
                        _busyProgress.value = done to total
                    }
                }
                clearBusy()
                val gone = paths.toSet()
                _left.update {
                    it.copy(
                        selected = it.selected - gone,
                        anchor = if (it.anchor in gone) null else it.anchor
                    )
                }
                _right.update {
                    it.copy(
                        selected = it.selected - gone,
                        anchor = if (it.anchor in gone) null else it.anchor
                    )
                }
                refresh()
                _events.emit(BrowserEvent.Deleted(paths.size, mapping))
            }
        }
    }

    fun deleteSelection(index: Int) {
        deletePaths(paneFlow(index).value.selected.toList())
    }

    /** Batch-rename the given paths: prefix + name + suffix, with the
     *  suffix going before the extension for files. A target that
     *  already exists is skipped and counted as failed. */
    fun renameBatch(index: Int, paths: List<String>, prefix: String, suffix: String) {
        if (paths.isEmpty()) return
        viewModelScope.launch {
            jobMutex.withLock {
                setBusy(R.string.renaming, 0 to paths.size)
                var failed = 0
                withContext(Dispatchers.IO) {
                    paths.forEachIndexed { i, path ->
                        val file = File(path)
                        val targetName = batchRenameTargetName(file.name, file.isDirectory, prefix, suffix)
                        val target = File(file.parentFile, targetName)
                        val ok = runCatching {
                            !target.exists() && file.renameTo(target)
                        }.getOrDefault(false)
                        if (!ok) failed++
                        _busyProgress.value = (i + 1) to paths.size
                    }
                }
                clearBusy()
                // Drop the renamed paths from BOTH panes (v0.1.91):
                // the other pane may hold the same selection, and
                // its old paths no longer exist after the rename.
                // (This pane's selection was exactly these paths,
                // so for it this is the same as clearing.)
                val gone = paths.toSet()
                _left.update {
                    it.copy(
                        selected = it.selected - gone,
                        anchor = if (it.anchor in gone) null else it.anchor
                    )
                }
                _right.update {
                    it.copy(
                        selected = it.selected - gone,
                        anchor = if (it.anchor in gone) null else it.anchor
                    )
                }
                refresh()
                if (failed == 0) {
                    _events.emit(BrowserEvent.Message(R.string.op_done))
                } else {
                    _events.emit(
                        BrowserEvent.Message(
                            R.string.batch_partial,
                            (paths.size - failed).toString(), failed.toString()
                        )
                    )
                }
            }
        }
    }

    fun restoreTrash(mapping: Map<String, String>) {
        viewModelScope.launch {
            withContext(Dispatchers.IO) { restoreTrash(mapping) }
            refresh()
        }
    }

    fun newFolder(dir: File, name: String): Boolean {
        return try {
            // mkdirs() is false when the name already exists (v0.1.91):
            // returning true anyway closed the dialog with no feedback.
            val created = File(dir, name).mkdirs()
            if (created) refresh()
            created
        } catch (_: Exception) {
            false
        }
    }

    fun newTextFile(dir: File, name: String): Boolean {
        return try {
            val file = File(dir, name)
            if (file.exists()) return false
            file.createNewFile()
            refresh()
            true
        } catch (_: Exception) {
            false
        }
    }

    fun renameFile(file: File, newName: String): Boolean {
        return try {
            val target = File(file.parentFile, newName)
            if (target.exists()) return false
            val ok = file.renameTo(target)
            if (ok) refresh()
            ok
        } catch (_: Exception) {
            false
        }
    }
}

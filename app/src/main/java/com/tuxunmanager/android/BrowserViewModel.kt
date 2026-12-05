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
import kotlinx.coroutines.withContext
import java.io.File

data class PaneState(
    val current: File,
    val back: List<File> = emptyList(),
    val forward: List<File> = emptyList(),
    val selected: Set<String> = emptySet(),
    val query: String = ""
)

data class ClipboardState(val paths: List<String>, val move: Boolean)

sealed interface BrowserEvent {
    data class Message(val resId: Int, val arg: String? = null) : BrowserEvent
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

    private val _refreshTick = MutableStateFlow(0)
    val refreshTick = _refreshTick.asStateFlow()

    private val _sortMode = MutableStateFlow(prefs.sortMode)
    val sortMode = _sortMode.asStateFlow()

    private val _sortAscending = MutableStateFlow(prefs.sortAscending)
    val sortAscending = _sortAscending.asStateFlow()

    private val _events = MutableSharedFlow<BrowserEvent>()
    val events = _events.asSharedFlow()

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
        _left.value = PaneState(dir)
        _right.value = PaneState(dir)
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
        if (!dir.isDirectory) return
        paneFlow(index).update { state ->
            state.copy(
                back = state.back + state.current,
                forward = emptyList(),
                current = dir,
                selected = emptySet(),
                query = ""
            )
        }
        setActive(index)
    }

    fun goBack(index: Int) {
        paneFlow(index).update { state ->
            val prev = state.back.lastOrNull() ?: return@update state
            state.copy(
                back = state.back.dropLast(1),
                forward = listOf(state.current) + state.forward,
                current = prev,
                selected = emptySet(),
                query = ""
            )
        }
        setActive(index)
    }

    fun goForward(index: Int) {
        paneFlow(index).update { state ->
            val next = state.forward.firstOrNull() ?: return@update state
            state.copy(
                back = state.back + state.current,
                forward = state.forward.drop(1),
                current = next,
                selected = emptySet(),
                query = ""
            )
        }
        setActive(index)
    }

    /** Jump to a typed path (the "go to" dialog). False when the path
     *  is not an existing directory; nothing moves in that case. */
    fun navigateToPath(index: Int, path: String): Boolean {
        val dir = File(path.trim())
        if (!dir.isDirectory) return false
        navigate(index, dir)
        return true
    }

    /** Select exactly this one item, clearing any other selection. */
    fun selectOnly(index: Int, path: String) {
        paneFlow(index).update { it.copy(selected = setOf(path)) }
        setActive(index)
    }

    /** Zip the current selection into the current folder. */
    fun compressSelection(index: Int) {
        val state = paneFlow(index).value
        val selected = state.selected
        if (selected.isEmpty()) return
        viewModelScope.launch {
            _busy.value = R.string.compressing
            val result = withContext(Dispatchers.IO) {
                runCatching {
                    val sources = selected.map { File(it) }.filter { it.exists() }
                    if (sources.isEmpty()) return@runCatching false
                    val base = sources.first().nameWithoutExtension.ifEmpty { "archive" } + ".zip"
                    val dest = uniqueName(state.current, base)
                    zipFiles(sources, dest)
                    true
                }
            }
            _busy.value = null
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

    /** Extract one selected zip into a folder of the same name,
     *  next to the zip. */
    fun unzipSelection(index: Int) {
        val state = paneFlow(index).value
        val selected = state.selected
        if (selected.size != 1) return
        val zip = File(selected.first())
        if (!zip.isFile) return
        viewModelScope.launch {
            _busy.value = R.string.extracting
            val result = withContext(Dispatchers.IO) {
                runCatching {
                    val dest = uniqueName(state.current, zip.nameWithoutExtension.ifEmpty { "extracted" })
                    unzipTo(zip, dest)
                }
            }
            _busy.value = null
            result.onSuccess {
                refresh()
                _events.emit(BrowserEvent.Message(R.string.op_done))
            }.onFailure { error ->
                _events.emit(BrowserEvent.Message(R.string.op_failed, error.message))
            }
        }
    }

    fun goUp(index: Int) {
        val current = paneFlow(index).value.current
        val parent = current.parentFile ?: return
        navigate(index, parent)
    }

    fun swapPanes() {
        val l = _left.value
        val r = _right.value
        _left.value = r
        _right.value = l
        _activePane.value = if (_activePane.value == 0) 1 else 0
    }

    fun setQuery(index: Int, query: String) {
        paneFlow(index).update { it.copy(query = query) }
    }

    fun toggleSelect(index: Int, path: String) {
        paneFlow(index).update { state ->
            val selected = if (state.selected.contains(path)) {
                state.selected - path
            } else {
                state.selected + path
            }
            state.copy(selected = selected)
        }
        setActive(index)
    }

    fun clearSelection(index: Int) {
        paneFlow(index).update { it.copy(selected = emptySet()) }
    }

    fun selectAllIn(index: Int, items: List<FileItem>) {
        paneFlow(index).update { state ->
            state.copy(selected = items.map { it.file.absolutePath }.toSet())
        }
    }

    fun copySelection(index: Int, move: Boolean) {
        val selected = paneFlow(index).value.selected
        if (selected.isEmpty()) return
        _clipboard.value = ClipboardState(selected.toList(), move)
        viewModelScope.launch { _events.emit(BrowserEvent.ClipboardReady(move)) }
    }

    fun cancelClipboard() {
        _clipboard.value = null
    }

    fun pasteInto(index: Int) {
        val clip = _clipboard.value ?: return
        val targetDir = paneFlow(index).value.current
        viewModelScope.launch {
            _busy.value = if (clip.move) R.string.moving else R.string.copying
            val result = withContext(Dispatchers.IO) {
                runCatching {
                    clip.paths.forEach { path ->
                        val source = File(path)
                        if (!source.exists()) return@forEach
                        if (clip.move) {
                            moveRecursively(source, targetDir)
                        } else {
                            copyRecursively(source, targetDir)
                        }
                    }
                }
            }
            _busy.value = null
            _clipboard.value = null
            result.onSuccess {
                refresh()
                _events.emit(BrowserEvent.Message(R.string.op_done))
            }.onFailure { error ->
                _events.emit(BrowserEvent.Message(R.string.op_failed, error.message))
            }
        }
    }

    fun deleteSelection(index: Int) {
        val selected = paneFlow(index).value.selected
        if (selected.isEmpty()) return
        viewModelScope.launch {
            val mapping = withContext(Dispatchers.IO) {
                trashFiles(selected.map { File(it) }, trashRoot)
            }
            paneFlow(index).update { it.copy(selected = emptySet()) }
            refresh()
            _events.emit(BrowserEvent.Deleted(selected.size, mapping))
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
            File(dir, name).mkdirs()
            refresh()
            true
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

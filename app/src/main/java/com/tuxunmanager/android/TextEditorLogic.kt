package com.tuxunmanager.android

/** One editor state kept in the undo/redo stacks: text plus cursor/selection. */
data class EditorState(val text: String, val selectionStart: Int, val selectionEnd: Int)

/**
 * Undo/redo stacks for the text editor. Pure Kotlin, no Android or
 * Compose dependencies, so it is unit-testable on the JVM.
 *
 * The UI pushes the state *before* each user edit; undo returns the
 * state to restore and moves the current state to the redo stack.
 */
class TextEditHistory(private val maxSteps: Int = 100) {
    private val undoStack = ArrayDeque<EditorState>()
    private val redoStack = ArrayDeque<EditorState>()

    val canUndo: Boolean get() = undoStack.isNotEmpty()
    val canRedo: Boolean get() = redoStack.isNotEmpty()
    val undoSize: Int get() = undoStack.size
    val redoSize: Int get() = redoStack.size

    /** Record [state] as the state before a user edit; a new edit clears redo. */
    fun push(state: EditorState) {
        undoStack.addLast(state)
        if (undoStack.size > maxSteps) undoStack.removeFirst()
        redoStack.clear()
    }

    /** Step back: the state to restore, or null when there is nothing to undo. */
    fun undo(current: EditorState): EditorState? {
        if (undoStack.isEmpty()) return null
        redoStack.addLast(current)
        return undoStack.removeLast()
    }

    /** Step forward: the state to restore, or null when there is nothing to redo. */
    fun redo(current: EditorState): EditorState? {
        if (redoStack.isEmpty()) return null
        undoStack.addLast(current)
        return redoStack.removeLast()
    }

    fun clear() {
        undoStack.clear()
        redoStack.clear()
    }
}

/** Insert [insert] at the cursor (or replace the selection) of [state]; the cursor lands after it. */
fun insertAtCursor(state: EditorState, insert: String): EditorState {
    val start = minOf(state.selectionStart, state.selectionEnd).coerceIn(0, state.text.length)
    val end = maxOf(state.selectionStart, state.selectionEnd).coerceIn(0, state.text.length)
    val newText = state.text.substring(0, start) + insert + state.text.substring(end)
    val cursor = start + insert.length
    return EditorState(newText, cursor, cursor)
}

/** All case-insensitive matches of [query] in [text], in order. Empty when the query is blank. */
fun findAllMatches(text: String, query: String): List<IntRange> {
    if (query.isEmpty()) return emptyList()
    val lower = text.lowercase()
    val needle = query.lowercase()
    val out = ArrayList<IntRange>()
    var from = 0
    while (true) {
        val at = lower.indexOf(needle, from)
        if (at < 0) break
        out.add(at until at + needle.length)
        from = at + needle.length
    }
    return out
}

/** Next match index after [current] (wraps around), or -1 when there are no matches. */
fun nextMatchIndex(matches: List<IntRange>, current: Int): Int {
    if (matches.isEmpty()) return -1
    if (current < 0) return 0
    return (current + 1) % matches.size
}

/** Previous match index before [current] (wraps around), or -1 when there are no matches. */
fun prevMatchIndex(matches: List<IntRange>, current: Int): Int {
    if (matches.isEmpty()) return -1
    if (current < 0) return matches.size - 1
    return (current - 1 + matches.size) % matches.size
}

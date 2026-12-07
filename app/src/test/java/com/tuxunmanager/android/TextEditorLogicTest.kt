package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class TextEditorLogicTest {

    @Test
    fun historyUndoRedoRoundTrip() {
        val history = TextEditHistory()
        assertFalse(history.canUndo)
        assertFalse(history.canRedo)
        val first = EditorState("hello", 5, 5)
        val second = EditorState("hello world", 11, 11)
        history.push(first)
        val back = history.undo(second)
        assertEquals(first, back)
        assertTrue(history.canRedo)
        assertFalse(history.canUndo)
        val forward = history.redo(first)
        assertEquals(second, forward)
        assertTrue(history.canUndo)
        assertFalse(history.canRedo)
    }

    @Test
    fun historyUndoEmptyReturnsNull() {
        val history = TextEditHistory()
        assertNull(history.undo(EditorState("x", 1, 1)))
        assertNull(history.redo(EditorState("x", 1, 1)))
    }

    @Test
    fun historyNewEditClearsRedo() {
        val history = TextEditHistory()
        val first = EditorState("a", 1, 1)
        val second = EditorState("ab", 2, 2)
        history.push(first)
        history.undo(second)
        assertTrue(history.canRedo)
        history.push(second)
        assertFalse(history.canRedo)
    }

    @Test
    fun historyCapsAtMaxSteps() {
        val history = TextEditHistory(maxSteps = 3)
        for (i in 0 until 5) {
            history.push(EditorState("s$i", 2, 2))
        }
        assertEquals(3, history.undoSize)
        // The oldest two were dropped; three undos are still possible.
        assertTrue(history.undo(EditorState("cur", 3, 3)) != null)
        assertTrue(history.undo(EditorState("cur", 3, 3)) != null)
        assertTrue(history.undo(EditorState("cur", 3, 3)) != null)
        assertFalse(history.canUndo)
    }

    @Test
    fun historyClearEmptiesBothStacks() {
        val history = TextEditHistory()
        history.push(EditorState("a", 1, 1))
        history.undo(EditorState("ab", 2, 2))
        history.clear()
        assertFalse(history.canUndo)
        assertFalse(history.canRedo)
    }

    @Test
    fun insertAtCursorMiddle() {
        val next = insertAtCursor(EditorState("hello world", 5, 5), ",")
        assertEquals("hello, world", next.text)
        assertEquals(6, next.selectionStart)
        assertEquals(6, next.selectionEnd)
    }

    @Test
    fun insertAtCursorReplacesSelection() {
        val next = insertAtCursor(EditorState("hello world", 0, 5), "bye")
        assertEquals("bye world", next.text)
        assertEquals(3, next.selectionStart)
    }

    @Test
    fun insertTabAtCursor() {
        val next = insertAtCursor(EditorState("ab", 2, 2), "\t")
        assertEquals("ab\t", next.text)
        assertEquals(3, next.selectionStart)
    }

    @Test
    fun insertAtCursorClampsOutOfRangeSelection() {
        val next = insertAtCursor(EditorState("ab", 99, 99), "!")
        assertEquals("ab!", next.text)
        assertEquals(3, next.selectionStart)
    }

    @Test
    fun findAllMatchesIsCaseInsensitive() {
        val matches = findAllMatches("Hello hello HELLO", "hello")
        assertEquals(3, matches.size)
        assertEquals(0 until 5, matches[0])
        assertEquals(6 until 11, matches[1])
        assertEquals(12 until 17, matches[2])
    }

    @Test
    fun findAllMatchesEmptyQueryIsEmpty() {
        assertTrue(findAllMatches("hello", "").isEmpty())
    }

    @Test
    fun findAllMatchesNoMatchIsEmpty() {
        assertTrue(findAllMatches("hello", "z").isEmpty())
    }

    @Test
    fun findAllMatchesDoesNotOverlap() {
        val matches = findAllMatches("aaa", "aa")
        assertEquals(1, matches.size)
        assertEquals(0 until 2, matches[0])
    }

    @Test
    fun findAllMatchesIgnoresDefaultLocale() {
        // v0.1.94 guard: Kotlin's no-arg lowercase() is Locale.ROOT,
        // so a Turkish default locale must not break the search the
        // way a locale-sensitive format did (v0.1.93 formatSize).
        val old = java.util.Locale.getDefault()
        try {
            java.util.Locale.setDefault(java.util.Locale("tr", "TR"))
            val matches = findAllMatches("FILE", "file")
            assertEquals(1, matches.size)
            assertEquals(0 until 4, matches[0])
        } finally {
            java.util.Locale.setDefault(old)
        }
    }

    @Test
    fun nextMatchIndexCycles() {
        val matches = listOf(0 until 1, 5 until 6, 9 until 10)
        assertEquals(0, nextMatchIndex(matches, -1))
        assertEquals(1, nextMatchIndex(matches, 0))
        assertEquals(0, nextMatchIndex(matches, 2))
        assertEquals(-1, nextMatchIndex(emptyList(), -1))
    }

    @Test
    fun prevMatchIndexCycles() {
        val matches = listOf(0 until 1, 5 until 6, 9 until 10)
        assertEquals(2, prevMatchIndex(matches, -1))
        assertEquals(2, prevMatchIndex(matches, 0))
        assertEquals(1, prevMatchIndex(matches, 2))
        assertEquals(-1, prevMatchIndex(emptyList(), -1))
    }
}

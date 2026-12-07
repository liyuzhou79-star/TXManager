package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

class DualPaneTest {

    private fun pane(path: String, back: List<String> = emptyList()) = PaneState(
        current = File(path),
        back = back.map { File(it) }
    )

    @Test
    fun `copyDirFrom takes the source directory and keeps own history`() {
        val active = pane("/storage/emulated/0")
        val other = pane("/sdcard", back = listOf("/"))
        val next = other.copyDirFrom(active, PaneScroll(7, 120))
        assertEquals(File("/storage/emulated/0"), next.current)
        assertEquals(listOf(File("/"), File("/sdcard")), next.back)
        assertTrue(next.forward.isEmpty())
        assertTrue(next.selected.isEmpty())
        assertEquals(PaneScroll(7, 120), next.scrollTarget)
    }

    @Test
    fun `copyDirFrom clears selection and anchor`() {
        val active = pane("/a")
        val other = pane("/b").copy(
            selected = setOf("/b/x"),
            anchor = "/b/x"
        )
        val next = other.copyDirFrom(active, PaneScroll(0, 0))
        assertTrue(next.selected.isEmpty())
        assertNull(next.anchor)
    }

    @Test
    fun `consumeScrollTarget clears only the target`() {
        val state = pane("/a").copy(scrollTarget = PaneScroll(3, 40))
        val next = state.consumeScrollTarget()
        assertNull(next.scrollTarget)
        assertEquals(File("/a"), next.current)
    }

    @Test
    fun `copyDirFrom does not touch the source pane`() {
        val active = pane("/storage/emulated/0")
        val other = pane("/sdcard")
        other.copyDirFrom(active, PaneScroll(2, 0))
        assertEquals(File("/storage/emulated/0"), active.current)
        assertNull(active.scrollTarget)
    }

    @Test
    fun `copyDirFrom the same directory only syncs the scroll position`() {
        val other = pane("/a", back = listOf("/")).copy(
            selected = setOf("/a/x"),
            anchor = "/a/x",
            query = "dl"
        )
        val next = other.copyDirFrom(pane("/a"), PaneScroll(5, 60))
        assertEquals(File("/a"), next.current)
        assertEquals(listOf(File("/")), next.back)
        assertEquals(setOf("/a/x"), next.selected)
        assertEquals("/a/x", next.anchor)
        assertEquals("dl", next.query)
        assertEquals(PaneScroll(5, 60), next.scrollTarget)
    }
}

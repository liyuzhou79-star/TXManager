package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.File
import java.nio.file.Files

/** Navigation state machine (v0.1.20): canonical paths, the full
 *  root chain both ways, the /sdcard alias, per-pane back stacks.
 *  Pure PaneState transitions + canonicalDir, no Android needed. */
class NavigationTest {

    @get:Rule
    val tempFolder = TemporaryFolder()

    /** Fake phone tree: <tmp>/storage/emulated/0/Download, plus an
     *  <tmp>/sdcard symlink pointing at storage/emulated/0 — the
     *  same shape as a real phone. */
    private class FakeTree(root: File) {
        val root: File = root
        val storage = File(root, "storage")
        val emulated = File(root, "storage/emulated")
        val zero = File(root, "storage/emulated/0")
        val download = File(root, "storage/emulated/0/Download")
        val sdcard = File(root, "sdcard")
        val sdcardDownload = File(root, "sdcard/Download")
    }

    private fun fakeTree(): FakeTree {
        val root = tempFolder.newFolder("root")
        val tree = FakeTree(root)
        tree.download.mkdirs()
        Files.createSymbolicLink(tree.sdcard.toPath(), tree.zero.toPath())
        return tree
    }

    @Test
    fun `canonicalDir resolves the sdcard alias`() {
        val tree = fakeTree()
        assertEquals(tree.zero, canonicalDir(tree.sdcard))
        assertEquals(tree.download, canonicalDir(tree.sdcardDownload))
    }

    @Test
    fun `canonicalDir leaves a real path alone`() {
        val tree = fakeTree()
        assertEquals(tree.download, canonicalDir(tree.download))
        assertEquals(tree.root, canonicalDir(tree.root))
    }

    @Test
    fun `full chain down then up, both ways`() {
        val tree = fakeTree()
        var state = PaneState(tree.root)
        state = state.navigateTo(tree.storage)
        assertEquals(tree.storage, state.current)
        state = state.navigateTo(tree.emulated)
        state = state.navigateTo(tree.zero)
        state = state.navigateTo(tree.download)
        assertEquals(tree.download, state.current)
        state = state.stepBack()
        assertEquals(tree.zero, state.current)
        state = state.stepBack()
        assertEquals(tree.emulated, state.current)
        state = state.stepBack()
        assertEquals(tree.storage, state.current)
        state = state.stepBack()
        assertEquals(tree.root, state.current)
        // Forward walks back down the same chain.
        state = state.stepForward()
        assertEquals(tree.storage, state.current)
        state = state.stepForward()
        assertEquals(tree.emulated, state.current)
        state = state.stepForward()
        assertEquals(tree.zero, state.current)
        state = state.stepForward()
        assertEquals(tree.download, state.current)
    }

    @Test
    fun `up walks the real chain after entering through the alias`() {
        val tree = fakeTree()
        var state = PaneState(tree.root)
        // Enter through /sdcard: stored as the real path, not the alias.
        state = state.navigateTo(tree.sdcard)
        assertEquals(tree.zero, state.current)
        state = state.navigateTo(tree.sdcardDownload)
        assertEquals(tree.download, state.current)
        // ".." must walk the real directories, not jump to /.
        var parent = state.parentDir()
        assertEquals(tree.zero, parent)
        state = state.navigateTo(parent!!)
        parent = state.parentDir()
        assertEquals(tree.emulated, parent)
        state = state.navigateTo(parent!!)
        parent = state.parentDir()
        assertEquals(tree.storage, parent)
        state = state.navigateTo(parent!!)
        parent = state.parentDir()
        assertEquals(tree.root, parent)
    }

    @Test
    fun `parentDir of the filesystem root is null`() {
        val state = PaneState(File("/"))
        assertNull(state.parentDir())
        // stepBack with an empty back stack leaves the state alone.
        assertEquals(state, state.stepBack())
        assertEquals(state, state.stepForward())
    }

    @Test
    fun `per-pane back stacks are independent`() {
        val tree = fakeTree()
        var left = PaneState(tree.root)
        var right = PaneState(tree.root)
        left = left.navigateTo(tree.storage)
        left = left.navigateTo(tree.emulated)
        right = right.navigateTo(tree.zero)
        left = left.stepBack()
        assertEquals(tree.storage, left.current)
        assertEquals(tree.zero, right.current)
        right = right.stepBack()
        assertEquals(tree.root, right.current)
        assertEquals(tree.storage, left.current)
    }

    @Test
    fun `navigateTo clears the forward stack`() {
        val tree = fakeTree()
        var state = PaneState(tree.root)
        state = state.navigateTo(tree.storage)
        state = state.navigateTo(tree.emulated)
        state = state.stepBack()
        assertEquals(tree.storage, state.current)
        assertTrue(state.forward.isNotEmpty())
        state = state.navigateTo(tree.zero)
        assertTrue(state.forward.isEmpty())
        assertEquals(tree.zero, state.current)
    }

    @Test
    fun `navigateTo clears selection and query`() {
        val tree = fakeTree()
        val state = PaneState(tree.root)
            .copy(selected = setOf("/x"), query = "dl", anchor = "/x")
            .navigateTo(tree.storage)
        assertTrue(state.selected.isEmpty())
        assertTrue(state.query.isEmpty())
        assertNull(state.anchor)
    }

    @Test
    fun `navigateTo the same directory is a no-op`() {
        val tree = fakeTree()
        val state = PaneState(tree.zero, back = listOf(tree.emulated))
            .copy(selected = setOf("/x"), query = "dl", anchor = "/x")
        val next = state.navigateTo(tree.zero)
        assertEquals(state, next)
        assertEquals(listOf(tree.emulated), next.back)
    }

    @Test
    fun `navigateTo the same directory through its alias is a no-op`() {
        val tree = fakeTree()
        val state = PaneState(tree.zero, back = listOf(tree.emulated))
        val next = state.navigateTo(tree.sdcard)
        assertEquals(state, next)
    }
}

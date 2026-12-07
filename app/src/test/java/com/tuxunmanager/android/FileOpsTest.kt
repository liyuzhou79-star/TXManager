package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.File
import java.nio.file.Files

/** FileOps (v0.1.91): isInsideDir + trashFiles skips files that are
 *  already gone. Pure java.io, no Android needed. */
class FileOpsTest {

    @get:Rule
    val tempFolder = TemporaryFolder()

    @Test
    fun `isInsideDir matches the dir itself`() {
        val dir = tempFolder.newFolder("a")
        assertTrue(isInsideDir(dir, dir))
    }

    @Test
    fun `isInsideDir matches a subdir`() {
        val dir = tempFolder.newFolder("a")
        assertTrue(isInsideDir(File(dir, "b/c"), dir))
    }

    @Test
    fun `isInsideDir rejects a sibling`() {
        val root = tempFolder.root
        val a = File(root, "a").apply { mkdirs() }
        val b = File(root, "b").apply { mkdirs() }
        assertFalse(isInsideDir(b, a))
        assertFalse(isInsideDir(a, b))
    }

    @Test
    fun `isInsideDir rejects a same-prefix sibling`() {
        val root = tempFolder.root
        val a = File(root, "ab").apply { mkdirs() }
        val b = File(root, "abc").apply { mkdirs() }
        assertFalse(isInsideDir(b, a))
    }

    @Test
    fun `isInsideDir follows a symlinked spelling`() {
        val root = tempFolder.root
        val real = File(root, "real").apply { mkdirs() }
        val link = File(root, "link")
        Files.createSymbolicLink(link.toPath(), real.toPath())
        assertTrue(isInsideDir(File(link, "sub"), real))
        assertTrue(isInsideDir(real, link))
    }

    @Test
    fun `trashFiles skips a file that is already gone`() {
        val root = tempFolder.root
        val trashRoot = File(root, "trash").apply { mkdirs() }
        val gone = File(root, "gone.txt")
        val seen = mutableListOf<Pair<Int, Int>>()
        val mapping = trashFiles(listOf(gone), trashRoot) { done, total ->
            seen.add(done to total)
        }
        assertTrue(mapping.isEmpty())
        assertEquals(listOf(1 to 1), seen)
    }

    @Test
    fun `trashFiles still trashes the ones that exist`() {
        val root = tempFolder.root
        val trashRoot = File(root, "trash").apply { mkdirs() }
        val keep = File(root, "keep.txt").apply { writeText("x") }
        val gone = File(root, "gone.txt")
        val mapping = trashFiles(listOf(keep, gone), trashRoot)
        assertEquals(1, mapping.size)
        assertTrue(mapping.containsKey(keep.absolutePath))
        assertFalse(keep.exists())
    }
}

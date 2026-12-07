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

    @Test
    fun `copy does not overwrite an existing file`() {
        val root = tempFolder.root
        val src = File(root, "src/a.txt").apply { parentFile.mkdirs(); writeText("NEW") }
        val dst = File(root, "dst").apply { mkdirs() }
        File(dst, "a.txt").writeText("ORIGINAL")
        val copied = copyRecursively(src, dst)
        assertEquals("ORIGINAL", File(dst, "a.txt").readText())
        assertEquals("NEW", copied.readText())
        assertEquals("a (2).txt", copied.name)
    }

    @Test
    fun `move does not overwrite an existing file`() {
        val root = tempFolder.root
        val src = File(root, "src/a.txt").apply { parentFile.mkdirs(); writeText("NEW") }
        val dst = File(root, "dst").apply { mkdirs() }
        File(dst, "a.txt").writeText("ORIGINAL")
        val moved = moveRecursively(src, dst)
        assertEquals("ORIGINAL", File(dst, "a.txt").readText())
        assertEquals("NEW", moved.readText())
        assertEquals("a (2).txt", moved.name)
        assertFalse(src.exists())
    }

    @Test
    fun `copying a folder does not overwrite a same-name child`() {
        val root = tempFolder.root
        val src = File(root, "src/d").apply { mkdirs(); File(this, "x.txt").writeText("NEW") }
        val dst = File(root, "dst/d").apply { mkdirs(); File(this, "x.txt").writeText("ORIGINAL") }
        val copied = copyRecursively(src, File(root, "dst"))
        assertEquals("ORIGINAL", File(dst, "x.txt").readText())
        assertEquals("d (2)", copied.name)
        assertEquals("NEW", File(copied, "x.txt").readText())
    }

    @Test
    fun `moving a file inside its own folder leaves it alone`() {
        val root = tempFolder.root
        val dir = File(root, "d").apply { mkdirs() }
        val file = File(dir, "a.txt").apply { writeText("MINE") }
        val moved = moveRecursively(file, dir)
        assertEquals(file, moved)
        assertEquals("MINE", file.readText())
        assertFalse(File(dir, "a (2).txt").exists())
    }

    @Test
    fun `copying a file into its own folder duplicates it`() {
        val root = tempFolder.root
        val dir = File(root, "d").apply { mkdirs() }
        val file = File(dir, "a.txt").apply { writeText("MINE") }
        val copied = copyRecursively(file, dir)
        assertEquals("MINE", file.readText())
        assertEquals("a (2).txt", copied.name)
        assertEquals("MINE", copied.readText())
    }

    @Test
    fun `trashFiles keeps two same-name files apart`() {
        val root = tempFolder.root
        val trashRoot = File(root, "trash").apply { mkdirs() }
        val first = File(root, "d1/same.txt").apply { parentFile.mkdirs(); writeText("FIRST") }
        val second = File(root, "d2/same.txt").apply { parentFile.mkdirs(); writeText("SECOND") }
        val mapping = trashFiles(listOf(first, second), trashRoot)
        assertEquals(2, mapping.size)
        val dests = mapping.values.toSet()
        assertEquals(2, dests.size)
        assertEquals("FIRST", File(mapping[first.absolutePath]!!).readText())
        assertEquals("SECOND", File(mapping[second.absolutePath]!!).readText())
        assertFalse(first.exists())
        assertFalse(second.exists())
    }

    @Test
    fun `trashFiles does not throw when the trash dir is unusable`() {
        val root = tempFolder.root
        val trashFile = File(root, "trash").apply { writeText("not a dir") }
        val file = File(root, "v.txt").apply { writeText("v") }
        val mapping = trashFiles(listOf(file), trashFile)
        assertTrue(mapping.isEmpty())
        assertTrue(file.exists())
    }

    @Test
    fun `restoreTrash does not overwrite or crash on what is there now`() {
        val root = tempFolder.root
        val trashRoot = File(root, "trash").apply { mkdirs() }
        // A directory now sits at the original path.
        val first = File(root, "a/v.txt").apply { parentFile.mkdirs(); writeText("ORIGINAL") }
        val mappingA = trashFiles(listOf(first), trashRoot)
        File(root, "a/v.txt").apply { mkdirs() }
        restoreTrash(mappingA)
        assertTrue(File(root, "a/v.txt").isDirectory)
        assertEquals("ORIGINAL", File(root, "a/v (2).txt").readText())
        // A newer file now sits at the original path.
        val second = File(root, "b/v.txt").apply { parentFile.mkdirs(); writeText("ORIGINAL") }
        val mappingB = trashFiles(listOf(second), trashRoot)
        File(root, "b/v.txt").writeText("NEWER")
        restoreTrash(mappingB)
        assertEquals("NEWER", File(root, "b/v.txt").readText())
        assertEquals("ORIGINAL", File(root, "b/v (2).txt").readText())
    }

    @Test
    fun `isInsideDir treats the root as every path's parent`() {
        assertTrue(isInsideDir(File("/x"), File("/")))
        assertTrue(isInsideDir(File("/"), File("/")))
    }
}

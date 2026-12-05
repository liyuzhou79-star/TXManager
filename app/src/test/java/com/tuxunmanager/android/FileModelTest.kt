package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.File

class FileModelTest {

    @get:Rule
    val temp = TemporaryFolder()

    @Test
    fun `folders come first then files sorted by name`() {
        val root = temp.newFolder("root")
        File(root, "zebra.txt").writeText("z")
        File(root, "apple.txt").writeText("a")
        File(root, "Mango").mkdir()
        File(root, "banana").mkdir()
        val listing = listDir(root, Prefs.SORT_NAME, true, "")
        assertTrue(listing.readable)
        val items = listing.items
        assertEquals(
            listOf("banana", "Mango", "apple.txt", "zebra.txt"),
            items.map { it.file.name }
        )
        assertEquals(FileType.FOLDER, items[0].type)
        assertEquals(FileType.TEXT, items[2].type)
    }

    @Test
    fun `descending name sort reverses files but keeps folders first`() {
        val root = temp.newFolder("root")
        File(root, "a.txt").writeText("a")
        File(root, "b.txt").writeText("b")
        val listing = listDir(root, Prefs.SORT_NAME, false, "")
        assertTrue(listing.readable)
        val items = listing.items
        assertEquals(listOf("b.txt", "a.txt"), items.map { it.file.name })
    }

    @Test
    fun `query filters by substring case-insensitively`() {
        val root = temp.newFolder("root")
        File(root, "Photo.png").writeText("x")
        File(root, "notes.txt").writeText("x")
        val listing = listDir(root, Prefs.SORT_NAME, true, "PHO")
        assertTrue(listing.readable)
        val items = listing.items
        assertEquals(listOf("Photo.png"), items.map { it.file.name })
    }

    @Test
    fun `missing directory is unreadable, not empty`() {
        val listing = listDir(File(temp.root, "nope"), Prefs.SORT_NAME, true, "")
        assertFalse(listing.readable)
        assertTrue(listing.items.isEmpty())
    }

    @Test
    fun `formatSize uses B KB MB GB`() {
        // Long literals: Kotlin never converts Int to Long implicitly,
        // and formatSize takes Long.
        assertEquals("0 B", formatSize(0L))
        assertEquals("512 B", formatSize(512L))
        assertEquals("1.0 KB", formatSize(1024L))
        assertEquals("1.5 KB", formatSize(1536L))
        assertEquals("2.0 MB", formatSize(2L * 1024 * 1024))
        assertEquals("1.50 GB", formatSize(1610612736L))
    }

    @Test
    fun `file types come from the extension`() {
        assertEquals(FileType.APK, fileTypeOf(File("x.apk")))
        assertEquals(FileType.DEX, fileTypeOf(File("x.dex")))
        assertEquals(FileType.ZIP, fileTypeOf(File("x.zip")))
        assertEquals(FileType.IMAGE, fileTypeOf(File("x.JPG")))
        assertEquals(FileType.VIDEO, fileTypeOf(File("x.mp4")))
        assertEquals(FileType.AUDIO, fileTypeOf(File("x.mp3")))
        assertEquals(FileType.TEXT, fileTypeOf(File("x.md")))
        assertEquals(FileType.OTHER, fileTypeOf(File("x.bin")))
    }

    @Test
    fun `formatDate renders yy-MM-dd HH-mm`() {
        val text = formatDate(1764800000000L)
        assertTrue(text.matches(Regex("\\d\\d-\\d\\d-\\d\\d \\d\\d:\\d\\d")))
    }

    @Test
    fun `mime for apk and text`() {
        assertEquals(
            "application/vnd.android.package-archive",
            mimeFor(File("x.apk"))
        )
        assertEquals("text/plain", mimeFor(File("x.txt")))
    }
}

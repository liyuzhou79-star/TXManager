package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Assert.fail
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.File
import java.io.FileNotFoundException
import java.util.UUID
import java.util.zip.ZipEntry
import java.util.zip.ZipOutputStream

/** ZipUtil (v0.1.92): a failed zip leaves no broken archive behind,
 *  and a zip whose entries all escape the destination is a failure,
 *  not a success. Pure java.io, no Android needed. */
class ZipUtilTest {

    @get:Rule
    val tempFolder = TemporaryFolder()

    @Test
    fun `zipFiles deletes the partial archive when a source is gone`() {
        val root = tempFolder.root
        val missing = File(root, "gone.txt")
        val dest = File(root, "out.zip")
        try {
            zipFiles(listOf(missing), dest)
            fail("zipFiles should throw for a missing source")
        } catch (_: FileNotFoundException) {
            // Expected: the source vanished mid-zip.
        }
        assertFalse(dest.exists())
    }

    @Test
    fun `unzipTo throws when every entry would escape`() {
        val root = tempFolder.root
        val marker = "slip92-" + UUID.randomUUID() + ".txt"
        val zip = File(root, "evil.zip")
        ZipOutputStream(zip.outputStream()).use { out ->
            out.putNextEntry(ZipEntry("../../" + marker))
            out.write("pwn".toByteArray())
            out.closeEntry()
        }
        val dest = File(root, "out").apply { mkdirs() }
        try {
            unzipTo(zip, dest)
            fail("unzipTo should throw when every entry is skipped")
        } catch (_: IllegalStateException) {
            // Expected: nothing was written, so this is a failure.
        }
        assertTrue((dest.listFiles() ?: emptyArray()).isEmpty())
        assertFalse(File(tempFolder.root.parentFile, marker).exists())
    }

    @Test
    fun `unzipTo still extracts a normal zip`() {
        val root = tempFolder.root
        val zip = File(root, "ok.zip")
        ZipOutputStream(zip.outputStream()).use { out ->
            out.putNextEntry(ZipEntry("hello.txt"))
            out.write("hi".toByteArray())
            out.closeEntry()
        }
        val dest = File(root, "out")
        unzipTo(zip, dest)
        assertEquals("hi", File(dest, "hello.txt").readText())
    }

    @Test
    fun `listZipEntries throws for a broken zip instead of an empty list`() {
        // v0.1.101: a damaged zip is "cannot open", not "this archive
        // is empty" — the viewer tells the two apart, and that only
        // works if the listing throws here instead of returning empty.
        val root = tempFolder.root
        val broken = File(root, "broken.zip")
        broken.writeBytes("this is not a zip at all".toByteArray())
        try {
            listZipEntries(broken)
            fail("listZipEntries should throw for a broken zip")
        } catch (_: java.util.zip.ZipException) {
            // Expected: not a zip, not an empty zip.
        }
    }
}

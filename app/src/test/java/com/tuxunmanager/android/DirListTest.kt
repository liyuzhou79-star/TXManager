package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder

class DirListTest {

    @get:Rule
    val tmp = TemporaryFolder()

    @Test
    fun `truly empty directory is readable with no items`() {
        val dir = tmp.newFolder("empty")
        val result = listDir(dir, Prefs.SORT_NAME, true, "")
        assertTrue(result.readable)
        assertTrue(result.items.isEmpty())
    }

    @Test
    fun `directory with content is readable`() {
        val dir = tmp.newFolder("with-files")
        tmp.newFile("with-files/one.txt")
        val result = listDir(dir, Prefs.SORT_NAME, true, "")
        assertTrue(result.readable)
        assertEquals(1, result.items.size)
    }

    @Test
    fun `missing directory is unreadable, not empty`() {
        val missing = java.io.File(tmp.root, "does-not-exist")
        val result = listDir(missing, Prefs.SORT_NAME, true, "")
        assertFalse(result.readable)
        assertTrue(result.items.isEmpty())
    }

    @Test
    fun `listing a file is unreadable, not empty`() {
        val file = tmp.newFile("plain.txt")
        val result = listDir(file, Prefs.SORT_NAME, true, "")
        assertFalse(result.readable)
        assertTrue(result.items.isEmpty())
    }
}

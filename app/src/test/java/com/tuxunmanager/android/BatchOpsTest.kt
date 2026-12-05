package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

class BatchOpsTest {

    @Test
    fun fileSuffixGoesBeforeExtension() {
        assertEquals(
            "新a_1.txt",
            batchRenameTargetName("a.txt", false, "新", "_1")
        )
    }

    @Test
    fun filePrefixOnly() {
        assertEquals(
            "新a.txt",
            batchRenameTargetName("a.txt", false, "新", "")
        )
    }

    @Test
    fun folderTakesPrefixAndSuffixAsIs() {
        assertEquals(
            "新Download_1",
            batchRenameTargetName("Download", true, "新", "_1")
        )
    }

    @Test
    fun folderWithDotKeepsDotInName() {
        assertEquals(
            "新my.folder_1",
            batchRenameTargetName("my.folder", true, "新", "_1")
        )
    }

    @Test
    fun fileWithoutExtension() {
        assertEquals(
            "新README_1",
            batchRenameTargetName("README", false, "新", "_1")
        )
    }

    @Test
    fun dotfileHasNoExtension() {
        assertEquals(
            "新.nomedia_1",
            batchRenameTargetName(".nomedia", false, "新", "_1")
        )
    }

    @Test
    fun emptyPrefixAndSuffixIsIdentity() {
        assertEquals(
            "a.txt",
            batchRenameTargetName("a.txt", false, "", "")
        )
    }

    @Test
    fun multiDotFileSplitsAtLastDot() {
        assertEquals(
            "archive.tar_1.gz",
            batchRenameTargetName("archive.tar.gz", false, "", "_1")
        )
    }
}

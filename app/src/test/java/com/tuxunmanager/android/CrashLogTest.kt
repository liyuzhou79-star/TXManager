package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.nio.file.Files

class CrashLogTest {

    @Test
    fun formatLog_containsTimeThreadAndStack() {
        val error = RuntimeException("boom")
        val text = CrashLog.formatLog("2026-12-05 13:40:00", "main", error)
        assertTrue(text.startsWith("时间：2026-12-05 13:40:00\n线程：main\n"))
        assertTrue(text.contains("java.lang.RuntimeException: boom"))
        assertTrue(text.contains("CrashLogTest"))
    }

    @Test
    fun parseSummary_readsTimeAndFirstTraceLine() {
        val text = CrashLog.formatLog(
            "2026-12-05 13:40:00",
            "main",
            RuntimeException("boom")
        )
        val summary = CrashLog.parseSummary(text)
        assertEquals("2026-12-05 13:40:00", summary?.first)
        assertTrue(summary?.second?.contains("RuntimeException: boom") == true)
    }

    @Test
    fun parseSummary_rejectsBlankOrShortText() {
        assertNull(CrashLog.parseSummary(""))
        assertNull(CrashLog.parseSummary("时间：2026-12-05 13:40:00\n线程：main\n"))
    }

    @Test
    fun recordIfEnabled_runsWhenOn() {
        var ran = false
        CrashLog.recordIfEnabled(true) { ran = true }
        assertTrue(ran)
    }

    @Test
    fun recordIfEnabled_skipsWhenOff() {
        var ran = false
        CrashLog.recordIfEnabled(false) { ran = true }
        assertTrue(!ran)
    }

    @Test
    fun writeTo_writesAndReadsBack() {
        val dir = Files.createTempDirectory("crash-log").toFile()
        assertTrue(CrashLog.writeTo(dir, "时间：2026-12-07 23:00:00\n线程：main\nboom"))
        val back = java.io.File(dir, "last-crash.txt").readText()
        assertTrue(back.contains("boom"))
    }

    @Test
    fun exportFile_nullWhenNoLog_fileWhenPresent() {
        val dir = Files.createTempDirectory("crash-log").toFile()
        assertNull(CrashLog.exportFile(dir))
        CrashLog.writeTo(dir, "boom")
        val f = CrashLog.exportFile(dir)
        assertTrue(f != null && f.exists() && f.readText().contains("boom"))
    }

    @Test
    fun exportFile_nullWhenLastCrashIsDirectory() {
        // v0.1.99: a directory named last-crash.txt is not a record.
        val dir = Files.createTempDirectory("crash-log").toFile()
        java.io.File(dir, "last-crash.txt").mkdir()
        assertNull(CrashLog.exportFile(dir))
    }
}

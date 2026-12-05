package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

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
}

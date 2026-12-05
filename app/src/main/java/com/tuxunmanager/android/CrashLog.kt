package com.tuxunmanager.android

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import java.io.File
import java.io.PrintWriter
import java.io.StringWriter
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * Last-crash log. A global uncaught-exception handler writes the
 * time, the thread name and the full stack trace into the app's
 * private directory (only the latest crash is kept) and copies the
 * text to the clipboard, so the user can paste it back for us.
 * Nothing here ever swallows the crash: after recording, the
 * previous handler still runs, so the system behaves as usual.
 */
object CrashLog {

    private const val DIR_NAME = "crash-logs"
    private const val FILE_NAME = "last-crash.txt"

    fun file(context: Context): File = File(File(context.filesDir, DIR_NAME), FILE_NAME)

    /** Pure text format, kept separate so it can be unit-tested. */
    fun formatLog(time: String, threadName: String, throwable: Throwable): String {
        val writer = StringWriter()
        throwable.printStackTrace(PrintWriter(writer))
        return "时间：$time\n线程：$threadName\n${writer.toString()}"
    }

    /**
     * Pulls (time, first stack line) out of a stored log for the
     * settings list row. Returns null when the text is not a log
     * we wrote (blank, or fewer than three lines).
     */
    fun parseSummary(text: String): Pair<String, String>? {
        val lines = text.lines().filter { it.isNotBlank() }
        if (lines.size < 3) return null
        val time = lines[0].removePrefix("时间：").trim()
        val firstTrace = lines[2].trim()
        if (time.isEmpty() || firstTrace.isEmpty()) return null
        return time to firstTrace
    }

    fun read(context: Context): String? {
        return try {
            val f = file(context)
            if (!f.exists()) null else f.readText().ifBlank { null }
        } catch (_: Exception) {
            null
        }
    }

    fun install(context: Context) {
        val appContext = context.applicationContext
        val previous = Thread.getDefaultUncaughtExceptionHandler()
        Thread.setDefaultUncaughtExceptionHandler { thread, throwable ->
            try {
                val time = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault())
                    .format(Date())
                val text = formatLog(time, thread.name, throwable)
                val f = file(appContext)
                f.parentFile?.mkdirs()
                f.writeText(text)
                val cm = appContext.getSystemService(Context.CLIPBOARD_SERVICE)
                    as ClipboardManager
                cm.setPrimaryClip(ClipData.newPlainText("crash-log", text))
            } catch (_: Exception) {
                // Recording must never change how the crash itself behaves.
            }
            previous?.uncaughtException(thread, throwable)
        }
    }
}

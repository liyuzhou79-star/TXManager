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

    fun dir(context: Context): File = File(context.filesDir, DIR_NAME)

    fun file(context: Context): File = File(dir(context), FILE_NAME)

    /**
     * Writes one crash record into [dir]. Pure file work, so it
     * can be unit-tested with a temp dir. Returns false when the
     * write fails (the caller still lets the crash through).
     */
    fun writeTo(dir: File, text: String): Boolean {
        return try {
            dir.mkdirs()
            File(dir, FILE_NAME).writeText(text)
            true
        } catch (_: Exception) {
            false
        }
    }

    /**
     * The file the About page exports: the same last-crash file
     * the handler writes. Null when there is no record yet.
     */
    fun exportFile(dir: File): File? {
        val f = File(dir, FILE_NAME)
        // v0.1.99: a directory named last-crash.txt is not a
        // record — exists() alone would hand it to the About
        // page as if a crash had been logged.
        return if (f.isFile()) f else null
    }

    /**
     * The About page "save log" switch: when it is off, a crash
     * leaves no new record behind (the old record stays, and the
     * crash itself still goes through the system handler). Pure
     * decision point so the switch can be unit-tested without
     * Android.
     */
    fun recordIfEnabled(saveEnabled: Boolean, record: () -> Unit) {
        if (saveEnabled) record()
    }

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

    /**
     * The handler install() registered, if any. Kept so a second
     * install() — MainActivity.onCreate runs again on rotation or a
     * language switch — can tell it is already there instead of
     * stacking another layer that would write the log and paste the
     * clipboard twice for one crash.
     */
    private var installedHandler: Thread.UncaughtExceptionHandler? = null

    fun install(context: Context) {
        if (Thread.getDefaultUncaughtExceptionHandler() === installedHandler) return
        val appContext = context.applicationContext
        val previous = Thread.getDefaultUncaughtExceptionHandler()
        val handler = Thread.UncaughtExceptionHandler { thread, throwable ->
            // v0.1.87: the About page "save log" switch. Off means
            // no new record (and no clipboard paste); the crash
            // itself still goes through the system handler below.
            recordIfEnabled(Prefs(appContext).saveCrashLog) {
                try {
                    val time = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault())
                        .format(Date())
                    val text = formatLog(time, thread.name, throwable)
                    writeTo(dir(appContext), text)
                    val cm = appContext.getSystemService(Context.CLIPBOARD_SERVICE)
                        as ClipboardManager
                    cm.setPrimaryClip(ClipData.newPlainText("crash-log", text))
                } catch (_: Exception) {
                    // Recording must never change how the crash itself behaves.
                }
            }
            previous?.uncaughtException(thread, throwable)
        }
        installedHandler = handler
        Thread.setDefaultUncaughtExceptionHandler(handler)
    }
}

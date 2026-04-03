package com.example.debuglogger.crash

import android.content.Context
import java.io.File
import java.io.PrintWriter
import java.io.StringWriter

class CrashHandler(private val context: Context) : Thread.UncaughtExceptionHandler {

    private val defaultHandler = Thread.getDefaultUncaughtExceptionHandler()

    override fun uncaughtException(thread: Thread, throwable: Throwable) {

        val writer = StringWriter()
        throwable.printStackTrace(PrintWriter(writer))

        val report = "Thread: ${thread.name}\n${writer}"

        File(context.filesDir, "crash_log.txt")
            .appendText(report + "\n\n")

        defaultHandler?.uncaughtException(thread, throwable)
    }
}
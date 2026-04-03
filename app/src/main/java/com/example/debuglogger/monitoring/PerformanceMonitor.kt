package com.example.debuglogger.monitoring

import android.os.SystemClock
import com.example.debuglogger.logging.AppLogger

object PerformanceMonitor {

    private val traces = mutableMapOf<String, Long>()

    fun start(name: String) {
        traces[name] = SystemClock.elapsedRealtime()
        AppLogger.d("Started: $name")
    }

    fun end(name: String) {
        val start = traces[name]
        if (start != null) {
            val duration = SystemClock.elapsedRealtime() - start
            AppLogger.i("Trace [$name] = ${duration}ms")
            traces.remove(name)
        } else {
            AppLogger.e("Trace not found: $name")
        }
    }
}
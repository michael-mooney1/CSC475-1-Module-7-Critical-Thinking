package com.example.debuglogger.memory

import android.os.Handler
import android.os.Looper
import java.lang.ref.WeakReference

object LeakWatcher {

    fun watch(obj: Any, name: String) {
        val ref = WeakReference(obj)

        Handler(Looper.getMainLooper()).postDelayed({
            if (ref.get() != null) {
                println("⚠️ Leak detected: $name")
            }
        }, 5000)
    }
}
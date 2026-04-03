package com.example.debuglogger

import android.app.Application
import com.example.debuglogger.crash.CrashHandler

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        Thread.setDefaultUncaughtExceptionHandler(CrashHandler(this))
    }
}
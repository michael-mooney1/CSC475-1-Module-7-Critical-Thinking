package com.example.debuglogger.logging

import android.util.Log
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

object AppLogger {

    private const val TAG = "DebugLogger"

    private val _logs = MutableStateFlow<List<String>>(emptyList())
    val logs = _logs.asStateFlow()

    private fun addLog(level: String, message: String) {
        val formatted = "[$level][${Thread.currentThread().name}] $message"
        _logs.value = _logs.value + formatted
    }

    fun d(message: String) {
        Log.d(TAG, message)
        addLog("DEBUG", message)
    }

    fun i(message: String) {
        Log.i(TAG, message)
        addLog("INFO", message)
    }

    fun e(message: String, throwable: Throwable? = null) {
        Log.e(TAG, message, throwable)
        addLog("ERROR", "$message ${throwable?.message ?: ""}")
    }
}
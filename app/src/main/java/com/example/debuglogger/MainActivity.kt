package com.example.debuglogger

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.debuglogger.memory.LeakWatcher
import com.example.debuglogger.ui.MainScreen

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        LeakWatcher.watch(this, "MainActivity")

        setContent {
            MainScreen()
        }
    }
}
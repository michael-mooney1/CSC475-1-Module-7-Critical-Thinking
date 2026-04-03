package com.example.debuglogger.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.debuglogger.logging.AppLogger
import com.example.debuglogger.monitoring.PerformanceMonitor

@Composable
fun MainScreen() {

    val logs by AppLogger.logs.collectAsState()

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {

        Text("Debug Logger", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(12.dp))

        Row {
            Button(onClick = {
                PerformanceMonitor.start("Task")
                Thread.sleep(200)
                PerformanceMonitor.end("Task")
            }) {
                Text("Run Task")
            }

            Spacer(modifier = Modifier.width(8.dp))

            Button(onClick = {
                try {
                    throw RuntimeException("Test crash")
                } catch (e: Exception) {
                    AppLogger.e("Handled exception", e)
                }
            }) {
                Text("Trigger Error")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text("Logs:")

        LazyColumn(modifier = Modifier.fillMaxSize()) {
            items(logs) { log ->
                Text(text = log, style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}
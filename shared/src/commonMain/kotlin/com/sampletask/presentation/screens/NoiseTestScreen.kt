package com.sampletask.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun NoiseTestScreen(
    onNoiseTestPassed: () -> Unit
) {
    var currentDb by remember { mutableStateOf(0f) }
    var isTesting by remember { mutableStateOf(false) }
    var testResult by remember { mutableStateOf<String?>(null) }
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Ambient Noise Level", style = MaterialTheme.typography.headlineSmall)
        
        Spacer(modifier = Modifier.height(32.dp))
        
        LinearProgressIndicator(
            progress = currentDb / 60f,
            modifier = Modifier
                .fillMaxWidth()
                .height(24.dp)
        )
        
        Text("${currentDb.toInt()} dB", style = MaterialTheme.typography.headlineSmall)
        
        Spacer(modifier = Modifier.height(32.dp))
        
        Button(
            onClick = {
                isTesting = true
                testResult = null
                // Simulate noise testing
                simulateNoiseTest { db ->
                    currentDb = db
                    if (db >= 40f) {
                        testResult = "Please move to a quieter place"
                    } else {
                        testResult = "Good to proceed"
                    }
                    isTesting = false
                }
            },
            enabled = !isTesting
        ) {
            Text("Start Test")
        }
        
        testResult?.let { result ->
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = result,
                color = if (currentDb < 40f) Color.Green else Color.Red
            )
            
            if (currentDb < 40f) {
                Spacer(modifier = Modifier.height(16.dp))
                Button(onClick = onNoiseTestPassed) {
                    Text("Continue")
                }
            }
        }
    }
}

private fun simulateNoiseTest(onDbUpdate: (Float) -> Unit) {
    // Simulate noise level progression
    var current = 0f
    val maxDb = (10..60).random().toFloat()
    
    // This would be replaced with actual microphone input
    // For demo, we'll simulate increasing dB values
    // In real implementation, use platform-specific audio input
}
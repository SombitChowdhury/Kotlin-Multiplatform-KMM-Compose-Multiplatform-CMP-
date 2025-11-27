package com.sampletask.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.sampletask.models.Task

@Composable
fun TaskHistoryScreen(
    tasks: List<Task>,
    onBack: () -> Unit
) {
    val totalDuration = tasks.sumOf { it.durationSec }
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Total Tasks: ${tasks.size}", style = MaterialTheme.typography.bodyLarge)
            Text("Total Duration: ${totalDuration}s", style = MaterialTheme.typography.bodyLarge)
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        if (tasks.isEmpty()) {
            Text(
                "No tasks completed yet",
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.fillMaxSize().wrapContentSize()
            )
        } else {
            LazyColumn {
                items(tasks) { task ->
                    TaskHistoryItem(task = task)
                    Spacer(modifier = Modifier.height(8.dp))
                }
            }
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Button(
            onClick = onBack,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Back to Tasks")
        }
    }
}

@Composable
fun TaskHistoryItem(task: Task) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Task ID: ${task.id.take(8)}...", style = MaterialTheme.typography.labelSmall)
            Text("Type: ${task.taskType.name}", style = MaterialTheme.typography.bodyLarge)
            Text("Duration: ${task.durationSec}s", style = MaterialTheme.typography.bodyMedium)
            Text("Time: ${task.timestamp}", style = MaterialTheme.typography.bodySmall)
            
            when (task.taskType) {
                com.sampletask.models.TaskType.TEXT_READING -> {
                    task.text?.let { text ->
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = text.take(50) + if (text.length > 50) "..." else "",
                            style = MaterialTheme.typography.bodyMedium,
                            maxLines = 2
                        )
                    }
                }
                com.sampletask.models.TaskType.IMAGE_DESCRIPTION -> {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("[Image Description]", style = MaterialTheme.typography.bodyMedium)
                }
                com.sampletask.models.TaskType.PHOTO_CAPTURE -> {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("[Captured Photo]", style = MaterialTheme.typography.bodyMedium)
                }
            }
        }
    }
}
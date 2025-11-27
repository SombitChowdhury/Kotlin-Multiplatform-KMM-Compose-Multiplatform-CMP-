package com.sampletask.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.sampletask.models.TaskType

@Composable
fun TaskSelectionScreen(
    onTaskSelected: (TaskType) -> Unit,
    onViewHistory: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            "Select Task Type",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 32.dp)
        )
        
        TaskOption(
            title = "Text Reading Task",
            description = "Read a passage aloud",
            onClick = { onTaskSelected(TaskType.TEXT_READING) }
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        TaskOption(
            title = "Image Description Task",
            description = "Describe what you see in an image",
            onClick = { onTaskSelected(TaskType.IMAGE_DESCRIPTION) }
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        TaskOption(
            title = "Photo Capture Task",
            description = "Capture and describe a photo",
            onClick = { onTaskSelected(TaskType.PHOTO_CAPTURE) }
        )
        
        Spacer(modifier = Modifier.weight(1f))
        
        Button(
            onClick = onViewHistory,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("View Task History")
        }
    }
}

@Composable
fun TaskOption(
    title: String,
    description: String,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        shape = RoundedCornerShape(8.dp),
        onClick = onClick
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(title, style = MaterialTheme.typography.headlineSmall)
            Spacer(modifier = Modifier.height(8.dp))
            Text(description, style = MaterialTheme.typography.bodyMedium)
        }
    }
}
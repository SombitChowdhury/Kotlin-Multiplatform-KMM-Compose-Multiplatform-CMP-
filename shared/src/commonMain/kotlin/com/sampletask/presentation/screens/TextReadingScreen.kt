package com.sampletask.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.sampletask.models.Task
import com.sampletask.models.TaskType
import com.sampletask.utils.RecordingState
import kotlinx.datetime.Clock
import java.util.UUID

@Composable
fun TextReadingScreen(
    onTaskCompleted: (Task) -> Unit,
    onBack: () -> Unit
) {
    var passage by remember { mutableStateOf("Loading passage...") }
    var recordingState by remember { mutableStateOf<RecordingState>(RecordingState.Idle) }
    var checkboxes by remember { mutableStateOf(List(3) { false }) }
    
    LaunchedEffect(Unit) {
        // Simulate API call
        passage = "Mega long lasting fragrance for men. A captivating scent that lasts all day. Perfect for special occasions and daily wear. Experience confidence with every spray."
    }
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            "Text Reading Task",
            style = MaterialTheme.typography.headlineMedium
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Text(
            text = "Read the passage aloud in your native language.",
            style = MaterialTheme.typography.bodyMedium
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Card(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Text(
                text = passage,
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier
                    .padding(16.dp)
                    .verticalScroll(rememberScrollState())
            )
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // Recording controls would go here
        // For now, simulate recording completion
        Button(
            onClick = {
                recordingState = RecordingState.Completed(15, "/local/path/audio.mp3")
            },
            modifier = Modifier.align(Alignment.CenterHorizontally)
        ) {
            Text("Simulate Recording")
        }
        
        // Show checkboxes only after recording
        if (recordingState is RecordingState.Completed) {
            Spacer(modifier = Modifier.height(16.dp))
            CheckboxGroup(
                checkboxes = checkboxes,
                onCheckboxChange = { index, checked ->
                    checkboxes = checkboxes.toMutableList().apply {
                        set(index, checked)
                    }
                }
            )
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            Button(onClick = onBack) {
                Text("Back")
            }
            
            if (recordingState is RecordingState.Completed) {
                Button(
                    onClick = {
                        val task = Task(
                            id = UUID.randomUUID().toString(),
                            taskType = TaskType.TEXT_READING,
                            text = passage,
                            audioPath = "/local/path/audio.mp3",
                            durationSec = 15,
                            timestamp = Clock.System.now()
                        )
                        onTaskCompleted(task)
                    },
                    enabled = checkboxes.all { it }
                ) {
                    Text("Submit")
                }
            }
        }
    }
}

@Composable
fun CheckboxGroup(
    checkboxes: List<Boolean>,
    onCheckboxChange: (Int, Boolean) -> Unit
) {
    Column {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(vertical = 4.dp)
        ) {
            Checkbox(
                checked = checkboxes[0],
                onCheckedChange = { onCheckboxChange(0, it) }
            )
            Text("No background noise", modifier = Modifier.padding(start = 8.dp))
        }
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(vertical = 4.dp)
        ) {
            Checkbox(
                checked = checkboxes[1],
                onCheckedChange = { onCheckboxChange(1, it) }
            )
            Text("No mistakes while reading", modifier = Modifier.padding(start = 8.dp))
        }
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(vertical = 4.dp)
        ) {
            Checkbox(
                checked = checkboxes[2],
                onCheckedChange = { onCheckboxChange(2, it) }
            )
            Text("Beech me koi galti nahi hai", modifier = Modifier.padding(start = 8.dp))
        }
    }
}
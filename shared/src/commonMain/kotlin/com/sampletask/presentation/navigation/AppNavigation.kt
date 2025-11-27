package com.sampletask.presentation.navigation

import androidx.compose.runtime.*
import com.sampletask.models.Task
import com.sampletask.models.TaskType
import com.sampletask.presentation.screens.*

sealed class Screen {
    object Start : Screen()
    object NoiseTest : Screen()
    object TaskSelection : Screen()
    object TextReading : Screen()
    object ImageDescription : Screen()
    object PhotoCapture : Screen()
    object TaskHistory : Screen()
}

@Composable
fun AppNavigation() {
    var currentScreen by remember { mutableStateOf<Screen>(Screen.Start) }
    val tasks = remember { mutableStateListOf<Task>() }
    
    when (currentScreen) {
        Screen.Start -> {
            StartScreen(
                onStartSampleTask = { currentScreen = Screen.NoiseTest }
            )
        }
        Screen.NoiseTest -> {
            NoiseTestScreen(
                onNoiseTestPassed = { currentScreen = Screen.TaskSelection }
            )
        }
        Screen.TaskSelection -> {
            TaskSelectionScreen(
                onTaskSelected = { taskType ->
                    when (taskType) {
                        TaskType.TEXT_READING -> currentScreen = Screen.TextReading
                        TaskType.IMAGE_DESCRIPTION -> currentScreen = Screen.ImageDescription
                        TaskType.PHOTO_CAPTURE -> currentScreen = Screen.PhotoCapture
                    }
                },
                onViewHistory = { currentScreen = Screen.TaskHistory }
            )
        }
        Screen.TextReading -> {
            TextReadingScreen(
                onTaskCompleted = { task ->
                    tasks.add(task)
                    currentScreen = Screen.TaskSelection
                },
                onBack = { currentScreen = Screen.TaskSelection }
            )
        }
        Screen.ImageDescription -> {
            // Placeholder - you can implement similarly
            TextReadingScreen(
                onTaskCompleted = { task ->
                    tasks.add(task)
                    currentScreen = Screen.TaskSelection
                },
                onBack = { currentScreen = Screen.TaskSelection }
            )
        }
        Screen.PhotoCapture -> {
            // Placeholder - you can implement similarly
            TextReadingScreen(
                onTaskCompleted = { task ->
                    tasks.add(task)
                    currentScreen = Screen.TaskSelection
                },
                onBack = { currentScreen = Screen.TaskSelection }
            )
        }
        Screen.TaskHistory -> {
            TaskHistoryScreen(
                tasks = tasks,
                onBack = { currentScreen = Screen.TaskSelection }
            )
        }
    }
}
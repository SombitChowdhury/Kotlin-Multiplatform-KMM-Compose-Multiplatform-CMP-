package com.sampletask.utils

sealed class RecordingState {
    object Idle : RecordingState()
    object Recording : RecordingState()
    data class Completed(val duration: Int, val audioPath: String) : RecordingState()
    data class Error(val message: String) : RecordingState()
}
package com.sampletask.models

import kotlinx.serialization.Serializable
import kotlinx.datetime.Instant

@Serializable
data class Task(
    val id: String = "",
    val taskType: TaskType,
    val text: String? = null,
    val imageUrl: String? = null,
    val imagePath: String? = null,
    val audioPath: String,
    val durationSec: Int,
    val timestamp: Instant
)

@Serializable
enum class TaskType {
    TEXT_READING,
    IMAGE_DESCRIPTION,
    PHOTO_CAPTURE
}
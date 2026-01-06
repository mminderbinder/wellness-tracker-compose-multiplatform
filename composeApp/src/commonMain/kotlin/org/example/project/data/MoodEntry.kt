package org.example.project.data

data class MoodEntry(
    val date: String,
    val dayMood: Int? = null,
    val nightMood: Int? = null,
    val sleepDuration: Double? = null,
    val isMenstruating: Boolean? = null,
    val notes: String? = null,
    val createdAt: Long,
    val updatedAt: Long
)

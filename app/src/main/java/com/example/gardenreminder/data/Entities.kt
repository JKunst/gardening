package com.example.gardenreminder.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "garden_tasks")
data class GardenTask(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val plantName: String,
    val title: String,
    val taskType: String,
    val dueAtEpochMillis: Long,
    val recurrenceDays: Int?,
    val notes: String?,
    val isDone: Boolean = false
)

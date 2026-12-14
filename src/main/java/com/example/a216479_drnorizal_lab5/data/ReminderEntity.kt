package com.example.a216479_drnorizal_lab5.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "reminders")
data class ReminderEntity(
    @PrimaryKey
    val id: String,
    val label: String,
    val timeText: String,
    val isEnabled: Boolean
)
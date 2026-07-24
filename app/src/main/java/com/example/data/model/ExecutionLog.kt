package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

enum class LogLevel {
    REASONING,
    CAPABILITY_CALL,
    PERMISSION_CHECK,
    RESULT,
    ERROR,
    SYSTEM_INFO
}

@Entity(tableName = "execution_logs")
data class ExecutionLog(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val taskId: String,
    val level: LogLevel,
    val sourceCapabilityId: String = "",
    val modelUsedId: String = "",
    val title: String,
    val message: String,
    val tokenUsage: Int = 0,
    val durationMs: Long = 0L,
    val timestamp: Long = System.currentTimeMillis()
)

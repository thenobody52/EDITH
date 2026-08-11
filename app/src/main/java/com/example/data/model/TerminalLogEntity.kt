package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.UUID

@Entity(tableName = "terminal_logs")
data class TerminalLogEntity(
    @PrimaryKey val id: String = UUID.randomUUID().toString(),
    val command: String,
    val output: String,
    val exitCode: Int = 0,
    val directory: String = "/home/ubuntu/workspace",
    val timestamp: Long = System.currentTimeMillis()
)

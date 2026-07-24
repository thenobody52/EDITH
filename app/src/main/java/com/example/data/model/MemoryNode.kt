package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

enum class MemoryNodeType {
    CONVERSATION,
    USER_PREFERENCE,
    CODING_STYLE,
    PROJECT_CONTEXT,
    NOTE,
    KNOWLEDGE_FACT
}

@Entity(tableName = "memory_nodes")
data class MemoryNode(
    @PrimaryKey val id: String,
    val title: String,
    val type: MemoryNodeType,
    val content: String,
    val tagsCsv: String = "",
    val linkedNodeIdsCsv: String = "",
    val confidenceScore: Float = 1.0f,
    val timestamp: Long = System.currentTimeMillis()
)

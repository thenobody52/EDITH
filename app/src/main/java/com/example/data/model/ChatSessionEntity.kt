package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.UUID

@Entity(tableName = "chat_sessions")
data class ChatSessionEntity(
    @PrimaryKey val id: String = UUID.randomUUID().toString(),
    val title: String,
    val createdAt: Long = System.currentTimeMillis(),
    val lastUpdatedAt: Long = System.currentTimeMillis(),
    val modelUsed: String = "Claude Sonnet 3.5"
)

@Entity(tableName = "chat_messages")
data class ChatMessageEntity(
    @PrimaryKey val id: String = UUID.randomUUID().toString(),
    val sessionId: String,
    val sender: String, // "USER" or "CLAUDE" / "EDITH"
    val text: String,
    val modelUsed: String? = null,
    val reasoning: String? = null,
    val capabilityInvoked: String? = null,
    val timestamp: Long = System.currentTimeMillis()
)

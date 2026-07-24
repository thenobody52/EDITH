package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

enum class ModelProvider {
    GEMINI,
    OPENAI,
    CLAUDE,
    DEEPSEEK,
    GROK,
    OPENROUTER,
    CUSTOM_OPENAI,
    ON_DEVICE
}

enum class ModelTier {
    LIGHT,
    BALANCED,
    PRO_REASONING,
    MULTIMODAL,
    CODING_SPECIALIST
}

@Entity(tableName = "ai_models")
data class AiModel(
    @PrimaryKey val id: String,
    val name: String,
    val provider: ModelProvider,
    val modelAlias: String,
    val contextWindowTokens: Int,
    val inputCostPerMillionTokens: Double,
    val outputCostPerMillionTokens: Double,
    val supportsMultimodal: Boolean = true,
    val supportsFunctionCalling: Boolean = true,
    val supportsThinking: Boolean = false,
    val tier: ModelTier = ModelTier.BALANCED,
    val averageLatencyMs: Long = 450L,
    val isActive: Boolean = true,
    val apiKeyConfigured: Boolean = true
)

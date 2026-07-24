package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

enum class CapabilityCategory {
    FILE_SYSTEM,
    GIT_GITHUB,
    TERMINAL_SHELL,
    PYTHON_RUNNER,
    WEB_BROWSER,
    OCR_VISION,
    PDF_DOCUMENTS,
    SPEECH_AUDIO,
    ANDROID_AUTOMATION,
    CUSTOM_PLUGIN
}

enum class ExecutionPolicy {
    ALWAYS_ALLOW,
    USER_APPROVAL_REQUIRED,
    STRICT_SANDBOX
}

@Entity(tableName = "capabilities")
data class CapabilityPlugin(
    @PrimaryKey val id: String,
    val name: String,
    val category: CapabilityCategory,
    val description: String,
    val version: String = "1.0.0",
    val requiredPermissions: String = "", // Comma separated permissions
    val executionPolicy: ExecutionPolicy = ExecutionPolicy.USER_APPROVAL_REQUIRED,
    val isEnabled: Boolean = true,
    val isCustom: Boolean = false,
    val schemaJson: String = "{}"
)

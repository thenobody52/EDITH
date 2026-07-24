package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "skills")
data class SkillWorkflow(
    @PrimaryKey val id: String,
    val name: String,
    val description: String,
    val category: String = "Automations",
    val requiredCapabilityIds: String = "", // Comma separated IDs
    val stepsJson: String, // JSON array of workflow steps
    val isPreset: Boolean = false,
    val createdAtTimestamp: Long = System.currentTimeMillis(),
    val executionCount: Int = 0
)

data class WorkflowStep(
    val stepNumber: Int,
    val title: String,
    val capabilityId: String,
    val actionCommand: String,
    val conditionRule: String? = null,
    val retryOnFailure: Boolean = true,
    val timeoutMs: Long = 5000L
)

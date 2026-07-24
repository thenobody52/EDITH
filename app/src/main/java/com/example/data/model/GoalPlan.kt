package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

enum class PlanStatus {
    DRAFT,
    AWAITING_APPROVAL,
    IN_PROGRESS,
    COMPLETED,
    FAILED,
    CANCELLED
}

@Entity(tableName = "goal_plans")
data class GoalPlan(
    @PrimaryKey val id: String,
    val goalTitle: String,
    val goalDescription: String,
    val assignedModelId: String,
    val estimatedTokens: Int,
    val estimatedCostUSD: Double,
    val complexityRating: String = "MEDIUM", // LOW, MEDIUM, HIGH, COMPLEX
    val status: PlanStatus = PlanStatus.DRAFT,
    val subtasksJson: String, // JSON array of Subtask
    val createdAtTimestamp: Long = System.currentTimeMillis()
)

data class SubtaskItem(
    val id: String,
    val order: Int,
    val title: String,
    val description: String,
    val requiredCapabilityId: String,
    val riskLevel: String = "LOW", // LOW, MEDIUM, HIGH
    val isApproved: Boolean = false,
    val isCompleted: Boolean = false,
    val resultLog: String = ""
)

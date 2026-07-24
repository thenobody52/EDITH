package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

enum class RiskLevel {
    LOW,
    MEDIUM,
    HIGH,
    CRITICAL
}

@Entity(tableName = "permission_rules")
data class PermissionRule(
    @PrimaryKey val capabilityId: String,
    val capabilityName: String,
    val riskLevel: RiskLevel,
    val requiresExplicitApproval: Boolean = true,
    val autoApproveCount: Int = 0,
    val lastApprovedTimestamp: Long = 0L
)

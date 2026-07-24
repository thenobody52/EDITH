package com.example.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.data.model.PermissionRule
import kotlinx.coroutines.flow.Flow

@Dao
interface PermissionDao {
    @Query("SELECT * FROM permission_rules ORDER BY riskLevel DESC")
    fun getAllPermissionRules(): Flow<List<PermissionRule>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPermissionRule(rule: PermissionRule)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPermissionRules(rules: List<PermissionRule>)

    @Query("UPDATE permission_rules SET requiresExplicitApproval = :requiresApproval WHERE capabilityId = :capabilityId")
    suspend fun updateApprovalPolicy(capabilityId: String, requiresApproval: Boolean)
}

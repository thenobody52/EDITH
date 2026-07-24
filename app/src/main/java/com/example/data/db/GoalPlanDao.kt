package com.example.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.data.model.GoalPlan
import kotlinx.coroutines.flow.Flow

@Dao
interface GoalPlanDao {
    @Query("SELECT * FROM goal_plans ORDER BY createdAtTimestamp DESC")
    fun getAllGoalPlans(): Flow<List<GoalPlan>>

    @Query("SELECT * FROM goal_plans WHERE id = :id")
    suspend fun getGoalPlanById(id: String): GoalPlan?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertGoalPlan(plan: GoalPlan)

    @Update
    suspend fun updateGoalPlan(plan: GoalPlan)

    @Query("DELETE FROM goal_plans WHERE id = :id")
    suspend fun deleteGoalPlanById(id: String)
}

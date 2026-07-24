package com.example.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.data.model.AiModel
import kotlinx.coroutines.flow.Flow

@Dao
interface ModelDao {
    @Query("SELECT * FROM ai_models ORDER BY provider ASC, name ASC")
    fun getAllModels(): Flow<List<AiModel>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertModel(model: AiModel)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertModels(models: List<AiModel>)

    @Query("UPDATE ai_models SET isActive = :active WHERE id = :id")
    suspend fun updateModelActiveState(id: String, active: Boolean)
}

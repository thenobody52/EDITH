package com.example.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.data.model.CapabilityPlugin
import kotlinx.coroutines.flow.Flow

@Dao
interface CapabilityDao {
    @Query("SELECT * FROM capabilities ORDER BY category ASC, name ASC")
    fun getAllCapabilities(): Flow<List<CapabilityPlugin>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCapability(capability: CapabilityPlugin)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCapabilities(capabilities: List<CapabilityPlugin>)

    @Query("UPDATE capabilities SET isEnabled = :enabled WHERE id = :id")
    suspend fun updateCapabilityStatus(id: String, enabled: Boolean)

    @Query("DELETE FROM capabilities WHERE id = :id AND isCustom = 1")
    suspend fun deleteCustomCapability(id: String)
}

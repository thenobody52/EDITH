package com.example.data.db

import androidx.room.*
import com.example.data.model.TerminalLogEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface TerminalDao {
    @Query("SELECT * FROM terminal_logs ORDER BY timestamp ASC")
    fun getAllLogs(): Flow<List<TerminalLogEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLog(log: TerminalLogEntity)

    @Query("DELETE FROM terminal_logs")
    suspend fun clearLogs()
}

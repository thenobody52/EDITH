package com.example.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.data.model.ExecutionLog
import kotlinx.coroutines.flow.Flow

@Dao
interface ExecutionDao {
    @Query("SELECT * FROM execution_logs ORDER BY timestamp DESC LIMIT 200")
    fun getAllExecutionLogs(): Flow<List<ExecutionLog>>

    @Query("SELECT * FROM execution_logs WHERE taskId = :taskId ORDER BY timestamp ASC")
    fun getLogsForTask(taskId: String): Flow<List<ExecutionLog>>

    @Insert
    suspend fun insertLog(log: ExecutionLog)

    @Query("DELETE FROM execution_logs")
    suspend fun clearAllLogs()
}

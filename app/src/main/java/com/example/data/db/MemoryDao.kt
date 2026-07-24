package com.example.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.data.model.MemoryNode
import kotlinx.coroutines.flow.Flow

@Dao
interface MemoryDao {
    @Query("SELECT * FROM memory_nodes ORDER BY timestamp DESC")
    fun getAllMemoryNodes(): Flow<List<MemoryNode>>

    @Query("SELECT * FROM memory_nodes WHERE tagsCsv LIKE '%' || :tag || '%' OR title LIKE '%' || :tag || '%' OR content LIKE '%' || :tag || '%'")
    fun searchMemoryNodes(tag: String): Flow<List<MemoryNode>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMemoryNode(node: MemoryNode)

    @Update
    suspend fun updateMemoryNode(node: MemoryNode)

    @Query("DELETE FROM memory_nodes WHERE id = :id")
    suspend fun deleteMemoryNodeById(id: String)
}

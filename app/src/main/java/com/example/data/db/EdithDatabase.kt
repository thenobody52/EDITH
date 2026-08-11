package com.example.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.data.model.AiModel
import com.example.data.model.CapabilityPlugin
import com.example.data.model.ChatMessageEntity
import com.example.data.model.ChatSessionEntity
import com.example.data.model.ExecutionLog
import com.example.data.model.GoalPlan
import com.example.data.model.MemoryNode
import com.example.data.model.PermissionRule
import com.example.data.model.SkillWorkflow
import com.example.data.model.TerminalLogEntity

@Database(
    entities = [
        AiModel::class,
        CapabilityPlugin::class,
        SkillWorkflow::class,
        GoalPlan::class,
        MemoryNode::class,
        ExecutionLog::class,
        PermissionRule::class,
        ChatSessionEntity::class,
        ChatMessageEntity::class,
        TerminalLogEntity::class
    ],
    version = 2,
    exportSchema = false
)
abstract class EdithDatabase : RoomDatabase() {
    abstract fun memoryDao(): MemoryDao
    abstract fun skillDao(): SkillDao
    abstract fun capabilityDao(): CapabilityDao
    abstract fun executionDao(): ExecutionDao
    abstract fun goalPlanDao(): GoalPlanDao
    abstract fun permissionDao(): PermissionDao
    abstract fun modelDao(): ModelDao
    abstract fun chatDao(): ChatDao
    abstract fun terminalDao(): TerminalDao

    companion object {
        @Volatile
        private var INSTANCE: EdithDatabase? = null

        fun getDatabase(context: Context): EdithDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    EdithDatabase::class.java,
                    "edith_ai_os.db"
                ).fallbackToDestructiveMigration().build()
                INSTANCE = instance
                instance
            }
        }
    }
}

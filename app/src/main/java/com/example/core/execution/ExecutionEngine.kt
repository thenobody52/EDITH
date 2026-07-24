package com.example.core.execution

import com.example.data.model.ExecutionLog
import com.example.data.model.LogLevel

class ExecutionEngine {

    fun createLog(
        taskId: String,
        level: LogLevel,
        title: String,
        message: String,
        capabilityId: String = "",
        modelId: String = "",
        tokens: Int = 0,
        durationMs: Long = 0L
    ): ExecutionLog {
        return ExecutionLog(
            taskId = taskId,
            level = level,
            sourceCapabilityId = capabilityId,
            modelUsedId = modelId,
            title = title,
            message = message,
            tokenUsage = tokens,
            durationMs = durationMs,
            timestamp = System.currentTimeMillis()
        )
    }
}

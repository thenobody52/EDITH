package com.example.core.memory

import com.example.data.model.MemoryNode
import com.example.data.model.MemoryNodeType
import java.util.UUID

class MemoryEngine {

    val defaultInitialMemoryNodes = listOf(
        MemoryNode(
            id = "mem_user_style",
            title = "Kotlin & Compose Code Style",
            type = MemoryNodeType.CODING_STYLE,
            content = "Prefers MVVM Clean Architecture, Material 3, StateFlow, collectAsStateWithLifecycle, Coroutines, and clean single-responsibility files under 500 lines.",
            tagsCsv = "kotlin,compose,m3,clean_arch",
            confidenceScore = 1.0f
        ),
        MemoryNode(
            id = "mem_os_persona",
            title = "EDITH AI OS System Mandate",
            type = MemoryNodeType.USER_PREFERENCE,
            content = "EDITH is an autonomous, agentic Android Operating System companion. Provides clear reasoning, respects user permissions, and provides transparent execution receipts.",
            tagsCsv = "system,edith,agentic,security",
            confidenceScore = 1.0f
        ),
        MemoryNode(
            id = "mem_repo_schema",
            title = "EDITH OS Database & Room Schemas",
            type = MemoryNodeType.PROJECT_CONTEXT,
            content = "Room DB version 1 containing memory_nodes, skills, capabilities, execution_logs, goal_plans, permission_rules, and ai_models.",
            tagsCsv = "database,room,schema,persistence",
            confidenceScore = 0.95f
        )
    )

    fun createNode(
        title: String,
        type: MemoryNodeType,
        content: String,
        tags: List<String>
    ): MemoryNode {
        return MemoryNode(
            id = "mem_${UUID.randomUUID().toString().take(8)}",
            title = title,
            type = type,
            content = content,
            tagsCsv = tags.joinToString(","),
            confidenceScore = 0.98f
        )
    }

    fun buildSystemMemoryContext(nodes: List<MemoryNode>): String {
        if (nodes.isEmpty()) return ""
        val builder = StringBuilder("--- EDITH KNOWLEDGE GRAPH MEMORY CONTEXT ---\n")
        nodes.take(5).forEach { node ->
            builder.append("[${node.type}] ${node.title}: ${node.content}\n")
        }
        builder.append("--------------------------------------------")
        return builder.toString()
    }
}

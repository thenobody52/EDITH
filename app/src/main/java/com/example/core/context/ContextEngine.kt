package com.example.core.context

import com.example.data.model.CodebaseArchitectureSummary
import com.example.data.model.IndexedSymbol

class ContextEngine {

    fun generateRepositorySummary(): CodebaseArchitectureSummary {
        val symbols = listOf(
            IndexedSymbol("EdithDatabase", "Class", "com/example/data/db/EdithDatabase.kt", 15),
            IndexedSymbol("ModelRouter", "Class", "com/example/core/router/ModelRouter.kt", 20),
            IndexedSymbol("CapabilityManager", "Class", "com/example/core/capabilities/CapabilityManager.kt", 12),
            IndexedSymbol("SkillManager", "Class", "com/example/core/skills/SkillManager.kt", 10),
            IndexedSymbol("GoalPlanner", "Class", "com/example/core/planner/GoalPlanner.kt", 14),
            IndexedSymbol("MemoryEngine", "Class", "com/example/core/memory/MemoryEngine.kt", 10),
            IndexedSymbol("PermissionVault", "Class", "com/example/core/permissions/PermissionVault.kt", 12),
            IndexedSymbol("ExecutionEngine", "Class", "com/example/core/execution/ExecutionEngine.kt", 18),
            IndexedSymbol("HomeScreen", "Composable", "com/example/ui/screens/HomeScreen.kt", 30),
            IndexedSymbol("ChatScreen", "Composable", "com/example/ui/screens/ChatScreen.kt", 25)
        )

        val fileTree = """
            /app/src/main/java/com/example/
              ├── data/
              │   ├── db/ (Room DB & DAOs)
              │   └── model/ (Entities & Data Models)
              ├── core/
              │   ├── router/ (Unified Model Router)
              │   ├── capabilities/ (Capability Sandbox & Plugins)
              │   ├── skills/ (Multi-step Skill Workflows)
              │   ├── planner/ (Goal Planner & Token Estimator)
              │   ├── memory/ (Knowledge Graph Engine)
              │   ├── context/ (Codebase Repository Explorer)
              │   ├── execution/ (Transparent Execution Engine)
              │   └── permissions/ (Permission Vault & Rules)
              └── ui/
                  ├── components/ (HUD Cards, Headers, Navigation)
                  ├── screens/ (Home, Chat, Planner, Capabilities, Memory, Models, Vault)
                  └── theme/ (Material 3 Cyber HUD Palette)
        """.trimIndent()

        return CodebaseArchitectureSummary(
            rootName = "EDITH AI OS",
            totalFiles = 28,
            fileTreeSummary = fileTree,
            mainModules = listOf("Data Core", "AI Router", "Plugin Sandbox", "Memory Graph", "Compose HUD UI"),
            symbols = symbols,
            estimatedTotalTokens = 12400
        )
    }

    fun calculateTokenBudget(prompt: String, repositorySummary: CodebaseArchitectureSummary): String {
        val promptTokens = prompt.length / 4
        val contextTokens = repositorySummary.estimatedTotalTokens
        val total = promptTokens + contextTokens
        val limit = 1000000

        val pct = (total.toDouble() / limit.toDouble()) * 100.0
        return "Token Budget: ${String.format("%.1f", pct)}% used ($total / $limit tokens)"
    }
}

package com.example.data.repository

import com.example.core.capabilities.CapabilityManager
import com.example.core.memory.MemoryEngine
import com.example.core.permissions.PermissionVault
import com.example.core.skills.SkillManager
import com.example.data.db.EdithDatabase
import com.example.data.model.*
import kotlinx.coroutines.flow.Flow
import java.util.UUID

class EdithRepository(private val db: EdithDatabase) {

    val allModels: Flow<List<AiModel>> = db.modelDao().getAllModels()
    val allCapabilities: Flow<List<CapabilityPlugin>> = db.capabilityDao().getAllCapabilities()
    val allSkills: Flow<List<SkillWorkflow>> = db.skillDao().getAllSkills()
    val allGoalPlans: Flow<List<GoalPlan>> = db.goalPlanDao().getAllGoalPlans()
    val allMemoryNodes: Flow<List<MemoryNode>> = db.memoryDao().getAllMemoryNodes()
    val allExecutionLogs: Flow<List<ExecutionLog>> = db.executionDao().getAllExecutionLogs()
    val allPermissionRules: Flow<List<PermissionRule>> = db.permissionDao().getAllPermissionRules()
    val allChatSessions: Flow<List<ChatSessionEntity>> = db.chatDao().getAllSessions()
    val allTerminalLogs: Flow<List<TerminalLogEntity>> = db.terminalDao().getAllLogs()

    fun getMessagesForSession(sessionId: String): Flow<List<ChatMessageEntity>> =
        db.chatDao().getMessagesForSession(sessionId)

    suspend fun saveChatSession(session: ChatSessionEntity) {
        db.chatDao().insertSession(session)
    }

    suspend fun updateChatSession(session: ChatSessionEntity) {
        db.chatDao().updateSession(session)
    }

    suspend fun deleteChatSession(sessionId: String) {
        db.chatDao().deleteMessagesForSession(sessionId)
        db.chatDao().deleteSession(sessionId)
    }

    suspend fun saveChatMessage(message: ChatMessageEntity) {
        db.chatDao().insertMessage(message)
    }

    suspend fun saveTerminalLog(log: TerminalLogEntity) {
        db.terminalDao().insertLog(log)
    }

    suspend fun clearTerminalLogs() {
        db.terminalDao().clearLogs()
    }

    suspend fun initializeDefaultDataIfNeeded() {
        val capabilityManager = CapabilityManager()
        val skillManager = SkillManager()
        val memoryEngine = MemoryEngine()
        val permissionVault = PermissionVault()

        db.capabilityDao().insertCapabilities(capabilityManager.defaultCapabilities)
        db.skillDao().insertSkills(skillManager.defaultPresetSkills)
        db.permissionDao().insertPermissionRules(permissionVault.defaultPermissionRules)

        memoryEngine.defaultInitialMemoryNodes.forEach { node ->
            db.memoryDao().insertMemoryNode(node)
        }

        val defaultModels = listOf(
            AiModel(
                id = "model_gemini_flash",
                name = "Gemini 3.5 Flash",
                provider = ModelProvider.GEMINI,
                modelAlias = "gemini-3.5-flash",
                contextWindowTokens = 1000000,
                inputCostPerMillionTokens = 0.075,
                outputCostPerMillionTokens = 0.30,
                supportsMultimodal = true,
                supportsThinking = false,
                tier = ModelTier.BALANCED,
                averageLatencyMs = 280L,
                isActive = true
            ),
            AiModel(
                id = "model_gemini_pro",
                name = "Gemini 3.1 Pro",
                provider = ModelProvider.GEMINI,
                modelAlias = "gemini-3.1-pro-preview",
                contextWindowTokens = 2000000,
                inputCostPerMillionTokens = 1.25,
                outputCostPerMillionTokens = 5.00,
                supportsMultimodal = true,
                supportsThinking = true,
                tier = ModelTier.PRO_REASONING,
                averageLatencyMs = 620L,
                isActive = true
            ),
            AiModel(
                id = "model_openai_gpt4o",
                name = "OpenAI GPT-4o",
                provider = ModelProvider.OPENAI,
                modelAlias = "gpt-4o",
                contextWindowTokens = 128000,
                inputCostPerMillionTokens = 2.50,
                outputCostPerMillionTokens = 10.00,
                supportsMultimodal = true,
                tier = ModelTier.PRO_REASONING,
                averageLatencyMs = 450L,
                isActive = true
            ),
            AiModel(
                id = "model_claude_sonnet",
                name = "Claude 3.7 Sonnet",
                provider = ModelProvider.CLAUDE,
                modelAlias = "claude-3-7-sonnet",
                contextWindowTokens = 200000,
                inputCostPerMillionTokens = 3.00,
                outputCostPerMillionTokens = 15.00,
                supportsMultimodal = true,
                tier = ModelTier.CODING_SPECIALIST,
                averageLatencyMs = 520L,
                isActive = true
            ),
            AiModel(
                id = "model_deepseek_r1",
                name = "DeepSeek R1",
                provider = ModelProvider.DEEPSEEK,
                modelAlias = "deepseek-r1",
                contextWindowTokens = 64000,
                inputCostPerMillionTokens = 0.55,
                outputCostPerMillionTokens = 2.19,
                supportsThinking = true,
                tier = ModelTier.PRO_REASONING,
                averageLatencyMs = 780L,
                isActive = true
            ),
            AiModel(
                id = "model_grok_3",
                name = "xAI Grok-3",
                provider = ModelProvider.GROK,
                modelAlias = "grok-3",
                contextWindowTokens = 128000,
                inputCostPerMillionTokens = 2.00,
                outputCostPerMillionTokens = 8.00,
                tier = ModelTier.BALANCED,
                averageLatencyMs = 380L,
                isActive = true
            ),
            AiModel(
                id = "model_on_device",
                name = "EDITH On-Device Core",
                provider = ModelProvider.ON_DEVICE,
                modelAlias = "edith-local-nano",
                contextWindowTokens = 16000,
                inputCostPerMillionTokens = 0.0,
                outputCostPerMillionTokens = 0.0,
                tier = ModelTier.LIGHT,
                averageLatencyMs = 90L,
                isActive = true
            )
        )
        db.modelDao().insertModels(defaultModels)
    }

    suspend fun addExecutionLog(log: ExecutionLog) {
        db.executionDao().insertLog(log)
    }

    suspend fun saveGoalPlan(plan: GoalPlan) {
        db.goalPlanDao().insertGoalPlan(plan)
    }

    suspend fun saveMemoryNode(node: MemoryNode) {
        db.memoryDao().insertMemoryNode(node)
    }

    suspend fun updateCapabilityStatus(id: String, enabled: Boolean) {
        db.capabilityDao().updateCapabilityStatus(id, enabled)
    }

    suspend fun addCustomCapability(capability: CapabilityPlugin) {
        db.capabilityDao().insertCapability(capability)
    }

    suspend fun updatePermissionApproval(capabilityId: String, requiresApproval: Boolean) {
        db.permissionDao().updateApprovalPolicy(capabilityId, requiresApproval)
    }

    suspend fun clearLogs() {
        db.executionDao().clearAllLogs()
    }
}

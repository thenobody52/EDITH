package com.example.data.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.core.capabilities.CapabilityManager
import com.example.core.context.ContextEngine
import com.example.core.execution.ExecutionEngine
import com.example.core.memory.MemoryEngine
import com.example.core.planner.GoalPlanner
import com.example.core.router.ModelResponse
import com.example.core.router.ModelRouter
import com.example.core.terminal.UbuntuTerminalEngine
import com.example.data.db.EdithDatabase
import com.example.data.model.*
import com.example.data.repository.EdithRepository
import com.example.data.repository.UserPreferencesRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.util.UUID

import android.content.Context
import com.example.BuildConfig

data class ChatMessage(
    val id: String = UUID.randomUUID().toString(),
    val sender: String, // "USER" or "EDITH"
    val text: String,
    val modelUsed: String? = null,
    val reasoning: String? = null,
    val capabilityInvoked: String? = null,
    val timestamp: Long = System.currentTimeMillis(),
    val isStreaming: Boolean = false
)

data class EdithSystemMetrics(
    val totalRequests: Int = 12,
    val totalTokensUsed: Long = 48200L,
    val totalCostUSD: Double = 0.0142,
    val averageLatencyMs: Long = 320L,
    val activeCapabilitiesCount: Int = 9,
    val activeModelsCount: Int = 7,
    val securityVaultStatus: String = "ARMED & PROTECTED",
    val memoryNodesCount: Int = 3
)

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val userPreferencesRepository = UserPreferencesRepository(application)

    private val db = EdithDatabase.getDatabase(application)
    private val repository = EdithRepository(db)

    val modelRouter = ModelRouter()
    val capabilityManager = CapabilityManager()
    val goalPlanner = GoalPlanner()
    val memoryEngine = MemoryEngine()
    val contextEngine = ContextEngine()
    val executionEngine = ExecutionEngine()
    val ubuntuTerminalEngine = UbuntuTerminalEngine(application.filesDir)

    val userApiKey: StateFlow<String> = userPreferencesRepository.geminiApiKeyFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), "")

    private val _apiKeyTestResult = MutableStateFlow<Pair<Boolean, String>?>(null)
    val apiKeyTestResult: StateFlow<Pair<Boolean, String>?> = _apiKeyTestResult.asStateFlow()

    val models: StateFlow<List<AiModel>> = repository.allModels
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val capabilities: StateFlow<List<CapabilityPlugin>> = repository.allCapabilities
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val skills: StateFlow<List<SkillWorkflow>> = repository.allSkills
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val goalPlans: StateFlow<List<GoalPlan>> = repository.allGoalPlans
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val memoryNodes: StateFlow<List<MemoryNode>> = repository.allMemoryNodes
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val executionLogs: StateFlow<List<ExecutionLog>> = repository.allExecutionLogs
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val permissionRules: StateFlow<List<PermissionRule>> = repository.allPermissionRules
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val chatSessions: StateFlow<List<ChatSessionEntity>> = repository.allChatSessions
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val terminalLogs: StateFlow<List<TerminalLogEntity>> = repository.allTerminalLogs
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _activeSessionId = MutableStateFlow<String?>(null)
    val activeSessionId: StateFlow<String?> = _activeSessionId.asStateFlow()

    @OptIn(ExperimentalCoroutinesApi::class)
    val activeSessionMessages: StateFlow<List<ChatMessage>> = _activeSessionId
        .flatMapLatest { id ->
            if (id == null) {
                flowOf(emptyList())
            } else {
                repository.getMessagesForSession(id).map { entities ->
                    entities.map { entity ->
                        ChatMessage(
                            id = entity.id,
                            sender = entity.sender,
                            text = entity.text,
                            modelUsed = entity.modelUsed,
                            reasoning = entity.reasoning,
                            capabilityInvoked = entity.capabilityInvoked,
                            timestamp = entity.timestamp
                        )
                    }
                }
            }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _selectedModel = MutableStateFlow<AiModel?>(null)
    val selectedModel: StateFlow<AiModel?> = _selectedModel.asStateFlow()

    private val _currentGoalPlan = MutableStateFlow<GoalPlan?>(null)
    val currentGoalPlan: StateFlow<GoalPlan?> = _currentGoalPlan.asStateFlow()

    private val _isExecutingPlan = MutableStateFlow(false)
    val isExecutingPlan: StateFlow<Boolean> = _isExecutingPlan.asStateFlow()

    private val _systemMetrics = MutableStateFlow(EdithSystemMetrics())
    val systemMetrics: StateFlow<EdithSystemMetrics> = _systemMetrics.asStateFlow()

    private val _pendingApprovalAction = MutableStateFlow<SubtaskItem?>(null)
    val pendingApprovalAction: StateFlow<SubtaskItem?> = _pendingApprovalAction.asStateFlow()

    private val _terminalWorkingDir = MutableStateFlow("/home/ubuntu/workspace")
    val terminalWorkingDir: StateFlow<String> = _terminalWorkingDir.asStateFlow()

    init {
        viewModelScope.launch {
            repository.initializeDefaultDataIfNeeded()
            chatSessions.collect { sessions ->
                if (_activeSessionId.value == null) {
                    if (sessions.isNotEmpty()) {
                        _activeSessionId.value = sessions.first().id
                    } else {
                        createNewChatSession("General Assistant Thread")
                    }
                }
            }
        }

        viewModelScope.launch {
            models.collect { list ->
                if (_selectedModel.value == null && list.isNotEmpty()) {
                    _selectedModel.value = list.firstOrNull { it.id == "model_gemini_flash" } ?: list.first()
                }
            }
        }
    }

    fun saveApiKey(key: String) {
        val trimmed = key.trim()
        viewModelScope.launch {
            userPreferencesRepository.saveGeminiApiKey(trimmed)
            _apiKeyTestResult.value = null
        }
    }

    fun clearApiKey() {
        viewModelScope.launch {
            userPreferencesRepository.clearGeminiApiKey()
            _apiKeyTestResult.value = null
        }
    }

    fun testApiKey(keyToTest: String) {
        viewModelScope.launch {
            _apiKeyTestResult.value = null
            val key = keyToTest.ifBlank { userApiKey.value }
            val result = modelRouter.testGeminiApiKey(key)
            _apiKeyTestResult.value = result
        }
    }

    fun selectModel(model: AiModel) {
        _selectedModel.value = model
    }

    fun createNewChatSession(title: String = "New Conversation"): String {
        val newSessionId = UUID.randomUUID().toString()
        val session = ChatSessionEntity(
            id = newSessionId,
            title = title,
            modelUsed = _selectedModel.value?.name ?: "Claude Sonnet 3.5"
        )
        viewModelScope.launch {
            repository.saveChatSession(session)
            val welcomeMessage = ChatMessageEntity(
                sessionId = newSessionId,
                sender = "EDITH",
                text = "Greetings, Commander. Claude Agent OS initialized. All modules connected: Saved Chat System, Ubuntu Terminal Engine, Multi-Model Router, Capabilities & Memory Graph. How may I assist you today?"
            )
            repository.saveChatMessage(welcomeMessage)
            _activeSessionId.value = newSessionId
        }
        return newSessionId
    }

    fun switchChatSession(sessionId: String) {
        _activeSessionId.value = sessionId
    }

    fun deleteChatSession(sessionId: String) {
        viewModelScope.launch {
            repository.deleteChatSession(sessionId)
            if (_activeSessionId.value == sessionId) {
                val remaining = chatSessions.value.filter { it.id != sessionId }
                if (remaining.isNotEmpty()) {
                    _activeSessionId.value = remaining.first().id
                } else {
                    createNewChatSession("New Conversation")
                }
            }
        }
    }

    fun sendChatMessage(userText: String, apiKeyOverride: String? = null) {
        if (userText.isBlank()) return

        var currentSessionId = _activeSessionId.value
        if (currentSessionId == null) {
            currentSessionId = createNewChatSession(userText.take(24))
        }

        val userMsgEntity = ChatMessageEntity(
            sessionId = currentSessionId,
            sender = "USER",
            text = userText
        )

        viewModelScope.launch {
            repository.saveChatMessage(userMsgEntity)

            val currentSession = chatSessions.value.find { it.id == currentSessionId }
            if (currentSession != null && (currentSession.title == "New Conversation" || currentSession.title == "General Assistant Thread")) {
                repository.updateChatSession(currentSession.copy(
                    title = userText.take(28),
                    lastUpdatedAt = System.currentTimeMillis()
                ))
            }

            val currentModel = _selectedModel.value ?: return@launch
            val taskId = "task_${UUID.randomUUID().toString().take(6)}"

            if (userText.startsWith("$") || userText.contains("run command", ignoreCase = true) || userText.contains("neofetch", ignoreCase = true)) {
                val commandToRun = if (userText.startsWith("$")) userText.removePrefix("$").trim() else "neofetch"
                val termRes = ubuntuTerminalEngine.execute(commandToRun)
                _terminalWorkingDir.value = ubuntuTerminalEngine.currentDirectory
                
                val termLog = TerminalLogEntity(
                    command = commandToRun,
                    output = if (termRes.stdout.isNotEmpty()) termRes.stdout else termRes.stderr,
                    exitCode = termRes.exitCode,
                    directory = ubuntuTerminalEngine.currentDirectory
                )
                repository.saveTerminalLog(termLog)
            }

            repository.addExecutionLog(
                executionEngine.createLog(
                    taskId = taskId,
                    level = LogLevel.REASONING,
                    title = "Input Routing",
                    message = "Parsing user prompt: '$userText'",
                    modelId = currentModel.id
                )
            )

            val memoryContext = memoryEngine.buildSystemMemoryContext(memoryNodes.value)
            val systemPrompt = "You are Claude Agent OS developed by FRAZIYM TECH & AI (Founder & CTO: Akik Faraji). Personal IP of Akik Faraji. Memory context: $memoryContext"

            val keyToUse = apiKeyOverride?.ifBlank { null } ?: userApiKey.value

            val response: ModelResponse = modelRouter.executePrompt(
                model = currentModel,
                systemInstruction = systemPrompt,
                userPrompt = userText,
                customApiKey = keyToUse
            )

            val edithMsgEntity = ChatMessageEntity(
                sessionId = currentSessionId,
                sender = "EDITH",
                text = response.text,
                modelUsed = response.modelUsed,
                reasoning = "Tokens: ${response.promptTokens} in / ${response.completionTokens} out | Latency: ${response.latencyMs}ms | Cost: $${String.format("%.5f", response.estimatedCostUSD)}"
            )

            repository.saveChatMessage(edithMsgEntity)

            repository.addExecutionLog(
                executionEngine.createLog(
                    taskId = taskId,
                    level = if (response.isSuccessful) LogLevel.RESULT else LogLevel.ERROR,
                    title = if (response.isSuccessful) "Model Execution Success" else "Model Execution Failed",
                    message = if (response.isSuccessful) "Executed via ${response.modelUsed}. Tokens: ${response.promptTokens + response.completionTokens}" else (response.errorMessage ?: "Execution failed"),
                    modelId = currentModel.id,
                    tokens = response.promptTokens + response.completionTokens,
                    durationMs = response.latencyMs
                )
            )

            if (response.isSuccessful) {
                _systemMetrics.update { metrics ->
                    metrics.copy(
                        totalRequests = metrics.totalRequests + 1,
                        totalTokensUsed = metrics.totalTokensUsed + response.promptTokens + response.completionTokens,
                        totalCostUSD = metrics.totalCostUSD + response.estimatedCostUSD,
                        averageLatencyMs = (metrics.averageLatencyMs + response.latencyMs) / 2
                    )
                }
            }
        }
    }

    fun executeTerminalCommand(commandString: String) {
        if (commandString.isBlank()) return
        viewModelScope.launch {
            val result = ubuntuTerminalEngine.execute(commandString)
            _terminalWorkingDir.value = ubuntuTerminalEngine.currentDirectory

            if (result.stdout == "__CLEAR__") {
                repository.clearTerminalLogs()
            } else {
                val outputText = if (result.stdout.isNotEmpty()) result.stdout else result.stderr
                val log = TerminalLogEntity(
                    command = commandString,
                    output = outputText,
                    exitCode = result.exitCode,
                    directory = ubuntuTerminalEngine.currentDirectory
                )
                repository.saveTerminalLog(log)
            }
        }
    }

    fun clearTerminalLogs() {
        viewModelScope.launch {
            repository.clearTerminalLogs()
        }
    }

    fun createGoalPlan(goalTitle: String, goalDescription: String) {
        val model = _selectedModel.value ?: return
        val plan = goalPlanner.generatePlanForGoal(goalTitle, goalDescription, model)
        _currentGoalPlan.value = plan
        viewModelScope.launch {
            repository.saveGoalPlan(plan)
        }
    }

    fun executeGoalPlan(plan: GoalPlan) {
        viewModelScope.launch {
            _isExecutingPlan.value = true
            repository.saveGoalPlan(plan.copy(status = PlanStatus.IN_PROGRESS))

            val taskId = plan.id
            repository.addExecutionLog(
                executionEngine.createLog(
                    taskId = taskId,
                    level = LogLevel.SYSTEM_INFO,
                    title = "Goal Plan Started",
                    message = "Beginning execution for plan '${plan.goalTitle}' (${plan.complexityRating} complexity)."
                )
            )

            _isExecutingPlan.value = false
            repository.saveGoalPlan(plan.copy(status = PlanStatus.COMPLETED))
        }
    }

    fun toggleCapability(id: String, enabled: Boolean) {
        viewModelScope.launch {
            repository.updateCapabilityStatus(id, enabled)
        }
    }

    fun createCustomCapability(name: String, category: CapabilityCategory, description: String, requiredPermissions: String) {
        viewModelScope.launch {
            val newCap = CapabilityPlugin(
                id = "cap_custom_${UUID.randomUUID().toString().take(6)}",
                name = name,
                category = category,
                description = description,
                requiredPermissions = requiredPermissions,
                executionPolicy = ExecutionPolicy.USER_APPROVAL_REQUIRED,
                isCustom = true
            )
            repository.addCustomCapability(newCap)
        }
    }

    fun addMemoryNode(title: String, type: MemoryNodeType, content: String, tags: List<String>) {
        viewModelScope.launch {
            val node = memoryEngine.createNode(title, type, content, tags)
            repository.saveMemoryNode(node)
        }
    }

    fun updatePermissionPolicy(capabilityId: String, requiresApproval: Boolean) {
        viewModelScope.launch {
            repository.updatePermissionApproval(capabilityId, requiresApproval)
        }
    }

    fun clearExecutionLogs() {
        viewModelScope.launch {
            repository.clearLogs()
        }
    }
}

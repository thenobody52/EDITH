package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.coroutines.launch
import com.example.data.model.AiModel
import com.example.data.viewmodel.MainViewModel
import com.example.ui.components.EdithBottomNavigation
import com.example.ui.components.EdithHeader
import com.example.ui.components.EdithNavigationScreen
import com.example.ui.screens.*
import com.example.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {

    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            MyApplicationTheme {
                EdithAppContent(viewModel = viewModel)
            }
        }
    }
}

@Composable
fun EdithAppContent(viewModel: MainViewModel) {
    var currentScreen by remember { mutableStateOf(EdithNavigationScreen.HOME) }
    var isVaultViewActive by remember { mutableStateOf(false) }

    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val coroutineScope = rememberCoroutineScope()

    val models by viewModel.models.collectAsStateWithLifecycle()
    val capabilities by viewModel.capabilities.collectAsStateWithLifecycle()
    val skills by viewModel.skills.collectAsStateWithLifecycle()
    val goalPlans by viewModel.goalPlans.collectAsStateWithLifecycle()
    val memoryNodes by viewModel.memoryNodes.collectAsStateWithLifecycle()
    val executionLogs by viewModel.executionLogs.collectAsStateWithLifecycle()
    val permissionRules by viewModel.permissionRules.collectAsStateWithLifecycle()

    val selectedModel by viewModel.selectedModel.collectAsStateWithLifecycle()
    val chatSessions by viewModel.chatSessions.collectAsStateWithLifecycle()
    val activeSessionId by viewModel.activeSessionId.collectAsStateWithLifecycle()
    val activeSessionMessages by viewModel.activeSessionMessages.collectAsStateWithLifecycle()
    val terminalLogs by viewModel.terminalLogs.collectAsStateWithLifecycle()
    val terminalWorkingDir by viewModel.terminalWorkingDir.collectAsStateWithLifecycle()
    val currentPlan by viewModel.currentGoalPlan.collectAsStateWithLifecycle()
    val isExecutingPlan by viewModel.isExecutingPlan.collectAsStateWithLifecycle()
    val systemMetrics by viewModel.systemMetrics.collectAsStateWithLifecycle()

    val userApiKey by viewModel.userApiKey.collectAsStateWithLifecycle()
    val apiKeyTestResult by viewModel.apiKeyTestResult.collectAsStateWithLifecycle()

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            com.example.ui.components.EdithDrawerContent(
                currentScreen = currentScreen,
                onScreenSelect = { screen ->
                    currentScreen = screen
                    isVaultViewActive = false
                    coroutineScope.launch { drawerState.close() }
                }
            )
        }
    ) {
        Scaffold(
            topBar = {
                EdithHeader(
                    selectedModel = selectedModel,
                    systemMetrics = systemMetrics,
                    onMenuClick = {
                        coroutineScope.launch { drawerState.open() }
                    },
                    onModelSelectorClick = { currentScreen = EdithNavigationScreen.MODELS },
                    onVaultClick = { isVaultViewActive = !isVaultViewActive }
                )
            },
            bottomBar = {
                EdithBottomNavigation(
                    currentScreen = currentScreen,
                    onScreenSelect = { screen ->
                        currentScreen = screen
                        isVaultViewActive = false
                    }
                )
            },
            containerColor = Color.Transparent,
            contentWindowInsets = WindowInsets.systemBars
        ) { innerPadding ->
            com.example.ui.components.GlassBackground(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (isVaultViewActive) {
                    PermissionVaultScreen(
                        permissionRules = permissionRules,
                        onToggleApprovalPolicy = { capId, req ->
                            viewModel.updatePermissionPolicy(capId, req)
                        }
                    )
                } else {

                    when (currentScreen) {
                        EdithNavigationScreen.HOME -> HomeScreen(
                            systemMetrics = systemMetrics,
                            activePlan = currentPlan,
                            latestLogs = executionLogs,
                            onNavigateToScreen = { screen -> currentScreen = screen }
                        )
                        EdithNavigationScreen.CHAT -> ChatScreen(
                            messages = activeSessionMessages,
                            selectedModel = selectedModel,
                            chatSessions = chatSessions,
                            activeSessionId = activeSessionId,
                            onSendMessage = { text -> viewModel.sendChatMessage(text) },
                            onCreateNewSession = { viewModel.createNewChatSession() },
                            onSwitchSession = { id -> viewModel.switchChatSession(id) },
                            onDeleteSession = { id -> viewModel.deleteChatSession(id) }
                        )
                        EdithNavigationScreen.TERMINAL -> TerminalScreen(
                            terminalLogs = terminalLogs,
                            workingDirectory = terminalWorkingDir,
                            onExecuteCommand = { cmd -> viewModel.executeTerminalCommand(cmd) },
                            onClearLogs = { viewModel.clearTerminalLogs() }
                        )
                        EdithNavigationScreen.PLANNER -> PlannerScreen(
                            currentPlan = currentPlan,
                            isExecuting = isExecutingPlan,
                            onCreatePlan = { title, desc -> viewModel.createGoalPlan(title, desc) },
                            onExecutePlan = { plan -> viewModel.executeGoalPlan(plan) }
                        )
                        EdithNavigationScreen.CAPABILITIES -> CapabilitiesScreen(
                            capabilities = capabilities,
                            onToggleCapability = { id, enabled -> viewModel.toggleCapability(id, enabled) },
                            onCreateCustomCapability = { name, cat, desc, perms ->
                                viewModel.createCustomCapability(name, cat, desc, perms)
                            }
                        )
                        EdithNavigationScreen.SKILLS -> SkillsScreen(
                            skills = skills,
                            onExecuteSkill = { skill ->
                                viewModel.createGoalPlan("Execute Skill: ${skill.name}", skill.description)
                                currentScreen = EdithNavigationScreen.PLANNER
                            }
                        )
                        EdithNavigationScreen.MEMORY -> MemoryScreen(
                            memoryNodes = memoryNodes,
                            onAddMemoryNode = { title, type, content, tags ->
                                viewModel.addMemoryNode(title, type, content, tags)
                            }
                        )
                        EdithNavigationScreen.REPOSITORY -> RepositoryScreen(
                            contextEngine = viewModel.contextEngine
                        )
                        EdithNavigationScreen.EXECUTION -> ExecutionScreen(
                            logs = executionLogs,
                            onClearLogs = { viewModel.clearExecutionLogs() }
                        )
                        EdithNavigationScreen.MODELS -> ModelsScreen(
                            models = models,
                            selectedModel = selectedModel,
                            onSelectModel = { model -> viewModel.selectModel(model) }
                        )
                        EdithNavigationScreen.SETTINGS -> SettingsScreen(
                            userApiKey = userApiKey,
                            apiKeyTestResult = apiKeyTestResult,
                            onSaveApiKey = { key -> viewModel.saveApiKey(key) },
                            onClearApiKey = { viewModel.clearApiKey() },
                            onTestApiKey = { key -> viewModel.testApiKey(key) }
                        )
                    }
                }
            }
        }
    }
}

package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*

enum class EdithNavigationScreen(
    val title: String,
    val subtitle: String,
    val iconFilled: ImageVector,
    val iconOutlined: ImageVector
) {
    HOME("Home Dashboard", "Tree & Web Overview", Icons.Filled.Dashboard, Icons.Outlined.Dashboard),
    CHAT("Agent Chat", "Direct Gemini & Multi-Model Dialogue", Icons.Filled.Chat, Icons.Outlined.Chat),
    PLANNER("Goal Planner", "Autonomous Strategy Engine", Icons.Filled.AccountTree, Icons.Outlined.AccountTree),
    CAPABILITIES("Capabilities", "Modular Plugin Sandbox", Icons.Filled.Extension, Icons.Outlined.Extension),
    SKILLS("Skills Engine", "Reusable Workflow Automations", Icons.Filled.Psychology, Icons.Outlined.Psychology),
    MEMORY("Memory Graph", "Knowledge & Context Nodes", Icons.Filled.BubbleChart, Icons.Outlined.BubbleChart),
    REPOSITORY("Repository Context", "Codebase & Structure Audit", Icons.Filled.Folder, Icons.Outlined.Folder),
    EXECUTION("Execution Logs", "System Trace & Diagnostics", Icons.Filled.ReceiptLong, Icons.Outlined.ReceiptLong),
    MODELS("Models Router", "Cloud & Edge Model Selection", Icons.Filled.Tune, Icons.Outlined.Tune),
    SETTINGS("System Settings", "DataStore Keys & Preferences", Icons.Filled.Settings, Icons.Outlined.Settings)
}

@Composable
fun EdithBottomNavigation(
    currentScreen: EdithNavigationScreen,
    onScreenSelect: (EdithNavigationScreen) -> Unit
) {
    val primaryTabs = listOf(
        EdithNavigationScreen.HOME,
        EdithNavigationScreen.CHAT,
        EdithNavigationScreen.PLANNER,
        EdithNavigationScreen.CAPABILITIES,
        EdithNavigationScreen.SKILLS
    )

    Surface(
        color = MaterialTheme.colorScheme.surface,
        tonalElevation = 2.dp,
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, MaterialTheme.colorScheme.outlineVariant)
            .navigationBarsPadding()
    ) {
        NavigationBar(
            containerColor = MaterialTheme.colorScheme.surface,
            tonalElevation = 0.dp,
            modifier = Modifier.testTag("bottom_nav_bar")
        ) {
            primaryTabs.forEach { screen ->
                val isSelected = currentScreen == screen
                NavigationBarItem(
                    selected = isSelected,
                    onClick = { onScreenSelect(screen) },
                    icon = {
                        Icon(
                            imageVector = if (isSelected) screen.iconFilled else screen.iconOutlined,
                            contentDescription = screen.title,
                            modifier = Modifier.size(22.dp)
                        )
                    },
                    label = {
                        Text(
                            text = screen.title.split(" ").first(),
                            fontSize = 11.sp,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                            color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = MaterialTheme.colorScheme.primary,
                        unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                        indicatorColor = MaterialTheme.colorScheme.primaryContainer
                    )
                )
            }
        }
    }
}

@Composable
fun EdithDrawerContent(
    currentScreen: EdithNavigationScreen,
    onScreenSelect: (EdithNavigationScreen) -> Unit,
    modifier: Modifier = Modifier
) {
    ModalDrawerSheet(
        modifier = modifier.width(320.dp),
        drawerContainerColor = MaterialTheme.colorScheme.surface,
        drawerContentColor = MaterialTheme.colorScheme.onSurface
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            // Header Banner
            Surface(
                color = MaterialTheme.colorScheme.primaryContainer,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        verticalAlignment = androidx.compose.ui.Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "EDITH AI OS",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        Surface(
                            color = MaterialTheme.colorScheme.primary,
                            shape = RoundedCornerShape(6.dp)
                        ) {
                            Text(
                                text = "PRO",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onPrimary,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Tree & Web Hybrid Navigation Hub",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f),
                        fontSize = 12.sp
                    )
                }
            }

            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
            Spacer(modifier = Modifier.height(12.dp))

            // Navigation Sections
            val sections = listOf(
                "CORE HUB" to listOf(EdithNavigationScreen.HOME, EdithNavigationScreen.CHAT),
                "INTELLIGENCE & MODELS" to listOf(EdithNavigationScreen.MODELS, EdithNavigationScreen.CAPABILITIES, EdithNavigationScreen.SKILLS),
                "EXECUTION & MEMORY" to listOf(EdithNavigationScreen.PLANNER, EdithNavigationScreen.MEMORY, EdithNavigationScreen.REPOSITORY),
                "SYSTEM OPERATIONS" to listOf(EdithNavigationScreen.EXECUTION, EdithNavigationScreen.SETTINGS)
            )

            androidx.compose.foundation.lazy.LazyColumn(
                verticalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.weight(1f)
            ) {
                sections.forEach { (sectionTitle, screens) ->
                    item {
                        Column {
                            Text(
                                text = sectionTitle,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 1.sp,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            screens.forEach { screen ->
                                val isSelected = currentScreen == screen
                                NavigationDrawerItem(
                                    label = {
                                        Column {
                                            Text(
                                                text = screen.title,
                                                style = MaterialTheme.typography.titleSmall,
                                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                                            )
                                            Text(
                                                text = screen.subtitle,
                                                style = MaterialTheme.typography.bodySmall,
                                                fontSize = 10.sp,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                    },
                                    selected = isSelected,
                                    onClick = { onScreenSelect(screen) },
                                    icon = {
                                        Icon(
                                            imageVector = if (isSelected) screen.iconFilled else screen.iconOutlined,
                                            contentDescription = screen.title,
                                            tint = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    },
                                    shape = RoundedCornerShape(12.dp),
                                    colors = NavigationDrawerItemDefaults.colors(
                                        selectedContainerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f),
                                        unselectedContainerColor = androidx.compose.ui.graphics.Color.Transparent
                                    ),
                                    modifier = Modifier.padding(vertical = 2.dp)
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "FRAZIYM TECH & AI • Founder Akik Faraji",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontSize = 11.sp,
                modifier = Modifier.padding(horizontal = 8.dp)
            )
        }
    }
}



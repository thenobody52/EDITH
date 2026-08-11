package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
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
    TERMINAL("Ubuntu Terminal", "Built-in Shell Environment", Icons.Filled.Terminal, Icons.Outlined.Terminal),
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
        EdithNavigationScreen.TERMINAL,
        EdithNavigationScreen.PLANNER,
        EdithNavigationScreen.CAPABILITIES
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .padding(horizontal = 16.dp, vertical = 10.dp),
        contentAlignment = Alignment.Center
    ) {
        Surface(
            color = GlassSurface,
            shape = RoundedCornerShape(32.dp),
            modifier = Modifier
                .shadow(
                    elevation = 6.dp,
                    shape = RoundedCornerShape(32.dp),
                    ambientColor = Color(0x14000000),
                    spotColor = Color(0x10000000)
                )
                .border(1.dp, GlassBorder, RoundedCornerShape(32.dp))
                .border(0.5.dp, GlassBorderSubtle, RoundedCornerShape(32.dp))
        ) {
            Row(
                modifier = Modifier
                    .padding(horizontal = 8.dp, vertical = 6.dp)
                    .testTag("bottom_nav_bar"),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                primaryTabs.forEach { screen ->
                    val isSelected = currentScreen == screen
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(24.dp))
                            .background(if (isSelected) PillButtonDark else Color.Transparent)
                            .clickable { onScreenSelect(screen) }
                            .padding(horizontal = 12.dp, vertical = 8.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Icon(
                                imageVector = if (isSelected) screen.iconFilled else screen.iconOutlined,
                                contentDescription = screen.title,
                                tint = if (isSelected) PillButtonOnDark else GlassTextSecondary,
                                modifier = Modifier.size(18.dp)
                            )
                            if (isSelected) {
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = screen.title.split(" ").first(),
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = PillButtonOnDark
                                )
                            }
                        }
                    }
                }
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
        drawerContainerColor = GlassSurface,
        drawerContentColor = GlassTextPrimary
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp)
        ) {
            // Header Banner
            Surface(
                color = GlassCard,
                shape = RoundedCornerShape(24.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp)
                    .border(1.dp, GlassBorder, RoundedCornerShape(24.dp))
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "Claude OS",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = GlassTextPrimary
                        )
                        Surface(
                            color = PillButtonDark,
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text(
                                text = "Pro",
                                style = MaterialTheme.typography.labelSmall,
                                color = PillButtonOnDark,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Minimalist Glassmorphism Workspace",
                        style = MaterialTheme.typography.bodySmall,
                        color = GlassTextSecondary,
                        fontSize = 12.sp
                    )
                }
            }

            HorizontalDivider(color = GlassBorderSubtle)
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
                                color = GlassTextMuted,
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
                                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                                color = if (isSelected) GlassTextPrimary else GlassTextSecondary
                                            )
                                            Text(
                                                text = screen.subtitle,
                                                style = MaterialTheme.typography.bodySmall,
                                                fontSize = 10.sp,
                                                color = GlassTextMuted
                                            )
                                        }
                                    },
                                    selected = isSelected,
                                    onClick = { onScreenSelect(screen) },
                                    icon = {
                                        Icon(
                                            imageVector = if (isSelected) screen.iconFilled else screen.iconOutlined,
                                            contentDescription = screen.title,
                                            tint = if (isSelected) GlassTextPrimary else GlassTextSecondary
                                        )
                                    },
                                    shape = RoundedCornerShape(16.dp),
                                    colors = NavigationDrawerItemDefaults.colors(
                                        selectedContainerColor = GlassCard,
                                        unselectedContainerColor = Color.Transparent
                                    ),
                                    modifier = Modifier.padding(vertical = 2.dp)
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
            HorizontalDivider(color = GlassBorderSubtle)
            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "FRAZIYM TECH & AI • Founder Akik Faraji",
                style = MaterialTheme.typography.labelSmall,
                color = GlassTextMuted,
                fontSize = 11.sp,
                modifier = Modifier.padding(horizontal = 8.dp)
            )
        }
    }
}




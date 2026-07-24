package com.example.ui.components

import androidx.compose.foundation.layout.*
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
    val iconFilled: ImageVector,
    val iconOutlined: ImageVector
) {
    HOME("Home", Icons.Filled.Dashboard, Icons.Outlined.Dashboard),
    CHAT("Chat", Icons.Filled.Chat, Icons.Outlined.Chat),
    PLANNER("Planner", Icons.Filled.AccountTree, Icons.Outlined.AccountTree),
    CAPABILITIES("Capabilities", Icons.Filled.Extension, Icons.Outlined.Extension),
    SKILLS("Skills", Icons.Filled.Psychology, Icons.Outlined.Psychology),
    MEMORY("Memory", Icons.Filled.BubbleChart, Icons.Outlined.BubbleChart),
    REPOSITORY("Repo", Icons.Filled.Folder, Icons.Outlined.Folder),
    EXECUTION("Logs", Icons.Filled.ReceiptLong, Icons.Outlined.ReceiptLong),
    MODELS("Models", Icons.Filled.Tune, Icons.Outlined.Tune),
    SETTINGS("Settings", Icons.Filled.Settings, Icons.Outlined.Settings)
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

    NavigationBar(
        containerColor = SlateSurface,
        tonalElevation = 4.dp,
        modifier = Modifier
            .navigationBarsPadding()
            .testTag("bottom_nav_bar")
    ) {
        primaryTabs.forEach { screen ->
            val isSelected = currentScreen == screen
            NavigationBarItem(
                selected = isSelected,
                onClick = { onScreenSelect(screen) },
                icon = {
                    Icon(
                        imageVector = if (isSelected) screen.iconFilled else screen.iconOutlined,
                        contentDescription = screen.title
                    )
                },
                label = {
                    Text(
                        text = screen.title,
                        fontSize = 11.sp,
                        fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal,
                        color = if (isSelected) AccentBlue else TextSecondary
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = AccentBlue,
                    unselectedIconColor = TextSecondary,
                    indicatorColor = AccentBlue.copy(alpha = 0.15f)
                )
            )
        }
    }
}


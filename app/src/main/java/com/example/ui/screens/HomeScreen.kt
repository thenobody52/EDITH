package com.example.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.model.ExecutionLog
import com.example.data.model.GoalPlan
import com.example.data.viewmodel.EdithSystemMetrics
import com.example.ui.components.EdithHudCard
import com.example.ui.components.EdithNavigationScreen

@Composable
fun HomeScreen(
    systemMetrics: EdithSystemMetrics,
    activePlan: GoalPlan?,
    latestLogs: List<ExecutionLog>,
    onNavigateToScreen: (EdithNavigationScreen) -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Transparent)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Clean Minimal Hero Card
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(16.dp)),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            color = MaterialTheme.colorScheme.primaryContainer,
                            shape = RoundedCornerShape(20.dp),
                            modifier = Modifier.border(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.3f), RoundedCornerShape(20.dp))
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Verified,
                                    contentDescription = "Verified",
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(12.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = "FRAZIYM TECH & AI • FOUNDER: AKIK FARAJI",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 10.sp
                                )
                            }
                        }

                        Surface(
                            color = MaterialTheme.colorScheme.tertiaryContainer,
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(6.dp)
                                        .clip(CircleShape)
                                        .background(MaterialTheme.colorScheme.tertiary)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = "System Operational",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onTertiaryContainer,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Medium
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "EDITH Agentic AI OS",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                        fontWeight = FontWeight.Bold,
                        fontSize = 22.sp
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Clean, high-density AI orchestration platform with Gemini multi-model routing, modular capability plugins, and dynamic knowledge graph memory.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontSize = 12.sp,
                        lineHeight = 16.sp
                    )

                    Spacer(modifier = Modifier.height(12.dp))
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                            Column {
                                Text("ARCHITECTURE", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 9.sp)
                                Text("Tree & Web Hybrid", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface, fontWeight = FontWeight.SemiBold, fontSize = 12.sp)
                            }
                            Column {
                                Text("DATASTORE KEYS", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 9.sp)
                                Text("Encrypted Preferences", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.SemiBold, fontSize = 12.sp)
                            }
                        }
                        IconButton(
                            onClick = { onNavigateToScreen(EdithNavigationScreen.SETTINGS) },
                            modifier = Modifier
                                .size(32.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(MaterialTheme.colorScheme.surfaceVariant)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Settings,
                                contentDescription = "Settings",
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }
                }
            }
        }

        // Metrics Grid
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "SYSTEM TELEMETRY",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.sp
                )
                Surface(
                    color = MaterialTheme.colorScheme.tertiary.copy(alpha = 0.15f),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(
                        text = "Realtime Active",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.tertiary,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                MetricCard(
                    modifier = Modifier.weight(1f),
                    title = "Tokens Used",
                    value = "${systemMetrics.totalTokensUsed / 1000}k",
                    icon = Icons.Default.DataUsage,
                    tint = MaterialTheme.colorScheme.primary
                )
                MetricCard(
                    modifier = Modifier.weight(1f),
                    title = "Avg Latency",
                    value = "${systemMetrics.averageLatencyMs}ms",
                    icon = Icons.Default.Speed,
                    tint = MaterialTheme.colorScheme.tertiary
                )
                MetricCard(
                    modifier = Modifier.weight(1f),
                    title = "Est. Cost",
                    value = "$${String.format("%.4f", systemMetrics.totalCostUSD)}",
                    icon = Icons.Default.AttachMoney,
                    tint = MaterialTheme.colorScheme.secondary
                )
            }
        }

        // TREE & WEB HYBRID ECOSYSTEM GRAPH CONNECTIONS
        item {
            Text(
                text = "ECOSYSTEM HYBRID TOPOLOGY & NODE WEB",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.sp
            )
            Spacer(modifier = Modifier.height(8.dp))

            EdithHudCard(
                borderColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.4f),
                cornerRadius = 16.dp
            ) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.AccountTree,
                                contentDescription = "Ecosystem Tree",
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Interconnected Capability Graph",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Surface(
                            color = MaterialTheme.colorScheme.primaryContainer,
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text(
                                text = "10 Connected Nodes",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary,
                                fontSize = 10.sp,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Interactive tree and web hybrid map connecting all OS subsystems. Tap any node to open page.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontSize = 11.sp
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Root Central Node
                    Box(
                        modifier = Modifier.fillMaxWidth(),
                        contentAlignment = Alignment.Center
                    ) {
                        TreeNodeBadge(
                            title = "EDITH Core OS",
                            subtext = "Central Intelligence Engine",
                            icon = Icons.Default.Memory,
                            accent = MaterialTheme.colorScheme.primary,
                            isRoot = true,
                            onClick = { onNavigateToScreen(EdithNavigationScreen.HOME) }
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // Web tree level connections line
                    val primaryColor = MaterialTheme.colorScheme.primary
                    val outlineColor = MaterialTheme.colorScheme.outline
                    Canvas(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(24.dp)
                    ) {
                        val width = size.width
                        val height = size.height
                        val centerX = width / 2f

                        // Root down vertical line
                        drawLine(
                            color = primaryColor,
                            start = Offset(centerX, 0f),
                            end = Offset(centerX, height / 2f),
                            strokeWidth = 3f
                        )
                        // Horizontal web bridge line
                        drawLine(
                            color = outlineColor,
                            start = Offset(width * 0.1f, height / 2f),
                            end = Offset(width * 0.9f, height / 2f),
                            strokeWidth = 2f,
                            pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 10f), 0f)
                        )
                        // Vertical drops to sub-nodes
                        val xPositions = listOf(width * 0.15f, width * 0.38f, width * 0.62f, width * 0.85f)
                        xPositions.forEach { x ->
                            drawLine(
                                color = primaryColor,
                                start = Offset(x, height / 2f),
                                end = Offset(x, height),
                                strokeWidth = 2f
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    // Sub-clusters level 1
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            TreeNodeBadge(
                                modifier = Modifier.weight(1f),
                                title = "Agent Chat",
                                subtext = "LLM Dialogue",
                                icon = Icons.Default.Chat,
                                accent = MaterialTheme.colorScheme.primary,
                                onClick = { onNavigateToScreen(EdithNavigationScreen.CHAT) }
                            )
                            TreeNodeBadge(
                                modifier = Modifier.weight(1f),
                                title = "Models Router",
                                subtext = "Multi-Model",
                                icon = Icons.Default.Psychology,
                                accent = MaterialTheme.colorScheme.secondary,
                                onClick = { onNavigateToScreen(EdithNavigationScreen.MODELS) }
                            )
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            TreeNodeBadge(
                                modifier = Modifier.weight(1f),
                                title = "Capabilities",
                                subtext = "Modular Sandbox",
                                icon = Icons.Default.Extension,
                                accent = MaterialTheme.colorScheme.tertiary,
                                onClick = { onNavigateToScreen(EdithNavigationScreen.CAPABILITIES) }
                            )
                            TreeNodeBadge(
                                modifier = Modifier.weight(1f),
                                title = "Skills Engine",
                                subtext = "Multi-step Workflows",
                                icon = Icons.Default.AutoFixHigh,
                                accent = MaterialTheme.colorScheme.primary,
                                onClick = { onNavigateToScreen(EdithNavigationScreen.SKILLS) }
                            )
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            TreeNodeBadge(
                                modifier = Modifier.weight(1f),
                                title = "Goal Planner",
                                subtext = "Autonomous Plan",
                                icon = Icons.Default.AccountTree,
                                accent = MaterialTheme.colorScheme.secondary,
                                onClick = { onNavigateToScreen(EdithNavigationScreen.PLANNER) }
                            )
                            TreeNodeBadge(
                                modifier = Modifier.weight(1f),
                                title = "Memory Nodes",
                                subtext = "Knowledge Graph",
                                icon = Icons.Default.BubbleChart,
                                accent = MaterialTheme.colorScheme.tertiary,
                                onClick = { onNavigateToScreen(EdithNavigationScreen.MEMORY) }
                            )
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            TreeNodeBadge(
                                modifier = Modifier.weight(1f),
                                title = "Repository",
                                subtext = "Code & Context",
                                icon = Icons.Default.Folder,
                                accent = MaterialTheme.colorScheme.primary,
                                onClick = { onNavigateToScreen(EdithNavigationScreen.REPOSITORY) }
                            )
                            TreeNodeBadge(
                                modifier = Modifier.weight(1f),
                                title = "Execution Logs",
                                subtext = "Trace Engine",
                                icon = Icons.Default.Terminal,
                                accent = MaterialTheme.colorScheme.secondary,
                                onClick = { onNavigateToScreen(EdithNavigationScreen.EXECUTION) }
                            )
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            TreeNodeBadge(
                                modifier = Modifier.weight(1f),
                                title = "Permission Vault",
                                subtext = "Security Isolator",
                                icon = Icons.Default.Security,
                                accent = MaterialTheme.colorScheme.error,
                                onClick = { onNavigateToScreen(EdithNavigationScreen.SETTINGS) }
                            )
                            TreeNodeBadge(
                                modifier = Modifier.weight(1f),
                                title = "DataStore Settings",
                                subtext = "Secure API Keys",
                                icon = Icons.Default.Settings,
                                accent = MaterialTheme.colorScheme.primary,
                                onClick = { onNavigateToScreen(EdithNavigationScreen.SETTINGS) }
                            )
                        }
                    }
                }
            }
        }

        // Active Goal Plan Status
        item {
            EdithHudCard(
                borderColor = if (activePlan != null) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "ACTIVE GOAL PLANNER",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            fontWeight = FontWeight.Bold,
                            fontSize = 10.sp,
                            letterSpacing = 0.5.sp
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = activePlan?.goalTitle ?: "No Active Goal Plan",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                    Button(
                        onClick = { onNavigateToScreen(EdithNavigationScreen.PLANNER) },
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                        modifier = Modifier.border(1.dp, MaterialTheme.colorScheme.primary, RoundedCornerShape(10.dp))
                    ) {
                        Text(
                            text = if (activePlan != null) "View Plan" else "Create Plan",
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 12.sp
                        )
                    }
                }
                if (activePlan != null) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Status: ${activePlan.status} • Est. Tokens: ${activePlan.estimatedTokens} • Est. Cost: $${String.format("%.5f", activePlan.estimatedCostUSD)}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }

        // System Logs Stream Preview
        item {
            Text(
                text = "RECENT EXECUTION ACTIVITY",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.sp
            )
            Spacer(modifier = Modifier.height(8.dp))
        }

        items(latestLogs.take(4)) { log ->
            EdithHudCard(
                modifier = Modifier.fillMaxWidth(),
                cornerRadius = 12.dp
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(8.dp)
                            .clip(CircleShape)
                            .background(
                                when (log.level.name) {
                                    "ERROR" -> MaterialTheme.colorScheme.error
                                    "RESULT" -> MaterialTheme.colorScheme.tertiary
                                    "REASONING" -> MaterialTheme.colorScheme.primary
                                    else -> MaterialTheme.colorScheme.secondary
                                }
                            )
                    )
                    Column {
                        Text(
                            text = "[${log.level}] ${log.title}",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            text = log.message,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 2
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun MetricCard(
    modifier: Modifier = Modifier,
    title: String,
    value: String,
    icon: ImageVector,
    tint: Color
) {
    EdithHudCard(
        modifier = modifier,
        borderColor = MaterialTheme.colorScheme.outline,
        cornerRadius = 12.dp
    ) {
        Column(horizontalAlignment = Alignment.Start) {
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(tint.copy(alpha = 0.15f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(imageVector = icon, contentDescription = title, tint = tint, modifier = Modifier.size(18.dp))
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(text = value, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onSurface, fontWeight = FontWeight.Bold)
            Text(text = title, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 11.sp)
        }
    }
}

@Composable
fun TreeNodeBadge(
    modifier: Modifier = Modifier,
    title: String,
    subtext: String,
    icon: ImageVector,
    accent: Color,
    isRoot: Boolean = false,
    onClick: () -> Unit
) {
    Surface(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .border(
                width = if (isRoot) 2.dp else 1.dp,
                color = if (isRoot) accent else MaterialTheme.colorScheme.outline,
                shape = RoundedCornerShape(12.dp)
            )
            .clickable { onClick() },
        color = if (isRoot) accent.copy(alpha = 0.1f) else MaterialTheme.colorScheme.surface
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(if (isRoot) 36.dp else 30.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(accent.copy(alpha = 0.18f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = accent,
                    modifier = Modifier.size(if (isRoot) 20.dp else 16.dp)
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.Bold,
                    fontSize = if (isRoot) 13.sp else 11.sp
                )
                Text(
                    text = subtext,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSize = 10.sp,
                    maxLines = 1
                )
            }
            Icon(
                imageVector = Icons.Default.ChevronRight,
                contentDescription = "Navigate",
                tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f),
                modifier = Modifier.size(14.dp)
            )
        }
    }
}




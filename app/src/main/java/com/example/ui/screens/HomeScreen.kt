package com.example.ui.screens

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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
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
import com.example.ui.theme.*

@Composable
fun HomeScreen(
    systemMetrics: EdithSystemMetrics,
    activePlan: GoalPlan?,
    latestLogs: List<ExecutionLog>,
    onNavigateToChat: () -> Unit,
    onNavigateToPlanner: () -> Unit,
    onNavigateToSkills: () -> Unit,
    onNavigateToRepo: () -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(CyberObsidian)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Hero HUD Banner
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
                    .border(1.dp, ElectricCyan.copy(alpha = 0.5f), RoundedCornerShape(16.dp)),
                shape = RoundedCornerShape(16.dp)
            ) {
                Box(modifier = Modifier.fillMaxSize()) {
                    Image(
                        painter = painterResource(id = R.drawable.img_edith_hud_1784907888127),
                        contentDescription = "EDITH AI OS HUD",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(
                                        Color.Transparent,
                                        CyberObsidian.copy(alpha = 0.85f)
                                    )
                                )
                            )
                    )
                    Column(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(16.dp)
                    ) {
                        Surface(
                            color = ElectricCyan.copy(alpha = 0.2f),
                            shape = RoundedCornerShape(20.dp),
                            modifier = Modifier.border(1.dp, ElectricCyan, RoundedCornerShape(20.dp))
                        ) {
                            Text(
                                text = "SYSTEM VERSION 3.1 • AGENTIC OS CORE",
                                style = MaterialTheme.typography.labelSmall,
                                color = ElectricCyan,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                fontSize = 10.sp
                            )
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "EDITH AI OPERATING SYSTEM",
                            style = MaterialTheme.typography.titleLarge,
                            color = CyberTextPrimary,
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp
                        )
                        Text(
                            text = "Autonomous reasoning, multi-model router, and capability sandbox.",
                            style = MaterialTheme.typography.bodySmall,
                            color = CyberTextSecondary
                        )
                    }
                }
            }
        }

        // Metrics Grid
        item {
            Text(
                text = "REALTIME OS TELEMETRY",
                style = MaterialTheme.typography.labelMedium,
                color = ElectricCyan,
                letterSpacing = 1.sp
            )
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
                    tint = ElectricCyan
                )
                MetricCard(
                    modifier = Modifier.weight(1f),
                    title = "Avg Latency",
                    value = "${systemMetrics.averageLatencyMs}ms",
                    icon = Icons.Default.Speed,
                    tint = MatrixGreen
                )
                MetricCard(
                    modifier = Modifier.weight(1f),
                    title = "Est. Cost",
                    value = "$${String.format("%.4f", systemMetrics.totalCostUSD)}",
                    icon = Icons.Default.AttachMoney,
                    tint = NeonViolet
                )
            }
        }

        // Quick Actions Launcher
        item {
            Text(
                text = "QUICK MODULE LAUNCHER",
                style = MaterialTheme.typography.labelMedium,
                color = ElectricCyan,
                letterSpacing = 1.sp
            )
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                QuickLauncherButton(
                    modifier = Modifier.weight(1f),
                    title = "Agent Chat",
                    icon = Icons.Default.Chat,
                    accent = ElectricCyan,
                    onClick = onNavigateToChat
                )
                QuickLauncherButton(
                    modifier = Modifier.weight(1f),
                    title = "Goal Planner",
                    icon = Icons.Default.AccountTree,
                    accent = NeonViolet,
                    onClick = onNavigateToPlanner
                )
                QuickLauncherButton(
                    modifier = Modifier.weight(1f),
                    title = "Skills",
                    icon = Icons.Default.Psychology,
                    accent = MatrixGreen,
                    onClick = onNavigateToSkills
                )
                QuickLauncherButton(
                    modifier = Modifier.weight(1f),
                    title = "Repo Audit",
                    icon = Icons.Default.Folder,
                    accent = CyberAmber,
                    onClick = onNavigateToRepo
                )
            }
        }

        // Active Goal Plan Status
        item {
            EdithHudCard(
                borderColor = if (activePlan != null) ElectricCyan else CyberBorder
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "ACTIVE GOAL PLANNER",
                            style = MaterialTheme.typography.labelSmall,
                            color = CyberTextSecondary
                        )
                        Text(
                            text = activePlan?.goalTitle ?: "No Active Goal Plan",
                            style = MaterialTheme.typography.titleMedium,
                            color = CyberTextPrimary,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                    Button(
                        onClick = onNavigateToPlanner,
                        colors = ButtonDefaults.buttonColors(containerColor = CyberSurface),
                        modifier = Modifier.border(1.dp, ElectricCyan, RoundedCornerShape(8.dp))
                    ) {
                        Text(if (activePlan != null) "View Plan" else "Create Plan", color = ElectricCyan, fontSize = 12.sp)
                    }
                }
                if (activePlan != null) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Status: ${activePlan.status} • Est. Tokens: ${activePlan.estimatedTokens} • Est. Cost: $${String.format("%.5f", activePlan.estimatedCostUSD)}",
                        style = MaterialTheme.typography.bodySmall,
                        color = ElectricCyan
                    )
                }
            }
        }

        // System Logs Stream Preview
        item {
            Text(
                text = "EXECUTION LOGS PREVIEW",
                style = MaterialTheme.typography.labelMedium,
                color = ElectricCyan,
                letterSpacing = 1.sp
            )
            Spacer(modifier = Modifier.height(8.dp))
        }

        items(latestLogs.take(4)) { log ->
            EdithHudCard(
                modifier = Modifier.fillMaxWidth(),
                cornerRadius = 8.dp
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(8.dp)
                            .clip(CircleShape)
                            .background(
                                when (log.level.name) {
                                    "ERROR" -> CyberRed
                                    "RESULT" -> MatrixGreen
                                    "REASONING" -> ElectricCyan
                                    else -> NeonViolet
                                }
                            )
                    )
                    Column {
                        Text(
                            text = "[${log.level}] ${log.title}",
                            style = MaterialTheme.typography.labelMedium,
                            color = CyberTextPrimary
                        )
                        Text(
                            text = log.message,
                            style = MaterialTheme.typography.bodySmall,
                            color = CyberTextSecondary,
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
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    tint: Color
) {
    EdithHudCard(
        modifier = modifier,
        borderColor = tint.copy(alpha = 0.3f),
        cornerRadius = 10.dp
    ) {
        Column(horizontalAlignment = Alignment.Start) {
            Icon(imageVector = icon, contentDescription = title, tint = tint, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.height(6.dp))
            Text(text = value, style = MaterialTheme.typography.titleMedium, color = CyberTextPrimary, fontWeight = FontWeight.Bold)
            Text(text = title, style = MaterialTheme.typography.labelSmall, color = CyberTextSecondary, fontSize = 10.sp)
        }
    }
}

@Composable
fun QuickLauncherButton(
    modifier: Modifier = Modifier,
    title: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    accent: Color,
    onClick: () -> Unit
) {
    Surface(
        modifier = modifier
            .clip(RoundedCornerShape(10.dp))
            .border(1.dp, accent.copy(alpha = 0.4f), RoundedCornerShape(10.dp))
            .clickable { onClick() },
        color = CyberCard
    ) {
        Column(
            modifier = Modifier.padding(10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(imageVector = icon, contentDescription = title, tint = accent, modifier = Modifier.size(20.dp))
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = title, style = MaterialTheme.typography.labelSmall, color = CyberTextPrimary, fontSize = 10.sp)
        }
    }
}

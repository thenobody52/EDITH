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
            .background(SlateDarkBackground)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Hero Banner
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(170.dp)
                    .border(1.dp, SlateBorder, RoundedCornerShape(16.dp)),
                shape = RoundedCornerShape(16.dp)
            ) {
                Box(modifier = Modifier.fillMaxSize()) {
                    Image(
                        painter = painterResource(id = R.drawable.img_edith_hud_1784907888127),
                        contentDescription = "EDITH AI Assistant",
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
                                        SlateDarkBackground.copy(alpha = 0.90f)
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
                            color = AccentBlue.copy(alpha = 0.2f),
                            shape = RoundedCornerShape(20.dp),
                            modifier = Modifier.border(1.dp, AccentBlue.copy(alpha = 0.5f), RoundedCornerShape(20.dp))
                        ) {
                            Text(
                                text = "FRAZIYM TECH & AI • FOUNDER & CTO: AKIK FARAJI",
                                style = MaterialTheme.typography.labelSmall,
                                color = AccentBlue,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                fontSize = 10.sp
                            )
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "EDITH AI Assistant OS",
                            style = MaterialTheme.typography.titleLarge,
                            color = TextPrimary,
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp
                        )
                        Text(
                            text = "Autonomous reasoning, live Gemini API bridge, and agentic workflows.",
                            style = MaterialTheme.typography.bodySmall,
                            color = TextSecondary
                        )
                    }
                }
            }
        }

        // Metrics Grid
        item {
            Text(
                text = "System Telemetry",
                style = MaterialTheme.typography.titleSmall,
                color = TextPrimary,
                fontWeight = FontWeight.Bold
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
                    tint = AccentBlue
                )
                MetricCard(
                    modifier = Modifier.weight(1f),
                    title = "Avg Latency",
                    value = "${systemMetrics.averageLatencyMs}ms",
                    icon = Icons.Default.Speed,
                    tint = StatusSuccess
                )
                MetricCard(
                    modifier = Modifier.weight(1f),
                    title = "Est. Cost",
                    value = "$${String.format("%.4f", systemMetrics.totalCostUSD)}",
                    icon = Icons.Default.AttachMoney,
                    tint = AccentIndigo
                )
            }
        }

        // Quick Actions Launcher
        item {
            Text(
                text = "Quick Actions",
                style = MaterialTheme.typography.titleSmall,
                color = TextPrimary,
                fontWeight = FontWeight.Bold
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
                    accent = AccentBlue,
                    onClick = onNavigateToChat
                )
                QuickLauncherButton(
                    modifier = Modifier.weight(1f),
                    title = "Goal Planner",
                    icon = Icons.Default.AccountTree,
                    accent = AccentIndigo,
                    onClick = onNavigateToPlanner
                )
                QuickLauncherButton(
                    modifier = Modifier.weight(1f),
                    title = "Skills",
                    icon = Icons.Default.Psychology,
                    accent = StatusSuccess,
                    onClick = onNavigateToSkills
                )
                QuickLauncherButton(
                    modifier = Modifier.weight(1f),
                    title = "Repo Audit",
                    icon = Icons.Default.Folder,
                    accent = StatusWarning,
                    onClick = onNavigateToRepo
                )
            }
        }

        // Active Goal Plan Status
        item {
            EdithHudCard(
                borderColor = if (activePlan != null) AccentBlue.copy(alpha = 0.5f) else SlateBorder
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
                            color = TextMuted,
                            fontWeight = FontWeight.Bold,
                            fontSize = 10.sp
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = activePlan?.goalTitle ?: "No Active Goal Plan",
                            style = MaterialTheme.typography.titleMedium,
                            color = TextPrimary,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                    Button(
                        onClick = onNavigateToPlanner,
                        colors = ButtonDefaults.buttonColors(containerColor = SlateSurface),
                        modifier = Modifier.border(1.dp, AccentBlue, RoundedCornerShape(8.dp))
                    ) {
                        Text(
                            text = if (activePlan != null) "View Plan" else "Create Plan",
                            color = AccentBlue,
                            fontWeight = FontWeight.Medium,
                            fontSize = 12.sp
                        )
                    }
                }
                if (activePlan != null) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Status: ${activePlan.status} • Est. Tokens: ${activePlan.estimatedTokens} • Est. Cost: $${String.format("%.5f", activePlan.estimatedCostUSD)}",
                        style = MaterialTheme.typography.bodySmall,
                        color = AccentBlue
                    )
                }
            }
        }

        // System Logs Stream Preview
        item {
            Text(
                text = "Recent Execution Activity",
                style = MaterialTheme.typography.titleSmall,
                color = TextPrimary,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))
        }

        items(latestLogs.take(4)) { log ->
            EdithHudCard(
                modifier = Modifier.fillMaxWidth(),
                cornerRadius = 10.dp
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
                                    "ERROR" -> StatusError
                                    "RESULT" -> StatusSuccess
                                    "REASONING" -> AccentBlue
                                    else -> AccentIndigo
                                }
                            )
                    )
                    Column {
                        Text(
                            text = "[${log.level}] ${log.title}",
                            style = MaterialTheme.typography.labelMedium,
                            color = TextPrimary,
                            fontWeight = FontWeight.Medium
                        )
                        Text(
                            text = log.message,
                            style = MaterialTheme.typography.bodySmall,
                            color = TextSecondary,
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
        borderColor = SlateBorder,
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
            Text(text = value, style = MaterialTheme.typography.titleMedium, color = TextPrimary, fontWeight = FontWeight.Bold)
            Text(text = title, style = MaterialTheme.typography.labelSmall, color = TextSecondary, fontSize = 11.sp)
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
            .clip(RoundedCornerShape(12.dp))
            .border(1.dp, SlateBorder, RoundedCornerShape(12.dp))
            .clickable { onClick() },
        color = SlateCard
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(accent.copy(alpha = 0.15f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(imageVector = icon, contentDescription = title, tint = accent, modifier = Modifier.size(20.dp))
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(text = title, style = MaterialTheme.typography.labelSmall, color = TextPrimary, fontWeight = FontWeight.Medium, fontSize = 11.sp)
        }
    }
}


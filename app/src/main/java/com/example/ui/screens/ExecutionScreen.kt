package com.example.ui.screens

import androidx.compose.foundation.background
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.ExecutionLog
import com.example.data.model.LogLevel
import com.example.ui.components.EdithHudCard
import com.example.ui.theme.*

@Composable
fun ExecutionScreen(
    logs: List<ExecutionLog>,
    onClearLogs: () -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(CyberObsidian)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            EdithHudCard(borderColor = ElectricCyan) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "TRANSPARENT ACTION RECEIPTS & LOGS",
                            style = MaterialTheme.typography.titleMedium,
                            color = CyberTextPrimary,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Audits every reasoning step, capability call, permission check, and token usage.",
                            style = MaterialTheme.typography.bodySmall,
                            color = CyberTextSecondary
                        )
                    }
                    Button(
                        onClick = onClearLogs,
                        colors = ButtonDefaults.buttonColors(containerColor = CyberSurface),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Icon(imageVector = Icons.Default.DeleteSweep, contentDescription = null, tint = CyberRed)
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("CLEAR", color = CyberRed, fontSize = 11.sp)
                    }
                }
            }
        }

        item {
            Text(
                text = "EXECUTION LOG STREAM (${logs.size})",
                style = MaterialTheme.typography.labelMedium,
                color = ElectricCyan,
                letterSpacing = 1.sp
            )
        }

        items(logs) { log ->
            EdithHudCard(cornerRadius = 8.dp) {
                Row(
                    verticalAlignment = Alignment.Top,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(10.dp)
                            .clip(CircleShape)
                            .background(
                                when (log.level) {
                                    LogLevel.ERROR -> CyberRed
                                    LogLevel.RESULT -> MatrixGreen
                                    LogLevel.REASONING -> ElectricCyan
                                    LogLevel.CAPABILITY_CALL -> NeonViolet
                                    else -> CyberAmber
                                }
                            )
                    )
                    Column(modifier = Modifier.weight(1f)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "[${log.level}] ${log.title}",
                                style = MaterialTheme.typography.titleSmall,
                                color = CyberTextPrimary,
                                fontWeight = FontWeight.Bold
                            )
                            if (log.tokenUsage > 0) {
                                Text(
                                    text = "${log.tokenUsage} tokens",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = ElectricCyan,
                                    fontSize = 10.sp
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = log.message,
                            style = MaterialTheme.typography.bodySmall,
                            color = CyberTextSecondary
                        )
                        if (log.durationMs > 0) {
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Duration: ${log.durationMs}ms",
                                style = MaterialTheme.typography.labelSmall,
                                color = MatrixGreen,
                                fontSize = 9.sp
                            )
                        }
                    }
                }
            }
        }
    }
}

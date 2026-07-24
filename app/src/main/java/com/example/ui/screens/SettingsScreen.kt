package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.EdithHudCard
import com.example.ui.theme.*

@Composable
fun SettingsScreen() {
    var devModeEnabled by remember { mutableStateOf(true) }
    var autoSyncMemory by remember { mutableStateOf(true) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(CyberObsidian)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            EdithHudCard(borderColor = ElectricCyan) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Settings,
                        contentDescription = "Settings",
                        tint = ElectricCyan,
                        modifier = Modifier.size(28.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = "SYSTEM SETTINGS & DEVELOPER CONSOLE",
                            style = MaterialTheme.typography.titleMedium,
                            color = CyberTextPrimary,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Configure system preferences, API credentials, and developer options.",
                            style = MaterialTheme.typography.bodySmall,
                            color = CyberTextSecondary
                        )
                    }
                }
            }
        }

        item {
            EdithHudCard {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Developer Console Mode",
                            style = MaterialTheme.typography.titleSmall,
                            color = CyberTextPrimary,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Enables raw prompt debugging, token usage diagnostics, and RPC execution trace.",
                            style = MaterialTheme.typography.bodySmall,
                            color = CyberTextSecondary
                        )
                    }
                    Switch(
                        checked = devModeEnabled,
                        onCheckedChange = { devModeEnabled = it },
                        colors = SwitchDefaults.colors(checkedTrackColor = ElectricCyan)
                    )
                }
            }
        }

        item {
            EdithHudCard {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Automatic Memory Indexing",
                            style = MaterialTheme.typography.titleSmall,
                            color = CyberTextPrimary,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Automatically indexes conversation summaries into Knowledge Graph nodes.",
                            style = MaterialTheme.typography.bodySmall,
                            color = CyberTextSecondary
                        )
                    }
                    Switch(
                        checked = autoSyncMemory,
                        onCheckedChange = { autoSyncMemory = it },
                        colors = SwitchDefaults.colors(checkedTrackColor = MatrixGreen)
                    )
                }
            }
        }

        item {
            EdithHudCard(borderColor = NeonViolet) {
                Text(
                    text = "API KEYS & SECRET MANAGEMENT",
                    style = MaterialTheme.typography.labelMedium,
                    color = NeonViolet
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "API keys are injected via BuildConfig or securely retrieved at runtime. To set or modify your Gemini API key, configure GEMINI_API_KEY in the AI Studio Secrets panel.",
                    style = MaterialTheme.typography.bodySmall,
                    color = CyberTextSecondary
                )
            }
        }
    }
}

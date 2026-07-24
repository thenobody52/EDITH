package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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
import com.example.core.context.ContextEngine
import com.example.ui.components.EdithHudCard
import com.example.ui.theme.*

@Composable
fun RepositoryScreen(
    contextEngine: ContextEngine
) {
    val summary = remember { contextEngine.generateRepositorySummary() }
    val tokenBudgetStr = remember { contextEngine.calculateTokenBudget("Build new feature", summary) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(CyberObsidian)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            EdithHudCard(borderColor = CyberAmber) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Folder,
                        contentDescription = "Repo",
                        tint = CyberAmber,
                        modifier = Modifier.size(28.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = "REPOSITORY EXPLORER & CONTEXT INDEX",
                            style = MaterialTheme.typography.titleMedium,
                            color = CyberTextPrimary,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "GitNexus symbol index, architecture summaries, and token budget calculator.",
                            style = MaterialTheme.typography.bodySmall,
                            color = CyberTextSecondary
                        )
                    }
                }
            }
        }

        item {
            EdithHudCard {
                Text(
                    text = "TOKEN BUDGET & CONTEXT CAPACITY",
                    style = MaterialTheme.typography.labelMedium,
                    color = CyberAmber
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = tokenBudgetStr,
                    style = MaterialTheme.typography.titleSmall,
                    color = ElectricCyan,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Indexed Files: ${summary.totalFiles} • Estimated Indexed Tokens: ${summary.estimatedTotalTokens}",
                    style = MaterialTheme.typography.bodySmall,
                    color = CyberTextSecondary
                )
            }
        }

        item {
            Text(
                text = "INDEXED SYMBOLS GRAPH (${summary.symbols.size})",
                style = MaterialTheme.typography.labelMedium,
                color = ElectricCyan,
                letterSpacing = 1.sp
            )
        }

        items(summary.symbols) { sym ->
            EdithHudCard(cornerRadius = 8.dp) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = sym.symbolName,
                            style = MaterialTheme.typography.titleSmall,
                            color = CyberTextPrimary,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = sym.filePath,
                            style = MaterialTheme.typography.bodySmall,
                            color = CyberTextSecondary
                        )
                    }
                    Surface(
                        color = ElectricCyan.copy(alpha = 0.2f),
                        shape = RoundedCornerShape(4.dp)
                    ) {
                        Text(
                            text = sym.kind,
                            style = MaterialTheme.typography.labelSmall,
                            color = ElectricCyan,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                            fontSize = 9.sp
                        )
                    }
                }
            }
        }
    }
}

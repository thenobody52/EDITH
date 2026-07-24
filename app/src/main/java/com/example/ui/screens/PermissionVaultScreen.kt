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
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.PermissionRule
import com.example.data.model.RiskLevel
import com.example.ui.components.EdithHudCard
import com.example.ui.theme.*

@Composable
fun PermissionVaultScreen(
    permissionRules: List<PermissionRule>,
    onToggleApprovalPolicy: (capabilityId: String, requiresApproval: Boolean) -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(CyberObsidian)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            EdithHudCard(borderColor = NeonViolet) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Security,
                        contentDescription = "Vault",
                        tint = NeonViolet,
                        modifier = Modifier.size(28.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = "SECURITY & PERMISSION VAULT",
                            style = MaterialTheme.typography.titleMedium,
                            color = CyberTextPrimary,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Action approval rules, execution isolation policies, and sandbox security controls.",
                            style = MaterialTheme.typography.bodySmall,
                            color = CyberTextSecondary
                        )
                    }
                }
            }
        }

        item {
            Text(
                text = "CAPABILITY APPROVAL POLICIES (${permissionRules.size})",
                style = MaterialTheme.typography.labelMedium,
                color = ElectricCyan,
                letterSpacing = 1.sp
            )
        }

        items(permissionRules) { rule ->
            EdithHudCard(
                borderColor = when (rule.riskLevel) {
                    RiskLevel.HIGH, RiskLevel.CRITICAL -> CyberRed
                    RiskLevel.MEDIUM -> CyberAmber
                    else -> MatrixGreen
                }.copy(alpha = 0.5f),
                cornerRadius = 10.dp
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = rule.capabilityName,
                                style = MaterialTheme.typography.titleSmall,
                                color = CyberTextPrimary,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Surface(
                                color = when (rule.riskLevel) {
                                    RiskLevel.HIGH, RiskLevel.CRITICAL -> CyberRed.copy(alpha = 0.2f)
                                    RiskLevel.MEDIUM -> CyberAmber.copy(alpha = 0.2f)
                                    else -> MatrixGreen.copy(alpha = 0.2f)
                                },
                                shape = RoundedCornerShape(4.dp)
                            ) {
                                Text(
                                    text = "${rule.riskLevel} RISK",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = CyberTextPrimary,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                                    fontSize = 8.sp
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = if (rule.requiresExplicitApproval) "Requires explicit user confirmation before execution." else "Auto-approved within safe sandbox.",
                            style = MaterialTheme.typography.bodySmall,
                            color = CyberTextSecondary
                        )
                    }

                    Switch(
                        checked = rule.requiresExplicitApproval,
                        onCheckedChange = { requiresApproval -> onToggleApprovalPolicy(rule.capabilityId, requiresApproval) },
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = CyberObsidian,
                            checkedTrackColor = NeonViolet,
                            uncheckedThumbColor = CyberTextSecondary,
                            uncheckedTrackColor = CyberSurface
                        )
                    )
                }
            }
        }
    }
}

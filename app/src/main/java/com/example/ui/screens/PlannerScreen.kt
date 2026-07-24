package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.GoalPlan
import com.example.data.model.PlanStatus
import com.example.data.model.SubtaskItem
import com.example.ui.components.EdithHudCard
import com.example.ui.theme.*
import org.json.JSONArray

@Composable
fun PlannerScreen(
    currentPlan: GoalPlan?,
    isExecuting: Boolean,
    onCreatePlan: (title: String, description: String) -> Unit,
    onExecutePlan: (GoalPlan) -> Unit
) {
    var titleInput by remember { mutableStateOf("") }
    var descriptionInput by remember { mutableStateOf("") }

    val parsedSubtasks = remember(currentPlan) {
        if (currentPlan == null) emptyList()
        else {
            try {
                val array = JSONArray(currentPlan.subtasksJson)
                val list = mutableListOf<SubtaskItem>()
                for (i in 0 until array.length()) {
                    val obj = array.getJSONObject(i)
                    list.add(
                        SubtaskItem(
                            id = obj.getString("id"),
                            order = obj.getInt("order"),
                            title = obj.getString("title"),
                            description = obj.getString("description"),
                            requiredCapabilityId = obj.getString("requiredCapabilityId"),
                            riskLevel = obj.optString("riskLevel", "LOW"),
                            isApproved = obj.optBoolean("isApproved", false),
                            isCompleted = obj.optBoolean("isCompleted", false),
                            resultLog = obj.optString("resultLog", "")
                        )
                    )
                }
                list
            } catch (e: Exception) {
                emptyList()
            }
        }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(CyberObsidian)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Planner Header
        item {
            EdithHudCard(
                borderColor = ElectricCyan
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.AccountTree,
                        contentDescription = "Planner",
                        tint = ElectricCyan,
                        modifier = Modifier.size(28.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = "GOAL DECOMPOSITION ENGINE",
                            style = MaterialTheme.typography.titleMedium,
                            color = CyberTextPrimary,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Deconstructs high-level objectives into executable subtasks with risk ratings & token budgets.",
                            style = MaterialTheme.typography.bodySmall,
                            color = CyberTextSecondary
                        )
                    }
                }
            }
        }

        // New Goal Input
        item {
            EdithHudCard {
                Text(
                    text = "CONFIGURE NEW AUTONOMOUS GOAL",
                    style = MaterialTheme.typography.labelMedium,
                    color = ElectricCyan
                )
                Spacer(modifier = Modifier.height(10.dp))
                OutlinedTextField(
                    value = titleInput,
                    onValueChange = { titleInput = it },
                    label = { Text("Goal Title (e.g. Build SQLite Cache Layer)") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("goal_title_input"),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = CyberSurface,
                        unfocusedContainerColor = CyberSurface,
                        focusedBorderColor = ElectricCyan,
                        unfocusedBorderColor = CyberBorder,
                        focusedTextColor = CyberTextPrimary,
                        unfocusedTextColor = CyberTextPrimary
                    )
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = descriptionInput,
                    onValueChange = { descriptionInput = it },
                    label = { Text("Detailed Instructions / Context") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("goal_desc_input"),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = CyberSurface,
                        unfocusedContainerColor = CyberSurface,
                        focusedBorderColor = ElectricCyan,
                        unfocusedBorderColor = CyberBorder,
                        focusedTextColor = CyberTextPrimary,
                        unfocusedTextColor = CyberTextPrimary
                    )
                )
                Spacer(modifier = Modifier.height(12.dp))
                Button(
                    onClick = {
                        if (titleInput.isNotBlank()) {
                            onCreatePlan(titleInput, descriptionInput)
                            titleInput = ""
                            descriptionInput = ""
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("generate_plan_button"),
                    colors = ButtonDefaults.buttonColors(containerColor = ElectricCyan)
                ) {
                    Icon(imageVector = Icons.Default.AutoAwesome, contentDescription = null, tint = CyberObsidian)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("DECONSTRUCT GOAL INTO PLAN", color = CyberObsidian, fontWeight = FontWeight.Bold)
                }
            }
        }

        // Current Goal Plan Display
        if (currentPlan != null) {
            item {
                EdithHudCard(
                    borderColor = NeonViolet
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = "CURRENT PLAN: ${currentPlan.goalTitle}",
                                style = MaterialTheme.typography.titleMedium,
                                color = CyberTextPrimary,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "Complexity: ${currentPlan.complexityRating} • Est. Tokens: ${currentPlan.estimatedTokens} • Est Cost: $${String.format("%.5f", currentPlan.estimatedCostUSD)}",
                                style = MaterialTheme.typography.labelSmall,
                                color = ElectricCyan
                            )
                        }
                        Surface(
                            color = when (currentPlan.status) {
                                PlanStatus.IN_PROGRESS -> MatrixGreen.copy(alpha = 0.2f)
                                PlanStatus.COMPLETED -> ElectricCyan.copy(alpha = 0.2f)
                                else -> NeonViolet.copy(alpha = 0.2f)
                            },
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.border(1.dp, NeonViolet, RoundedCornerShape(12.dp))
                        ) {
                            Text(
                                text = "${currentPlan.status}",
                                style = MaterialTheme.typography.labelSmall,
                                color = CyberTextPrimary,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))
                    Button(
                        onClick = { onExecutePlan(currentPlan) },
                        enabled = !isExecuting && currentPlan.status != PlanStatus.COMPLETED,
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(containerColor = MatrixGreen)
                    ) {
                        Text(
                            text = if (isExecuting) "EXECUTING PLAN..." else if (currentPlan.status == PlanStatus.COMPLETED) "PLAN EXECUTED" else "APPROVE & EXECUTE GOAL PLAN",
                            color = CyberObsidian,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            item {
                Text(
                    text = "DECOMPOSED SUBTASKS PIPELINE",
                    style = MaterialTheme.typography.labelMedium,
                    color = ElectricCyan,
                    letterSpacing = 1.sp
                )
            }

            items(parsedSubtasks) { subtask ->
                EdithHudCard(
                    cornerRadius = 8.dp
                ) {
                    Row(
                        verticalAlignment = Alignment.Top,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(28.dp)
                                .clip(CircleShape)
                                .background(CyberSurface)
                                .border(1.dp, ElectricCyan, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(text = "${subtask.order}", color = ElectricCyan, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = subtask.title,
                                    style = MaterialTheme.typography.titleSmall,
                                    color = CyberTextPrimary,
                                    fontWeight = FontWeight.SemiBold
                                )
                                Surface(
                                    color = when (subtask.riskLevel) {
                                        "HIGH" -> CyberRed.copy(alpha = 0.2f)
                                        "MEDIUM" -> CyberAmber.copy(alpha = 0.2f)
                                        else -> MatrixGreen.copy(alpha = 0.2f)
                                    },
                                    shape = RoundedCornerShape(8.dp)
                                ) {
                                    Text(
                                        text = "${subtask.riskLevel} RISK",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = CyberTextPrimary,
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                                        fontSize = 9.sp
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = subtask.description,
                                style = MaterialTheme.typography.bodySmall,
                                color = CyberTextSecondary
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = "Required Plugin: ${subtask.requiredCapabilityId}",
                                style = MaterialTheme.typography.labelSmall,
                                color = ElectricCyan,
                                fontSize = 10.sp
                            )
                        }
                    }
                }
            }
        }
    }
}

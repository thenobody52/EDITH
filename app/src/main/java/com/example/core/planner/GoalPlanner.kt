package com.example.core.planner

import com.example.data.model.AiModel
import com.example.data.model.GoalPlan
import com.example.data.model.PlanStatus
import com.example.data.model.SubtaskItem
import org.json.JSONArray
import java.util.UUID

class GoalPlanner {

    fun generatePlanForGoal(
        goalTitle: String,
        goalDescription: String,
        selectedModel: AiModel
    ): GoalPlan {
        val planId = "plan_${UUID.randomUUID().toString().take(8)}"
        val isComplex = goalDescription.length > 80 || goalDescription.contains("build", ignoreCase = true) || goalDescription.contains("system", ignoreCase = true)

        val subtasks = if (isComplex) {
            listOf(
                SubtaskItem(
                    id = "${planId}_sub_1",
                    order = 1,
                    title = "Analyze Requirements & Codebase Context",
                    description = "Extract architecture graph, files, and dependency schema for goal '$goalTitle'.",
                    requiredCapabilityId = "cap_file_system",
                    riskLevel = "LOW"
                ),
                SubtaskItem(
                    id = "${planId}_sub_2",
                    order = 2,
                    title = "Generate Core Models & Business Logic",
                    description = "Construct Room entities, DAOs, and repository layer functions.",
                    requiredCapabilityId = "cap_python",
                    riskLevel = "MEDIUM"
                ),
                SubtaskItem(
                    id = "${planId}_sub_3",
                    order = 3,
                    title = "Build User Interface & Compose Views",
                    description = "Assemble Material 3 Compose screens with responsive HUD layouts.",
                    requiredCapabilityId = "cap_file_system",
                    riskLevel = "LOW"
                ),
                SubtaskItem(
                    id = "${planId}_sub_4",
                    order = 4,
                    title = "Execute Verification & Build Checks",
                    description = "Run sandboxed process compilation and verify execution logs.",
                    requiredCapabilityId = "cap_terminal",
                    riskLevel = "HIGH"
                )
            )
        } else {
            listOf(
                SubtaskItem(
                    id = "${planId}_sub_1",
                    order = 1,
                    title = "Process Query Context",
                    description = "Gather memory nodes and user prompt context for '$goalTitle'.",
                    requiredCapabilityId = "cap_file_system",
                    riskLevel = "LOW"
                ),
                SubtaskItem(
                    id = "${planId}_sub_2",
                    order = 2,
                    title = "Execute Primary Action",
                    description = "Perform synthesis using model ${selectedModel.name}.",
                    requiredCapabilityId = "cap_python",
                    riskLevel = "LOW"
                )
            )
        }

        val jsonArray = JSONArray()
        subtasks.forEach { item ->
            val obj = org.json.JSONObject().apply {
                put("id", item.id)
                put("order", item.order)
                put("title", item.title)
                put("description", item.description)
                put("requiredCapabilityId", item.requiredCapabilityId)
                put("riskLevel", item.riskLevel)
                put("isApproved", item.isApproved)
                put("isCompleted", item.isCompleted)
                put("resultLog", item.resultLog)
            }
            jsonArray.put(obj)
        }

        val estTokens = subtasks.size * 1800
        val estCost = ((estTokens * selectedModel.inputCostPerMillionTokens) + (estTokens * selectedModel.outputCostPerMillionTokens)) / 1_000_000.0

        return GoalPlan(
            id = planId,
            goalTitle = goalTitle,
            goalDescription = goalDescription.ifBlank { "User requested autonomous goal execution." },
            assignedModelId = selectedModel.id,
            estimatedTokens = estTokens,
            estimatedCostUSD = estCost,
            complexityRating = if (isComplex) "HIGH" else "MEDIUM",
            status = PlanStatus.AWAITING_APPROVAL,
            subtasksJson = jsonArray.toString()
        )
    }
}

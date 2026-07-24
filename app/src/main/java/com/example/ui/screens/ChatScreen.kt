package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.AiModel
import com.example.data.viewmodel.ChatMessage
import com.example.ui.components.EdithHudCard
import com.example.ui.theme.*

@Composable
fun ChatScreen(
    messages: List<ChatMessage>,
    selectedModel: AiModel?,
    onSendMessage: (String) -> Unit
) {
    var inputText by remember { mutableStateOf("") }

    val quickPrompts = listOf(
        "Audit repository architecture",
        "Generate a Room database entity",
        "Run Python code analysis",
        "Explain EDITH AI OS capabilities"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CyberObsidian)
    ) {
        // Chat Header Status Pill
        Surface(
            color = CyberSurface,
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, CyberBorder)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(10.dp)
                            .clip(CircleShape)
                            .background(ElectricCyan)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "AGENT COMPANION • ${selectedModel?.name ?: "No Model Selected"}",
                        style = MaterialTheme.typography.labelSmall,
                        color = ElectricCyan
                    )
                }
                Text(
                    text = "${selectedModel?.provider ?: "ONLINE"}",
                    style = MaterialTheme.typography.labelSmall,
                    color = CyberTextSecondary
                )
            }
        }

        // Messages List
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(messages) { msg ->
                val isUser = msg.sender == "USER"
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = if (isUser) Alignment.End else Alignment.Start
                ) {
                    Surface(
                        color = if (isUser) ElectricCyan.copy(alpha = 0.15f) else CyberCard,
                        shape = RoundedCornerShape(
                            topStart = 16.dp,
                            topEnd = 16.dp,
                            bottomStart = if (isUser) 16.dp else 2.dp,
                            bottomEnd = if (isUser) 2.dp else 16.dp
                        ),
                        modifier = Modifier
                            .widthIn(max = 320.dp)
                            .border(
                                1.dp,
                                if (isUser) ElectricCyan.copy(alpha = 0.6f) else CyberBorder,
                                RoundedCornerShape(16.dp)
                            )
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Row(
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = if (isUser) "COMMANDER" else "EDITH OS",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (isUser) ElectricCyan else NeonViolet,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 10.sp
                                )
                                if (!isUser && msg.modelUsed != null) {
                                    Text(
                                        text = msg.modelUsed,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = CyberTextSecondary,
                                        fontSize = 9.sp
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = msg.text,
                                style = MaterialTheme.typography.bodyMedium,
                                color = CyberTextPrimary
                            )
                            if (!isUser && msg.reasoning != null) {
                                Spacer(modifier = Modifier.height(8.dp))
                                Divider(color = CyberBorder)
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = msg.reasoning,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MatrixGreen,
                                    fontSize = 10.sp
                                )
                            }
                        }
                    }
                }
            }
        }

        // Quick Prompt Suggestions
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 4.dp)
        ) {
            item {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    quickPrompts.forEach { prompt ->
                        Surface(
                            color = CyberCard,
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier
                                .border(1.dp, ElectricCyan.copy(alpha = 0.3f), RoundedCornerShape(16.dp))
                                .clickable { onSendMessage(prompt) }
                        ) {
                            Text(
                                text = prompt,
                                style = MaterialTheme.typography.labelSmall,
                                color = CyberTextPrimary,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                fontSize = 11.sp
                            )
                        }
                    }
                }
            }
        }

        // Input Bar
        Surface(
            color = CyberSurface,
            tonalElevation = 8.dp,
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, CyberBorder)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    value = inputText,
                    onValueChange = { inputText = it },
                    placeholder = { Text("Command EDITH AI OS...", color = CyberTextMuted) },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("chat_input_field"),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = CyberCard,
                        unfocusedContainerColor = CyberCard,
                        focusedBorderColor = ElectricCyan,
                        unfocusedBorderColor = CyberBorder,
                        focusedTextColor = CyberTextPrimary,
                        unfocusedTextColor = CyberTextPrimary
                    ),
                    shape = RoundedCornerShape(12.dp)
                )

                IconButton(
                    onClick = {
                        if (inputText.isNotBlank()) {
                            onSendMessage(inputText)
                            inputText = ""
                        }
                    },
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(ElectricCyan)
                        .testTag("chat_send_button")
                ) {
                    Icon(
                        imageVector = Icons.Default.Send,
                        contentDescription = "Send",
                        tint = CyberObsidian
                    )
                }
            }
        }
    }
}

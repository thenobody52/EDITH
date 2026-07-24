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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.CapabilityCategory
import com.example.data.model.CapabilityPlugin
import com.example.data.model.ExecutionPolicy
import com.example.ui.components.EdithHudCard
import com.example.ui.theme.*

@Composable
fun CapabilitiesScreen(
    capabilities: List<CapabilityPlugin>,
    onToggleCapability: (id: String, enabled: Boolean) -> Unit,
    onCreateCustomCapability: (name: String, category: CapabilityCategory, description: String, permissions: String) -> Unit
) {
    var showAddDialog by remember { mutableStateOf(false) }
    var nameInput by remember { mutableStateOf("") }
    var descInput by remember { mutableStateOf("") }
    var permInput by remember { mutableStateOf("") }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(CyberObsidian)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Header Card
        item {
            EdithHudCard(borderColor = ElectricCyan) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "MODULAR CAPABILITY SANDBOX",
                            style = MaterialTheme.typography.titleMedium,
                            color = CyberTextPrimary,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Every capability is a modular plugin with execution policies & permission isolation.",
                            style = MaterialTheme.typography.bodySmall,
                            color = CyberTextSecondary
                        )
                    }
                    Button(
                        onClick = { showAddDialog = true },
                        colors = ButtonDefaults.buttonColors(containerColor = ElectricCyan),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.testTag("add_capability_button")
                    ) {
                        Icon(imageVector = Icons.Default.Add, contentDescription = null, tint = CyberObsidian)
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("PLUGIN", color = CyberObsidian, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        item {
            Text(
                text = "REGISTERED CAPABILITIES (${capabilities.size})",
                style = MaterialTheme.typography.labelMedium,
                color = ElectricCyan,
                letterSpacing = 1.sp
            )
        }

        items(capabilities) { cap ->
            EdithHudCard(
                borderColor = if (cap.isEnabled) ElectricCyan.copy(alpha = 0.4f) else CyberBorder,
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
                                text = cap.name,
                                style = MaterialTheme.typography.titleSmall,
                                color = CyberTextPrimary,
                                fontWeight = FontWeight.Bold
                            )
                            if (cap.isCustom) {
                                Spacer(modifier = Modifier.width(6.dp))
                                Surface(
                                    color = NeonViolet.copy(alpha = 0.2f),
                                    shape = RoundedCornerShape(4.dp)
                                ) {
                                    Text(
                                        text = "CUSTOM",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = NeonViolet,
                                        modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp),
                                        fontSize = 8.sp
                                    )
                                }
                            }
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = cap.description,
                            style = MaterialTheme.typography.bodySmall,
                            color = CyberTextSecondary
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Surface(
                                color = CyberSurface,
                                shape = RoundedCornerShape(4.dp)
                            ) {
                                Text(
                                    text = "Category: ${cap.category}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = ElectricCyan,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                                    fontSize = 9.sp
                                )
                            }
                            Surface(
                                color = CyberSurface,
                                shape = RoundedCornerShape(4.dp)
                            ) {
                                Text(
                                    text = "Policy: ${cap.executionPolicy}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (cap.executionPolicy == ExecutionPolicy.USER_APPROVAL_REQUIRED) CyberAmber else MatrixGreen,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                                    fontSize = 9.sp
                                )
                            }
                        }
                    }

                    Switch(
                        checked = cap.isEnabled,
                        onCheckedChange = { enabled -> onToggleCapability(cap.id, enabled) },
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = CyberObsidian,
                            checkedTrackColor = ElectricCyan,
                            uncheckedThumbColor = CyberTextSecondary,
                            uncheckedTrackColor = CyberSurface
                        ),
                        modifier = Modifier.testTag("capability_switch_${cap.id}")
                    )
                }
            }
        }
    }

    if (showAddDialog) {
        AlertDialog(
            onDismissRequest = { showAddDialog = false },
            containerColor = CyberCard,
            title = {
                Text(text = "CREATE CUSTOM CAPABILITY PLUGIN", color = CyberTextPrimary, fontWeight = FontWeight.Bold)
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = nameInput,
                        onValueChange = { nameInput = it },
                        label = { Text("Plugin Name") },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = CyberTextPrimary,
                            unfocusedTextColor = CyberTextPrimary,
                            focusedBorderColor = ElectricCyan,
                            unfocusedBorderColor = CyberBorder
                        )
                    )
                    OutlinedTextField(
                        value = descInput,
                        onValueChange = { descInput = it },
                        label = { Text("Description") },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = CyberTextPrimary,
                            unfocusedTextColor = CyberTextPrimary,
                            focusedBorderColor = ElectricCyan,
                            unfocusedBorderColor = CyberBorder
                        )
                    )
                    OutlinedTextField(
                        value = permInput,
                        onValueChange = { permInput = it },
                        label = { Text("Permissions (e.g. NETWORK, FILE)") },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = CyberTextPrimary,
                            unfocusedTextColor = CyberTextPrimary,
                            focusedBorderColor = ElectricCyan,
                            unfocusedBorderColor = CyberBorder
                        )
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (nameInput.isNotBlank()) {
                            onCreateCustomCapability(nameInput, CapabilityCategory.CUSTOM_PLUGIN, descInput, permInput)
                            showAddDialog = false
                            nameInput = ""
                            descInput = ""
                            permInput = ""
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = ElectricCyan)
                ) {
                    Text("ADD PLUGIN", color = CyberObsidian, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showAddDialog = false }) {
                    Text("CANCEL", color = CyberTextSecondary)
                }
            }
        )
    }
}

package com.example.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.model.AiModel
import com.example.data.viewmodel.EdithSystemMetrics
import com.example.ui.theme.*

@Composable
fun EdithHeader(
    selectedModel: AiModel?,
    systemMetrics: EdithSystemMetrics,
    onMenuClick: () -> Unit,
    onModelSelectorClick: () -> Unit,
    onVaultClick: () -> Unit
) {
    Surface(
        color = GlassSurface,
        tonalElevation = 0.dp,
        modifier = Modifier
            .fillMaxWidth()
            .border(0.5.dp, GlassBorderSubtle)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(38.dp)
                        .clip(CircleShape)
                        .background(GlassCard)
                        .border(1.dp, GlassBorder, CircleShape)
                        .border(0.5.dp, GlassBorderSubtle, CircleShape)
                        .clickable { onMenuClick() }
                        .testTag("navigation_drawer_menu_button"),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Menu,
                        contentDescription = "Open Navigation Drawer",
                        tint = GlassTextPrimary,
                        modifier = Modifier.size(18.dp)
                    )
                }

                Image(
                    painter = painterResource(id = R.drawable.edith_app_logo_1784909888844),
                    contentDescription = "EDITH AI Logo",
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .border(1.dp, GlassBorder, CircleShape)
                )

                Column {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "Claude",
                            style = MaterialTheme.typography.titleMedium,
                            color = GlassTextPrimary,
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Surface(
                            color = PillButtonDark,
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text(
                                text = "Pro",
                                style = MaterialTheme.typography.labelSmall,
                                color = PillButtonOnDark,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Model Selector Pill (Glass Capsule)
                Row(
                    modifier = Modifier
                        .shadow(1.dp, RoundedCornerShape(20.dp), spotColor = Color(0x0A000000))
                        .clip(RoundedCornerShape(20.dp))
                        .background(GlassCard)
                        .border(1.dp, GlassBorder, RoundedCornerShape(20.dp))
                        .border(0.5.dp, GlassBorderSubtle, RoundedCornerShape(20.dp))
                        .clickable { onModelSelectorClick() }
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                        .testTag("model_selector_pill"),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = selectedModel?.name ?: "Sonnet 3.5",
                        style = MaterialTheme.typography.labelMedium,
                        color = GlassTextPrimary,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 12.sp
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Icon(
                        imageVector = Icons.Default.KeyboardArrowDown,
                        contentDescription = "Expand",
                        tint = GlassTextSecondary,
                        modifier = Modifier.size(16.dp)
                    )
                }

                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(GlassCard)
                        .border(1.dp, GlassBorder, CircleShape)
                        .border(0.5.dp, GlassBorderSubtle, CircleShape)
                        .clickable { onVaultClick() }
                        .testTag("vault_button"),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Security,
                        contentDescription = "Permission Vault",
                        tint = GlassTextSecondary,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
    }
}




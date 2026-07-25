package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.ui.theme.GlassCanvasBackground
import com.example.ui.theme.MeshAmberGlow
import com.example.ui.theme.MeshBlueGlow
import com.example.ui.theme.MeshIndigoGlow

@Composable
fun GlassBackground(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(GlassCanvasBackground)
    ) {
        // Soft ambient mesh gradient halos behind glass content
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.radialGradient(
                        colors = listOf(MeshBlueGlow.copy(alpha = 0.5f), Color.Transparent),
                        radius = 900f
                    )
                )
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.radialGradient(
                        colors = listOf(MeshAmberGlow.copy(alpha = 0.45f), Color.Transparent),
                        radius = 800f
                    )
                )
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.radialGradient(
                        colors = listOf(MeshIndigoGlow.copy(alpha = 0.35f), Color.Transparent),
                        radius = 700f
                    )
                )
        )

        // Screen content on top of ambient glass canvas
        content()
    }
}

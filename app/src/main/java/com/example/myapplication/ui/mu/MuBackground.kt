package com.example.myapplication.ui.mu

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke

/**
 * Papel de parede "do MU" gerado por código (sem assets): abóbada de pedra
 * escura, brasa quente vinda de baixo, vinheta forte e um círculo rúnico
 * pulsante ao fundo. Serve tanto para o login quanto para as telas internas.
 */
@Composable
fun MuBackground(
    modifier: Modifier = Modifier,
    runes: Boolean = true,
    content: @Composable BoxScope.() -> Unit,
) {
    val transition = rememberInfiniteTransition(label = "mu-bg")
    val pulse by transition.animateFloat(
        initialValue = 0.35f,
        targetValue = 0.7f,
        animationSpec = infiniteRepeatable(
            animation = tween(4200),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "pulse",
    )

    Box(
        modifier = modifier
            .fillMaxSize()
            .drawBehind {
                // Base: pedra escura de cima para baixo.
                drawRect(
                    Brush.verticalGradient(
                        0f to Mu.Abyss,
                        0.45f to Mu.Night,
                        1f to Color(0xFF160D08),
                    )
                )
                // Brasa quente subindo do rodapé.
                drawRect(
                    Brush.radialGradient(
                        colors = listOf(Mu.Ember.copy(alpha = 0.30f), Color.Transparent),
                        center = Offset(size.width * 0.5f, size.height * 1.05f),
                        radius = size.width * 0.9f,
                    )
                )
                // Luz fria de tocha no topo.
                drawRect(
                    Brush.radialGradient(
                        colors = listOf(Color(0xFF2A3550).copy(alpha = 0.22f), Color.Transparent),
                        center = Offset(size.width * 0.5f, -size.height * 0.1f),
                        radius = size.width * 0.8f,
                    )
                )
                if (runes) {
                    val c = Offset(size.width * 0.5f, size.height * 0.42f)
                    val r = size.minDimension * 0.42f
                    drawCircle(
                        color = Mu.Gold.copy(alpha = pulse * 0.5f),
                        radius = r,
                        center = c,
                        style = Stroke(width = 2f),
                    )
                    drawCircle(
                        color = Mu.Ember.copy(alpha = pulse * 0.35f),
                        radius = r * 0.78f,
                        center = c,
                        style = Stroke(width = 1.2f),
                    )
                    drawCircle(
                        color = Mu.Bronze.copy(alpha = pulse * 0.4f),
                        radius = r * 1.18f,
                        center = c,
                        style = Stroke(width = 1f),
                    )
                }
                // Vinheta: escurece as bordas.
                drawRect(
                    Brush.radialGradient(
                        colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.85f)),
                        center = Offset(size.width * 0.5f, size.height * 0.4f),
                        radius = size.maxDimension * 0.75f,
                    )
                )
            },
        content = content,
    )
}

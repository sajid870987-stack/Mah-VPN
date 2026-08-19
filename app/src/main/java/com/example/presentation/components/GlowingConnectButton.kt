package com.example.presentation.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PowerSettingsNew
import androidx.compose.material3.Icon
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.domain.model.VpnConnectionState
import com.example.ui.theme.MahCyan
import com.example.ui.theme.MahIndigo
import com.example.ui.theme.MahPrimaryBlue
import com.example.ui.theme.MahPurple

@Composable
fun GlowingConnectButton(
    state: VpnConnectionState,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    size: Dp = 190.dp
) {
    val isConnecting = state is VpnConnectionState.Preparing || state is VpnConnectionState.Connecting

    val infiniteTransition = rememberInfiniteTransition(label = "pulse_and_rotate")

    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = if (isConnecting) 1.08f else 1.03f,
        animationSpec = infiniteRepeatable(
            animation = tween(1200, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse"
    )

    val rotationAngle by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(1600, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "rotation"
    )

    Box(
        modifier = modifier
            .size(size)
            .testTag("vpn_connect_button"),
        contentAlignment = Alignment.Center
    ) {
        // Outer Glow
        Canvas(modifier = Modifier.size(size * 1.25f)) {
            val center = Offset(this.size.width / 2, this.size.height / 2)
            val glowColor = if (isConnecting) MahCyan else MahPrimaryBlue
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        glowColor.copy(alpha = if (isConnecting) 0.45f else 0.25f),
                        MahPurple.copy(alpha = 0.1f),
                        Color.Transparent
                    ),
                    center = center,
                    radius = this.size.width * 0.48f
                )
            )
        }

        // Animated Rotating Border Ring when connecting
        if (isConnecting) {
            Canvas(
                modifier = Modifier
                    .size(size)
                    .rotate(rotationAngle)
            ) {
                val strokeWidth = 5.dp.toPx()
                val radius = (this.size.width - strokeWidth) / 2
                drawArc(
                    brush = Brush.sweepGradient(
                        colors = listOf(
                            MahCyan,
                            MahPrimaryBlue,
                            MahPurple,
                            Color.Transparent,
                            MahCyan
                        )
                    ),
                    startAngle = 0f,
                    sweepAngle = 280f,
                    useCenter = false,
                    topLeft = Offset(strokeWidth / 2, strokeWidth / 2),
                    size = androidx.compose.ui.geometry.Size(radius * 2, radius * 2),
                    style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
                )
            }
        } else {
            // Idle Static Halo Ring
            Box(
                modifier = Modifier
                    .size(size)
                    .scale(pulseScale)
                    .border(
                        width = 2.dp,
                        brush = Brush.linearGradient(
                            listOf(MahCyan.copy(alpha = 0.6f), MahPurple.copy(alpha = 0.4f))
                        ),
                        shape = CircleShape
                    )
            )
        }

        // Inner Core Button
        val interactionSource = remember { MutableInteractionSource() }
        Box(
            modifier = Modifier
                .size(size - 32.dp)
                .clip(CircleShape)
                .background(
                    brush = Brush.verticalGradient(
                        colors = if (isConnecting) {
                            listOf(Color(0xFF0C4A6E), Color(0xFF1E1B4B), Color(0xFF0F172A))
                        } else {
                            listOf(Color(0xFF1E3A8A), Color(0xFF1E293B), Color(0xFF0F172A))
                        }
                    )
                )
                .border(
                    width = 2.5.dp,
                    brush = Brush.verticalGradient(
                        listOf(MahCyan.copy(alpha = 0.8f), MahPrimaryBlue.copy(alpha = 0.5f))
                    ),
                    shape = CircleShape
                )
                .clickable(
                    interactionSource = interactionSource,
                    indication = ripple(bounded = true, color = MahCyan),
                    onClick = onClick
                ),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.PowerSettingsNew,
                contentDescription = if (isConnecting) "Connecting..." else "Connect VPN",
                tint = if (isConnecting) MahCyan else Color.White,
                modifier = Modifier.size(56.dp)
            )
        }
    }
}

package com.example.presentation.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.ui.theme.MahCyan
import com.example.ui.theme.MahPrimaryBlue
import com.example.ui.theme.MahPurple

@Composable
fun MahVpnLogo(
    modifier: Modifier = Modifier,
    size: Dp = 48.dp,
    showGlow: Boolean = true
) {
    Box(
        modifier = modifier.size(size),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.size(size)) {
            val w = this.size.width
            val h = this.size.height

            // Glow ring background if enabled
            if (showGlow) {
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(Color(0x6600F2FE), Color(0x228B5CF6), Color.Transparent),
                        center = Offset(w / 2, h / 2),
                        radius = w * 0.55f
                    )
                )
            }

            // Shield Outer Path
            val shieldPath = Path().apply {
                moveTo(w * 0.5f, h * 0.08f)
                cubicTo(w * 0.78f, h * 0.08f, w * 0.92f, h * 0.16f, w * 0.92f, h * 0.38f)
                cubicTo(w * 0.92f, h * 0.68f, w * 0.68f, h * 0.88f, w * 0.5f, h * 0.96f)
                cubicTo(w * 0.32f, h * 0.88f, w * 0.08f, h * 0.68f, w * 0.08f, h * 0.38f)
                cubicTo(w * 0.08f, h * 0.16f, w * 0.22f, h * 0.08f, w * 0.5f, h * 0.08f)
                close()
            }

            // Draw shield fill gradient
            drawPath(
                path = shieldPath,
                brush = Brush.linearGradient(
                    colors = listOf(Color(0x3300F2FE), Color(0x336366F1), Color(0x441E1B4B)),
                    start = Offset(0f, 0f),
                    end = Offset(w, h)
                )
            )

            // Draw shield border
            drawPath(
                path = shieldPath,
                brush = Brush.linearGradient(
                    colors = listOf(MahCyan, MahPrimaryBlue, MahPurple),
                    start = Offset(0f, 0f),
                    end = Offset(w, h)
                ),
                style = Stroke(
                    width = (w * 0.06f).coerceAtLeast(2f),
                    cap = StrokeCap.Round,
                    join = StrokeJoin.Round
                )
            )

            // Stylized 'M' inside shield
            val mPath = Path().apply {
                moveTo(w * 0.28f, h * 0.62f)
                lineTo(w * 0.28f, h * 0.36f)
                lineTo(w * 0.50f, h * 0.52f)
                lineTo(w * 0.72f, h * 0.36f)
                lineTo(w * 0.72f, h * 0.62f)
            }

            drawPath(
                path = mPath,
                brush = Brush.linearGradient(
                    colors = listOf(Color.White, MahCyan),
                    start = Offset(w * 0.28f, h * 0.36f),
                    end = Offset(w * 0.72f, h * 0.62f)
                ),
                style = Stroke(
                    width = (w * 0.07f).coerceAtLeast(2.5f),
                    cap = StrokeCap.Round,
                    join = StrokeJoin.Round
                )
            )
        }
    }
}

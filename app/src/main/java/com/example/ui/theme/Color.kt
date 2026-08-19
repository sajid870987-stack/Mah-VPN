package com.example.ui.theme

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

// Dark Cyber Palette
val MahDarkBg = Color(0xFF070A12)
val MahDarkSurface = Color(0xFF0F1626)
val MahDarkSurfaceElevated = Color(0xFF151E33)
val MahDarkSurfaceCard = Color(0xFF131B2E)
val MahDarkBorder = Color(0xFF1E2A47)
val MahDarkBorderSubtle = Color(0x3338BDF8)

// Accent Colors
val MahCyan = Color(0xFF00F2FE)
val MahBlue = Color(0xFF38BDF8)
val MahPrimaryBlue = Color(0xFF2563EB)
val MahPurple = Color(0xFF8B5CF6)
val MahIndigo = Color(0xFF6366F1)
val MahPink = Color(0xFFEC4899)

// Status & Feedback
val MahSuccess = Color(0xFF10B981)
val MahSuccessGlow = Color(0x3310B981)
val MahWarning = Color(0xFFF59E0B)
val MahDanger = Color(0xFFEF4444)
val MahDangerGlow = Color(0x33EF4444)

// Light Theme Palette
val MahLightBg = Color(0xFFF4F6FB)
val MahLightSurface = Color(0xFFFFFFFF)
val MahLightSurfaceElevated = Color(0xFFE9EEF8)
val MahLightBorder = Color(0xFFD1D9E6)
val MahLightTextPrimary = Color(0xFF0F172A)
val MahLightTextSecondary = Color(0xFF64748B)

// Typography Neutral Colors
val MahTextWhite = Color(0xFFFFFFFF)
val MahTextPrimaryDark = Color(0xFFF1F5F9)
val MahTextSecondaryDark = Color(0xFF94A3B8)
val MahTextMutedDark = Color(0xFF64748B)

// Gradients
val MahBrandGradient = Brush.horizontalGradient(
    colors = listOf(MahCyan, MahPrimaryBlue, MahPurple)
)

val MahPrimaryGradient = Brush.linearGradient(
    colors = listOf(Color(0xFF38BDF8), Color(0xFF6366F1), Color(0xFF8B5CF6))
)

val MahConnectButtonGradient = Brush.verticalGradient(
    colors = listOf(Color(0xFF2563EB), Color(0xFF1D4ED8), Color(0xFF1E1B4B))
)

val MahCardGradient = Brush.linearGradient(
    colors = listOf(Color(0x2238BDF8), Color(0x118B5CF6), Color(0x05000000))
)

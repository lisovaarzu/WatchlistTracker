package com.example.watchlisttracker.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkRedColorScheme = darkColorScheme(
    primary = Color(0xFFE53935),
    secondary = Color(0xFFFF6B6B),
    background = Color(0xFF0B0506),
    surface = Color(0xFF1A0B0D),
    onPrimary = Color.White,
    onSecondary = Color.White,
    onBackground = Color.White,
    onSurface = Color.White
)

@Composable
fun WatchlistTrackerTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = DarkRedColorScheme,
        typography = Typography(),
        content = content
    )
}
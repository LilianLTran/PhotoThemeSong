package com.example.photothemesong.feature_results.ui

import androidx.compose.runtime.Composable
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.graphics.Color
import com.example.photothemesong.model.Mood

data class MoodStyle(
    val label: String,
    val emoji: String,
    val container: Color,
    val onContainer: Color
)

@Composable
fun Mood.style(): MoodStyle = when (this) {
    Mood.HAPPY -> MoodStyle(
        label = "Happy",
        emoji = "😄",
        container = Color(0xFFFFF3B0),
        onContainer = Color(0xFF4A3F00)
    )
    Mood.CHILL -> MoodStyle(
        label = "Chill",
        emoji = "🌊",
        container = Color(0xFFB8E4F0),
        onContainer = Color(0xFF00363F)
    )
    Mood.ENERGETIC -> MoodStyle(
        label = "Energetic",
        emoji = "🔥",
        container = Color(0xFFFFCFBF),
        onContainer = Color(0xFF5C1A00)
    )
    Mood.ROMANTIC -> MoodStyle(
        label = "Romantic",
        emoji = "💕",
        container = Color(0xFFFFD6E7),
        onContainer = Color(0xFF5C0F33)
    )
    Mood.SAD -> MoodStyle(
        label = "Reflective",
        emoji = "🌧️",
        container = MaterialTheme.colorScheme.surfaceVariant,
        onContainer = MaterialTheme.colorScheme.onSurfaceVariant
    )
}
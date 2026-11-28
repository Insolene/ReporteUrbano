package com.example.reporteurbano.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val Esquema = lightColorScheme(
    primary = Color(0xFF1F4E79),
    onPrimary = Color.White,
    background = Color(0xFFF6F5F1),
    surface = Color.White,
    surfaceVariant = Color(0xFFE3E8EE)
)

@Composable
fun ReporteUrbanoTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = Esquema, content = content)
}

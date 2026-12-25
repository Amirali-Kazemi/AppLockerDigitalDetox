package com.example.applocker.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val AppColorSchema = darkColorScheme(
    primary = Chartreuse,
    onPrimary = Soil,
    secondary = Oxblood,
    onSecondary = Bone,
    background = Soil,
    onBackground = Bone,
    surface = Moss,
    onSurface = Bone,
    error = Terracotta,
    onError = Soil
)

@Composable
fun AppLockerTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = AppColorSchema,
        content = content
    )
}

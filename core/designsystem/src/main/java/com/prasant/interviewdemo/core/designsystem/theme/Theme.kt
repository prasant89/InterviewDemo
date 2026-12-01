package com.prasant.interviewdemo.core.designsystem.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val BankColorScheme = lightColorScheme(
    primary = androidx.compose.ui.graphics.Color(0xFF0F4C81),
    secondary = androidx.compose.ui.graphics.Color(0xFF1B998B),
    tertiary = androidx.compose.ui.graphics.Color(0xFFE2847A)
)

@Composable
fun BankTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = BankColorScheme,
        content = content
    )
}

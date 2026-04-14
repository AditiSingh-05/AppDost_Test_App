package com.example.fooddeliveryapp.ui.components.shared

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight

@Composable
fun PriceBadge(
    level: Int,
    modifier: Modifier = Modifier
) {
    val text = "$".repeat(level.coerceIn(1, 4))
    Text(
        text = text,
        style = MaterialTheme.typography.bodySmall,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.tertiary,
        modifier = modifier
    )
}

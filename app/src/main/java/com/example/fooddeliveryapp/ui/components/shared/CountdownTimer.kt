package com.example.fooddeliveryapp.ui.components.shared

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import kotlinx.coroutines.delay

@Composable
fun CountdownTimer(
    targetEpochMs: Long,
    modifier: Modifier = Modifier,
    onComplete: () -> Unit = {}
) {
    var remaining by remember { mutableLongStateOf(targetEpochMs - System.currentTimeMillis()) }

    LaunchedEffect(targetEpochMs) {
        while (remaining > 0) {
            delay(1000)
            remaining = targetEpochMs - System.currentTimeMillis()
            if (remaining <= 0) {
                onComplete()
            }
        }
    }

    if (remaining > 0) {
        val hours = remaining / 3600000
        val minutes = (remaining % 3600000) / 60000
        val seconds = (remaining % 60000) / 1000
        val text = buildString {
            if (hours > 0) append("${hours}h ")
            if (minutes > 0 || hours > 0) append("${minutes}m ")
            append("${seconds}s")
        }
        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.primary,
            modifier = modifier
        )
    } else {
        Text(
            text = "0s",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = modifier
        )
    }
}

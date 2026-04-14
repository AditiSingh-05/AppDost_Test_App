package com.example.fooddeliveryapp.ui.components.shared

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StarHalf
import androidx.compose.material.icons.outlined.StarOutline
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
fun StarRating(
    value: Float,
    maxStars: Int = 5,
    size: Dp = 20.dp,
    readOnly: Boolean = true,
    starColor: Color = Color(0xFFFFC107),
    onRatingChanged: (Float) -> Unit = {}
) {
    Row {
        for (i in 1..maxStars) {
            val scale by animateFloatAsState(
                targetValue = 1f,
                animationSpec = tween(150),
                label = "starScale"
            )
            val icon = when {
                value >= i -> Icons.Filled.Star
                value >= i - 0.5f -> Icons.Filled.StarHalf
                else -> Icons.Outlined.StarOutline
            }
            Icon(
                imageVector = icon,
                contentDescription = "Star $i",
                tint = if (value >= i - 0.5f) starColor else MaterialTheme.colorScheme.outlineVariant,
                modifier = Modifier
                    .size(size)
                    .scale(scale)
                    .then(
                        if (!readOnly) {
                            Modifier.pointerInput(Unit) {
                                detectTapGestures { onRatingChanged(i.toFloat()) }
                            }
                        } else Modifier
                    )
            )
        }
    }
}

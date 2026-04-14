package com.example.fooddeliveryapp.ui.components.order

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@Composable
fun LiveMapView(
    currentStep: Int,
    estimatedTime: String,
    modifier: Modifier = Modifier
) {
    val infiniteTransition = rememberInfiniteTransition(label = "mapAnim")
    val driverProgress by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(3000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "driverPos"
    )

    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f)
        )
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .padding(16.dp)
        ) {
            val primaryColor = MaterialTheme.colorScheme.primary
            val routeColor = MaterialTheme.colorScheme.outline

            Canvas(modifier = Modifier.matchParentSize()) {
                val startX = size.width * 0.15f
                val startY = size.height * 0.7f
                val endX = size.width * 0.85f
                val endY = size.height * 0.3f

                drawLine(
                    color = routeColor,
                    start = Offset(startX, startY),
                    end = Offset(endX, endY),
                    strokeWidth = 4f,
                    pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 10f))
                )

                if (currentStep >= 4) {
                    val driverX = startX + (endX - startX) * driverProgress
                    val driverY = startY + (endY - startY) * driverProgress
                    drawCircle(
                        color = primaryColor,
                        radius = 16f,
                        center = Offset(driverX, driverY)
                    )
                }
            }

            Icon(
                imageVector = Icons.Default.Restaurant,
                contentDescription = "Pickup",
                tint = Color(0xFFEF4444),
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(start = 16.dp, bottom = 8.dp)
                    .size(28.dp)
            )

            Icon(
                imageVector = Icons.Default.LocationOn,
                contentDescription = "Delivery",
                tint = Color(0xFF3B82F6),
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(end = 16.dp, top = 8.dp)
                    .size(28.dp)
            )

            if (currentStep >= 4) {
                val xOffset = (driverProgress * 200).dp
                Icon(
                    imageVector = Icons.Default.DirectionsCar,
                    contentDescription = "Driver",
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier
                        .align(Alignment.CenterStart)
                        .offset(x = xOffset)
                        .size(24.dp)
                )
            }
        }

        Text(
            text = if (currentStep >= 5) "Delivered!" else "Arriving in ~$estimatedTime",
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            color = if (currentStep >= 5) Color(0xFF22C55E) else MaterialTheme.colorScheme.onSurface,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 12.dp)
        )
    }
}

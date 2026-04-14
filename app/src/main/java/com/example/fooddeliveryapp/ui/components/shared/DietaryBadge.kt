package com.example.fooddeliveryapp.ui.components.shared

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.Grass
import androidx.compose.material.icons.filled.NoFood
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.example.fooddeliveryapp.data.model.DietaryType

private data class BadgeConfig(
    val icon: ImageVector,
    val label: String,
    val color: Color
)

@Composable
fun DietaryBadge(
    type: DietaryType,
    modifier: Modifier = Modifier
) {
    val config = when (type) {
        DietaryType.VEGETARIAN -> BadgeConfig(Icons.Default.Eco, "Vegetarian", Color(0xFF22C55E))
        DietaryType.VEGAN -> BadgeConfig(Icons.Default.Grass, "Vegan", Color(0xFF16A34A))
        DietaryType.GLUTEN_FREE -> BadgeConfig(Icons.Default.NoFood, "Gluten Free", Color(0xFFF59E0B))
        DietaryType.HALAL -> BadgeConfig(Icons.Default.Shield, "Halal", Color(0xFF3B82F6))
        DietaryType.KOSHER -> BadgeConfig(Icons.Default.Shield, "Kosher", Color(0xFF8B5CF6))
        DietaryType.NUT_FREE -> BadgeConfig(Icons.Default.Warning, "Nut Free", Color(0xFFEF4444))
    }

    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
            .background(
                color = config.color.copy(alpha = 0.15f),
                shape = RoundedCornerShape(4.dp)
            )
            .padding(horizontal = 6.dp, vertical = 2.dp)
    ) {
        Icon(
            imageVector = config.icon,
            contentDescription = config.label,
            tint = config.color,
            modifier = Modifier.size(12.dp)
        )
        Text(
            text = config.label,
            style = MaterialTheme.typography.labelSmall,
            color = config.color,
            modifier = Modifier.padding(start = 4.dp)
        )
    }
}

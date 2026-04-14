package com.example.fooddeliveryapp.ui.components.layout

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Receipt
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Receipt
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector

data class BottomNavItem(
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val route: Any
)

@Composable
fun FoodDashBottomBar(
    currentRoute: String?,
    onNavigate: (Any) -> Unit
) {
    val items = listOf(
        BottomNavItem("Home", Icons.Filled.Home, Icons.Outlined.Home, com.example.fooddeliveryapp.navigation.HomeRoute),
        BottomNavItem("Search", Icons.Filled.Search, Icons.Outlined.Search, com.example.fooddeliveryapp.navigation.SearchRoute),
        BottomNavItem("Orders", Icons.Filled.Receipt, Icons.Outlined.Receipt, com.example.fooddeliveryapp.navigation.OrdersRoute),
        BottomNavItem("Account", Icons.Filled.Person, Icons.Outlined.Person, com.example.fooddeliveryapp.navigation.ProfileRoute)
    )

    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surface,
        contentColor = MaterialTheme.colorScheme.onSurface
    ) {
        items.forEach { item ->
            val isSelected = when (item.label) {
                "Home" -> currentRoute?.contains("HomeRoute") == true
                "Search" -> currentRoute?.contains("SearchRoute") == true || currentRoute?.contains("CategoryRoute") == true
                "Orders" -> currentRoute?.contains("OrdersRoute") == true || currentRoute?.contains("OrderDetailRoute") == true || currentRoute?.contains("OrderTrackingRoute") == true
                "Account" -> currentRoute?.contains("ProfileRoute") == true || currentRoute?.contains("EditProfileRoute") == true || currentRoute?.contains("AddressesRoute") == true || currentRoute?.contains("FavoritesRoute") == true || currentRoute?.contains("RewardsRoute") == true || currentRoute?.contains("SettingsRoute") == true || currentRoute?.contains("NotificationsRoute") == true || currentRoute?.contains("PromotionsRoute") == true
                else -> false
            }
            NavigationBarItem(
                selected = isSelected,
                onClick = { onNavigate(item.route) },
                icon = {
                    Icon(
                        imageVector = if (isSelected) item.selectedIcon else item.unselectedIcon,
                        contentDescription = item.label
                    )
                },
                label = { Text(text = item.label, style = MaterialTheme.typography.labelSmall) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = MaterialTheme.colorScheme.primary,
                    selectedTextColor = MaterialTheme.colorScheme.primary,
                    indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                )
            )
        }
    }
}

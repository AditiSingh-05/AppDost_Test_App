package com.example.fooddeliveryapp.ui.components.layout

import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.fooddeliveryapp.navigation.CartRoute
import com.example.fooddeliveryapp.navigation.CheckoutRoute
import com.example.fooddeliveryapp.navigation.HomeRoute
import com.example.fooddeliveryapp.navigation.ItemDetailRoute
import com.example.fooddeliveryapp.navigation.NavGraph
import com.example.fooddeliveryapp.navigation.NotificationsRoute
import com.example.fooddeliveryapp.navigation.OnboardingRoute
import com.example.fooddeliveryapp.navigation.OrderTrackingRoute
import com.example.fooddeliveryapp.navigation.OrdersRoute
import com.example.fooddeliveryapp.navigation.ProfileRoute
import com.example.fooddeliveryapp.navigation.SearchRoute
import com.example.fooddeliveryapp.ui.theme.ThemeMode

@Composable
fun FoodDashScaffold(
    navController: NavHostController = rememberNavController(),
    startDestination: Any = HomeRoute,
    onThemeChanged: (ThemeMode) -> Unit = {}
) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val hideBottomBarRoutes = listOf(
        "LoginRoute", "RegisterRoute", "ForgotPasswordRoute",
        "VerifyEmailRoute", "OnboardingRoute", "CheckoutRoute",
        "OrderTrackingRoute", "OrderConfirmationRoute", "ItemDetailRoute"
    )

    val showBottomBar = currentRoute != null && hideBottomBarRoutes.none { currentRoute.contains(it) }

    val hideTopBarRoutes = listOf(
        "LoginRoute", "RegisterRoute", "ForgotPasswordRoute",
        "VerifyEmailRoute", "OnboardingRoute", "ItemDetailRoute",
        "CartRoute", "SettingsRoute", "EditProfileRoute",
        "AddressesRoute", "FavoritesRoute", "RewardsRoute",
        "NotificationsRoute", "PromotionsRoute", "HelpRoute",
        "FaqRoute", "ContactRoute", "HelpArticleRoute",
        "AboutRoute", "PrivacyRoute", "TermsRoute",
        "OrderDetailRoute", "OrderTrackingRoute",
        "CheckoutRoute", "OrderConfirmationRoute",
        "CategoryRoute"
    )

    val showTopBar = currentRoute != null && hideTopBarRoutes.none { currentRoute.contains(it) }

    Scaffold(
        topBar = {
            if (showTopBar) {
                FoodDashTopBar(
                    onSearchClick = {
                        navController.navigate(SearchRoute) {
                            popUpTo(navController.graph.startDestinationId) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                    onNotificationClick = { navController.navigate(NotificationsRoute) },
                    onCartClick = {
                        navController.navigate(CartRoute) {
                            launchSingleTop = true
                        }
                    }
                )
            }
        },
        bottomBar = {
            if (showBottomBar) {
                FoodDashBottomBar(
                    currentRoute = currentRoute,
                    onNavigate = { route ->
                        navController.navigate(route) {
                            popUpTo(navController.graph.startDestinationId) {
                                inclusive = false
                            }
                            launchSingleTop = true
                        }
                    }
                )
            }
        }
    ) { paddingValues ->
        NavGraph(
            navController = navController,
            modifier = Modifier
                .padding(paddingValues)
                .consumeWindowInsets(paddingValues),
            startDestination = startDestination,
            onThemeChanged = onThemeChanged
        )
    }
}

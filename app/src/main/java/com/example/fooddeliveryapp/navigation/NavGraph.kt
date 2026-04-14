package com.example.fooddeliveryapp.navigation

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.example.fooddeliveryapp.ui.screens.auth.ForgotPasswordScreen
import com.example.fooddeliveryapp.ui.screens.auth.LoginScreen
import com.example.fooddeliveryapp.ui.screens.auth.RegisterScreen
import com.example.fooddeliveryapp.ui.screens.auth.VerifyEmailScreen
import com.example.fooddeliveryapp.ui.screens.home.HomeScreen
import com.example.fooddeliveryapp.ui.screens.onboarding.OnboardingScreen
import com.example.fooddeliveryapp.ui.screens.search.CategoryScreen
import com.example.fooddeliveryapp.ui.screens.search.SearchScreen
import com.example.fooddeliveryapp.ui.screens.item.ItemDetailSheet
import com.example.fooddeliveryapp.ui.screens.cart.CartScreen
import com.example.fooddeliveryapp.ui.screens.cart.CheckoutScreen
import com.example.fooddeliveryapp.ui.screens.cart.OrderConfirmationScreen
import com.example.fooddeliveryapp.ui.screens.orders.OrderHistoryScreen
import com.example.fooddeliveryapp.ui.screens.orders.OrderDetailScreen
import com.example.fooddeliveryapp.ui.screens.orders.OrderTrackingScreen
import com.example.fooddeliveryapp.ui.screens.account.AccountHubScreen
import com.example.fooddeliveryapp.ui.screens.account.ProfileScreen
import com.example.fooddeliveryapp.ui.screens.account.SettingsScreen
import com.example.fooddeliveryapp.ui.screens.account.AddressesScreen
import com.example.fooddeliveryapp.ui.screens.account.FavoritesScreen
import com.example.fooddeliveryapp.ui.screens.account.NotificationsScreen
import com.example.fooddeliveryapp.ui.screens.account.RewardsScreen
import com.example.fooddeliveryapp.ui.screens.promotions.PromotionsScreen
import com.example.fooddeliveryapp.ui.screens.help.HelpCenterScreen
import com.example.fooddeliveryapp.ui.screens.help.FaqScreen
import com.example.fooddeliveryapp.ui.screens.help.ContactScreen
import com.example.fooddeliveryapp.ui.screens.help.HelpArticleScreen
import com.example.fooddeliveryapp.ui.screens.static_pages.AboutScreen
import com.example.fooddeliveryapp.ui.screens.static_pages.PrivacyScreen
import com.example.fooddeliveryapp.ui.screens.static_pages.TermsScreen
import com.example.fooddeliveryapp.ui.theme.ThemeMode

private const val TRANSITION_DURATION = 300

private fun NavHostController.navigateToTab(route: Any) {
    navigate(route) {
        popUpTo(graph.startDestinationId) {
            saveState = true
        }
        launchSingleTop = true
        restoreState = true
    }
}

@Composable
fun NavGraph(
    navController: NavHostController,
    modifier: Modifier = Modifier,
    startDestination: Any = HomeRoute,
    onCartClick: () -> Unit = {},
    onNavigateToItem: (String) -> Unit = {},
    onThemeChanged: (ThemeMode) -> Unit = {}
) {
    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier,
        enterTransition = {
            slideIntoContainer(AnimatedContentTransitionScope.SlideDirection.Up, tween(TRANSITION_DURATION)) + fadeIn(tween(TRANSITION_DURATION))
        },
        exitTransition = {
            fadeOut(tween(TRANSITION_DURATION / 2))
        },
        popEnterTransition = {
            fadeIn(tween(TRANSITION_DURATION))
        },
        popExitTransition = {
            slideOutOfContainer(AnimatedContentTransitionScope.SlideDirection.Down, tween(TRANSITION_DURATION)) + fadeOut(tween(TRANSITION_DURATION))
        }
    ) {
        composable<OnboardingRoute> {
            OnboardingScreen(
                onCompleted = {
                    navController.navigate(HomeRoute) {
                        popUpTo(OnboardingRoute) { inclusive = true }
                    }
                }
            )
        }

        composable<LoginRoute> {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(HomeRoute) {
                        popUpTo(LoginRoute) { inclusive = true }
                    }
                },
                onNavigateToRegister = {
                    navController.navigate(RegisterRoute)
                },
                onNavigateToForgotPassword = {
                    navController.navigate(ForgotPasswordRoute)
                }
            )
        }

        composable<RegisterRoute> {
            RegisterScreen(
                onRegisterSuccess = {
                    navController.navigate(HomeRoute) {
                        popUpTo(RegisterRoute) { inclusive = true }
                    }
                },
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable<ForgotPasswordRoute> {
            ForgotPasswordScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable<VerifyEmailRoute> {
            VerifyEmailScreen(
                onNavigateToLogin = {
                    navController.navigate(LoginRoute) {
                        popUpTo(VerifyEmailRoute) { inclusive = true }
                    }
                }
            )
        }

        composable<HomeRoute> {
            HomeScreen(
                onNavigateToCategory = { type -> navController.navigate(CategoryRoute(type)) },
                onNavigateToItem = { id -> navController.navigate(ItemDetailRoute(id)) },
                onNavigateToSearch = { navController.navigateToTab(SearchRoute) },
                onNavigateToNotifications = { navController.navigate(NotificationsRoute) }
            )
        }

        composable<SearchRoute> {
            SearchScreen(
                onNavigateToItem = { id -> navController.navigate(ItemDetailRoute(id)) },
                onNavigateBack = { navController.navigateToTab(HomeRoute) }
            )
        }

        composable<CategoryRoute> {
            CategoryScreen(
                onNavigateToItem = { id -> navController.navigate(ItemDetailRoute(id)) },
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable<ItemDetailRoute> {
            ItemDetailSheet(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToCart = {
                    navController.navigate(CartRoute) {
                        launchSingleTop = true
                    }
                }
            )
        }

        composable<CartRoute> {
            CartScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToCheckout = { navController.navigate(CheckoutRoute) },
                onNavigateToItem = { id -> navController.navigate(ItemDetailRoute(id)) },
                onNavigateToSearch = { navController.navigateToTab(SearchRoute) }
            )
        }

        composable<CheckoutRoute> {
            CheckoutScreen(
                onNavigateBack = { navController.popBackStack() },
                onOrderConfirmed = { orderId ->
                    navController.navigate(OrderConfirmationRoute(orderId)) {
                        popUpTo(CartRoute) { inclusive = true }
                    }
                }
            )
        }

        composable<OrderConfirmationRoute> { backStackEntry ->
            val route = backStackEntry.toRoute<OrderConfirmationRoute>()
            OrderConfirmationScreen(
                orderId = route.orderId,
                onTrackOrder = {
                    navController.navigate(OrderTrackingRoute(route.orderId)) {
                        popUpTo(OrderConfirmationRoute(route.orderId)) { inclusive = true }
                    }
                },
                onContinueBrowsing = {
                    navController.navigateToTab(HomeRoute)
                }
            )
        }

        composable<OrdersRoute> {
            OrderHistoryScreen(
                onNavigateToDetail = { id -> navController.navigate(OrderDetailRoute(id)) },
                onNavigateToTracking = { id -> navController.navigate(OrderTrackingRoute(id)) },
                onNavigateToCart = {
                    navController.navigate(CartRoute) {
                        launchSingleTop = true
                    }
                }
            )
        }

        composable<OrderDetailRoute> { backStackEntry ->
            val route = backStackEntry.toRoute<OrderDetailRoute>()
            OrderDetailScreen(
                orderId = route.id,
                onBack = { navController.popBackStack() },
                onTrackOrder = { id -> navController.navigate(OrderTrackingRoute(id)) },
                onReorder = {
                    navController.navigate(CartRoute) {
                        launchSingleTop = true
                    }
                },
                onHelp = { navController.navigate(HelpRoute) }
            )
        }

        composable<OrderTrackingRoute> {
            OrderTrackingScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable<ProfileRoute> {
            AccountHubScreen(
                onNavigateToProfile = { navController.navigate(EditProfileRoute) },
                onNavigateToAddresses = { navController.navigate(AddressesRoute) },
                onNavigateToFavorites = { navController.navigate(FavoritesRoute) },
                onNavigateToRewards = { navController.navigate(RewardsRoute) },
                onNavigateToNotifications = { navController.navigate(NotificationsRoute) },
                onNavigateToPromotions = { navController.navigate(PromotionsRoute) },
                onNavigateToSettings = { navController.navigate(SettingsRoute) },
                onNavigateToHelp = { navController.navigate(HelpRoute) },
                onNavigateToAbout = { navController.navigate(AboutRoute) },
                onLogout = {
                    navController.navigate(LoginRoute) {
                        popUpTo(HomeRoute) { inclusive = true }
                    }
                }
            )
        }

        composable<AddressesRoute> {
            AddressesScreen(onBack = { navController.popBackStack() })
        }

        composable<EditProfileRoute> {
            ProfileScreen(onBack = { navController.popBackStack() })
        }

        composable<FavoritesRoute> {
            FavoritesScreen(
                onBack = { navController.popBackStack() },
                onNavigateToItem = { id -> navController.navigate(ItemDetailRoute(id)) }
            )
        }

        composable<SettingsRoute> {
            SettingsScreen(
                onBack = { navController.popBackStack() },
                onThemeChanged = onThemeChanged
            )
        }

        composable<NotificationsRoute> {
            NotificationsScreen(onBack = { navController.popBackStack() })
        }

        composable<PromotionsRoute> {
            PromotionsScreen(
                onBack = { navController.popBackStack() },
                onUsePromotion = {
                    navController.navigateToTab(SearchRoute)
                }
            )
        }

        composable<RewardsRoute> {
            RewardsScreen(onBack = { navController.popBackStack() })
        }

        composable<HelpRoute> {
            HelpCenterScreen(
                onBack = { navController.popBackStack() },
                onNavigateToFaq = { category -> navController.navigate(FaqRoute(category)) },
                onNavigateToContact = { navController.navigate(ContactRoute) },
                onNavigateToArticle = { id -> navController.navigate(HelpArticleRoute(id)) }
            )
        }

        composable<FaqRoute> { backStackEntry ->
            val route = backStackEntry.toRoute<FaqRoute>()
            FaqScreen(
                initialCategory = route.category,
                onBack = { navController.popBackStack() }
            )
        }

        composable<ContactRoute> {
            ContactScreen(onBack = { navController.popBackStack() })
        }

        composable<HelpArticleRoute> { backStackEntry ->
            val route = backStackEntry.toRoute<HelpArticleRoute>()
            HelpArticleScreen(
                articleId = route.articleId,
                onBack = { navController.popBackStack() }
            )
        }

        composable<AboutRoute> {
            AboutScreen(onBack = { navController.popBackStack() })
        }

        composable<PrivacyRoute> {
            PrivacyScreen(onBack = { navController.popBackStack() })
        }

        composable<TermsRoute> {
            TermsScreen(onBack = { navController.popBackStack() })
        }
    }
}

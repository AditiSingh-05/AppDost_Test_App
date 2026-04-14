package com.example.fooddeliveryapp.navigation

import kotlinx.serialization.Serializable

@Serializable
object HomeRoute

@Serializable
object LoginRoute

@Serializable
object RegisterRoute

@Serializable
object ForgotPasswordRoute

@Serializable
data class VerifyEmailRoute(val token: String = "")

@Serializable
object OnboardingRoute

@Serializable
object SearchRoute

@Serializable
data class CategoryRoute(val type: String)

@Serializable
data class ItemDetailRoute(val id: String)

@Serializable
object CartRoute

@Serializable
object CheckoutRoute

@Serializable
data class OrderConfirmationRoute(val orderId: String)

@Serializable
data class OrderDetailRoute(val id: String)

@Serializable
data class OrderTrackingRoute(val id: String)

@Serializable
object ProfileRoute

@Serializable
object EditProfileRoute

@Serializable
object AddressesRoute

@Serializable
object FavoritesRoute

@Serializable
object RewardsRoute

@Serializable
object NotificationsRoute

@Serializable
object SettingsRoute

@Serializable
object OrdersRoute

@Serializable
object PromotionsRoute

@Serializable
object HelpRoute

@Serializable
data class FaqRoute(val category: String? = null)

@Serializable
object ContactRoute

@Serializable
data class HelpArticleRoute(val articleId: String)

@Serializable
object AboutRoute

@Serializable
object PrivacyRoute

@Serializable
object TermsRoute

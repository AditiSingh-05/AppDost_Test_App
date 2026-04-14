package com.example.fooddeliveryapp.util

object Constants {
    const val APP_NAME = "FoodDash"
    const val BASE_IMAGE_URL = "https://images.unsplash.com/photo-"
    const val DEFAULT_PAGE_SIZE = 20
    const val SEARCH_DEBOUNCE_MS = 300L
    const val MAX_RECENT_SEARCHES = 10
    const val MIN_PASSWORD_LENGTH = 8
    const val MAX_SPECIAL_INSTRUCTIONS = 200
    const val MIN_QUANTITY = 1
    const val MAX_QUANTITY = 20
    const val PROMO_AUTO_ADVANCE_MS = 5000L
    const val ORDER_REFRESH_INTERVAL_MS = 10000L
    const val ONBOARDING_COMPLETED_KEY = "onboarding_completed"
    const val AUTH_TOKEN_KEY = "auth_token"
    const val REMEMBER_ME_KEY = "remember_me"
    const val THEME_MODE_KEY = "theme_mode"
    const val RECENT_SEARCHES_KEY = "recent_searches"
    const val MAX_FAILED_LOGIN_ATTEMPTS = 5
    const val RATE_LIMIT_DURATION_MS = 60000L
    const val DATASTORE_NAME = "fooddash_preferences"
    const val DELIVERY_FEE_CENTS = 299
    const val SERVICE_FEE_CENTS = 199
    const val TAX_RATE = 0.0825
    const val FREE_DELIVERY_THRESHOLD_CENTS = 2500
}

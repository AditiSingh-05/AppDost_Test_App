package com.example.fooddeliveryapp.data.local

import com.example.fooddeliveryapp.data.model.DiscountType
import com.example.fooddeliveryapp.data.model.Promotion

object PromotionData {
    val promotions = listOf(
        Promotion("promo_1", "WELCOME50", "50% Off Your First Order", "New to FoodDash? Get 50% off your first order up to \$15!", "https://images.unsplash.com/photo-1504674900247-0877df9cc836?w=600", DiscountType.PERCENTAGE, 50, 1000, 1500, System.currentTimeMillis() + 2592000000, "First order only. Max discount \$15."),
        Promotion("promo_2", "FREEDEL", "Free Delivery", "Enjoy free delivery on orders over \$20!", "https://images.unsplash.com/photo-1565299624946-b28f40a0ae38?w=600", DiscountType.FREE_DELIVERY, 0, 2000, 299, System.currentTimeMillis() + 1728000000, "Minimum order \$20. No max."),
        Promotion("promo_3", "SAVE10", "Save \$10", "Get \$10 off orders over \$35. Limited time only!", "https://images.unsplash.com/photo-1568901346375-23c9450c58cd?w=600", DiscountType.FIXED, 1000, 3500, 1000, System.currentTimeMillis() + 864000000, "Minimum order \$35."),
        Promotion("promo_4", "BOGO", "Buy One Get One Free", "Order any pizza and get a second one free!", "https://images.unsplash.com/photo-1574071318508-1cdbab80d002?w=600", DiscountType.BOGO, 0, 1500, 2000, System.currentTimeMillis() + 604800000, "Pizza category only. Cheaper item is free. Max \$20."),
        Promotion("promo_5", "LATE20", "20% Off Late Night", "20% off all orders placed between 10 PM and 2 AM!", "https://images.unsplash.com/photo-1555939594-58d7cb561ad1?w=600", DiscountType.PERCENTAGE, 20, 1200, 800, System.currentTimeMillis() + 1209600000, "Valid 10 PM - 2 AM only."),
        Promotion("promo_6", "FAMILY", "Family Bundle Deal", "\$15 off orders over \$50. Feed the whole family!", "https://images.unsplash.com/photo-1504674900247-0877df9cc836?w=600", DiscountType.FIXED, 1500, 5000, 1500, System.currentTimeMillis() + 1814400000, "Minimum order \$50.")
    )
}

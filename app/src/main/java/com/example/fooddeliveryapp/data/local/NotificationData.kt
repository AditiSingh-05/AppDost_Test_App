package com.example.fooddeliveryapp.data.local

import com.example.fooddeliveryapp.data.model.Notification
import com.example.fooddeliveryapp.data.model.NotificationType

object NotificationData {
    val notifications = listOf(
        Notification("notif_01", NotificationType.ORDER_UPDATE, "Order Delivered!", "Your order #ord_004 has been delivered. Enjoy your meal!", System.currentTimeMillis() - 3600000, true, "order/ord_004"),
        Notification("notif_02", NotificationType.PROMOTION, "50% Off This Weekend! 🎉", "Use code WEEKEND50 for half off your next order!", System.currentTimeMillis() - 7200000, false, "promotions"),
        Notification("notif_03", NotificationType.ORDER_UPDATE, "Order Picked Up", "Marcus is on his way with your food! Track live.", System.currentTimeMillis() - 10800000, true, "tracking/ord_001"),
        Notification("notif_04", NotificationType.REWARD, "You Earned 50 Points! ⭐", "You earned 50 reward points from your last order.", System.currentTimeMillis() - 14400000, false, "rewards"),
        Notification("notif_05", NotificationType.GENERAL, "New Restaurant Added", "Check out Sakura Sushi - now available on FoodDash!", System.currentTimeMillis() - 18000000, false),
        Notification("notif_06", NotificationType.ORDER_UPDATE, "Order Confirmed", "Your order #ord_002 has been confirmed and is being prepared.", System.currentTimeMillis() - 21600000, true, "order/ord_002"),
        Notification("notif_07", NotificationType.PROMOTION, "Free Delivery Today! 🚗", "All orders over \$15 get free delivery. Order now!", System.currentTimeMillis() - 25200000, false, "promotions"),
        Notification("notif_08", NotificationType.REWARD, "Level Up! Silver Member 🥈", "Congratulations! You've reached Silver tier status.", System.currentTimeMillis() - 28800000, true, "rewards"),
        Notification("notif_09", NotificationType.ORDER_UPDATE, "Rate Your Order", "How was your order from Pizza Palace? Leave a review!", System.currentTimeMillis() - 32400000, false, "order/ord_005"),
        Notification("notif_10", NotificationType.GENERAL, "App Update Available", "Update to the latest version for new features and bug fixes.", System.currentTimeMillis() - 36000000, true),
        Notification("notif_11", NotificationType.PROMOTION, "Flash Sale! 30% Off Sushi 🍣", "For the next 2 hours, get 30% off all sushi orders!", System.currentTimeMillis() - 43200000, false, "promotions"),
        Notification("notif_12", NotificationType.ORDER_UPDATE, "Order Cancelled", "Your order #ord_012 has been cancelled. Refund processing.", System.currentTimeMillis() - 86400000, true, "order/ord_012"),
        Notification("notif_13", NotificationType.REWARD, "Reward Expiring Soon! ⏰", "Your free dessert reward expires in 3 days. Use it now!", System.currentTimeMillis() - 129600000, false, "rewards"),
        Notification("notif_14", NotificationType.GENERAL, "Scheduled Maintenance", "Scheduled maintenance on Sunday 2-4 AM. Brief downtime expected.", System.currentTimeMillis() - 172800000, true),
        Notification("notif_15", NotificationType.PROMOTION, "Happy Hour Deals! 🍔", "4-6 PM daily: 20% off burgers and sandwiches!", System.currentTimeMillis() - 216000000, false, "promotions"),
        Notification("notif_16", NotificationType.ORDER_UPDATE, "Order Ready!", "Your order is ready and waiting for a driver.", System.currentTimeMillis() - 259200000, true, "order/ord_006"),
        Notification("notif_17", NotificationType.REWARD, "Birthday Treat! 🎂", "Happy birthday! Here's a free dessert on us!", System.currentTimeMillis() - 302400000, false, "rewards"),
        Notification("notif_18", NotificationType.GENERAL, "Refer a Friend", "Refer a friend and both get \$10 off your next order!", System.currentTimeMillis() - 345600000, true),
        Notification("notif_19", NotificationType.PROMOTION, "Weekend Special 🌮", "Buy 2 entrees, get 1 free this Saturday!", System.currentTimeMillis() - 432000000, false, "promotions"),
        Notification("notif_20", NotificationType.ORDER_UPDATE, "Reorder Your Favorites", "It's been a while! Reorder your favorite Butter Chicken?", System.currentTimeMillis() - 518400000, false, "item/i1")
    )
}

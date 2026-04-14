package com.example.fooddeliveryapp.data.local

import com.example.fooddeliveryapp.data.model.PointsHistoryItem
import com.example.fooddeliveryapp.data.model.Reward
import com.example.fooddeliveryapp.data.model.RewardTier

object RewardsData {
    val tiers = listOf(
        RewardTier("Bronze", 0, listOf("Earn 1 point per \$1 spent", "Birthday reward", "Access to member deals")),
        RewardTier("Silver", 500, listOf("Earn 1.5 points per \$1 spent", "Free delivery once a month", "Priority support", "Birthday reward")),
        RewardTier("Gold", 1500, listOf("Earn 2 points per \$1 spent", "Free delivery every week", "Early access to promotions", "Exclusive menu items", "Birthday reward")),
        RewardTier("Platinum", 5000, listOf("Earn 3 points per \$1 spent", "Unlimited free delivery", "Personal concierge", "VIP events", "Exclusive partner perks", "Birthday reward"))
    )

    val rewards = listOf(
        Reward("reward_1", "Free Dessert", 200, "Redeem for any dessert item up to \$10"),
        Reward("reward_2", "Free Delivery Pass (7 days)", 300, "Free delivery on all orders for one week"),
        Reward("reward_3", "\$5 Off Coupon", 150, "Get \$5 off your next order, no minimum"),
        Reward("reward_4", "\$10 Off Coupon", 280, "Get \$10 off orders over \$25"),
        Reward("reward_5", "Premium Item Upgrade", 400, "Upgrade any item to premium/large size")
    )

    val pointsBalance = 750

    val pointsHistory = listOf(
        PointsHistoryItem("ph_01", "Order #ord_004", 55, System.currentTimeMillis() - 86400000, true),
        PointsHistoryItem("ph_02", "Order #ord_005", 41, System.currentTimeMillis() - 172800000, true),
        PointsHistoryItem("ph_03", "Redeemed: Free Dessert", -200, System.currentTimeMillis() - 259200000, false),
        PointsHistoryItem("ph_04", "Order #ord_006", 50, System.currentTimeMillis() - 345600000, true),
        PointsHistoryItem("ph_05", "Bonus: Double Points Day", 100, System.currentTimeMillis() - 432000000, true),
        PointsHistoryItem("ph_06", "Order #ord_007", 30, System.currentTimeMillis() - 518400000, true),
        PointsHistoryItem("ph_07", "Order #ord_008", 10, System.currentTimeMillis() - 604800000, true),
        PointsHistoryItem("ph_08", "Redeemed: \$5 Off Coupon", -150, System.currentTimeMillis() - 691200000, false),
        PointsHistoryItem("ph_09", "Order #ord_009", 57, System.currentTimeMillis() - 777600000, true),
        PointsHistoryItem("ph_10", "Referral Bonus", 200, System.currentTimeMillis() - 864000000, true)
    )
}

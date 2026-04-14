package com.example.fooddeliveryapp.data.local

import com.example.fooddeliveryapp.data.model.Address
import com.example.fooddeliveryapp.data.model.DriverInfo
import com.example.fooddeliveryapp.data.model.Order
import com.example.fooddeliveryapp.data.model.OrderItem
import com.example.fooddeliveryapp.data.model.OrderStatus

object OrderData {

    private val defaultAddress = AddressData.addresses[0]
    private val driver1 = DriverInfo("Marcus Thompson", "https://images.unsplash.com/photo-1506794778202-cad84cf45f1d?w=200", "Toyota Camry", "IL-FD1234", 4.8f, "+1 (555) 111-2222")
    private val driver2 = DriverInfo("Priya Patel", "https://images.unsplash.com/photo-1534528741775-53994a69daeb?w=200", "Honda Civic", "IL-FD5678", 4.9f, "+1 (555) 333-4444")

    private fun item(idx: Int, qty: Int = 1): OrderItem {
        val food = FoodItemData.foodItems[idx % FoodItemData.foodItems.size]
        return OrderItem(food, qty, emptyMap(), "", food.price, food.price * qty)
    }

    val orders = listOf(
        Order("ord_001", listOf(item(0, 1), item(13, 2)), OrderStatus.ON_THE_WAY, System.currentTimeMillis() - 1800000, defaultAddress, "25-35 min", 3997, 299, 199, 330, 200, 0, 5025, driver1),
        Order("ord_002", listOf(item(30), item(31)), OrderStatus.PREPARING, System.currentTimeMillis() - 900000, defaultAddress, "20-30 min", 2998, 299, 199, 247, 0, 0, 3743, null),
        Order("ord_003", listOf(item(60, 2)), OrderStatus.CONFIRMED, System.currentTimeMillis() - 300000, AddressData.addresses[1], "15-25 min", 2598, 0, 199, 214, 100, 500, 2611, null),
        Order("ord_004", listOf(item(0), item(1), item(5)), OrderStatus.DELIVERED, System.currentTimeMillis() - 86400000, defaultAddress, "30-40 min", 4347, 299, 199, 359, 300, 0, 5504, driver1),
        Order("ord_005", listOf(item(13), item(20)), OrderStatus.DELIVERED, System.currentTimeMillis() - 172800000, defaultAddress, "25-35 min", 3098, 299, 199, 256, 200, 0, 4052, driver2),
        Order("ord_006", listOf(item(30, 2), item(32)), OrderStatus.DELIVERED, System.currentTimeMillis() - 259200000, AddressData.addresses[1], "20-30 min", 4397, 0, 199, 363, 0, 0, 4959, driver1),
        Order("ord_007", listOf(item(40, 1), item(42)), OrderStatus.DELIVERED, System.currentTimeMillis() - 345600000, defaultAddress, "15-25 min", 2198, 299, 199, 181, 150, 0, 3027, driver2),
        Order("ord_008", listOf(item(50)), OrderStatus.DELIVERED, System.currentTimeMillis() - 432000000, defaultAddress, "10-15 min", 499, 299, 199, 41, 0, 0, 1038, driver1),
        Order("ord_009", listOf(item(60, 3), item(62)), OrderStatus.DELIVERED, System.currentTimeMillis() - 518400000, AddressData.addresses[2], "20-30 min", 4796, 299, 199, 396, 0, 0, 5690, driver2),
        Order("ord_010", listOf(item(70), item(71)), OrderStatus.DELIVERED, System.currentTimeMillis() - 604800000, defaultAddress, "20-30 min", 2798, 299, 199, 231, 0, 0, 3527, driver1),
        Order("ord_011", listOf(item(80)), OrderStatus.DELIVERED, System.currentTimeMillis() - 691200000, defaultAddress, "15-25 min", 1299, 299, 199, 107, 100, 0, 2004, driver2),
        Order("ord_012", listOf(item(10)), OrderStatus.CANCELLED, System.currentTimeMillis() - 777600000, defaultAddress, "25-35 min", 1499, 299, 199, 124, 0, 0, 2121, null),
        Order("ord_013", listOf(item(25)), OrderStatus.CANCELLED, System.currentTimeMillis() - 864000000, AddressData.addresses[1], "20-30 min", 1599, 299, 199, 132, 0, 0, 2229, null),
        Order("ord_014", listOf(item(90, 2)), OrderStatus.SCHEDULED, System.currentTimeMillis() + 7200000, defaultAddress, "20-30 min", 2798, 299, 199, 231, 200, 0, 3727, null),
        Order("ord_015", listOf(item(100), item(101)), OrderStatus.SCHEDULED, System.currentTimeMillis() + 14400000, AddressData.addresses[1], "25-35 min", 2698, 0, 199, 223, 0, 500, 2620, null)
    )
}

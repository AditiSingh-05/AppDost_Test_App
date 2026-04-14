package com.example.fooddeliveryapp.data.local

import com.example.fooddeliveryapp.data.model.Address

object AddressData {
    val addresses = listOf(
        Address("addr_1", "Home", "742 Evergreen Terrace", "Apt 4B", "Springfield", "IL", "62704", "Leave at the door", isDefault = true),
        Address("addr_2", "Work", "200 Innovation Drive", "Suite 300", "Springfield", "IL", "62701", "Reception desk"),
        Address("addr_3", "Mom's House", "123 Maple Street", "", "Shelbyville", "IL", "62565", "Ring doorbell twice")
    )
}

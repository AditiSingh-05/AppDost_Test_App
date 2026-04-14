package com.example.fooddeliveryapp.data.repository

import com.example.fooddeliveryapp.data.local.AddressData
import com.example.fooddeliveryapp.data.local.UserData
import com.example.fooddeliveryapp.data.model.Address
import com.example.fooddeliveryapp.data.model.User
import com.example.fooddeliveryapp.util.ApiSimulator
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.flow

class UserRepository {

    private val addressesState = MutableStateFlow(AddressData.addresses.toMutableList())
    private val userState = MutableStateFlow(UserData.demoUser)

    fun getProfile(): Flow<User> = flow {
        ApiSimulator.simulateDelay()
        emit(userState.value)
    }

    fun updateProfile(user: User): Flow<User> = flow {
        ApiSimulator.simulateDelay()
        userState.value = user
        emit(user)
    }

    fun getAddresses(): Flow<List<Address>> = flow {
        ApiSimulator.simulateDelay()
        emit(addressesState.value.toList())
    }

    fun addAddress(address: Address): Flow<Address> = flow {
        ApiSimulator.simulateDelay()
        val newAddress = address.copy(id = "addr_${System.currentTimeMillis()}")
        addressesState.value = (addressesState.value + newAddress).toMutableList()
        emit(newAddress)
    }

    fun updateAddress(address: Address): Flow<Address> = flow {
        ApiSimulator.simulateDelay()
        val index = addressesState.value.indexOfFirst { it.id == address.id }
        if (index >= 0) {
            val updated = addressesState.value.toMutableList()
            updated[index] = address
            addressesState.value = updated
        }
        emit(address)
    }

    fun deleteAddress(id: String): Flow<Boolean> = flow {
        ApiSimulator.simulateDelay()
        addressesState.value = addressesState.value.filter { it.id != id }.toMutableList()
        emit(true)
    }

    fun setDefaultAddress(id: String): Flow<Boolean> = flow {
        ApiSimulator.simulateDelay()
        addressesState.value = addressesState.value.map {
            it.copy(isDefault = it.id == id)
        }.toMutableList()
        emit(true)
    }
}

package com.example.fooddeliveryapp.di

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import com.example.fooddeliveryapp.data.repository.AuthRepository
import com.example.fooddeliveryapp.data.repository.CartRepository
import com.example.fooddeliveryapp.data.repository.FavoritesRepository
import com.example.fooddeliveryapp.data.repository.FoodRepository
import com.example.fooddeliveryapp.data.repository.NotificationRepository
import com.example.fooddeliveryapp.data.repository.OrderRepository
import com.example.fooddeliveryapp.data.repository.PromotionRepository
import com.example.fooddeliveryapp.data.repository.ReviewRepository
import com.example.fooddeliveryapp.data.repository.RewardsRepository
import com.example.fooddeliveryapp.data.repository.UserRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides
    @Singleton
    fun provideFoodRepository(): FoodRepository = FoodRepository()

    @Provides
    @Singleton
    fun provideOrderRepository(): OrderRepository = OrderRepository()

    @Provides
    @Singleton
    fun provideAuthRepository(dataStore: DataStore<Preferences>): AuthRepository = AuthRepository(dataStore)

    @Provides
    @Singleton
    fun provideUserRepository(): UserRepository = UserRepository()

    @Provides
    @Singleton
    fun provideReviewRepository(): ReviewRepository = ReviewRepository()

    @Provides
    @Singleton
    fun providePromotionRepository(): PromotionRepository = PromotionRepository()

    @Provides
    @Singleton
    fun provideNotificationRepository(): NotificationRepository = NotificationRepository()

    @Provides
    @Singleton
    fun provideRewardsRepository(): RewardsRepository = RewardsRepository()

    @Provides
    @Singleton
    fun provideCartRepository(): CartRepository = CartRepository()

    @Provides
    @Singleton
    fun provideFavoritesRepository(): FavoritesRepository = FavoritesRepository()
}

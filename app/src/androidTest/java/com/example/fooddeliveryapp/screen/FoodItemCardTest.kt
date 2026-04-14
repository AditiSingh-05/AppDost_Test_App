package com.example.fooddeliveryapp.screen

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.example.fooddeliveryapp.data.model.FoodItem
import com.example.fooddeliveryapp.ui.components.food.FoodItemCard
import org.junit.Rule
import org.junit.Test

class FoodItemCardTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    private val testItem = FoodItem(
        id = "food1",
        name = "Test Burger",
        description = "A delicious test burger",
        price = 999,
        imageUrl = "https://example.com/burger.jpg",
        category = "Burgers",
        rating = 4.5f,
        ratingCount = 100,
        calories = 500,
        deliveryTime = "20 min"
    )

    @Test
    fun foodItemCard_displaysName() {
        composeTestRule.setContent {
            FoodItemCard(
                foodItem = testItem,
                onItemClick = {},
                onFavoriteClick = {},
                onAddToCartClick = {}
            )
        }
        composeTestRule.onNodeWithText("Test Burger").assertIsDisplayed()
    }

    @Test
    fun foodItemCard_displaysCategory() {
        composeTestRule.setContent {
            FoodItemCard(foodItem = testItem, onItemClick = {})
        }
        composeTestRule.onNodeWithText("Burgers").assertIsDisplayed()
    }

    @Test
    fun foodItemCard_displaysPrice() {
        composeTestRule.setContent {
            FoodItemCard(foodItem = testItem, onItemClick = {})
        }
        composeTestRule.onNodeWithText("$9.99").assertIsDisplayed()
    }

    @Test
    fun foodItemCard_displaysRating() {
        composeTestRule.setContent {
            FoodItemCard(foodItem = testItem, onItemClick = {})
        }
        composeTestRule.onNodeWithText("4.5").assertIsDisplayed()
    }

    @Test
    fun foodItemCard_clickCallsHandler() {
        var clicked = false
        composeTestRule.setContent {
            FoodItemCard(
                foodItem = testItem,
                onItemClick = { clicked = true }
            )
        }
        composeTestRule.onNodeWithText("Test Burger").performClick()
        assert(clicked)
    }

    @Test
    fun foodItemCard_favoriteClickCallsHandler() {
        var favoriteClicked = false
        composeTestRule.setContent {
            FoodItemCard(
                foodItem = testItem,
                onItemClick = {},
                onFavoriteClick = { favoriteClicked = true }
            )
        }
        composeTestRule.onNodeWithContentDescription("Favorite").performClick()
        assert(favoriteClicked)
    }

    @Test
    fun foodItemCard_addToCartClickCallsHandler() {
        var addToCartClicked = false
        composeTestRule.setContent {
            FoodItemCard(
                foodItem = testItem,
                onItemClick = {},
                onAddToCartClick = { addToCartClicked = true }
            )
        }
        composeTestRule.onNodeWithContentDescription("Add to cart").performClick()
        assert(addToCartClicked)
    }
}

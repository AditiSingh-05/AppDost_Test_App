package com.example.fooddeliveryapp.screen

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.example.fooddeliveryapp.ui.components.shared.StarRating
import org.junit.Rule
import org.junit.Test

class StarRatingTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun starRating_displaysCorrectNumberOfStars() {
        composeTestRule.setContent {
            StarRating(value = 3.0f, maxStars = 5)
        }
        for (i in 1..5) {
            composeTestRule.onNodeWithContentDescription("Star $i").assertIsDisplayed()
        }
    }

    @Test
    fun starRating_interactiveMode_handlesClick() {
        var rating = 0f
        composeTestRule.setContent {
            StarRating(
                value = rating,
                readOnly = false,
                onRatingChanged = { rating = it }
            )
        }
        composeTestRule.onNodeWithContentDescription("Star 4").performClick()
        assert(rating == 4.0f)
    }

    @Test
    fun starRating_readOnlyMode_doesNotChangeOnClick() {
        var rating = 3.0f
        composeTestRule.setContent {
            StarRating(
                value = rating,
                readOnly = true,
                onRatingChanged = { rating = it }
            )
        }
        composeTestRule.onNodeWithContentDescription("Star 1").performClick()
        assert(rating == 3.0f)
    }
}

package com.example.fooddeliveryapp.screen

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.example.fooddeliveryapp.ui.components.shared.QuantityStepper
import org.junit.Rule
import org.junit.Test

class QuantityStepperTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun quantityStepper_displaysInitialValue() {
        composeTestRule.setContent {
            QuantityStepper(value = 3, onValueChange = {})
        }
        composeTestRule.onNodeWithText("3").assertIsDisplayed()
    }

    @Test
    fun quantityStepper_increaseButton_incrementsValue() {
        var value = 1
        composeTestRule.setContent {
            QuantityStepper(value = value, onValueChange = { value = it })
        }
        composeTestRule.onNodeWithContentDescription("Increase").performClick()
        assert(value == 2)
    }

    @Test
    fun quantityStepper_decreaseButton_decrementsValue() {
        var value = 3
        composeTestRule.setContent {
            QuantityStepper(value = value, onValueChange = { value = it })
        }
        composeTestRule.onNodeWithContentDescription("Decrease").performClick()
        assert(value == 2)
    }

    @Test
    fun quantityStepper_atMinValue_decreaseDisabled() {
        var value = 1
        composeTestRule.setContent {
            QuantityStepper(value = value, min = 1, onValueChange = { value = it })
        }
        composeTestRule.onNodeWithContentDescription("Decrease").performClick()
        assert(value == 1)
    }

    @Test
    fun quantityStepper_atMaxValue_increaseDisabled() {
        var value = 20
        composeTestRule.setContent {
            QuantityStepper(value = value, max = 20, onValueChange = { value = it })
        }
        composeTestRule.onNodeWithContentDescription("Increase").performClick()
        assert(value == 20)
    }

    @Test
    fun quantityStepper_customBounds_respectedOnClick() {
        var value = 5
        composeTestRule.setContent {
            QuantityStepper(value = value, min = 2, max = 10, onValueChange = { value = it })
        }
        composeTestRule.onNodeWithContentDescription("Increase").performClick()
        assert(value == 6)
    }
}

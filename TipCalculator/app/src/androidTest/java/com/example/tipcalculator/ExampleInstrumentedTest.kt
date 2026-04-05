package com.example.tipcalculator

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performTextInput
import com.example.tipcalculator.ui.theme.TipCalculatorTheme
import org.junit.Rule
import org.junit.Test
import java.text.NumberFormat

class TipCalculatorUITests {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun calculate_20_percent_tip() {
        composeTestRule.setContent {
            TipCalculatorTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    TipTimeLayout()
                }
            }
        }

        // 1. Enter Bill Amount (Ensure this matches your label exactly)
        composeTestRule.onNodeWithText("Bill Amount")
            .performTextInput("10")

        // 2. Enter Tip Percent (Matches the label from your code)
        composeTestRule.onNodeWithText("How was the service?")
            .performTextInput("20")

        // 3. Compare the Result
        val expectedTip = NumberFormat.getCurrencyInstance().format(2.0)

        // 'substring = true' makes the search more flexible
        composeTestRule.onNodeWithText(text = expectedTip, substring = true)
            .assertExists("The calculated tip amount $expectedTip was not found on screen.")
    }
}
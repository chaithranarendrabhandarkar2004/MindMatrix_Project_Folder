package com.example.tipcalculator

import org.junit.Assert.assertEquals
import org.junit.Test
import java.text.NumberFormat

class TipCalculatorTests {

    @Test
    fun calculateTip_20PercentNoRoundup() {
        val amount = 10.00
        val tipPercent = 20.00

        // Format the expected value using 2.0 (Double) to match the currency logic
        val expectedTip = NumberFormat.getCurrencyInstance().format(2.0)

        // This will now find the function because it is no longer 'private' inside a class
        val actualTip = calculateTip(amount = amount, tipPercent = tipPercent, roundUp = false)

        assertEquals(expectedTip, actualTip)
    }
}
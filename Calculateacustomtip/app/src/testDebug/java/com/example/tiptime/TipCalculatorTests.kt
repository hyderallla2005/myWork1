package com.example.tiptime

import androidx.compose.ui.util.fastCbrt
import com.example.calculateacustomtip.calculateTip
import junit.framework.TestCase.assertEquals
import org.junit.Test
import java.text.NumberFormat

class TipCalculatorTests {
    @Test
    fun calculateTip_20PercentNoRoundup(){
        val amount =10.00
        val tipPercent =20.00

        val expectedTip  = NumberFormat.getCurrencyInstance().format(2)

        val actualTip = calculateTip(amount = amount,tipPercent=tipPercent, false)

        assertEquals(expectedTip,actualTip)
    }
}
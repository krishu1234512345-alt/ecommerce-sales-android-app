package com.krishnaparekh.salesapp

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import com.github.takahirom.roborazzi.captureRoboImage
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(sdk = [34], qualifiers = "w411dp-h891dp-xhdpi")
class SalesAppTest {
    @get:Rule val rule = createAndroidComposeRule<MainActivity>()

    @Test fun moneyUsesIndianUnits() {
        assertEquals("₹7.03 crore", inr(70_285_702)); assertEquals("₹4.5 lakh", inr(452_185)); assertEquals("1,20,378", grouped(120_378)); assertEquals("5 Apr", shortDate("2022-04-05"))
    }

    @Test fun everyScreenOpens() {
        rule.onNodeWithText("₹7.03 crore").assertExists()
        rule.onRoot().captureRoboImage("../images/1_home.png")
        listOf("Products" to "Sets and kurtas lead", "States" to "Maharashtra", "Forecast" to "15,924 units", "Restock" to "JNE3797-KR-L").forEachIndexed { i, (tab, expected) ->
            rule.onNodeWithText(tab).performClick(); rule.waitForIdle()
            rule.onNodeWithText(expected).assertExists()
            rule.onRoot().captureRoboImage("../images/${i + 2}_${tab.lowercase()}.png")
        }
    }

    @Test fun forecastChangesWithProductGroup() {
        rule.onNodeWithText("Forecast").performClick(); rule.onNodeWithText("Set").performClick(); rule.waitForIdle()
        rule.onNodeWithText("5,890 units").assertExists()
    }
}

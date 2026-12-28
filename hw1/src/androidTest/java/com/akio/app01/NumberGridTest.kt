package com.akio.app01

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import org.junit.Rule
import org.junit.Test

class NumberGridTest {
    @get:Rule
    val compose = createAndroidComposeRule<MainActivity>()

    @Test
    fun numbersSurviveRecreation() {
        val add = compose.onNodeWithText(compose.activity.getString(R.string.add_item))
        compose.onNodeWithText("0").assertDoesNotExist()
        repeat(4) { add.performClick() }
        compose.activityRule.scenario.recreate()
        for (number in 0..3) {
            compose.onNodeWithText(number.toString()).assertIsDisplayed()
        }
        add.performClick()
        compose.onNodeWithText("4").assertIsDisplayed()
    }
}

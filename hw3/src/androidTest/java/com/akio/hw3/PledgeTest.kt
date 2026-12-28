package com.akio.hw3

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import org.junit.Rule
import org.junit.Test

class PledgeTest {
    @get:Rule
    val compose = createAndroidComposeRule<MainActivity>()

    @Test
    fun openProjectAndReturnToFilteredList() {
        compose.onNodeWithText("Luma").assertIsDisplayed()
        compose.onNodeWithText("Luma").performClick()
        compose.onNodeWithText("Прогноз Pledge").assertExists()
        compose.onNodeWithContentDescription("Назад").performClick()
        compose.onNodeWithText("Игры").performClick()
        compose.onNodeWithText("Luma").assertDoesNotExist()
        compose.onNodeWithText("Перевал").performClick()
        compose.onNodeWithText("Сбор 62%").assertExists()
        compose.onNodeWithText("74%").assertExists()
        compose.onNodeWithContentDescription("В избранное").performClick()
        compose.activityRule.scenario.recreate()
        compose.onNodeWithContentDescription("Убрать из избранного").assertIsDisplayed()
        compose.onNodeWithContentDescription("Назад").performClick()
        compose.onNodeWithText("Luma").assertDoesNotExist()
        compose.onNodeWithText("Избранное").performClick()
        compose.onNodeWithText("Перевал").assertIsDisplayed()
        compose.onNodeWithText("Эхо").assertDoesNotExist()
        compose.onNodeWithContentDescription("Убрать из избранного").performClick()
        compose.activityRule.scenario.recreate()
        compose.onNodeWithText("Перевал").assertDoesNotExist()
    }

    @Test
    fun searchByAuthorAndSupport() {
        compose.onNode(hasSetTextAction()).performTextInput("north")
        compose.onNodeWithText("Перевал").assertDoesNotExist()
        compose.onNodeWithText("Luma").performClick()
        compose.onNodeWithText("Поддержать проект").performClick()
        compose.onNodeWithText("Поддержать").performClick()
        compose.onNodeWithContentDescription("Назад").performClick()
        compose.onNodeWithText("Участие").performClick()
        compose.onNodeWithText("Luma").assertIsDisplayed()
        compose.onNodeWithText("Перевал").assertDoesNotExist()
    }

    @Test
    fun returnToLastCard() {
        compose.onNodeWithText("Эхо").performScrollTo().performClick()
        compose.onNodeWithText("Сбор 45%").assertExists()
        compose.activityRule.scenario.recreate()
        compose.onNodeWithText("Прогноз Pledge").assertExists()
        compose.onNodeWithContentDescription("Назад").performClick()
        compose.onNodeWithText("Эхо").assertIsDisplayed()
    }

}

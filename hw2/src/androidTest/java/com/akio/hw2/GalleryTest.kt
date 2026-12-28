package com.akio.hw2

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

class GalleryTest {
    @get:Rule
    val compose = createComposeRule()

    @Test
    fun retryAfterError() {
        var requests = 0
        compose.setContent {
            GalleryScreen(GalleryState(error = true), { requests++ }, {})
        }
        compose.onNodeWithText("Повторить").performClick()
        compose.runOnIdle { assertEquals(1, requests) }
    }

    @Test
    fun photoNumbersStartAtOne() {
        val photo = Photo("1", "android.resource://com.akio.hw2/${R.mipmap.ic_launcher}", 1f)
        var selected = 0
        compose.setContent {
            val state = GalleryState(photos = listOf(photo), endReached = true)
            GalleryScreen(state, {}, { selected = it })
        }
        val first = hasContentDescription("Фото №1")
        compose.waitUntil(5000) { compose.onAllNodes(first).fetchSemanticsNodes().isNotEmpty() }
        compose.onNode(first).performClick()
        compose.runOnIdle { assertEquals(1, selected) }
    }
}

package com.joel.composemultiplatformuitest

import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.v2.runComposeUiTest
import com.joel.composemultiplatformuitest.feed.FeedScreen
import com.joel.composemultiplatformuitest.feed.FeedUiState
import kotlinx.coroutines.delay
import kotlin.test.Test

@OptIn(ExperimentalTestApi::class)
class FeedScreenTest {

    @Test
    fun feedScreen_showsLoadingIndicator() = runComposeUiTest {
        setContent {
            FeedScreen(state = FeedUiState.Loading)
        }

        onNodeWithTag("loading_indicator").assertIsDisplayed()
    }

    @Test
    fun feedScreen_showsContentItems() = runComposeUiTest {
        setContent {
            FeedScreen(state = FeedUiState.Content(listOf("Article 1", "Article 2")))
        }

        onNodeWithTag("feed_list").assertIsDisplayed()
    }

    @Test
    fun feedScreen_showsLoadingThenContent() = runComposeUiTest {
        var state by mutableStateOf<FeedUiState>(FeedUiState.Loading)

        setContent {
            LaunchedEffect(Unit) {
                // delay() puts the coroutine to sleep; waitForIdle() sees
                // an empty queue and assumes the app is done.
                delay(1000)
                state = FeedUiState.Content(listOf("Article 1", "Article 2", "Article 3"))
            }
            FeedScreen(state = state)
        }

        // Check initial state
        onNodeWithTag("loading_indicator").assertIsDisplayed()

        // Instead of waitForIdle(), we explicitly wait for the condition.
        // This tells the test to pump the clock until the tag appears.
        waitUntil(timeoutMillis = 1000) {
            // Returns true when the node exists
            onAllNodesWithTag("feed_list").fetchSemanticsNodes().isNotEmpty()
        }

        onNodeWithTag("feed_list").assertIsDisplayed()
    }
}

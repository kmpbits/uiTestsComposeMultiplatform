package com.joel.composemultiplatformuitest

import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.v2.runComposeUiTest
import com.joel.composemultiplatformuitest.home.HomeScreen
import kotlin.test.Test

@OptIn(ExperimentalTestApi::class)
class HomeScreenTest {

    @Test
    fun homeScreen_titleIsVisible() = runComposeUiTest {
        setContent {
            HomeScreen()
        }

        onNodeWithText("Home").assertIsDisplayed()
    }

    @Test
    fun homeScreen_navigationButtonsAreVisible() = runComposeUiTest {
        setContent {
            HomeScreen()
        }

        onNodeWithText("Go to Login").assertIsDisplayed()
        onNodeWithText("Go to Feed").assertIsDisplayed()
    }
}

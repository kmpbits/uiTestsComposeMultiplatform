package com.joel.composemultiplatformuitest

import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.test.v2.runComposeUiTest
import com.joel.composemultiplatformuitest.login.LoginScreen
import kotlin.test.Test
import kotlin.test.assertTrue

@OptIn(ExperimentalTestApi::class)
class LoginScreenTest {

    @Test
    fun loginScreen_showsErrorWhenEmailIsEmpty() = runComposeUiTest {
        setContent {
            LoginScreen(onLoginSuccess = {})
        }

        onNodeWithTag("submit_button").performClick()

        onNodeWithText("Email cannot be empty").assertIsDisplayed()
    }

    @Test
    fun loginScreen_navigatesOnValidInput() = runComposeUiTest {
        var navigated = false

        setContent {
            LoginScreen(onLoginSuccess = { navigated = true })
        }

        onNodeWithTag("email_field").performTextInput("test@example.com")
        onNodeWithTag("password_field").performTextInput("hunter2")
        onNodeWithTag("submit_button").performClick()

        assertTrue(navigated)
    }
}

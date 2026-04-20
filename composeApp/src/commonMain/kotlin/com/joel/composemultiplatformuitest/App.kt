package com.joel.composemultiplatformuitest

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.joel.composemultiplatformuitest.feed.FeedScreen
import com.joel.composemultiplatformuitest.feed.FeedViewModel
import com.joel.composemultiplatformuitest.home.HomeScreen
import com.joel.composemultiplatformuitest.login.LoginScreen

@Composable
fun App() {
    MaterialTheme {
        var currentScreen by remember { mutableStateOf<Screen>(Screen.Home) }

        when (currentScreen) {
            Screen.Home -> HomeScreen(
                onNavigateToLogin = { currentScreen = Screen.Login },
                onNavigateToFeed = { currentScreen = Screen.Feed },
            )
            Screen.Login -> LoginScreen(
                onLoginSuccess = { currentScreen = Screen.Feed },
                onBackClick = { currentScreen = Screen.Home }
            )
            Screen.Feed -> {
                val feedViewModel: FeedViewModel = viewModel { FeedViewModel() }
                val feedState by feedViewModel.state.collectAsStateWithLifecycle()

                FeedScreen(
                    state = feedState,
                    onBackClick = { currentScreen = Screen.Home }
                )
            }
        }
    }
}

private sealed interface Screen {
    data object Home : Screen
    data object Login : Screen
    data object Feed : Screen
}

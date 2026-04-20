package com.joel.composemultiplatformuitest.feed

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class FeedViewModel : ViewModel() {
    private val _state = MutableStateFlow<FeedUiState>(FeedUiState.Loading)
    val state: StateFlow<FeedUiState> = _state

    init {
        initiate()
    }

    private fun initiate() = viewModelScope.launch {
        _state.value = FeedUiState.Loading
        delay(1000)

        _state.value = FeedUiState.Content(
            listOf(
                "Compose Multiplatform 1.11 is out",
                "UI Testing reaches stable v2",
                "Write once, test everywhere",
                "runComposeUiTest now works on iOS",
                "Desktop tests run in under 30 seconds"
            )
        )
    }
}

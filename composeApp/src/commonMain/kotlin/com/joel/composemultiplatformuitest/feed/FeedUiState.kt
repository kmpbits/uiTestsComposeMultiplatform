package com.joel.composemultiplatformuitest.feed

sealed interface FeedUiState {
    data object Loading : FeedUiState
    data class Content(val items: List<String>) : FeedUiState
}

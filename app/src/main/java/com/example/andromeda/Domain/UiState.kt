package com.example.andromeda.Domain

sealed class UiState {
    object Loading: UiState()
    data class Data(val users: List<User>) : UiState()
    data class Error(val message: String) : UiState()
}
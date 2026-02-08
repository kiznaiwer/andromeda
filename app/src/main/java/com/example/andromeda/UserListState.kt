package com.example.andromeda

sealed class UserListState {
    object Loading: UserListState()
    data class Data(val users: List<User>) : UserListState()
    data class Error(val message: String) : UserListState()
}
package com.example.andromeda

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch


class MyViewModel(private val repository: Repository) : ViewModel() {
    private val _state = MutableStateFlow<UserListState>(UserListState.Loading)
    val state: StateFlow<UserListState> = _state.asStateFlow()

    init {
        load()
    }

    fun load(){
        viewModelScope.launch {
            _state.value = UserListState.Loading

            repository.getData()
                .onFailure { error ->
                    _state.value = UserListState.Error(message = error.message ?: "Unkowm message")
                }
                .onSuccess { users ->
                    _state.value = UserListState.Data(users = users)
                }
        }
    }

    fun retry(){
        load()
    }


}
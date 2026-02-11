package com.example.andromeda.UI

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.andromeda.Domain.UserRepository
import com.example.andromeda.Domain.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MyViewModel(private val repository: UserRepository) : ViewModel() {
    private val _state = MutableStateFlow<UiState>(UiState.Loading)
    val state: StateFlow<UiState> = _state.asStateFlow()

    init {
        load()
    }

    fun load() {
        viewModelScope.launch {
            _state.value = UiState.Loading
            repository.getUsers()
                .onSuccess { users ->
                    _state.value = UiState.Data(users)
                }
                .onFailure { e ->
                    _state.value = UiState.Error(e.message ?: "Unknown error")
                }
        }
    }




    fun retry(){
        load()
    }

    fun clickCheckBox(userId: Int){
        val currentState = _state.value

        val updateState = when(currentState){
            is UiState.Data -> {
                val updatedUser = currentState.users.map { user ->
                    if (user.id == userId){
                        user.copy(isChecked = !user.isChecked)
                    } else{
                        user
                    }
                }
                UiState.Data(updatedUser)
            }
            else -> {
                return
            }
        }

        _state.value = updateState
    }


}
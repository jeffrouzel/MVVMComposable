package com.example.userrepocomposable

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.room.util.copy
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class HomeViewModel (
    private val repository: UserRepository): ViewModel(){

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState

    fun loadUsers(){
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                users = repository.getUsers()
            )
        }
    }
}

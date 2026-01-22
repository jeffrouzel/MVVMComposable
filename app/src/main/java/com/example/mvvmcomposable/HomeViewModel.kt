package com.example.mvvmcomposable

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

class HomeViewModel @Inject constructor(
    private val repository: UserRepository
): ViewModel(){
    private val _uiState = MutableStateFlow<HomeUiState>(
        value = HomeUiState.Loading
    )

    val uiFlow = _uiState.asStateFlow()

    fun fetchUsers() = viewModelScope.launch {
        users = repository.getUsers()
    }
//    private val _uiState = MutableStateFlow(HomeUiState())
//    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()
//    fun loadUsers(){
//        viewModelScope.launch{
//            _uiState.value = _uiState.value.copy(
//                users = repository.getUsers()
//            )
//        }
//    }
}

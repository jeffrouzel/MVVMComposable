package com.example.mvvmcomposable

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class HomeViewModel (
    private val repository: UserRepository
): ViewModel(){
    private val _uiState = MutableStateFlow<HomeUiState>(
        HomeUiState.Loading
    )

    val uiState: StateFlow<HomeUiState> = _uiState

    init{
        loadPosts()
    }

//    private fun loadUsers(){
//        viewModelScope.launch{
//            val users = repository.getUsers()
//            _uiState.value = HomeUiState.Success(users)
//        }
//    }
    private fun loadPosts(){
        repository.getPosts(
            onSuccess = { posts ->
                _uiState.value = HomeUiState.Success(posts)
            },
            onError = { errorMessage ->
                _uiState.value = HomeUiState.Error(errorMessage)
            }
        )
    }

}

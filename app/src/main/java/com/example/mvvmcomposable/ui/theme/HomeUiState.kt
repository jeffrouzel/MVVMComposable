package com.example.userrepocomposable

import androidx.compose.runtime.Composable

data class HomeItem(val id:Int, val title: String, val description:String)

sealed interface HomeUiState {
    data object Loading: HomeUiState
    data class Success(val items: List<HomeItem>, val featuredItem: HomeItem?): HomeUiState
    data class Error(val message: String): HomeUiState
}

@Composable
fun HomeScreen(viewModel: HomeViewModel = hiltViewModel()) {
    val uiState by viewModel.uiState.collectAsState()

    when (uiState) {
        is Home
    }
}
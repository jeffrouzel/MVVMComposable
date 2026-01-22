package com.example.mvvmcomposable

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState

data class HomeItem(val id:Int, val title: String, val description:String)

sealed interface HomeUiState {
    data object Loading: HomeUiState
    data class Error(val message: String): HomeUiState
    data class Success(
        val featuredItem: HomeItem?,
        val items: List<HomeItem>
    ): HomeUiState
}


@Composable
fun HomeScreen(
    viewModel: HomeViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    when (uiState) {
        is HomeUiState.Loading ->{
            Text(text = "Loading...")
        }
        is HomeUiState.Error ->{
            val errorState = uiState as HomeUiState.Error
            Text("Error: $(errorState.message)")
        }
        is HomeUiState.Success ->{
            Text(text ="Data Loaded: $(successState.newsFeed.size) items")
        }
    }
}
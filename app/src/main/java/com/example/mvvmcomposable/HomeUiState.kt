package com.example.mvvmcomposable

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier

data class HomeItem(
    val id:Int,
    val title: String,
    val description:String
)

sealed interface HomeUiState {
    data object Loading: HomeUiState
    data class Error(val message: String): HomeUiState
    data class Success(val users: List<User>): HomeUiState
}


@Composable
fun HomeScreen(
    viewModel: HomeViewModel) {
    val uiState by viewModel.uiState.collectAsState()

    when (uiState) {
        is HomeUiState.Loading ->{
            Text(text = "Loading...")
        }
        is HomeUiState.Error ->{
            val errorState = (uiState as HomeUiState.Error).message
            Text("Error: $errorState")
        }
        is HomeUiState.Success ->{
            val users = ((uiState as HomeUiState.Success).users)

            LazyColumn{
                items(users){ user ->
                    Row(horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier
                        .fillMaxWidth()
                    ){
                        Text(text = user.name)
                        Text(text = user.email)
                    }
                }
            }
        }
    }
}



package com.example.mvvmcomposable

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mvvmcomposable.api_data.Post

data class HomeItem(
    val id:Int,
    val title: String,
    val description:String
)

sealed interface HomeUiState {
    data object Loading: HomeUiState
    data class Error(val message: String): HomeUiState
    data class Success(
//        val users: List<User>,
        val posts: List<Post>
    ): HomeUiState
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
//            val users = ((uiState as HomeUiState.Success).users)
            val posts = ((uiState as HomeUiState.Success).posts)

            LazyColumn{
                items(posts){ post ->
                    Card(modifier = cardModifier ,
                        elevation = CardDefaults.cardElevation(5.dp),
                        colors = CardDefaults.cardColors(Color.White)
                    ) {
                        Column(modifier = Modifier
                            .padding(16.dp)
                        ) {
                            Text(text= post.title, style = postTitleStyle)
                            Spacer(modifier = Modifier.height(8.dp))
                            Row{
                                Spacer(modifier = Modifier.width(12.dp))
                                Text(text= post.body)
                            }
                        }
                    }
                }
            }
        }
    }
}

val cardModifier = Modifier
    .fillMaxWidth()
    .padding(8.dp)
val postTitleStyle = TextStyle(
    fontSize = (24.sp),
    color = Color.Black,
    fontWeight = FontWeight.Bold
)



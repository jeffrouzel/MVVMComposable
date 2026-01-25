import androidx.compose.runtime.Composable
import com.example.mvvmcomposable.UserRepository

// MAIN ACITVITY.KT
class Main Activity: Component Activity(){
    override fun onCreate(savedInstanceState: Bundle?){
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent{
            MVVMComposableTheme{
                Scaffold(modifier = Modifier.fillMaxSize()){ innerPadding ->
                    val repository = UserRepositoryImpl()
                    val viewModel = HomeViewModel(repository)

                    HomeScreen(
                        viewModel = viewModel
                    )
                }
            }
        }
    }
}

// HOMESTATEUI.KT

data class HomeItem(val id:Int, val title: String, val description:String)

sealed interface HomeUiState {
    data object Loading: HomeUiState
    data class Success(val users: List<User>): HomeUiState
    data class Error(val message: String): HomeUiState
}

@Composable
fun Homescreen(viewModel: HomeViewModel){
    val uiState by viewModel.uiState.collectAsState()
    when (uiState){
        is HomeUiState.Loading ->{
            Text(text = "Loading...")
        }

        is HomeUiState.Success ->{
            val users = (uiState as HomeUiState.Success).users)

            LazyColumn{
                items(users){ user ->
                    Row{
                        Text(text = user.name)
                        Text(text = user.email)
                    }
                }
            }
        }
        is HomeUiState.Error ->{
            Text("Error")
        }

    }
}

// HOMEVIEWMODEL.KT

class HomeViewModel(
    private val repository: UserRepository
) ViewModel(){
    private val _uiState = MutableStateFlow<HomeUiState>(HomeUiState.Loading)
    val uiState: StateFlow<HomeUiState> = _uiState
    init {
        loadUsers()
    }
    private fun loadUsers(){
        viewModel.launch{
            val users = repository.getUsers()
            _uiState.value = HomeUiState.Success(users)
        }
    }
}

// USERREPOSITORY.KT

data class User(val name: String, val email: String)


interface UserRepository {
    fun findUserOrNull(name: String): User?
    fun addUsers(user: List<User>)
    fun getUsers(): List<User>
}

class UserRepositoryImpl : UserRepository {
    private val _users = arrayListOf(
        User("John Doe", "johndoa@email.com"),
        User("John Doe", "johndoa@email.com"),
        User("John Doe", "johndoa@email.com")
    )

    override fun findUserOrNull(name: String): User? {
        return _users.firstOrNull { it.name == name }
    }

    override fun addUsers(user: List<User>) {
        _users.addAll(user)
    }

    override fun getUsers(): List<User> {
        return _users
    }
}
}

// test this first



package com.example.mvvmcomposable

import com.example.mvvmcomposable.api_data.Post
import com.example.mvvmcomposable.api_data.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

data class User(val name: String, val email: String)


interface UserRepository {
    fun findUserOrNull(name: String): User?
    fun addUsers(user: List<User>)
    fun getUsers(): List<User>
    fun getPosts(onSuccess: (List<Post>) -> Unit, onError: (String) -> Unit)
}

class UserRepositoryImpl : UserRepository {
    private val _users = arrayListOf(
        User("John Doe 1", "johndoe1@email.com"),
        User("John Doe 2", "johndoe2@email.com"),
        User("John Doe 3", "johndoe3@email.com"),
        User("Jane Doe 1", "lucydoe1@email.com"),
        User("Jane Doe 2", "lucydoe2@email.com"),
        User("Jane Doe 3", "lucydoe3@email.com"),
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

    override fun getPosts(onSuccess: (List<Post>) -> Unit, onError: (String) -> Unit) {
        RetrofitClient.apiService.getPost()
            .enqueue(object : Callback<List<Post>> {
                override fun onResponse(
                    call: Call<List<Post>>,
                    response: Response<List<Post>>
                ) {
                    if (response.isSuccessful) {
                        val posts = response.body()
                        if (posts != null) {
                            onSuccess(posts)
                        } else {
                            onError("No posts found")
                        }
                    } else {
                        onError("Error: ${response.code()}")
                    }
                }

                override fun onFailure(call: Call<List<Post>>, t: Throwable) {
                    onError("Error: ${t.message}")
                }
            })
    }
}
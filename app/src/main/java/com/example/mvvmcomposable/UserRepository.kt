package com.example.mvvmcomposable

data class User(val name: String, val email: String)


interface UserRepository {
    fun findUserOrNull(name: String): User?
    fun addUsers(user: List<User>)
    fun getUsers(): List<User>
}

class UserRepositoryImpl : UserRepository {
    private val _users = arrayListOf<User>()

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
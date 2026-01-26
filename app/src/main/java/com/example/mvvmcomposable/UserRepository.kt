package com.example.mvvmcomposable

data class User(val name: String, val email: String)


interface UserRepository {
    fun findUserOrNull(name: String): User?
    fun addUsers(user: List<User>)
    fun getUsers(): List<User>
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
}
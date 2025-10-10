package com.magware.weday.repository

import com.magware.weday.model.User
import kotlinx.coroutines.delay

class UserRepository {
    private val users = mutableListOf<User>()

    fun getAll(): List<User> = users

    fun save(user: User): User {
        users.add(user)
        return user
    }

    suspend fun getUserByToken(token: String): User? {
        delay(500)
        if(token == "valid") {
            return User(
                email = "test email",
                username = "testuser",
                password = "password"
            )
        }
        if(token == "invalid") {
            return null
        }
        return null
    }
}
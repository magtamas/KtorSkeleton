package com.magware.weday.repository

import com.magware.weday.model.User

class UserRepository {
    private val users = mutableListOf<User>()

    fun getAll(): List<User> = users

    fun save(user: User): User {
        users.add(user)
        return user
    }
}
package com.magware.weday.controller

import com.magware.weday.model.User
import com.magware.weday.service.UserService

class UserController(
    private val userService: UserService
) {
    fun getAllUsers(): List<User> {
        return userService.getAllUsers()
    }

    fun createUser(user: User): User {
        return userService.createUser(user)
    }
}
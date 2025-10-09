package com.magware.weday.controller

import com.magware.weday.model.User
import com.magware.weday.service.UserService

class UserController(
    private val userService: UserService
) {
    fun registration(user: User): User {
        return User("","","")//userService.registration(user)
    }

    fun login(user: User): User {
        return User("","","")//userService.login(user)
    }

    suspend fun getUser(userId: String?): User {
        return User("","","")
    }
}
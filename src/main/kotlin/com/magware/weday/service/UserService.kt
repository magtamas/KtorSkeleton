package com.magware.weday.service

import com.magware.weday.model.User
import com.magware.weday.repository.UserRepository

class UserService(
    private val userRepository: UserRepository
) {

    fun getAllUsers(): List<User> = userRepository.getAll()

    fun createUser(user: User): User = userRepository.save(user)
}
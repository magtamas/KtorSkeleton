package com.magware.weday.service

import com.magware.weday.model.domain.DomainResult
import com.magware.weday.model.domain.UserWithToken
import com.magware.weday.repository.UserRepository
import com.magware.weday.util.database.runDomainResultCatching

class UserService(
    private val userRepository: UserRepository
) {

    suspend fun createUser(
        username: String,
        email: String,
        password: String
    ): DomainResult<UserWithToken> = runDomainResultCatching {
        userRepository.createUser(
            username = username,
            email = email,
            password = password
        )
    }
}
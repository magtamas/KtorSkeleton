package com.magware.weday.service

import com.magware.weday.model.User
import com.magware.weday.model.domain.DomainError
import com.magware.weday.model.domain.DomainResult
import com.magware.weday.repository.UserRepository
import com.magware.weday.util.extension.getFieldFromError
import com.mongodb.MongoWriteException

class UserService(
    private val userRepository: UserRepository
) {

    suspend fun createUser(
        username: String,
        email: String,
        password: String
    ): DomainResult<User> {
        return try {
            DomainResult.Data(
                value = userRepository.insertUser(
                    username = username,
                    email = email,
                    password = password //TODO Generate hash
                )
            )
        } catch (exception: MongoWriteException) {
            DomainResult.Error(
                value = DomainError.Duplicate.fromValue(
                    value = exception.error.getFieldFromError()
                )
            )
        }
    }
}
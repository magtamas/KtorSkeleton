package com.magware.weday.repository

import com.magware.weday.dao.token.TokenDao
import com.magware.weday.dao.user.UserDao
import com.magware.weday.mapper.user.UserMapper
import com.magware.weday.model.domain.User
import com.magware.weday.util.database.suspendTransaction

class UserRepository(
    private val userDao: UserDao,
    private val tokenDao: TokenDao,
    private val userMapper: UserMapper
) {

    suspend fun createUser(
        username: String,
        email: String,
        base64PasswordHash: String,
        base64SessionTokenHash: String,
        tokenCreatedAt: String,
        tokenExpiresAt: String
    ): User {
        return suspendTransaction {
            val user = userMapper.entityToDomain(
                entity = userDao.insert(
                    username = username,
                    email = email,
                    password = base64PasswordHash
                )
            )
            tokenDao.insert(
                userId = user.id,
                tokenHash = base64SessionTokenHash,
                createdAt = tokenCreatedAt,
                expiresAt = tokenExpiresAt
            )
            user
        }
    }

    suspend fun getUserById(
        userId: String
    ): User? {
        return suspendTransaction {
            userDao.getUser(
                userId = userId
            )?.let { entity ->
                userMapper.entityToDomain(
                    entity = entity
                )
            }
        }
    }

    suspend fun findUserByUsername(
        username: String
    ): User? {
        return suspendTransaction {
            userDao.findUserByUsername(
                username = username
            )?.let { entity ->
                userMapper.entityToDomain(
                    entity = entity
                )
            }
        }
    }
}
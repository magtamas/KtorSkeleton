package com.magware.weday.repository

import com.magware.weday.dao.token.TokenDao
import com.magware.weday.dao.user.UserDao
import com.magware.weday.mapper.user.UserMapper
import com.magware.weday.model.domain.User
import com.magware.weday.model.domain.UserWithToken
import com.magware.weday.util.base64.Base64Coder
import com.magware.weday.util.database.suspendTransaction
import com.magware.weday.util.date.DateUtils
import com.magware.weday.util.hash.HashGenerator
import com.magware.weday.util.token.TokenGenerator

class UserRepository(
    private val userDao: UserDao,
    private val tokenDao: TokenDao,
    private val userMapper: UserMapper,
    private val tokenGenerator: TokenGenerator,
    private val hashGenerator: HashGenerator,
    private val dateUtils: DateUtils,
    private val base64Coder: Base64Coder
) {

    suspend fun createUser(
        username: String,
        email: String,
        password: String
    ): UserWithToken {
        return suspendTransaction {
            val user = userMapper.entityToDomain(
                entity = userDao.insert(
                    username = username,
                    email = email,
                    password = password
                )
            )
            val sessionToken = tokenGenerator.generateToken()
            val base64SessionToken = base64Coder.encodeToString(sessionToken)
            val createdAt = dateUtils.getCurrentTime()
            tokenDao.insert(
                userId = user.id,
                tokenHash = base64Coder.encodeToString(
                    data = hashGenerator.generateHash(
                        data = sessionToken
                    )
                ),
                createdAt = createdAt,
                expiresAt = dateUtils.addHourToTime(
                    time = createdAt,
                    hour = 24
                )
            )

            UserWithToken(
                user = user,
                sessionToken = base64SessionToken
            )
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
}
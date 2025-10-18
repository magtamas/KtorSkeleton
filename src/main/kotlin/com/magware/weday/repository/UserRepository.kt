package com.magware.weday.repository

import com.magware.weday.dao.user.UserDao
import com.magware.weday.mapper.user.UserMapper
import com.magware.weday.model.User
import com.magware.weday.model.entity.UserEntity
import kotlinx.coroutines.delay
import org.jetbrains.exposed.sql.transactions.transaction

class UserRepository(
    private val userDao: UserDao,
    private val userMapper: UserMapper
) {

    suspend fun insertUser(
        username: String,
        email: String,
        password: String
    ): User {
        return userMapper.entityToDomain(
            entity = userDao.insert(
                username = username,
                email = email,
                password = password
            )
        )
    }

    suspend fun getUserByToken(token: String): User? {
        delay(500)
        if(token == "valid") {
            return null
        }
        if(token == "invalid") {
            return null
        }
        return null
    }
}
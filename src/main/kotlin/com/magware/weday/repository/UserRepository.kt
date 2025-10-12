package com.magware.weday.repository

import com.magware.weday.dao.user.UserDao
import com.magware.weday.model.User
import com.magware.weday.model.document.UserDocument
import kotlinx.coroutines.delay

class UserRepository(
    private val userDao: UserDao
) {

    suspend fun insertUser(
        username: String,
        email: String,
        password: String
    ): User {
        val userDocument = UserDocument(
            username = username,
            email = email,
            password = password
        )
        userDao.insert(userDocument)
        return User(
            id = userDocument.id,
            username = username,
            email = email
        )
    }

    suspend fun getUserByToken(token: String): User? {
        delay(500)
        if(token == "valid") {
            return User(
                id = "id",
                email = "test email",
                username = "testuser"
            )
        }
        if(token == "invalid") {
            return null
        }
        return null
    }
}
package com.magware.weday.dao.user

import com.magware.weday.model.entity.UserEntity


interface UserDao {
    suspend fun insert(
        username: String,
        email: String,
        password: String
    ): UserEntity
}
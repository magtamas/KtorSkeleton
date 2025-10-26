package com.magware.weday.dao.user

import com.magware.weday.model.entity.UserEntity

interface UserDao {

    fun insert(
        username: String,
        email: String,
        password: String
    ): UserEntity

    fun getUser(
        userId: String
    ): UserEntity?

    fun findUserByUsername(
        username: String
    ): UserEntity?
}
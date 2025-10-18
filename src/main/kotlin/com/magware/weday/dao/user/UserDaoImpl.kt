package com.magware.weday.dao.user

import com.magware.weday.database.DatabaseClient
import com.magware.weday.model.entity.UserEntity
import com.magware.weday.util.database.suspendTransaction

class UserDaoImpl: UserDao {

    override suspend fun insert(
        username: String,
        email: String,
        password: String
    ): UserEntity = suspendTransaction {
        UserEntity.new {
            this.username = username
            this.email = email
            this.password = password
        }
    }
}
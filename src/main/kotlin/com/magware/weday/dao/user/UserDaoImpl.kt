package com.magware.weday.dao.user

import com.magware.weday.model.entity.UserEntity
import com.magware.weday.model.table.UserTable
import java.util.UUID

class UserDaoImpl : UserDao {

    override fun insert(
        username: String,
        email: String,
        password: String
    ): UserEntity = UserEntity.new {
        this.username = username
        this.email = email
        this.password = password
    }

    override fun getUser(userId: String): UserEntity? =
        UserEntity.findById(UUID.fromString(userId))

    override fun findUserByUsername(username: String): UserEntity? =
        UserEntity
            .find { UserTable.username eq username }
            .limit(1)
            .firstOrNull()
}
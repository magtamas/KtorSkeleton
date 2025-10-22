package com.magware.weday.mapper.user

import com.magware.weday.mapper.Mapper
import com.magware.weday.model.domain.User
import com.magware.weday.model.domain.UserWithToken
import com.magware.weday.model.entity.UserEntity
import com.magware.weday.model.dto.UserDto
import com.magware.weday.model.response.UserRegistrationResponse
import com.magware.weday.model.table.UserTable
import org.jetbrains.exposed.dao.id.EntityID
import java.util.UUID

class UserMapper : Mapper<UserDto, User, UserEntity> {

    override fun toDto(domain: User): UserDto =
        UserDto(
            id = domain.id,
            username = domain.username,
            email = domain.email
        )

    override fun dtoToDomain(dto: UserDto): User {
        TODO("Not yet implemented")
    }

    override fun entityToDomain(entity: UserEntity): User =
        User(
            id = entity.id.value.toString(),
            username = entity.username,
            email = entity.email,
            password = entity.password
        )

    fun toUserRegistrationResponse(userWithToken: UserWithToken): UserRegistrationResponse =
        UserRegistrationResponse(
            user = toDto(userWithToken.user),
            sessionToken = userWithToken.sessionToken
        )
}
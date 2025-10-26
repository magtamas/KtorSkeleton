package com.magware.weday.mapper.user

import com.magware.weday.model.domain.User
import com.magware.weday.model.domain.UserWithToken
import com.magware.weday.model.entity.UserEntity
import com.magware.weday.model.dto.UserDto
import com.magware.weday.model.response.UserAuthResponse

class UserMapper {

    fun toDto(domain: User): UserDto =
        UserDto(
            id = domain.id,
            username = domain.username,
            email = domain.email
        )

    fun dtoToDomain(dto: UserDto): User {
        TODO("Not yet implemented")
    }

    fun entityToDomain(entity: UserEntity): User =
        User(
            id = entity.id.value.toString(),
            username = entity.username,
            email = entity.email,
            password = entity.password
        )

    fun toUserAuthResponse(userWithToken: UserWithToken): UserAuthResponse =
        UserAuthResponse(
            user = toDto(userWithToken.user),
            sessionToken = userWithToken.sessionToken
        )
}
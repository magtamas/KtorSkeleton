package com.magware.weday.mapper.user

import com.magware.weday.mapper.Mapper
import com.magware.weday.model.User
import com.magware.weday.model.document.UserDocument
import com.magware.weday.model.dto.UserDto

class UserMapper : Mapper<UserDto, User, UserDocument> {

    override fun toDto(domain: User): UserDto =
        UserDto(
            id = domain.id,
            username = domain.username,
            email = domain.email
        )

    override fun toDomain(dto: UserDto): User {
        TODO("Not yet implemented")
    }

    override fun toDocument(domain: User): UserDocument {
        TODO("Not yet implemented")
    }

}
package com.magware.weday.model.response

import com.magware.weday.model.dto.UserDto
import kotlinx.serialization.Serializable

@Serializable
data class UserAuthResponse(
    val user: UserDto,
    val sessionToken: String
)

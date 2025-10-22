package com.magware.weday.model.domain

import com.magware.weday.model.domain.User

data class UserWithToken(
    val user: User,
    val sessionToken: String
)

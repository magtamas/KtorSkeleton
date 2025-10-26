package com.magware.weday.repository.authentication

import com.magware.weday.model.domain.SessionToken

interface AuthenticationRepository {
    suspend fun getApiKey(): String
    suspend fun getToken(token: String): SessionToken?
    suspend fun saveToken(
        userId: String,
        base64SessionTokenHash: String,
        tokenCreatedAt: String,
        tokenExpiresAt: String
    )
}
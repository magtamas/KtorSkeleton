package com.magware.weday.repository.authentication

interface AuthenticationRepository {
    suspend fun getApiKey(): String
    suspend fun isTokenExpired(token: String): Boolean
}
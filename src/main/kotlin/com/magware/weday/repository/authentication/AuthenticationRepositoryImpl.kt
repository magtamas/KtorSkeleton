package com.magware.weday.repository.authentication

class AuthenticationRepositoryImpl: AuthenticationRepository {

    override suspend fun getApiKey(): String {
        return "abc"
    }

    override suspend fun isTokenExpired(
        token: String
    ): Boolean {
        return token == "expired"
    }
}
package com.magware.weday.repository.authentication

import com.magware.weday.dao.token.TokenDao
import com.magware.weday.mapper.token.TokenMapper
import com.magware.weday.model.domain.SessionToken
import com.magware.weday.util.base64.Base64Coder
import com.magware.weday.util.database.suspendTransaction
import com.magware.weday.util.date.DateUtils
import com.magware.weday.util.hash.HashGenerator

class AuthenticationRepositoryImpl(
    private val apiKey: String,
    private val tokenDao: TokenDao,
    private val hashGenerator: HashGenerator,
    private val base64Coder: Base64Coder,
    private val tokenMapper: TokenMapper
) : AuthenticationRepository {

    override suspend fun getApiKey(): String {
        return apiKey
    }

    override suspend fun getToken(
        token: String
    ): SessionToken? {
        return suspendTransaction {
            val tokenHash = hashGenerator.generateHash(
                data = base64Coder.decodeToByteArray(
                    data = token
                )
            )
            tokenDao.getTokenByHash(
                tokenHash = base64Coder.encodeToString(
                    data = tokenHash
                )
            )?.let { entity ->
                tokenMapper.toDomain(
                    entity = entity
                )
            }
        }
    }

    override suspend fun saveToken(
        userId: String,
        base64SessionTokenHash: String,
        tokenCreatedAt: String,
        tokenExpiresAt: String
    ) {
        suspendTransaction {
            tokenDao.insert(
                userId = userId,
                tokenHash = base64SessionTokenHash,
                createdAt = tokenCreatedAt,
                expiresAt = tokenExpiresAt
            )
        }
    }
}
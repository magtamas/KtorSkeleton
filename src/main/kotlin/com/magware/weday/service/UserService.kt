package com.magware.weday.service

import com.magware.weday.model.domain.DomainError
import com.magware.weday.model.domain.DomainResult
import com.magware.weday.model.domain.UserWithToken
import com.magware.weday.repository.UserRepository
import com.magware.weday.repository.authentication.AuthenticationRepository
import com.magware.weday.util.base64.Base64Coder
import com.magware.weday.util.database.runDomainResultCatching
import com.magware.weday.util.date.DateUtils
import com.magware.weday.util.hash.HashGenerator
import com.magware.weday.util.token.TokenGenerator

class UserService(
    private val userRepository: UserRepository,
    private val authenticationRepository: AuthenticationRepository,
    private val tokenGenerator: TokenGenerator,
    private val hashGenerator: HashGenerator,
    private val dateUtils: DateUtils,
    private val base64Coder: Base64Coder
) {

    suspend fun createUser(
        username: String,
        email: String,
        password: String
    ): DomainResult<UserWithToken> = runDomainResultCatching {
        val sessionToken = tokenGenerator.generateToken()
        val base64SessionToken = base64Coder.encodeToString(sessionToken)
        val createdAt = dateUtils.getCurrentTime()
        val user = userRepository.createUser(
            username = username,
            email = email,
            base64PasswordHash = base64Coder.encodeToString(
                data = hashGenerator.generateHash(
                    data = password.toByteArray()
                )
            ),
            base64SessionTokenHash = base64Coder.encodeToString(
                data = hashGenerator.generateHash(
                    data = base64SessionToken.toByteArray()
                )
            ),
            tokenCreatedAt = createdAt,
            tokenExpiresAt = dateUtils.addHourToTime(
                time = createdAt,
                hour = 24
            )
        )
        DomainResult.Data(
            value = UserWithToken(
                user = user,
                sessionToken = base64SessionToken
            )
        )
    }

    suspend fun login(
        username: String,
        password: String
    ): DomainResult<UserWithToken> = runDomainResultCatching {
        userRepository.findUserByUsername(
            username = username
        )?.let { user ->
            val sessionToken = tokenGenerator.generateToken()
            val base64SessionToken = base64Coder.encodeToString(sessionToken)
            val createdAt = dateUtils.getCurrentTime()
            authenticationRepository.saveToken(
                userId = user.id,
                base64SessionTokenHash = base64Coder.encodeToString(
                    data = hashGenerator.generateHash(
                        data = base64SessionToken.toByteArray()
                    )
                ),
                tokenCreatedAt = createdAt,
                tokenExpiresAt = dateUtils.addHourToTime(
                    time = createdAt,
                    hour = 24
                )
            )
            val passwordHash = hashGenerator.generateHash(
                data = password.toByteArray()
            )
            if (base64Coder.encodeToString(passwordHash) == user.password) {
                DomainResult.Data(
                    value = UserWithToken(
                        user = user,
                        sessionToken = base64SessionToken
                    )
                )
            } else {
                DomainResult.Error(
                    value = DomainError.LoginFailed
                )
            }
        } ?: DomainResult.Error(
            value = DomainError.LoginFailed
        )
    }
}
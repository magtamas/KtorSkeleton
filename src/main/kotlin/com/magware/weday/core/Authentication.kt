package com.magware.weday.core

import com.magware.weday.constants.AuthenticationName
import com.magware.weday.model.principal.ClientPrincipal
import com.magware.weday.model.principal.UserPrincipal
import com.magware.weday.repository.UserRepository
import com.magware.weday.repository.authentication.AuthenticationRepository
import com.magware.weday.util.authentication.apiKey
import io.ktor.server.application.Application
import io.ktor.server.application.install
import io.ktor.server.auth.Authentication
import io.ktor.server.auth.bearer
import org.koin.ktor.ext.inject
import kotlin.getValue

fun Application.configureAuthentication() {
    val authenticationRepository by inject<AuthenticationRepository>()
    val userRepository by inject<UserRepository>()

    install(Authentication) {
        apiKey(
            name = AuthenticationName.API_KEY
        ) {
            authenticate { credential ->
                if (credential.apiKey == authenticationRepository.getApiKey()) {
                    ClientPrincipal("")
                } else {
                    null
                }
            }
        }
        bearer(
            name = AuthenticationName.BEARER
        ) {
            authenticate { tokenCredential ->
                val token = tokenCredential.token
                authenticationRepository.getToken(token)?.let { sessionToken ->
                    if (!sessionToken.isExpired) {
                        userRepository.getUserById(
                            userId = sessionToken.userId
                        )?.let { user ->
                            UserPrincipal(
                                id = user.email
                            )
                        }
                    }
                }
            }
        }
    }
}
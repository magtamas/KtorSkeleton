package com.magware.weday.core

import com.magware.weday.repository.authentication.AuthenticationRepository
import com.magware.weday.util.apiKeyAuth
import com.magware.weday.util.authentication.ApiKeyAuthenticationProvider
import io.ktor.server.application.Application
import io.ktor.server.application.install
import io.ktor.server.auth.Authentication
import io.ktor.server.auth.UserIdPrincipal
import org.koin.ktor.ext.inject
import kotlin.getValue

fun Application.configureApiKey() {
    val authenticationRepository by inject<AuthenticationRepository>()

    install(Authentication) {
        apiKeyAuth(
            name = ApiKeyAuthenticationProvider.API_KEY_AUTH,
            configure = {
                validate = { apiKey ->
                    if(apiKey == authenticationRepository.getApiKey()) {
                        UserIdPrincipal("")
                    } else {
                        null
                    }
                }
            }
        )
    }
}
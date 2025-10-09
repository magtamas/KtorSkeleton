package com.magware.weday.util.authentication

import io.ktor.server.auth.AuthenticationContext
import io.ktor.server.auth.AuthenticationFailedCause
import io.ktor.server.auth.AuthenticationProvider
import io.ktor.server.auth.UserIdPrincipal
import io.ktor.server.response.respondText

class ApiKeyAuthenticationProvider(
    config: Config
) : AuthenticationProvider(config) {

    companion object {
        const val API_KEY_AUTH = "apiKeyAuth"
    }

    class Config(name: String) : AuthenticationProvider.Config(name) {
        var validate: suspend (apiKey: String) -> UserIdPrincipal? = { null }
    }

    private val validator = config.validate

    override suspend fun onAuthenticate(context: AuthenticationContext) {
        val call = context.call
        val apiKey = call.request.headers["x-api-key"]

        if (apiKey == null) {
            context.challenge("ApiKeyAuth", AuthenticationFailedCause.NoCredentials) { challenge, call ->
                call.respondText("Missing API key", status = io.ktor.http.HttpStatusCode.Unauthorized)
                challenge.complete()
            }
            return
        }

        validator(apiKey)?.let { principal ->
            context.principal(principal)
        } ?: run {
            context.challenge("ApiKeyAuth", AuthenticationFailedCause.InvalidCredentials) { challenge, call ->
                call.respondText("Invalid API key", status = io.ktor.http.HttpStatusCode.Unauthorized)
                challenge.complete()
            }
        }
    }
}
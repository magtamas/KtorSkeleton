package com.magware.weday.util.authentication

import com.magware.weday.model.ApiKeyCredential
import com.magware.weday.model.principal.ClientPrincipal
import io.ktor.server.application.ApplicationCall
import io.ktor.server.auth.AuthenticationContext
import io.ktor.server.auth.AuthenticationFailedCause
import io.ktor.server.auth.AuthenticationFunction
import io.ktor.server.auth.AuthenticationProvider
import io.ktor.server.auth.BearerTokenCredential
import io.ktor.server.auth.UserIdPrincipal
import io.ktor.server.response.respondText

class ApiKeyAuthenticationProvider(
    config: Config
) : AuthenticationProvider(config) {

    private val authenticate = config.authenticate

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

        authenticate(
            context.call,
            ApiKeyCredential(
                apiKey = apiKey
            )
        )?.let { principal ->
            context.principal(principal)
        } ?: run {
            context.challenge("ApiKeyAuth", AuthenticationFailedCause.InvalidCredentials) { challenge, call ->
                call.respondText("Invalid API key", status = io.ktor.http.HttpStatusCode.Unauthorized)
                challenge.complete()
            }
        }
    }

    class Config(name: String) : AuthenticationProvider.Config(name) {

        internal var authenticate: AuthenticationFunction<ApiKeyCredential> = {
            throw NotImplementedError(
                "ApiKey auth authenticate function is not specified. Use apiKey { authenticate { ... } } to fix."
            )
        }

        fun authenticate(authenticate: suspend ApplicationCall.(ApiKeyCredential) -> ClientPrincipal?) {
            this.authenticate = authenticate
        }
    }
}
package com.magware.weday.core

import com.magware.weday.route.registerUserRoutes
import com.magware.weday.util.authentication.ApiKeyAuthenticationProvider
import io.ktor.server.application.*
import io.ktor.server.auth.authenticate
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Application.configureRouting() {
    routing {
        authenticate(ApiKeyAuthenticationProvider.API_KEY_AUTH) {
            registerDefaultRoute()
            registerUserRoutes()
        }
    }
}

fun Route.registerDefaultRoute() {
    get("/") {
        call.respondText("Hello, Ktor!")
    }
}
package com.magware.weday.core

import com.magware.weday.constants.AuthenticationName
import com.magware.weday.route.registerUserRoutes
import io.ktor.server.application.*
import io.ktor.server.auth.AuthenticationStrategy
import io.ktor.server.auth.authenticate
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Application.configureRouting() {
    routing {
        authenticate(
            AuthenticationName.API_KEY,
            strategy = AuthenticationStrategy.Required
        ) {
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
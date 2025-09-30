package com.magware.weday.core

import com.magware.weday.route.registerUserRoutes
import io.ktor.server.application.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Application.configureRouting() {
    routing {
        registerDefaultRoute()
        registerUserRoutes()
    }
}

fun Route.registerDefaultRoute() {
    get("/") {
        call.respondText("Hello, Ktor!")
    }
}
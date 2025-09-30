package com.magware.weday.core

import io.ktor.server.application.*
import io.ktor.server.plugins.swagger.swaggerUI
import io.ktor.server.routing.routing

fun Application.configureDocumentation() {
    routing {
        swaggerUI(
            path = "/apidocs",
            swaggerFile = "openapi.json"
        )
    }
}
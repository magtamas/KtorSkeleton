package com.magware.weday

import io.ktor.server.application.*
import io.ktor.server.plugins.openapi.openAPI
import io.ktor.server.plugins.swagger.swaggerUI
import io.ktor.server.routing.routing

fun Application.configureDocumentation() {
    routing {
        swaggerUI(
            path = "/apidocs",
            swaggerFile = "openapi.json"
        )
    }
    routing {
        openAPI(
            path="/apidocs2",
            swaggerFile = "openapi.json"
        )
    }
}
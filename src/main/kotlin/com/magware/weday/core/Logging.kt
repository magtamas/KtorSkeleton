package com.magware.weday.core

import io.ktor.http.HttpStatusCode
import io.ktor.server.application.Application
import io.ktor.server.application.createApplicationPlugin
import io.ktor.server.application.install
import io.ktor.server.plugins.statuspages.StatusPages
import io.ktor.server.request.httpMethod
import io.ktor.server.request.uri
import io.ktor.server.response.respondText

fun Application.configureLogging() {
    install(StatusPages) {
        exception<Throwable> { call, cause ->
            call.respondText(
                text = "Internal server error: ${cause.message}",
                status = HttpStatusCode.InternalServerError
            )
        }
    }

    install(
        createApplicationPlugin("RequestLogger") {
            onCall { call ->
                val request = call.request
                println("➡️ ${request.httpMethod.value} ${request.uri}")

                println("Headers:")
                request.headers.forEach { key, values ->
                    println("   $key: ${values.joinToString()}")
                }
            }

            onCallReceive { call, body ->
                println("📦 Body: $body")
                body
            }
        }
    )
}
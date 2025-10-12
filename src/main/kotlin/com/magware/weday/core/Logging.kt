package com.magware.weday.core

import io.ktor.server.application.Application
import io.ktor.server.application.createApplicationPlugin
import io.ktor.server.application.install
import io.ktor.server.request.httpMethod
import io.ktor.server.request.uri

fun Application.configureLogging() {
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
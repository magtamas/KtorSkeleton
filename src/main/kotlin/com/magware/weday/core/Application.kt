package com.magware.weday.core

import io.ktor.server.application.*
import io.ktor.server.engine.embeddedServer
import io.ktor.server.netty.Netty

fun main(args: Array<String>) {
    embeddedServer(Netty, port = 8080) {
        module()
    }.start(wait = true)
}

fun Application.module() {
    configureLogging()
    configureSecurityHeaders()
    configureAuthentication()
    configureKoin()
    configureSerialization()
    configureRouting()
    configureDocumentation()
}
package com.magware.weday.core

import com.magware.weday.di.controllerModule
import com.magware.weday.di.repositoryModule
import com.magware.weday.di.serviceModule
import io.ktor.server.application.*
import io.ktor.server.engine.embeddedServer
import io.ktor.server.netty.Netty
import org.koin.ktor.plugin.Koin
import org.koin.logger.slf4jLogger

fun main(args: Array<String>) {
    embeddedServer(Netty, port = 8080) {
        module()
    }.start(wait = true)
}

fun Application.module() {
    configureKoin()
    configureSerialization()
    configureRouting()
    configureDocumentation()
}

fun Application.configureKoin() {
    install(Koin) {
        slf4jLogger()
        modules(
            controllerModule,
            repositoryModule,
            serviceModule
        )
    }
}
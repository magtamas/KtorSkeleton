package com.magware.weday.core

import com.magware.weday.di.appModule
import com.magware.weday.di.controllerModule
import com.magware.weday.di.databaseModule
import com.magware.weday.di.mapperModule
import com.magware.weday.di.repositoryModule
import com.magware.weday.di.serviceModule
import io.ktor.server.application.Application
import io.ktor.server.application.install
import org.koin.ktor.plugin.Koin
import org.koin.logger.slf4jLogger

fun Application.configureKoin() {
    install(Koin) {
        slf4jLogger()
        modules(
            appModule,
            controllerModule,
            repositoryModule,
            serviceModule,
            databaseModule,
            mapperModule
        )
    }
}
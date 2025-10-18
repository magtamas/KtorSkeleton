package com.magware.weday.core

import com.magware.weday.database.DatabaseClient
import io.ktor.server.application.Application
import org.koin.ktor.ext.inject
import kotlin.getValue

fun Application.configureDatabase() {
    val database by inject<DatabaseClient>()

    database.init()
}
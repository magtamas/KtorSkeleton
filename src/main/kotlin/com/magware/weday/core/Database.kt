package com.magware.weday.core

import com.magware.weday.database.DatabaseClient
import io.ktor.server.application.Application
import kotlinx.coroutines.launch
import org.koin.ktor.ext.inject
import kotlin.getValue

fun Application.configureDatabase() {
    val database by inject<DatabaseClient>()

    launch {
        database.init()
    }
}
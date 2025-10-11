package com.magware.weday.core

import io.ktor.http.HttpHeaders
import io.ktor.http.HttpMethod
import io.ktor.server.application.Application
import io.ktor.server.application.install
import io.ktor.server.plugins.cors.routing.CORS
import io.ktor.server.plugins.defaultheaders.DefaultHeaders
import io.ktor.server.plugins.hsts.HSTS

fun Application.configureSecurityHeaders() {
    install(DefaultHeaders) {
        header("X-Content-Type-Options", "nosniff")
        header("X-Frame-Options", "DENY")
        header("Referrer-Policy", "no-referrer")
        header("X-XSS-Protection", "1; mode=block")
        header("Permissions-Policy", "geolocation=(), microphone=(), camera=()")
    }

    //TODO HTTPS beállítása
    install(HSTS) {
        includeSubDomains = true
        maxAgeInSeconds = 31536000 // 1 year
        preload = true
    }

    install(CORS) {
        anyHost() //TODO Add domain-s in production
        allowHeader(HttpHeaders.ContentType)
        allowHeader(HttpHeaders.Authorization)
        allowMethod(HttpMethod.Options)
        allowMethod(HttpMethod.Get)
        allowMethod(HttpMethod.Post)
        allowMethod(HttpMethod.Put)
        allowMethod(HttpMethod.Delete)
        allowCredentials = true
        allowNonSimpleContentTypes = true
        maxAgeInSeconds = 600
    }
}
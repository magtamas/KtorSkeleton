import io.ktor.plugin.OpenApiPreview

plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.ktor)
    alias(libs.plugins.kotlin.plugin.serialization)
}

val apiVersion = "0.0.1"

group = "com.magware.weday"
version = apiVersion

ktor {
    @OptIn(OpenApiPreview::class)
    openApi {
        title = "WeDayAPI Documentation"
        version = apiVersion
        target = project.layout.projectDirectory.file("src/main/resources/openapi.json")
    }
}

application {
    mainClass = "com.magware.weday.core.ApplicationKt"
}

dependencies {
    //region Core
    implementation(libs.ktor.server.core)
    implementation(libs.ktor.server.auth)
    implementation(libs.ktor.server.default.headers)
    implementation(libs.ktor.server.hsts)
    implementation(libs.ktor.server.cors)
    implementation(libs.ktor.server.call.logging)
    implementation(libs.ktor.server.status.pages)
    implementation(libs.ktor.server.host.common)
    implementation(libs.ktor.server.content.negotiation)
    implementation(libs.ktor.serialization.kotlinx.json)
    implementation(libs.ktor.server.netty)
    implementation(libs.logback.classic)
    implementation(libs.ktor.server.config.yaml)
    implementation(libs.ktor.server.openapi)
    implementation(libs.ktor.server.swagger)
    //endregion

    //region Database
    implementation(libs.exposed.core)
    implementation(libs.exposed.dao)
    implementation(libs.exposed.jdbc)
    implementation(libs.exposed.java.time)
    implementation(libs.postgresql)
    //endregion

    //region Testing
    testImplementation(libs.ktor.server.test.host)
    testImplementation(libs.kotlin.test.junit)
    //endregion

    //region DI
    implementation(libs.koin)
    implementation(libs.koin.logger)
    //endregion
}

kotlin {
    sourceSets["main"].kotlin.srcDirs("src/main/kotlin")
}
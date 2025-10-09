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
    mainClass = "io.ktor.server.netty.EngineMain"
}

dependencies {
    //region Core
    implementation(libs.ktor.server.core)
    implementation(libs.ktor.server.auth)
    implementation(libs.ktor.server.host.common)
    implementation(libs.ktor.server.content.negotiation)
    implementation(libs.ktor.serialization.kotlinx.json)
    implementation(libs.ktor.server.netty)
    implementation(libs.logback.classic)
    implementation(libs.ktor.server.config.yaml)
    implementation(libs.ktor.server.openapi)
    implementation(libs.ktor.server.swagger)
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
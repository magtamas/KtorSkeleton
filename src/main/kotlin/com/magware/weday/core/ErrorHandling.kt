package com.magware.weday.core

import com.magware.weday.model.domain.ErrorCode
import com.magware.weday.model.dto.HttpErrorDto
import com.magware.weday.util.error.ApiException
import io.ktor.http.HttpStatusCode
import io.ktor.server.application.Application
import io.ktor.server.application.install
import io.ktor.server.plugins.BadRequestException
import io.ktor.server.plugins.statuspages.StatusPages
import io.ktor.server.response.respond
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.MissingFieldException

@OptIn(ExperimentalSerializationApi::class)
fun Application.configureErrorHandling() {
    install(StatusPages) {
        exception<BadRequestException> { call, cause ->
            call.respond(
                HttpErrorDto(
                    statusCode = HttpStatusCode.BadRequest.value,
                    message = "${cause.cause?.message}",
                    errorCode = ErrorCode.BAD_REQUEST
                )
            )
        }
        exception<ApiException> { call, cause ->
            call.respond(cause.httpError)
        }
        exception<Throwable> { call, cause ->
            cause.printStackTrace()
            call.respond(
                HttpErrorDto(
                    statusCode = HttpStatusCode.InternalServerError.value,
                    message = "Internal server error",
                    errorCode = ErrorCode.INTERNAL
                )
            )
        }
    }
}
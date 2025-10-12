package com.magware.weday.util.error

import com.magware.weday.model.domain.ErrorCode
import com.magware.weday.model.dto.HttpErrorDto
import io.ktor.http.HttpStatusCode

open class ApiException(
    val httpError: HttpErrorDto
) : RuntimeException(httpError.message) {

    companion object {
        fun badRequest(
            message: String,
            errorCode: ErrorCode
        ) = ApiException(
            httpError = HttpErrorDto(
                statusCode = HttpStatusCode.BadRequest.value,
                message = message,
                errorCode = errorCode
            )
        )

        fun unauthorized(
            message: String = "Unauthorized",
            errorCode: ErrorCode = ErrorCode.UNAUTHORIZED
        ) = ApiException(
            httpError = HttpErrorDto(
                statusCode = HttpStatusCode.Unauthorized.value,
                message = message,
                errorCode = errorCode
            )
        )

        fun forbidden(
            message: String = "Forbidden",
            errorCode: ErrorCode = ErrorCode.FORBIDDEN
        ) = ApiException(
            httpError = HttpErrorDto(
                statusCode = HttpStatusCode.Forbidden.value,
                message = message,
                errorCode = errorCode
            )
        )

        fun notFound(
            message: String,
            errorCode: ErrorCode
        ) = ApiException(
            httpError = HttpErrorDto(
                statusCode = HttpStatusCode.NotFound.value,
                message = message,
                errorCode = errorCode
            )
        )

        fun conflict(
            message: String,
            errorCode: ErrorCode
        ) = ApiException(
            httpError = HttpErrorDto(
                statusCode = HttpStatusCode.Conflict.value,
                message = message,
                errorCode = errorCode
            )
        )

        fun internal(
            message: String = "Internal server error",
            errorCode: ErrorCode = ErrorCode.INTERNAL
        ) = ApiException(
            httpError = HttpErrorDto(
                statusCode = HttpStatusCode.InternalServerError.value,
                message = message,
                errorCode = errorCode
            )
        )
    }
}
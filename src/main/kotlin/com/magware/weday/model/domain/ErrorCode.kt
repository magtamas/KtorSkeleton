package com.magware.weday.model.domain

enum class ErrorCode {
    UNAUTHORIZED,
    FORBIDDEN,
    INTERNAL,
    EMAIL_IS_NOT_VALID,
    PASSWORD_IS_NOT_VALID,
    USER_ALREADY_EXIST_WITH_EMAIL
}
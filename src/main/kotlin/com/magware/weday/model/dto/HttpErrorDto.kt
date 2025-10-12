package com.magware.weday.model.dto

import com.magware.weday.model.domain.ErrorCode
import kotlinx.serialization.Serializable

@Serializable
data class HttpErrorDto(
    val statusCode: Int,
    val message: String,
    val errorCode: ErrorCode
)

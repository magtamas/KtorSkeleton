package com.magware.weday.util.extension

import com.magware.weday.model.domain.DomainError
import com.magware.weday.model.domain.DomainResult
import com.magware.weday.model.domain.ErrorCode
import com.magware.weday.util.error.ApiException

fun <T, V> DomainResult<T>.toHttpResponse(mapper: (T) -> V): V {
    return when (this) {
        is DomainResult.Data -> mapper(this.value)
        is DomainResult.Error -> {
            when (this.value) {
                DomainError.Duplicate.EMAIL -> throw ApiException.conflict(
                    message = "Email is already taken",
                    errorCode = ErrorCode.USER_ALREADY_EXIST_WITH_EMAIL
                )

                DomainError.Unknown -> throw ApiException.internal()
            }
        }
    }
}
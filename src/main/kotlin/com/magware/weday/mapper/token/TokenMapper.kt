package com.magware.weday.mapper.token

import com.magware.weday.model.domain.SessionToken
import com.magware.weday.model.entity.TokenEntity
import com.magware.weday.util.date.DateUtils

class TokenMapper(
    private val dateUtils: DateUtils
) {

    fun toDomain(entity: TokenEntity): SessionToken =
        SessionToken(
            id = entity.id.value.toString(),
            userId = entity.userId.value.toString(),
            isExpired = dateUtils.isExpired(
                utcTimeStamp = entity.expiresAt
            )
        )
}
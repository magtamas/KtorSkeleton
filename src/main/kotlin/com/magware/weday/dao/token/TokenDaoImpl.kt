package com.magware.weday.dao.token

import com.magware.weday.model.entity.TokenEntity
import com.magware.weday.model.table.TokenTable
import com.magware.weday.util.extension.toEntityUuid
import org.jetbrains.exposed.v1.core.eq
import java.time.temporal.ChronoUnit

class TokenDaoImpl : TokenDao {

    override fun insert(
        userId: String,
        tokenHash: String,
        expiresDurationInHours: Long
    ): TokenEntity = TokenEntity.new {
        this.userId = userId.toEntityUuid(TokenTable)
        this.tokenHash = tokenHash
        this.expiresAt = this.createdAt.plus(expiresDurationInHours, ChronoUnit.HOURS)
    }

    override fun getTokenByHash(tokenHash: String): TokenEntity? =
        TokenEntity.find {
            TokenTable.tokenHash eq tokenHash
        }.firstOrNull()
}
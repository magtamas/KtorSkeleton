package com.magware.weday.dao.token

import com.magware.weday.model.entity.TokenEntity
import com.magware.weday.model.table.TokenTable
import com.magware.weday.util.extension.toEntityUuid

class TokenDaoImpl : TokenDao {

    override fun insert(
        userId: String,
        tokenHash: String,
        createdAt: String,
        expiresAt: String
    ): TokenEntity = TokenEntity.new {
        this.userId = userId.toEntityUuid(TokenTable)
        this.tokenHash = tokenHash
        this.createdAt = createdAt
        this.expiresAt = expiresAt
    }
}
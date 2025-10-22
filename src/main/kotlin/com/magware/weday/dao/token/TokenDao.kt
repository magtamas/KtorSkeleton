package com.magware.weday.dao.token

import com.magware.weday.model.entity.TokenEntity

interface TokenDao {

    fun insert(
        userId: String,
        tokenHash: String,
        createdAt: String,
        expiresAt: String
    ): TokenEntity

    fun getTokenByHash(
        tokenHash: String
    ): TokenEntity?
}
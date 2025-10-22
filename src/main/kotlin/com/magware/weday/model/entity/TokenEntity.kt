package com.magware.weday.model.entity

import com.magware.weday.model.table.TokenTable
import org.jetbrains.exposed.dao.UUIDEntity
import org.jetbrains.exposed.dao.UUIDEntityClass
import org.jetbrains.exposed.dao.id.EntityID
import java.util.UUID

class TokenEntity(id: EntityID<UUID>) : UUIDEntity(id) {
    companion object : UUIDEntityClass<TokenEntity>(TokenTable)

    var userId by TokenTable.userId
    var tokenHash by TokenTable.tokenHash
    var createdAt by TokenTable.createdAt
    var expiresAt by TokenTable.expiresAt
}
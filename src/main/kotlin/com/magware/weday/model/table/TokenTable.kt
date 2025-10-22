package com.magware.weday.model.table

import org.jetbrains.exposed.dao.id.UUIDTable
import org.jetbrains.exposed.sql.ReferenceOption

object TokenTable : UUIDTable("token") {
    val userId = reference("user_id", UserTable, ReferenceOption.CASCADE)
    val tokenHash = varchar("token_hash", 100).uniqueIndex()
    val createdAt = varchar("created_at", 50)
    val expiresAt = varchar("expires_at", 50)
}
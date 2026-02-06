package com.magware.weday.model.table

import org.jetbrains.exposed.v1.core.ReferenceOption
import org.jetbrains.exposed.v1.core.dao.id.java.UUIDTable
import org.jetbrains.exposed.v1.javatime.timestamp
import java.time.Instant

object TokenTable : UUIDTable("token") {
    val userId = reference("user_id", UserTable, ReferenceOption.CASCADE)
    val tokenHash = varchar(name = "token_hash", length = 100).uniqueIndex()
    val createdAt = timestamp("created_at")
        .clientDefault {
            Instant.now()
        }
    val expiresAt = timestamp("expires_at")
}
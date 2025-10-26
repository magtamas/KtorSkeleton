package com.magware.weday.model.table

import org.jetbrains.exposed.dao.id.UUIDTable

object UserTable: UUIDTable("user") {
    val username = varchar("username", 50).uniqueIndex()
    val email = varchar("email", 100).uniqueIndex()
    val password = varchar("password", 100)
}
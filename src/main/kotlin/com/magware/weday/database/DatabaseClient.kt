package com.magware.weday.database

import com.magware.weday.model.table.TokenTable
import com.magware.weday.model.table.UserTable
import org.jetbrains.exposed.sql.Database
import org.jetbrains.exposed.sql.SchemaUtils
import org.jetbrains.exposed.sql.transactions.transaction

class DatabaseClient(
    private val databaseUrl: String,
    private val databaseUser: String
) {
    lateinit var database: Database

    fun init() {
        database = Database.connect(
            url = databaseUrl,
            driver = "org.postgresql.Driver",
            user = databaseUser
        )
        createTables()
    }

    private fun createTables() {
        transaction {
            SchemaUtils.create(
                tables = arrayOf(
                    UserTable,
                    TokenTable
                ),
                inBatch = true
            )
        }
    }
}
package com.magware.weday.database

import com.magware.weday.model.document.BaseDocument
import com.magware.weday.model.document.UserDocument
import com.mongodb.client.model.IndexOptions
import com.mongodb.kotlin.client.coroutine.MongoClient
import com.mongodb.kotlin.client.coroutine.MongoCollection
import org.bson.Document

class DatabaseClient(
    databaseUrl: String
) {
    companion object {
        const val DATABASE_NAME = "WeDayDB"
    }

    val client = MongoClient.create(databaseUrl)
    val database = client.getDatabase(DATABASE_NAME)

    suspend fun init() {
        ensureUniqueEmailIndex()
    }

    inline fun <reified T : BaseDocument> getCollection(
        name: String
    ): MongoCollection<T> = database.getCollection<T>(name)

    private suspend fun ensureUniqueEmailIndex() {
        getCollection<UserDocument>(UserDocument.USER_COLLECTION)
            .createIndex(
                keys = Document(UserDocument::email.name, 1),
                options = IndexOptions().unique(true)
            )
    }
}
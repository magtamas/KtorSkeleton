package com.magware.weday.dao.user

import com.magware.weday.database.DatabaseClient
import com.magware.weday.model.document.UserDocument

class UserDaoImpl(
    database: DatabaseClient
): UserDao {

    private val collection by lazy {
        database.getCollection<UserDocument>(UserDocument.USER_COLLECTION)
    }

    override suspend fun insert(document: UserDocument) {
        collection.insertOne(document)
    }

    override suspend fun getById(id: String): UserDocument {
        TODO("Not yet implemented")
    }
}
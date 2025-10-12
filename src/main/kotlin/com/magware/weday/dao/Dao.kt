package com.magware.weday.dao

interface Dao<T> {
    suspend fun insert(document: T)
    suspend fun getById(id: String): T
}
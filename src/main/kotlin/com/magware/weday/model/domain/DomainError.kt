package com.magware.weday.model.domain

import com.magware.weday.model.entity.UserEntity
import com.magware.weday.model.table.UserTable

sealed interface DomainError {

    enum class Duplicate(val value: String) : DomainError {
        EMAIL(value = "${UserTable.tableName}_${UserEntity::email.name}_unique"),
        USERNAME(value = "${UserTable.tableName}_${UserEntity::username.name}_unique")
        ;

        companion object {
            fun fromValue(value: String): Duplicate =
                entries.find {
                    it.value == value
                } ?: throw IllegalArgumentException(
                    "DomainError.Duplicate not exist with value: $value"
                )
        }
    }

    object LoginFailed : DomainError

    object Unknown : DomainError
}
package com.magware.weday.model.domain

import com.magware.weday.model.document.UserDocument

sealed interface DomainError {

    enum class Duplicate(val value: String) : DomainError {
        EMAIL(value = UserDocument::email.name)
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
}
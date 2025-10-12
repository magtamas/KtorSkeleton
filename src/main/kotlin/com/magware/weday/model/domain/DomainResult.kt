package com.magware.weday.model.domain

sealed interface DomainResult<out T> {
    data class Data<out T>(
        val value: T
    ) : DomainResult<T>

    data class Error(
        val value: DomainError
    ) : DomainResult<Nothing>
}
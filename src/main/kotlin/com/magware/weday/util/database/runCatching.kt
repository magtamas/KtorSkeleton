package com.magware.weday.util.database

import com.magware.weday.model.domain.DomainError
import com.magware.weday.model.domain.DomainResult
import com.magware.weday.util.extension.getUniqueConstrainsViolationField
import org.jetbrains.exposed.exceptions.ExposedSQLException

suspend inline fun <reified T> runDomainResultCatching(
    block: suspend () -> DomainResult<T>
): DomainResult<T> = try {
    block()
} catch (e: ExposedSQLException) {
    DomainResult.Error(
        value = e.getUniqueConstrainsViolationField()?.let {
            DomainError.Duplicate.fromValue(it)
        } ?: DomainError.Unknown
    )
} catch (e: Exception) {
    e.printStackTrace()
    DomainResult.Error(DomainError.Unknown)
}

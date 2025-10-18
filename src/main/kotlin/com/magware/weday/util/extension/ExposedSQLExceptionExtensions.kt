package com.magware.weday.util.extension

import org.jetbrains.exposed.exceptions.ExposedSQLException
import org.postgresql.util.PSQLException

fun ExposedSQLException.getUniqueConstrainsViolationField(): String? {
    var nextCause = cause
    var psql: PSQLException? = null
    while (nextCause != null) {
        if (nextCause is PSQLException) {
            psql = nextCause
            break
        }
        nextCause = nextCause.cause
    }
    return psql?.serverErrorMessage?.constraint
}
package com.magware.weday.util.extension

import org.jetbrains.exposed.dao.id.EntityID
import org.jetbrains.exposed.dao.id.IdTable
import java.util.UUID

fun String.toEntityUuid(table: IdTable<UUID>): EntityID<UUID> =
    EntityID(
        id = UUID.fromString(this),
        table = table
    )
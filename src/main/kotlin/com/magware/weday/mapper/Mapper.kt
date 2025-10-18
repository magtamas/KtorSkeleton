package com.magware.weday.mapper

interface Mapper<Dto, Domain, Entity> {

    fun toDto(domain: Domain): Dto
    fun dtoToDomain(dto: Dto): Domain
    fun entityToDomain(entity: Entity): Domain
}
package com.magware.weday.mapper

interface Mapper<Dto, Domain, Document> {

    fun toDto(domain: Domain): Dto
    fun toDomain(dto: Dto): Domain
    fun toDocument(domain: Domain): Document
}
package com.magware.weday.model.domain

data class SessionToken(
    val id: String,
    val userId: String,
    val isExpired: Boolean
)
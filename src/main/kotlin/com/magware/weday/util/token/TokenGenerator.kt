package com.magware.weday.util.token

interface TokenGenerator {
    fun generateToken(): ByteArray
}
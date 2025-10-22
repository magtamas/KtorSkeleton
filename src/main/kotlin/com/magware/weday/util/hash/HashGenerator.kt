package com.magware.weday.util.hash

interface HashGenerator {
    fun generateHash(
        data: ByteArray
    ): ByteArray
}
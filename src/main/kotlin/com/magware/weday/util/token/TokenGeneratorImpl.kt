package com.magware.weday.util.token

import java.security.SecureRandom

class TokenGeneratorImpl : TokenGenerator {

    override fun generateToken(): ByteArray {
        val bytes = ByteArray(32)
        SecureRandom().nextBytes(bytes)
        return bytes
    }
}
package com.magware.weday.util.hash

import java.security.MessageDigest

class HashGeneratorImpl : HashGenerator {

    override fun generateHash(data: ByteArray): ByteArray =
        MessageDigest
            .getInstance("SHA-256")
            .digest(data)
}
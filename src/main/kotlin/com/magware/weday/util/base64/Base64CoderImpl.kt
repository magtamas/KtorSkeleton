package com.magware.weday.util.base64

import kotlin.io.encoding.Base64

class Base64CoderImpl : Base64Coder {

    override fun encodeToString(data: ByteArray): String =
        Base64.encode(
            source = data
        )

    override fun decodeToByteArray(data: String): ByteArray =
        Base64.decode(
            source = data
        )
}
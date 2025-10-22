package com.magware.weday.util.base64

interface Base64Coder {
    fun encodeToString(data: ByteArray): String
    fun decodeToByteArray(data: String): ByteArray
}
package com.magware.weday.util.extension

import com.mongodb.WriteError

fun WriteError.getFieldFromError(): String {
    return Regex("index: (\\w+)_").find(message)?.groupValues?.get(1) ?: "unknown"
}
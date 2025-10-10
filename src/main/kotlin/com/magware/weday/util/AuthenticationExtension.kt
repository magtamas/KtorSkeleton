package com.magware.weday.util

import com.magware.weday.util.authentication.ApiKeyAuthenticationProvider
import io.ktor.server.auth.*

fun AuthenticationConfig.apiKey(
    name: String,
    configure: ApiKeyAuthenticationProvider.Config.() -> Unit
) {
    register(
        provider = ApiKeyAuthenticationProvider(
            config = ApiKeyAuthenticationProvider.Config(name)
                .apply(configure)
        )
    )
}

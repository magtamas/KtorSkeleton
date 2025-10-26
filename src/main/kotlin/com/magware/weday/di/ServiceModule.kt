package com.magware.weday.di

import com.magware.weday.service.UserService
import org.koin.dsl.module

val serviceModule = module {
    single {
        UserService(
            userRepository = get(),
            authenticationRepository = get(),
            tokenGenerator = get(),
            hashGenerator = get(),
            dateUtils = get(),
            base64Coder = get()
        )
    }
}
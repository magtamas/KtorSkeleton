package com.magware.weday.di

import com.magware.weday.service.UserService
import org.koin.dsl.module

val serviceModule = module {
    single {
        UserService(
            userRepository = get()
        )
    }
}
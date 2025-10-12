package com.magware.weday.di

import com.magware.weday.controller.UserController
import org.koin.dsl.module

val controllerModule = module {
    single {
        UserController(
            userService = get(),
            emailValidator = get(),
            passwordValidator = get(),
            userMapper = get()
        )
    }
}
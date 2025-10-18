package com.magware.weday.di

import com.magware.weday.repository.UserRepository
import com.magware.weday.repository.authentication.AuthenticationRepository
import com.magware.weday.repository.authentication.AuthenticationRepositoryImpl
import org.koin.dsl.module

val repositoryModule = module {
    single {
        UserRepository(
            userDao = get(),
            userMapper = get()
        )
    }
    single<AuthenticationRepository> {
        AuthenticationRepositoryImpl()
    }
}
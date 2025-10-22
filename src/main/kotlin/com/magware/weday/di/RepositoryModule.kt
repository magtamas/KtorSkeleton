package com.magware.weday.di

import com.magware.weday.repository.UserRepository
import com.magware.weday.repository.authentication.AuthenticationRepository
import com.magware.weday.repository.authentication.AuthenticationRepositoryImpl
import org.koin.core.qualifier.named
import org.koin.dsl.module

val repositoryModule = module {
    single {
        UserRepository(
            userDao = get(),
            tokenDao = get(),
            userMapper = get(),
            tokenGenerator = get(),
            hashGenerator = get(),
            dateUtils = get(),
            base64Coder = get()
        )
    }
    single<AuthenticationRepository> {
        AuthenticationRepositoryImpl(
            apiKey = get(named(ProvideName.API_KEY)),
            tokenDao = get(),
            hashGenerator = get(),
            base64Coder = get(),
            tokenMapper = get()
        )
    }
}
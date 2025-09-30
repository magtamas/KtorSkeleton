package com.magware.weday.di

import com.magware.weday.repository.UserRepository
import org.koin.dsl.module

val repositoryModule = module {
    single {
        UserRepository()
    }
}
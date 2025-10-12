package com.magware.weday.di

import com.magware.weday.mapper.user.UserMapper
import org.koin.dsl.module

val mapperModule = module {
    single {
        UserMapper()
    }
}
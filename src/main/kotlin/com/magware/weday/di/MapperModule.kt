package com.magware.weday.di

import com.magware.weday.mapper.token.TokenMapper
import com.magware.weday.mapper.user.UserMapper
import org.koin.dsl.module

val mapperModule = module {
    single {
        UserMapper()
    }
    single {
        TokenMapper(
            dateUtils = get()
        )
    }
}
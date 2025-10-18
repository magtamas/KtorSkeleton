package com.magware.weday.di

import com.magware.weday.util.validation.EmailValidator
import com.magware.weday.util.validation.PasswordValidator
import org.koin.core.qualifier.named
import org.koin.dsl.module

val appModule = module {

    single(
        named(ProvideName.DATABASE_URL)
    ) {
        "jdbc:postgresql://localhost:5432/wedaydb" //TODO Get from env
    }

    single {
        EmailValidator()
    }

    single {
        PasswordValidator()
    }
}
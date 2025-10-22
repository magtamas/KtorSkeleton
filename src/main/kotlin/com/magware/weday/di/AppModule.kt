package com.magware.weday.di

import com.magware.weday.core.Environments
import com.magware.weday.util.base64.Base64Coder
import com.magware.weday.util.base64.Base64CoderImpl
import com.magware.weday.util.date.DateUtils
import com.magware.weday.util.date.DateUtilsImpl
import com.magware.weday.util.hash.HashGenerator
import com.magware.weday.util.hash.HashGeneratorImpl
import com.magware.weday.util.token.TokenGenerator
import com.magware.weday.util.token.TokenGeneratorImpl
import com.magware.weday.util.validation.EmailValidator
import com.magware.weday.util.validation.PasswordValidator
import org.koin.core.qualifier.named
import org.koin.dsl.module

val appModule = module {

    single(
        named(ProvideName.DATABASE_URL)
    ) {
        Environments.dbUrl
    }

    single(
        named(ProvideName.DATABASE_USER)
    ) {
        Environments.dbUser
    }

    single(
        named(ProvideName.API_KEY)
    ) {
        Environments.apiKey
    }

    single {
        EmailValidator()
    }

    single {
        PasswordValidator()
    }

    single<TokenGenerator> {
        TokenGeneratorImpl()
    }

    single<Base64Coder> {
        Base64CoderImpl()
    }

    single<HashGenerator> {
        HashGeneratorImpl()
    }

    single<DateUtils> {
        DateUtilsImpl()
    }
}
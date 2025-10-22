package com.magware.weday.di

import com.magware.weday.dao.token.TokenDao
import com.magware.weday.dao.token.TokenDaoImpl
import com.magware.weday.dao.user.UserDao
import com.magware.weday.dao.user.UserDaoImpl
import com.magware.weday.database.DatabaseClient
import com.magware.weday.repository.authentication.AuthenticationRepository
import com.magware.weday.repository.authentication.AuthenticationRepositoryImpl
import org.koin.core.qualifier.named
import org.koin.dsl.module

val databaseModule = module {
    single {
        DatabaseClient(
            databaseUrl = get(named(ProvideName.DATABASE_URL)),
            databaseUser = get(named(ProvideName.DATABASE_USER))
        )
    }

    single<UserDao> {
        UserDaoImpl()
    }

    single<TokenDao> {
        TokenDaoImpl()
    }
}
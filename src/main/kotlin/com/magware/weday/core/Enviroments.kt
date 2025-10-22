package com.magware.weday.core

object Environments {
    val dbUrl = System.getenv("DB_URL")!!
    val dbUser = System.getenv("DB_USER")!!
    val apiKey = System.getenv("API_KEY")!!
}
package com.magware.weday.util.validation

interface Validator<T> {
    fun isValid(value: T): Boolean
}
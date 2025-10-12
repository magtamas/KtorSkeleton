package com.magware.weday.util.validation

class PasswordValidator : Validator<String> {

    override fun isValid(value: String): Boolean {
        //TODO Implement correct validation
        return value.length > 5
    }
}
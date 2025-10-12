package com.magware.weday.util.validation

class EmailValidator : Validator<String> {

    override fun isValid(value: String): Boolean {
        //TODO Implement correct validation
        return value.contains("@")
    }
}
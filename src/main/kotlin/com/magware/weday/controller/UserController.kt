package com.magware.weday.controller

import com.magware.weday.mapper.user.UserMapper
import com.magware.weday.model.User
import com.magware.weday.model.domain.DomainResult
import com.magware.weday.model.domain.ErrorCode
import com.magware.weday.model.dto.UserDto
import com.magware.weday.model.request.UserRegistrationRequest
import com.magware.weday.service.UserService
import com.magware.weday.util.error.ApiException
import com.magware.weday.util.extension.toHttpResponse
import com.magware.weday.util.validation.EmailValidator
import com.magware.weday.util.validation.PasswordValidator

class UserController(
    private val userService: UserService,
    private val emailValidator: EmailValidator,
    private val passwordValidator: PasswordValidator,
    private val userMapper: UserMapper
) {
    suspend fun registration(request: UserRegistrationRequest): UserDto {
        if (!emailValidator.isValid(request.email)) {
            throw ApiException.badRequest(
                message = "Email address is not valid",
                errorCode = ErrorCode.EMAIL_IS_NOT_VALID
            )
        }

        if (!passwordValidator.isValid(request.password)) {
            throw ApiException.badRequest(
                message = "Password is not valid",
                errorCode = ErrorCode.PASSWORD_IS_NOT_VALID
            )
        }

        return userService.createUser(
            username = request.username,
            email = request.email,
            password = request.password
        ).toHttpResponse(mapper = userMapper::toDto)
    }

    fun login(user: User): User {
        return User("", "", "")//userService.login(user)
    }

    suspend fun getUser(userId: String?): User {
        return User("", "", "")
    }
}
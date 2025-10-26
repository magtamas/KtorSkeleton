package com.magware.weday.route

import com.magware.weday.controller.UserController
import com.magware.weday.model.request.UserLoginRequest
import com.magware.weday.model.request.UserRegistrationRequest
import io.ktor.server.request.receive
import io.ktor.server.response.*
import io.ktor.server.routing.*
import org.koin.ktor.ext.inject

fun Route.registerUserRoutes() {
    val userController by inject<UserController>()

    route("/users/registration") {
        post {
            val request = call.receive<UserRegistrationRequest>()
            call.respond(userController.registration(request))
        }
    }

    route("/users/login") {
        post {
            val request = call.receive<UserLoginRequest>()
            call.respond(userController.login(request))
        }
    }

    /*authenticate(
        AuthenticationName.BEARER,
        strategy = AuthenticationStrategy.Required
    ) {
        get("/users/{userId}") {
            /*val userId = call.parameters["userId"]
            call.respond(
                userController.getUser(
                    userId = userId
                )
            )*/
        }
    }*/
}
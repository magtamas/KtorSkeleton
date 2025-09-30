package com.magware.weday.route

import com.magware.weday.controller.UserController
import com.magware.weday.model.User
import io.ktor.server.request.receive
import io.ktor.server.response.*
import io.ktor.server.routing.*
import org.koin.ktor.ext.inject

fun Route.registerUserRoutes() {
    val userController by inject<UserController>()

    route("/users") {
        get {
            call.respond(userController.getAllUsers())
        }
        post {
            val user = call.receive<User>()
            call.respond(userController.createUser(user))
        }
    }
}
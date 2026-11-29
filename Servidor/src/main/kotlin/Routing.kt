package com.example

import Model.RestoreRequest
import Repositories.UsertRepository
import com.example.DAO.UserDAO
import com.example.Model.User
import com.example.Services.MailService
import io.ktor.http.HttpStatusCode
import io.ktor.server.application.*
import io.ktor.server.plugins.ContentTransformationException
import io.ktor.server.request.receive
import io.ktor.server.response.*
import io.ktor.server.routing.*
import io.ktor.server.request.uri
import java.security.SecureRandom

fun Application.configureRouting() {

    // Inicializamos las tablas de base de datos al arrancar el servidor 
    try {
        UserDAO.initDatabase()
    } catch (e: Exception) {
        println("Aviso al inicializar base de datos: ${e.message}")
    }

    routing {
        get("/") {
            call.respondText("Servidor Ktor - API Adivina un Número activa")
        }

        get("/users") {
            println("llego aqui ${call.request.uri}")
            val usuarios = UsertRepository.findAll()
            println("$usuarios")
            call.respond(HttpStatusCode.OK, usuarios)
        }

        get("/user/{id}") {
            val idTexto = call.parameters["id"]
            val id = idTexto?.toIntOrNull()

            if (id == null) {
                call.respond(HttpStatusCode.BadRequest, "ID no válido")
                return@get
            }

            val usuario = UsertRepository.findById(id)

            if (usuario != null) {
                call.respond(usuario)
            } else {
                call.respond(HttpStatusCode.NotFound, "No se ha encontrado el user con id $id")
            }
        }

        get("/login/email/{emailLgn}") {
            val emailLgn = call.parameters["emailLgn"]
            val emailIsNull = emailLgn.isNullOrBlank()

            if (emailIsNull) {
                call.respond(HttpStatusCode.BadRequest, "Email no válido")
                return@get
            }

            val usuario = UsertRepository.loginByEmail(emailLgn)
            if (usuario != null) {
                call.respond(usuario)
            } else {
                call.respond(HttpStatusCode.NotFound, "No se ha encontrado el usuario con email $emailLgn")
            }
        }

        post("/post/user") {
            val userRecibido: User = call.receive()
            val createdUser = UsertRepository.create(userRecibido)
            call.respond(HttpStatusCode.Created, createdUser)
        }

        delete("/users/{id}") {
            val idTexto = call.parameters["id"]
            val id = idTexto?.toIntOrNull()

            if (id == null) {
                call.respond(HttpStatusCode.BadRequest, "ID no válido")
                return@delete
            }

            val usuario = UsertRepository.borrarUsuario(id)

            if (usuario) {
                call.respond(HttpStatusCode.OK, "Usuario eliminado correctamente")
            } else {
                call.respond(HttpStatusCode.NotFound, "No se ha encontrado el usuario con id $id")
            }
        }

        post("/restore") {
            val request: RestoreRequest

            try {
                request = call.receive()
            } catch (exception: ContentTransformationException) {
                call.respond(
                    HttpStatusCode.BadRequest,
                    "Debes enviar un JSON con el campo email"
                )
                return@post
            }

            val email = request.email.trim()

            if (email.isEmpty()) {
                call.respond(HttpStatusCode.BadRequest, "El email es obligatorio")
                return@post
            }

            val emailHasValidFormat = email.matches(Regex("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$"))
            if (!emailHasValidFormat) {
                call.respond(HttpStatusCode.BadRequest, "El email no es válido")
                return@post
            }

            if (UsertRepository.existsByEmail(email)) {
                val newPassword = generarContraTemporal()
                UsertRepository.updatePassword(email, newPassword)
                MailService.sendNewPassword(email, newPassword)
            }

            call.respondText(
                "Si el email está registrado, recibirás una nueva contraseña",
                status = HttpStatusCode.OK
            )
        }
    }
}

private fun generarContraTemporal(): String {
    val characters = "ABCDEFGHJKLMNPQRSTUVWXYZabcdefghijkmnopqrstuvwxyz23456789"
    val random = SecureRandom()
    val passwordLength = 12
    val password = StringBuilder()
    var position = 0

    while (position < passwordLength) {
        val randomPosition = random.nextInt(characters.length)
        val randomCharacter = characters[randomPosition]
        password.append(randomCharacter)
        position++
    }

    return password.toString()
}

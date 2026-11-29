package com.example.Model

import io.ktor.resources.Resource
import kotlinx.serialization.Serializable

@Serializable
@Resource("/post")
// Modelo de dominio: representa un usuario con sus partidas como atributo.
data class User(
    val id: Int = 0,
    var email: String = "",
    val nombre: String = "",
    val pass: String = "",
    val rol: String = "",
    val fecha_nac: String = "",
    val foto: String = "",
)

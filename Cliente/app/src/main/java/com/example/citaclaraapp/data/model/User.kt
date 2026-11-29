package com.example.citaclaraapp.data.model
import kotlinx.serialization.Serializable

@Serializable
data class User(
    val id: Int = 0,
    var email: String = "",
    val nombre: String = "",
    val pass: String = "",
    val rol: String = "user",
    val fecha_nac: String = "",
    val foto: String = ""
)

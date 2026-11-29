package com.example.citaclaraapp.ui.helpers

import com.example.citaclaraapp.data.model.User

object sesion {

    var usuario: User? = null

    fun cerrarSesion() {
        usuario = null
    }

}
package com.example.citaclaraapp.ui.screens.main

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.citaclaraapp.data.model.User
import com.example.citaclaraapp.data.repository.UserRepository
import com.example.citaclaraapp.ui.helpers.sesion
import com.example.citaclaraapp.ui.helpers.tipoLogs
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.security.MessageDigest

class MainViewModel(
    private val repository: UserRepository = UserRepository()
) : ViewModel() {

    //TAG
    private val TAG = "ISMAEL"

    //USUARIOS
    private val _usuario = MutableStateFlow<User?>(null)
        val usuario: StateFlow<User?> = _usuario.asStateFlow()

    //MENSAJE SI FALLA ALGO
    private val _mensaje = MutableStateFlow("")
    val mensaje: StateFlow<String> = _mensaje.asStateFlow()

    //para cargar
    private val _isLoading = MutableStateFlow(true)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    //por si hay errores
    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()


    fun iniciarSesion(email: String, pass: String, onExito: () -> Unit) {
        _mensaje.value = ""
        Log.i(TAG, "INICIAR SESION: email = '$email'")

        if (email.isBlank() || pass.isBlank()) {
            Log.w(TAG, "INICIAR SESION: email o contraseña vacíos")
            _error.value = "Rellena el email y la contraseña"
            _mensaje.value = "Rellena el email y la contraseña"
            return
        }

        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            _usuario.value = null

            //Para mandar más facil los textos a la funcion *infoAPP*
            var logTexto = ""
            var errorTexto = ""
            var mensajeTexto = ""

            try {
                val resultado = repository.getUserByEmail(email)

                if (resultado == null) {
                    logTexto = "INICIAR SESION: no existe usuario con email '$email'"
                    errorTexto = "No se encontró ningún usuario con ese email"
                    mensajeTexto = "No se encontró un usuario con ese email"

                    infoAPP(TAG, logTexto, tipoLogs().WarnigLog, errorTexto,mensajeTexto)

                } else if (resultado.pass != pass.toSHA256()) {
                    logTexto = "INICIAR SESION: contraseña incorrecta para '$email'"
                    errorTexto = "Contraseña incorrecta"
                    mensajeTexto = "Contraseña incorrecta"

                    infoAPP(TAG, logTexto, tipoLogs().WarnigLog, errorTexto, mensajeTexto)
                } else {
                    logTexto = "INICIAR SESION: login correcto: ${resultado.email}"
                    infoAPP(TAG, logTexto, tipoLogs().InfoLog, null, null)

                    sesion.usuario = resultado
                    _usuario.value = resultado
                    onExito()
                }
            } catch (e: Exception) {
                Log.e(TAG, "INICIAR SESION: error", e)
                _error.value = e.message ?: "Error desconocido"
            } finally {
                _isLoading.value = false
            }
        }
    }

    private fun infoAPP(tag: String, text: String, tipo: String, error: String?, mensaje: String?){

        if (tipo == tipoLogs().VerboseLog){
            tipoLogs().verboseLogEscribir(tag,text)
        } else if (tipo == tipoLogs().DebugLog){
            tipoLogs().debugLogEscribir(tag,text)
        } else if (tipo == tipoLogs().InfoLog){
            tipoLogs().infoLogEscribir(tag,text)
        } else if (tipo == tipoLogs().ErrorLog){
            tipoLogs().errorLogEscribir(tag,text)

        //Si no coincide con ninguno de los de arriba o escoges el warningLog
        //se hara un warning
        } else {
            tipoLogs().warnigLogEscribir(tag,text)
        }

        if (error != null){
            _error.value = error
        }

        if (mensaje != null){
            _mensaje.value = mensaje
        }

    }

    //Convertidor de contraseñas de SHA256 a contraseña normal
    private fun String.toSHA256(): String {
        val bytes = MessageDigest.getInstance("SHA-256")
            .digest(this.toByteArray(Charsets.UTF_8))

        return bytes.joinToString("") {
            "%02x".format(it.toInt() and 0xff)
        }
    }

}

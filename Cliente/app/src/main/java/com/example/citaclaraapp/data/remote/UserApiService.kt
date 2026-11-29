package com.example.citaclaraapp.data.remote

import com.example.citaclaraapp.data.model.User
import io.ktor.http.ContentType
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.delete
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.statement.bodyAsText
import io.ktor.http.HttpStatusCode
import io.ktor.http.contentType
import io.ktor.http.isSuccess

class UserApiService(
    private val client: HttpClient = KtorClientProvider.client,
    private val baseUrl: String = KtorClientProvider.BASE_URL
) {

    suspend fun getUsers(): List<User> {
        return client.get("$baseUrl/users").body()
    }

    suspend fun getUserById(id: Int): User? {
        val response = client.get("$baseUrl/users/$id/posts")

        if (response.status == HttpStatusCode.NotFound) {
            return null
        }

        return response.body()
    }

    suspend fun getUserByEmail(email: String): User? {

        val response = client.get("$baseUrl/login/email/$email")

        if (response.status == HttpStatusCode.NotFound) {
            return null
        }

        return response.body()

    }

    suspend fun createUser(request: User): User {
        val response = client.post("$baseUrl/post/user") {
            contentType(ContentType.Application.Json)
            setBody(request)
        }

        // CAMBIO: si el servidor falla, lanzamos un error con su código
        // para que la pantalla muestre algo que se entienda
        if (!response.status.isSuccess()) {
            throw Exception("El servidor respondió ${response.status.value}: ${response.bodyAsText()}")
        }

        return response.body()
    }

//    suspend fun restorePass(email: String): Boolean {
//        val response = client.post("$baseUrl/restore") {
//            contentType(ContentType.Application.Json)
//            setBody(com.example.citaclaraapp.data.model.restorePass(email))
//        }
//        return response.status == HttpStatusCode.OK
//    }

    suspend fun borrarUsuario(id: Int): Boolean {
        val response = client.delete("$baseUrl/users/$id")

        if (!response.status.isSuccess()) {
            throw Exception("Error al borrar usuario: ${response.status.value}")
        }

        return true
    }


}

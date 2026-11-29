package com.example.citaclaraapp.data.repository

import com.example.citaclaraapp.data.model.User
import com.example.citaclaraapp.data.remote.UserApiService


class UserRepository(
    private val apiService: UserApiService = UserApiService()
) {

    suspend fun getUsers(): List<User> = apiService.getUsers()

    suspend fun getUserById(id: Int): User? = apiService.getUserById(id)

    suspend fun getUserByEmail(email: String): User? = apiService.getUserByEmail(email)

    suspend fun createUser(usuario: User): User? = apiService.createUser(usuario)

    //suspend fun restorePass(email: String): Boolean = apiService.restorePass(email)

    suspend fun borrarUsuario(id: Int): Boolean = apiService.borrarUsuario(id)

}

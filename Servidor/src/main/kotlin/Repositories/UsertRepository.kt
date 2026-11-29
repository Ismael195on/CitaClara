package Repositories

import com.example.DAO.UserDAO
import com.example.Model.User
import utils.toSHA256

object UsertRepository {
    fun findAll(): List<User> {
        return UserDAO.findAll()
    }

    fun findById(id: Int): User? {
        return UserDAO.findById(id)
    }

    fun existsByEmail(email: String): Boolean {
        return UserDAO.findByEmail(email) != null
    }

    fun updatePassword(email: String, password: String): Boolean {
        val passwordHash = password.toSHA256()
        return UserDAO.updatePassword(email, passwordHash)
    }

    fun loginByEmail(email: String): User? {
        return UserDAO.findByEmail(email)
    }


    fun login(nombreLgn: String) : User?{
        return UserDAO.login(nombreLgn)
    }

    fun create(post: User): User {

        val passHash = post.pass.toSHA256()

        val userHash = User(post.id,post.email,post.nombre,passHash,post.rol,post.fecha_nac,post.foto)
        return UserDAO.create(userHash)
    }

    fun borrarUsuario(id: Int): Boolean {
        return UserDAO.delete(id)
    }

}
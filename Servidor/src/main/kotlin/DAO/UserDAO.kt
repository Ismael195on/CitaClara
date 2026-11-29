package com.example.DAO

import DB.Database
import com.example.Model.User
import java.sql.Connection
import java.sql.Statement

object UserDAO {

    fun initDatabase() {
        var conn: Connection? = null

        try {
            conn = Database.getConnection()
            val statement = conn.createStatement()
            try {
                statement.executeUpdate(
                    """
                    CREATE TABLE IF NOT EXISTS `user` (
                        id INT AUTO_INCREMENT PRIMARY KEY,
                        email VARCHAR(100) NOT NULL,
                        nombre VARCHAR(100) NOT NULL,
                        pass VARCHAR(100) NOT NULL,
                        rol VARCHAR(100) NOT NULL,
                        fecha_nac DATE NOT NULL,
                        foto VARCHAR(255) NOT NULL
                    )
                    """.trimIndent()
                )
            } finally {
                statement.close()
            }
        } finally {
            if (conn != null) {
                conn.close()
            }
        }


    }

    fun findAll(): List<User> {
        var conn: Connection? = null
        val usuarioslista = mutableListOf<User>()

        try {
            val sql = "SELECT id, email, nombre, pass, rol, fecha_nac, foto FROM `user` ORDER BY id"
            conn = Database.getConnection()
            val statement = conn.prepareStatement(sql)
            try {
                val resultSet = statement.executeQuery()
                try {
                    while (resultSet.next()) {
                        val id = resultSet.getInt("id")
                        val usuario = User(
                            id = id,
                            email = resultSet.getString("email"),
                            nombre = resultSet.getString("nombre"),
                            pass = resultSet.getString("pass"),
                            rol = resultSet.getString("rol"),
                            fecha_nac = resultSet.getDate("fecha_nac").toString(),
                            foto = resultSet.getString("foto")
                        )
                        usuarioslista.add(usuario)
                    }
                } finally {
                    resultSet.close()
                }
            } finally {
                statement.close()
            }
        } finally {
            if (conn != null) {
                conn.close()
            }
        }

        return usuarioslista
    }

    fun findById(id: Int): User? {
        var conn: Connection? = null

        try {
            val sql = "SELECT id, email, nombre, pass, rol, fecha_nac, foto FROM `user` WHERE id = ?"
            conn = Database.getConnection()
            val statement = conn.prepareStatement(sql)
            try {
                statement.setInt(1, id)
                val resultSet = statement.executeQuery()
                try {
                    if (resultSet.next()) {
                        return User(
                            id = id,
                            email = resultSet.getString("email"),
                            nombre = resultSet.getString("nombre"),
                            pass = resultSet.getString("pass"),
                            rol = resultSet.getString("rol"),
                            fecha_nac = resultSet.getDate("fecha_nac").toString(),
                            foto = resultSet.getString("foto"),
                        )
                    }
                    return null
                } finally {
                    resultSet.close()
                }
            } finally {
                statement.close()
            }
        } finally {
            if (conn != null) {
                conn.close()
            }
        }
    }

    fun findByEmail(email: String): User? {
        var conn: Connection? = null

        try {
            val sql = "SELECT id, email, nombre, pass, rol, fecha_nac, foto FROM `user` WHERE email = ?"
            conn = Database.getConnection()
            val statement = conn.prepareStatement(sql)
            try {
                statement.setString(1, email)
                val resultSet = statement.executeQuery()
                try {
                    if (resultSet.next()) {
                        val id = resultSet.getInt("id")
                        return User(
                            id = id,
                            email = resultSet.getString("email"),
                            nombre = resultSet.getString("nombre"),
                            pass = resultSet.getString("pass"),
                            rol = resultSet.getString("rol"),
                            fecha_nac = resultSet.getDate("fecha_nac").toString(),
                            foto = resultSet.getString("foto"),
                        )
                    }
                    return null
                } finally {
                    resultSet.close()
                }
            } finally {
                statement.close()
            }
        } finally {
            if (conn != null) {
                conn.close()
            }
        }
    }

    fun updatePassword(email: String, password: String): Boolean {
        var conn: Connection? = null

        try {
            conn = Database.getConnection()
            val statement = conn.prepareStatement(
                "UPDATE `user` SET pass = ? WHERE email = ?"
            )
            try {
                statement.setString(1, password)
                statement.setString(2, email)
                val filas = statement.executeUpdate()
                return filas > 0
            } finally {
                statement.close()
            }
        } finally {
            if (conn != null) {
                conn.close()
            }
        }
    }

    fun login(nombreLgn: String): User? {
        var conn: Connection? = null

        try {
            val sql = "SELECT id, email, nombre, pass, rol, fecha_nac, foto FROM `user` WHERE nombre = ?"
            conn = Database.getConnection()
            val statement = conn.prepareStatement(sql)
            try {
                statement.setString(1, nombreLgn)
                val resultSet = statement.executeQuery()
                try {
                    if (resultSet.next()) {
                        val id = resultSet.getInt("id")
                        return User(
                            id = id,
                            email = resultSet.getString("email"),
                            nombre = resultSet.getString("nombre"),
                            pass = resultSet.getString("pass"),
                            rol = resultSet.getString("rol"),
                            fecha_nac = resultSet.getDate("fecha_nac").toString(),
                            foto = resultSet.getString("foto"),
                        )
                    }
                    return null
                } finally {
                    resultSet.close()
                }
            } finally {
                statement.close()
            }
        } finally {
            if (conn != null) {
                conn.close()
            }
        }
    }

    fun create(usuarioC: User): User {
        var conn: Connection? = null

        try {
            conn = Database.getConnection()
            val sql = "INSERT INTO `user` (email, nombre, pass, rol, fecha_nac, foto) VALUES (?, ?, ?, ?, ?, ?)"
            val statement = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)

            try {
                statement.setString(1, usuarioC.email)
                statement.setString(2, usuarioC.nombre)
                statement.setString(3, usuarioC.pass)
                statement.setString(4, usuarioC.rol)
                statement.setDate(5, java.sql.Date.valueOf(usuarioC.fecha_nac))
                statement.setString(6, usuarioC.foto)
                statement.executeUpdate()

                val generatedKeys = statement.generatedKeys
                var generatedId = 0
                if (generatedKeys.next()) {
                    generatedId = generatedKeys.getInt(1)
                }

                return User(
                    id = generatedId,
                    email = usuarioC.email,
                    nombre = usuarioC.nombre,
                    pass = usuarioC.pass,
                    rol = usuarioC.rol,
                    fecha_nac = usuarioC.fecha_nac,
                    foto = usuarioC.foto
                )
            } finally {
                statement.close()
            }
        } finally {
            if (conn != null) {
                conn.close()
            }
        }




    }


    fun delete(id: Int): Boolean {
        var conn: Connection? = null

        try {
            conn = Database.getConnection()
            val statement = conn.prepareStatement(
                "DELETE FROM `user` WHERE id = ?"
            )

            try {
                statement.setInt(1, id)
                val filas = statement.executeUpdate()
                return filas > 0
            } finally {
                statement.close()
            }
        } finally {
            if (conn != null) {
                conn.close()
            }
        }
    }
}

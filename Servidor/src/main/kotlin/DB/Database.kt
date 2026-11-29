package DB

import Config.ConfigDB
import java.sql.Connection
import java.sql.DriverManager

object Database {
    // Cadena de conexión construida a partir de la configuración centralizada.
    private val url =
        "jdbc:mariadb://${ConfigDB.SERVIDOR}:${ConfigDB.PUERTO}/${ConfigDB.BBDD}"

    // Devuelve una conexión JDBC lista para usar en consultas SQL.
    fun getConnection(): Connection {
        return DriverManager.getConnection(
            url,
            ConfigDB.USUARIO,
            ConfigDB.PASSWORD
        )
    }
}

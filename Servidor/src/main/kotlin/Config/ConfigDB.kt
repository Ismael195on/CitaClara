package Config

object ConfigDB {
    // Parámetros de conexión cargados desde .env o desde variables del sistema.
    val SERVIDOR: String = EnvConfig.get("DB_HOST", "localhost")
    val PUERTO: Int = EnvConfig.get("DB_PORT", "3306").toInt()
    val BBDD: String = EnvConfig.get("DB_NAME", "citaclaraapp")
    val USUARIO: String = EnvConfig.get("DB_USERNAME", "root")
    val PASSWORD: String = EnvConfig.get("DB_PASSWORD")
}
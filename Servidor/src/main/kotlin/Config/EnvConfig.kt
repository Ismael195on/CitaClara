package Config

import java.io.File

object EnvConfig {
    fun get(name: String, default: String = ""): String {
        // Primero buscamos la variable en la configuración del sistema.
        val systemValue = System.getenv(name)
        if (!systemValue.isNullOrBlank()) {
            return clean(systemValue)
        }

        // Si no existe como variable del sistema, buscamos en el archivo .env.
        val dotEnvFile = File(".env")
        if (!dotEnvFile.isFile) {
            return default
        }

        val lines = dotEnvFile.readLines()

        for (line in lines) {
            val trimmedLine = line.trim()

            // Solo procesamos líneas que no estén vacías y que no sean comentarios.
            val isUsableLine = trimmedLine.isNotEmpty() && !trimmedLine.startsWith("#")

            if (isUsableLine) {
                val separatorPosition = trimmedLine.indexOf('=')

                // Una línea válida debe tener una clave antes del signo '='.
                val hasValidSeparator = separatorPosition > 0

                if (hasValidSeparator) {
                    val key = trimmedLine.substring(0, separatorPosition).trim()

                    if (key == name) {
                        val value = trimmedLine.substring(separatorPosition + 1)
                        return clean(value)
                    }
                }
            }
        }

        // La clave no se ha encontrado en ningún sitio.
        return default
    }

    private fun clean(value: String): String {
        return value.trim().trim('\'').trim('"')
    }
}

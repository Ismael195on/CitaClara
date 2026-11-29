package Config

object MailConfig {
    val host: String = EnvConfig.get("MAIL_HOST", "smtp.gmail.com")
    val port: Int = EnvConfig.get("MAIL_PORT", "587").toInt()
    val username: String = EnvConfig.get("MAIL_USERNAME")
    val password: String = EnvConfig.get("MAIL_PASSWORD")
    val fromAddress: String = EnvConfig.get("MAIL_FROM_ADDRESS", username)
    val fromName: String = EnvConfig.get("MAIL_FROM_NAME", "API de posts")
}

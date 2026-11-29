package com.example.Services

import Config.MailConfig
import jakarta.mail.Authenticator
import jakarta.mail.Message
import jakarta.mail.PasswordAuthentication
import jakarta.mail.Session
import jakarta.mail.Transport
import jakarta.mail.internet.InternetAddress
import jakarta.mail.internet.MimeMessage
import java.util.Properties

object MailService {
    fun sendNewPassword(recipient: String, newPassword: String) {
        val properties = Properties().apply {
            put("mail.smtp.auth", "true")
            put("mail.smtp.starttls.enable", "true")
            put("mail.smtp.host", MailConfig.host)
            put("mail.smtp.port", MailConfig.port.toString())
        }

        val session = Session.getInstance(properties, object : Authenticator() {
            override fun getPasswordAuthentication(): PasswordAuthentication {
                return PasswordAuthentication(MailConfig.username, MailConfig.password)
            }
        })

        val message = MimeMessage(session).apply {
            setFrom(InternetAddress(MailConfig.fromAddress, MailConfig.fromName))
            setRecipients(Message.RecipientType.TO, InternetAddress.parse(recipient))
            subject = "Restablecimiento de contraseña"
            setText(
                "Tu nueva contraseña es: $newPassword\n\n" +
                    "Cámbiala cuando accedas a la aplicación.",
                Charsets.UTF_8.name()
            )
        }

        Transport.send(message)
    }
}

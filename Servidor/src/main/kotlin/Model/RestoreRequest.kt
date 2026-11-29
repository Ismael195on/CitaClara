package Model

import kotlinx.serialization.Serializable

@Serializable
data class RestoreRequest(
    val email: String = ""
)

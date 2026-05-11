package no.mdl

data class UserRecord(
    val id: Int?,
    val email: String,
    val password: String,
    val verified: Boolean,
    val countryCode: String
)

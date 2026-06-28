package com.example.backhome.data.remote.dto
import kotlinx.serialization.Serializable

@Serializable

data class SignupRequestDto(
    val mail : String,
    val password : String,
    val username : String,
)



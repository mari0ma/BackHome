package com.example.backhome.data.remote.dto
import kotlinx.serialization.Serializable

@Serializable

data class SignupResponseDto(
    val userId : String,
    val mail : String,
    val username : String,
)


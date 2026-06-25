package com.example.backhome.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class LoginRequestDto(
    val mail : String,
    val password : String
)
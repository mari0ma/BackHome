package com.example.backhome.data.remote.dto
import kotlinx.serialization.Serializable

@Serializable

data class LoginResponseDto (
 val userId : String ,
    val mail : String ,
    val token : String ,
    )
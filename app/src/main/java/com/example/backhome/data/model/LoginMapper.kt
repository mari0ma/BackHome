package com.example.backhome.data.model

import com.example.backhome.data.remote.dto.LoginRequestDto
import com.example.backhome.data.remote.dto.LoginResponseDto
import com.example.backhome.domain.model.LoginRequest
import com.example.backhome.domain.model.LoginResponse

fun LoginResponseDto.toLoginResponse() : LoginResponse =
    LoginResponse(
        userId = userId,
        mail = mail,
        token = token
    )
fun LoginRequest.toLoginRequestDto() : LoginRequestDto =
    LoginRequestDto (
        password = password,
        mail = mail ,
    )

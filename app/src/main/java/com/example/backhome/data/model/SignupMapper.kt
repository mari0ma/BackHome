package com.example.backhome.data.model

import com.example.backhome.data.remote.dto.SignupRequestDto
import com.example.backhome.data.remote.dto.SignupResponseDto
import com.example.backhome.domain.model.SignupResponse
import com.example.backhome.domain.model.SignupRequest

fun SignupRequest. toSignupRequestDto() : SignupRequestDto = SignupRequestDto(
mail = mail,
    password = password,
    username = username,
)


fun SignupResponseDto . toSignupResponse() : SignupResponse = SignupResponse(

userId = userId,
    mail = mail,
    username = username,
)


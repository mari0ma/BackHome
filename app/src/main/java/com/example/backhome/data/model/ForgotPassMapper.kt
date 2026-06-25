package com.example.backhome.data.model

import com.example.backhome.data.remote.dto.ForgotPassRequestDto
import com.example.backhome.domain.model.ForgotPassRequest

fun ForgotPassRequest.toDto(): ForgotPassRequestDto {
    return ForgotPassRequestDto(
        emailAddress = this.email
    )
}
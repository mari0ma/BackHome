package com.example.backhome.domain.repository

import com.example.backhome.domain.model.LoginRequest
import com.example.backhome.domain.model.LoginResponse

interface LoginRepository {
    suspend fun login (request: LoginRequest) : Result<LoginResponse>
}
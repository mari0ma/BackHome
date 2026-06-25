package com.example.backhome.domain.repository

import com.example.backhome.domain.model.SignupRequest
import com.example.backhome.domain.model.SignupResponse

interface SignupRepository {
    suspend fun Signup (request: SignupRequest) : Result<SignupResponse>
}
package com.example.backhome.domain.repository

import com.example.backhome.domain.model.ForgotPassRequest

interface ForgotPassRepository {
    suspend fun sendPasswordResetEmail(request: ForgotPassRequest): Result<Unit>
}

package com.example.backhome.data.repository

import com.example.backhome.data.model.toDto
import com.example.backhome.domain.model.ForgotPassRequest
import com.example.backhome.domain.repository.ForgotPassRepository
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withContext

class ForgotPassRepoImp(
    private val firebaseAuth: FirebaseAuth
) : ForgotPassRepository {

    override suspend fun sendPasswordResetEmail(request: ForgotPassRequest): Result<Unit> {
        return withContext(Dispatchers.IO) {
            try {
                // 1. تحويل الـ Request لـ DTO باستخدام الـ Mapper قبل ما نبعته
                val dto = request.toDto()

                // 2. إرسال الإيميل عن طريق فايربيز
                firebaseAuth.sendPasswordResetEmail(dto.emailAddress).await()
                Result.success(Unit)
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }
}
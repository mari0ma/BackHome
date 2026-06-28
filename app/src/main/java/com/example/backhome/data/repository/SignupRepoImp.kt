package com.example.backhome.data.repository

import com.example.backhome.domain.model.SignupRequest
import com.example.backhome.domain.model.SignupResponse
import com.example.backhome.domain.repository.SignupRepository
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.userProfileChangeRequest
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withContext

class SignupRepoImp(private val firebaseAuth: FirebaseAuth) : SignupRepository {

    override suspend fun Signup(request: SignupRequest): Result<SignupResponse> {
        return withContext(Dispatchers.IO) {
            try {
                val result = firebaseAuth.createUserWithEmailAndPassword(
                    request.mail,
                    request.password
                ).await()

                val user = result.user

                // 2. بنعمل تحديث للبروفايل عشان نسجل الـ Username جوه الفايربيز
                val profileUpdates = userProfileChangeRequest {
                    displayName = request.username
                }
                user?.updateProfile(profileUpdates)?.await()

                if (user != null) {
                    user.sendEmailVerification().await()
                    // 3. بنرجع البيانات كاملة ونضيفة
                    val response = SignupResponse(
                        userId = user.uid,
                        mail = user.email ?: "",
                        username = user.displayName ?: request.username
                    )
                    Result.success(response)
                } else {
                    Result.failure(Exception("User is null after creation"))
                }
            } catch (e: Exception) {
                Result.failure(e) // لو الإيميل متسجل قبل كده أو الباسورد ضعيف بيمسك الإيرور هنا
            }
        }
    }
}
package com.example.backhome.data.repository

import com.example.backhome.data.model.toLoginResponse
import com.example.backhome.data.remote.dto.LoginResponseDto
import com.example.backhome.domain.model.LoginRequest
import com.example.backhome.domain.model.LoginResponse
import com.example.backhome.domain.repository.LoginRepository
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withContext
class LoginRepoImp( private val firebaseAuth: FirebaseAuth
) : LoginRepository{

        override suspend fun login(request: LoginRequest): Result<LoginResponse> {
            return withContext(Dispatchers.IO) { // حماية الـ UI thread
                try {
                    val result = firebaseAuth.signInWithEmailAndPassword(request.mail, request.password).await()
                    val user = result.user

                    if (user != null) {
                        // 🔒 1. التشيك الذكي: لو مش متفعل ارمي إيرور واخرج فوراً
                        if (!user.isEmailVerified) {
                            return@withContext Result.failure(Exception("Please verify your email address first! Check your inbox."))
                        }

                        // 🚀 2. الكود مش هيوصل هنا غير لو الإيميل متفعل فعلاً
                        val token = user.getIdToken(true).await().token ?: ""

                        val dto = LoginResponseDto(
                            userId = user.uid,
                            mail = user.email ?: "",
                            token = token
                        )

                        Result.success(dto.toLoginResponse())
                    } else {
                        Result.failure(Exception("User is null after successful sign in"))
                    }
                } catch (e: Exception) {
                    Result.failure(e)
                }
            }
        }

        private fun signInWithEmailAndPassword(email: Any, password: String) {}
    }

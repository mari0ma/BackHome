package com.example.backhome.viewmodel.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.backhome.domain.model.LoginRequest
import com.example.backhome.domain.repository.LoginRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class LoginViewModel(private val repository: LoginRepository) : ViewModel() {

    // المتغيرات دي عشان نعرف الشاشة حالة الـ Login إيه دلوقتي
    val isLoading = MutableStateFlow(false)
    val errorMessage = MutableStateFlow<String?>(null)
    val loginSuccess = MutableStateFlow(false)

    fun login(mail: String, password: String) {
        if (mail.isBlank() || password.isBlank()) {
            errorMessage.value = "الرجاء كتابة البريد الإلكتروني وكلمة المرور"
            return
        }

        viewModelScope.launch {
            isLoading.value = true
            errorMessage.value = null

            val request = LoginRequest(mail = mail, password = password)
            val result = repository.login(request)

            isLoading.value = false
            result.onSuccess {
                loginSuccess.value = true
            }.onFailure { exception ->
                errorMessage.value = exception.localizedMessage ?: "حدث خطأ ما"
            }
        }
    }
}
package com.example.backhome.viewmodel.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.backhome.domain.model.ForgotPassRequest
import com.example.backhome.domain.repository.ForgotPassRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch

class ForgotPasswordViewModel(private val repository: ForgotPassRepository) : ViewModel() {

    val isLoading = MutableStateFlow(false)
    val errorMessage = MutableStateFlow<String?>(null)
    val isEmailSent = MutableStateFlow(false)

    fun sendPasswordReset(email: String) {
        if (email.isBlank()) {
            errorMessage.value = "Please enter your email address"
            return
        }

        viewModelScope.launch {
            isLoading.value = true
            errorMessage.value = null

            val request = ForgotPassRequest(email = email)
            val result = repository.sendPasswordResetEmail(request)

            isLoading.value = false
            result.onSuccess {
                isEmailSent.value = true
            }.onFailure { exception ->
                errorMessage.value = exception.localizedMessage ?: "An error occurred, please try again"
            }
        }
    }
}
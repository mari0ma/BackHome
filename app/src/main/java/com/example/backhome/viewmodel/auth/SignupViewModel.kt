package com.example.backhome.viewmodel.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.backhome.domain.model.SignupRequest
import com.example.backhome.domain.repository.SignupRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch

class SignupViewModel(private val repository: SignupRepository) : ViewModel() {

    val isLoading = MutableStateFlow(false)
    val errorMessage = MutableStateFlow<String?>(null)
    val signupSuccess = MutableStateFlow(false)

    fun signup(mail: String, password: String, username: String) {
        if (mail.isBlank() || password.isBlank() || username.isBlank()) {
            errorMessage.value = "Please fill in all fields"
            return
        }

        viewModelScope.launch {
            isLoading.value = true
            errorMessage.value = null

            val request = SignupRequest(mail = mail, password = password, username = username)
            val result = repository.Signup(request)

            isLoading.value = false
            result.onSuccess {
                signupSuccess.value = true
            }.onFailure { exception ->
                errorMessage.value = exception.localizedMessage ?: "An error occurred during sign up"
            }
        }
    }
}
package com.example.backhome.ui.theme.auth

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.backhome.R
import com.example.backhome.ui.theme.components.PrimaryButton
import com.example.backhome.viewmodel.auth.SignupViewModel
import org.koin.androidx.compose.koinViewModel

@Composable
fun RegisterScreen(
    viewModel: SignupViewModel = koinViewModel(),
    onRegisterSuccess: () -> Unit = {},
    onNavigateToLogin: () -> Unit = {}
) {
    // مراقبة الـ States من الـ ViewModel
    val isLoading by viewModel.isLoading.collectAsState()
    val errorMessage by viewModel.errorMessage.collectAsState()
    val signupSuccess by viewModel.signupSuccess.collectAsState()

    LaunchedEffect(signupSuccess) {
        if (signupSuccess) {
            onRegisterSuccess()
        }
    }

    RegisterScreenContent(
        isLoading = isLoading,
        errorMessage = errorMessage,
        onRegisterClick = { email, password, username ->
            viewModel.signup(email, password, username)
        },
        onNavigateToLogin = onNavigateToLogin
    )
}

// الشاشة الـ Stateless المخصصة للـ UI والـ Preview
@Composable
fun RegisterScreenContent(
    isLoading: Boolean,
    errorMessage: String?,
    onRegisterClick: (String, String, String) -> Unit,
    onNavigateToLogin: () -> Unit
) {
    var username by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var passwordError by remember { mutableStateOf<String?>(null) }

    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        Image(
            painter = painterResource(R.drawable.img_1),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 32.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Sign up",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = colorResource(R.color.dark_green)
            )

            Spacer(modifier = Modifier.height(35.dp))

            RoundedField(
                value = username,
                onValueChange = { username = it },
                hint = "Username",
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Text,
                    imeAction = ImeAction.Next
                )
            )

            Spacer(modifier = Modifier.height(14.dp))

            RoundedField(
                value = email,
                onValueChange = { email = it },
                hint = "Email",
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Email,
                    imeAction = ImeAction.Next
                )
            )

            Spacer(modifier = Modifier.height(14.dp))

            RoundedField(
                value = password,
                onValueChange = {
                    password = it
                    passwordError = null
                },
                hint = "Password",
                password = true,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Password,
                    imeAction = ImeAction.Next
                )
            )

            Spacer(modifier = Modifier.height(14.dp))

            RoundedField(
                value = confirmPassword,
                onValueChange = {
                    confirmPassword = it
                    passwordError = null
                },
                hint = "Confirm password",
                password = true,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Password,
                    imeAction = ImeAction.Done
                )
            )

            Spacer(modifier = Modifier.height(20.dp))

            // عرض خطأ عدم تطابق كلمة المرور أو خطأ السيرفر
            val displayError = passwordError ?: errorMessage
            if (displayError != null) {
                Text(
                    text = displayError,
                    color = MaterialTheme.colorScheme.error,
                    fontSize = 14.sp,
                    modifier = Modifier.padding(bottom = 12.dp)
                )
            }

            if (isLoading) {
                CircularProgressIndicator(color = colorResource(R.color.dark_green))
            } else {
                PrimaryButton(
                    text = "Sign up",
                    onClick = {
                        if (password != confirmPassword) {
                            passwordError = "Passwords do not match!"
                        } else {
                            onRegisterClick(email, password, username)
                        }
                    }
                )
            }

            Spacer(modifier = Modifier.height(18.dp))

            Row {
                Text(
                    text = "Already have an account? ",
                    fontSize = 18.sp
                )

                Text(
                    text = "Login",
                    color = colorResource(R.color.nav_selected_green),
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.clickable { onNavigateToLogin() }
                )
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun RegisterScreenPreview() {
    // الـ Preview هيشتغل فوراً بشكل صحيح وثابت
    RegisterScreenContent(
        isLoading = false,
        errorMessage = null,
        onRegisterClick = { _, _, _ -> },
        onNavigateToLogin = {}
    )
}
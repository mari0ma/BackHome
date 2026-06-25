package com.example.backhome.ui.theme.auth

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.backhome.R
import com.example.backhome.ui.theme.components.PrimaryButton
import com.example.backhome.viewmodel.auth.ForgotPasswordViewModel
import org.koin.androidx.compose.koinViewModel

@Composable
fun ForgetPasswordScreen(
    viewModel: ForgotPasswordViewModel = koinViewModel(),
    onNavigateBackToLogin: () -> Unit = {}
) {
    val context = LocalContext.current
    val isLoading by viewModel.isLoading.collectAsState()
    val errorMessage by viewModel.errorMessage.collectAsState()
    val isEmailSent by viewModel.isEmailSent.collectAsState()

    // لو الإيميل اتبعت بنجاح، بنظهر رسالة ونرجعه لشاشة الـ Login
    LaunchedEffect(isEmailSent) {
        if (isEmailSent) {
            Toast.makeText(context, "Reset link sent successfully! Check your inbox.", Toast.LENGTH_LONG).show()
            onNavigateBackToLogin()
        }
    }

    ForgetPasswordScreenContent(
        isLoading = isLoading,
        errorMessage = errorMessage,
        onSendResetEmailClick = { email ->
            viewModel.sendPasswordReset(email)
        }
    )
}

// الشاشة الـ Stateless المخصصة للـ UI والـ Preview
@Composable
fun ForgetPasswordScreenContent(
    isLoading: Boolean,
    errorMessage: String?,
    onSendResetEmailClick: (String) -> Unit
) {
    var email by remember { mutableStateOf("") }

    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        Image(
            painter = painterResource(R.drawable.img_2),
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
                text = "Forgot Password",
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(40.dp))

            RoundedField(
                value = email,
                onValueChange = { email = it },
                hint = "Email"
            )

            Spacer(modifier = Modifier.height(30.dp))

            if (errorMessage != null) {
                Text(
                    text = errorMessage,
                    color = MaterialTheme.colorScheme.error,
                    fontSize = 14.sp,
                    modifier = Modifier.padding(bottom = 12.dp)
                )
            }

            if (isLoading) {
                CircularProgressIndicator(color = Color.White)
            } else {
                PrimaryButton(
                    text = "Send reset link",
                    onClick = { onSendResetEmailClick(email) }
                )
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ForgetPasswordScreenPreview() {
    ForgetPasswordScreenContent(
        isLoading = false,
        errorMessage = null,
        onSendResetEmailClick = {}
    )
}
package com.example.backhome.ui.theme.auth

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.backhome.R
import com.example.backhome.ui.theme.components.PrimaryButton

@Composable
fun EmailVerificationScreen(
    onNavigateToLogin: () -> Unit = {}
) {
    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        // استخدام نفس خلفية الساين أب للتناسق البصري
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
                text = "Verify your Email",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = colorResource(R.color.dark_green)
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "We have sent a verification link to your email address. Please check your inbox and verify your account before logging in.",
                fontSize = 16.sp,
                color = colorResource(R.color.dark_green),
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 8.dp)
            )

            Spacer(modifier = Modifier.height(40.dp))

            PrimaryButton(
                text = "Go to Login",
                onClick = onNavigateToLogin
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun EmailVerificationScreenPreview() {
    EmailVerificationScreen()
}
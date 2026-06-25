package com.example.backhome.ui.theme.auth
import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.backhome.R
import com.example.backhome.ui.theme.components.PrimaryButton
import androidx.compose.ui.layout.ContentScale

@Composable
fun RegisterScreen(
    onRegisterSuccess: () -> Unit = {}
) {


    var username by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }



    Box(
        modifier = Modifier
            .fillMaxSize()
    ) {


        Image(
            painter = painterResource(R.drawable.img_1),
            contentDescription = null,

            modifier = Modifier
                .fillMaxSize(),

            contentScale = ContentScale.Crop
        )


        Column(

            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 32.dp),

            verticalArrangement = Arrangement.Center,

            horizontalAlignment = Alignment.CenterHorizontally

        ){

        Text(

            text = "Sign up",

            fontSize = 32.sp,

            fontWeight = FontWeight.Bold,

            color = colorResource(R.color.dark_green)

        )



        Spacer(modifier = Modifier.height(35.dp))



        RoundedField(
            value = username,
            onValueChange = {username = it},
            hint = "Username"
        )



        Spacer(modifier = Modifier.height(14.dp))



        RoundedField(
            value = email,
            onValueChange = {email = it},
            hint = "Email"
        )



        Spacer(modifier = Modifier.height(14.dp))



        RoundedField(
            value = password,
            onValueChange = {password = it},
            hint = "Password",
            password = true
        )



        Spacer(modifier = Modifier.height(14.dp))



        RoundedField(
            value = confirmPassword,
            onValueChange = {confirmPassword = it},
            hint = "Confirm password",
            password = true
        )



        Spacer(modifier = Modifier.height(30.dp))



        PrimaryButton(

            text = "Sign up",

            onClick = onRegisterSuccess

        )

    }

}}
package com.example.backhome.ui.theme.auth



import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.backhome.R
import com.example.backhome.ui.theme.components.PrimaryButton


@Composable
fun ForgetPasswordScreen(
    onSendResetEmail: () -> Unit = {}
){

    var email by remember {
        mutableStateOf("")
    }


    Box(
        modifier = Modifier.fillMaxSize()
    ){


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

        ){



            Text(

                text = "Forgot Password",

                fontSize = 30.sp,

                fontWeight = FontWeight.Bold,

                color = Color.White

            )



            Spacer(
                modifier = Modifier.height(40.dp)
            )



            RoundedField(

                value = email,

                onValueChange = {
                    email = it
                },

                hint = "Email"

            )



            Spacer(
                modifier = Modifier.height(30.dp)
            )



            PrimaryButton(

                text = "Send reset link",

                onClick = onSendResetEmail

            )

        }

    }

}
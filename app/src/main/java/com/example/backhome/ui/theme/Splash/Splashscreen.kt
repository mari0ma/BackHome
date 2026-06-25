package com.example.lostpets.ui.theme.splash


import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.backhome.R
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(
    onTimeout: () -> Unit = {}   // called once the splash delay finishes
) {

    // Wait, then navigate onward exactly once (LaunchedEffect with Unit key
    // runs only on first composition, not on every recomposition)
    LaunchedEffect(Unit) {
        delay(2000)   // 2 seconds — adjust as you like
        onTimeout()
    }

    val myFont = FontFamily(
        Font(R.font.new_font, FontWeight.Normal)
    )


    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                colorResource(R.color.dark_green)
            ),

        contentAlignment = Alignment.Center
    ) {


        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {


            Image(
                painter = painterResource(
                    id = R.drawable.logo
                ),

                contentDescription = stringResource(
                    R.string.app_name
                ),

                modifier = Modifier.size(220.dp),

                contentScale = ContentScale.Fit
            )


            Spacer(
                modifier = Modifier.height(16.dp)
            )


            Text(

                text = stringResource(
                    R.string.app_name
                ),

                fontSize = 50.sp,

                fontWeight = FontWeight.ExtraBold,

                fontFamily = myFont,

                color = colorResource(
                    R.color.text_white
                ),

                letterSpacing = 2.sp
            )
        }
    }
}
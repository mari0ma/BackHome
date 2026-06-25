package com.example.backhome.ui.theme.components


import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.backhome.R

/** Solid dark-green button — primary actions (Login, Submit, Adopt). */
@Composable
fun PrimaryButton(
    text: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {}
) {
    Button(
        onClick  = onClick,
        modifier = modifier.fillMaxWidth().height(48.dp),
        shape    = RoundedCornerShape(50),
        colors   = ButtonDefaults.buttonColors(
            containerColor = colorResource(R.color.dark_green),
            contentColor   = colorResource(R.color.text_white)
        )
    ) {
        Text(text, fontSize = 15.sp, fontWeight = FontWeight.Medium)
    }
}

/** Outlined button — secondary actions (Contact Shelter, Register link). */
@Composable
fun SecondaryButton(
    text: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {}
) {
    OutlinedButton(
        onClick  = onClick,
        modifier = modifier.fillMaxWidth().height(48.dp),
        shape    = RoundedCornerShape(50),
        colors   = ButtonDefaults.outlinedButtonColors(
            contentColor = colorResource(R.color.dark_green)
        ),
        border = androidx.compose.foundation.BorderStroke(1.dp, colorResource(R.color.dark_green))
    ) {
        Text(text, fontSize = 15.sp, fontWeight = FontWeight.Medium)
    }
}
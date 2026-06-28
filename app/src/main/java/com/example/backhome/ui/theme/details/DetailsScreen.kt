package com.example.backhome.ui.theme.details

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.backhome.R
import com.example.backhome.data.model.Pet
import com.example.backhome.ui.theme.components.PrimaryButton

// Define the brown color
val BrownText = Color(0xFF5D4037)
// Replace with your font file
val MyCustomFont = FontFamily.Default

@Composable
fun DetailsScreen(
    pet: Pet,
    isFavorite: Boolean = false,
    onFavoriteClick: () -> Unit = {},
    onBackClick: () -> Unit = {},
    onAdoptClick: () -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8F6F2))
            .verticalScroll(rememberScrollState())
    ) {
        // Image section kept as requested
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(350.dp)
        ) {
            Image(
                painter = painterResource(id = pet.imageRes),
                contentDescription = pet.name,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )

            IconButton(
                onClick = onBackClick,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(12.dp)
                    .clip(RoundedCornerShape(50))
                    .background(Color.White.copy(alpha = 0.7f))
            ) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = BrownText)
            }

            IconButton(
                onClick = onFavoriteClick,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(12.dp)
                    .clip(RoundedCornerShape(50))
                    .background(Color.White.copy(alpha = 0.7f))
            ) {
                Icon(
                    imageVector = if (isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                    contentDescription = "Favorite",
                    tint = BrownText
                )
            }
        }

        Column(modifier = Modifier.padding(20.dp)) {
            Text(
                text = pet.name,
                fontSize = 36.sp,
                fontWeight = FontWeight.ExtraBold,
                color = BrownText,
                fontFamily = MyCustomFont
            )

            Spacer(Modifier.height(8.dp))

            Text(
                text = pet.location,
                fontSize = 20.sp,
                color = BrownText,
                fontFamily = MyCustomFont
            )

            Spacer(Modifier.height(24.dp))

            // Info grid with borders
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                DetailItem(label = stringResource(R.string.breed), value = pet.breed, modifier = Modifier.weight(1f))
                DetailItem(label = stringResource(R.string.age), value = pet.age, modifier = Modifier.weight(1f))
                DetailItem(label = stringResource(R.string.gender), value = pet.gender, modifier = Modifier.weight(1f))
            }

            Spacer(Modifier.height(24.dp))

            Text(
                text = stringResource(R.string.description),
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = BrownText,
                fontFamily = MyCustomFont
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = pet.description,
                fontSize = 15.sp,
                color = BrownText,
                lineHeight = 22.sp,
                fontFamily = MyCustomFont
            )

            Spacer(Modifier.height(32.dp))

            PrimaryButton(
                text = stringResource(R.string.adopt),
                onClick = onAdoptClick
            )

            Spacer(Modifier.height(24.dp))
        }
    }
}

@Composable
private fun DetailItem(
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .border(1.dp, BrownText, RoundedCornerShape(12.dp))
            .padding(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(label, fontSize = 12.sp, color = BrownText, fontFamily = MyCustomFont)
        Spacer(Modifier.height(4.dp))
        Text(value, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = BrownText, fontFamily = MyCustomFont)
    }
}
package com.example.backhome.ui.theme.details


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.backhome.R
import com.example.backhome.data.model.Pet
import com.example.backhome.ui.theme.components.PrimaryButton
import com.example.backhome.ui.theme.components.SecondaryButton

@Composable
fun DetailsScreen(
    pet: Pet,
    onBackClick: () -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colorResource(R.color.screen_background))
            .verticalScroll(rememberScrollState())
    ) {
        // Image placeholder
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(260.dp)
                .background(colorResource(R.color.dark_green)),
            contentAlignment = Alignment.Center
        ) {
            Text("🐾", fontSize = 64.sp)

            IconButton(
                onClick  = onBackClick,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(12.dp)
                    .clip(RoundedCornerShape(50))
                    .background(colorResource(R.color.card_background))
            ) {
                Icon(
                    imageVector        = Icons.Default.ArrowBack,
                    contentDescription = "Back",
                    tint               = colorResource(R.color.text_primary)
                )
            }

            IconButton(
                onClick  = { /* toggle favorite — wire to FavoriteViewModel */ },
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(12.dp)
                    .clip(RoundedCornerShape(50))
                    .background(colorResource(R.color.card_background))
            ) {
                Icon(
                    imageVector        = Icons.Default.FavoriteBorder,
                    contentDescription = stringResource(R.string.favorites),
                    tint               = colorResource(R.color.lost_red)
                )
            }
        }

        Column(modifier = Modifier.padding(20.dp)) {
            Text(
                text       = pet.name,
                fontSize   = 22.sp,
                fontWeight = FontWeight.Bold,
                color      = colorResource(R.color.text_primary)
            )

            Spacer(Modifier.height(4.dp))

            Text(
                text     = pet.location,
                fontSize = 13.sp,
                color    = colorResource(R.color.text_secondary)
            )

            Spacer(Modifier.height(20.dp))

            // Info grid
            Row(modifier = Modifier.fillMaxWidth()) {
                DetailItem(
                    label = stringResource(R.string.breed),
                    value = pet.breed,
                    modifier = Modifier.weight(1f)
                )
                DetailItem(
                    label = stringResource(R.string.age),
                    value = pet.age,
                    modifier = Modifier.weight(1f)
                )
                DetailItem(
                    label = stringResource(R.string.gender),
                    value = pet.gender,
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(Modifier.height(24.dp))

            Text(
                text       = stringResource(R.string.description),
                fontSize   = 15.sp,
                fontWeight = FontWeight.Medium,
                color      = colorResource(R.color.text_primary)
            )
            Spacer(Modifier.height(6.dp))
            Text(
                text       = pet.description,
                fontSize   = 13.sp,
                color      = colorResource(R.color.text_secondary),
                lineHeight = 20.sp
            )

            Spacer(Modifier.height(32.dp))

            PrimaryButton(text = stringResource(R.string.adopt))
            Spacer(Modifier.height(10.dp))
            SecondaryButton(text = stringResource(R.string.contact_shelter))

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
    Column(modifier = modifier) {
        Text(label, fontSize = 11.sp, color = colorResource(R.color.text_tertiary))
        Spacer(Modifier.height(4.dp))
        Text(value, fontSize = 14.sp, fontWeight = FontWeight.Medium, color = colorResource(R.color.text_primary))
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun DetailsScreenPreview() {
    // عملنا Mock Data مطابقة بالظبط لكل الحقول الـ 12 اللي عندك
    val mockPet = Pet(
        id = "1",
        name = "مشمش / Mishmish",
        breed = "شبراوي / Baladi",
        age = "سنتين / 2 Years",
        ageGroup = "Adult",
        gender = "ذكر / Male",
        sizeGroup = "Medium",
        species = "Dog",
        location = "القاهرة، مصر",
        description = "كلب لطيف جداً وبيحب اللعب مع الأطفال ومطيع، تم إنقاذه وتطعيمه بالكامل ومستني بيت جديد يحميه.",
        imageUrl = null, // حطناه null عشان الـ Type بتاعه String?
        status = "Available"
    )

    DetailsScreen(
        pet = mockPet,
        onBackClick = {}
    )
}
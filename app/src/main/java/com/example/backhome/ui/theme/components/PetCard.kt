package com.example.backhome.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.backhome.R
import com.example.backhome.data.model.Pet


private val CardRadius = 50.dp


val new_font = FontFamily(
    Font(R.font.new_font)
)


@Composable
fun PetCard(
    pet: Pet,
    isFavorite: Boolean = false,
    isAvailable: Boolean = pet.isAvailable,
    onClick: () -> Unit = {},
    onFavoriteClick: () -> Unit = {}
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),

        shape = RoundedCornerShape(CardRadius),

        colors = CardDefaults.cardColors(
            containerColor = colorResource(R.color.card_background)
        ),

        elevation = CardDefaults.cardElevation(0.dp),

        border = BorderStroke(
            0.5.dp,
            colorResource(R.color.border_light)
        )
    ) {


        Row(
            modifier = Modifier.padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {


            Box(
                modifier = Modifier
                    .size(130.dp)
                    .clip(CircleShape)
                    .background(
                        colorResource(R.color.screen_background)
                    ),

                contentAlignment = Alignment.Center
            ) {


                Image(
                    painter = painterResource(
                        id = pet.imageRes
                    ),
                    contentDescription = pet.name,
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(CircleShape),
                    contentScale = ContentScale.Crop
                )

            }



            Spacer(
                modifier = Modifier.width(28.dp)
            )



            Column(
                modifier = Modifier.weight(1f)
            ) {


                Text(
                    text = pet.name,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Medium,
                    fontFamily = new_font,
                    color = colorResource(R.color.text_primary)
                )


                Text(
                    text = "${pet.breed} · ${pet.age}",
                    fontSize = 16.sp,
                    fontFamily = new_font,
                    color = colorResource(R.color.text_secondary)
                )


                Text(
                    text = pet.location,
                    fontSize = 15.sp,
                    fontFamily = new_font,
                    color = colorResource(R.color.text_tertiary)
                )

            }



            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {


                IconButton(
                    onClick = onFavoriteClick
                ) {

                    Icon(
                        imageVector =
                            if (isFavorite)
                                Icons.Default.Favorite
                            else
                                Icons.Default.FavoriteBorder,

                        contentDescription = "Favorite"
                    )

                }


                AdoptionStatusBadge(
                    isAvailable = isAvailable
                )

            }

        }

    }

}



@Composable
fun AdoptionStatusBadge(
    isAvailable: Boolean
) {


    val bg =
        if (isAvailable)
            colorResource(R.color.found_amber_bg)
        else
            colorResource(R.color.lost_red_bg)


    val fg =
        if (isAvailable)
            colorResource(R.color.found_amber)
        else
            colorResource(R.color.lost_red)



    Text(
        text =
            if(isAvailable)
                "Available"
            else
                "Adopted",

        fontSize = 13.sp,

        color = fg,

        modifier = Modifier
            .clip(
                RoundedCornerShape(30.dp)
            )
            .background(bg)
            .padding(
                horizontal = 10.dp,
                vertical = 5.dp
            )
    )

}
package com.example.backhome.ui.theme.favorite


import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.backhome.R
import com.example.backhome.data.model.Pet
import com.example.backhome.ui.components.PetCard



// ====== CONTROL SIZES HERE ======

private val HeaderRadius = 30.dp
private val HeaderTextSize = 20.sp
private val TitleTextSize = 18.sp

private val HeaderPadding = 16.dp




val LespoFont = FontFamily(
    Font(R.font.new_font)
)



@Composable
fun FavoriteScreen(
    favorites: List<Pet> = emptyList(),
    onPetClick: (Pet) -> Unit = {}
) {



    Box(

        modifier = Modifier.fillMaxSize()

    ){



        // Background image

        Image(

            painter = painterResource(
                R.drawable.img_5
            ),

            contentDescription = null,

            modifier = Modifier.fillMaxSize(),

            contentScale = ContentScale.Crop

        )





        Column(

            modifier = Modifier
                .fillMaxSize()

        ){



            // Rounded header

            Box(

                modifier = Modifier

                    .fillMaxWidth()

                    .padding(
                        horizontal = 12.dp,
                        vertical = 8.dp
                    )

                    .clip(
                        RoundedCornerShape(HeaderRadius)
                    )

                    .background(
                        colorResource(R.color.dark_green)
                    )

                    .padding(
                        horizontal = HeaderPadding,
                        vertical = 14.dp
                    )


            ){


                Text(

                    text = stringResource(R.string.app_name),

                    color =
                        colorResource(R.color.text_white),

                    fontSize = HeaderTextSize,

                    fontWeight =
                        FontWeight.Bold,

                    fontFamily = LespoFont

                )

            }





            Column(

                modifier = Modifier.padding(
                    horizontal = 16.dp,
                    vertical = 12.dp
                )

            ){


                Text(

                    text =
                        stringResource(R.string.favorites),

                    fontSize = TitleTextSize,

                    fontWeight =
                        FontWeight.Medium,

                    fontFamily = LespoFont,

                    color =
                        colorResource(
                            R.color.text_primary
                        )

                )


            }





            if(favorites.isEmpty()){



                Box(

                    modifier = Modifier.fillMaxSize(),

                    contentAlignment = Alignment.Center

                ){


                    Text(

                        text =
                            stringResource(R.string.no_data),

                        fontFamily = LespoFont,

                        color =
                            colorResource(
                                R.color.text_tertiary
                            )

                    )


                }



            }else{



                LazyColumn(

                    modifier = Modifier.fillMaxSize(),

                    contentPadding =
                        PaddingValues(
                            horizontal = 16.dp,
                            vertical = 4.dp
                        ),

                    verticalArrangement =
                        Arrangement.spacedBy(14.dp)


                ){



                    items(

                        favorites,

                        key = {it.id}

                    ){ pet ->



                        PetCard(

                            pet = pet,

                            onClick = {
                                onPetClick(pet)
                            }

                        )



                    }



                }



            }





        }



    }


}
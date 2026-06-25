package com.example.backhome.ui.theme.Home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.backhome.R
import com.example.backhome.data.model.Pet
import com.example.backhome.ui.components.PetCard


// Change these values whenever you want
private val HeaderRadius = 30.dp
private val HeaderPadding = 16.dp

private val TitleSize = 20.sp
private val SectionSize = 18.sp

// Reduced from 16.dp -> 10.dp so the wider/more-rounded PetCard has less
// side margin eaten up by the screen, making it visually wider edge-to-edge
private val ListHorizontalPadding = 10.dp


// Your font
val LespoFont = FontFamily(
    Font(R.font.new_font)
)



@Composable
fun HomeScreen(
    pets: List<Pet> = emptyList(),
    isLoading: Boolean = false,
    errorMessage: String? = null,
    onPetClick: (Pet) -> Unit = {}
) {


    Column(

        modifier = Modifier
            .fillMaxSize()
            .background(
                colorResource(R.color.screen_background)
            )

    ) {



        // Rounded Header

        Box(

            modifier = Modifier

                .fillMaxWidth()

                .padding(horizontal = 12.dp, vertical = 8.dp)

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

            Row(

                verticalAlignment = Alignment.CenterVertically

            ){

                Text(

                    text = stringResource(R.string.app_name),

                    color =
                        colorResource(R.color.text_white),

                    fontSize = TitleSize,

                    fontWeight = FontWeight.Bold,

                    fontFamily = LespoFont

                )


                Spacer(
                    modifier = Modifier.width(6.dp)
                )


                Text(

                    text = "🐾",

                    fontSize = 18.sp

                )

            }

        }




        when {


            isLoading -> {


                Box(

                    modifier = Modifier.fillMaxSize(),

                    contentAlignment = Alignment.Center

                ){

                    CircularProgressIndicator(

                        color =
                            colorResource(R.color.dark_green)

                    )


                }

            }



            errorMessage != null -> {


                Box(

                    modifier = Modifier.fillMaxSize(),

                    contentAlignment = Alignment.Center

                ){

                    Text(

                        text =
                            stringResource(R.string.error),

                        color =
                            colorResource(R.color.lost_red),

                        fontSize = 14.sp,

                        fontFamily = LespoFont

                    )

                }


            }



            pets.isEmpty() -> {


                Box(

                    modifier = Modifier.fillMaxSize(),

                    contentAlignment = Alignment.Center

                ){

                    Text(

                        text =
                            stringResource(R.string.no_data),

                        color =
                            colorResource(R.color.text_tertiary),

                        fontFamily = LespoFont

                    )

                }


            }



            else -> LazyColumn(


                modifier = Modifier.fillMaxSize(),


                contentPadding =
                    PaddingValues(
                        horizontal = ListHorizontalPadding,
                        vertical = 12.dp
                    ),


                verticalArrangement =
                    Arrangement.spacedBy(14.dp)


            ){



                item {


                    Text(

                        text =
                            stringResource(R.string.pets),

                        fontSize = SectionSize,

                        fontWeight =
                            FontWeight.Medium,

                        fontFamily = LespoFont,

                        color =
                            colorResource(
                                R.color.text_primary
                            )

                    )


                }



                items(

                    pets,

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
package com.example.backhome.ui.theme.Search


import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.backhome.R
import com.example.backhome.data.model.Pet
import com.example.backhome.ui.components.PetCard
import com.example.backhome.ui.theme.components.SearchBar



val new_font = FontFamily(
    Font(R.font.new_font)
)



@Composable
fun SearchScreen(

    query: String,

    selectedFilter: String,

    results: List<Pet>,

    isLoading: Boolean = false,

    errorMessage: String? = null,


    // ⭐ added
    favoriteIds: Set<String> = emptySet(),

    // ⭐ added
    onFavoriteClick: (Pet) -> Unit = {},


    onQueryChange: (String) -> Unit,

    onFilterChange: (String) -> Unit,

    onPetClick: (Pet) -> Unit

) {


    val filters = listOf(
        "Name",
        "Type",
        "Breed",
        "Area"
    )



    Box(
        modifier = Modifier.fillMaxSize()
    ) {



        Image(

            painter = painterResource(
                R.drawable.img_4
            ),

            contentDescription = null,

            modifier = Modifier.fillMaxSize(),

            contentScale = ContentScale.Crop

        )




        Column(

            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)

        ) {



            Text(

                text = "Search",

                fontSize = 28.sp,

                fontWeight = FontWeight.Bold,

                fontFamily = new_font,

                color = colorResource(
                    R.color.text_white
                )

            )



            Spacer(
                Modifier.height(20.dp)
            )




            SearchBar(

                query = query,

                onQueryChange = onQueryChange

            )



            Spacer(
                Modifier.height(20.dp)
            )




            Row(

                modifier = Modifier.fillMaxWidth(),

                horizontalArrangement =
                    Arrangement.spacedBy(8.dp)

            ) {


                filters.forEach { filter ->


                    FilterChip(

                        selected =
                            selectedFilter == filter,


                        onClick = {

                            onFilterChange(filter)

                        },


                        label = {

                            Text(

                                text = filter,

                                fontFamily = new_font,

                                fontSize = 13.sp

                            )

                        },


                        shape =
                            RoundedCornerShape(30.dp)

                    )

                }

            }




            Spacer(
                Modifier.height(20.dp)
            )





            when {



                isLoading -> {



                    Box(

                        modifier =
                            Modifier.fillMaxSize(),

                        contentAlignment =
                            Alignment.Center

                    ){

                        CircularProgressIndicator()

                    }


                }




                errorMessage != null -> {



                    Box(

                        modifier =
                            Modifier.fillMaxSize(),

                        contentAlignment =
                            Alignment.Center

                    ){


                        Text(

                            text = errorMessage,

                            fontFamily = new_font,

                            color =
                                colorResource(
                                    R.color.text_white
                                )

                        )


                    }


                }




                results.isEmpty() -> {



                    Box(

                        modifier =
                            Modifier.fillMaxSize(),


                        contentAlignment =
                            Alignment.Center

                    ){


                        Text(

                            text = "No pets found",


                            fontFamily = new_font,


                            fontSize = 15.sp,


                            color =
                                colorResource(
                                    R.color.text_white
                                )

                        )

                    }


                }





                else -> {



                    LazyColumn(


                        modifier =
                            Modifier.fillMaxSize(),


                        verticalArrangement =
                            Arrangement.spacedBy(12.dp)


                    ) {



                        items(

                            results,

                            key = {
                                it.id
                            }

                        ){ pet ->




                            PetCard(


                                pet = pet,



                                // ⭐ heart state
                                isFavorite =
                                    pet.id in favoriteIds,



                                // ⭐ toggle heart
                                onFavoriteClick = {

                                    onFavoriteClick(pet)

                                },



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


}
package com.example.backhome.ui.theme.search

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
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
import com.example.backhome.ui.theme.components.PetItem
import com.example.backhome.ui.theme.components.SearchBar
import com.example.backhome.viewmodel.favorite.FavoriteViewModel
import org.koin.androidx.compose.koinViewModel

val new_font = FontFamily(
    Font(R.font.new_font)
)

@Composable
fun SearchScreen(
    results: List<Pet> = emptyList(),
    isLoading: Boolean = false,
    onPetClick: (Pet) -> Unit = {},
    // 🚀 حقن الـ ViewModel المشترك عشان نراقب القلوب ونحدثها فوري في السيرش
    favoriteViewModel: FavoriteViewModel = koinViewModel()
) {
    var query by remember { mutableStateOf("") }
    var selectedFilter by remember { mutableStateOf("Name") }

    val filters = listOf("Name", "Type", "Breed", "Area")

    // مراقبة لستة الـ IDs المعمول لها فافوريت حالياً
    val favoriteIds by favoriteViewModel.favoriteIds.collectAsState()

    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(R.drawable.img_4),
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
                color = colorResource(R.color.text_white)
            )

            Spacer(Modifier.height(20.dp))

            // Rounded Search Bar
            SearchBar(
                query = query,
                onQueryChange = { query = it }
            )

            Spacer(Modifier.height(20.dp))

            // Filter chips
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                filters.forEach { filter ->
                    FilterChip(
                        selected = selectedFilter == filter,
                        onClick = { selectedFilter = filter },
                        label = {
                            Text(
                                text = filter,
                                fontFamily = new_font,
                                fontSize = 13.sp
                            )
                        },
                        shape = RoundedCornerShape(30.dp)
                    )
                }
            }

            Spacer(Modifier.height(20.dp))

            when {
                isLoading -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }

                results.isEmpty() -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "No pets found",
                            fontFamily = new_font,
                            fontSize = 15.sp,
                            color = colorResource(R.color.text_white)
                        )
                    }
                }

                else -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(results) { pet ->
                            // فحص لو الـ Pet ده معمول له فافوريت عشان نلون قلبه
                            val isFav = favoriteIds.contains(pet.id)

                            PetItem(
                                pet = pet,
                                isFavorite = isFav,
                                onPetClick = onPetClick,
                                onFavoriteClick = { selectedPet ->
                                    favoriteViewModel.toggleFavorite(selectedPet)
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}
package com.example.backhome.ui.theme.Home

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.backhome.data.model.Pet
import com.example.backhome.ui.theme.components.PetItem
import com.example.backhome.viewmodel.favorite.FavoriteViewModel
import org.koin.androidx.compose.koinViewModel

@Composable
fun HomeScreen(
    pets: List<Pet>,
    onPetClick: (Pet) -> Unit,
    favoriteViewModel: FavoriteViewModel = koinViewModel()
) {
    val favoriteIds by favoriteViewModel.favoriteIds.collectAsState()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(pets) { pet ->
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
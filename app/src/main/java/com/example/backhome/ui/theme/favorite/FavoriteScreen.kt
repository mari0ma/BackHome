package com.example.backhome.ui.theme.favorite

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.backhome.data.model.Pet
import com.example.backhome.ui.theme.components.PetItem
import com.example.backhome.viewmodel.favorite.FavoriteViewModel
import org.koin.androidx.compose.koinViewModel

@Composable
fun FavoriteScreen(
    viewModel: FavoriteViewModel = koinViewModel(),
    onPetClick: (Pet) -> Unit = {}
) {
    val favoritePets by viewModel.favoritePets.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val errorMessage by viewModel.errorMessage.collectAsState()
    val favoriteIds by viewModel.favoriteIds.collectAsState()

    FavoriteScreenContent(
        favoritePets = favoritePets,
        favoriteIds = favoriteIds,
        isLoading = isLoading,
        errorMessage = errorMessage,
        onPetClick = onPetClick,
        onFavoriteClick = { pet -> viewModel.toggleFavorite(pet) }
    )
}

@Composable
fun FavoriteScreenContent(
    favoritePets: List<Pet>,
    favoriteIds: Set<String>,
    isLoading: Boolean,
    errorMessage: String?,
    onPetClick: (Pet) -> Unit,
    onFavoriteClick: (Pet) -> Unit
) {
    Box(modifier = Modifier.fillMaxSize()) {
        if (isLoading) {
            CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
        } else if (errorMessage != null) {
            Text(
                text = errorMessage,
                modifier = Modifier.align(Alignment.Center),
                color = MaterialTheme.colorScheme.error
            )
        } else if (favoritePets.isEmpty()) {
            Text(
                text = "No favorite pets yet!",
                modifier = Modifier.align(Alignment.Center)
            )
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(favoritePets) { pet ->
                    val isFav = favoriteIds.contains(pet.id)

                    PetItem(
                        pet = pet,
                        isFavorite = isFav,
                        onPetClick = onPetClick,
                        onFavoriteClick = onFavoriteClick
                    )
                }
            }
        }
    }
}
package com.example.backhome.viewmodel.favorite

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.backhome.data.model.Pet
import com.example.backhome.domain.usecase.FavoritePetUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FavoriteViewModel @Inject constructor(
    private val favoritePetUseCase: FavoritePetUseCase
) : ViewModel() {

    val favorites: StateFlow<List<Pet>> = favoritePetUseCase.observe()
        .stateIn(
            scope   = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun toggleFavorite(petId: String, isFavorite: Boolean) {
        viewModelScope.launch {
            favoritePetUseCase.toggle(petId, isFavorite)
        }
    }
}
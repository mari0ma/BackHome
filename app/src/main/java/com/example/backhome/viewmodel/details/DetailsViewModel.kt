package com.example.backhome.viewmodel.details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.backhome.data.model.Pet
import com.example.backhome.domain.usecase.FavoritePetUseCase
import com.example.backhome.domain.usecase.GetPetByIdUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * DetailsScreen is reached via the "details/{petId}" route, so this
 * ViewModel takes the petId string and resolves the real Pet from
 * PetRepository's cache (populated by Home/Search) via GetPetByIdUseCase —
 * no new network call, since RescueGroupsApi has no single-animal endpoint.
 *
 * isFavorite isn't a field on Pet, so it's derived by comparing pet.id
 * against FavoritePetUseCase.observe() — the same source FavoriteViewModel
 * reads from.
 */
data class DetailsUiState(
    val pet: Pet? = null,
    val isFavorite: Boolean = false,
    val notFound: Boolean = false
)

@HiltViewModel
class DetailsViewModel @Inject constructor(
    private val getPetByIdUseCase: GetPetByIdUseCase,
    private val favoritePetUseCase: FavoritePetUseCase
) : ViewModel() {

    private val _pet = MutableStateFlow<Pet?>(null)
    private val _notFound = MutableStateFlow(false)

    private val favoriteIds: StateFlow<Set<String>> = favoritePetUseCase.observe()
        .let { flow ->
            MutableStateFlow<Set<String>>(emptySet()).also { state ->
                viewModelScope.launch {
                    flow.collect { favorites -> state.value = favorites.map { it.id }.toSet() }
                }
            }
        }

    val uiState: StateFlow<DetailsUiState> = combine(_pet, favoriteIds, _notFound) { pet, favIds, notFound ->
        DetailsUiState(
            pet = pet,
            isFavorite = pet != null && favIds.contains(pet.id),
            notFound = notFound
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = DetailsUiState()
    )

    /** Call once when DetailsScreen launches, with the petId from the nav route arg. */
    fun loadPet(petId: String) {
        val pet = getPetByIdUseCase(petId)
        _pet.value = pet
        _notFound.value = pet == null
    }

    fun toggleFavorite() {
        val currentPet = _pet.value ?: return
        val currentlyFavorite = favoriteIds.value.contains(currentPet.id)
        viewModelScope.launch {
            favoritePetUseCase.toggle(currentPet.id, !currentlyFavorite)
        }
    }
}
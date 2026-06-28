package com.example.backhome.domain.usecase

import com.example.backhome.data.model.Pet
import com.example.backhome.data.repository.PetRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

/**
 * Observes favorited pets and toggles favorite status.
 *   favoritePetUseCase.observe()           -> Flow<List<Pet>>
 *   favoritePetUseCase.toggle(id, true)    -> suspend Unit
 */
class FavoritePetUseCase @Inject constructor(
    private val repository: PetRepository
) {
    fun observe(): Flow<List<Pet>> = repository.getFavoritePets()

    suspend fun toggle(petId: String, isFavorite: Boolean) {
        repository.toggleFavorite(petId, isFavorite)
    }
}
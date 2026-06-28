package com.example.backhome.domain.usecase


import com.example.backhome.data.model.Pet
import com.example.backhome.data.repository.PetRepository
import jakarta.inject.Inject

/**
 * Searches available pets by keyword (name/breed), optionally filtered by species.
 */
class SearchPetUseCase @Inject constructor(
    private val repository: PetRepository
) {
    suspend operator fun invoke(
        query: String,
        species: String? = null,   // e.g. "dogs", "cats" — null means search all species
        page: Int = 1,
        limit: Int = 20
    ): Result<List<Pet>> {
        return if (species != null) {
            repository.getAvailablePetsBySpecies(species = species, page = page, limit = limit)
                .map { pets -> pets.filterByQuery(query) }
        } else {
            repository.searchPets(query = query, page = page, limit = limit)
        }
    }

    private fun List<Pet>.filterByQuery(query: String): List<Pet> {
        if (query.isBlank()) return this
        return filter {
            it.name.contains(query, ignoreCase = true) ||
                    it.breed.contains(query, ignoreCase = true) ||
                    it.location.contains(query, ignoreCase = true)
        }
    }
}
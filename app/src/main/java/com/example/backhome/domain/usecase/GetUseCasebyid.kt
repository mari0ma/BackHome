package com.example.backhome.domain.usecase


import com.example.backhome.data.model.Pet
import com.example.backhome.data.repository.PetRepository
import javax.inject.Inject

/**
 * Looks up a single pet by id from whatever PetRepository has already
 * cached (from Home/Search calls). RescueGroupsApi has no single-animal
 * endpoint, so this is a synchronous in-memory lookup, not a network call.
 * Returns null if the pet isn't in the cache (e.g. deep link / process death
 * before Home/Search ever loaded).
 */
class GetPetByIdUseCase @Inject constructor(
    private val repository: PetRepository
) {
    operator fun invoke(petId: String): Pet? = repository.findCachedPetById(petId)
}
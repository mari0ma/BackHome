package com.example.backhome.data.repository

import com.example.backhome.data.dummy.DummyPets
import com.example.backhome.data.model.Pet
import com.example.backhome.data.remote.API.PetApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PetRepository @Inject constructor(
    private val api: PetApi
) {

    private val favoriteIds = MutableStateFlow<Set<String>>(emptySet())

    private var cachedPets = listOf<Pet>()


    suspend fun getAvailablePets(
        page: Int,
        limit: Int
    ): Result<List<Pet>> {

        return try {

            cachedPets = DummyPets.pets

            Result.success(
                DummyPets.pets
            )

        } catch (e: Exception) {

            Result.failure(e)

        }
    }


    suspend fun getAvailablePetsBySpecies(
        species: String,
        page: Int,
        limit: Int
    ): Result<List<Pet>> {

        return getAvailablePets(page, limit)
            .map { pets ->

                pets.filter {
                    it.species.equals(
                        species,
                        ignoreCase = true
                    )
                }

            }
    }


    suspend fun searchPets(
        query: String,
        page: Int,
        limit: Int
    ): Result<List<Pet>> {

        return getAvailablePets(page, limit)
            .map { pets ->

                if (query.isBlank()) {
                    pets
                } else {

                    pets.filter {

                        it.name.contains(
                            query,
                            ignoreCase = true
                        )
                                ||
                                it.breed.contains(
                                    query,
                                    ignoreCase = true
                                )

                    }

                }

            }
    }


    fun getFavoritePets(): Flow<List<Pet>> {

        return favoriteIds.map { ids ->

            cachedPets.filter {
                it.id in ids
            }

        }
    }


    suspend fun toggleFavorite(
        petId: String,
        isFavorite: Boolean
    ) {

        val set =
            favoriteIds.value.toMutableSet()


        if (isFavorite) {

            set.add(petId)

        } else {

            set.remove(petId)

        }


        favoriteIds.value = set
    }


    fun findCachedPetById(
        id: String
    ): Pet? {

        return cachedPets.find {
            it.id == id
        }

    }
}
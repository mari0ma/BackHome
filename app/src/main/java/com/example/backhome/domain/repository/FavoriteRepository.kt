package com.example.backhome.domain.repository

import com.example.backhome.data.model.Pet
import kotlinx.coroutines.flow.Flow

interface FavoriteRepository {
    suspend fun addPetToFavorites(userId: String, petId: String): Result<Unit>
    suspend fun removePetFromFavorites(userId: String, petId: String): Result<Unit>
    fun getFavoritePets(userId: String): Flow<Result<List<Pet>>>
    suspend fun getFavoritePetIds(userId: String): Result<Set<String>>
}
package com.example.backhome.data.local.database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

/**
 * Room DAO for locally cached pets (offline list + favorites cache).
 * Field names mirror the domain Pet model (data/model/Pet.kt), which itself
 * mirrors the RescueGroups v5 Animals schema.
 *
 * NOTE: this file only compiles once Room is added to build.gradle —
 * see README.md "Why you got Unresolved reference: OnConflictStrategy".
 */
@Dao
interface PetDao {

    @Query("SELECT * FROM pets")
    fun getAllPets(): Flow<List<PetEntity>>

    @Query("SELECT * FROM pets WHERE id = :petId LIMIT 1")
    suspend fun getPetById(petId: String): PetEntity?

    @Query("SELECT * FROM pets WHERE isFavorite = 1")
    fun getFavoritePets(): Flow<List<PetEntity>>

    @Query("SELECT * FROM pets WHERE species = :species")
    fun getPetsBySpecies(species: String): Flow<List<PetEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPet(pet: PetEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPets(pets: List<PetEntity>)

    @Query("UPDATE pets SET isFavorite = :isFavorite WHERE id = :petId")
    suspend fun setFavorite(petId: String, isFavorite: Boolean)

    @Delete
    suspend fun deletePet(pet: PetEntity)

    @Query("DELETE FROM pets")
    suspend fun clearAll()
}
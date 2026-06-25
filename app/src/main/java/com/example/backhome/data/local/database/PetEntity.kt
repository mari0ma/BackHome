package com.example.backhome.data.local.database

import kotlinx.serialization.descriptors.PrimitiveKind


import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Room entity for cached pets. Mirrors com.example.backhome.data.model.Pet
 * field-for-field so mapping between them (in PetRepository) is a straight copy.
 *
 * NOTE: this file only compiles once Room is added to build.gradle —
 * see README.md "Why you got Unresolved reference: OnConflictStrategy".
 */
@Entity(tableName = "pets")
data class PetEntity(
    @PrimaryKey
    val id: String,
    val name: String,
    val breed: String,
    val age: String,
    val ageGroup: String,
    val gender: String,
    val sizeGroup: String,
    val species: String,
    val location: String,
    val description: String,
    val imageUrl: String?,
    val status: String,
    val isAdoptionPending: Boolean = false,
    val isSpecialNeeds: Boolean = false,
    val webUrl: String? = null,
    val isFavorite: Boolean = false
)

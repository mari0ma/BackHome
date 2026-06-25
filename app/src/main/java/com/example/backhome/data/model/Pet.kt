package com.example.backhome.data.model

/**
 * Domain model used across ViewModel + UI layers.
 * Mapped from PetDto (RescueGroups v5 "animals" attributes) in PetRepository —
 * see data/remote/dto/PetDto.kt for the raw API shape, and the mapper in
 * PetRepository for the PetDto -> Pet conversion.
 *
 * Field choices below mirror the RescueGroups v5 Animals schema:
 * https://api.rescuegroups.org/v5/public/docs  (Schema reference -> Animals)
 */
data class Pet(
    val id: String,                      // animals.id from the API (string)
    val name: String,                    // attributes.name
    val breed: String,                   // attributes.breedString (falls back to breedPrimary)
    val age: String,                     // attributes.ageString (e.g. "2 years")
    val ageGroup: String,                // attributes.ageGroup ("Baby" | "Young Adult" | "Senior")
    val gender: String,                  // attributes.sex ("Male" | "Female")
    val sizeGroup: String,                // attributes.sizeGroup ("Small" | "Medium" | "Large" | "X-Large")
    val species: String,                 // resolved from relationships.species -> included
    val location: String,                // resolved from relationships.locations -> included (citystate)
    val description: String,             // attributes.descriptionText
    val imageUrl: String?,                // attributes.pictureThumbnailUrl
    val status: String,                   // resolved from relationships.statuses -> included (e.g. "Available")
    val isAdoptionPending: Boolean = false,
    val isSpecialNeeds: Boolean = false,
    val webUrl: String? = null            // attributes.url — link to the animal's page on RescueGroups
) {
    /** Convenience flag used by PetCard's badge — true unless adopted/pending. */
    val isAvailable: Boolean
        get() = status.equals("Available", ignoreCase = true) && !isAdoptionPending
}
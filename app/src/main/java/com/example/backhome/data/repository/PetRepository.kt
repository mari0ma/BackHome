package com.example.backhome.data.repository

import com.example.backhome.data.local.database.PetDao
import com.example.backhome.data.local.database.PetEntity
import com.example.backhome.data.model.Pet
import com.example.backhome.data.remote.dto.AnimalDataDto
import com.example.backhome.data.remote.dto.AnimalsResponseDto
import com.example.backhome.data.remote.dto.IncludedDto

/**
 * Repository — single source of truth for Pet data.
 * Combines RescueGroupsApi (remote) with PetDao (local cache).
 *
 * Inject your real RescueGroupsApi + PetDao here via constructor (e.g. Hilt).
 */
class PetRepository(
    private val petDao: PetDao
    // private val api: RescueGroupsApi  // uncomment once your Retrofit service is ready
) {

    /**
     * Maps the full API response (data + included) into a list of domain Pets.
     * Call this right after a successful RescueGroupsApi.getAnimals() / search() call.
     */
    fun mapResponseToPets(response: AnimalsResponseDto): List<Pet> {
        val includedByKey = response.included.associateBy { "${it.type}:${it.id}" }
        return response.data.map { animalData -> mapAnimalToPet(animalData, includedByKey) }
    }

    /**
     * Maps a single "animals" data object (+ resolved includes) to the domain Pet.
     */
    private fun mapAnimalToPet(
        animalData: AnimalDataDto,
        includedByKey: Map<String, IncludedDto>
    ): Pet {
        val attrs = animalData.attributes
        val rel   = animalData.relationships

        // Resolve relationships against `included` (species / statuses / locations)
        val species = rel?.species?.data
            ?.let { includedByKey["${it.type}:${it.id}"] }
            ?.attributes?.get("singular") as? String
            ?: "Unknown"

        val status = rel?.statuses?.data
            ?.firstOrNull()
            ?.let { includedByKey["${it.type}:${it.id}"] }
            ?.attributes?.get("name") as? String
            ?: "Available"

        val location = rel?.locations?.data
            ?.let { includedByKey["${it.type}:${it.id}"] }
            ?.attributes?.get("citystate") as? String
            ?: ""

        return Pet(
            id                = animalData.id,
            name              = attrs.name ?: "Unknown",
            breed             = attrs.breedString ?: attrs.breedPrimary ?: "Mixed Breed",
            age               = attrs.ageString ?: "",
            ageGroup          = attrs.ageGroup ?: "",
            gender            = attrs.sex ?: "",
            sizeGroup         = attrs.sizeGroup ?: "",
            species           = species,
            location          = location,
            description       = attrs.descriptionText ?: attrs.summary ?: "",
            imageUrl          = attrs.pictureThumbnailUrl,
            status            = status,
            isAdoptionPending = attrs.isAdoptionPending ?: false,
            isSpecialNeeds    = attrs.isSpecialNeeds ?: false,
            webUrl            = attrs.url
        )
    }

    // ── Local cache mappers ─────────────────────────────────────────────────

    fun Pet.toEntity(isFavorite: Boolean = false) = PetEntity(
        id                = id,
        name              = name,
        breed             = breed,
        age               = age,
        ageGroup          = ageGroup,
        gender            = gender,
        sizeGroup         = sizeGroup,
        species           = species,
        location          = location,
        description       = description,
        imageUrl          = imageUrl,
        status            = status,
        isAdoptionPending = isAdoptionPending,
        isSpecialNeeds    = isSpecialNeeds,
        webUrl            = webUrl,
        isFavorite        = isFavorite
    )

    fun PetEntity.toDomain() = Pet(
        id                = id,
        name              = name,
        breed             = breed,
        age               = age,
        ageGroup          = ageGroup,
        gender            = gender,
        sizeGroup         = sizeGroup,
        species           = species,
        location          = location,
        description       = description,
        imageUrl          = imageUrl,
        status            = status,
        isAdoptionPending = isAdoptionPending,
        isSpecialNeeds    = isSpecialNeeds,
        webUrl            = webUrl
    )

    // ── Example usage (replace with real Flow-returning functions) ─────────

    suspend fun cachePets(pets: List<Pet>) {
        petDao.insertPets(pets.map { it.toEntity() })
    }

    suspend fun toggleFavorite(petId: String, isFavorite: Boolean) {
        petDao.setFavorite(petId, isFavorite)
    }
}
package com.example.backhome.data.remote.dto



import com.google.gson.annotations.SerializedName


data class AnimalsResponseDto(
    val meta: MetaDto?,
    val data: List<AnimalDataDto> = emptyList(),
    val included: List<IncludedDto> = emptyList()
)

data class MetaDto(
    val count: Int = 0,
    val countReturned: Int = 0,
    val pageReturned: Int = 0,
    val limit: Int = 0,
    val pages: Int = 0,
    val transactionId: String? = null
)

/**
 * A single "animals" object inside `data`.
 * type = "animals", id = animal id, attributes = PetDto fields below.
 */
data class AnimalDataDto(
    val type: String,
    val id: String,
    val attributes: PetDto,
    val relationships: RelationshipsDto? = null
)

/**
 * The `attributes` object for an animal — field names match the
 * RescueGroups v5 Animals schema exactly (see API docs "Schema reference").
 */
data class PetDto(
    val name: String? = null,

    @SerializedName("breedPrimary")
    val breedPrimary: String? = null,

    @SerializedName("breedSecondary")
    val breedSecondary: String? = null,

    @SerializedName("breedString")
    val breedString: String? = null,

    @SerializedName("isBreedMixed")
    val isBreedMixed: Boolean? = null,

    @SerializedName("sex")
    val sex: String? = null,             // "Male" | "Female"

    @SerializedName("ageGroup")
    val ageGroup: String? = null,        // "Baby" | "Young Adult" | "Senior"

    @SerializedName("ageString")
    val ageString: String? = null,       // human-readable age, e.g. "2 years 3 months"

    @SerializedName("sizeGroup")
    val sizeGroup: String? = null,       // "Small" | "Medium" | "Large" | "X-Large"

    @SerializedName("descriptionText")
    val descriptionText: String? = null, // plain-text description (no HTML)

    @SerializedName("descriptionHtml")
    val descriptionHtml: String? = null,

    @SerializedName("summary")
    val summary: String? = null,

    @SerializedName("pictureThumbnailUrl")
    val pictureThumbnailUrl: String? = null,

    @SerializedName("pictureCount")
    val pictureCount: Int? = null,

    @SerializedName("isAdoptionPending")
    val isAdoptionPending: Boolean? = null,

    @SerializedName("isSpecialNeeds")
    val isSpecialNeeds: Boolean? = null,

    @SerializedName("isKidsOk")
    val isKidsOk: Boolean? = null,

    @SerializedName("isDogsOk")
    val isDogsOk: Boolean? = null,

    @SerializedName("isCatsOk")
    val isCatsOk: Boolean? = null,

    @SerializedName("availableDate")
    val availableDate: String? = null,

    @SerializedName("adoptedDate")
    val adoptedDate: String? = null,

    @SerializedName("url")
    val url: String? = null              // webpage link for this animal
)

/**
 * Relationships block — points to related entities (species, breeds, statuses,
 * pictures, locations, orgs) by type + id. Resolve these against `included`.
 */
data class RelationshipsDto(
    val species: RelationshipDataDto? = null,
    val statuses: RelationshipDataListDto? = null,
    val breeds: RelationshipDataListDto? = null,
    val pictures: RelationshipDataListDto? = null,
    val locations: RelationshipDataDto? = null,
    val orgs: RelationshipDataDto? = null
)

data class RelationshipDataDto(
    val data: RefDto? = null
)

data class RelationshipDataListDto(
    val data: List<RefDto> = emptyList()
)

data class RefDto(
    val type: String,
    val id: String
)

/**
 * A single object inside the top-level `included` array — could be a
 * species, status, breed, picture, location, or org, depending on `type`.
 * Only the fields you requested via `fields[]`/`include[]` will be populated.
 */
data class IncludedDto(
    val type: String,
    val id: String,
    val attributes: Map<String, Any?> = emptyMap()
)
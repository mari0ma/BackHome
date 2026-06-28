package com.example.backhome.data.model


data class Pet(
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
    val imageRes:Int,
    val status: String,
    val isAdoptionPending: Boolean = false,
    val isSpecialNeeds: Boolean = false,
    val webUrl: String? = null
) {

    val isAvailable: Boolean
        get() = status.equals("Available", ignoreCase = true) && !isAdoptionPending
}
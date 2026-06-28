package com.example.backhome.data.remote.dto
data class AnimalDto(
    val name: String?,
    val image_link: String?,
    val type: String?,
    val min_height: Int?,
    val max_height: Int?,
    val min_weight: Int?,
    val max_weight: Int?,
    val life_expectancy: String?,
    val shedding: Int?,
    val barking: Int?
)
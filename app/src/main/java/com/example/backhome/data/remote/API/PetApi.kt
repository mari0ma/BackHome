package com.example.backhome.data.remote.API



import com.example.backhome.data.remote.dto.AnimalDto
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Query

interface PetApi {
    @GET("v1/dogs")
    suspend fun getDogs(
        @Header("X-Api-Key") apiKey: String,
        @Query("name") name: String? = null,
        @Query("energy") energy: Int? = null // Example: searching by energy
    ): List<AnimalDto>
}
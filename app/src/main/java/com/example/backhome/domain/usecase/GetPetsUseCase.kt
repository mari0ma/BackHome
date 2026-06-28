package com.example.backhome.domain.usecase

import com.example.backhome.data.model.Pet
import com.example.backhome.data.repository.PetRepository
import javax.inject.Inject


class GetPetsUseCase @Inject constructor(
    private val repository: PetRepository
) {

    suspend operator fun invoke(
        page: Int = 1,
        limit: Int = 20
    ): Result<List<Pet>> {

        return repository.getAvailablePets(
            page = page,
            limit = limit
        )
    }
}
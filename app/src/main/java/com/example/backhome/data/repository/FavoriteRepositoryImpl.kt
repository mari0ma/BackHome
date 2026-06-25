package com.example.backhome.data.repository

import com.example.backhome.data.model.Pet
import com.example.backhome.data.model.samplePets
import com.example.backhome.domain.repository.FavoriteRepository
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.tasks.await

class FavoriteRepositoryImpl(private val firestore: FirebaseFirestore) : FavoriteRepository {

    override suspend fun addPetToFavorites(userId: String, petId: String): Result<Unit> {
        return try {
            firestore.collection("users")
                .document(userId)
                .collection("favorites")
                .document(petId)
                .set(mapOf("id" to petId))
                .await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun removePetFromFavorites(userId: String, petId: String): Result<Unit> {
        return try {
            firestore.collection("users")
                .document(userId)
                .collection("favorites")
                .document(petId)
                .delete()
                .await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override fun getFavoritePets(userId: String): Flow<Result<List<Pet>>> = callbackFlow {
        val listener = firestore.collection("users")
            .document(userId)
            .collection("favorites")
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    trySend(Result.failure(error))
                    return@addSnapshotListener
                }
                if (snapshot != null) {
                    // بنجيب الـ IDs اللي موجودة في الفايربيز
                    val favIds = snapshot.documents.map { it.id }.toSet()
                    // بنعمل فلتر على الـ samplePets عشان نرجع الكائنات الكاملة اللي ليها نفس الـ ID
                    val pets = samplePets.filter { favIds.contains(it.id) }
                    trySend(Result.success(pets))
                }
            }
        awaitClose { listener.remove() }
    }.flowOn(Dispatchers.IO)

    override suspend fun getFavoritePetIds(userId: String): Result<Set<String>> {
        return try {
            val snapshot = firestore.collection("users")
                .document(userId)
                .collection("favorites")
                .get()
                .await()
            val ids = snapshot.documents.map { it.id }.toSet()
            Result.success(ids)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}

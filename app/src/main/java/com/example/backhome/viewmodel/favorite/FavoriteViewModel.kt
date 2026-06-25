package com.example.backhome.viewmodel.favorite

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.backhome.data.model.Pet
import com.example.backhome.domain.repository.FavoriteRepository
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class FavoriteViewModel(
    private val repository: FavoriteRepository,
    private val firebaseAuth: FirebaseAuth
) : ViewModel() {

    private val _favoritePets = MutableStateFlow<List<Pet>>(emptyList())
    val favoritePets = _favoritePets.asStateFlow()

    private val _favoriteIds = MutableStateFlow<Set<String>>(emptySet())
    val favoriteIds = _favoriteIds.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage = _errorMessage.asStateFlow()

    private val currentUserId: String?
        get() = firebaseAuth.currentUser?.uid

    init {
        loadFavorites()
    }

    fun loadFavorites() {
        val userId = currentUserId ?: run {
            _errorMessage.value = "User not logged in"
            return
        }

        // 1️⃣ جلب الـ IDs في كورتين منفصل تماماً
        viewModelScope.launch {
            _isLoading.value = true
            repository.getFavoritePetIds(userId).onSuccess { ids ->
                _favoriteIds.value = ids
            }
        }

        // 2️⃣ الاستماع للـ Pets في كورتين منفصل عشان الـ UI ما تهنجش
        viewModelScope.launch {
            repository.getFavoritePets(userId).collect { result ->
                _isLoading.value = false
                result.onSuccess { pets ->
                    _favoritePets.value = pets
                }.onFailure { exception ->
                    _errorMessage.value = exception.localizedMessage
                }
            }
        }
    }

    fun toggleFavorite(pet: Pet) {
        val userId = currentUserId ?: return
        val petId = pet.id
        val isFav = _favoriteIds.value.contains(petId)

        viewModelScope.launch {
            if (isFav) {
                repository.removePetFromFavorites(userId, petId).onSuccess {
                    _favoriteIds.value = _favoriteIds.value - petId
                }
            } else {
                repository.addPetToFavorites(userId, petId).onSuccess {
                    _favoriteIds.value = _favoriteIds.value + petId
                }
            }
        }
    }
}
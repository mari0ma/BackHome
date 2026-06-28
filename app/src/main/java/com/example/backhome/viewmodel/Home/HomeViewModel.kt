package com.example.backhome.viewmodel.Home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.backhome.data.model.Pet
import com.example.backhome.domain.usecase.GetPetsUseCase
import com.example.backhome.domain.usecase.FavoritePetUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject


data class HomeUiState(
    val pets: List<Pet> = emptyList(),
    val isLoading:Boolean = false,
    val errorMessage:String? = null,
    val favorites:Set<String> = emptySet()
)


@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getPetsUseCase: GetPetsUseCase,
    private val favoritePetUseCase: FavoritePetUseCase

): ViewModel(){


    private val _uiState =
        MutableStateFlow(HomeUiState())


    val uiState =
        _uiState.asStateFlow()



    init {
        loadPets()

        observeFavorites()
    }



    fun loadPets(){

        viewModelScope.launch {

            _uiState.value =
                _uiState.value.copy(
                    isLoading = true
                )


            getPetsUseCase()
                .onSuccess {

                    _uiState.value =
                        _uiState.value.copy(
                            pets = it,
                            isLoading = false
                        )

                }

        }

    }



    private fun observeFavorites(){

        viewModelScope.launch {

            favoritePetUseCase.observe()
                .collect{ list ->


                    _uiState.value =
                        _uiState.value.copy(

                            favorites =
                                list.map {
                                    it.id
                                }.toSet()

                        )


                }

        }


    }



    fun toggleFavorite(pet:Pet){

        viewModelScope.launch {


            val newValue =
                pet.id !in _uiState.value.favorites



            favoritePetUseCase.toggle(
                pet.id,
                newValue
            )


        }

    }

}
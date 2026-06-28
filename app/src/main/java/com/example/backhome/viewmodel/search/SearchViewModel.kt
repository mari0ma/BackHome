package com.example.backhome.viewmodel.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.backhome.data.model.Pet
import com.example.backhome.domain.usecase.SearchPetUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class SearchUiState(
    val query: String = "",
    val selectedFilter: String = "All",   // "All" | "Dog" | "Cat" | "Bird"
    val results: List<Pet> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

@HiltViewModel
class SearchViewModel @Inject constructor(
    private val searchPetUseCase: SearchPetUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(SearchUiState())
    val uiState: StateFlow<SearchUiState> = _uiState.asStateFlow()

    private var searchJob: Job? = null

    fun onQueryChange(newQuery: String) {
        _uiState.value = _uiState.value.copy(query = newQuery)
        debouncedSearch()
    }

    fun onFilterChange(newFilter: String) {
        _uiState.value = _uiState.value.copy(selectedFilter = newFilter)
        search()
    }

    /** Waits briefly after typing stops before firing the network call. */
    private fun debouncedSearch() {
        searchJob?.cancel()
        searchJob = viewModelScope.launch {
            delay(400)
            search()
        }
    }

    private fun search() {
        viewModelScope.launch {
            val state = _uiState.value
            _uiState.value = state.copy(isLoading = true, errorMessage = null)

            val speciesFilter = when (state.selectedFilter) {
                "Dog"  -> "dogs"
                "Cat"  -> "cats"
                "Bird" -> "birds"
                else   -> null   // "All"
            }

            searchPetUseCase(query = state.query, species = speciesFilter)
                .onSuccess { results ->
                    _uiState.value = _uiState.value.copy(results = results, isLoading = false)
                }
                .onFailure { error ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        errorMessage = error.message ?: "Something went wrong"
                    )
                }
        }
    }
}
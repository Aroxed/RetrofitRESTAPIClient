package ua.kpi.spscs.retrofitrestapiclient.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import ua.kpi.spscs.retrofitrestapiclient.data.repository.PhotoRepository

class PhotoListViewModel(
    private val repository: PhotoRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow(PhotoListUiState(isLoading = true))
    val uiState: StateFlow<PhotoListUiState> = _uiState.asStateFlow()

    init {
        loadPhotos()
    }

    fun refresh() {
        loadPhotos()
    }

    private fun loadPhotos() {
        viewModelScope.launch {
            val hasItems = _uiState.value.items.isNotEmpty()
            _uiState.update {
                it.copy(
                    isLoading = !hasItems,
                    isRefreshing = hasItems,
                    errorMessage = null,
                )
            }

            repository.getPhotos()
                .onSuccess { photos ->
                    _uiState.value = PhotoListUiState(items = photos)
                }
                .onFailure { throwable ->
                    _uiState.update { currentState ->
                        currentState.copy(
                            isLoading = false,
                            isRefreshing = false,
                            errorMessage = throwable.message?.takeIf(String::isNotBlank)
                                ?: "Something went wrong while loading photos.",
                        )
                    }
                }
        }
    }
}

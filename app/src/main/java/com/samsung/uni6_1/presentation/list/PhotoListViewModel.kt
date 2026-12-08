package com.samsung.uni6_1.presentation.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.samsung.uni6_1.domain.model.Photo
import com.samsung.uni6_1.domain.usecase.GetPhotosUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface PhotoListUiState {
    object Loading : PhotoListUiState
    data class Success(val photos: List<Photo>) : PhotoListUiState
    data class Error(val message: String) : PhotoListUiState
}

class PhotoListViewModel(
    private val getPhotosUseCase: GetPhotosUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<PhotoListUiState>(PhotoListUiState.Loading)
    val uiState: StateFlow<PhotoListUiState> = _uiState.asStateFlow()

    init {
        loadPhotos()
    }

    fun loadPhotos() {
        _uiState.value = PhotoListUiState.Loading
        viewModelScope.launch {
            getPhotosUseCase().fold(
                onSuccess = { photos ->
                    _uiState.value = PhotoListUiState.Success(photos)
                },
                onFailure = { error ->
                    _uiState.value = PhotoListUiState.Error(error.localizedMessage ?: "Unknown error")
                }
            )
        }
    }
}

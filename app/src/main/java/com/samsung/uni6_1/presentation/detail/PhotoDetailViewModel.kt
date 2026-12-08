package com.samsung.uni6_1.presentation.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.samsung.uni6_1.domain.usecase.DownloadPhotoUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface DownloadUiState {
    object Idle : DownloadUiState
    object Downloading : DownloadUiState
    object Success : DownloadUiState
    data class Error(val message: String) : DownloadUiState
}

class PhotoDetailViewModel(
    private val downloadPhotoUseCase: DownloadPhotoUseCase
) : ViewModel() {

    private val _downloadState = MutableStateFlow<DownloadUiState>(DownloadUiState.Idle)
    val downloadState: StateFlow<DownloadUiState> = _downloadState.asStateFlow()

    fun downloadPhoto(photoUrl: String, targetUriString: String) {
        _downloadState.value = DownloadUiState.Downloading
        viewModelScope.launch {
            downloadPhotoUseCase(photoUrl, targetUriString).fold(
                onSuccess = {
                    _downloadState.value = DownloadUiState.Success
                },
                onFailure = { error ->
                    _downloadState.value = DownloadUiState.Error(error.localizedMessage ?: "Unknown error")
                }
            )
        }
    }

    fun resetDownloadState() {
        _downloadState.value = DownloadUiState.Idle
    }
}

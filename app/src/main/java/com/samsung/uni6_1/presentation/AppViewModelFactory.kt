package com.samsung.uni6_1.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.samsung.uni6_1.domain.repository.PhotoRepository
import com.samsung.uni6_1.domain.usecase.DownloadPhotoUseCase
import com.samsung.uni6_1.domain.usecase.GetPhotosUseCase
import com.samsung.uni6_1.presentation.detail.PhotoDetailViewModel
import com.samsung.uni6_1.presentation.list.PhotoListViewModel

class AppViewModelFactory(
    private val photoRepository: PhotoRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when {
            modelClass.isAssignableFrom(PhotoListViewModel::class.java) -> {
                PhotoListViewModel(GetPhotosUseCase(photoRepository)) as T
            }
            modelClass.isAssignableFrom(PhotoDetailViewModel::class.java) -> {
                PhotoDetailViewModel(DownloadPhotoUseCase(photoRepository)) as T
            }
            else -> throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}

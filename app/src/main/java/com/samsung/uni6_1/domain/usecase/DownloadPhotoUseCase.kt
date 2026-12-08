package com.samsung.uni6_1.domain.usecase

import com.samsung.uni6_1.domain.repository.PhotoRepository

class DownloadPhotoUseCase(private val repository: PhotoRepository) {
    suspend operator fun invoke(photoUrl: String, targetUriString: String): Result<Unit> {
        return repository.downloadPhotoToUri(photoUrl, targetUriString)
    }
}

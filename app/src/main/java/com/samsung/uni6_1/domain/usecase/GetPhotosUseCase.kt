package com.samsung.uni6_1.domain.usecase

import com.samsung.uni6_1.domain.repository.PhotoRepository
import com.samsung.uni6_1.domain.model.Photo

class GetPhotosUseCase(private val repository: PhotoRepository) {
    suspend operator fun invoke(): Result<List<Photo>> {
        return repository.getPhotos()
    }
}

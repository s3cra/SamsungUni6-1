package com.samsung.uni6_1.domain.repository

import com.samsung.uni6_1.domain.model.Photo

interface PhotoRepository {
    suspend fun getPhotos(): Result<List<Photo>>
    suspend fun downloadPhotoToUri(photoUrl: String, targetUriString: String): Result<Unit>
}

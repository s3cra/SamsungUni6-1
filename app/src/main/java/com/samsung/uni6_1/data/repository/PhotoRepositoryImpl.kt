package com.samsung.uni6_1.data.repository

import android.content.Context
import android.net.Uri
import com.samsung.uni6_1.data.remote.PicsumApi
import com.samsung.uni6_1.data.remote.dto.toDomain
import com.samsung.uni6_1.domain.model.Photo
import com.samsung.uni6_1.domain.repository.PhotoRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.InputStream
import java.io.OutputStream

class PhotoRepositoryImpl(
    private val api: PicsumApi,
    private val context: Context
) : PhotoRepository {
    override suspend fun getPhotos(): Result<List<Photo>> {
        return try {
            val photos = api.getPhotos().map { it.toDomain() }
            Result.success(photos)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun downloadPhotoToUri(photoUrl: String, targetUriString: String): Result<Unit> {
        return withContext(Dispatchers.IO) {
            try {
                val uri = Uri.parse(targetUriString)
                val response = api.downloadPhoto(photoUrl)

                val inputStream: InputStream = response.byteStream()
                val outputStream: OutputStream? = context.contentResolver.openOutputStream(uri)

                if (outputStream == null) {
                    return@withContext Result.failure(Exception("Cannot open output stream"))
                }

                inputStream.use { input ->
                    outputStream.use { output ->
                        input.copyTo(output)
                    }
                }

                Result.success(Unit)
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }
}

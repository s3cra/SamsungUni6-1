package com.samsung.uni6_1.data.remote

import com.samsung.uni6_1.data.remote.dto.PhotoDto
import okhttp3.ResponseBody
import retrofit2.http.GET
import retrofit2.http.Streaming
import retrofit2.http.Url

interface PicsumApi {
    @GET("v2/list")
    suspend fun getPhotos(): List<PhotoDto>

    @Streaming
    @GET
    suspend fun downloadPhoto(@Url url: String): ResponseBody
}

package com.samsung.uni6_1.data.remote.dto

import com.google.gson.annotations.SerializedName
import com.samsung.uni6_1.domain.model.Photo

data class PhotoDto(
    val id: String,
    val author: String,
    val width: Int,
    val height: Int,
    val url: String,
    @SerializedName("download_url") val downloadUrl: String
)

fun PhotoDto.toDomain(): Photo = Photo(
    id = id,
    author = author,
    width = width,
    height = height,
    url = url,
    downloadUrl = downloadUrl
)

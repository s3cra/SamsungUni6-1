package com.samsung.uni6_1.di

import android.content.Context
import com.samsung.uni6_1.data.remote.PicsumApi
import com.samsung.uni6_1.data.repository.PhotoRepositoryImpl
import com.samsung.uni6_1.domain.repository.PhotoRepository
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class AppContainer(private val context: Context) {
    private val retrofit = Retrofit.Builder()
        .baseUrl("https://picsum.photos/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    private val picsumApi: PicsumApi = retrofit.create(PicsumApi::class.java)

    val photoRepository: PhotoRepository by lazy {
        PhotoRepositoryImpl(picsumApi, context)
    }
}

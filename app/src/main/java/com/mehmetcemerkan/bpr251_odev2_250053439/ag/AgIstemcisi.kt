package com.mehmetcemerkan.bpr251_odev2_250053439.ag

import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory

object AgIstemcisi {

    private const val BASE_URL = "https://openlibrary.org/"

    private val json = Json {
        ignoreUnknownKeys = true
    }

    val servis: OpenLibraryServisi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
            .build()
            .create(OpenLibraryServisi::class.java)
    }
}

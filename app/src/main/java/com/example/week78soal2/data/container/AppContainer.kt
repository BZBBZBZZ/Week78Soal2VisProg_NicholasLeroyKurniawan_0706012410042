package com.example.week78soal2.data.container

import com.example.week78soal2.data.repository.MusicRepository
import com.example.week78soal2.data.service.MusicService
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object AppContainer {
    private const val BASE_URL = "https://www.theaudiodb.com/api/v1/json/123/"

    private val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    private val musicService: MusicService by lazy {
        retrofit.create(MusicService::class.java)
    }

    val musicRepository: MusicRepository by lazy {
        MusicRepository(musicService)
    }
}


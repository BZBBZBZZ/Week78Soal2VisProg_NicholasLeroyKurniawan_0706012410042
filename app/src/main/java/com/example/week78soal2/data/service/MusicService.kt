package com.example.week78soal2.data.service

import com.example.week78soal2.data.dto.AlbumDetail
import com.example.week78soal2.data.dto.ResponseAlbum
import com.example.week78soal2.data.dto.ResponseArtist
import com.example.week78soal2.data.dto.ResponseTrack
import retrofit2.http.GET
import retrofit2.http.Query

interface MusicService {
    @GET("search.php")
    suspend fun searchArtist(
        @Query("s") artistName: String
    ): ResponseArtist

    @GET("searchalbum.php")
    suspend fun searchAlbums(
        @Query("s") artistName: String
    ): ResponseAlbum

    @GET("album.php")
    suspend fun getAlbumDetail(
        @Query("m") albumId: String
    ): AlbumDetail

    @GET("track.php")
    suspend fun getAlbumTracks(
        @Query("m") albumId: String
    ): ResponseTrack
}


package com.example.week78soal2.data.repository

import android.util.Log
import com.example.week78soal2.data.service.MusicService
import com.example.week78soal2.ui.model.AlbumDetailModel
import com.example.week78soal2.ui.model.AlbumModel
import com.example.week78soal2.ui.model.ArtistModel
import com.example.week78soal2.ui.model.TrackModel

class MusicRepository(private val musicService: MusicService) {

    suspend fun getArtist(artistName: String): ArtistModel? {
        return try {
            Log.d("MusicRepository", "Fetching artist: $artistName")
            val response = musicService.searchArtist(artistName)
            Log.d("MusicRepository", "Response: $response")
            val artist = response.artists?.firstOrNull()

            if (artist != null) {
                ArtistModel(
                    idArtist = artist.idArtist,
                    name = artist.strArtist,
                    genre = artist.strGenre ?: "Unknown",
                    biography = artist.strBiographyEN ?: "",
                    imageUrl = artist.strArtistThumb ?: ""
                )
            } else {
                Log.e("MusicRepository", "No artist found")
                null
            }
        } catch (e: Exception) {
            Log.e("MusicRepository", "Error fetching artist", e)
            throw e
        }
    }

    suspend fun getAlbums(artistName: String): List<AlbumModel> {
        return try {
            Log.d("MusicRepository", "Fetching albums for: $artistName")
            val response = musicService.searchAlbums(artistName)
            val albums = response.album ?: emptyList()
            Log.d("MusicRepository", "Found ${albums.size} albums")

            albums.map { album ->
                AlbumModel(
                    idAlbum = album.idAlbum,
                    name = album.strAlbum,
                    year = album.intYearReleased,
                    genre = (album.strGenre as? String) ?: "Unknown",
                    imageUrl = album.strAlbumThumb ?: ""
                )
            }
        } catch (e: Exception) {
            Log.e("MusicRepository", "Error fetching albums", e)
            emptyList()
        }
    }

    suspend fun getAlbumDetail(albumId: String): AlbumDetailModel? {
        return try {
            Log.d("MusicRepository", "Fetching album detail for: $albumId")
            val response = musicService.getAlbumDetail(albumId)
            val album = response.album?.firstOrNull()

            if (album != null) {
                val description = (album.strDescriptionEN as? String)
                    ?: (album.strDescription as? String)
                    ?: (album.strDescriptionFR as? String)
                    ?: (album.strReview as? String)
                    ?: "No description available"

                Log.d("MusicRepository", "Album description: $description")

                AlbumDetailModel(
                    idAlbum = album.idAlbum,
                    name = album.strAlbum,
                    year = album.intYearReleased,
                    genre = (album.strGenre as? String) ?: "Unknown",
                    description = description,
                    imageUrl = album.strAlbumThumb ?: ""
                )
            } else {
                Log.e("MusicRepository", "No album detail found")
                null
            }
        } catch (e: Exception) {
            Log.e("MusicRepository", "Error fetching album detail", e)
            throw e
        }
    }

    suspend fun getAlbumTracks(albumId: String): List<TrackModel> {
        return try {
            Log.d("MusicRepository", "Fetching tracks for album: $albumId")
            val response = musicService.getAlbumTracks(albumId)
            val tracks = response.track ?: emptyList()
            Log.d("MusicRepository", "Found ${tracks.size} tracks")

            tracks.map { track ->
                val durationMs = track.intDuration?.toLongOrNull() ?: 0L
                val minutes = (durationMs / 1000) / 60
                val seconds = (durationMs / 1000) % 60
                val formattedDuration = String.format(java.util.Locale.US, "%d:%02d", minutes, seconds)

                TrackModel(
                    trackNumber = track.intTrackNumber ?: "0",
                    trackName = track.strTrack ?: "Unknown",
                    duration = formattedDuration
                )
            }
        } catch (e: Exception) {
            Log.e("MusicRepository", "Error fetching tracks", e)
            emptyList()
        }
    }
}

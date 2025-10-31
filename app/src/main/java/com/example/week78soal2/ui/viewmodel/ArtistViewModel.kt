package com.example.week78soal2.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.week78soal2.data.container.AppContainer
import com.example.week78soal2.ui.model.AlbumModel
import com.example.week78soal2.ui.model.ArtistModel
import kotlinx.coroutines.launch

sealed class ArtistUiState {
    object Loading : ArtistUiState()
    data class Success(val artist: ArtistModel, val albums: List<AlbumModel>) : ArtistUiState()
    data class Error(val message: String) : ArtistUiState()
}

class ArtistViewModel : ViewModel() {
    var uiState: ArtistUiState by mutableStateOf(ArtistUiState.Loading)
        private set

    init {
        loadArtistData("yoasobi")
    }

    fun loadArtistData(artistName: String) {
        viewModelScope.launch {
            uiState = ArtistUiState.Loading
            try {
                val artist = AppContainer.musicRepository.getArtist(artistName)
                if (artist != null) {
                    val albums = AppContainer.musicRepository.getAlbums(artistName)
                    uiState = ArtistUiState.Success(artist, albums)
                } else {
                    uiState = ArtistUiState.Error("Artis tidak ditemukan")
                }
            } catch (e: Exception) {
                e.printStackTrace()
                uiState = ArtistUiState.Error("Error: ${e.message ?: "Tidak ada koneksi internet"}")
            }
        }
    }
}


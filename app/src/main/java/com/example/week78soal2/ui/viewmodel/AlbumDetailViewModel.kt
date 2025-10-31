package com.example.week78soal2.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.week78soal2.data.container.AppContainer
import com.example.week78soal2.ui.model.AlbumDetailModel
import com.example.week78soal2.ui.model.TrackModel
import kotlinx.coroutines.launch

sealed class AlbumDetailUiState {
    object Loading : AlbumDetailUiState()
    data class Success(val album: AlbumDetailModel, val tracks: List<TrackModel>) : AlbumDetailUiState()
    data class Error(val message: String) : AlbumDetailUiState()
}

class AlbumDetailViewModel : ViewModel() {
    var uiState: AlbumDetailUiState by mutableStateOf(AlbumDetailUiState.Loading)
        private set

    fun loadAlbumDetail(albumId: String) {
        uiState = AlbumDetailUiState.Loading
        viewModelScope.launch {
            try {
                val album = AppContainer.musicRepository.getAlbumDetail(albumId)
                if (album != null) {
                    val tracks = AppContainer.musicRepository.getAlbumTracks(albumId)
                    uiState = AlbumDetailUiState.Success(album, tracks)
                } else {
                    uiState = AlbumDetailUiState.Error("Album tidak ditemukan")
                }
            } catch (e: Exception) {
                e.printStackTrace()
                uiState = AlbumDetailUiState.Error("Error: ${e.message ?: "Tidak ada koneksi internet"}")
            }
        }
    }
}

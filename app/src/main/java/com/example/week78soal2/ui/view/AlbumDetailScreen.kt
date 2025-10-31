package com.example.week78soal2.ui.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.week78soal2.ui.model.AlbumDetailModel
import com.example.week78soal2.ui.model.TrackModel
import com.example.week78soal2.ui.viewmodel.AlbumDetailUiState
import com.example.week78soal2.ui.viewmodel.AlbumDetailViewModel

@Composable
fun AlbumDetailScreen(
    albumId: String,
    modifier: Modifier = Modifier,
    viewModel: AlbumDetailViewModel = viewModel(),
    onTitleUpdate: (String) -> Unit = {}
) {
    LaunchedEffect(albumId) {
        viewModel.loadAlbumDetail(albumId)
    }

    when (val state = viewModel.uiState) {
        is AlbumDetailUiState.Loading -> {
            LoadingView(modifier = modifier.background(Color(0xFF1D2021)))
        }
        is AlbumDetailUiState.Success -> {
            LaunchedEffect(state.album.name) {
                onTitleUpdate(state.album.name)
            }
            AlbumDetailScreenContent(
                album = state.album,
                tracks = state.tracks,
                modifier = modifier
            )
        }
        is AlbumDetailUiState.Error -> {
            ErrorView(
                message = state.message,
                modifier = modifier.background(Color(0xFF1D2021))
            )
        }
    }
}

@Composable
fun AlbumDetailScreenContent(
    album: AlbumDetailModel,
    tracks: List<TrackModel>,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFF282828)),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            AlbumDetailCard(album = album)
        }

        item {
            Text(
                text = "Tracks",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFFEBDBB2)
            )
        }

        items(tracks) { track ->
            TrackItem(track = track)
            HorizontalDivider(
                color = Color(0xFF3C3836),
                thickness = 1.dp,
                modifier = Modifier.padding(vertical = 8.dp)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AlbumDetailScreenContentPreview() {
    val sampleAlbum = AlbumDetailModel(
        idAlbum = "1",
        name = "ME",
        year = "2023",
        genre = "K-Pop",
        description = "This is the debut solo album from Jisoo of BLACKPINK. The album showcases her unique vocal style and artistic vision.",
        imageUrl = ""
    )
    val sampleTracks = listOf(
        TrackModel("1", "FLOWER", "3:37"),
        TrackModel("2", "All Eyes On Me", "3:45"),
        TrackModel("3", "FLOWER (Inst.)", "3:37")
    )
    AlbumDetailScreenContent(
        album = sampleAlbum,
        tracks = sampleTracks
    )
}


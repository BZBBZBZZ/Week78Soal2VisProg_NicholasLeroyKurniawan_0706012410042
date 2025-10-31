package com.example.week78soal2.ui.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.week78soal2.ui.model.AlbumModel
import com.example.week78soal2.ui.model.ArtistModel
import com.example.week78soal2.ui.viewmodel.ArtistUiState
import com.example.week78soal2.ui.viewmodel.ArtistViewModel

@Composable
fun ArtistScreen(
    onAlbumClick: (String) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: ArtistViewModel = viewModel()
) {
    when (val state = viewModel.uiState) {
        is ArtistUiState.Loading -> {
            LoadingView(modifier = modifier.background(Color(0xFF1D2021)))
        }

        is ArtistUiState.Success -> {
            ArtistScreenContent(
                artist = state.artist,
                albums = state.albums,
                onAlbumClick = onAlbumClick,
                modifier = modifier
            )
        }

        is ArtistUiState.Error -> {
            ErrorView(
                message = state.message,
                modifier = modifier.background(Color(0xFF1D2021))
            )
        }
    }
}

@Composable
fun ArtistScreenContent(
    artist: ArtistModel,
    albums: List<AlbumModel>,
    onAlbumClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFF282828))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp)
                .padding(vertical = 16.dp)
                .background(Color(0xFF1C2021)),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = artist.name,
                color = Color(0xFFA89984),
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )

        }

        Spacer(modifier = Modifier.height(10.dp))

        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            ArtistHeader(
                artistName = artist.name,
                genre = artist.genre,
                imageUrl = artist.imageUrl,
                modifier = Modifier.padding(horizontal = 16.dp)
            )

            AlbumGrid(
                albums = albums,
                onAlbumClick = onAlbumClick
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ArtistScreenContentPreview() {
    val sampleArtist = ArtistModel(
        idArtist = "1",
        name = "Jisoo",
        genre = "K-Pop",
        biography = "Jisoo is a South Korean singer and actress...",
        imageUrl = ""
    )
    val sampleAlbums = listOf(
        AlbumModel("1", "ME", "2023", "K-Pop", ""),
        AlbumModel("2", "FLOWER", "2023", "K-Pop", "")
    )
    ArtistScreenContent(
        artist = sampleArtist,
        albums = sampleAlbums,
        onAlbumClick = {}
    )
}


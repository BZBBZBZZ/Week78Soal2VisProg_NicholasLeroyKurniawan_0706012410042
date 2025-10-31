package com.example.week78soal2.ui.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.week78soal2.ui.model.AlbumModel

@Composable
fun AlbumGrid(
    albums: List<AlbumModel>,
    onAlbumClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxSize()) {
        Text(
            text = "Albums",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFFA89984),
            modifier = Modifier.padding(16.dp)
        )

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items(albums) { album ->
                AlbumCard(
                    album = album,
                    onClick = { onAlbumClick(album.idAlbum) }
                )
            }
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF1D2021)
@Composable
fun AlbumGridPreview() {
    val sampleAlbums = listOf(
        AlbumModel("1", "ME", "2023", "K-Pop", ""),
        AlbumModel("2", "FLOWER", "2023", "K-Pop", ""),
        AlbumModel("3", "Album 3", "2022", "K-Pop", ""),
        AlbumModel("4", "Album 4", "2021", "K-Pop", "")
    )
    AlbumGrid(
        albums = sampleAlbums,
        onAlbumClick = {}
    )
}


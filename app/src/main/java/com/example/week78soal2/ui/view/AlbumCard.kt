package com.example.week78soal2.ui.view

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.week78soal2.ui.model.AlbumModel

@Composable
fun AlbumCard(
    album: AlbumModel,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onClick() },
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF282828)
        ),
        border = BorderStroke(1.dp, Color(0xFF3C3836))
    ) {
        Column (Modifier.background(Color(0xFF1C2021))) {
            AsyncImage(
                model = album.imageUrl,
                contentDescription = album.name,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1f),
                contentScale = ContentScale.Crop
            )

            Column(
                modifier = Modifier.padding(12.dp)
            ) {
                Text(
                    text = album.name,
                    fontSize = 15.sp,
                    color = Color(0xFFA89984),
                    maxLines = 1
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "${album.year} • ${album.genre}",
                    fontSize = 12.sp,
                    color = Color(0xFFA89984)
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AlbumCardPreview() {
    AlbumCard(
        album = AlbumModel(
            idAlbum = "1",
            name = "ME",
            year = "2023",
            genre = "K-Pop",
            imageUrl = ""
        ),
        onClick = {}
    )
}


package com.example.week78soal2.ui.view

import androidx.compose.foundation.BorderStroke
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
import com.example.week78soal2.ui.model.AlbumDetailModel

@Composable
fun AlbumDetailCard(
    album: AlbumDetailModel,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF1C2021)
        ),
        border = BorderStroke(1.dp, Color(0xFF3C3836))
    ) {
        Column(
            modifier = Modifier.wrapContentHeight()
        ) {
            AsyncImage(
                model = album.imageUrl,
                contentDescription = album.name,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1f),
                contentScale = ContentScale.Crop
            )

            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    text = album.name,
                    fontSize = 24.sp,
                    color = Color(0xFFA89984)
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "${album.year} • ${album.genre}",
                    fontSize = 14.sp,
                    color = Color(0xFFA89984)
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = album.description,
                    fontSize = 14.sp,
                    color = Color(0xFFA89984),
                    lineHeight = 20.sp
                )
            }
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF1D2021)
@Composable
fun AlbumDetailCardPreview() {
    AlbumDetailCard(
        album = AlbumDetailModel(
            idAlbum = "1",
            name = "ME",
            year = "2023",
            genre = "K-Pop",
            description = "This is the debut solo album from Jisoo of BLACKPINK. The album showcases her unique vocal style and artistic vision.",
            imageUrl = ""
        ),
        modifier = Modifier.padding(16.dp)
    )
}


package com.example.week78soal2.ui.view

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage

@Composable
fun ArtistHeader(
    artistName: String,
    genre: String,
    imageUrl: String,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(350.dp)
            .clip(RoundedCornerShape(16.dp))
            .border(1.dp, Color(0xFF3C3836), RoundedCornerShape(16.dp)),
    ) {
        AsyncImage(
            model = imageUrl,
            contentDescription = "Artist Image",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Color.Transparent,
                            Color.Black.copy(alpha = 0.8f)
                        ),
                        startY = 100f
                    )
                )
        )

        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(20.dp)
        ) {
            Text(
                text = artistName,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFFA89984)
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = genre,
                fontSize = 14.sp,
                color = Color(0xFFA89984)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ArtistHeaderPreview() {
    ArtistHeader(
        artistName = "Jisoo",
        genre = "K-Pop",
        imageUrl = ""
    )
}


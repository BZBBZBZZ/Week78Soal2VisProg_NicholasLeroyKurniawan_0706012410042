package com.example.week78soal2.ui.view

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.week78soal2.ui.model.TrackModel

@Composable
fun TrackItem(
    track: TrackModel,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF282828)
        ),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = track.trackNumber,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFA89984),
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .width(40.dp)
                        .background(Color(0xFF473D2D), shape = RoundedCornerShape(10.dp))
                        .height(30.dp)
                        .wrapContentHeight(Alignment.CenterVertically)
                )

                Text(
                    text = track.trackName,
                    fontSize = 16.sp,
                    color = Color(0xFFA89984)
                )
            }
            Text(
                text = track.duration,
                fontSize = 14.sp,
                color = Color(0xFFA89984)
            )
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF1D2021)
@Composable
fun TrackItemPreview() {
    TrackItem(
        track = TrackModel(
            trackNumber = "1",
            trackName = "FLOWER",
            duration = "3:37"
        ),
        modifier = Modifier.padding(horizontal = 16.dp)
    )
}


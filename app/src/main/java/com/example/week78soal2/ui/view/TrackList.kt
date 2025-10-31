package com.example.week78soal2.ui.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.week78soal2.ui.model.TrackModel

@Composable
fun TrackList(
    tracks: List<TrackModel>,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxSize()) {
        Text(
            text = "Tracks",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFFEBDBB2),
            modifier = Modifier.padding(16.dp)
        )

        LazyColumn(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items(tracks) { track ->
                TrackItem(track = track)
            }
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF1D2021)
@Composable
fun TrackListPreview() {
    val sampleTracks = listOf(
        TrackModel("1", "FLOWER", "3:37"),
        TrackModel("2", "All Eyes On Me", "3:45"),
        TrackModel("3", "FLOWER (Inst.)", "3:37")
    )
    TrackList(tracks = sampleTracks)
}


package com.example.week78soal2.ui.routes

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.week78soal2.ui.view.AlbumDetailScreen
import com.example.week78soal2.ui.view.ArtistScreen

enum class AppScreen {
    Artist,
    AlbumDetail
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppRoute(navController: NavHostController = rememberNavController()) {
    val currentBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = currentBackStackEntry?.destination?.route

    var albumDetailTitle by remember { mutableStateOf("Album Detail") }

    Scaffold(
        topBar = {
            when {
                currentRoute?.startsWith("${AppScreen.AlbumDetail.name}/") == true ->
                    AppTopBar(
                        title = albumDetailTitle,
                        canNavigateBack = true,
                        navigateUp = {
                            albumDetailTitle = "Album Detail"
                            navController.navigateUp()
                        }
                    )
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = AppScreen.Artist.name,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(AppScreen.Artist.name) {
                ArtistScreen(
                    onAlbumClick = { albumId ->
                        navController.navigate("${AppScreen.AlbumDetail.name}/$albumId")
                    }
                )
            }

            composable("${AppScreen.AlbumDetail.name}/{albumId}") { backStackEntry ->
                val albumId = backStackEntry.arguments?.getString("albumId") ?: ""
                AlbumDetailScreen(
                    albumId = albumId,
                    onTitleUpdate = { albumName ->
                        albumDetailTitle = albumName
                    }
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppTopBar(
    title: String,
    canNavigateBack: Boolean,
    navigateUp: () -> Unit,
    modifier: Modifier = Modifier
) {
    TopAppBar(
        title = {
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = title,
                    color = Color(0xFFEBDBB2),
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        },
        navigationIcon = {
            if (canNavigateBack) {
                IconButton(onClick = navigateUp) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = Color(0xFFEBDBB2)
                    )
                }
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color(0xFF282828)
        ),
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun AppRoutePreview() {
    AppRoute()
}


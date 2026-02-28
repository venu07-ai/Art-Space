package com.example.artspace


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.material3.MaterialTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ArtSpaceApp()
        }
    }
}

@Composable
fun ArtSpaceApp() {

    val artworks = listOf(
        Artwork("Sailing Under the Bridge", "Kat Kuan", 2017, R.drawable.bridge),
        Artwork("Night", "Hemanth", 2024, R.drawable.art2),
        Artwork("Beauty", "Surya", 2025, R.drawable.art3)

    )

    var currentIndex by remember { mutableStateOf(0) }
    val currentArtwork = artworks[currentIndex]

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(32.dp))

        // Art Display Card
        Card(
            modifier = Modifier
                .fillMaxWidth(0.85f)
                .weight(1f),
            elevation = CardDefaults.cardElevation(8.dp)
        ) {
            Image(
                painter = painterResource(id = currentArtwork.imageResId),
                contentDescription = currentArtwork.title,
                modifier = Modifier.fillMaxSize()
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Title & Artist
        Text(
            text = currentArtwork.title,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "${currentArtwork.artist} (${currentArtwork.year})",
            fontSize = 16.sp
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Navigation Buttons
        Row(
            horizontalArrangement = Arrangement.SpaceEvenly,
            modifier = Modifier.fillMaxWidth()
        ) {
            Button(onClick = {
                currentIndex =
                    if (currentIndex > 0) currentIndex - 1 else artworks.lastIndex
            }) {
                Text("Previous")
            }

            Button(onClick = {
                currentIndex =
                    if (currentIndex < artworks.lastIndex) currentIndex + 1 else 0
            }) {
                Text("Next")
            }
        }

        Spacer(modifier = Modifier.height(32.dp))
    }
}

@Preview(showBackground = true)
@Composable
fun ArtSpacePreview() {
    MaterialTheme {
        ArtSpaceApp()
    }
}

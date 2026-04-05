package com.example.artspace

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.artspace.ui.theme.ArtSpaceTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ArtSpaceTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    ArtSpaceLayout()
                }
            }
        }
    }
}

@Composable
fun ArtSpaceLayout() {
    // State to track which artwork is currently displayed (1, 2, or 3)
    var currentArtwork by remember { mutableStateOf(1) }

    // logic to determine image, title, and artist based on currentArtwork state
    val imageResource = when (currentArtwork) {
        1 -> R.drawable.artwork_1_png
        2 -> R.drawable.artwork_2_png
        else -> R.drawable.artwork_3_png
    }

    val title = when (currentArtwork) {
        1 -> "The Sagrada Família"
        2 -> "Water Drops on Gray Background"
        else -> "Floral Watercolor Illustration"
    }

    val artist = when (currentArtwork) {
        1 -> "VAntoni Gaudí (1882)"
        2 -> "Stock Photography (2015)"
        else -> "Digital Artist (2023)"
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // --- Artwork Wall Section ---
        Surface(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(bottom = 20.dp),
            shadowElevation = 10.dp,
            border = BorderStroke(2.dp, Color.LightGray)
        ) {
            Image(
                painter = painterResource(id = imageResource),
                contentDescription = title,
                modifier = Modifier.padding(24.dp),
                contentScale = ContentScale.Fit
            )
        }

        // --- Artwork Descriptor Section ---
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 24.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFECEFF1))
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.Start
            ) {
                Text(
                    text = title,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Light
                )
                Text(
                    text = artist,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        // --- Navigation Controller Section ---
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            // Previous Button
            Button(
                onClick = {
                    if (currentArtwork > 1) currentArtwork--
                    else currentArtwork = 3 // Loop back to the last image
                },
                modifier = Modifier.width(130.dp)
            ) {
                Text(text = "Previous")
            }

            // Next Button
            Button(
                onClick = {
                    if (currentArtwork < 3) currentArtwork++
                    else currentArtwork = 1 // Loop back to the first image
                },
                modifier = Modifier.width(130.dp)
            ) {
                Text(text = "Next")
            }
        }
    }
}

// Preview function to view the layout in Android Studio
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ArtSpacePreview() {
    ArtSpaceTheme {
        ArtSpaceLayout()
    }
}
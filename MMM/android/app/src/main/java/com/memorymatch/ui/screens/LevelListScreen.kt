package com.memorymatch.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.memorymatch.logic.GameState
import com.memorymatch.logic.GameViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LevelListScreen(viewModel: GameViewModel) {
    val uiState by viewModel.uiState.collectAsState()
    val isDark = androidx.compose.foundation.isSystemInDarkTheme()
    val theme = uiState.theme
    val bgColors = if (isDark) theme.darkBgColors else theme.bgColors
    val cardColors = if (isDark) theme.darkCardColors else theme.cardColors

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Select Level") },
                navigationIcon = {
                    Button(onClick = { viewModel.setGameState(GameState.START) }) {
                        Text("Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = bgColors.first(),
                    titleContentColor = Color.White
                )
            )
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(bgColors.first().copy(alpha = 0.5f))
                .padding(padding)
        ) {
            LazyVerticalGrid(
                columns = GridCells.Fixed(5),
                contentPadding = PaddingValues(16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(50) { index ->
                    val levelNumber = index + 1
                    val isCurrent = levelNumber == uiState.level
                    val boxColor = if (isCurrent) cardColors.first() else (if (isDark) Color(0xFF374151) else Color.White)
                    
                    Box(
                        modifier = Modifier
                            .aspectRatio(1f)
                            .clip(RoundedCornerShape(12.dp))
                            .background(boxColor)
                            .clickable {
                                viewModel.setLevel(levelNumber)
                                viewModel.setGameState(GameState.PLAYING)
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = levelNumber.toString(),
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (isCurrent || isDark) Color.White else Color.Black
                        )
                    }
                }
            }
        }
    }
}

package com.memorymatch.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.memorymatch.logic.GameViewModel
import com.memorymatch.logic.GameState

@Composable
fun StartScreen(viewModel: GameViewModel) {
    val uiState by viewModel.uiState.collectAsState()
    val isDark = androidx.compose.foundation.isSystemInDarkTheme()
    val theme = uiState.theme
    val bgColors = if (isDark) theme.darkBgColors else theme.bgColors
    val cardColors = if (isDark) theme.darkCardColors else theme.cardColors
    val player = uiState.player

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(bgColors.first()),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .padding(32.dp)
                .background(if (isDark) Color(0xFF1F2937).copy(alpha = 0.9f) else Color.White.copy(alpha = 0.9f), RoundedCornerShape(24.dp))
                .padding(32.dp)
        ) {
            Text(
                text = "Memory Match Master \uD83E\uDDE0",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = if (isDark) Color.White else bgColors.first(),
                textAlign = TextAlign.Center
            )
            
            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = { viewModel.setGameState(GameState.PLAYING) },
                modifier = Modifier.fillMaxWidth().height(64.dp),
                colors = ButtonDefaults.buttonColors(containerColor = cardColors.first()),
                shape = RoundedCornerShape(32.dp)
            ) {
                Text("Start Game", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = theme.textColor)
            }

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedButton(
                onClick = { viewModel.setGameState(GameState.LEVELS) },
                modifier = Modifier.fillMaxWidth().height(64.dp),
                border = androidx.compose.foundation.BorderStroke(2.dp, cardColors.first()),
                shape = RoundedCornerShape(32.dp)
            ) {
                Text("Select Level", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = if (isDark) Color.White else cardColors.first())
            }

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedButton(
                onClick = { viewModel.setGameState(GameState.SETTINGS) },
                modifier = Modifier.fillMaxWidth().height(64.dp),
                border = androidx.compose.foundation.BorderStroke(2.dp, cardColors.first()),
                shape = RoundedCornerShape(32.dp)
            ) {
                Text("Settings", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = if (isDark) Color.White else cardColors.first())
            }
        }
    }
}

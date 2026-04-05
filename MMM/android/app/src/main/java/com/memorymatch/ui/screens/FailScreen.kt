package com.memorymatch.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.memorymatch.logic.GameState
import com.memorymatch.logic.GameViewModel

@Composable
fun FailScreen(viewModel: GameViewModel) {
    val uiState by viewModel.uiState.collectAsState()
    val isDark = androidx.compose.foundation.isSystemInDarkTheme()
    val theme = uiState.theme
    val bgColors = if (isDark) theme.darkBgColors else theme.bgColors

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(bgColors.first()),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .background(if (isDark) Color(0xFF1F2937).copy(alpha = 0.9f) else Color.White.copy(alpha = 0.9f), RoundedCornerShape(24.dp))
                .padding(32.dp)
        ) {
            Text(
                text = "Level Failed! \uD83D\uDE22",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Red,
                textAlign = TextAlign.Center
            )
            
            Spacer(modifier = Modifier.height(32.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                Button(
                    onClick = { viewModel.handleRetry() },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Red),
                    shape = RoundedCornerShape(32.dp),
                    modifier = Modifier.height(64.dp)
                ) {
                    Text("Retry", fontSize = 24.sp, fontWeight = FontWeight.Bold)
                }

                Button(
                    onClick = { viewModel.setGameState(GameState.START) },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Gray),
                    shape = RoundedCornerShape(32.dp),
                    modifier = Modifier.height(64.dp)
                ) {
                    Text("Home", fontSize = 24.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

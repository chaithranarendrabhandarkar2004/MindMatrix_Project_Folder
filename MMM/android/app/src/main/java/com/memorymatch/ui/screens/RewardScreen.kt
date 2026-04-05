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
import com.memorymatch.logic.GameViewModel
import com.memorymatch.logic.getLevelConfig

@Composable
fun RewardScreen(viewModel: GameViewModel) {
    val uiState by viewModel.uiState.collectAsState()
    val isDark = androidx.compose.foundation.isSystemInDarkTheme()
    val theme = uiState.theme
    val config = getLevelConfig(uiState.level)
    val bgColors = if (isDark) theme.darkBgColors else theme.bgColors
    val cardColors = if (isDark) theme.darkCardColors else theme.cardColors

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
                text = "Level ${uiState.level} Complete! \uD83C\uDF89",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = if (isDark) Color.White else bgColors.first(),
                textAlign = TextAlign.Center
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Text(
                text = "+\$${config.reward}",
                fontSize = 48.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFFEAB308), // yellow-500
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = { viewModel.handleNextLevel() },
                colors = ButtonDefaults.buttonColors(containerColor = cardColors.first()),
                shape = RoundedCornerShape(32.dp),
                modifier = Modifier.fillMaxWidth().height(64.dp)
            ) {
                Text("Next Level", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = theme.textColor)
            }
        }
    }
}

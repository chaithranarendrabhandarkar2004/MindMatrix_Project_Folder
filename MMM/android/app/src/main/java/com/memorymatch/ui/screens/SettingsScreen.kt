package com.memorymatch.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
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
import com.memorymatch.models.Constants

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(viewModel: GameViewModel) {
    val uiState by viewModel.uiState.collectAsState()
    val isDark = isSystemInDarkTheme()
    val theme = uiState.theme
    val bgColors = if (isDark) theme.darkBgColors else theme.bgColors
    val switchColors = SwitchDefaults.colors(
        checkedThumbColor = bgColors.first(),
        checkedTrackColor = Color.White
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Settings") },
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
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(bgColors.first().copy(alpha = 0.5f))
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Sound Toggle
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color.White)
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Enable Sound & Music", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                Switch(
                    checked = uiState.soundEnabled,
                    onCheckedChange = { viewModel.toggleSound() },
                    colors = switchColors
                )
            }

            Text("Select Theme", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color.White)

            // Theme Selection Grid
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(Constants.THEMES.size) { index ->
                    val themeKey = Constants.THEMES.keys.toList()[index]
                    val themeOption = Constants.THEMES[themeKey]!!
                    val isSelected = themeKey == Constants.THEMES.entries.firstOrNull { it.value == theme }?.key
                    
                    val cardColors = if (isDark) themeOption.darkCardColors else themeOption.cardColors

                    Box(
                        modifier = Modifier
                            .aspectRatio(1.5f)
                            .clip(RoundedCornerShape(16.dp))
                            .background(cardColors.first())
                            .clickable { viewModel.setThemeByKey(themeKey) }
                            .padding(2.dp)
                            .background(if (isSelected) Color.White.copy(alpha = 0.3f) else Color.Transparent)
                            .padding(16.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = themeOption.name,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = themeOption.textColor
                        )
                    }
                }
            }
        }
    }
}

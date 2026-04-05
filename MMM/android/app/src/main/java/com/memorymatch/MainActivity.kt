package com.memorymatch

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import com.memorymatch.logic.GameState
import com.memorymatch.logic.GameViewModel
import com.memorymatch.ui.screens.FailScreen
import com.memorymatch.ui.screens.GameScreen
import com.memorymatch.ui.screens.LevelListScreen
import com.memorymatch.ui.screens.RewardScreen
import com.memorymatch.ui.screens.SettingsScreen
import com.memorymatch.ui.screens.StartScreen
import com.memorymatch.ui.theme.MemoryMatchMasterTheme

import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen

class MainActivity : ComponentActivity() {
    private val viewModel: GameViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()
        super.onCreate(savedInstanceState)
        setContent {
            MemoryMatchMasterTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val uiState by viewModel.uiState.collectAsState()
                    when (uiState.gameState) {
                        GameState.START -> StartScreen(viewModel)
                        GameState.LEVELS -> LevelListScreen(viewModel)
                        GameState.PLAYING -> GameScreen(viewModel)
                        GameState.REWARD -> RewardScreen(viewModel)
                        GameState.FAILED -> FailScreen(viewModel)
                        GameState.SETTINGS -> SettingsScreen(viewModel)
                    }
                }
            }
        }
    }
}

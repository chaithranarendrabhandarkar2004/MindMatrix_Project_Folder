package com.memorymatch.logic

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.memorymatch.models.Constants
import com.memorymatch.models.Player
import com.memorymatch.models.Theme
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

enum class GameState {
    START, PLAYING, REWARD, FAILED, LEVELS, SETTINGS
}

enum class CharacterState {
    IDLE, HAPPY, THINKING, SAD
}

data class LevelConfig(
    val pairs: Int,
    val gridSize: Int,
    val reward: Int,
    val moves: Int
)

fun getLevelConfig(level: Int): LevelConfig {
    val pairs = level + 1
    return LevelConfig(
        pairs = pairs,
        gridSize = kotlin.math.ceil(kotlin.math.sqrt((pairs * 2).toDouble())).toInt(),
        reward = level * 10,
        moves = level + 3
    )
}

data class GameUiState(
    val level: Int = 1,
    val money: Int = 100,
    val theme: Theme = Constants.THEMES["DORAEMON"]!!,
    val soundEnabled: Boolean = true,
    val player: Player = Player("Player", Constants.CHARACTERS[0], Constants.COUNTRIES[0]),
    val characterState: CharacterState = CharacterState.IDLE,
    val gameState: GameState = GameState.START,
    val retryCount: Int = 0,
    val hintRequested: Boolean = false
)

class GameViewModel(application: Application) : AndroidViewModel(application) {
    private val settingsManager = SettingsManager(application)
    
    private val _uiState = MutableStateFlow(GameUiState())
    val uiState: StateFlow<GameUiState> = _uiState.asStateFlow()

    init {
        // Collect settings and update state
        viewModelScope.launch {
            settingsManager.soundEnabledFlow.collect { isEnabled ->
                _uiState.update { it.copy(soundEnabled = isEnabled) }
            }
        }
        viewModelScope.launch {
            settingsManager.themeIdFlow.collect { themeId ->
                val selectedTheme = Constants.THEMES[themeId] ?: Constants.THEMES["DORAEMON"]!!
                _uiState.update { it.copy(theme = selectedTheme) }
            }
        }
    }

    fun setThemeByKey(themeKey: String) {
        val selectedTheme = Constants.THEMES[themeKey] ?: Constants.THEMES["DORAEMON"]!!
        _uiState.update { it.copy(theme = selectedTheme) }
        viewModelScope.launch {
            settingsManager.setThemeId(themeKey)
        }
    }

    fun toggleSound() {
        val newState = !_uiState.value.soundEnabled
        _uiState.update { it.copy(soundEnabled = newState) }
        viewModelScope.launch {
            settingsManager.setSoundEnabled(newState)
        }
    }

    fun setLevel(level: Int) {
        _uiState.update { it.copy(level = level) }
    }

    fun setTheme(theme: Theme) {
        _uiState.update { it.copy(theme = theme) }
    }

    fun setPlayer(player: Player) {
        _uiState.update { it.copy(player = player) }
    }

    fun setGameState(state: GameState) {
        _uiState.update { it.copy(gameState = state) }
    }

    fun handleWin() {
        _uiState.update { it.copy(characterState = CharacterState.HAPPY, gameState = GameState.REWARD) }
    }

    fun handleFail() {
        _uiState.update { it.copy(characterState = CharacterState.SAD, gameState = GameState.FAILED) }
    }

    fun handleRetry() {
        _uiState.update { 
            it.copy(
                retryCount = it.retryCount + 1,
                characterState = CharacterState.IDLE,
                gameState = GameState.PLAYING
            )
        }
    }

    fun setCharacterStateTemporary(state: CharacterState, durationMs: Long = 1000) {
        _uiState.update { it.copy(characterState = state) }
        // Note: In Compose, the temporary reset should ideally be handled by a side effect in the UI
        // or a coroutine launched in viewModelScope, but for simplicity we'll let UI trigger the reset
        // or we launch it here.
    }

    fun handleNextLevel() {
        val currentConfig = getLevelConfig(_uiState.value.level)
        _uiState.update {
            it.copy(
                money = it.money + currentConfig.reward,
                level = kotlin.math.min(it.level + 1, 50),
                characterState = CharacterState.IDLE,
                gameState = GameState.PLAYING
            )
        }
    }

    fun handleHint() {
        val currentState = _uiState.value
        if (currentState.money >= Constants.HINT_COST) {
            _uiState.update {
                it.copy(
                    money = it.money - Constants.HINT_COST,
                    hintRequested = true
                )
            }
        }
    }

    fun resetHintRequested() {
        _uiState.update { it.copy(hintRequested = false) }
    }
    
    fun resetCharacterState() {
        _uiState.update { it.copy(characterState = CharacterState.IDLE) }
    }
}

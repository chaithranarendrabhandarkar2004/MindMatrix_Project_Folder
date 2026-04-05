package com.memorymatch.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.memorymatch.logic.*
import com.memorymatch.models.Constants
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import androidx.compose.ui.text.style.TextAlign

@Composable
fun GameScreen(viewModel: GameViewModel) {
    val uiState by viewModel.uiState.collectAsState()
    val isDark = androidx.compose.foundation.isSystemInDarkTheme()
    val config = getLevelConfig(uiState.level)
    val theme = uiState.theme
    val bgColors = if (isDark) theme.darkBgColors else theme.bgColors
    val cardColors = if (isDark) theme.darkCardColors else theme.cardColors

    // Game Local State
    var cards by remember { mutableStateOf(generateCards(config.pairs)) }
    var flippedIndices by remember { mutableStateOf(listOf<Int>()) }
    var matchedIndices by remember { mutableStateOf(setOf<Int>()) }
    var movesLeft by remember { mutableStateOf(config.moves) }
    var allowFlip by remember { mutableStateOf(true) }

    val coroutineScope = rememberCoroutineScope()

    // Handle Hint Logic Temporary
    LaunchedEffect(uiState.hintRequested) {
        if (uiState.hintRequested) {
            val unrevealed = cards.indices.filter { !matchedIndices.contains(it) }
            if (unrevealed.isNotEmpty()) {
                val hintIndex = unrevealed.first()
                val matchIndex = cards.indexOfFirst { it.id == cards[hintIndex].id && it != cards[hintIndex] }
                flippedIndices = listOf(hintIndex, matchIndex) // Show matched pair temporarily
                delay(1000)
                flippedIndices = listOf()
            }
            viewModel.resetHintRequested()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(bgColors.first())
            .padding(16.dp)
    ) {
        // Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                IconButton(
                    onClick = { viewModel.setGameState(GameState.START) },
                    modifier = Modifier.background(Color.White.copy(alpha = 0.5f), CircleShape)
                ) {
                    Text("🏠")
                }
                IconButton(
                    onClick = { viewModel.setGameState(GameState.LEVELS) },
                    modifier = Modifier.background(Color.White.copy(alpha = 0.5f), CircleShape)
                ) {
                    Text("📋")
                }
            }
            Column(horizontalAlignment = Alignment.End) {
                Text("Level: ${uiState.level}", fontWeight = FontWeight.Bold, color = Color.White)
                Text("Money: $${uiState.money}", fontWeight = FontWeight.Bold, color = Color.White)
                Text("Moves: $movesLeft", fontWeight = FontWeight.Bold, color = Color.White)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Grid Area and Character
        Row(
            modifier = Modifier.fillMaxSize(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Game Grid
            Box(
                modifier = Modifier
                    .weight(3f)
                    .fillMaxHeight(),
                contentAlignment = Alignment.Center
            ) {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(config.gridSize),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(cards.size) { index ->
                        val card = cards[index]
                        val isFlipped = index in flippedIndices || index in matchedIndices
                        
                        Box(
                            modifier = Modifier
                                .aspectRatio(1f)
                                .clip(RoundedCornerShape(8.dp))
                                .background(if (isFlipped) Color.White else cardColors.first())
                                .clickable {
                                    if (allowFlip && !isFlipped && flippedIndices.size < 2) {
                                        flippedIndices = flippedIndices + index
                                        
                                        if (flippedIndices.size == 2) {
                                            allowFlip = false
                                            movesLeft -= 1
                                            
                                            val firstIndex = flippedIndices[0]
                                            val secondIndex = flippedIndices[1]
                                            
                                            if (cards[firstIndex].id == cards[secondIndex].id) {
                                                // Match
                                                matchedIndices = matchedIndices + flippedIndices
                                                flippedIndices = emptyList()
                                                allowFlip = true
                                                viewModel.setCharacterStateTemporary(CharacterState.HAPPY)
                                                coroutineScope.launch {
                                                    delay(1000)
                                                    viewModel.resetCharacterState()
                                                }
                                                
                                                if (matchedIndices.size == cards.size) {
                                                    coroutineScope.launch {
                                                        delay(500)
                                                        viewModel.handleWin()
                                                    }
                                                }
                                            } else {
                                                // No Match
                                                viewModel.setCharacterStateTemporary(CharacterState.SAD)
                                                coroutineScope.launch {
                                                    delay(1000)
                                                    flippedIndices = emptyList()
                                                    allowFlip = true
                                                    viewModel.resetCharacterState()
                                                }
                                            }
                                            
                                            if (movesLeft <= 0 && matchedIndices.size < cards.size) {
                                                coroutineScope.launch {
                                                    delay(1000)
                                                    viewModel.handleFail()
                                                }
                                            }
                                        }
                                    }
                                },
                            contentAlignment = Alignment.Center
                        ) {
                            if (isFlipped) {
                                Text(card.content, fontSize = 24.sp)
                            }
                        }
                    }
                }
            }

            // Side Panel (Character & Hint)
            Column(
                modifier = Modifier.weight(1f),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Character Reaction
                Box(
                    modifier = Modifier
                        .size(100.dp)
                        .clip(CircleShape)
                        .background(Color(0xFFFCE7F3)) // pink-100
                        .border(4.dp, Color(0xFFF9A8D4), CircleShape), // pink-300
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        when (uiState.characterState) {
                            CharacterState.IDLE -> Text("🙂", fontSize = 48.sp)
                            CharacterState.HAPPY -> Icon(Icons.Default.Favorite, contentDescription = "Happy", tint = Color.Red, modifier = Modifier.size(48.dp))
                            CharacterState.SAD -> Icon(Icons.Default.Warning, contentDescription = "Sad", tint = Color.Gray, modifier = Modifier.size(48.dp))
                            CharacterState.THINKING -> Icon(Icons.Default.Lightbulb, contentDescription = "Thinking", tint = Color.Blue, modifier = Modifier.size(48.dp))
                        }
                    }
                }
                
                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = { viewModel.handleHint() },
                    enabled = uiState.money >= Constants.HINT_COST,
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFEAB308)), // yellow-500
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Hint (-\$${Constants.HINT_COST})", fontWeight = FontWeight.Bold, color = Color.Black, textAlign = TextAlign.Center)
                }
            }
        }
    }
}

data class CardData(val id: Int, val content: String)

fun generateCards(pairs: Int): List<CardData> {
    val emojis = listOf("🐶", "🐱", "🐭", "🐹", "🐰", "🦊", "🐻", "🐼", "🐨", "🐯", "🦁", "🐮", "🐷", "🐸", "🐵", "🐔", "🐧", "🐦", "🐤", "🦆")
    val selectedEmojis = emojis.shuffled().take(pairs)
    val deck = mutableListOf<CardData>()
    selectedEmojis.forEachIndexed { index, emoji ->
        deck.add(CardData(index, emoji))
        deck.add(CardData(index, emoji))
    }
    return deck.shuffled()
}

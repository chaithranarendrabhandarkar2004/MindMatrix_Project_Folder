package com.memorymatch.models

import androidx.compose.ui.graphics.Color

data class Theme(
    val name: String,
    val bgColors: List<Color>,
    val cardColors: List<Color>,
    val darkBgColors: List<Color>,
    val darkCardColors: List<Color>,
    val textColor: Color,
    val img: String,
    val bgImg: String
)

data class Character(
    val name: String,
    val img: String
)

data class Player(
    val name: String,
    val char: Character,
    val country: String
)

object Constants {
    val THEMES = mapOf(
        "DORAEMON" to Theme(
            name = "Doraemon",
            bgColors = listOf(Color(0xFF3B82F6), Color(0xFF3B82F6)),
            cardColors = listOf(Color(0xFF2563EB), Color(0xFF2563EB)),
            darkBgColors = listOf(Color(0xFF1E3A8A), Color(0xFF1E3A8A)), // blue-900
            darkCardColors = listOf(Color(0xFF1D4ED8), Color(0xFF1D4ED8)), // blue-700
            textColor = Color.White,
            img = "https://placehold.co/100x100/blue/white?text=D",
            bgImg = "https://placehold.co/1920x1080/blue/blue"
        ),
        "SHINCHAN" to Theme(
            name = "Shinchan",
            bgColors = listOf(Color(0xFFEF4444), Color(0xFFEF4444)),
            cardColors = listOf(Color(0xFFDC2626), Color(0xFFDC2626)),
            darkBgColors = listOf(Color(0xFF7F1D1D), Color(0xFF7F1D1D)), // red-900
            darkCardColors = listOf(Color(0xFF991B1B), Color(0xFF991B1B)), // red-800
            textColor = Color.White,
            img = "https://placehold.co/100x100/red/white?text=S",
            bgImg = "https://placehold.co/1920x1080/red/red"
        ),
        "CHOTABHEEM" to Theme(
            name = "Chhota Bheem",
            bgColors = listOf(Color(0xFFF97316), Color(0xFFF97316)),
            cardColors = listOf(Color(0xFFEA580C), Color(0xFFEA580C)),
            darkBgColors = listOf(Color(0xFF7C2D12), Color(0xFF7C2D12)), // orange-900
            darkCardColors = listOf(Color(0xFF9A3412), Color(0xFF9A3412)), // orange-800
            textColor = Color.White,
            img = "https://placehold.co/100x100/orange/white?text=C",
            bgImg = "https://placehold.co/1920x1080/orange/orange"
        ),
        "TRI_COLOR" to Theme(
            name = "Tri-Color",
            bgColors = listOf(Color(0xFFDBEAFE), Color(0xFFFEE2E2), Color(0xFFFFEDD5)),
            cardColors = listOf(Color(0xFF60A5FA), Color(0xFFF87171), Color(0xFFFB923C)),
            darkBgColors = listOf(Color(0xFF1E3A8A), Color(0xFF7F1D1D), Color(0xFF7C2D12)),
            darkCardColors = listOf(Color(0xFF1D4ED8), Color(0xFF991B1B), Color(0xFF9A3412)),
            textColor = Color(0xFF111827),
            img = "https://picsum.photos/seed/tricolor/100/100",
            bgImg = "https://picsum.photos/seed/tricolor/1920/1080"
        )
    )

    val CHARACTERS = listOf(
        Character("Doraemon", "https://picsum.photos/seed/doraemon/100/100"),
        Character("Shinchan", "https://picsum.photos/seed/shinchan/100/100"),
        Character("Bheem", "https://picsum.photos/seed/bheem/100/100"),
        Character("Nobita", "https://picsum.photos/seed/nobita/100/100"),
        Character("Shizuka", "https://picsum.photos/seed/shizuka/100/100")
    )

    val COUNTRIES = listOf("USA", "UK", "India", "Japan", "Brazil")

    const val HINT_COST = 50
}

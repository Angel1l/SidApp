package com.example.sivapp.utils

import androidx.compose.ui.graphics.Color

class ColorAleatorio {
    fun colorAleatorio(): Color {
        var colors = mutableListOf(
            Color(color = 0xFFF44336),
            Color(color = 0xFF9E16E3),
            Color(color = 0xFF9C27B0),
            Color(color = 0xFF673AB7),
            Color(color = 0xFF3F51B5),
            Color(color = 0xFF2196F3),
            Color(color = 0xFF009688),
            Color(color = 0xFF4CAF50),
            Color(color = 0xFFCDDC39),
            Color(color = 0xFFFF9800),
            Color(color = 0xFFFF5722)
        )

        val randomNumber= (Math.random() * colors.size). toInt()
        val color = colors[randomNumber]
        colors.removeAt(randomNumber)
        return color
    }
}

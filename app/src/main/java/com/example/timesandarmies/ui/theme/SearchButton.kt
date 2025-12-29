package com.example.timesandarmies.ui.theme

// ui/components/SearchButton.kt

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SearchButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    text: String = "Найти",
    enabled: Boolean = true
) {
    Button(
        onClick = onClick,
        modifier = modifier
            .height(56.dp) // Высота как в CSS
            .width(130.dp), // Минимальная ширина 130dp
        enabled = enabled,
        colors = ButtonDefaults.buttonColors(
            containerColor = Color(0xFFB52600), // #B52600
            contentColor = Color.White,
            disabledContainerColor = Color(0xFFB52600).copy(alpha = 0.5f),
            disabledContentColor = Color.White.copy(alpha = 0.7f)
        ),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        elevation = ButtonDefaults.buttonElevation(
            defaultElevation = 0.dp, // Убираем тень по умолчанию
            pressedElevation = 2.dp,
            disabledElevation = 0.dp
        )
    ) {
        Text(
            text = text,
            style = TextStyle(
                fontSize = 24.sp, // font-size: 24px
                fontWeight = FontWeight.W600, // font-weight: 600
                fontFamily = androidx.compose.ui.text.font.FontFamily.Default // "Karla", "Roboto" - используем системный
            )
        )
    }
}
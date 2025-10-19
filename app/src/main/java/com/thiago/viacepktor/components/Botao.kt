package com.thiago.viacepktor.components

import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.thiago.viacepktor.ui.theme.Teal700

@Composable
fun Botao(
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
    texto : String
) {

    Button(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(
            containerColor = Teal700
        ),
        modifier = modifier
    ) {
        Text(text =texto, fontSize = 18.sp, color = Color.White, fontWeight = FontWeight.Bold)
    }
}
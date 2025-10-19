package com.thiago.viacepktor.components

import android.graphics.Color.WHITE
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.thiago.viacepktor.ui.theme.Teal700


@Composable
fun CaixaTexto(
    modifier: Modifier = Modifier,
    value: String,
    onValueChange: (String) -> Unit,
    label:String,
    keyboardOptions: KeyboardOptions,

) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = {
            Text(text = label)
        },
        colors = TextFieldDefaults.colors(
            focusedLabelColor = Teal700,
            cursorColor = Teal700,
            focusedIndicatorColor = Teal700,
            focusedContainerColor = Color.White,
            unfocusedContainerColor = Color.White

        ),
        modifier = modifier,
        keyboardOptions =keyboardOptions,
        maxLines = 1
    )

}
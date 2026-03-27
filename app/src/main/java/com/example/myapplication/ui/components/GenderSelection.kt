package com.example.myapplication.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun GenderSelection(
    gender: Int,
    onGenderChange: (Int) -> Unit
) {

    Row(verticalAlignment = Alignment.CenterVertically) {

        RadioButton(
            selected = gender == 0,
            onClick = { onGenderChange(0) }
        )
        Text("Male")

        Spacer(modifier = Modifier.width(16.dp))

        RadioButton(
            selected = gender == 1,
            onClick = { onGenderChange(1) }
        )
        Text("Female")
    }
}
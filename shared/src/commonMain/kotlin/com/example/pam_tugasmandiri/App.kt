package com.example.pam_tugasmandiri

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun App() {
    MaterialTheme {
        Column {
            Text(
                text = "Contoh Modifier",
                fontSize = 20.sp,
                modifier = Modifier
                    .padding(16.dp)
                    .background(Color(0xFFFFD54F))
                    .padding(8.dp)
            )
        }
    }
}

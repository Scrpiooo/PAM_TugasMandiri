package com.example.pam_tugasmandiri.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.material3.Text

@Composable
fun FormLaporan(){
    var judul = ""
    Column {
        TextField(
            value = judul,
            onValueChange = {println(it); judul = it},
            label = { Text("Judul") }
        )
        Text("${judul.length} dari 40 karakter")
    }


}
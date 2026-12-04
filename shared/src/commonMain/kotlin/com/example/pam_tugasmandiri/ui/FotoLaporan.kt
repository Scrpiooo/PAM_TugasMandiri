package com.example.pam_tugasmandiri.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.pam_tugasmandiri.model.Laporan

@Composable
fun FotoLaporan(laporan: Laporan) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(160.dp)
            .background(
                Color(0xFFF3EDF7),
                RoundedCornerShape(16.dp)
            ),
        contentAlignment = Alignment.TopEnd
    ) {
        LabelStatus(laporan.status)

        Text(
            text = "Belum ada foto",
            modifier = Modifier.align(Alignment.Center),
            color = Color.Gray
        )
    }
}

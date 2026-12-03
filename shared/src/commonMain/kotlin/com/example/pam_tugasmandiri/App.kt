package com.example.pam_tugasmandiri

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.pam_tugasmandiri.data.pantauStatus
import kotlinx.coroutines.launch
import kotlin.time.TimeSource
import com.example.pam_tugasmandiri.model.label
import androidx.compose.ui.tooling.preview.Preview
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import com.example.pam_tugasmandiri.data.SumberLaporanPalsu

@Composable
@Preview
fun App() {
    var hasil by remember {
        mutableStateOf("Tekan tombol untuk mulai menguji Flow.")
    }

    val scope = rememberCoroutineScope()

    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .safeContentPadding()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Pengujian Flow Status Laporan")

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    scope.launch {
                        hasil = ""

                        val aliran = pantauStatus(7)

                        val mulai1 = TimeSource.Monotonic.markNow()

                        aliran.collect { status ->
                            hasil += "${status.label()}\n"
                        }

                        val waktu1 = mulai1.elapsedNow().inWholeMilliseconds

                        hasil += "Collect pertama: $waktu1 ms\n\n"

                        val mulai2 = TimeSource.Monotonic.markNow()

                        aliran.collect { status ->
                            hasil += "${status.label()}\n"
                        }

                        val waktu2 = mulai2.elapsedNow().inWholeMilliseconds

                        hasil += "Collect kedua: $waktu2 ms\n"
                    }
                }
            ) {
                Text("Mulai Pengujian")
            }

            Button(
                onClick = {
                    scope.launch {
                        hasil = ""

                        pantauStatus(7)
                            .map { it.label() }
                            .filter { it != "Menunggu petugas" }
                            .onEach { hasil += "Log: $it\n" }
                            .collect { hasil += "Notifikasi: $it\n" }
                    }
                }
            ) {
                Text("Uji Filter dan Map")
            }

            Button(
                onClick = {
                    scope.launch {
                        hasil = ""

                        SumberLaporanPalsu()
                            .pantau(7)
                            .collect { laporan ->
                                hasil += "${laporan.status.label()}\n"
                            }
                    }
                }
            ) {
                Text("Uji Sumber Laporan Palsu")
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(hasil)
        }
    }
}

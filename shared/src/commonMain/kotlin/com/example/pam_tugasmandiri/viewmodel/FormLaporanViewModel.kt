package com.example.pam_tugasmandiri.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import com.example.pam_tugasmandiri.data.Sumber
import com.example.pam_tugasmandiri.model.Laporan
import kotlinx.coroutines.CancellationException
import com.example.pam_tugasmandiri.model.StatusLaporan

class FormLaporanViewModel (private val sumber: Sumber<Laporan>) : ViewModel() {

    private val _uiState = MutableStateFlow(FormLaporanUiState())
    val uiState = _uiState.asStateFlow()

    fun ubahJudul(teks: String) =
        _uiState.update { it.copy(judul = teks.take(40)) }
    fun ubahLokasi(teks: String) =
        _uiState.update { it.copy(lokasi = teks) }

    fun kirim() {
        val data = _uiState.value
        if (!data.bisaKirim) return

        viewModelScope.launch {
            _uiState.update { it.copy(sedangMengirim = true) }

            try {
                sumber.kirim(
                    Laporan(
                        id = 0,
                        judul = data.judul,
                        lokasi = data.lokasi,
                        fotoUrl = null,
                        status = StatusLaporan.Baru
                    )
                )

                _uiState.value = FormLaporanUiState(
                    pesan = "Laporan terkirim"
                )
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        sedangMengirim = false,
                        pesan = "Gagal mengirim laporan"
                    )
                }
            }
        }
    }
}
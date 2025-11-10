package com.example.questnavigasitugas_189.ui.Formulir

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.lifecycle.ViewModel
import com.example.questnavigasitugas_189.ui.FormulirPendaftaran.FormulirData

data class FormulirData(
    val namaLengkap: String,
    val jenisKelamin: String,
    val statusPerkawinan: String,
    val alamat: String
)

class PesertaViewModel : ViewModel() {
    private val _daftarPeserta = mutableStateListOf(
        FormulirData("Lisa", "Perempuan", "Janda", "Pondok Labu"),
        FormulirData("Jihyo", "Perempuan", "Single Mom", "Bekasi"),
        FormulirData("Dilan", "Laki-Laki", "Single Dad", "Bandung"),
        FormulirData("Milea", "Perempuan", "Tunangan", "Jakarta"),
    )
    val daftarPeserta: SnapshotStateList<FormulirData>
        get() = _daftarPeserta

    fun tambahPeserta(data: FormulirData) {
        _daftarPeserta.add(data)
    }
}
package com.example.questnavigasitugas_189.ui.ListData

data class DataPeserta(
    val namaLengkap: String,
    val jenisKelamin: String,
    val statusPerkawinan: String,
    val alamat: String
)
val daftarPesertaDummy = listOf(
    DataPeserta(
        namaLengkap = "Lisa",
        jenisKelamin = "Perempuan",
        statusPerkawinan = "Janda",
        alamat = "Pondok Labu"
    ),
    DataPeserta(
        namaLengkap = "Jihyo",
        jenisKelamin = "Perempuan",
        statusPerkawinan = "Single Mom",
        alamat = "Bekasi"
    ),
    DataPeserta(
        namaLengkap = "Dilan",
        jenisKelamin = "Laki-Laki",
        statusPerkawinan = "Single Dad",
        alamat = "Bandung"
    ),
    DataPeserta(
        namaLengkap = "Milea",
        jenisKelamin = "Perempuan",
        statusPerkawinan = "Tunangan",
        alamat = "Jakarta"
    )

)

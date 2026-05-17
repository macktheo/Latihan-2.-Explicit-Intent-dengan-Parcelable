package com.example.latihan_2

import android.os.Parcelable
import kotlinx.parcelize.Parcelize // Sekarang seharusnya sudah tidak error

@Parcelize
data class Mahasiswa(
    val nama: String,
    val nim: String,
    val prodi: String
) : Parcelable
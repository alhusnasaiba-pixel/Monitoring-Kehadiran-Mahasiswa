package com.example.monitoringkehadiran.model

data class Attendance(
    val id: Int = 0,
    val nama: String,
    val nim: String,
    val matakuliah: String,
    val tanggal: String,
    val status: String
)
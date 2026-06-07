package com.monitoringkehadiran.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "attendance")
data class AttendanceEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val userId: Int, // TAMBAHKAN INI

    val namaMahasiswa: String,
    val nim: String,
    val mataKuliah: String,
    val tanggal: String,
    val status: String,
    val waktu: String,
    val createdAt: Long = System.currentTimeMillis()
)
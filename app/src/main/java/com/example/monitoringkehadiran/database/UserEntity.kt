package com.monitoringkehadiran.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val nim: String,
    val namaLengkap: String,
    val email: String,
    val password: String
)
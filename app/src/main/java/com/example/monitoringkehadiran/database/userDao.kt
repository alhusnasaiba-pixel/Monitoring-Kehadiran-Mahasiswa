package com.monitoringkehadiran.database

import androidx.room.*

@Dao
interface UserDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(user: UserEntity)

    @Query("SELECT * FROM users WHERE nim = :nim AND password = :password LIMIT 1")
    suspend fun login(nim: String, password: String): UserEntity?

    @Query("SELECT * FROM users WHERE nim = :nim LIMIT 1")
    suspend fun getUserByNim(nim: String): UserEntity?

    @Query("SELECT * FROM users WHERE id = :id LIMIT 1")
    suspend fun getUserById(id: Int): UserEntity?

    @Update
    suspend fun updateUser(user: UserEntity)
}
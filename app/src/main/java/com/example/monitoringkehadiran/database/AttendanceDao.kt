package com.monitoringkehadiran.database

import androidx.lifecycle.LiveData
import androidx.room.*

@Dao
interface AttendanceDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAttendance(attendance: AttendanceEntity)

    @Update
    suspend fun updateAttendance(attendance: AttendanceEntity)

    @Delete
    suspend fun deleteAttendance(attendance: AttendanceEntity)

    @Query("SELECT * FROM attendance ORDER BY createdAt DESC")
    fun getAllAttendance(): LiveData<List<AttendanceEntity>>

    @Query("SELECT * FROM attendance WHERE tanggal = :tanggal ORDER BY createdAt DESC")
    fun getAttendanceByDate(tanggal: String): LiveData<List<AttendanceEntity>>

    @Query("SELECT * FROM attendance WHERE namaMahasiswa LIKE '%' || :query || '%' OR nim LIKE '%' || :query || '%' OR mataKuliah LIKE '%' || :query || '%'")
    fun searchAttendance(query: String): LiveData<List<AttendanceEntity>>

    @Query("SELECT COUNT(*) FROM attendance WHERE status = :status")
    fun countByStatus(status: String): LiveData<Int>

    @Query("SELECT COUNT(*) FROM attendance WHERE status = :status AND tanggal = :tanggal")
    fun countByStatusAndDate(status: String, tanggal: String): LiveData<Int>

    @Query("SELECT COUNT(*) FROM attendance WHERE tanggal = :tanggal")
    fun countByDate(tanggal: String): LiveData<Int>

    @Query("SELECT DISTINCT tanggal FROM attendance ORDER BY tanggal DESC")
    fun getAllDates(): LiveData<List<String>>

    @Query("SELECT * FROM attendance WHERE tanggal LIKE :monthYear || '%' ORDER BY tanggal ASC")
    fun getAttendanceByMonth(monthYear: String): LiveData<List<AttendanceEntity>>

    @Query("""
SELECT COUNT(*) FROM attendance
WHERE userId = :userId
AND status = :status
AND tanggal = :tanggal
""")
    fun countByStatusAndDateUser(
        userId: Int,
        status: String,
        tanggal: String
    ): LiveData<Int>

    @Query("""
SELECT COUNT(*) FROM attendance
WHERE userId = :userId
AND tanggal = :tanggal
""")
    fun countByDateUser(
        userId: Int,
        tanggal: String
    ): LiveData<Int>
}
package com.example.chamcongxaydung.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.chamcongxaydung.data.entity.Attendance

@Dao
interface AttendanceDao {

    @Insert
    suspend fun insert(
        attendance: Attendance
    )

    @Query(
        "SELECT * FROM attendance"
    )
    suspend fun getAllAttendance():
            List<Attendance>

    @Query(
        "SELECT * FROM attendance WHERE date = :date"
    )

    suspend fun getAttendanceByDate(
        date: String
    ): List<Attendance>

    @Query(
        "DELETE FROM attendance WHERE date = :date"
    )


    suspend fun deleteAttendanceByDate(
        date: String
    )

    @Query("""
    SELECT COUNT(DISTINCT workerId)
    FROM attendance
    WHERE date = :date
    """)
    suspend fun getAttendanceCountByDate(
        date: String
    ): Int

    @Query(
        "SELECT COUNT(*) FROM attendance WHERE date = :date AND status = 'ABSENT'"
    )
    suspend fun getAbsentCountByDate(
        date: String
    ): Int
}
package com.example.chamcongxaydung.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.chamcongxaydung.data.dao.WorkerDao
import com.example.chamcongxaydung.data.entity.Worker
import com.example.chamcongxaydung.data.entity.Attendance
import com.example.chamcongxaydung.data.dao.AttendanceDao

@Database(
    entities = [
        Worker::class,
        Attendance::class
    ],
    version = 2
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun workerDao(): WorkerDao
    abstract fun attendanceDao(): AttendanceDao
}
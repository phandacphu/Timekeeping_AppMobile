package com.example.chamcongxaydung.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.chamcongxaydung.data.dao.WorkerDao
import com.example.chamcongxaydung.data.entity.Worker
import com.example.chamcongxaydung.data.entity.Attendance
import com.example.chamcongxaydung.data.dao.AttendanceDao
import com.example.chamcongxaydung.data.entity.Project
import com.example.chamcongxaydung.data.dao.ProjectDao
import com.example.chamcongxaydung.data.entity.AdvanceTransaction
import com.example.chamcongxaydung.data.dao.AdvanceTransactionDao

@Database(
    entities = [
        Worker::class,
        Attendance::class,
        Project::class,
        AdvanceTransaction::class
    ],
    version = 4
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun workerDao(): WorkerDao

    abstract fun attendanceDao(): AttendanceDao

    abstract fun projectDao(): ProjectDao

    abstract fun advanceTransactionDao(): AdvanceTransactionDao
}
package com.example.chamcongxaydung.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "attendance")
data class Attendance(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val workerId: Int,
    val date: String,
    val status: String,
    val overtimeHours: Double = 0.0
)
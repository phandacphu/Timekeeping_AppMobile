package com.example.chamcongxaydung.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "workers")
data class Worker(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val fullName: String,
    val phone: String,
    val address: String,
    val workerType: String,
    val salaryPerDay: Double
) : java.io.Serializable
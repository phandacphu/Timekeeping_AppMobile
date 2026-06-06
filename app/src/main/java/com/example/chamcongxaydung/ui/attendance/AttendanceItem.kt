package com.example.chamcongxaydung.ui.attendance

data class AttendanceItem(

    val workerId: Int,
    val workerName: String,
    val workerType: String,
    var status: String = "NONE"
)
package com.example.chamcongxaydung.ui.attendance.model

data class WeekDay(
    val dayName: String,
    val dayNumber: String,
    val fullDate: String,
    var isSelected: Boolean = false
)
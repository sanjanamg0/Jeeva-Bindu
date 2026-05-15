package com.example.jeeva_bindu.model

import com.google.firebase.Timestamp

data class EmergencyAlert(
    val id: String = "",
    val hospitalName: String = "",
    val bloodGroupNeeded: String = "",
    val location: String = "",
    val latitude: Double = 0.0,
    val longitude: Double = 0.0,
    val contactPhone: String = "",
    val timestamp: Timestamp = Timestamp.now(),
    val respondersCount: Int = 0,
    val description: String = ""
)

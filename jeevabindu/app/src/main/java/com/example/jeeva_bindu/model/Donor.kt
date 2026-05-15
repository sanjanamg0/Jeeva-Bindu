package com.example.jeeva_bindu.model

import com.google.firebase.Timestamp

data class Donor(
    val uid: String = "",
    val name: String = "",
    val bloodGroup: String = "",
    val age: Int = 0,
    val location: String = "", // Panchayat/Town
    val latitude: Double = 0.0,
    val longitude: Double = 0.0,
    val lastDonationDate: Timestamp? = null,
    val phoneNumber: String = "",
    val isAvailable: Boolean = true
)

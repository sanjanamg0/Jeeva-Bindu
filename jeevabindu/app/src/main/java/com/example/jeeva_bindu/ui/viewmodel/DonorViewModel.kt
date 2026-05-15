package com.example.jeeva_bindu.ui.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.jeeva_bindu.data.FirebaseService
import com.example.jeeva_bindu.model.Donor
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import java.time.temporal.ChronoUnit

class DonorViewModel(private val firebaseService: FirebaseService = FirebaseService()) : ViewModel() {
    private val _currentDonor = MutableStateFlow<Donor?>(null)
    val currentDonor: StateFlow<Donor?> = _currentDonor

    private val _availableDonors = MutableStateFlow<List<Donor>>(emptyList())
    val availableDonors: StateFlow<List<Donor>> = _availableDonors

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    fun checkEligibility(lastDonationDate: Instant?): Long {
        if (lastDonationDate == null) return 0
        val lastDate = LocalDate.ofInstant(lastDonationDate, ZoneId.systemDefault())
        val today = LocalDate.now()
        return ChronoUnit.DAYS.between(lastDate, today)
    }

    fun isEligible(lastDonationDate: Instant?): Boolean {
        return checkEligibility(lastDonationDate) >= 90
    }

    fun fetchAvailableDonors(bloodGroup: String) {
        viewModelScope.launch {
            firebaseService.getAvailableDonors(bloodGroup)
                .catch { e ->
                    Log.e("DonorViewModel", "Error fetching donors", e)
                    _error.value = "Failed to load donors: ${e.message}"
                }
                .collect {
                    _availableDonors.value = it
                    _error.value = null
                }
        }
    }
    
    fun registerDonor(donor: Donor, onSuccess: () -> Unit) {
        viewModelScope.launch {
            try {
                _error.value = null
                firebaseService.registerDonor(donor)
                _currentDonor.value = donor
                onSuccess()
            } catch (e: Exception) {
                Log.e("DonorViewModel", "Registration failed", e)
                _error.value = "Registration failed: ${e.message}. Check your internet or Firebase permissions."
            }
        }
    }
}

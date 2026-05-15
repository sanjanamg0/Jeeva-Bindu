package com.example.jeeva_bindu.ui.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.jeeva_bindu.data.FirebaseService
import com.example.jeeva_bindu.model.EmergencyAlert
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch

class AlertViewModel(private val firebaseService: FirebaseService = FirebaseService()) : ViewModel() {
    private val _alerts = MutableStateFlow<List<EmergencyAlert>>(emptyList())
    val alerts: StateFlow<List<EmergencyAlert>> = _alerts

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    init {
        fetchAlerts()
    }

    private fun fetchAlerts() {
        viewModelScope.launch {
            firebaseService.getEmergencyAlerts()
                .catch { e ->
                    Log.e("AlertViewModel", "Error fetching alerts", e)
                    _error.value = "Failed to load alerts: ${e.message}. Please check your internet connection or Firebase permissions."
                }
                .collect {
                    _alerts.value = it
                    _error.value = null
                }
        }
    }

    fun postAlert(alert: EmergencyAlert) {
        viewModelScope.launch {
            firebaseService.postEmergencyAlert(alert)
        }
    }

    fun respondToAlert(alertId: String) {
        viewModelScope.launch {
            firebaseService.respondToAlert(alertId)
        }
    }
}

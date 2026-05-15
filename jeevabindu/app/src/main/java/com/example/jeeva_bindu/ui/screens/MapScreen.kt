package com.example.jeeva_bindu.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.jeeva_bindu.ui.theme.*
import com.example.jeeva_bindu.ui.viewmodel.AlertViewModel
import com.example.jeeva_bindu.ui.viewmodel.DonorViewModel
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.*

@Composable
fun MapScreen(
    donorViewModel: DonorViewModel,
    alertViewModel: AlertViewModel
) {
    val donors by donorViewModel.availableDonors.collectAsState()
    val alerts by alertViewModel.alerts.collectAsState()
    
    var filterMode by remember { mutableStateOf("All") }
    
    val bangalore = LatLng(12.9716, 77.5946)
    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(bangalore, 11f)
    }

    Box(modifier = Modifier.fillMaxSize()) {
        GoogleMap(
            modifier = Modifier.fillMaxSize(),
            cameraPositionState = cameraPositionState,
            uiSettings = MapUiSettings(zoomControlsEnabled = false)
        ) {
            if (filterMode == "All" || filterMode == "Donors") {
                donors.forEach { donor ->
                    Marker(
                        state = MarkerState(position = LatLng(donor.latitude, donor.longitude)),
                        title = donor.name,
                        snippet = "Blood Group: ${donor.bloodGroup}"
                    )
                }
            }
            
            if (filterMode == "All" || filterMode == "Emergencies") {
                alerts.forEach { alert ->
                    Marker(
                        state = MarkerState(position = LatLng(alert.latitude, alert.longitude)),
                        title = alert.hospitalName,
                        snippet = "Needed: ${alert.bloodGroupNeeded}"
                    )
                }
            }
        }

        // Filter Chips
        Row(
            modifier = Modifier
                .padding(16.dp)
                .align(Alignment.TopCenter)
                .background(CardDark.copy(alpha = 0.9f), androidx.compose.foundation.shape.RoundedCornerShape(24.dp))
                .padding(horizontal = 8.dp, vertical = 4.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            MapFilterChip(label = "All", selected = filterMode == "All", onClick = { filterMode = "All" })
            MapFilterChip(label = "Donors", selected = filterMode == "Donors", onClick = { filterMode = "Donors" })
            MapFilterChip(label = "Emergencies", selected = filterMode == "Emergencies", onClick = { filterMode = "Emergencies" })
        }

        // FAB
        FloatingActionButton(
            onClick = { /* Add something */ },
            modifier = Modifier
                .padding(16.dp)
                .align(Alignment.BottomEnd),
            containerColor = JeevaPurple,
            contentColor = White
        ) {
            Icon(Icons.Default.Add, contentDescription = "Add")
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MapFilterChip(label: String, selected: Boolean, onClick: () -> Unit) {
    FilterChip(
        selected = selected,
        onClick = onClick,
        label = { Text(label, color = if (selected) White else TextGrey) },
        leadingIcon = if (selected) {
            { Icon(Icons.Default.Check, contentDescription = null, modifier = Modifier.size(16.dp), tint = White) }
        } else null,
        colors = FilterChipDefaults.filterChipColors(
            selectedContainerColor = Color(0xFF37363D),
            containerColor = Color.Transparent
        ),
        border = FilterChipDefaults.filterChipBorder(
            borderColor = Color.Transparent,
            selectedBorderColor = Color.Transparent,
            enabled = true,
            selected = selected
        )
    )
}

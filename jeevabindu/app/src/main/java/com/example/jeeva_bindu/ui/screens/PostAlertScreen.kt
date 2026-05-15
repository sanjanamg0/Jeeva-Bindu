package com.example.jeeva_bindu.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import com.example.jeeva_bindu.model.EmergencyAlert
import com.example.jeeva_bindu.ui.components.JeevaInput
import com.example.jeeva_bindu.ui.components.PrimaryButton
import com.example.jeeva_bindu.ui.theme.*
import com.example.jeeva_bindu.ui.viewmodel.AlertViewModel
import com.google.android.gms.location.LocationServices

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PostAlertScreen(
    viewModel: AlertViewModel,
    onPostComplete: () -> Unit
) {
    var hospitalName by remember { mutableStateOf("") }
    var bloodGroup by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var lat by remember { mutableStateOf("") }
    var lng by remember { mutableStateOf("") }

    val context = LocalContext.current
    val fusedLocationClient = remember { LocationServices.getFusedLocationProviderClient(context) }
    
    val locationPermissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) {
            fusedLocationClient.lastLocation.addOnSuccessListener { location ->
                location?.let {
                    lat = it.latitude.toString()
                    lng = it.longitude.toString()
                }
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundDark)
            .padding(24.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            "Post Emergency Blood Alert",
            color = JeevaRed,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        JeevaInput(value = hospitalName, onValueChange = { hospitalName = it }, label = "Hospital Name")

        var expanded by remember { mutableStateOf(false) }
        Box {
            JeevaInput(
                value = bloodGroup,
                onValueChange = {},
                label = "Required Blood Group",
                readOnly = true,
                trailingIcon = {
                    IconButton(onClick = { expanded = true }) {
                        Icon(Icons.Default.ArrowDropDown, contentDescription = null, tint = White)
                    }
                }
            )
            DropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false },
                modifier = Modifier.background(CardDark)
            ) {
                listOf("A+", "A-", "B+", "B-", "O+", "O-", "AB+", "AB-").forEach { group ->
                    DropdownMenuItem(
                        text = { Text(group, color = White) },
                        onClick = {
                            bloodGroup = group
                            expanded = false
                        }
                    )
                }
            }
        }

        JeevaInput(value = phone, onValueChange = { phone = it }, label = "Contact Phone")

        Text(
            "Location Coordinates",
            color = White,
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.padding(top = 8.dp)
        )

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            JeevaInput(value = lat, onValueChange = { lat = it }, label = "Lat", modifier = Modifier.weight(1f))
            JeevaInput(value = lng, onValueChange = { lng = it }, label = "Lng", modifier = Modifier.weight(1f))
        }

        TextButton(
            onClick = {
                if (ContextCompat.checkSelfPermission(context, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED) {
                    fusedLocationClient.lastLocation.addOnSuccessListener { location ->
                        location?.let {
                            lat = it.latitude.toString()
                            lng = it.longitude.toString()
                        }
                    }
                } else {
                    locationPermissionLauncher.launch(Manifest.permission.ACCESS_FINE_LOCATION)
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Use Current Location", color = JeevaPurple)
        }

        Spacer(modifier = Modifier.height(32.dp))

        PrimaryButton(
            text = "SEND BLOOD ALERT",
            containerColor = JeevaDarkRed,
            onClick = {
                val alert = EmergencyAlert(
                    hospitalName = hospitalName,
                    bloodGroupNeeded = bloodGroup,
                    contactPhone = phone,
                    latitude = lat.toDoubleOrNull() ?: 0.0,
                    longitude = lng.toDoubleOrNull() ?: 0.0,
                    location = "Coordinates Provided"
                )
                viewModel.postAlert(alert)
                onPostComplete()
            }
        )
    }
}

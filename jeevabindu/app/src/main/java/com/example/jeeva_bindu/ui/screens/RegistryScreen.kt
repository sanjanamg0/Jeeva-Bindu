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
import com.example.jeeva_bindu.model.Donor
import com.example.jeeva_bindu.ui.components.JeevaInput
import com.example.jeeva_bindu.ui.components.PrimaryButton
import com.example.jeeva_bindu.ui.theme.*
import com.example.jeeva_bindu.ui.viewmodel.DonorViewModel
import com.google.android.gms.location.LocationServices

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegistryScreen(
    viewModel: DonorViewModel,
    onRegistrationComplete: () -> Unit
) {
    var name by remember { mutableStateOf("") }
    var bloodGroup by remember { mutableStateOf("") }
    var age by remember { mutableStateOf("") }
    var town by remember { mutableStateOf("") }
    var lat by remember { mutableStateOf("") }
    var lng by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    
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
            "Register as Donor",
            color = JeevaRed,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        
        JeevaInput(value = name, onValueChange = { name = it }, label = "Full Name")
        
        var expanded by remember { mutableStateOf(false) }
        Box {
            JeevaInput(
                value = bloodGroup,
                onValueChange = {},
                label = "Blood Group",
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

        JeevaInput(value = age, onValueChange = { age = it }, label = "Age")
        JeevaInput(value = town, onValueChange = { town = it }, label = "Town / Panchayat")
        JeevaInput(value = lat, onValueChange = { lat = it }, label = "Latitude")
        JeevaInput(value = lng, onValueChange = { lng = it }, label = "Longitude")
        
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
            Text("Get Current Location", color = JeevaPurple)
        }

        JeevaInput(value = phone, onValueChange = { phone = it }, label = "Phone Number")

        Spacer(modifier = Modifier.height(24.dp))

        PrimaryButton(
            text = "Register",
            onClick = {
                val donor = Donor(
                    uid = "simulated_uid", 
                    name = name,
                    bloodGroup = bloodGroup,
                    age = age.toIntOrNull() ?: 0,
                    location = town,
                    latitude = lat.toDoubleOrNull() ?: 0.0,
                    longitude = lng.toDoubleOrNull() ?: 0.0,
                    phoneNumber = phone
                )
                viewModel.registerDonor(donor, onSuccess = onRegistrationComplete)
            }
        )
    }
}

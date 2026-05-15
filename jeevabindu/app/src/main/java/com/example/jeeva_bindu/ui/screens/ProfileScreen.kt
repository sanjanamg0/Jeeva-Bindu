package com.example.jeeva_bindu.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jeeva_bindu.ui.components.JeevaCard
import com.example.jeeva_bindu.ui.components.StatusChip
import com.example.jeeva_bindu.ui.theme.JeevaGreen
import com.example.jeeva_bindu.ui.theme.JeevaRed
import com.example.jeeva_bindu.ui.viewmodel.DonorViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(viewModel: DonorViewModel) {
    val donor by viewModel.currentDonor.collectAsState()
    val isEligible = donor?.lastDonationDate?.let { viewModel.isEligible(it.toInstant()) } ?: true
    val daysSince = donor?.lastDonationDate?.let { viewModel.checkEligibility(it.toInstant()) } ?: 0

    Scaffold(
        topBar = { TopAppBar(title = { Text("Donor Profile") }) }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            JeevaCard {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = donor?.name ?: "Guest Donor",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Blood Group: ${donor?.bloodGroup ?: "N/A"}",
                        style = MaterialTheme.typography.bodyLarge,
                        color = Color.Gray
                    )
                    
                    Spacer(modifier = Modifier.height(24.dp))
                    
                    StatusChip(
                        text = if (isEligible) "Ready to Donate" else "Recovery Period",
                        isEligible = isEligible
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            JeevaCard {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Eligibility Tracker", fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(8.dp))
                    
                    LinearProgressIndicator(
                        progress = { (daysSince.toFloat() / 90f).coerceIn(0f, 1f) },
                        modifier = Modifier.fillMaxWidth().height(8.dp),
                        color = if (isEligible) JeevaGreen else JeevaRed,
                        trackColor = Color.LightGray,
                        strokeCap = androidx.compose.ui.graphics.StrokeCap.Round
                    )
                    
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = if (isEligible) "You are eligible!" else "${90 - daysSince} days to go",
                            style = MaterialTheme.typography.bodySmall
                        )
                        Text(text = "90 Day Cycle", style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }
    }
}

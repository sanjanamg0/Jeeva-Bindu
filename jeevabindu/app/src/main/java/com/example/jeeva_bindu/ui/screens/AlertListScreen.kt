package com.example.jeeva_bindu.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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
import com.example.jeeva_bindu.model.EmergencyAlert
import com.example.jeeva_bindu.ui.components.JeevaCard
import com.example.jeeva_bindu.ui.theme.JeevaRed
import com.example.jeeva_bindu.ui.theme.JeevaGreen
import com.example.jeeva_bindu.ui.viewmodel.AlertViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AlertListScreen(viewModel: AlertViewModel, onBack: () -> Unit) {
    val alerts by viewModel.alerts.collectAsState()
    val error by viewModel.error.collectAsState()

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Active Blood Alerts", color = JeevaRed, fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color.Transparent)
            )
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding)) {
            error?.let {
                Card(
                    modifier = Modifier.padding(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer)
                ) {
                    Text(
                        text = it,
                        color = MaterialTheme.colorScheme.onErrorContainer,
                        modifier = Modifier.padding(16.dp),
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(alerts) { alert ->
                    AlertItem(alert = alert, onResponse = { viewModel.respondToAlert(alert.id) })
                }
            }
        }
    }
}

@Composable
fun AlertItem(alert: EmergencyAlert, onResponse: () -> Unit) {
    JeevaCard {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "${alert.bloodGroupNeeded} REQUIRED",
                color = JeevaRed,
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp
            )
            Text(
                text = alert.hospitalName,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
            Text(
                text = "Responders: ${alert.respondersCount}",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.LightGray
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                TextButton(onClick = { /* Find Donors */ }) {
                    Text("FIND DONORS", color = Color(0xFF3B82F6))
                }
                
                Button(
                    onClick = onResponse,
                    colors = ButtonDefaults.buttonColors(containerColor = JeevaGreen),
                    shape = androidx.compose.foundation.shape.RoundedCornerShape(20.dp),
                    modifier = Modifier.height(40.dp).padding(horizontal = 16.dp)
                ) {
                    Text("I'M COMING", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

package com.example.jeeva_bindu.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jeeva_bindu.ui.theme.*

@Composable
fun DashboardScreen(
    onRegisterClick: () -> Unit,
    onMapClick: () -> Unit,
    onAlertsClick: () -> Unit,
    onPostAlertClick: () -> Unit,
    eligibilityStatus: String = "READY TO DONATE"
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundDark)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Logo
        Box(
            modifier = Modifier
                .size(120.dp)
                .background(JeevaRed, CircleShape)
        )
        
        Spacer(modifier = Modifier.height(24.dp))
        
        Text(
            text = "Jeeva-Bindu",
            color = JeevaRed,
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "Rapid Response Blood Directory",
            color = Color.White,
            fontSize = 16.sp
        )
        
        Spacer(modifier = Modifier.height(48.dp))
        
        MenuButton(
            text = "Register as Donor",
            color = JeevaPurple,
            onClick = onRegisterClick
        )
        Spacer(modifier = Modifier.height(16.dp))
        MenuButton(
            text = "Find Donors on Map",
            color = Color(0xFF37363D), // Dark Grey
            onClick = onMapClick
        )
        Spacer(modifier = Modifier.height(16.dp))
        MenuButton(
            text = "Active Blood Alerts",
            color = JeevaDarkRed,
            onClick = onAlertsClick
        )
        Spacer(modifier = Modifier.height(16.dp))
        OutlinedMenuButton(
            text = "Post Emergency Alert",
            onClick = onPostAlertClick
        )
        
        Spacer(modifier = Modifier.height(48.dp))
        
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Eligibility: ", color = JeevaGreen, fontSize = 14.sp)
            Text(eligibilityStatus, color = JeevaGreen, fontSize = 14.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun MenuButton(text: String, color: Color, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp),
        colors = ButtonDefaults.buttonColors(containerColor = color),
        shape = androidx.compose.foundation.shape.RoundedCornerShape(28.dp)
    ) {
        Text(text = text, color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Medium)
    }
}

@Composable
fun OutlinedMenuButton(text: String, onClick: () -> Unit) {
    OutlinedButton(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, StrokeGrey),
        shape = androidx.compose.foundation.shape.RoundedCornerShape(28.dp)
    ) {
        Text(text = text, color = JeevaDarkRed, fontSize = 16.sp, fontWeight = FontWeight.Medium)
    }
}

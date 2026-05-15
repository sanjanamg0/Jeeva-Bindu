package com.example.jeeva_bindu.data

import android.util.Log
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage

class MyFirebaseMessagingService : FirebaseMessagingService() {
    override fun onMessageReceived(remoteMessage: RemoteMessage) {
        // High priority data messages are handled here
        remoteMessage.data.let {
            if (it.isNotEmpty()) {
                val title = it["title"] ?: "Blood Alert"
                val body = it["body"] ?: "Emergency blood donation needed!"
                showNotification(title, body)
            }
        }

        remoteMessage.notification?.let {
            showNotification(it.title ?: "Alert", it.body ?: "Details")
        }
    }

    private fun showNotification(title: String, body: String) {
        Log.d("FCM", "Message Received: $title - $body")
        // Logic to show system notification
    }

    override fun onNewToken(token: String) {
        Log.d("FCM", "Refreshed token: $token")
        // Upload token to Firestore for the current user
    }
}

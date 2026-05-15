package com.example.jeeva_bindu.data

import com.example.jeeva_bindu.model.Donor
import com.example.jeeva_bindu.model.EmergencyAlert
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await

class FirebaseService {
    private val firestore by lazy { FirebaseFirestore.getInstance() }
    private val donorsCollection by lazy { firestore.collection("donors") }
    private val alertsCollection by lazy { firestore.collection("alerts") }

    suspend fun registerDonor(donor: Donor) {
        donorsCollection.document(donor.uid).set(donor).await()
    }

    fun getAvailableDonors(bloodGroup: String): Flow<List<Donor>> = callbackFlow {
        val subscription = donorsCollection
            .whereEqualTo("bloodGroup", bloodGroup)
            .whereEqualTo("isAvailable", true)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                val donors = snapshot?.toObjects(Donor::class.java) ?: emptyList()
                trySend(donors)
            }
        awaitClose { subscription.remove() }
    }

    fun getEmergencyAlerts(): Flow<List<EmergencyAlert>> = callbackFlow {
        val subscription = alertsCollection
            .orderBy("timestamp", Query.Direction.DESCENDING)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                val alerts = snapshot?.toObjects(EmergencyAlert::class.java) ?: emptyList()
                trySend(alerts)
            }
        awaitClose { subscription.remove() }
    }

    suspend fun postEmergencyAlert(alert: EmergencyAlert) {
        alertsCollection.add(alert).await()
    }

    suspend fun respondToAlert(alertId: String) {
        val docRef = alertsCollection.document(alertId)
        firestore.runTransaction { transaction ->
            val snapshot = transaction.get(docRef)
            val currentCount = snapshot.getLong("respondersCount") ?: 0
            transaction.update(docRef, "respondersCount", currentCount + 1)
        }.await()
    }
}

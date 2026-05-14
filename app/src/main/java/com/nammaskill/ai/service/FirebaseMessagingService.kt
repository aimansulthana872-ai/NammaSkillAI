package com.nammaskill.ai.service

import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage

class FirebaseMessagingService : FirebaseMessagingService() {
    
    override fun onMessageReceived(remoteMessage: RemoteMessage) {
        remoteMessage.notification?.let {
            val title = it.title ?: "NammaSkill AI"
            val body = it.body ?: "New update available"
            // Handle notification display here
        }
    }
    
    override fun onNewToken(token: String) {
        // Send token to server if needed
    }
}

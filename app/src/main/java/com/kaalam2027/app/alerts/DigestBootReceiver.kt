package com.kaalam2027.app.alerts

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

class DigestBootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent?) {
        if (intent?.action == Intent.ACTION_BOOT_COMPLETED) {
            // Re-schedule 6:30 AM digest, power-cut pre-alerts, and IRCTC 7:45 AM reminders
        }
    }
}

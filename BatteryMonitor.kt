package com.example.hardwareandsensors

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.BatteryManager

class BatteryMonitor(
    private val context: Context,
    private val onBatteryChanged: (level: Int, isCharging: Boolean) -> Unit
) {

    private val batteryReceiver = object : BroadcastReceiver() {
        override fun onReceive(context: Context?, intent: Intent?) {
            intent ?: return

            // Get battery level (0-100)
            val level = intent.getIntExtra("level", -1)
            val scale = intent.getIntExtra("scale", 100)
            val batteryPct = (level * 100 / scale)

            // Check charging status
            val status = intent.getIntExtra("status", -1)
            val isCharging = status == BatteryManager.BATTERY_STATUS_CHARGING ||
                    status == BatteryManager.BATTERY_STATUS_FULL

            // Callback to activity
            onBatteryChanged(batteryPct, isCharging)
        }
    }

    fun register() {
        // Listen for battery changes
        val filter = IntentFilter(Intent.ACTION_BATTERY_CHANGED)
        context.registerReceiver(batteryReceiver, filter)
    }

    fun unregister() {
        context.unregisterReceiver(batteryReceiver)
    }
}

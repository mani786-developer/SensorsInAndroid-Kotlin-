package com.example.hardwareandsensors

import NetworkMonitor
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.snackbar.Snackbar

// Singleton to track battery alert across activities
object BatteryState {
    var lastAlertedLevel: Int = -1 // Tracks last battery % for which snackbar was shown
}
open class BaseActivity : AppCompatActivity() {

    private lateinit var rootView: View

    private var networkSnackbar: Snackbar? = null
    private var batterySnackbar: Snackbar? = null

    private lateinit var networkMonitor: NetworkMonitor
    private lateinit var batteryMonitor: BatteryMonitor

    private var rootReady = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // ✅ SAFE: initialize monitors here
        initNetworkMonitor()
        initBatteryMonitor()
    }

    override fun onPostResume() {
        super.onPostResume()

        // ✅ SAFE: window + layout is now attached
        if (!rootReady) {
            rootView = findViewById(android.R.id.content)
            rootReady = true
        }
    }

    // ---------------- NETWORK ----------------
    private fun initNetworkMonitor() {
        networkMonitor = NetworkMonitor(
            this,
            onAvailable = {
                runOnUiThread { networkSnackbar?.dismiss() }
            },
            onLost = {
                runOnUiThread {
                    if (rootReady && networkSnackbar?.isShown != true) {
                        networkSnackbar = Snackbar.make(
                            rootView,
                            "No Internet Connection",
                            Snackbar.LENGTH_INDEFINITE
                        )
                        networkSnackbar?.show()
                    }
                }
            }
        )
    }

    // ---------------- BATTERY ----------------
    private fun initBatteryMonitor() {
        batteryMonitor = BatteryMonitor(this) { level, isCharging ->
            runOnUiThread {
                if (!rootReady) return@runOnUiThread

                if (!isCharging && level <= 95) {
                    if (BatteryState.lastAlertedLevel == -1 ||
                        level < BatteryState.lastAlertedLevel
                    ) {
                        showBatterySnackbar(level)
                        BatteryState.lastAlertedLevel = level
                    }
                }
            }
        }
    }

    private fun showBatterySnackbar(level: Int) {
        batterySnackbar?.dismiss()
        batterySnackbar = Snackbar.make(
            rootView,
            "Battery Low: $level%",
            Snackbar.LENGTH_SHORT
        )
        batterySnackbar?.duration = 3000
        batterySnackbar?.show()
    }

    // ---------------- LIFECYCLE ----------------
    override fun onStart() {
        super.onStart()
        networkMonitor.register()
        batteryMonitor.register()
    }

    override fun onStop() {
        super.onStop()
        networkMonitor.unregister()
        batteryMonitor.unregister()
    }
}

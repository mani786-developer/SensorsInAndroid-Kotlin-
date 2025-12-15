package com.example.hardwareandsensors

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.snackbar.Snackbar
import androidx.coordinatorlayout.widget.CoordinatorLayout

class BatteryMonitorActivity : AppCompatActivity() {

    private lateinit var batteryMonitor: BatteryMonitor
    private lateinit var tvBatteryStatus: TextView
    private lateinit var rootLayout: CoordinatorLayout
    private var snackbar: Snackbar? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_battery_monitor)

        tvBatteryStatus = findViewById(R.id.tvBatteryStatus)
        rootLayout = findViewById(R.id.rootLayout)
    }

    override fun onStart() {
        super.onStart()

        // Initialize battery monitor
        batteryMonitor = BatteryMonitor(this) { level, isCharging ->
            runOnUiThread {
                val status = if (isCharging) "Charging" else "Not Charging"
                tvBatteryStatus.text = "Battery: $level% ($status)"

                // Show warning if battery < 15%
                if (!isCharging && level < 85) {
                    snackbar = Snackbar.make(
                        rootLayout,
                        "Battery low: $level%",
                        Snackbar.LENGTH_INDEFINITE
                    ).setAction("OK") {}
                    snackbar?.show()
                } else {
                    snackbar?.dismiss()
                }
            }
        }

        batteryMonitor.register()
    }

    override fun onStop() {
        super.onStop()
        batteryMonitor.unregister()
    }
}

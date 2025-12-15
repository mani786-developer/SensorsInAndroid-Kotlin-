package com.example.hardwareandsensors

import NetworkMonitor
import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.snackbar.Snackbar
import androidx.coordinatorlayout.widget.CoordinatorLayout

class NetworkRegisterActivity : AppCompatActivity() {

    private lateinit var networkMonitor: NetworkMonitor
    private lateinit var tvNetworkStatus: TextView
    private lateinit var rootLayout: CoordinatorLayout
    private var snackbar: Snackbar? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_network_monitor)

        tvNetworkStatus = findViewById(R.id.tvTitle)
        rootLayout = findViewById(R.id.rootLayout)
    }

    override fun onStart() {
        super.onStart()

        networkMonitor = NetworkMonitor(
            this,
            onAvailable = {
                runOnUiThread {
                    if (isInternetAvailable()) {
                        tvNetworkStatus.text = "Network Active, Internet is working"
                        snackbar?.dismiss()
                    } else {
                        tvNetworkStatus.text = "Network Active, but no Internet"
                        if (snackbar?.isShown != true) {
                            snackbar = Snackbar.make(
                                rootLayout,
                                "No Internet Access",
                                Snackbar.LENGTH_INDEFINITE
                            )
                            snackbar?.show()
                        }
                    }
                }
            },
            onLost = {
                runOnUiThread {
                    tvNetworkStatus.text = "Network Not Found"
                    if (snackbar?.isShown != true) {
                        snackbar = Snackbar.make(
                            rootLayout,
                            "No Internet Connection",
                            Snackbar.LENGTH_INDEFINITE
                        )
                        snackbar?.show()
                    }
                }
            }
        )

        networkMonitor.register()
    }

    override fun onStop() {
        super.onStop()
        networkMonitor.unregister()
    }

    // ------------------ Check system validated internet ------------------
    private fun isInternetAvailable(): Boolean {
        val cm = getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
        val network = cm.activeNetwork ?: return false
        val capabilities = cm.getNetworkCapabilities(network) ?: return false
        return capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_VALIDATED)
    }
}

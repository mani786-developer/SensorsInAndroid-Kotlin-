package com.example.hardwareandsensors

import android.content.Intent
import android.os.Bundle
import com.google.android.material.button.MaterialButton

class DashboardActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)



        // Buttons
        val btnCameraGPS = findViewById<MaterialButton>(R.id.btnCameraGPS)
        val btn3DCube = findViewById<MaterialButton>(R.id.btn3DCube)
        val btnFeatureX = findViewById<MaterialButton>(R.id.btnFeatureX)
        val btnPlane = findViewById<MaterialButton>(R.id.plane)
        val btnSensor = findViewById<MaterialButton>(R.id.sensor)
        val btnInternet = findViewById<MaterialButton>(R.id.internet)
        val btnBattery = findViewById<MaterialButton>(R.id.battery)

        // Launch activities
        btnCameraGPS.setOnClickListener { startActivity(Intent(this, CameraGPSActivity::class.java)) }
        btn3DCube.setOnClickListener { startActivity(Intent(this, Motion3DActivity::class.java)) }
        btnFeatureX.setOnClickListener { startActivity(Intent(this, GyroBallActivity::class.java)) }
        btnPlane.setOnClickListener { startActivity(Intent(this, PlaneMotionActivity::class.java)) }
        btnSensor.setOnClickListener { startActivity(Intent(this, LightSensorActivity::class.java)) }
        btnInternet.setOnClickListener { startActivity(Intent(this, NetworkRegisterActivity::class.java)) }
        btnBattery.setOnClickListener { startActivity(Intent(this, BatteryMonitorActivity::class.java)) }
    }
}

package com.example.hardwareandsensors

import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.FrameLayout

class GyroBallActivity : BaseActivity(), SensorEventListener {

    private lateinit var sensorManager: SensorManager
    private lateinit var ballView: BallView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)



        // Custom BallView
        ballView = BallView(this)
        val layout = FrameLayout(this)
        layout.addView(ballView)
        setContentView(layout)

        // Set up gyroscope sensor
        sensorManager = getSystemService(SENSOR_SERVICE) as SensorManager
        val gyroSensor = sensorManager.getDefaultSensor(Sensor.TYPE_GYROSCOPE)
        gyroSensor?.let {
            sensorManager.registerListener(this, it, SensorManager.SENSOR_DELAY_GAME)
        }
    }

    override fun onSensorChanged(event: SensorEvent?) {
        event?.let {
            if (it.sensor.type == Sensor.TYPE_GYROSCOPE) {
                val xRotation = it.values[0]  // pitch
                val yRotation = it.values[1]  // roll

                // Update ball rotation
                ballView.updateRotation(-yRotation * 5, -xRotation * 5)
            }
        }
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}

    override fun onPause() {
        super.onPause()
        sensorManager.unregisterListener(this)
    }
}

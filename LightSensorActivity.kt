package com.example.hardwareandsensors

import android.graphics.Color
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class LightSensorActivity : BaseActivity(), SensorEventListener {

    private lateinit var sensorManager: SensorManager
    private var lightSensor: Sensor? = null
    private lateinit var luxTextView: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)



        // Simple layout with TextView
        luxTextView = TextView(this).apply {
            textSize = 24f
            setTextColor(Color.BLACK)
            text = "Current Light: -- lux"
            setPadding(32, 32, 32, 32)
        }
        setContentView(luxTextView)

        // Initialize sensor manager and light sensor
        sensorManager = getSystemService(SENSOR_SERVICE) as SensorManager
        lightSensor = sensorManager.getDefaultSensor(Sensor.TYPE_LIGHT)

        if (lightSensor == null) {
            luxTextView.text = "No Light Sensor detected!"
        }
    }

    override fun onResume() {
        super.onResume()
        // Register sensor listener
        lightSensor?.also { sensor ->
            sensorManager.registerListener(this, sensor, SensorManager.SENSOR_DELAY_UI)
        }
    }

    override fun onPause() {
        super.onPause()
        // Unregister to save battery
        sensorManager.unregisterListener(this)
    }

    override fun onSensorChanged(event: SensorEvent?) {
        if (event == null) return

        if (event.sensor.type == Sensor.TYPE_LIGHT) {
            val lux = event.values[0]

            // Update text
            luxTextView.text = "Current Light: %.1f lux".format(lux)

            // Change background color based on lux
            // Minimum brightness 20% so screen never fully black indoors
            val normalized = ((lux / 100f) + 0.2f).coerceIn(0.2f, 1f)
            val colorValue = (255 * normalized).toInt()
            window.decorView.setBackgroundColor(
                Color.rgb(colorValue, colorValue, colorValue)
            )
        }
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {
        // Not used for this sensor
    }
}

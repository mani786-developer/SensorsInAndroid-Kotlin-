package com.example.hardwareandsensors

import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle

class Motion3DActivity : BaseActivity(), SensorEventListener {

    private lateinit var cubeView: CubeView
    private lateinit var sensorManager: SensorManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)



        cubeView = CubeView(this)
        setContentView(cubeView)

        // Prepare sensors
        sensorManager = getSystemService(SENSOR_SERVICE) as SensorManager
        sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)?.also {
            sensorManager.registerListener(this, it, SensorManager.SENSOR_DELAY_GAME)
        }
//        sensorManager.getDefaultSensor(Sensor.TYPE_GYROSCOPE)?.also {
//            sensorManager.registerListener(this, it, SensorManager.SENSOR_DELAY_GAME)
//        }
    }

    override fun onSensorChanged(event: SensorEvent?) {
        if (event == null) return

        if (event.sensor.type == Sensor.TYPE_ACCELEROMETER) {
            val ax = event.values[0]
            val ay = event.values[1]

            // Move cube only: tilt left/right and forward/backward
            cubeView.updatePosition(-ax * 5, ay * 5)
        }
    }


    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}

    override fun onPause() {
        super.onPause()
        sensorManager.unregisterListener(this)
    }
}

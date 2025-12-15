package com.example.hardwareandsensors

import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class PlaneMotionActivity : BaseActivity(), SensorEventListener {

    private lateinit var planeView: PlaneView
    private lateinit var sensorManager: SensorManager

    private var gyroSensor: Sensor? = null
    private var accelSensor: Sensor? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        planeView = PlaneView(this)
        setContentView(planeView)

        sensorManager = getSystemService(SENSOR_SERVICE) as SensorManager

        gyroSensor = sensorManager.getDefaultSensor(Sensor.TYPE_GYROSCOPE)
        accelSensor = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)
    }

    override fun onResume() {
        super.onResume()
        gyroSensor?.let {
            sensorManager.registerListener(this, it, SensorManager.SENSOR_DELAY_GAME)
        }
        accelSensor?.let {
            sensorManager.registerListener(this, it, SensorManager.SENSOR_DELAY_GAME)
        }
    }

    override fun onPause() {
        super.onPause()
        sensorManager.unregisterListener(this)
    }

    override fun onSensorChanged(event: SensorEvent?) {
        if (event == null) return

        when (event.sensor.type) {

            // Gyroscope rotates plane
            Sensor.TYPE_GYROSCOPE -> {
                val rotationSpeedZ = event.values[2]
                val deltaAngle = Math.toDegrees(rotationSpeedZ.toDouble()).toFloat()
                planeView.rotationAngle += deltaAngle
            }

            // Accelerometer moves plane
            Sensor.TYPE_ACCELEROMETER -> {
                val dx = -event.values[0] * 3f   // left/right
                val dy = event.values[1] * 3f    // up/down
                planeView.updatePosition(dx, dy)
            }
        }
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}
}

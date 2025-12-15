package com.example.hardwareandsensors

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.view.View

class CubeView(context: Context) : View(context) {

    private var offsetX = 0f
    private var offsetY = 0f
    private val size = 100f // smaller cube size

    private val paint = Paint().apply {
        color = Color.BLUE
        strokeWidth = 6f
        style = Paint.Style.STROKE
    }

    // Update position from accelerometer
    fun updatePosition(dx: Float, dy: Float) {
        offsetX += dx
        offsetY += dy

        val maxX = (width / 2f) - size
        val maxY = (height / 2f) - size

        if (offsetX > maxX) offsetX = maxX
        if (offsetX < -maxX) offsetX = -maxX
        if (offsetY > maxY) offsetY = maxY
        if (offsetY < -maxY) offsetY = -maxY

        invalidate()
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        val cx = width / 2f + offsetX
        val cy = height / 2f + offsetY

        // Draw a simple square (cube front view)
        canvas.drawRect(cx - size, cy - size, cx + size, cy + size, paint)
    }
}
package com.example.hardwareandsensors

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.view.View

class BallView(context: Context) : View(context) {

    private val paint = Paint()
    private var offsetX = 0f
    private var offsetY = 0f

    init {
        paint.color = Color.BLACK
        paint.isAntiAlias = true
    }

    fun updateRotation(dx: Float, dy: Float) {
        offsetX += dx
        offsetY += dy
        invalidate() // redraw
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        val centerX = width / 2f
        val centerY = height / 4f
        val radius = 100f

        // Draw main ball
        canvas.save()
        canvas.translate(centerX, centerY)
        canvas.rotate(offsetX)
        canvas.rotate(offsetY)
        canvas.drawCircle(0f, 0f, radius, paint)

        // Draw marker (small white dot on top edge)
        val markerPaint = Paint()
        markerPaint.color = Color.WHITE
        markerPaint.isAntiAlias = true
        canvas.drawCircle(0f, -radius + 10, 10f, markerPaint)

        canvas.restore()
    }

}

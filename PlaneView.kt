package com.example.hardwareandsensors

import android.content.Context
import android.graphics.*
import android.util.AttributeSet
import android.view.View

class PlaneView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null
) : View(context, attrs) {

    private val planeBitmap: Bitmap =
        BitmapFactory.decodeResource(resources, R.drawable.plane)  // your drawable image

    var posX = 300f
    var posY = 300f
    var rotationAngle = 0f   // updated from gyroscope

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        // scale image relative to screen
        val scaledWidth = width / 6f
        val scaledHeight = height / 10f

        val left = posX - scaledWidth / 2
        val top = posY - scaledHeight / 2
        val right = left + scaledWidth
        val bottom = top + scaledHeight

        // rotate around the plane's center
        canvas.save()
        canvas.rotate(rotationAngle, posX, posY)

        canvas.drawBitmap(
            planeBitmap,
            null,
            RectF(left, top, right, bottom),
            null
        )

        canvas.restore()
    }

    fun updatePosition(dx: Float, dy: Float) {
        posX = (posX + dx).coerceIn(0f, width.toFloat())
        posY = (posY + dy).coerceIn(0f, height.toFloat())

        // NEW: Rotate based on movement direction
        if (dx != 0f || dy != 0f) {
            rotationAngle = Math.toDegrees(kotlin.math.atan2(dy, dx).toDouble()).toFloat() + 90f
        }

        invalidate()
    }

}

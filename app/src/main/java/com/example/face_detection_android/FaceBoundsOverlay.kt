package com.example.face_detection_android

import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.RectF
import android.util.AttributeSet
import android.view.View

class FaceBoundsOverlay(context: Context, attrs: AttributeSet?) : View(context, attrs) {
    private val paint = Paint().apply {
        color = 0xFF00FF00.toInt()
        style = Paint.Style.STROKE
        strokeWidth = 8f
    }
    private val faceBounds = mutableListOf<RectF>()

    fun setFaceBounds(bounds: List<RectF>) {
        faceBounds.clear()
        faceBounds.addAll(bounds)
        invalidate()
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        for (bound in faceBounds) {
            canvas.drawRect(bound, paint)
        }
    }
}
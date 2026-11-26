package com.aria.presence

import android.content.Context
import android.graphics.*
import android.os.SystemClock
import android.view.View
import kotlin.math.sin

class HologramView(context: Context) : View(context) {

    private val paint = Paint(Paint.ANTI_ALIAS_FLAG)

    private val purple = Color.parseColor("#B388FF")
    private val light = Color.parseColor("#EAD7FF")
    private val dark = Color.parseColor("#5936A0")

    private val start = SystemClock.uptimeMillis()
    private var reactionUntil = 0L

    fun react() {
        reactionUntil = SystemClock.uptimeMillis() + 1800
        invalidate()
    }

    override fun onDraw(canvas: Canvas) {

        super.onDraw(canvas)

        val now = SystemClock.uptimeMillis()
        val time = (now - start) / 1000f

        val floating = sin(time * 2.5f) * 4f
        val reacting = now < reactionUntil

        canvas.save()

        canvas.scale(width / 140f, height / 220f)
        canvas.translate(0f, floating)

        // Base olografica

        paint.style = Paint.Style.STROKE
        paint.strokeWidth = 2f
        paint.color = purple
        paint.alpha = 150

        canvas.drawOval(22f, 190f, 118f, 210f, paint)
        canvas.drawOval(36f, 194f, 104f, 206f, paint)

        // Capelli

        paint.style = Paint.Style.FILL
        paint.alpha = 230
        paint.color = dark

        canvas.drawRoundRect(
            39f, 17f, 101f, 96f,
            30f, 30f, paint
        )

        // Viso

        paint.color = light

        canvas.drawOval(
            46f, 27f, 94f, 82f, paint
        )

        // Occhi

        paint.color = dark

        val blink = time % 4f < 0.13f

        if (blink) {
            paint.strokeWidth = 2f
            canvas.drawLine(54f, 49f, 64f, 49f, paint)
            canvas.drawLine(76f, 49f, 86f, 49f, paint)
        } else {
            canvas.drawOval(54f, 43f, 64f, 55f, paint)
            canvas.drawOval(76f, 43f, 86f, 55f, paint)
        }

        // Occhiali futuristici

        paint.style = Paint.Style.STROKE
        paint.strokeWidth = 2f
        paint.color = purple

        canvas.drawRoundRect(
            49f, 39f, 68f, 59f, 5f, 5f, paint
        )

        canvas.drawRoundRect(
            72f, 39f, 91f, 59f, 5f, 5f, paint
        )

        canvas.drawLine(68f, 47f, 72f, 47f, paint)

        // Espressione

        canvas.drawArc(
            61f, 57f, 79f, 72f,
            0f, 180f, false, paint
        )

        // Corpo

        paint.style = Paint.Style.FILL
        paint.color = purple

        canvas.drawRoundRect(
            48f, 84f, 92f, 139f,
            12f, 12f, paint
        )

        // Braccia

        paint.strokeWidth = 10f
        paint.strokeCap = Paint.Cap.ROUND

        canvas.drawLine(49f, 93f, 30f, 129f, paint)

        if (reacting) {
            canvas.drawLine(91f, 93f, 112f, 62f, paint)
        } else {
            canvas.drawLine(91f, 93f, 110f, 129f, paint)
        }

        // Gambe

        paint.color = light

        canvas.drawLine(59f, 139f, 54f, 180f, paint)
        canvas.drawLine(81f, 139f, 86f, 180f, paint)

        // Scanline olografiche

        paint.strokeWidth = 1f
        paint.color = light
        paint.alpha = 65

        for (y in 20..180 step 5) {
            canvas.drawLine(
                43f, y.toFloat(),
                97f, y.toFloat(), paint
            )
        }

        // Identificativo

        paint.alpha = 255
        paint.color = purple
        paint.textSize = 10f
        paint.textAlign = Paint.Align.CENTER

        canvas.drawText(
            if (reacting) "CIAO!" else "A.R.I.A.",
            70f, 12f, paint
        )

        canvas.restore()

        // Aggiornamento a circa 30 FPS

        postInvalidateDelayed(33)
    }
}
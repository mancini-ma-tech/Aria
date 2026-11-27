package com.aria.presence

import android.content.Context
import android.graphics.*
import android.os.SystemClock
import android.view.View
import kotlin.math.*

class HologramView(context: Context) : View(context) {

    private val p = Paint(Paint.ANTI_ALIAS_FLAG)
    private val start = SystemClock.uptimeMillis()
    private var reactionUntil = 0L

    private val neon = Color.parseColor("#B388FF")
    private val light = Color.parseColor("#F2DCFF")
    private val hair = Color.parseColor("#7750C7")
    private val jacket = Color.parseColor("#55338F")
    private val shadow = Color.parseColor("#24143F")

    fun react() {
        reactionUntil = SystemClock.uptimeMillis() + 2500
        invalidate()
    }

    private fun fill(color: Int, alpha: Int = 255) {
        p.reset()
        p.isAntiAlias = true
        p.color = color
        p.alpha = alpha
        p.style = Paint.Style.FILL
    }

    private fun line(
        c: Canvas,
        x1: Float, y1: Float,
        x2: Float, y2: Float,
        color: Int, width: Float
    ) {
        fill(color)
        p.strokeWidth = width
        p.strokeCap = Paint.Cap.ROUND
        c.drawLine(x1, y1, x2, y2, p)
    }

    private fun shape(
        c: Canvas,
        color: Int,
        points: FloatArray
    ) {
        val path = Path()
        path.moveTo(points[0], points[1])

        for (i in 2 until points.size step 2) {
            path.lineTo(points[i], points[i + 1])
        }

        path.close()
        fill(color)
        c.drawPath(path, p)
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        val now = SystemClock.uptimeMillis()
        val t = (now - start) / 1000f
        val happy = now < reactionUntil
        val blink = t % 4.5f < 0.12f
        val hover = sin(t * 2f) * 3f
        val boot = (t / 0.8f).coerceIn(0f, 1f)

        canvas.save()
        canvas.scale(width / 140f, height / 220f)

        // Proiettore olografico

        fill(neon, 35)
        canvas.drawOval(12f, 190f, 128f, 213f, p)

        fill(neon, 160)
        p.style = Paint.Style.STROKE
        p.strokeWidth = 1.2f

        canvas.drawOval(18f, 193f, 122f, 210f, p)
        canvas.drawOval(31f, 196f, 109f, 207f, p)

        canvas.drawArc(
            10f, 188f, 130f, 216f,
            t * 80f, 95f, false, p
        )

        // Particelle energetiche

        for (i in 0 until 18) {
            val a = i * 2.4f + t * 0.7f
            val x = 70f + cos(a) * (35f + i % 4 * 5f)
            val y = 190f - ((t * 18f + i * 17f) % 170f)

            fill(neon, 90 + i % 3 * 40)
            canvas.drawCircle(x, y, 0.8f + i % 3 * 0.4f, p)
        }

        canvas.translate(0f, hover)
        canvas.scale(boot, boot, 70f, 195f)

        // Gambe e stivali

        line(canvas, 59f, 137f, 54f, 183f, shadow, 13f)
        line(canvas, 80f, 137f, 86f, 183f, shadow, 13f)

        line(canvas, 55f, 165f, 53f, 187f, jacket, 14f)
        line(canvas, 85f, 165f, 87f, 187f, jacket, 14f)

        fill(hair)
        canvas.drawRoundRect(43f, 181f, 61f, 192f, 4f, 4f, p)
        canvas.drawRoundRect(80f, 181f, 98f, 192f, 4f, 4f, p)

        // Capelli posteriori

        fill(hair)
        canvas.drawRoundRect(37f, 18f, 103f, 91f, 25f, 25f, p)

        // Collo

        fill(light)
        canvas.drawRoundRect(63f, 73f, 77f, 91f, 5f, 5f, p)

        // Giacca oversize

        shape(canvas, jacket, floatArrayOf(
            45f, 86f, 61f, 80f,
            79f, 80f, 95f, 86f,
            101f, 142f, 39f, 142f
        ))

        // Maglietta

        shape(canvas, shadow, floatArrayOf(
            59f, 84f, 81f, 84f,
            83f, 137f, 57f, 137f
        ))

        // Colletto futuristico

        shape(canvas, neon, floatArrayOf(
            45f, 86f, 61f, 80f,
            70f, 104f, 55f, 98f
        ))

        shape(canvas, neon, floatArrayOf(
            95f, 86f, 79f, 80f,
            70f, 104f, 85f, 98f
        ))

        line(canvas, 48f, 116f, 60f, 116f, neon, 1.5f)
        line(canvas, 80f, 116f, 92f, 116f, neon, 1.5f)

        // Braccio sinistro

        line(canvas, 47f, 94f, 32f, 119f, jacket, 15f)
        line(canvas, 32f, 119f, 42f, 138f, jacket, 12f)

        fill(light)
        canvas.drawCircle(43f, 140f, 6f, p)

        // Braccio destro animato

        if (happy) {
            val wave = sin(t * 12f) * 8f

            line(canvas, 93f, 94f, 109f, 110f, jacket, 14f)
            line(canvas, 109f, 110f, 114f + wave, 76f, jacket, 11f)

            fill(light)
            canvas.drawCircle(114f + wave, 73f, 6f, p)
        } else {
            line(canvas, 93f, 94f, 107f, 120f, jacket, 15f)
            line(canvas, 107f, 120f, 98f, 139f, jacket, 12f)

            fill(light)
            canvas.drawCircle(97f, 141f, 6f, p)
        }

        // Viso

        fill(light)
        canvas.drawOval(45f, 27f, 95f, 81f, p)

        // Frangia asimmetrica

        shape(canvas, hair, floatArrayOf(
            39f, 43f, 42f, 23f,
            57f, 13f, 80f, 16f,
            99f, 29f, 97f, 48f,
            84f, 30f, 62f, 43f,
            66f, 29f, 47f, 48f
        ))

        // Riflessi dei capelli

        line(canvas, 49f, 26f, 63f, 20f, neon, 2f)
        line(canvas, 69f, 22f, 83f, 26f, neon, 1.5f)

        // Occhi

        if (blink) {
            line(canvas, 53f, 50f, 64f, 50f, shadow, 2f)
            line(canvas, 76f, 50f, 87f, 50f, shadow, 2f)
        } else {
            fill(shadow)
            canvas.drawOval(54f, 44f, 64f, 56f, p)
            canvas.drawOval(76f, 44f, 86f, 56f, p)

            fill(Color.WHITE)
            canvas.drawCircle(57f, 47f, 2f, p)
            canvas.drawCircle(79f, 47f, 2f, p)
        }

        // Occhiali luminosi

        fill(neon, 55)
        canvas.drawRoundRect(48f, 40f, 68f, 59f, 6f, 6f, p)
        canvas.drawRoundRect(72f, 40f, 92f, 59f, 6f, 6f, p)

        fill(neon)
        p.style = Paint.Style.STROKE
        p.strokeWidth = 2f

        canvas.drawRoundRect(48f, 40f, 68f, 59f, 6f, 6f, p)
        canvas.drawRoundRect(72f, 40f, 92f, 59f, 6f, 6f, p)

        line(canvas, 68f, 47f, 72f, 47f, neon, 2f)

        // Sorriso

        fill(shadow)
        p.style = Paint.Style.STROKE
        p.strokeWidth = 1.8f

        canvas.drawArc(
            61f, 59f, 80f,
            if (happy) 75f else 69f,
            0f, 180f, false, p
        )

        // Emblema sul petto

        fill(neon)
        p.textSize = 9f
        p.textAlign = Paint.Align.CENTER
        p.typeface = Typeface.DEFAULT_BOLD
        canvas.drawText("A", 70f, 119f, p)

        // Scanline animate

        for (i in 0 until 30) {
            val y = 18f + ((i * 6f + t * 12f) % 174f)

            fill(light, 28)
            p.strokeWidth = 0.7f
            canvas.drawLine(43f, y, 97f, y, p)
        }

        // Glitch intermittente

        if (t % 6f < 0.16f) {
            fill(neon, 140)
            canvas.drawRect(25f, 49f, 111f, 51f, p)
            canvas.drawRect(37f, 113f, 120f, 115f, p)
        }

        // Identificativo

        fill(neon)
        p.textSize = 8f
        p.textAlign = Paint.Align.CENTER
        p.typeface = Typeface.MONOSPACE

        canvas.drawText(
            if (happy) "CIAO!" else "A.R.I.A. // ONLINE",
            70f, 9f, p
        )

        canvas.restore()

        if (isShown) {
            postInvalidateDelayed(33)
        }
    }
}

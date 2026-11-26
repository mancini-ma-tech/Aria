package com.aria.presence

import android.app.*
import android.content.Intent
import android.graphics.PixelFormat
import android.os.IBinder
import android.provider.Settings
import android.view.*
import android.widget.Toast
import kotlin.math.abs

class PresenceService : Service() {

    private lateinit var windowManager: WindowManager
    private var hologram: HologramView? = null

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onStartCommand(
        intent: Intent?,
        flags: Int,
        startId: Int
    ): Int {

        if (intent?.action == "STOP") {
            stopSelf()
            return START_NOT_STICKY
        }

        startForeground(1, createNotification())

        if (!Settings.canDrawOverlays(this)) {
            stopSelf()
            return START_NOT_STICKY
        }

        if (hologram == null) {
            materialize()
        }

        return START_NOT_STICKY
    }

    private fun materialize() {

        windowManager = getSystemService(
            WINDOW_SERVICE
        ) as WindowManager

        val avatar = HologramView(this)
        val density = resources.displayMetrics.density

        val params = WindowManager.LayoutParams(
            (140 * density).toInt(),
            (220 * density).toInt(),
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
            PixelFormat.TRANSLUCENT
        )

        params.gravity = Gravity.TOP or Gravity.LEFT
        params.x = 40
        params.y = 250

        var initialX = 0
        var initialY = 0
        var touchX = 0f
        var touchY = 0f
        var moved = false

        avatar.setOnClickListener {
            avatar.react()

            Toast.makeText(
                this,
                "A.R.I.A. online!",
                Toast.LENGTH_SHORT
            ).show()
        }

        avatar.setOnTouchListener { view, event ->

            when (event.actionMasked) {

                MotionEvent.ACTION_DOWN -> {
                    initialX = params.x
                    initialY = params.y
                    touchX = event.rawX
                    touchY = event.rawY
                    moved = false
                    true
                }

                MotionEvent.ACTION_MOVE -> {

                    val dx = event.rawX - touchX
                    val dy = event.rawY - touchY

                    if (abs(dx) > 8 * density ||
                        abs(dy) > 8 * density) {
                        moved = true
                    }

                    if (moved) {
                        params.x = initialX + dx.toInt()
                        params.y = initialY + dy.toInt()

                        windowManager.updateViewLayout(
                            avatar, params
                        )
                    }

                    true
                }

                MotionEvent.ACTION_UP -> {
                    if (!moved) {
                        view.performClick()
                    }
                    true
                }

                MotionEvent.ACTION_CANCEL -> true

                else -> false
            }
        }

        try {
            windowManager.addView(avatar, params)
            hologram = avatar
        } catch (e: RuntimeException) {
            stopSelf()
        }
    }

    private fun createNotification(): Notification {

        val channel = NotificationChannel(
            "aria_presence",
            "A.R.I.A. Presence",
            NotificationManager.IMPORTANCE_LOW
        )

        val manager = getSystemService(
            NOTIFICATION_SERVICE
        ) as NotificationManager

        manager.createNotificationChannel(channel)

        val stopIntent = Intent(
            this, PresenceService::class.java
        ).apply {
            action = "STOP"
        }

        val stopPending = PendingIntent.getService(
            this,
            1,
            stopIntent,
            PendingIntent.FLAG_IMMUTABLE or
                PendingIntent.FLAG_UPDATE_CURRENT
        )

        return Notification.Builder(this, "aria_presence")
            .setContentTitle("A.R.I.A. PRESENCE")
            .setContentText("Sistema olografico attivo")
            .setSmallIcon(android.R.drawable.ic_menu_view)
            .setOngoing(true)
            .addAction(
                android.R.drawable.ic_menu_close_clear_cancel,
                "Disattiva",
                stopPending
            )
            .build()
    }

    override fun onDestroy() {

        hologram?.let {
            windowManager.removeView(it)
        }

        hologram = null

        stopForeground(STOP_FOREGROUND_REMOVE)

        super.onDestroy()
    }
}
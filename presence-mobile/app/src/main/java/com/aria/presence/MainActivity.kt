package com.aria.presence

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.graphics.Color
import android.net.Uri
import android.provider.Settings
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(32, 32, 32, 32)
            setBackgroundColor(Color.parseColor("#100B1F"))
        }

        val title = TextView(this).apply {
            text = "A.R.I.A."
            textSize = 42f
            setTextColor(Color.parseColor("#B388FF"))
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "P R E S E N C E\nPROJECT LYLA"
            textSize = 16f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        val activate = Button(this).apply {
            text = "MATERIALIZZA ARIA"

            setOnClickListener {
                if (!Settings.canDrawOverlays(this@MainActivity)) {
                    val intent = Intent(
                        Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                        Uri.parse("package:$packageName")
                    )
                    startActivity(intent)
                } else {
                    startForegroundService(
                        Intent(
                            this@MainActivity,
                            PresenceService::class.java
                        )
                    )
                    finish()
                }
            }
        }

        val deactivate = Button(this).apply {
            text = "DISATTIVA PRESENCE"

            setOnClickListener {
                stopService(
                    Intent(
                        this@MainActivity,
                        PresenceService::class.java
                    )
                )
            }
        }

        layout.addView(title)
        layout.addView(subtitle)
        layout.addView(activate)
        layout.addView(deactivate)

        setContentView(layout)
    }
}
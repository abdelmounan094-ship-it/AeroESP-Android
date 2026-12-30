
package com.aero.overlay

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {

    private var enabled = false
    private lateinit var status: TextView
    private lateinit var toggle: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(28, 28, 28, 28)
            setBackgroundColor(Color.rgb(12, 16, 28))
        }

        val title = TextView(this).apply {
            text = "AERO ESP"
            textSize = 30f
            setTextColor(Color.rgb(0, 220, 255))
            gravity = Gravity.CENTER
        }

        status = TextView(this).apply {
            text = "STATUS: DISABLED"
            textSize = 16f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        toggle = Button(this).apply {
            text = "ENABLE"
            setOnClickListener { toggleFeature() }
        }

        root.addView(title)
        root.addView(status)
        root.addView(toggle)

        setContentView(root)
    }

    private fun toggleFeature() {
        enabled = !enabled

        status.text = if (enabled) {
            "STATUS: ENABLED"
        } else {
            "STATUS: DISABLED"
        }

        toggle.text = if (enabled) "DISABLE" else "ENABLE"
    }
}

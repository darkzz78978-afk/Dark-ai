
package com.darkai.assistant

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.View
import android.widget.*

class MainActivity : Activity() {

    private val cyan = Color.rgb(0, 229, 255)
    private val purple = Color.rgb(168, 85, 247)
    private val dark = Color.rgb(5, 0, 10)
    private val panel = Color.rgb(22, 17, 32)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = dark
        window.navigationBarColor = dark
        showHome()
    }

    private fun dp(value: Int): Int =
        (value * resources.displayMetrics.density).toInt()

    private fun text(
        value: String,
        size: Float,
        color: Int,
        bold: Boolean = false
    ): TextView {
        return TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            if (bold) setTypeface(null, Typeface.BOLD)
        }
    }

    private fun showHome() {
        val scroll = ScrollView(this)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(18), dp(24), dp(18), dp(30))
            setBackgroundColor(dark)
        }

        root.addView(text("DARK AI", 34f, cyan, true))
        root.addView(text(
            "YOUR PERSONAL AI ASSISTANT", 14f, Color.WHITE
        ).apply {
            setPadding(0, dp(5), 0, dp(28))
        })

        root.addView(text("Welcome back 👋", 23f, Color.WHITE))
        root.addView(text(
            "What can I help you with today?", 16f,
            Color.LTGRAY
        ).apply {
            setPadding(0, dp(10), 0, dp(22))
        })

        val features = listOf(
            Triple("✦  AI Assistant", "Ask questions, code and create",
                "AI Assistant"),
            Triple("⌨  Spell Check", "Correct your messages as you type",
                "Spell Check"),
            Triple("🏦  Bank Monitor", "Organise your bank notifications",
                "Bank Monitor"),
            Triple("◇  Budget", "Track your GYD and USD spending",
                "Budget"),
            Triple("⚡  Background Service", "Manage your assistant service",
                "Background Service"),
            Triple("⚙  Settings", "Manage your DARK AI preferences",
                "Settings")
        )

        features.forEach { feature ->
            val card = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(dp(18), dp(17), dp(18), dp(17))
                background = GradientDrawable().apply {
                    setColor(panel)
                    cornerRadius = dp(17).toFloat()
                    setStroke(dp(1), Color.rgb(65, 35, 85))
                }
                isClickable = true
                isFocusable = true
            }

            card.addView(text(feature.first, 21f, cyan, true))
            card.addView(text(
                feature.second, 14f, Color.LTGRAY
            ).apply {
                setPadding(0, dp(10), 0, 0)
            })

            card.setOnClickListener {
                showPage(feature.third)
            }

            root.addView(card, LinearLayout.LayoutParams(
                -1, -2
            ).apply {
                bottomMargin = dp(12)
            })
        }

        val ask = EditText(this).apply {
            hint = "Ask DARK AI anything..."
            setHintTextColor(Color.GRAY)
            setTextColor(Color.WHITE)
            textSize = 16f
            setPadding(dp(14), dp(14), dp(14), dp(14))
            background = GradientDrawable().apply {
                setColor(panel)
                cornerRadius = dp(12).toFloat()
            }
        }

        root.addView(ask, LinearLayout.LayoutParams(-1, dp(55))
            .apply { topMargin = dp(14) })

        val button = Button(this).apply {
            text = "ASK DARK AI"
            textSize = 16f
            setTextColor(dark)
            background = GradientDrawable().apply {
                setColor(cyan)
                cornerRadius = dp(12).toFloat()
            }
            setOnClickListener {
                showPage("AI Assistant")
            }
        }

        root.addView(button, LinearLayout.LayoutParams(
            -1, dp(58)
        ).apply { topMargin = dp(5) })

        scroll.addView(root)
        setContentView(scroll)
    }

    private fun showPage(name: String) {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.TOP
            setPadding(dp(20), dp(35), dp(20), dp(20))
            setBackgroundColor(dark)
        }

        val back = Button(this).apply {
            text = "← BACK"
            setTextColor(cyan)
            setBackgroundColor(Color.TRANSPARENT)
            setOnClickListener { showHome() }
        }

        root.addView(back)
        root.addView(text(name, 29f, cyan, true).apply {
            setPadding(0, dp(30), 0, dp(15))
        })

        root.addView(text(
            "Welcome to $name",
            18f, Color.WHITE
        ))

        root.addView(text(
            "Your DARK AI $name section is ready for setup.",
            15f, Color.LTGRAY
        ).apply {
            setPadding(0, dp(15), 0, dp(20))
        })

        if (name == "AI Assistant") {
            val input = EditText(this).apply {
                hint = "Type your question..."
                setTextColor(Color.WHITE)
                setHintTextColor(Color.GRAY)
                background = GradientDrawable().apply {
                    setColor(panel)
                    cornerRadius = dp(12).toFloat()
                }
                setPadding(dp(15), dp(15), dp(15), dp(15))
            }
            root.addView(input)
        }

        setContentView(root)
    }
}

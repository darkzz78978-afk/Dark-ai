
package com.darkai.assistant

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    private val cyan = Color.rgb(0, 229, 255)
    private val purple = Color.rgb(168, 85, 247)
    private val dark = Color.rgb(5, 0, 10)

    private lateinit var content: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        showHome()
    }

    private fun showHome() {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(dark)
            setPadding(20, 30, 20, 20)
        }

        val scroll = ScrollView(this)
        content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }

        val header = TextView(this).apply {
            text = "DARK AI"
            textSize = 30f
            setTextColor(cyan)
            typeface = Typeface.DEFAULT_BOLD
        }

        content.addView(header)

        content.addView(label("YOUR PERSONAL AI ASSISTANT"))
        content.addView(space())

        content.addView(label("Welcome back 👋"))
        content.addView(label("What can I help you with today?"))

        content.addView(space())

        content.addView(feature("✦  AI Assistant", "Ask questions, code and create"))
        content.addView(feature("⌨  Spell Check", "Correct your messages as you type"))
        content.addView(feature("🏦  Bank Monitor", "Organise your bank notifications"))
        content.addView(feature("◈  Budget", "Track your GYD and USD spending"))
        content.addView(feature("⚡  Background Service", "Manage your assistant service"))
        content.addView(feature("⚙  Settings", "Manage your DARK AI preferences"))

        content.addView(space())

        val chat = EditText(this).apply {
            hint = "Ask DARK AI anything..."
            setHintTextColor(Color.GRAY)
            setTextColor(Color.WHITE)
            textSize = 15f
            setPadding(15, 15, 15, 15)
            setBackgroundColor(Color.rgb(25, 20, 35))
        }

        content.addView(chat)

        val send = Button(this).apply {
            text = "ASK DARK AI"
            setTextColor(Color.BLACK)
            setBackgroundColor(cyan)
            setOnClickListener {
                Toast.makeText(
                    this@MainActivity,
                    "AI connection will be added next!",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        content.addView(send)

        scroll.addView(content)
        root.addView(
            scroll,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                0,
                1f
            )
        )

        setContentView(root)
    }

    private fun label(value: String): TextView {
        return TextView(this).apply {
            text = value
            textSize = 15f
            setTextColor(Color.WHITE)
            setPadding(0, 10, 0, 10)
        }
    }

    private fun space(): TextView {
        return TextView(this).apply {
            text = ""
            height = 20
        }
    }

    private fun feature(title: String, subtitle: String): LinearLayout {
        val card = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(16, 15, 16, 15)
            setBackgroundColor(Color.rgb(22, 17, 32))
        }

        val heading = label(title).apply {
            textSize = 18f
            setTextColor(cyan)
            typeface = Typeface.DEFAULT_BOLD
        }

        val description = label(subtitle).apply {
            textSize = 13f
            setTextColor(Color.LTGRAY)
        }

        card.addView(heading)
        card.addView(description)

        val params = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )
        params.bottomMargin = 12
        card.layoutParams = params

        return card
    }
}


package com.amirking.ostadquran

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.view.View
import android.widget.*
import android.content.Intent
import android.net.Uri

class MainActivity : Activity() {

    private val green = Color.rgb(0, 105, 75)
    private val gold = Color.rgb(210, 170, 75)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = green
        window.navigationBarColor = green

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(20, 28, 20, 20)
            setBackgroundColor(Color.rgb(247, 249, 246))
            layoutDirection = View.LAYOUT_DIRECTION_RTL
        }

        val scroll = ScrollView(this)
        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            layoutDirection = View.LAYOUT_DIRECTION_RTL
        }

        fun addText(text: String, size: Float, color: Int) {
            val view = TextView(this).apply {
                this.text = text
                textSize = size
                setTextColor(color)
                gravity = Gravity.CENTER
                setPadding(8, 14, 8, 14)
            }
            content.addView(view)
        }

        fun addButton(title: String, action: () -> Unit) {
            val button = Button(this).apply {
                text = title
                textSize = 17f
                setTextColor(Color.WHITE)
                setBackgroundColor(green)
                setOnClickListener { action() }
            }
            content.addView(
                button,
                LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    62
                ).apply {
                    setMargins(4, 7, 4, 7)
                }
            )
        }

        addText("📖 استاد قرآن هوشمند", 25f, green)
        addText("amir\$\$\$king", 19f, gold)
        addText("به برنامه قرآنی خود خوش آمدید", 17f, Color.DKGRAY)

        addButton("📖 قرآن کریم") {
            Toast.makeText(this, "بخش قرآن در حال آماده‌سازی است", Toast.LENGTH_SHORT).show()
        }

        addButton("🎧 صوت و تلاوت") {
            Toast.makeText(this, "بخش صوت در حال آماده‌سازی است", Toast.LENGTH_SHORT).show()
        }

        addButton("🏆 آزمون و مسابقه حفظ") {
            Toast.makeText(this, "بخش آزمون در حال آماده‌سازی است", Toast.LENGTH_SHORT).show()
        }

        addButton("🎙️ آزمون هوشمند تلاوت") {
            Toast.makeText(this, "بخش تشخیص تلاوت در حال آماده‌سازی است", Toast.LENGTH_SHORT).show()
        }

        addButton("🛟 پشتیبان آفلاین") {
            Toast.makeText(this, "پشتیبان برنامه در حال آماده‌سازی است", Toast.LENGTH_SHORT).show()
        }

        addButton("📞 پشتیبانی تلگرام") {
            startActivity(
                Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse("https://t.me/ad_member0")
                )
            )
        }

        addText("نسخه ۱.۰ | توسعه‌دهنده: amir\$\$\$king", 13f, Color.GRAY)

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
}

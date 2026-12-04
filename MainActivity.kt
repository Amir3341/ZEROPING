package com.zeroping.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.view.ViewGroup
import android.widget.*
import java.net.InetSocketAddress
import java.net.Socket
import kotlin.concurrent.thread

class MainActivity : Activity() {
    private val green = Color.rgb(57, 255, 136)
    private val servers = listOf("Germany" to "1.1.1.1", "USA" to "8.8.8.8", "UK" to "9.9.9.9")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = Color.rgb(8, 12, 10)
        window.navigationBarColor = Color.BLACK
        val root = LinearLayout(this).apply { orientation = 1; gravity = Gravity.CENTER_HORIZONTAL; setPadding(24, 36, 24, 24); setBackgroundColor(Color.rgb(8, 12, 10)) }
        fun label(text: String, size: Float, color: Int = Color.WHITE) = TextView(this).apply { this.text = text; textSize = size; setTextColor(color); gravity = Gravity.CENTER; setPadding(8, 12, 8, 12) }
        root.addView(label("ZERO\u200bPING", 32f, green))
        root.addView(label("SMART NETWORK TEST", 12f, Color.LTGRAY))
        val status = label("●  DISCONNECTED", 18f, Color.LTGRAY)
        root.addView(status)
        val connect = Button(this).apply { text = "CONNECT"; textSize = 20f; setTextColor(Color.BLACK); setBackgroundColor(green) }
        root.addView(connect, LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 64).apply { setMargins(0, 24, 0, 20) })
        root.addView(label("AVAILABLE LOCATIONS", 16f, green))
        val results = LinearLayout(this).apply { orientation = 1 }
        root.addView(results)
        servers.forEach { (name, host) ->
            val line = label("$name     Tap to test", 16f)
            line.setOnClickListener { testHost(host, line) }
            results.addView(line)
        }
        val config = EditText(this).apply { hint = "Paste your config (VLESS / VMess / ...)"; setHintTextColor(Color.GRAY); setTextColor(Color.WHITE); setBackgroundColor(Color.rgb(25, 32, 28)) }
        root.addView(config, LinearLayout.LayoutParams(-1, 110).apply { setMargins(0, 22, 0, 8) })
        val add = Button(this).apply { text = "SAVE CONFIG"; setOnClickListener { val value = config.text.toString().trim(); Toast.makeText(this@MainActivity, if (value.isEmpty()) "Paste a config first" else "Config saved for this session only (not connected)", Toast.LENGTH_LONG).show() } }
        root.addView(add)
        connect.setOnClickListener { status.text = "●  DEMO ONLY — VPN NOT CONNECTED"; status.setTextColor(Color.YELLOW); Toast.makeText(this, "A real VPN core and active server are not configured yet", Toast.LENGTH_LONG).show() }
        setContentView(root)
    }
    private fun testHost(host: String, view: TextView) {
        view.text = "$host  testing..."
        thread {
            val start = System.currentTimeMillis()
            val result = try { Socket().use { it.connect(InetSocketAddress(host, 443), 2500) }; "TCP ${System.currentTimeMillis() - start} ms" } catch (_: Exception) { "Unavailable" }
            runOnUiThread { view.text = "$host   $result" }
        }
    }
}

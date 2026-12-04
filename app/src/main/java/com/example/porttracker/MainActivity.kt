package com.example.porttracker

import android.app.Activity
import android.os.Bundle
import android.graphics.Typeface
import android.widget.*
import java.net.InetAddress
import java.net.InetSocketAddress
import java.net.Socket
import java.util.concurrent.Executors

class MainActivity : Activity() {
    private val executor = Executors.newSingleThreadExecutor()
    private lateinit var hostInput: EditText
    private lateinit var result: TextView
    private lateinit var scanButton: Button
    private val ports = listOf(
        21 to "FTP", 22 to "SSH", 25 to "SMTP", 53 to "DNS",
        80 to "HTTP", 110 to "POP3", 143 to "IMAP",
        443 to "HTTPS", 3306 to "MySQL", 5432 to "PostgreSQL",
        8080 to "HTTP-Alt", 8443 to "HTTPS-Alt"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val pad = (18 * resources.displayMetrics.density).toInt()
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(pad, pad, pad, pad)
            setBackgroundColor(0xFF101827.toInt())
        }
        fun label(text: String, size: Float, color: Int, bold: Boolean = false) =
            TextView(this).apply {
                this.text = text
                textSize = size
                setTextColor(color)
                if (bold) setTypeface(null, Typeface.BOLD)
            }

        layout.addView(label("PORT TRACKER", 25f, 0xFFFFFFFF.toInt(), true))
        layout.addView(label("Pemeriksaan TCP untuk host yang Anda miliki atau punya izin untuk uji.", 14f, 0xFFB8C5D8.toInt()))
        hostInput = EditText(this).apply {
            hint = "Hostname / IP, contoh: example.com atau 192.168.1.1"
            setSingleLine(true)
            setTextColor(0xFFFFFFFF.toInt())
            setHintTextColor(0xFF9AA9BD.toInt())
            setPadding(12, 8, 12, 8)
        }
        layout.addView(hostInput)
        scanButton = Button(this).apply { text = "MULAI CEK PORT" }
        layout.addView(scanButton)
        layout.addView(label("PORT YANG DIPERIKSA", 13f, 0xFF70D6C3.toInt(), true))
        layout.addView(label(ports.joinToString("  •  ") { "${it.first} ${it.second}" }, 12f, 0xFFB8C5D8.toInt()))
        val scroll = ScrollView(this)
        result = label("Hasil pemeriksaan akan muncul di sini.", 14f, 0xFFFFFFFF.toInt())
        result.setPadding(0, pad, 0, pad)
        scroll.addView(result)
        layout.addView(scroll, LinearLayout.LayoutParams(-1, 0, 1f))
        setContentView(layout)

        scanButton.setOnClickListener {
            val host = hostInput.text.toString().trim()
            if (!validHost(host)) {
                Toast.makeText(this, "Masukkan hostname atau alamat IP yang valid.", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }
            scanButton.isEnabled = false
            result.text = "Memeriksa $host ...\nHanya port umum yang tercantum di atas yang diuji."
            executor.execute {
                val output = StringBuilder()
                try {
                    val address = InetAddress.getByName(host)
                    output.append("Host: $host\nIP: ${address.hostAddress}\n\n")
                    for ((port, service) in ports) {
                        val status = try {
                            Socket().use { socket ->
                                socket.connect(InetSocketAddress(address, port), 1200)
                            }
                            "OPEN"
                        } catch (_: Exception) {
                            "CLOSED / FILTERED"
                        }
                        output.append("$port/$service  —  $status\n")
                    }
                } catch (e: Exception) {
                    output.append("Gagal menyelesaikan host: ${e.message ?: "periksa koneksi dan hostname"}")
                }
                runOnUiThread {
                    result.text = output.toString()
                    scanButton.isEnabled = true
                }
            }
        }
    }

    private fun validHost(host: String): Boolean {
        if (host.isBlank() || host.length > 253 || host.contains("://") ||
            host.contains("/") || host.contains(" ") || host.contains(":")) return false
        return host.matches(Regex("^[A-Za-z0-9.-]+$"))
    }

    override fun onDestroy() {
        executor.shutdownNow()
        super.onDestroy()
    }
}

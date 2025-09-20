package com.example.hulk_game_v2_194350

import android.os.Bundle
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.appcompat.app.AppCompatActivity

class DemoActivity : AppCompatActivity() {

    private lateinit var webviewTrailer: WebView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_demo)

        webviewTrailer = findViewById(R.id.webviewTrailer)

        // URL del video de YouTube en formato embebido
        val videoUrl =
            "<iframe width=\"100%\" height=\"100%\" src=\"https://youtu.be/oMl-VLSzoJs?si=tq4K95xgFAUhuI4E\" frameborder=\"0\" allowfullscreen></iframe>"

        // Configuración del WebView
        webviewTrailer.settings.javaScriptEnabled = true
        webviewTrailer.settings.loadWithOverviewMode = true
        webviewTrailer.settings.useWideViewPort = true
        webviewTrailer.webViewClient = WebViewClient()

        // Cargar el video
        webviewTrailer.loadData(videoUrl, "text/html", "utf-8")
    }
}
package com.example.sample4_10

import android.os.Bundle
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        var web1: WebView = findViewById(R.id.web)
        web1.webViewClient = WebViewClient()
        web1.loadUrl("https://www.google.co.kr")
        web1.settings.javaScriptEnabled = true

        // button 이벤트 처리
//        val info_btn = findViewById<Button>(R.id.info)
//        info_btn.setOnClickListener {
//            // 버튼이 클릭되었을 때 처리되는 내용
//            web1.goBack()
//        }

        val info_btn = findViewById<Button>(R.id.info)
        info_btn.setOnClickListener {
            web1.loadUrl("https://topis.seoul.go.kr")
        }

        val job_btn = findViewById<Button>(R.id.job)
        job_btn.setOnClickListener {
            web1.loadUrl("https://m.work.go.kr")
        }

        val weather_btn = findViewById<Button>(R.id.weather)
        job_btn.setOnClickListener {
            web1.loadUrl("https://www.weather.go.kr/m/index.do")
        }

        val map_btn = findViewById<Button>(R.id.map)
        job_btn.setOnClickListener {
            web1.loadUrl("https://www.google.co.kr/maps")
        }

        val prev_btn = findViewById<Button>(R.id.prev)
        prev_btn.setOnClickListener {
            web1.goBack()
        }

        val reload_btn = findViewById<Button>(R.id.reload)
        reload_btn.setOnClickListener {
            web1.reload()
        }

        val next_btn = findViewById<Button>(R.id.next)
        next_btn.setOnClickListener {
            web1.goForward()  // foward이용해서 다음 페이지로
        }

    }
}
package com.krishnaparekh.salesapp

import android.os.Bundle
import android.graphics.Color
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT))  // light icons on the indigo header
        val data = parseSales(assets.open("summary.json").bufferedReader().use { it.readText() })
        setContent { SalesApp(data) }
    }
}

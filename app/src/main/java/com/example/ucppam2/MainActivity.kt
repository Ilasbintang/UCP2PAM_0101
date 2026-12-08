package com.example.ucppam2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.ucppam2.navigation.HostNavigasi
import com.example.ucppam2.navigation.Rute
import com.example.ucppam2.repositori.AplikasiTernak
import com.example.ucppam2.ui.theme.UcpPam2Theme
import com.example.ucppam2.ui.theme.UcpPam2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val app = application as AplikasiTernak
        // Auto-login: jika token sudah ada, langsung ke Home
        val start = if (app.container.tokenManager.getToken() == null) Rute.LOGIN else Rute.HOME

        setContent {
            UcpPam2Theme {
                HostNavigasi(startDestination = start)
            }
        }
    }
}
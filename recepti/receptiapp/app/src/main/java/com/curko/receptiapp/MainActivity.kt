package com.curko.receptiapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.curko.receptiapp.curko.ui.navigation.AppNavigation
import com.curko.receptiapp.ui.theme.ReceptiappTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ReceptiappTheme {
                // Get the application instance
                val receptiApplication = application as ReceptiApplication
                AppNavigation(application = receptiApplication)
            }
        }
    }
}
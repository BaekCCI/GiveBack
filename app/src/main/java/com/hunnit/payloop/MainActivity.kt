package com.hunnit.payloop

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.hunnit.payloop.core.designsystem.theme.PayLoopTheme
import com.hunnit.payloop.navigation.PayLoopApp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PayLoopTheme {
                PayLoopApp()
            }
        }
    }
}

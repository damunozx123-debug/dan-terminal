package com.dan.terminal

import android.os.Bundle
import android.graphics.Color
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.dan.terminal.di.LocalAppContainer
import com.dan.terminal.navigation.DanNavHost
import com.dan.terminal.ui.theme.DanTerminalTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val container = (application as DanTerminalApp).container

        val appearance = getSharedPreferences("appearance", MODE_PRIVATE)

        setContent {
            var midnightCircuit by remember {
                mutableStateOf(appearance.getBoolean("midnight_circuit", false))
            }
            LaunchedEffect(midnightCircuit) {
                if (midnightCircuit) {
                    enableEdgeToEdge(
                        statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
                        navigationBarStyle = SystemBarStyle.dark(Color.TRANSPARENT)
                    )
                } else {
                    enableEdgeToEdge()
                }
            }
            CompositionLocalProvider(LocalAppContainer provides container) {
                DanTerminalTheme(midnightCircuit = midnightCircuit) {
                    val background = MaterialTheme.colorScheme.background
                    Surface(modifier = Modifier.fillMaxSize(), color = background) {
                        DanNavHost(
                            midnightCircuit = midnightCircuit,
                            onMidnightCircuitChange = { enabled ->
                                midnightCircuit = enabled
                                appearance.edit().putBoolean("midnight_circuit", enabled).apply()
                            }
                        )
                    }
                }
            }
        }
    }

    override fun onResume() {
        super.onResume()
        val container = (application as DanTerminalApp).container
        container.shizukuManager.refresh()
        container.accessCoordinator.verifyPending()
    }
}

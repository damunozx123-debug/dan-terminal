package com.dan.terminal.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import com.dan.terminal.R
import androidx.compose.ui.unit.dp
import com.dan.terminal.di.LocalAppContainer

@Composable
fun HomeScreen(
    onBluetooth: () -> Unit,
    onShizuku: () -> Unit,
    onTermux: () -> Unit,
    midnightCircuit: Boolean,
    onMidnightCircuitChange: (Boolean) -> Unit
) {
    val container = LocalAppContainer.current
    val shizuku by container.shizukuManager.state.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .windowInsetsPadding(WindowInsets.safeDrawing)
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("DAN Terminal", style = MaterialTheme.typography.headlineMedium)
        Text("M0 + M1 baseline", style = MaterialTheme.typography.bodyMedium)
        Card(modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier.fillMaxWidth().toggleable(
                    value = midnightCircuit,
                    role = Role.Switch,
                    onValueChange = onMidnightCircuitChange
                ).padding(12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        stringResource(R.string.appearance_midnight_circuit),
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text(
                        stringResource(
                            if (midnightCircuit) R.string.appearance_midnight_circuit_on
                            else R.string.appearance_midnight_circuit_off
                        ),
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
                Switch(checked = midnightCircuit, onCheckedChange = null)
            }
        }
        StatusCard(
            title = "Shizuku",
            value = when {
                shizuku.ready -> "Ready (v${shizuku.version})"
                shizuku.binderAlive -> "Binder alive, permission missing"
                else -> "Not running"
            }
        )
        StatusCard("Termux", if (container.termuxBridge.isInstalled()) "Installed" else "Not installed")
        StatusCard("Bluetooth", if (container.bleScanner.isBluetoothEnabled) "Enabled" else "Disabled")

        Button(onClick = onBluetooth, modifier = Modifier.fillMaxWidth()) {
            Text("Bluetooth / BLE / GATT")
        }
        Button(onClick = onShizuku, modifier = Modifier.fillMaxWidth()) {
            Text("Shizuku privilege broker")
        }
        Button(onClick = onTermux, modifier = Modifier.fillMaxWidth()) {
            Text("Termux runtime bootstrap")
        }
    }
}

@Composable
private fun StatusCard(title: String, value: String) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium)
            Text(value, style = MaterialTheme.typography.bodyMedium)
        }
    }
}

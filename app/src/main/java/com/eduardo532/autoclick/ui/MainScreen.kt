package com.eduardo532.autoclick.ui

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.provider.Settings
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.eduardo532.autoclick.MainViewModel

// --- Pantalla Principal ---

@Composable
fun MainScreen(viewModel: MainViewModel) {
    val context = LocalContext.current
    val hasOverlayPermission by viewModel.hasOverlayPermission.collectAsState()
    val isServiceRunning by viewModel.isServiceRunning.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // --- Controles de Servicio ---

        if (!hasOverlayPermission) {
            Button(onClick = { requestOverlayPermission(context) }) {
                Text(text = "Otorgar Permiso de Superposición")
            }
        } else {
            Button(onClick = { openAccessibilitySettings(context) }) {
                Text(
                    text = if (isServiceRunning) "AutoClicker Activo (Ajustes)" else "Iniciar AutoClicker"
                )
            }
        }

        // --- Estado de la App ---

        Text(
            text = if (isServiceRunning) "El servicio se está ejecutando" else "Servicio detenido",
            color = if (isServiceRunning) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error,
            modifier = Modifier.padding(top = 16.dp)
        )
    }
}

// --- Navegación del Sistema ---

private fun requestOverlayPermission(context: Context) {
    val intent = Intent(
        Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
        Uri.parse("package:${context.packageName}")
    )
    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    context.startActivity(intent)
}

private fun openAccessibilitySettings(context: Context) {
    val intent = Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)
    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    context.startActivity(intent)
}
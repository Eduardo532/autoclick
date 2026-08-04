package com.eduardo532.autoclick.ui

import android.content.Intent
import android.provider.Settings
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.eduardo532.autoclick.MainViewModel

// --- Interfaz Principal ---

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(viewModel: MainViewModel) {
    val context = LocalContext.current
    val hasOverlay by viewModel.hasOverlayPermission.collectAsState()
    val hasAccessibility by viewModel.hasAccessibilityPermission.collectAsState()
    val allPermissionsGranted = hasOverlay && hasAccessibility

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("AutoClicker") }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            // --- Tarjetas de Permisos ---

            PermissionStatusCard(
                title = "Permiso de Superposición",
                isGranted = hasOverlay,
                onClickAction = {
                    val intent = Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION)
                    context.startActivity(intent)
                }
            )

            PermissionStatusCard(
                title = "Servicio de Accesibilidad",
                isGranted = hasAccessibility,
                onClickAction = {
                    val intent = Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)
                    context.startActivity(intent)
                }
            )

            Spacer(modifier = Modifier.weight(1f))

            // --- Control Principal ---

            Button(
                onClick = {
                },
                enabled = allPermissionsGranted,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp)
            ) {
                Text(if (allPermissionsGranted) "Iniciar AutoClicker" else "Faltan Permisos")
            }
        }
    }
}

// --- Componentes Secundarios ---

@Composable
fun PermissionStatusCard(
    title: String,
    isGranted: Boolean,
    onClickAction: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(text = title, style = MaterialTheme.typography.titleMedium)
                Text(
                    text = if (isGranted) "Concedido" else "Requerido",
                    color = if (isGranted) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error
                )
            }
            if (!isGranted) {
                Button(onClick = onClickAction) {
                    Text("Activar")
                }
            }
        }
    }
}
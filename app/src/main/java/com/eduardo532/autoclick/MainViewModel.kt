package com.eduardo532.autoclick

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class MainViewModel : ViewModel() {

    // --- Estado de Permisos y Servicio ---

    private val _hasAccessibilityPermission = MutableStateFlow(false)
    val hasAccessibilityPermission: StateFlow<Boolean> = _hasAccessibilityPermission.asStateFlow()

    private val _hasOverlayPermission = MutableStateFlow(false)
    val hasOverlayPermission: StateFlow<Boolean> = _hasOverlayPermission.asStateFlow()

    private val _isServiceRunning = MutableStateFlow(false)
    val isServiceRunning: StateFlow<Boolean> = _isServiceRunning.asStateFlow()

    // --- Actualización de Estado ---

    fun updateAccessibilityPermissionStatus(isGranted: Boolean) {
        _hasAccessibilityPermission.update { isGranted }
    }

    fun updateOverlayPermissionStatus(isGranted: Boolean) {
        _hasOverlayPermission.update { isGranted }
    }

    fun updateServiceStatus(isRunning: Boolean) {
        _isServiceRunning.update { isRunning }
    }
}
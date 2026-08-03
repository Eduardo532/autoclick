package com.eduardo532.autoclick

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.eduardo532.autoclick.service.AutoClickService
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class MainViewModel(application: Application) : AndroidViewModel(application) {

    // --- Variables de Estado ---

    private val permissionsManager = PermissionsManager(application)

    private val _hasOverlayPermission = MutableStateFlow(false)
    val hasOverlayPermission: StateFlow<Boolean> = _hasOverlayPermission.asStateFlow()

    private val _hasAccessibilityPermission = MutableStateFlow(false)
    val hasAccessibilityPermission: StateFlow<Boolean> = _hasAccessibilityPermission.asStateFlow()

    // --- Métodos de Acción ---

    fun checkPermissions() {
        _hasOverlayPermission.update {
            permissionsManager.hasOverlayPermission()
        }
        _hasAccessibilityPermission.update {
            permissionsManager.hasAccessibilityPermission(AutoClickService::class.java)
        }
    }
}
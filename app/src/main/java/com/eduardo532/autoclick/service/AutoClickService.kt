package com.eduardo532.autoclick.service

import android.accessibilityservice.AccessibilityService
import android.content.Intent
import android.view.accessibility.AccessibilityEvent
import com.eduardo532.autoclick.logic.ClickEngine
import com.eduardo532.autoclick.ui.floating.FloatingControlManager

class AutoClickService : AccessibilityService() {

    // --- Dependencias ---

    private lateinit var floatingControlManager: FloatingControlManager
    private lateinit var clickEngine: ClickEngine

    // --- Ciclo de Vida del Servicio ---

    override fun onServiceConnected() {
        super.onServiceConnected()
        floatingControlManager = FloatingControlManager(this)
        clickEngine = ClickEngine(this)
        floatingControlManager.showControlPanel()
    }

    override fun onUnbind(intent: Intent?): Boolean {
        if (::floatingControlManager.isInitialized) {
            floatingControlManager.hideControlPanel()
            floatingControlManager.removeAllPoints()
        }
        if (::clickEngine.isInitialized) {
            clickEngine.onDestroy()
        }
        return super.onUnbind(intent)
    }

    // --- Eventos de Accesibilidad ---

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
    }

    override fun onInterrupt() {
    }
}
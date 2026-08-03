package com.eduardo532.autoclick

import android.content.Context
import android.provider.Settings
import android.text.TextUtils

class PermissionsManager(private val context: Context) {

    // --- Permisos de Superposición ---

    fun hasOverlayPermission(): Boolean {
        return Settings.canDrawOverlays(context)
    }

    // --- Permisos de Accesibilidad ---

    fun hasAccessibilityPermission(serviceClass: Class<*>): Boolean {
        var accessibilityEnabled = 0
        val service = context.packageName + "/" + serviceClass.canonicalName

        try {
            accessibilityEnabled = Settings.Secure.getInt(
                context.applicationContext.contentResolver,
                Settings.Secure.ACCESSIBILITY_ENABLED
            )
        } catch (e: Settings.SettingNotFoundException) {
            return false
        }

        val colonSplitter = TextUtils.SimpleStringSplitter(':')

        if (accessibilityEnabled == 1) {
            val settingValue = Settings.Secure.getString(
                context.applicationContext.contentResolver,
                Settings.Secure.ENABLED_ACCESSIBILITY_SERVICES
            )

            if (settingValue != null) {
                colonSplitter.setString(settingValue)
                while (colonSplitter.hasNext()) {
                    val accessibilityService = colonSplitter.next()
                    if (accessibilityService.equals(service, ignoreCase = true)) {
                        return true
                    }
                }
            }
        }
        return false
    }
}
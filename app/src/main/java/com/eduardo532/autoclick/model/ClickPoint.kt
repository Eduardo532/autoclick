package com.eduardo532.autoclick.model

// --- Modelo de Datos ---

data class ClickPoint(
    val id: Int,
    var x: Int = 0,
    var y: Int = 0,
    var delayMs: Long = 100,
    var isActive: Boolean = true
)
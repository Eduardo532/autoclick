package com.eduardo532.autoclick.logic

import com.eduardo532.autoclick.model.ClickPoint
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

object ClickController {

    // --- Estado ---

    private val _clickPoints = MutableStateFlow<List<ClickPoint>>(emptyList())
    val clickPoints: StateFlow<List<ClickPoint>> = _clickPoints.asStateFlow()

    private val _isRunning = MutableStateFlow(false)
    val isRunning: StateFlow<Boolean> = _isRunning.asStateFlow()

    // --- Gestión de Puntos ---

    fun addPoint() {
        _clickPoints.update { currentList ->
            if (currentList.size >= 5) return@update currentList
            val newId = (currentList.maxOfOrNull { it.id } ?: 0) + 1
            currentList + ClickPoint(id = newId)
        }
    }

    fun removeLastPoint() {
        _clickPoints.update { currentList ->
            if (currentList.isEmpty()) currentList else currentList.dropLast(1)
        }
    }

    fun updatePointPosition(id: Int, x: Int, y: Int) {
        _clickPoints.update { currentList ->
            currentList.map { point ->
                if (point.id == id) point.copy(x = x, y = y) else point
            }
        }
    }

    fun updatePointDelay(id: Int, delayMs: Long) {
        _clickPoints.update { currentList ->
            currentList.map { point ->
                if (point.id == id) point.copy(delayMs = delayMs) else point
            }
        }
    }

    fun clearAll() {
        _clickPoints.value = emptyList()
        _isRunning.value = false
    }

    // --- Control de Ejecución ---

    fun toggleRunningState() {
        _isRunning.update { !it }
    }
}
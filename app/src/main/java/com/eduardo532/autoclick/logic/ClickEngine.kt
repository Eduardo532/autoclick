package com.eduardo532.autoclick.logic

import android.accessibilityservice.AccessibilityService
import android.accessibilityservice.GestureDescription
import android.graphics.Path
import com.eduardo532.autoclick.model.ClickPoint
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch

class ClickEngine(private val accessibilityService: AccessibilityService) {

    // --- Estado y Dependencias ---

    private val scope = CoroutineScope(Dispatchers.Main + Job())
    private val clickJobs = mutableMapOf<Int, Job>()

    init {
        observeState()
    }

    // --- Observación Reactiva ---

    private fun observeState() {
        ClickController.isRunning.onEach { isRunning ->
            if (isRunning) {
                startEngine(ClickController.clickPoints.value)
            } else {
                stopEngine()
            }
        }.launchIn(scope)
    }

    // --- Control de Ejecución ---

    private fun startEngine(points: List<ClickPoint>) {
        stopEngine()
        points.forEach { point ->
            if (point.isActive) {
                val job = scope.launch(Dispatchers.Default) {
                    while (isActive) {
                        dispatchClick(point.x.toFloat(), point.y.toFloat())
                        delay(point.delayMs)
                    }
                }
                clickJobs[point.id] = job
            }
        }
    }

    private fun stopEngine() {
        clickJobs.values.forEach { it.cancel() }
        clickJobs.clear()
    }

    // --- Despacho de Eventos ---

    private fun dispatchClick(x: Float, y: Float) {
        val path = Path().apply {
            moveTo(x, y)
        }
        val stroke = GestureDescription.StrokeDescription(path, 0, 10)
        val gesture = GestureDescription.Builder().addStroke(stroke).build()

        accessibilityService.dispatchGesture(gesture, null, null)
    }

    fun onDestroy() {
        stopEngine()
    }
}
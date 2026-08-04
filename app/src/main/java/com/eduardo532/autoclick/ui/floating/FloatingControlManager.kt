package com.eduardo532.autoclick.ui.floating

import android.content.Context
import android.graphics.PixelFormat
import android.view.Gravity
import android.view.WindowManager
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.ComposeView
import com.eduardo532.autoclick.logic.ClickController
import com.eduardo532.autoclick.model.ClickPoint
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach

class FloatingControlManager(private val context: Context) {

    // --- Dependencias e Inicialización ---

    private val windowManager = context.getSystemService(Context.WINDOW_SERVICE) as WindowManager
    private var controlPanelView: ComposeView? = null
    private val activePoints = mutableMapOf<Int, ComposeView>()
    private val scope = CoroutineScope(Dispatchers.Main + Job())

    init {
        observeState()
    }

    // --- Observación de Estado ---

    private fun observeState() {
        ClickController.clickPoints.onEach { points ->
            syncClickPoints(points)
        }.launchIn(scope)
    }

    private fun syncClickPoints(points: List<ClickPoint>) {
        val currentIds = points.map { it.id }.toSet()
        val existingIds = activePoints.keys.toSet()

        val toAdd = points.filter { it.id !in existingIds }
        val toRemove = existingIds - currentIds

        toAdd.forEach { addClickPoint(it) }
        toRemove.forEach { removeClickPoint(it) }
    }

    // --- Gestión del Panel Principal ---

    fun showControlPanel() {
        if (controlPanelView != null) return

        controlPanelView = ComposeView(context).apply {
            setContent {
                ControlPanelView(
                    onPlayPauseClick = { ClickController.toggleRunningState() },
                    onAddPointClick = { ClickController.addPoint() },
                    onRemovePointClick = { ClickController.removeLastPoint() }
                )
            }
        }

        val params = createLayoutParams()
        windowManager.addView(controlPanelView, params)
    }

    fun hideControlPanel() {
        controlPanelView?.let {
            windowManager.removeView(it)
            controlPanelView = null
        }
    }

    // --- Gestión de Puntos de Clic ---

    private fun addClickPoint(point: ClickPoint) {
        if (activePoints.containsKey(point.id)) return

        val params = createLayoutParams().apply {
            x = point.x
            y = point.y
        }

        val pointView = ComposeView(context).apply {
            setContent {
                var showDialog by remember { mutableStateOf(false) }

                ClickPointView(
                    pointId = point.id,
                    onDrag = { dx, dy ->
                        params.x += dx
                        params.y += dy
                        windowManager.updateViewLayout(this, params)
                        ClickController.updatePointPosition(point.id, params.x, params.y)
                    },
                    onClick = {
                        showDialog = true
                    }
                )

                if (showDialog) {
                    PointConfigDialog(
                        initialDelayMs = point.delayMs,
                        onDismiss = { showDialog = false },
                        onSave = { newDelay ->
                            ClickController.updatePointDelay(point.id, newDelay)
                            showDialog = false
                        }
                    )
                }
            }
        }

        windowManager.addView(pointView, params)
        activePoints[point.id] = pointView
    }

    private fun removeClickPoint(id: Int) {
        activePoints.remove(id)?.let { view ->
            windowManager.removeView(view)
        }
    }

    fun removeAllPoints() {
        ClickController.clearAll()
        activePoints.values.forEach { view ->
            windowManager.removeView(view)
        }
        activePoints.clear()
    }

    // --- Utilidades ---

    private fun createLayoutParams(): WindowManager.LayoutParams {
        return WindowManager.LayoutParams(
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or
                    WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS,
            PixelFormat.TRANSLUCENT
        ).apply {
            gravity = Gravity.TOP or Gravity.START
        }
    }
}
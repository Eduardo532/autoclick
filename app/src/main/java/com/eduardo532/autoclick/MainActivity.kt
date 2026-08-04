package com.eduardo532.autoclick

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import com.eduardo532.autoclick.ui.MainScreen

class MainActivity : ComponentActivity() {

    // --- Dependencias ---

    private val viewModel: MainViewModel by viewModels()

    // --- Ciclo de Vida ---

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MainScreen(viewModel)
        }
    }

    override fun onResume() {
        super.onResume()
        viewModel.checkPermissions()
    }
}
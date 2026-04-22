package com.example.narekkk

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.narekkk.di.AppModule
import com.example.narekkk.navigation.AppNavigation
import com.example.narekkk.presentation.LaureatesViewModel
import com.example.narekkk.ui.theme.NarekkkTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NarekkkTheme {
                val viewModel: LaureatesViewModel = viewModel(factory = AppModule.viewModelFactory)
                AppNavigation(viewModel = viewModel)
            }
        }
    }
}
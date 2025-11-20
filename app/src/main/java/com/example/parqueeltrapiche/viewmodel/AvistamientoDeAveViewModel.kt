package com.example.parqueeltrapiche.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.parqueeltrapiche.data.Ave
import com.example.parqueeltrapiche.data.Comida
import com.example.parqueeltrapiche.data.aves
import com.example.parqueeltrapiche.data.comida
import com.example.parqueeltrapiche.ui.screens.AvistamientoDeAve
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AvistamientoDeAveViewModel : ViewModel(){
    private val _uiState = MutableStateFlow(AvistamientoDeAveUiState())

    val uiState: StateFlow<AvistamientoDeAveUiState> = _uiState

    init {
        cargarAves()
    }

    private fun cargarAves() {
       viewModelScope.launch {
           delay(1500)
           _uiState.value = AvistamientoDeAveUiState(
               isLoading = false,
               Aves = aves
           )

       }
    }
}

data class AvistamientoDeAveUiState(
    val isLoading: Boolean = true,
    val Aves: List<Ave> = emptyList()
)

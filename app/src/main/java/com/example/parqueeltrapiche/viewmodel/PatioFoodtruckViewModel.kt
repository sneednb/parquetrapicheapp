package com.example.parqueeltrapiche.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.parqueeltrapiche.data.Comida
import com.example.parqueeltrapiche.data.comida
import kotlinx.coroutines.launch
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow


class PatioFoodtruckViewModel : ViewModel(){

    private val _uiState = MutableStateFlow(FoodtruckUiState())
                                                        // variable de estado de carga
                                                        // Modificable solo por VM
    val uiState: StateFlow<FoodtruckUiState> = _uiState // variable de estado de carga
                                                        // Legible por otros .kt
                                                        // no modificable fuera de VM

    init {
        cargarComidas()
    }

    private fun cargarComidas() {  // Simular peticion GET de API REST
        viewModelScope.launch {

            delay(1500)  // Cuando termina este conteo o carga

            _uiState.value = FoodtruckUiState(
                isLoading = false, // ya termino de traer de peticion / BD
                comidas = comida   // lista no vacia carritos
            )

        }
    }
}

data class FoodtruckUiState(   // Modelo con lista de comidas vacia y estado de carga
    val isLoading: Boolean = true,
    val comidas: List<Comida> = emptyList()
)
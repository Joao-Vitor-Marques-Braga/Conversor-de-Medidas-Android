package com.example.semana01_helloworld.src.ui.viewModel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.semana01_helloworld.src.logic.ConversionResult
import com.example.semana01_helloworld.src.logic.safeConvert

class ConverterViewModel: ViewModel(){
    val options = listOf("CM to M", "CM to KM", "M to CM", "M to KM", "KM to M", "KM to CM")
    var inputValue by mutableStateOf("")
    var selectedType by mutableStateOf(options[0])

    var conversionResult by mutableStateOf(ConversionResult(0.0, ""))

    fun onCalculateClick() {
        val numericValue = inputValue.toDoubleOrNull() ?: 0.0

        val result = safeConvert(selectedType, numericValue)

        result.onSuccess { valueCalculate ->
            conversionResult = ConversionResult(
                value = valueCalculate,
                unit = getTargetUnit()
            )
        }.onFailure {
            println("Erro na conversão: ${it.message}")
        }
    }

    fun getTargetUnit(): String{
        return selectedType.substringAfter("to ").uppercase()
    }
}
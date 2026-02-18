package com.example.semana01_helloworld.src.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.semana01_helloworld.src.logic.selectTypeConvertion
import com.example.semana01_helloworld.src.ui.components.ConvertTypeSelection
import com.example.semana01_helloworld.src.ui.viewModel.ConverterViewModel

@Composable
fun ConverterScreen(
    modifier: Modifier,
    viewModel: ConverterViewModel = viewModel()
){

    Column(
        modifier = modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Conversor de medidas", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(16.dp))

        ConvertTypeSelection(
            options = viewModel.options,
            selectedOption = viewModel.selectedType,
            onOptionSelected = { viewModel.selectedType = it }
        )

        OutlinedTextField(
            value = viewModel.inputValue,
            onValueChange = { viewModel.inputValue = it },
            label = { Text("Valor em metros") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                viewModel.onCalculateClick()
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Calcular")
        }
        Spacer(modifier = Modifier.height(24.dp))

        Text(text = "Resultado: ${viewModel.conversionResult.value} ${viewModel.conversionResult.unit}",
            style = MaterialTheme.typography.headlineSmall)
    }
}
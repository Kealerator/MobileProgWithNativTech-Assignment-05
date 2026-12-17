package com.example.bmiviewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import java.text.DecimalFormat

class MyViewModel: ViewModel() {

    var heightInput by mutableStateOf("")
    var weightInput by mutableStateOf("")

    private val height: Float
        get() = heightInput.toFloatOrNull() ?: 0.0f

    private val weight: Float
        get() = weightInput.toFloatOrNull() ?: 0.0f

    private val bmi: Float
        get() = if (weight > 0 && height > 0) weight / (height * height) else 0.0f

    private val formatter = DecimalFormat("0.00")

    val bmiFormatted: String
        get() = formatter.format(bmi)

}

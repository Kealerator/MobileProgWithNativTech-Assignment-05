package com.example.bmiviewmodel

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.bmiviewmodel.ui.theme.BmiViewModelTheme

@Composable
fun Bmi(modifier: Modifier = Modifier, myViewModel: MyViewModel = viewModel()) {

    Column(
        modifier = modifier.padding(8.dp),
    ) {
        Text(
            text = stringResource(R.string.body_mass_index),
            fontSize = 24.sp,
            color = MaterialTheme.colorScheme.primary,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = myViewModel.heightInput,
            onValueChange = { myViewModel.heightInput = it.replace(",",".") },
            label = { Text(stringResource(R.string.height)) },
            singleLine = true,
            placeholder = { Text(stringResource(R.string.enter_height)) },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )

        OutlinedTextField(
            value = myViewModel.weightInput,
            onValueChange = { myViewModel.weightInput = it.replace(",",".") },
            label = { Text(stringResource(R.string.weight)) },
            singleLine = true,
            placeholder = { Text(stringResource(R.string.enter_weight)) },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )

        Text(
            text = stringResource(R.string.body_mass_index_is, myViewModel.bmiFormatted),
            modifier = Modifier.fillMaxWidth()
        )

    }
}

@Preview(showBackground = true)
@Composable
fun BmiPreview() {
    BmiViewModelTheme {
        Bmi()
    }
}

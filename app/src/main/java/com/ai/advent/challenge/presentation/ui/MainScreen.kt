package com.ai.advent.challenge.presentation.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.ai.advent.challenge.presentation.MainViewModel

@Composable
fun MainScreen(vm: MainViewModel, modifier: Modifier = Modifier) {

    val state by vm.state.collectAsState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text("Select question")

        listOf(
            "weather_paris" to "Какая погода в Париже?",
            "simple_calculation" to "2 + 2 * 2 = ?",
            "usd currency rates" to "Какой курс доллара?"
        ).forEach { (key, label) ->
            Row {
                RadioButton(
                    selected = state.selectedQuestion == key,
                    onClick = { vm.selectQuestion(key) }
                )
                Text(label)
            }
        }

        Button(
            onClick = { vm.sendRequest() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Ask OpenRouter")
        }

        Spacer(Modifier.height(16.dp))

        if (state.isLoading) {
            AlertDialog(
                onDismissRequest = {},
                confirmButton = {},
                text = { Text("Loading...") }
            )
        }

        state.answer?.let {
            Text("Answer:")
            Text(it)
        }
    }
}
package ru.prike.otuscomposebasic.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

@Composable
fun CounterScreen(
    count: Int,
    modifier: Modifier = Modifier,
    increment: () -> Unit = {},
    decrement: () -> Unit = {},
    reset: () -> Unit = {},
    navToNextScreen: () -> Unit = {}
) {
//    var count by remember { mutableStateOf(0) }
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Text("$count")
        Row {
            Button(
                onClick = increment
            ) {
                Text("+")
            }
            Button(
                onClick = decrement
            ) {
                Text("-")
            }
            Button(
                onClick = reset
            ) {
                Text("Reset")
            }
        }
        Button(
            onClick = navToNextScreen
        ) {
            Text("To next screen")
        }
    }
}
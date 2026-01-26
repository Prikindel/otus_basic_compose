package ru.prike.otuscomposebasic.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import ru.prike.otuscomposebasic.data.InMemoryCounterRepository
import ru.prike.otuscomposebasic.presenter.CounterViewModel
import ru.prike.otuscomposebasic.presenter.DetailAction
import ru.prike.otuscomposebasic.presenter.DetailViewModel

@Composable
fun DetailScreen(
    viewModel: DetailViewModel = viewModel(),
    onBack: () -> Unit
) {
    LaunchedEffect(Unit) {
        viewModel.action(DetailAction.Load)
    }

    val state by viewModel.state.collectAsState()

    Card(
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            if (state.isLoading) {
                Text("Loading...")
            } else {
                Text("Count: ${state.count}")
            }
            Spacer(modifier = Modifier.height(16.dp))

            ChangeCount(
                count = state.count,
                onChange = { viewModel.action(DetailAction.ChangeCount(it)) }
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(onClick = { viewModel.action(DetailAction.Save) }) {
                Text("Save")
            }

            Button(onClick = { onBack() }) {
                Text("Back")
            }
        }
    }
}

@Composable
private fun ChangeCount(
    count: Int,
    onChange: (Int) -> Unit
) {
    var currentCount by remember(count) { mutableIntStateOf(count) }

    LaunchedEffect(currentCount) {
        onChange(currentCount)
    }

    TextField(
        value = currentCount.toString(),
        onValueChange = { currentCount = it.toIntOrNull() ?: 0 },
        modifier = Modifier.fillMaxWidth()
    )
}
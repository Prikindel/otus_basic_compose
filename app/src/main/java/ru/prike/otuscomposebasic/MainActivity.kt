package ru.prike.otuscomposebasic

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import ru.prike.otuscomposebasic.data.InMemoryCounterRepository
import ru.prike.otuscomposebasic.presenter.CounterAction
import ru.prike.otuscomposebasic.presenter.CounterViewModel
import ru.prike.otuscomposebasic.presenter.NavigationViewModel
import ru.prike.otuscomposebasic.ui.CounterScreen
import ru.prike.otuscomposebasic.ui.DetailScreen
import ru.prike.otuscomposebasic.ui.theme.OtusComposeBasicTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            OtusComposeBasicTheme {
                Scaffold {
                    Box(
                        modifier = Modifier.padding(it)
                            .padding(16.dp)
                    ) {
                        MainScreen()
                    }
                }
            }
        }
    }

    private fun clickMessage(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}

@Composable
private fun MainScreen(
    viewModel: CounterViewModel = viewModel<CounterViewModel>(factory = CounterViewModel.Factory(InMemoryCounterRepository)),
//    navVm: NavigationViewModel = viewModel()
) {
    val state by viewModel.state.collectAsState()
//    val showDetail = navVm.showDetail.collectAsState().value
    var showDetail by remember { mutableStateOf(false) }

    if (showDetail) {
        DetailScreen(
            onBack = {
                showDetail = false
                viewModel.action(CounterAction.Renew)
            }
        )
    } else {
        CounterScreen(
            modifier = Modifier.fillMaxSize(),
            count = state.count,
            increment = { viewModel.action(CounterAction.Increment) },
            decrement = { viewModel.action(CounterAction.Decrement) },
            reset = { viewModel.action(CounterAction.Reset) },
            navToNextScreen = { showDetail = true }
        )
    }
}
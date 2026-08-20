package ru.prike.otuscomposebasic.solution.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import ru.prike.otuscomposebasic.solution.presenter.CounterAction
import ru.prike.otuscomposebasic.solution.presenter.CounterViewModel
import ru.prike.otuscomposebasic.solution.presenter.DetailViewModel
import ru.prike.otuscomposebasic.solution.ui.CounterScreen
import ru.prike.otuscomposebasic.solution.ui.DetailScreen

@Composable
fun AppNavHost() {
    val backStack = rememberNavBackStack(CounterRoute)

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator()
        ),
        entryProvider = entryProvider {
            entry<CounterRoute> {
                val viewModel: CounterViewModel = hiltViewModel()
                val state by viewModel.state.collectAsStateWithLifecycle()

                LaunchedEffect(Unit) {
                    viewModel.action(CounterAction.Renew)
                }

                CounterScreen(
                    count = state.count,
                    modifier = Modifier.fillMaxSize(),
                    increment = { viewModel.action(CounterAction.Increment) },
                    decrement = { viewModel.action(CounterAction.Decrement) },
                    reset = { viewModel.action(CounterAction.Reset) },
                    navToNextScreen = { backStack.add(DetailRoute) }
                )
            }
            entry<DetailRoute> {
                val viewModel: DetailViewModel = hiltViewModel()
                DetailScreen(
                    viewModel = viewModel,
                    onBack = { backStack.removeLastOrNull() }
                )
            }
        }
    )
}

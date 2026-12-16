package ru.prike.otuscomposebasic.navigation

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import ru.prike.otuscomposebasic.presenter.DetailViewModel
import ru.prike.otuscomposebasic.ui.CounterScreen
import ru.prike.otuscomposebasic.ui.DetailScreen
import kotlin.collections.listOf

@Composable
fun NacHost() {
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
                CounterScreen(
                    navGoToNextScreen = { backStack.add(DetailRoute) }
                )
            }

            entry<DetailRoute> {
                val viewModel: DetailViewModel = hiltViewModel()
                DetailScreen(viewModel, onBack = { backStack.removeLastOrNull() })
            }
        }
    )
}
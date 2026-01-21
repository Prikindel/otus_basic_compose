package ru.prike.otuscomposebasic

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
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
//                        ScreenView(modifier = Modifier.padding(16.dp))
                        Column {
                            PeopleCard(
                                name = "John Doe",
                                message = "Hello, how are you?",
                                onClick = { clickMessage("Hello, how are you?") }
                            )
                            Spacer(modifier = Modifier.height(16.dp))
                            PeopleCard(
                                name = "Jane Doe",
                                message = "I'm fine, thanks!"
                            )
                            Spacer(modifier = Modifier.height(16.dp))
                            PeopleCard(
                                name = "Jane Doe",
                                message = "Hi, I'm Jane Doe"
                            )
                        }
                    }
                }
            }
        }

//        val repository = InMemoryCounterRepository()
//        setContent {
//            val counterVm: CounterViewModel = viewModel(
//                factory = CounterViewModel.Factory(repository)
//            )
//            val navVm: NavigationViewModel = viewModel()
//
//            val showDetail = navVm.showDetail.collectAsState().value
//            if (showDetail) {
//                DetailScreen(
//                    counterViewModel = counterVm,
//                    onNavigateBack = { navVm.navigateBack() }
//                )
//            } else {
//                CounterScreen(
//                    counterViewModel = counterVm,
//                    onNavigateToDetail = { navVm.navigateToDetail() }
//                )
//            }
//        }
    }

    private fun clickMessage(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}
package ru.prike.otuscomposebasic

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.delay
import ru.prike.otuscomposebasic.data.InMemoryCounterRepository
import ru.prike.otuscomposebasic.presenter.CounterViewModel
import ru.prike.otuscomposebasic.presenter.NavigationViewModel
import ru.prike.otuscomposebasic.ui.theme.OtusComposeBasicTheme

//import ru.prike.otuscomposebasic.ui.CounterScreen
//import ru.prike.otuscomposebasic.ui.DetailScreen

data class Message(
    val id: Int,
    val name: String,
    val message: String,
    val isActive: Boolean = false
)

class MainActivity : ComponentActivity() {

    private val messages = listOf(
        Message(1, "John Doe", "Hello, how are you?"),
        Message(2, "Jane Doe", "I'm fine, thanks for asking."),
        Message(3, "John Doe", "I'm also fine, thanks for asking."),
        Message(4, "Jane Doe", "I'm fine, thanks for asking."),
        Message(5, "John Doe", "I'm also fine, thanks for asking."),
        Message(6, "Jane Doe", "I'm fine, thanks for asking."),
        Message(7, "John Doe", "I'm also fine, thanks for asking."),
        Message(8, "Jane Doe", "I'm fine, thanks for asking."),
        Message(9, "John Doe", "I'm also fine, thanks for asking."),
        Message(10, "Jane Doe", "I'm fine, thanks for asking."),
        Message(11, "John Doe", "I'm also fine, thanks for asking."),
        Message(12, "Jane Doe", "I'm fine, thanks for asking."),
        Message(13, "John Doe", "I'm also fine, thanks for asking."),
        Message(14, "Jane Doe", "I'm fine, thanks for asking."),
        Message(15, "John Doe", "I'm also fine, thanks for asking."),
        Message(16, "Jane Doe", "I'm fine, thanks for asking."),
        Message(17, "John Doe", "I'm also fine, thanks for asking."),
        Message(18, "Jane Doe", "I'm fine, thanks for asking.", true),
        Message(19, "John Doe", "I'm also fine, thanks for asking."),
        Message(20, "Jane Doe", "I'm fine, thanks for asking.")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        println("Hello, World")

        setContent {
            OtusComposeBasicTheme {
                Scaffold(
                    topBar = {
                        Box(
                            modifier = Modifier.statusBarsPadding()
                                .fillMaxWidth(),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(text = "Top Bar")
                        }
                    },
                    bottomBar = {
                        Box(
                            modifier = Modifier
                                .navigationBarsPadding()
                                .fillMaxWidth(),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(text = "Bottom Bar")
                        }
                    }
                ) {
                    val listState = rememberLazyListState()

                    LaunchedEffect(Unit) {
                        delay(2000)
                        listState.animateScrollToItem(messages.indexOfFirst { it.isActive })
                    }

                    LazyColumn(
                        state = listState,
                        modifier = Modifier
                            .padding(it)
                            .padding(16.dp)
                            .fillMaxSize(),
                    ) {
                        items(items = messages, key = { it.id }) { item ->
                            PeopleCard(
                                message = item,
                                onClick = { clickMessage("Hello, how are you?") }
                            )
                            Spacer(Modifier.height(16.dp))
                        }
                    }
//                    Column(
//                        modifier = Modifier
//                            .padding(it)
//                            .padding(16.dp)
//                            .fillMaxSize()
//                    ) {
//                        PeopleCard(
//                            name = "John Doe",
//                            message = "Hello, how are you?",
//                            onClick = { clickMessage("Hello, how are you?") }
//                        )
//
//                        Spacer(Modifier.height(16.dp))
//
//                        PeopleCard(
//                            name = "John Doe",
//                            message = "I`m fine!",
//                            onClick = { clickMessage("I`m fine!") }
//                        )
//
//                        Spacer(Modifier.height(16.dp))
//
//                        PeopleCard(
//                            name = "John Doe",
//                            message = "Bye",
//                            onClick = { clickMessage("Bye") }
//                        )
//                    }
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

@Composable
fun Greeting(name: String = "World") {
    Text(text = "Hello, $name")
}
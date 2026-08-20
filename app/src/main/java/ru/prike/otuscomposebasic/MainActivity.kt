package ru.prike.otuscomposebasic

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import dagger.hilt.android.AndroidEntryPoint
import ru.prike.otuscomposebasic.solution.navigation.AppNavHost
import ru.prike.otuscomposebasic.ui.theme.OtusComposeBasicTheme

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            OtusComposeBasicTheme {
                AppNavHost()
            }
        }
    }
}

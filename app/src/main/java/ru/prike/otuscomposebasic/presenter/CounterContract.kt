package ru.prike.otuscomposebasic.presenter

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.Stable

@Stable
data class CounterState(
    val count: Int
)

sealed interface CounterAction {
    data object Increment : CounterAction
    data object Decrement : CounterAction
    data object Reset : CounterAction
    data object Renew : CounterAction
}
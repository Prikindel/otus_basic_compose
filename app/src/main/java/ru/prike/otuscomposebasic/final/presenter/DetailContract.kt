package ru.prike.otuscomposebasic.solution.presenter

import androidx.compose.runtime.Stable

@Stable
data class DetailState(
    val count: Int = 0,
    val isLoading: Boolean = true
)

sealed interface DetailAction {
    data class ChangeCount(val count: Int) : DetailAction
    data object Save : DetailAction
    data object Back : DetailAction
    data object Load : DetailAction
}

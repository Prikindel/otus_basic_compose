package ru.prike.otuscomposebasic.solution.navigation

import kotlinx.serialization.Serializable
import androidx.navigation3.runtime.NavKey

@Serializable
data object CounterRoute : NavKey

@Serializable
data object DetailRoute : NavKey

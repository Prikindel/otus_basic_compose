package ru.prike.otuscomposebasic.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
data object CounterRoute : NavKey

@Serializable
data object DetailRoute : NavKey
package ru.prike.otuscomposebasic.presenter

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import ru.prike.otuscomposebasic.data.CounterRepository

class CounterViewModel(
    private val repository: CounterRepository
) : ViewModel() {

    private val _state = MutableStateFlow(
        CounterState(0)
    )
    val state = _state.asStateFlow()

    init {
        viewModelScope.launch {
            val initCount = repository.getInitialCount()
            _state.update {
                it.copy(count = initCount)
            }
        }
    }

    fun action(action: CounterAction) {
        when (action) {
            CounterAction.Decrement -> handleDecrement()
            CounterAction.Increment -> handleIncrement()
            CounterAction.Renew -> handleRenew()
            CounterAction.Reset -> handleReset()
        }
    }

    private fun handleRenew() {
        viewModelScope.launch {
            val initCount = repository.getInitialCount()
            _state.update {
                it.copy(count = initCount)
            }
        }
    }

    private fun handleIncrement() {
        val newCount = _state.value.count + 1
        _state.update {
            it.copy(
                count = newCount
            )
        }
        viewModelScope.launch {
            repository.saveCount(newCount)
        }
    }

    private fun handleDecrement() {
        val newCount = state.value.count - 1
        _state.update { it.copy(count = newCount) }
        viewModelScope.launch {
            repository.saveCount(newCount)
        }
    }

    private fun handleReset() {
        val newCount = 0
        _state.update { it.copy(count = newCount) }

        viewModelScope.launch {
            repository.clear()
        }
    }

    class Factory(
        private val repository: CounterRepository
    ) : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(CounterViewModel::class.java)) {
                @Suppress("UNCHECKED_CAST")
                return CounterViewModel(repository) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}
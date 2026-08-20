package ru.prike.otuscomposebasic.solution.presenter

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import ru.prike.otuscomposebasic.solution.data.CounterRepository
import javax.inject.Inject

@HiltViewModel
class CounterViewModel @Inject constructor(
    private val repository: CounterRepository
) : ViewModel() {

    private val _state = MutableStateFlow(CounterState(0))
    val state = _state.asStateFlow()

    init {
        viewModelScope.launch {
            val initCount = repository.getInitialCount()
            _state.update { it.copy(count = initCount) }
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
            _state.update { it.copy(count = initCount) }
        }
    }

    private fun handleIncrement() {
        val newCount = _state.value.count + 1
        _state.update { it.copy(count = newCount) }
        viewModelScope.launch { repository.saveCount(newCount) }
    }

    private fun handleDecrement() {
        val newCount = (_state.value.count - 1).coerceAtLeast(0)
        _state.update { it.copy(count = newCount) }
        viewModelScope.launch { repository.saveCount(newCount) }
    }

    private fun handleReset() {
        _state.update { it.copy(count = 0) }
        viewModelScope.launch { repository.clear() }
    }
}

package ru.prike.otuscomposebasic.presenter

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import ru.prike.otuscomposebasic.data.CounterRepositoryOld
import javax.inject.Inject

@HiltViewModel
class CounterViewModel @Inject constructor(
    private val repository: CounterRepositoryOld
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
            CounterAction.Increment -> handleIncrement()
            CounterAction.Decrement -> handleDecrement()
            CounterAction.Reset -> handleReset()
            CounterAction.Renew -> handleRenew()
        }
    }

    private fun handleIncrement() {
        val newCount = _state.value.count + 1
        _state.update { it.copy(count = newCount) }
        viewModelScope.launch { repository.saveCount(newCount) }
    }

    private fun handleDecrement() {
        val newCount = _state.value.count - 1
        if (newCount >= 0) {
            _state.update { it.copy(count = newCount) }
            viewModelScope.launch { repository.saveCount(newCount) }
        }
    }

    private fun handleReset() {
        _state.update { it.copy(count = 0) }
        viewModelScope.launch { repository.saveCount(0) }
    }

    private fun handleRenew() {
        viewModelScope.launch {
            val initCount = repository.getInitialCount()
            _state.update { it.copy(count = initCount) }
        }
    }
}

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
class DetailViewModel @Inject constructor(
    private val repository: CounterRepository
) : ViewModel() {

    private val _state = MutableStateFlow(DetailState())
    val state = _state.asStateFlow()

    init {
        load()
    }

    fun action(action: DetailAction) {
        when (action) {
            is DetailAction.ChangeCount -> setCount(action.count)
            is DetailAction.Save -> save()
            is DetailAction.Back -> Unit
            is DetailAction.Load -> load()
        }
    }

    private fun load() {
        viewModelScope.launch {
            val count = repository.getInitialCount()
            _state.value = DetailState(
                count = count,
                isLoading = false
            )
        }
    }

    private fun save() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }
            repository.saveCount(state.value.count)
            _state.update { it.copy(isLoading = false) }
        }
    }

    private fun setCount(count: Int) {
        _state.update { it.copy(count = count) }
    }
}

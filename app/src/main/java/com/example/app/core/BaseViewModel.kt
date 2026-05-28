package com.example.app.core

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.channels.BufferOverflow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

abstract class BaseViewModel<I : BaseIntent, S : BaseUiState, E : BaseUiEffect>(
    initialState: S
): ViewModel() {

    private val _state = MutableStateFlow<S>(initialState)
    val state = _state.asStateFlow()

    private val _effect = MutableSharedFlow<E>(
        extraBufferCapacity = 5,
        onBufferOverflow = BufferOverflow.DROP_OLDEST
    )
    val effect = _effect.asSharedFlow()

    abstract fun onIntent(intent: I)

    fun reduce(reduder: S.() -> S) {
        _state.update(reduder)
    }

    fun sendEffect(effect: E) {
        _effect.tryEmit(effect)
    }
}
package com.example.kotlinflow

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * StateFlow and SharedFlow are similar, but they are designed for different use cases.
 * StateFlow is for representing observable state,
 * and SharedFlow is for broadcasting events. Use them accordingly.
 *
 * SharedFlow resembles a broadcast channel—emitted values are delivered to all observers.
 * allows setting a replay parameter specifying how many past values should be emitted to new observers.
 *
 * StateFlow behaves a lot like SharedFlow with reply = 1
 * StateFlow was designed for a concrete use case: to represent an observable state.
 */


class FlowViewModel: ViewModel() {
    private val _userState: MutableStateFlow<User> = MutableStateFlow(User())
    val userState = _userState.asStateFlow()

    private val _showProgress: MutableStateFlow<Boolean> = MutableStateFlow(false)
    val showProgress = _showProgress.asStateFlow()

    private val _errorsMessage = MutableSharedFlow<String>()
    val errorsMessage = _errorsMessage.asSharedFlow()



}


data class User(
    val name: String = "",
    val age: Int = 0
)

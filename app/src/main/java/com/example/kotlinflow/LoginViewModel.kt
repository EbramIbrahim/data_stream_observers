package com.example.kotlinflow

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.channels.Channel.Factory.RENDEZVOUS
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

/**
 * Trying three way for one-time event in ViewModel (Channel, SharedFlow, StateFlow)
 * it works perfectly with three approaches when app is active in foreground
 * in background:
 *
 * first approach Channel it works perfectly because it has a buffer so when the ui is not ready
 * or active to receive the event it will be stored in buffer, I can modify the buffer from capacity parameter
 * so Channel can drop the event if the buffer is 0 so it by default has no buffer, in scenarios like
 * configuration changes and when the app in the background, but if I collect these channel in
 * Dispatcher.Main.Immediate it will not lost any event
 *
 * second approach shared flow it doesn't work because it has no buffer so when the ui is not ready
 * the event was dropped but I can add a buffer to shared flow throw replay parameter
 *
 * third approach state flow it works but When I try to navigateUp it navigates and then back to Profile
 * because isLoggedIn is set to true so I need to set it to false after navigate to Profile so I can navigate back
 *
 *
 */

class LoginViewModel: ViewModel() {

    private val _channelNavigation = Channel<NavigationEvent>()
    val channelNavigation = _channelNavigation.receiveAsFlow()

    private val _sharedFlowNavigation = MutableSharedFlow<NavigationEvent>(replay = 2)
    val sharedFlowNavigation = _sharedFlowNavigation.asSharedFlow()

    var loginState by mutableStateOf(LoginState())
        private set

    fun setIsLoggedInToFalse() {
        viewModelScope.launch {
            loginState = loginState.copy(
                isLoggedIn = false
            )
        }
    }

    fun login() {
        viewModelScope.launch {
            loginState = loginState.copy(
                isLoading = true
            )
            delay(3000L)

            //Channel
//          _channelNavigation.send(NavigationEvent.NavigateToHomeScreen)
//          _channelNavigation.send(NavigationEvent.ShowToast)

            //SharedFLow
//            _sharedFlowNavigation.emit(NavigationEvent.NavigateToHomeScreen)

            // state

            loginState = loginState.copy(
                isLoggedIn = true,
                isLoading = false
            )
        }
    }

}


data class LoginState(
    val isLoading: Boolean = false,
    val isLoggedIn: Boolean = false,
)

sealed interface NavigationEvent {
    data object NavigateToHomeScreen: NavigationEvent
    data object ShowToast: NavigationEvent
}













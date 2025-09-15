package com.example.kotlinflow

import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.repeatOnLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

@Composable
fun NavigationHose(modifier: Modifier = Modifier) {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "login"
    ) {

        composable("login") {
            val viewModel = viewModel<LoginViewModel>()
            val state = viewModel.loginState

            LaunchedEffect(state.isLoggedIn) {
                if (state.isLoggedIn) {
                    navController.navigate("profile")
                    viewModel.setIsLoggedInToFalse()
                }
            }


//            ObserveAsEvent(flow = viewModel.channelNavigation, onEvent = { event ->
//                when (event) {
//                    NavigationEvent.NavigateToHomeScreen -> {
//                        navController.navigate("profile")
//                    }
//                    NavigationEvent.ShowToast -> Log.d("Here", "Toast")
//                }
//            })

            LoginScreen(onLogin = viewModel::login, state = state)

        }

        composable("profile") {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("Profile", fontSize = 18.sp)
            }
        }

    }
}


@Composable
fun LoginScreen(
    onLogin: () -> Unit,
    state: LoginState
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Button(onClick = onLogin) {
            Text("Login")
        }

        if (state.isLoading) {
            Spacer(modifier = Modifier.height(8.dp))
            CircularProgressIndicator()
        }
    }
}

@Composable
fun <T> ObserveAsEvent(
    flow: Flow<T>,
    onEvent: (T) -> Unit,
    key1: Any? = null,
    key2: Any? = null,
    //lifeCycleOwner: LifecycleOwner = LocalLifecycleOwner.current
) {
    val lifeCycleOwner = LocalLifecycleOwner.current
    LaunchedEffect(lifeCycleOwner, key1, key2) {
        lifeCycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
            flow.collect(onEvent)
        }
    }
}

@Composable
fun <T> ObserveAsEvent(
    event: Flow<T>,
    key1: Any? = null,
    key2: Any? = null,
    onEvent: (T) -> Unit
) {
    val lifecycleOwner = LocalLifecycleOwner.current
    LaunchedEffect(lifecycleOwner, key1, key2) {
        withContext(Dispatchers.Main.immediate) {
            event.collect(onEvent)
        }
    }
}









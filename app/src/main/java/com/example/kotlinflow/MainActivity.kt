package com.example.kotlinflow

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.LaunchedEffect
import com.example.kotlinflow.ui.theme.KotlinFlowTheme
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.buffer
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.joinAll
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

/**
 * To make a parent job create it and path it in launch constructor
 *
 */

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KotlinFlowTheme {
                NavigationHose()
//                val parentJob = Job()
//                LaunchedEffect(Unit) {
//                    val job = GlobalScope.launch(parentJob) {
//                        val child1 = launch { Log.d("flow output", getUserFromNetwork()) }
//                        val child2 = launch { Log.d("flow output", getUserFromDatabase()) }
//                        // wait until child1, child2 finished and then launch this delay
//                        joinAll(child1, child2)
//                        launch { delay(2000) }
//                        // child1.cancelAndJoin() canceled after finished
//                    }
//                    job.cancel()
//                }
//
//                // Channel
//                val ch = Channel<String>()
//                val list = arrayListOf("A", "B", "C", "D")
//
//                // send is suspend and for in channel is suspend so we send then suspend and print first char in loop
//                // then loop suspend and ch send the next char and suspend, print the next char in loop then suspend
//                // and so on
//                runBlocking {
//                    launch {
//                        for (char in list) {
//                            ch.send(char)
//                            delay(1000)
//                        }
//                    }
//                    launch {
//                        for (char in ch) {
//                            Log.d("Here", char)
//                        }
//                    }
//                }
//                // trySend is not a suspend fun so it send all the char in list without waiting and loop run in parallel
//                // with channel so it can't receive anything from the channel
//                runBlocking {
//                    launch {
//                        for (char in list) {
//                            ch.trySend(char)
//                        }
//                    }
//                    launch {
//                        for (char in ch) {
//                            Log.d("Here", char)
//                        }
//                    }
//                }
//
//                // here I can define a buffer (capacity) so we can store a values in it then when other coroutine
//                // is ready it receive from the buffer
//                val chWithCapacity = Channel<String>(capacity = 2)
//                runBlocking {
//                    launch {
//                        for (char in list) {
//                            chWithCapacity.trySend(char)
//                        }
//                    }
//                    launch {
//                        for (char in chWithCapacity) {
//                            Log.d("Here", char)
//                        }
//                    }
//
//                    val flow = flow<Int> {
//                        for (i in 1..10) {
//                            emit(i)
//                            delay(1000)
//                            Log.d("Here Producer", i.toString())
//                        }
//                    }.filter { it < 6 }.buffer()
//                        .collect {
//                            delay(2000)
//                            Log.d("Here Consumer", it.toString())
//                        }
//
//                    // StateFlow
//
//                }

            }
        }
    }
}


suspend fun getUserFromNetwork(): String {
    delay(2000L)
    return "Abram"
}

suspend fun getUserFromDatabase(): String {
    delay(3000L)
    return "Abram"
}

// Channel



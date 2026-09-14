package org.sau.exercises.chapter16

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking


fun main() {
    val loginState = MutableStateFlow<LoginState>(LoginState.LoggedOut)
    val navigationEvents = MutableSharedFlow<String>(0)

    runBlocking {
        println("Login starts")

        delay(5000)
        loginState.value = LoginState.LoggingIn



        delay(5000)
        loginState.value = LoginState.LoggedIn



        launch {
            loginState.collect {
                println("loginState = $it")
            }
        }

        launch {
            navigationEvents.collect {
                println("navigationEvents = $it")
            }
        }

        delay(1000)
        navigationEvents.emit("Navigate to Home")
    }



}
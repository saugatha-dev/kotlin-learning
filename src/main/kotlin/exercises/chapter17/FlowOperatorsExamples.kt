package org.sau.exercises.chapter17

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

fun main() {
    val numbers = MutableSharedFlow<Int>(replay = 4)

    val result = numbers
        .onEach { println("result: $it") }
        .filter { it % 2 == 0 }
        .map { it * 10 }

    runBlocking {


        launch {

            result.collect { println("Received: $it") }
        }

        delay(2000)
        numbers.emit(1)
        delay(1000)
        numbers.emit(2)
        delay(2000)
        numbers.emit(3)
        delay(4000)
        numbers.emit(4)
    }

}
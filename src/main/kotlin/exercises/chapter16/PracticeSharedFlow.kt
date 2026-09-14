package org.sau.exercises.chapter16

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

// Implement a program with:
//Your program should:
//
//Create the MutableSharedFlow.
//Emit "A".
//Emit "B".
//Emit "C".
//Start a collector.
//Emit "D".
//Observe what the collector receives.

fun main() {
    val sharedFlow : MutableSharedFlow<String> = MutableSharedFlow(replay = 2)

    runBlocking {
        sharedFlow.emit("A")
        delay(500)

        sharedFlow.emit("B")
        delay(500)

        sharedFlow.emit("C")
        delay(500)

        launch {
            sharedFlow.collect {
                println(it)
            }
        }

        delay(1000)
        sharedFlow.emit("D")

    }

}





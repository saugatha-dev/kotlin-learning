package org.sau.exercises.chapter16

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.runBlocking
import kotlin.time.Duration.Companion.milliseconds


// Cold Flow
/** Build a Kotlin/JVM program that simulates loading user data asynchronously.*/

// Goal
// You have three users
// Alice, Bob, Charlie

// You want to simulate

//Coroutine
//   ↓
//load users
//   ↓
//Flow
//   ↓
//transform/filter
//   ↓
//collect

//Requirements
//Create a function:
//fun userFlow(): Flow<String>


fun main() =
    runBlocking {
        userFlow()
            .onEach {
                println("Received: $it")
            }
            .filter {
                it.length > 3
            }.map {
                println("Processed: $it")
                it.uppercase()
            }
            .collect {
                println("Final: $it")
            }

    }



fun userFlow() : Flow<String> = flow {
    emit("Alice")
    delay(500.milliseconds)
    emit("Bob")
    delay(500.milliseconds)
    emit("Charlie")
}

